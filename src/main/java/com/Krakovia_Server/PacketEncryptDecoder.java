package com.Krakovia_Server;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

public class PacketEncryptDecoder extends ByteToMessageDecoder {

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        if (in.readableBytes() < 2) return;

        in.markReaderIndex();

        int packetSize = in.readUnsignedShort();

        if (packetSize <= 0) {
            System.err.println("Invalid packet size: " + packetSize);
            //ctx.close();
            return;
        }

        if (in.readableBytes() < packetSize) {
            in.resetReaderIndex();
            //System.out.println("Packet (DECRYPTER) size too small. Waiting for more packets");
            return;
        }

        ByteBuf encrypted = in.readBytes(packetSize);
        try {
            ByteBuf decrypted = CryptoUtils.decrypt(encrypted, ctx.alloc());
            out.add(decrypted);

        } catch (IllegalArgumentException e) {
            System.err.println("Error decrypting message: " + e.getMessage());

        } finally {
            encrypted.release();
        }
    }
}