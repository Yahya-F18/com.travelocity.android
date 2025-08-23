package com.expedia.android.foundation.remotelogger.initialization;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import com.expedia.android.foundation.remotelogger.BuildConfig;
import com.expedia.android.foundation.remotelogger.model.GlobalProperties;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalPropertiesUtil.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/initialization/GlobalPropertiesUtil;", "", "()V", "obtainGlobalProperties", "Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;", "context", "Landroid/content/Context;", "populateGlobalProperties", "", "globalProperties", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GlobalPropertiesUtil {

    @NotNull
    public static final GlobalPropertiesUtil INSTANCE = new GlobalPropertiesUtil();

    private GlobalPropertiesUtil() {
    }

    @NotNull
    public final GlobalProperties obtainGlobalProperties(@NotNull Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProperties globalProperties = new GlobalProperties();
        populateGlobalProperties(context, globalProperties);
        return globalProperties;
    }

    public final void populateGlobalProperties(@NotNull Context context, @NotNull GlobalProperties globalProperties) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(globalProperties, "globalProperties");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        String string = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        String str = packageInfo.versionName;
        Intrinsics.checkNotNullExpressionValue(str, "packageInfo.versionName");
        globalProperties.setApp(new GlobalProperties.App(string, packageName, str, packageInfo.versionCode));
        String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(contentResolve…ttings.Secure.ANDROID_ID)");
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String PRODUCT = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        String string3 = Resources.getSystem().getConfiguration().locale.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "getSystem().configuration.locale.toString()");
        String id4 = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id4, "getDefault().id");
        globalProperties.setDevice(new GlobalProperties.Device(string2, MANUFACTURER, MODEL, PRODUCT, null, RELEASE, string3, id4, 16, null));
        globalProperties.setRemoteLoggerSdk(new GlobalProperties.RemoteLoggerSdk(BuildConfig.REMOTE_LOGGER_SDK_VERSION_NAME, 6));
    }
}
