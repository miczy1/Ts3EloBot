package miczy.elo.bot;

import com.github.theholywaffle.teamspeak3.TS3Api;
import com.github.theholywaffle.teamspeak3.TS3Config;
import com.github.theholywaffle.teamspeak3.TS3Query;
import com.github.theholywaffle.teamspeak3.api.event.TS3EventAdapter;
import com.github.theholywaffle.teamspeak3.api.event.TextMessageEvent;
import okhttp3.OkHttpClient;

public class EloBot {
    private static final OkHttpClient httpClient = new OkHttpClient();

    public static void main(String[] args) {
        TS3Config config = new TS3Config();
        config.setHost("127.0.0.1");

        TS3Query query = new TS3Query(config);
        query.connect();
        TS3Api api = query.getApi();

        api.login("serveradmin", "serveradmin");
        api.selectVirtualServerById(1);
        api.setNickname("EloBot");

        api.registerAllEvents();
        System.out.println("EloBot is ready!");

        api.addTS3Listeners(new TS3EventAdapter() {
            @Override
            public void onTextMessage(TextMessageEvent e) {
                String message = e.getMessage().trim();

                if (message.startsWith("!elo ") && e.getInvokerId() != api.whoAmI().getId()) {
                    String[] parts = message.split(" ");
                    if (parts.length >= 2) {
                        String nick = parts[1];

                        new Thread(() -> {
                            String stats = fetchStatsFromApi(nick);
                            api.sendChannelMessage("Stats for [b]" + nick + "[/b]: " + stats);
                        }).start();
                    }
                }
            }
        });
    }

    private static String fetchStatsFromApi(String nick) {

    }
}
