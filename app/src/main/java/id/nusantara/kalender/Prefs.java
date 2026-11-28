package id.nusantara.kalender;

import android.content.Context;
import android.content.SharedPreferences;

import java.time.LocalDate;

/** Penyimpanan lokal sederhana untuk preferensi dan catatan per tanggal. */
public final class Prefs {

    public static final String NAME = "kalender_nusantara_prefs";

    public static final String KEY_SHOW_HIJRI = "show_hijri";
    public static final String KEY_SHOW_PASARAN = "show_pasaran";
    public static final String KEY_SHOW_HOLIDAYS = "show_holidays";

    private Prefs() {
    }

    private static SharedPreferences get(Context context) {
        return context.getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }

    public static boolean getBool(Context context, String key, boolean fallback) {
        return get(context).getBoolean(key, fallback);
    }

    public static void setBool(Context context, String key, boolean value) {
        get(context).edit().putBoolean(key, value).apply();
    }

    private static String noteKey(LocalDate date) {
        return "note_" + date.toString();
    }

    public static String getNote(Context context, LocalDate date) {
        String note = get(context).getString(noteKey(date), "");
        return note == null ? "" : note;
    }

    public static boolean hasNote(Context context, LocalDate date) {
        String note = getNote(context, date);
        return !note.trim().isEmpty();
    }

    public static void saveNote(Context context, LocalDate date, String note) {
        get(context).edit().putString(noteKey(date), note).apply();
    }

    public static void deleteNote(Context context, LocalDate date) {
        get(context).edit().remove(noteKey(date)).apply();
    }
}
