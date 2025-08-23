package com.salesforce.marketingcloud.registration;

import android.os.Build;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.registration.f */
/* loaded from: classes11.dex */
public final class C20264f {

    /* renamed from: a */
    @NotNull
    private final String f69394a;

    /* renamed from: b */
    @NotNull
    private final String f69395b;

    /* renamed from: c */
    @NotNull
    private final String f69396c;

    /* renamed from: d */
    @NotNull
    private final String f69397d;

    /* renamed from: e */
    @NotNull
    private final String f69398e;

    /* renamed from: f */
    @NotNull
    private final String f69399f;

    /* renamed from: g */
    @NotNull
    private final String f69400g;

    public C20264f(@NotNull String deviceId, @NotNull String appId, @NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.f69394a = deviceId;
        this.f69395b = appId;
        this.f69396c = appVersion;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.ENGLISH, "%s %s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        this.f69397d = str;
        this.f69398e = "Android";
        String str2 = Build.VERSION.RELEASE;
        this.f69399f = str2 == null ? "Unknown Release" : str2;
        String sdkVersionName = MarketingCloudSdk.getSdkVersionName();
        Intrinsics.checkNotNullExpressionValue(sdkVersionName, "getSdkVersionName(...)");
        this.f69400g = sdkVersionName;
    }

    @NotNull
    /* renamed from: a */
    public final String m58691a() {
        return this.f69394a;
    }

    @NotNull
    /* renamed from: b */
    public final String m58692b() {
        return this.f69395b;
    }

    @NotNull
    /* renamed from: c */
    public final String m58693c() {
        return this.f69396c;
    }

    @NotNull
    /* renamed from: d */
    public final String m58694d() {
        return this.f69395b;
    }

    @NotNull
    /* renamed from: e */
    public final String m58695e() {
        return this.f69396c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20264f)) {
            return false;
        }
        C20264f c20264f = (C20264f) obj;
        return Intrinsics.m123810e(this.f69394a, c20264f.f69394a) && Intrinsics.m123810e(this.f69395b, c20264f.f69395b) && Intrinsics.m123810e(this.f69396c, c20264f.f69396c);
    }

    @NotNull
    /* renamed from: f */
    public final String m58696f() {
        return this.f69394a;
    }

    @NotNull
    /* renamed from: g */
    public final String m58697g() {
        return this.f69397d;
    }

    @NotNull
    /* renamed from: h */
    public final String m58698h() {
        return this.f69398e;
    }

    public int hashCode() {
        return (((this.f69394a.hashCode() * 31) + this.f69395b.hashCode()) * 31) + this.f69396c.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final String m58699i() {
        return this.f69399f;
    }

    @NotNull
    /* renamed from: j */
    public final String m58700j() {
        return this.f69400g;
    }

    @NotNull
    public String toString() {
        return "RegistrationMeta(deviceId=" + this.f69394a + ", appId=" + this.f69395b + ", appVersion=" + this.f69396c + ")";
    }

    @NotNull
    /* renamed from: a */
    public final C20264f m58690a(@NotNull String deviceId, @NotNull String appId, @NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        return new C20264f(deviceId, appId, appVersion);
    }

    /* renamed from: a */
    public static /* synthetic */ C20264f m58689a(C20264f c20264f, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = c20264f.f69394a;
        }
        if ((i14 & 2) != 0) {
            str2 = c20264f.f69395b;
        }
        if ((i14 & 4) != 0) {
            str3 = c20264f.f69396c;
        }
        return c20264f.m58690a(str, str2, str3);
    }
}
