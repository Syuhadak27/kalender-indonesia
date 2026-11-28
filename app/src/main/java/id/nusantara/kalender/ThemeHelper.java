package id.nusantara.kalender;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;

/**
 * Pilihan tema: AUTO mengikuti sistem, LIGHT memaksa terang, DARK memaksa gelap.
 * Warna diambil dari values/colors.xml (terang) dan values-night/colors.xml (gelap).
 */
public final class ThemeHelper {

    public static final int AUTO = 0;
    public static final int LIGHT = 1;
    public static final int DARK = 2;

    private ThemeHelper() {
    }

    /** Panggil SEBELUM super.onCreate(). */
    public static void apply(Activity activity) {
        int mode = mode(activity);
        Resources resources = activity.getResources();
        Configuration config = new Configuration(resources.getConfiguration());
        int night = config.uiMode & Configuration.UI_MODE_NIGHT_MASK;

        if (mode != AUTO) {
            int wanted = mode == DARK
                    ? Configuration.UI_MODE_NIGHT_YES
                    : Configuration.UI_MODE_NIGHT_NO;
            config.uiMode = (config.uiMode & ~Configuration.UI_MODE_NIGHT_MASK) | wanted;
            resources.updateConfiguration(config, resources.getDisplayMetrics());
            night = wanted;
        }
        activity.setTheme(night == Configuration.UI_MODE_NIGHT_YES
                ? R.style.AppThemeDark : R.style.AppTheme);
    }

    /** Apakah tampilan gelap yang sedang efektif (dipakai untuk mendeteksi perubahan). */
    public static boolean isDark(Context context) {
        int mode = mode(context);
        if (mode == DARK) return true;
        if (mode == LIGHT) return false;
        int night = context.getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK;
        return night == Configuration.UI_MODE_NIGHT_YES;
    }

    public static int mode(Context context) {
        return Prefs.getInt(context, Prefs.KEY_THEME, AUTO);
    }
}
