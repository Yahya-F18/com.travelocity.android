package com.expedia.bookings.androidcommon.utils.chromestab;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.extensions.TiramisuExtensionsKt;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p499p.C59133d;

/* compiled from: ChromeTabsHelper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getPackageNameToUse", "context", "Landroid/content/Context;", "showInfoInChromeTab", "", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ChromeTabsHelper {
    public static final int $stable = 0;
    private static String packageNameToUse;

    @NotNull
    private final String url;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String CHROME_PACKAGE = "com.android.chrome";

    /* compiled from: ChromeTabsHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper$Companion;", "", "<init>", "()V", "packageNameToUse", "", "getPackageNameToUse", "()Ljava/lang/String;", "setPackageNameToUse", "(Ljava/lang/String;)V", "CHROME_PACKAGE", "getCHROME_PACKAGE", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getCHROME_PACKAGE() {
            return ChromeTabsHelper.CHROME_PACKAGE;
        }

        public final String getPackageNameToUse() {
            return ChromeTabsHelper.packageNameToUse;
        }

        public final void setPackageNameToUse(String str) {
            ChromeTabsHelper.packageNameToUse = str;
        }

        private Companion() {
        }
    }

    public ChromeTabsHelper(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
    }

    private final String getPackageNameToUse(Context context) {
        String str = packageNameToUse;
        if (str != null) {
            return str;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(Constants.HTTPS_PREFIX));
        Intrinsics.m123812g(packageManager);
        List<ResolveInfo> listQueryIntentActivitiesWrapper = TiramisuExtensionsKt.queryIntentActivitiesWrapper(packageManager, intent);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentActivitiesWrapper) {
            Intent intent2 = new Intent();
            intent2.setAction("android.support.customtabs.action.CustomTabsService");
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (TiramisuExtensionsKt.resolveServiceWrapper(packageManager, intent2) != null) {
                String packageName = resolveInfo.activityInfo.packageName;
                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                if (TiramisuExtensionsKt.applicationInfoWrapper(packageManager, packageName).enabled) {
                    arrayList.add(resolveInfo.activityInfo.packageName);
                }
            }
        }
        if (arrayList.isEmpty()) {
            packageNameToUse = null;
        } else if (arrayList.size() == 1) {
            packageNameToUse = (String) arrayList.get(0);
        } else {
            String str2 = CHROME_PACKAGE;
            if (arrayList.contains(str2)) {
                packageNameToUse = str2;
            }
        }
        return packageNameToUse;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void showInfoInChromeTab(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageNameToUse2 = getPackageNameToUse(context);
        try {
            if (packageNameToUse2 == null) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.url)));
                return;
            }
            C59133d c59133dM185043b = new C59133d.b().m185042a().m185048g(true).m185043b();
            Intrinsics.checkNotNullExpressionValue(c59133dM185043b, "build(...)");
            c59133dM185043b.f235130a.setPackage(packageNameToUse2);
            c59133dM185043b.m185040a(context, Uri.parse(this.url));
        } catch (ActivityNotFoundException e14) {
            Log.m40555e(e14.toString());
        }
    }
}
