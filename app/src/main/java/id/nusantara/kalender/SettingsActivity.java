package id.nusantara.kalender;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.Toast;

/** Pengaturan tampilan kalender. Perubahannya langsung dipakai saat kembali. */
public class SettingsActivity extends Activity {

    private CheckBox hijri;
    private CheckBox pasaran;
    private CheckBox holidays;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        setTitle(R.string.settings_title);

        Window window = getWindow();
        window.setStatusBarColor(Color.TRANSPARENT);
        window.setNavigationBarColor(Color.TRANSPARENT);
        View decor = window.getDecorView();
        decor.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);

        hijri = findViewById(R.id.option_hijri);
        pasaran = findViewById(R.id.option_pasaran);
        holidays = findViewById(R.id.option_holidays);

        hijri.setChecked(Prefs.getBool(this, Prefs.KEY_SHOW_HIJRI, true));
        pasaran.setChecked(Prefs.getBool(this, Prefs.KEY_SHOW_PASARAN, true));
        holidays.setChecked(Prefs.getBool(this, Prefs.KEY_SHOW_HOLIDAYS, true));

        findViewById(R.id.save_settings).setOnClickListener(v -> {
            Prefs.setBool(this, Prefs.KEY_SHOW_HIJRI, hijri.isChecked());
            Prefs.setBool(this, Prefs.KEY_SHOW_PASARAN, pasaran.isChecked());
            Prefs.setBool(this, Prefs.KEY_SHOW_HOLIDAYS, holidays.isChecked());
            Toast.makeText(this, R.string.settings_saved, Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
