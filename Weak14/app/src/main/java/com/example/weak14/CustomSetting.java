package com.example.weak14;

import android.graphics.Color;
import android.os.Bundle;
import android.preference.CheckBoxPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;

public class CustomSetting extends PreferenceActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        addPreferencesFromResource(R.xml.settings);

        MyApplication application = (MyApplication) getApplication();

        ListPreference background = (ListPreference) findPreference("color");
        if (background != null) {
            background.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() {
                @Override
                public boolean onPreferenceChange(Preference preference, Object newValue) {
                    String values = (String) newValue;
                    int index = background.findIndexOfValue(values);
                    application.getLayout().setBackgroundColor(
                            Color.parseColor((String)
                                    background.getEntryValues()[index]));
                    return true;
                }
            });
        }
        CheckBoxPreference boxPreference = (CheckBoxPreference) findPreference("auto");
        if (boxPreference != null) {
            boxPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() {
                @Override
                public boolean onPreferenceChange(Preference preference, Object newValue) {
                    application.getCheckBox()
                            .setChecked(boxPreference.isChecked());
                    return true;
                }
            });
        }
    }
}
