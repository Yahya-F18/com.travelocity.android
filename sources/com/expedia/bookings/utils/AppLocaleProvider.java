package com.expedia.bookings.utils;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import java.util.Locale;
import kotlin.Metadata;

/* compiled from: AppLocaleProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/utils/AppLocaleProvider;", "Lcom/expedia/bookings/utils/AppLocaleSource;", "<init>", "()V", "getAppLocale", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppLocaleProvider implements AppLocaleSource {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.utils.AppLocaleSource
    public String getAppLocale() {
        LocaleList locales;
        Resources system = Resources.getSystem();
        Configuration configuration = system != null ? system.getConfiguration() : null;
        Locale locale = (configuration == null || (locales = configuration.getLocales()) == null) ? null : locales.get(0);
        String language = locale != null ? locale.getLanguage() : null;
        String country = locale != null ? locale.getCountry() : null;
        if ((language == null || language.length() == 0) && (country == null || country.length() == 0)) {
            return null;
        }
        return language + "_" + country;
    }
}
