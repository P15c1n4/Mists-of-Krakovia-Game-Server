package com.Krakovia_Server;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class PacketEncryptEncoder extends MessageToByteEncoder<ByteBuf> {

    @Override
    protected void encode(ChannelHandlerContext ctx, ByteBuf msg, ByteBuf out) throws Exception {

        ByteBuf encrypted = CryptoUtils.encrypt(msg, ctx.alloc());

        try {
            out.writeShort(encrypted.readableBytes());
            out.writeBytes(encrypted);
        } finally {
            encrypted.release();
        }
    }
}