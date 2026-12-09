package com.Krakovia_Server;

import com.Krakovia_Server.game.map.LoadMap;
import com.Krakovia_Server.handler.IdleTimeoutHandler;
import com.Krakovia_Server.handler.ServerHandler;
import com.Krakovia_Server.game.map.Word;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.timeout.IdleStateHandler;

import java.util.concurrent.TimeUnit;

public class ServerInitializer extends ChannelInitializer<SocketChannel> {

    private final Word WORD;

    public ServerInitializer(Word word) {
        this.WORD = word;
        LoadMap loadMap = new LoadMap();
    }

    @Override
    protected void initChannel(SocketChannel ch) {
        ch.pipeline().addLast(new PacketEncryptDecoder());
        ch.pipeline().addLast(new PacketFrameDecode());
        ch.pipeline().addLast(new PacketEncryptEncoder());
        ch.pipeline().addLast("idleStateHandler", new IdleStateHandler(15, 0, 0, TimeUnit.SECONDS));
        ch.pipeline().addLast("idleTimeoutHandler", new IdleTimeoutHandler());
        ch.pipeline().addLast(new ServerHandler(WORD));
    }
}