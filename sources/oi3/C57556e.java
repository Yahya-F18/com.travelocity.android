package oi3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: CustomTabUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u0006R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000e"}, m122960d2 = {"Loi3/e;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "developerDefinedRedirectURI", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "[Ljava/lang/String;", "CHROME_PACKAGES", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.e */
/* loaded from: classes8.dex */
public final class C57556e {

    /* renamed from: a */
    @NotNull
    public static final C57556e f228777a = new C57556e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String[] CHROME_PACKAGES = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    @JvmStatic
    /* renamed from: a */
    public static final String m179854a() {
        if (C72602a.m228783d(C57556e.class)) {
            return null;
        }
        try {
            Context contextM49442l = C18749v.m49442l();
            List<ResolveInfo> listQueryIntentServices = contextM49442l.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "context.packageManager.queryIntentServices(serviceIntent, 0)");
            HashSet hashSetM123236V0 = ArraysKt___ArraysKt.m123236V0(CHROME_PACKAGES);
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && hashSetM123236V0.contains(serviceInfo.packageName)) {
                    return serviceInfo.packageName;
                }
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57556e.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final String m179855b() {
        if (C72602a.m228783d(C57556e.class)) {
            return null;
        }
        try {
            return Intrinsics.m123821p("fbconnect://cct.", C18749v.m49442l().getPackageName());
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57556e.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final String m179856c(@NotNull String developerDefinedRedirectURI) {
        if (C72602a.m228783d(C57556e.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(developerDefinedRedirectURI, "developerDefinedRedirectURI");
            C57571l0 c57571l0 = C57571l0.f228865a;
            return C57571l0.m179995d(C18749v.m49442l(), developerDefinedRedirectURI) ? developerDefinedRedirectURI : C57571l0.m179995d(C18749v.m49442l(), m179855b()) ? m179855b() : "";
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57556e.class);
            return null;
        }
    }
}
