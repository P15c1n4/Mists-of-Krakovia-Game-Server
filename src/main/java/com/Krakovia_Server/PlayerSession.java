package com.Krakovia_Server;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;

public class PlayerSession {
    private final Channel channel;
    private int userId;
    private long ticketId;
    private String userName;

    private byte mapId;
    private long characterId;

    private long lastPingTime = System.currentTimeMillis();

    public PlayerSession(Channel channel) {
        this.channel = channel;
    }

    public void sendSafe(ByteBuf packet) {
        if (channel.isActive()) {
            channel.eventLoop().execute(() -> channel.writeAndFlush(packet));
        } else {
            System.err.println("Error sending packet (Session Safe Packet): " + userId);
            packet.release();
        }
    }

    public Channel getChannel() {
        return channel;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void updateLastPing() {
        lastPingTime = System.currentTimeMillis();
    }

    public long getLastPingTime() {
        return lastPingTime;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public long getTicketId() {
        return ticketId;
    }

    public void setTicketId(long ticketId) {
        this.ticketId = ticketId;
    }

    public byte getMapId() {
        return mapId;
    }

    public void setMapId(byte mapId) {
        this.mapId = mapId;
    }

    public long getCharacterId() {
        return characterId;
    }

    public void setCharacterId(long characterId) {
        this.characterId = characterId;
    }

    public ByteBufAllocator alloc(){
        return  channel.alloc();
    }



}