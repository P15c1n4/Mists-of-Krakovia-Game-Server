package com.Krakovia_Server;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;

import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CryptoUtils {

    public static final int BLOCK_SIZE = 8;
    private static final int DELTA = 0x9E3779B9;
    private static final int ROUNDS = 32;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int[] KEY = new int[4];
    private static final AtomicBoolean INIT = new AtomicBoolean(false);

    private CryptoUtils() {}

    public static void init(byte[] keyBytes) {
        if (keyBytes == null || keyBytes.length != 16) {
            throw new IllegalArgumentException("Key must be 16 bytes");
        }
        if (INIT.compareAndSet(false, true)) {
            int k0 = ByteBuffer.wrap(keyBytes, 0, 4).getInt();
            int k1 = ByteBuffer.wrap(keyBytes, 4, 4).getInt();
            int k2 = ByteBuffer.wrap(keyBytes, 8, 4).getInt();
            int k3 = ByteBuffer.wrap(keyBytes, 12, 4).getInt();
            KEY[0] = k0;
            KEY[1] = k1;
            KEY[2] = k2;
            KEY[3] = k3;
        }
    }

    public static ByteBuf encrypt(ByteBuf in, ByteBufAllocator alloc) {
        ensureInit();
        int length = in.readableBytes();
        int padding = BLOCK_SIZE - (length % BLOCK_SIZE);
        int totalSize = length + padding + BLOCK_SIZE;
        ByteBuf out = alloc.buffer(totalSize, totalSize);

        int iv0 = RANDOM.nextInt();
        int iv1 = RANDOM.nextInt();
        int prev0 = iv0;
        int prev1 = iv1;
        int readerIndex = in.readerIndex();

        int fullBlocks = length / BLOCK_SIZE;

        for (int i = 0; i < fullBlocks; i++) {
            int p0 = in.getInt(readerIndex + i * BLOCK_SIZE) ^ prev0;
            int p1 = in.getInt(readerIndex + i * BLOCK_SIZE + 4) ^ prev1;
            long encrypted = teaEnc(p0, p1);
            int e0 = (int)(encrypted >>> 32);
            int e1 = (int) encrypted;
            out.writeInt(e0);
            out.writeInt(e1);
            prev0 = e0;
            prev1 = e1;
        }

        if (length % BLOCK_SIZE != 0 || padding > 0) {
            int a0 = 0;
            int a1 = 0;

            for (int b = 0; b < 4; b++) {
                int pos = fullBlocks * BLOCK_SIZE + b;
                byte value;
                if (pos < length) {
                    value = in.getByte(readerIndex + pos);
                } else {
                    value = (byte) padding;
                }
                a0 = (a0 << 8) | (value & 0xFF);
            }

            for (int b = 0; b < 4; b++) {
                int pos = fullBlocks * BLOCK_SIZE + 4 + b;
                byte value;
                if (pos < length) {
                    value = in.getByte(readerIndex + pos);
                } else {
                    value = (byte) padding;
                }
                a1 = (a1 << 8) | (value & 0xFF);
            }

            long encrypted = teaEnc(a0 ^ prev0, a1 ^ prev1);
            int e0 = (int)(encrypted >>> 32);
            int e1 = (int) encrypted;
            out.writeInt(e0);
            out.writeInt(e1);
        }

        out.writeInt(iv0);
        out.writeInt(iv1);
        in.readerIndex(readerIndex + length);
        return out;
    }

    public static ByteBuf decrypt(ByteBuf in, ByteBufAllocator alloc) {
        ensureInit();
        int readerIndex = in.readerIndex();
        int length = in.readableBytes();

        if (length < BLOCK_SIZE * 2 || length % BLOCK_SIZE != 0) {
            throw new IllegalArgumentException("Invalid encrypted data length");
        }

        int dataLength = length - BLOCK_SIZE;
        int iv0 = in.getInt(readerIndex + dataLength);
        int iv1 = in.getInt(readerIndex + dataLength + 4);
        int prev0 = iv0;
        int prev1 = iv1;
        ByteBuf out = alloc.buffer(dataLength, dataLength);

        for (int i = 0; i < dataLength; i += BLOCK_SIZE) {
            int e0 = in.getInt(readerIndex + i);
            int e1 = in.getInt(readerIndex + i + 4);
            long decrypted = teaDec(e0, e1);
            int d0 = (int)(decrypted >>> 32);
            int d1 = (int) decrypted;
            out.writeInt(d0 ^ prev0);
            out.writeInt(d1 ^ prev1);
            prev0 = e0;
            prev1 = e1;
        }

        int pad = out.getByte(out.writerIndex() - 1) & 0xFF;
        if (pad < 1 || pad > BLOCK_SIZE) {
            out.release();
            throw new IllegalArgumentException("Invalid padding");
        }

        int unpaddedLength = out.writerIndex() - pad;
        ByteBuf res = alloc.buffer(unpaddedLength, unpaddedLength);
        out.getBytes(0, res, unpaddedLength);
        out.release();

        in.readerIndex(readerIndex + length);
        return res;
    }

    private static long teaEnc(int v0, int v1) {
        int sum = 0;
        int k0 = KEY[0];
        int k1 = KEY[1];
        int k2 = KEY[2];
        int k3 = KEY[3];

        for (int i = 0; i < ROUNDS; i++) {
            sum += DELTA;
            v0 += ((v1 << 4) + k0) ^ (v1 + sum) ^ ((v1 >>> 5) + k1);
            v1 += ((v0 << 4) + k2) ^ (v0 + sum) ^ ((v0 >>> 5) + k3);
        }

        long enc = (((long) v0) << 32) | (v1 & 0xFFFFFFFFL);
        return enc;
    }

    private static long teaDec(int v0, int v1) {
        int sum = DELTA * ROUNDS;
        int k0 = KEY[0];
        int k1 = KEY[1];
        int k2 = KEY[2];
        int k3 = KEY[3];

        for (int i = 0; i < ROUNDS; i++) {
            v1 -= ((v0 << 4) + k2) ^ (v0 + sum) ^ ((v0 >>> 5) + k3);
            v0 -= ((v1 << 4) + k0) ^ (v1 + sum) ^ ((v1 >>> 5) + k1);
            sum -= DELTA;
        }

        long dec = (((long) v0) << 32) | (v1 & 0xFFFFFFFFL);
        return dec;
    }

    private static void ensureInit() {
        if (!INIT.get()) {
            throw new IllegalStateException("CryptoUtils not initialized");
        }
    }
}