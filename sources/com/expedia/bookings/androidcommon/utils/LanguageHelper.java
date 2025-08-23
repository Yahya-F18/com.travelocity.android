package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import com.expedia.bookings.androidcommon.C10001R;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LanguageHelper.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J$\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J$\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/LanguageHelper;", "", "<init>", "()V", "initLangSetup", "", "context", "Landroid/content/Context;", "revertToDefault", "setAppLocale", "lang", "", "region", "load", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LanguageHelper {
    public static final int $stable = 0;

    @NotNull
    public static final LanguageHelper INSTANCE = new LanguageHelper();

    private LanguageHelper() {
    }

    @JvmStatic
    public static final void initLangSetup(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (SettingUtils.contains(context, context.getString(C10001R.string.preference_which_lang_to_use_key))) {
            String str = SettingUtils.get(context, context.getString(C10001R.string.preference_which_lang_to_use_key), "");
            Intrinsics.m123812g(str);
            if (!StringsKt.m130301U(str, "_", false, 2, null)) {
                load$default(INSTANCE, context, str, null, 4, null);
            } else {
                List listSplit$default = StringsKt.split$default(str, new String[]{"_"}, false, 0, 6, null);
                INSTANCE.load(context, (String) listSplit$default.get(0), (String) listSplit$default.get(1));
            }
        }
    }

    private final void load(Context context, String lang, String region) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        if (region == null || StringsKt.m130339n0(region)) {
            Locale.setDefault(new Locale(lang));
        } else {
            Locale.setDefault(new Locale(lang, region));
        }
        configuration.setLocale(Locale.getDefault());
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public static /* synthetic */ void load$default(LanguageHelper languageHelper, Context context, String str, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = "";
        }
        languageHelper.load(context, str, str2);
    }

    @JvmStatic
    public static final void revertToDefault(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SettingUtils.remove(context, context.getString(C10001R.string.preference_which_lang_to_use_key));
    }

    @JvmStatic
    public static final void setAppLocale(@NotNull Context context, @NotNull String lang, String region) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (TextUtils.isEmpty(lang)) {
            return;
        }
        if (TextUtils.isEmpty(region)) {
            str = lang;
        } else {
            str = lang + "_" + region;
        }
        SettingUtils.save(context, context.getString(C10001R.string.preference_which_lang_to_use_key), str);
        INSTANCE.load(context, lang, region);
    }

    public static /* synthetic */ void setAppLocale$default(Context context, String str, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = "";
        }
        setAppLocale(context, str, str2);
    }
}
