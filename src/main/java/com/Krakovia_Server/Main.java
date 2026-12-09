package com.Krakovia_Server;

import com.Krakovia_Server.game.map.Word;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;

import java.net.InetSocketAddress;

public class Main {

    private static int port = 8784;

    public static void main(String[] args) throws Exception {
        if (args.length > 1) port = Integer.parseInt(args[1]);

        EventLoopGroup bossGroup = new NioEventLoopGroup(1);
        EventLoopGroup workerGroup = new NioEventLoopGroup();

        Word word = new Word();
        word.addWordMap((byte) 1);

        CryptoUtils.init("0000000000000010".getBytes());

        try {
            ServerBootstrap bootstrap = new ServerBootstrap();
            bootstrap.group(bossGroup, workerGroup)
                    .option(ChannelOption.SO_REUSEADDR, true)
                    .childOption(ChannelOption.TCP_NODELAY, true)
                    .channel(NioServerSocketChannel.class)
                    .localAddress(new InetSocketAddress(port))
                    //IPV6
                    //.localAddress(new InetSocketAddress(Inet6Address.getByName("::"), port))
                    .childHandler(new ServerInitializer(word));

            ChannelFuture f = bootstrap.bind().sync();
            System.out.println("Server start at port: " + port);
            f.channel().closeFuture().sync();
        } finally {
            bossGroup.shutdownGracefully();
            workerGroup.shutdownGracefully();
        }

    }

}