package com.Krakovia_Server.handler;

import com.Krakovia_Server.handler.opcode.OpcodeHandlerReceived;
import com.Krakovia_Server.PlayerSession;
import com.Krakovia_Server.game.map.Word;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelId;
import io.netty.channel.SimpleChannelInboundHandler;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

public class ServerHandler extends SimpleChannelInboundHandler<ByteBuf> {
    public static final ConcurrentHashMap<ChannelId, PlayerSession> sessions = new ConcurrentHashMap<>();
    private final OpcodeHandlerReceived opcodeHandlerReceived;

    public ServerHandler(Word word) {
        this.opcodeHandlerReceived = new OpcodeHandlerReceived(word);
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        System.out.println("Sessions: " + sessions.size());
        PlayerSession session = new PlayerSession(ctx.channel());
        sessions.put(ctx.channel().id(), session);

        System.out.println("New user connected: " + ctx.channel().remoteAddress());
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, ByteBuf msg) {
        short opcode = msg.readUnsignedByte();

        opcodeHandlerReceived.processOpcode(sessions.get(ctx.channel().id()), opcode, msg);
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) {
        System.out.println("User disconnected (channelInactive): " + ctx.channel().remoteAddress());
        opcodeHandlerReceived.disconnectLeaveMap(sessions.get(ctx.channel().id()));
        sessions.remove(ctx.channel().id());
        ctx.close();
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        System.err.println("User disconnected (exceptionCaught): " + cause.getMessage());
        opcodeHandlerReceived.disconnectLeaveMap(sessions.get(ctx.channel().id()));
        sessions.remove(ctx.channel().id());
        ctx.close();
    }
    @Override
    public void handlerRemoved(ChannelHandlerContext ctx) {
        System.err.println("User disconnected (handlerRemoved)");
        opcodeHandlerReceived.disconnectLeaveMap(sessions.get(ctx.channel().id()));
        sessions.remove(ctx.channel().id());
        ctx.close();
    }

    public static Collection<PlayerSession> getSessions() {
        return sessions.values();
    }

}