package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Emigram's own switches, kept apart from the messenger's settings. */
public class EmigramConfig {
    public static final String HIDE_READ = "hide_read";
    public static final String HIDE_TYPING = "hide_typing";
    public static final String HIDE_ONLINE = "hide_online";
    public static final String CONFIRM_CALLS = "confirm_calls";
    public static final String CONFIRM_STICKERS = "confirm_stickers";
    public static final String SECONDS = "seconds";
    public static final String TRANSPARENT = "transparent";

    private static SharedPreferences preferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences("emigram", Context.MODE_PRIVATE);
    }

    public static boolean get(String key) {
        boolean def = CONFIRM_CALLS.equals(key) || TRANSPARENT.equals(key);
        return preferences().getBoolean(key, def);
    }

    public static void set(String key, boolean value) {
        preferences().edit().putBoolean(key, value).apply();
    }

    public static float glassAlpha(float original) {
        return get(TRANSPARENT) ? original - 0.2f : original;
    }

    public static String formatTime(long date) {
        if (!get(SECONDS)) {
            return LocaleController.getInstance().getFormatterDay().format(date * 1000);
        }
        String pattern = LocaleController.is24HourFormat ? "HH:mm:ss" : "h:mm:ss a";
        return new SimpleDateFormat(pattern, Locale.getDefault()).format(new Date(date * 1000));
    }

    /** true only the first time for each account, so the channel is offered once */
    public static boolean shouldOfferChannel(long userId) {
        return !preferences().getBoolean("channel_offered_" + userId, false);
    }

    public static void setChannelOffered(long userId) {
        preferences().edit().putBoolean("channel_offered_" + userId, true).apply();
    }
}
