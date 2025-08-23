package com.expedia.bookings.services.crash;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashReport.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/services/crash/CrashContext;", "", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "", "appName", Constants.APP_VERSION_COOKIE, C20314k.a.f69530b, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDuaid", "()Ljava/lang/String;", "getAppName", "getAppVersion", "getPlatform", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CrashContext {

    @InterfaceC55851c("app_name")
    @NotNull
    private final String appName;

    @InterfaceC55851c(C20314k.a.f69545q)
    @NotNull
    private final String appVersion;

    @InterfaceC55851c("device_user_agent_id")
    @NotNull
    private final String duaid;
    private final String platform;

    public CrashContext(@NotNull String duaid, @NotNull String appName, @NotNull String appVersion, String str) {
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.duaid = duaid;
        this.appName = appName;
        this.appVersion = appVersion;
        this.platform = str;
    }

    public static /* synthetic */ CrashContext copy$default(CrashContext crashContext, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = crashContext.duaid;
        }
        if ((i14 & 2) != 0) {
            str2 = crashContext.appName;
        }
        if ((i14 & 4) != 0) {
            str3 = crashContext.appVersion;
        }
        if ((i14 & 8) != 0) {
            str4 = crashContext.platform;
        }
        return crashContext.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    public final CrashContext copy(@NotNull String duaid, @NotNull String appName, @NotNull String appVersion, String platform) {
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        return new CrashContext(duaid, appName, appVersion, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrashContext)) {
            return false;
        }
        CrashContext crashContext = (CrashContext) other;
        return Intrinsics.m123810e(this.duaid, crashContext.duaid) && Intrinsics.m123810e(this.appName, crashContext.appName) && Intrinsics.m123810e(this.appVersion, crashContext.appVersion) && Intrinsics.m123810e(this.platform, crashContext.platform);
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getDuaid() {
        return this.duaid;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public int hashCode() {
        int iHashCode = ((((this.duaid.hashCode() * 31) + this.appName.hashCode()) * 31) + this.appVersion.hashCode()) * 31;
        String str = this.platform;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "CrashContext(duaid=" + this.duaid + ", appName=" + this.appName + ", appVersion=" + this.appVersion + ", platform=" + this.platform + ")";
    }
}
