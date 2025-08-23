package com.expedia.bookings.androidcommon.utils;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.appcompat.app.AbstractC1565g;
import androidx.core.app.C3739i;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleLocale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleLocaleExtensionsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33550h;

/* compiled from: AppLocalesManager.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AppLocalesManager;", "", "<init>", "()V", "setupApplicationLocales", "Landroid/content/Context;", "context", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "setApplicationLocale", C20314k.a.f69542n, "Ljava/util/Locale;", "getApplicationLocale", "getLocaleManager", "Landroid/app/LocaleManager;", "getLocaleForPointOfSale", "getSavedLocale", "getCurrentDeviceLocale", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AppLocalesManager {
    public static final int $stable = 0;

    @NotNull
    public static final AppLocalesManager INSTANCE = new AppLocalesManager();

    private AppLocalesManager() {
    }

    @JvmStatic
    public static final Locale getApplicationLocale(@NotNull Context context) {
        LocaleList applicationLocales;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 33) {
            return AbstractC1565g.m5049q().m99662c(0);
        }
        LocaleManager localeManager = INSTANCE.getLocaleManager(context);
        if (localeManager == null || (applicationLocales = localeManager.getApplicationLocales()) == null) {
            return null;
        }
        return applicationLocales.get(0);
    }

    private final Locale getCurrentDeviceLocale(Context context) {
        Locale localeM99662c = C3739i.m16270d(context).m99662c(0);
        if (localeM99662c != null) {
            return localeM99662c;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return locale;
    }

    private final Locale getLocaleForPointOfSale(Context context, IPointOfSale pointOfSale) {
        Locale locale;
        Locale savedLocale = getSavedLocale(context);
        if (savedLocale != null) {
            PointOfSaleLocale posLocale = pointOfSale.getPosLocale(savedLocale);
            Intrinsics.checkNotNullExpressionValue(posLocale, "getPosLocale(...)");
            locale = PointOfSaleLocaleExtensionsKt.getLocale(posLocale);
        } else {
            locale = null;
        }
        boolean zM123810e = Intrinsics.m123810e(savedLocale != null ? savedLocale.getLanguage() : null, locale != null ? locale.getLanguage() : null);
        if (locale != null && zM123810e) {
            return locale;
        }
        PointOfSaleLocale posLocale2 = pointOfSale.getPosLocale(getCurrentDeviceLocale(context));
        Intrinsics.checkNotNullExpressionValue(posLocale2, "getPosLocale(...)");
        return PointOfSaleLocaleExtensionsKt.getLocale(posLocale2);
    }

    private final LocaleManager getLocaleManager(Context context) {
        return C10649k.m40582a(context.getSystemService(C10648j.m40581a()));
    }

    private final Locale getSavedLocale(Context context) {
        String str = SettingUtils.get(context, C10001R.string.preference_point_of_sale_language_tag_key, (String) null);
        if (str != null) {
            return Locale.forLanguageTag(str);
        }
        return null;
    }

    private final Context setApplicationLocale(Context context, Locale locale) {
        if (!Intrinsics.m123810e(locale, getApplicationLocale(context))) {
            Locale.setDefault(locale);
            if (Build.VERSION.SDK_INT < 33) {
                C33550h c33550hM99658a = C33550h.m99658a(locale);
                Intrinsics.checkNotNullExpressionValue(c33550hM99658a, "create(...)");
                AbstractC1565g.m5038O(c33550hM99658a);
                Configuration configuration = new Configuration(context.getResources().getConfiguration());
                configuration.setLocale(locale);
                Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
                Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
                return contextCreateConfigurationContext;
            }
            LocaleList localeList = new LocaleList(locale);
            LocaleManager localeManager = getLocaleManager(context);
            if (localeManager != null) {
                localeManager.setApplicationLocales(localeList);
            }
        }
        return context;
    }

    @NotNull
    public final Context setupApplicationLocales(@NotNull Context context, @NotNull IPointOfSale pointOfSale) {
        Context applicationLocale;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Locale localeForPointOfSale = getLocaleForPointOfSale(context, pointOfSale);
        return (localeForPointOfSale == null || (applicationLocale = INSTANCE.setApplicationLocale(context, localeForPointOfSale)) == null) ? context : applicationLocale;
    }
}
