package com.Krakovia_Server;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;

import java.util.List;

public class PacketFrameDecode extends ByteToMessageDecoder {

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        while (in.readableBytes() >= 2) {
            in.markReaderIndex();

            int packetSize = in.readUnsignedShort();

            if (packetSize <= 0) {
                System.err.println("Invalid packet size: " + packetSize);
                ctx.close();
                return;
            }

            if (in.readableBytes() < packetSize) {
                in.resetReaderIndex();

                //System.out.println("Packet (FRAME) size too small. Waiting for more packets");
                return;
            }

            ByteBuf packetBuf = in.readBytes(packetSize);

            out.add(packetBuf);

            //TODO: REMOVER LOG SÓ DE TESTE
            //System.out.println("msg: " + in.readableBytes());
        }

    }

}
