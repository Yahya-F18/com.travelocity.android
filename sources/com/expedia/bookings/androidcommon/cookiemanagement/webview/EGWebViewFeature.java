package com.expedia.bookings.androidcommon.cookiemanagement.webview;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.webkit.C4874e;
import androidx.webkit.C4875f;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieManagementLogger;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.extensions.TryExtensionsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.KCallablesJvm;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGWebViewFeature.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u001c\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\f\u0010\u0014\u001a\u00020\t*\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\n¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/EGWebViewFeature;", "", "appContext", "Landroid/content/Context;", "logger", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;)V", "isWebkitPackageAvailable", "", "()Z", "isWebkitPackageAvailable$delegate", "Lkotlin/Lazy;", "isGetCookieInfoSupported", "isMultiProfileSupported", "logWebViewPackageInfo", "", "logData", "", "", "isEnabled", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGWebViewFeature {
    public static final int $stable = 8;

    @NotNull
    private final Context appContext;

    /* renamed from: isWebkitPackageAvailable$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isWebkitPackageAvailable;

    @NotNull
    private final EGCookieManagementLogger logger;

    public EGWebViewFeature(@NotNull Context appContext, @NotNull EGCookieManagementLogger logger) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.appContext = appContext;
        this.logger = logger;
        this.isWebkitPackageAvailable = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.cookiemanagement.webview.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(EGWebViewFeature.isWebkitPackageAvailable_delegate$lambda$2(this.f47586d));
            }
        });
    }

    private final boolean isEnabled(int i14) {
        return (i14 == 2 || i14 == 3 || i14 == 4) ? false : true;
    }

    private final boolean isWebkitPackageAvailable() {
        return ((Boolean) this.isWebkitPackageAvailable.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isWebkitPackageAvailable_delegate$lambda$2(EGWebViewFeature eGWebViewFeature) throws SecurityException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PackageInfo packageInfoM23262c = C4874e.m23262c(eGWebViewFeature.appContext);
        if (packageInfoM23262c != null) {
            final ApplicationInfo applicationInfo = packageInfoM23262c.applicationInfo;
            Collection collectionM124016a = KClasses.m124016a(Reflection.m123839c(applicationInfo.getClass()));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(collectionM124016a, 10)), 16));
            Iterator it = collectionM124016a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                final KProperty1 kProperty1 = (KProperty1) it.next();
                boolean zM124023a = KCallablesJvm.m124023a(kProperty1);
                KCallablesJvm.m124024b(kProperty1, true);
                Pair pairM122991a = TuplesKt.m122991a(kProperty1.getName(), TryExtensionsKt.tryOrNull(new Function0<Object>() { // from class: com.expedia.bookings.androidcommon.cookiemanagement.webview.EGWebViewFeature$isWebkitPackageAvailable_delegate$lambda$2$lambda$1$$inlined$reflectAllFieldsIntoMap$1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return kProperty1.mo124293p0().call(applicationInfo);
                    }
                }));
                KCallablesJvm.m124024b(kProperty1, zM124023a);
                linkedHashMap2.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (EGWebViewFeatureKt.importantKeys.contains(entry.getKey())) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            Map mapRetainOnlyPrimitivesAndStrings = EGWebViewFeatureKt.retainOnlyPrimitivesAndStrings(linkedHashMap3);
            Bundle metaData = packageInfoM23262c.applicationInfo.metaData;
            Intrinsics.checkNotNullExpressionValue(metaData, "metaData");
            Map mapRetainOnlyPrimitivesAndStrings2 = EGWebViewFeatureKt.retainOnlyPrimitivesAndStrings(EGWebViewFeatureKt.toMap(metaData));
            String str = (String) mapRetainOnlyPrimitivesAndStrings.get("primaryCpuAbi");
            boolean zOrFalse = BoolExtensionsKt.orFalse(str != null ? Boolean.valueOf(C41405k.m130413P(str, "arm64", false, 2, null)) : null);
            int applicationEnabledSetting = eGWebViewFeature.appContext.getPackageManager().getApplicationEnabledSetting(packageInfoM23262c.packageName);
            if (!zOrFalse || !eGWebViewFeature.isEnabled(applicationEnabledSetting)) {
                EGWebViewFeatureKt.populateFrom(linkedHashMap, mapRetainOnlyPrimitivesAndStrings, applicationEnabledSetting, mapRetainOnlyPrimitivesAndStrings2);
            }
            boolValueOf = Boolean.valueOf(zOrFalse && eGWebViewFeature.isEnabled(applicationEnabledSetting));
        }
        boolean zOrFalse2 = BoolExtensionsKt.orFalse(boolValueOf);
        if (!zOrFalse2) {
            eGWebViewFeature.logWebViewPackageInfo(linkedHashMap);
        }
        return zOrFalse2;
    }

    private final void logWebViewPackageInfo(Map<String, String> logData) {
        EGCookieManagementLogger.logErrorEvent$default(this.logger, "IncompatibleWebviewState", logData, null, 4, null);
    }

    public final boolean isGetCookieInfoSupported() {
        return isWebkitPackageAvailable() && C4875f.m23268a("GET_COOKIE_INFO");
    }

    public final boolean isMultiProfileSupported() {
        return isWebkitPackageAvailable() && C4875f.m23268a("MULTI_PROFILE");
    }
}
