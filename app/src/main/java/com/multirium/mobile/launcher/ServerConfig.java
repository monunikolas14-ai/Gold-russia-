package com.multirium.mobile.launcher;

public final class ServerConfig {
    public static final int SERVER_1_ID = 1;
    public static final String SERVER_1_NAME = "Brevo";
    public static final String SERVER_1_IP = "188.127.241.74";
    public static final int SERVER_1_PORT = 2924;

    public static final int SERVER_2_ID = 2;
    public static final String SERVER_2_NAME = "BBJ";
    public static final String SERVER_2_IP = "188.127.241.74";
    public static final int SERVER_2_PORT = 3568;

    private ServerConfig() {
    }

    public static ServerConfigEntry get(int serverId) {
        if (serverId == SERVER_2_ID) {
            return new ServerConfigEntry(
                    SERVER_2_ID,
                    SERVER_2_NAME,
                    SERVER_2_IP,
                    SERVER_2_PORT
            );
        }

        return new ServerConfigEntry(
                SERVER_1_ID,
                SERVER_1_NAME,
                SERVER_1_IP,
                SERVER_1_PORT
        );
    }

    public static final class ServerConfigEntry {
        public final int id;
        public final String name;
        public final String ip;
        public final int port;

        private ServerConfigEntry(int id, String name, String ip, int port) {
            this.id = id;
            this.name = name;
            this.ip = ip;
            this.port = port;
        }
    }
}
