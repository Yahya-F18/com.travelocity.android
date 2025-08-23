package com.expedia.performance.analytics.collector.p136v2.model;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStreamCollectorRequestV2.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J[\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorContextV2;", "", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "", "viewId", "viewName", Constants.APP_VERSION_COOKIE, "rumInstanceId", "launchScenario", "launchMethod", "launchState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDuaid", "()Ljava/lang/String;", "getViewId", "getViewName", "getAppVersion", "getRumInstanceId", "getLaunchScenario", "getLaunchMethod", "getLaunchState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DataStreamCollectorContextV2 {

    @NotNull
    private final String appVersion;

    @NotNull
    private final String duaid;

    @NotNull
    private final String launchMethod;

    @NotNull
    private final String launchScenario;

    @NotNull
    private final String launchState;

    @NotNull
    private final String rumInstanceId;
    private final String viewId;

    @NotNull
    private final String viewName;

    public DataStreamCollectorContextV2(@NotNull String duaid, String str, @NotNull String viewName, @NotNull String appVersion, @NotNull String rumInstanceId, @NotNull String launchScenario, @NotNull String launchMethod, @NotNull String launchState) {
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(rumInstanceId, "rumInstanceId");
        Intrinsics.checkNotNullParameter(launchScenario, "launchScenario");
        Intrinsics.checkNotNullParameter(launchMethod, "launchMethod");
        Intrinsics.checkNotNullParameter(launchState, "launchState");
        this.duaid = duaid;
        this.viewId = str;
        this.viewName = viewName;
        this.appVersion = appVersion;
        this.rumInstanceId = rumInstanceId;
        this.launchScenario = launchScenario;
        this.launchMethod = launchMethod;
        this.launchState = launchState;
    }

    public static /* synthetic */ DataStreamCollectorContextV2 copy$default(DataStreamCollectorContextV2 dataStreamCollectorContextV2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = dataStreamCollectorContextV2.duaid;
        }
        if ((i14 & 2) != 0) {
            str2 = dataStreamCollectorContextV2.viewId;
        }
        if ((i14 & 4) != 0) {
            str3 = dataStreamCollectorContextV2.viewName;
        }
        if ((i14 & 8) != 0) {
            str4 = dataStreamCollectorContextV2.appVersion;
        }
        if ((i14 & 16) != 0) {
            str5 = dataStreamCollectorContextV2.rumInstanceId;
        }
        if ((i14 & 32) != 0) {
            str6 = dataStreamCollectorContextV2.launchScenario;
        }
        if ((i14 & 64) != 0) {
            str7 = dataStreamCollectorContextV2.launchMethod;
        }
        if ((i14 & 128) != 0) {
            str8 = dataStreamCollectorContextV2.launchState;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return dataStreamCollectorContextV2.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    /* renamed from: component2, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getViewName() {
        return this.viewName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getRumInstanceId() {
        return this.rumInstanceId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getLaunchScenario() {
        return this.launchScenario;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getLaunchMethod() {
        return this.launchMethod;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getLaunchState() {
        return this.launchState;
    }

    @NotNull
    public final DataStreamCollectorContextV2 copy(@NotNull String duaid, String viewId, @NotNull String viewName, @NotNull String appVersion, @NotNull String rumInstanceId, @NotNull String launchScenario, @NotNull String launchMethod, @NotNull String launchState) {
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(rumInstanceId, "rumInstanceId");
        Intrinsics.checkNotNullParameter(launchScenario, "launchScenario");
        Intrinsics.checkNotNullParameter(launchMethod, "launchMethod");
        Intrinsics.checkNotNullParameter(launchState, "launchState");
        return new DataStreamCollectorContextV2(duaid, viewId, viewName, appVersion, rumInstanceId, launchScenario, launchMethod, launchState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataStreamCollectorContextV2)) {
            return false;
        }
        DataStreamCollectorContextV2 dataStreamCollectorContextV2 = (DataStreamCollectorContextV2) other;
        return Intrinsics.m123810e(this.duaid, dataStreamCollectorContextV2.duaid) && Intrinsics.m123810e(this.viewId, dataStreamCollectorContextV2.viewId) && Intrinsics.m123810e(this.viewName, dataStreamCollectorContextV2.viewName) && Intrinsics.m123810e(this.appVersion, dataStreamCollectorContextV2.appVersion) && Intrinsics.m123810e(this.rumInstanceId, dataStreamCollectorContextV2.rumInstanceId) && Intrinsics.m123810e(this.launchScenario, dataStreamCollectorContextV2.launchScenario) && Intrinsics.m123810e(this.launchMethod, dataStreamCollectorContextV2.launchMethod) && Intrinsics.m123810e(this.launchState, dataStreamCollectorContextV2.launchState);
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    public final String getLaunchMethod() {
        return this.launchMethod;
    }

    @NotNull
    public final String getLaunchScenario() {
        return this.launchScenario;
    }

    @NotNull
    public final String getLaunchState() {
        return this.launchState;
    }

    @NotNull
    public final String getRumInstanceId() {
        return this.rumInstanceId;
    }

    public final String getViewId() {
        return this.viewId;
    }

    @NotNull
    public final String getViewName() {
        return this.viewName;
    }

    public int hashCode() {
        int iHashCode = this.duaid.hashCode() * 31;
        String str = this.viewId;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.viewName.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.rumInstanceId.hashCode()) * 31) + this.launchScenario.hashCode()) * 31) + this.launchMethod.hashCode()) * 31) + this.launchState.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataStreamCollectorContextV2(duaid=" + this.duaid + ", viewId=" + this.viewId + ", viewName=" + this.viewName + ", appVersion=" + this.appVersion + ", rumInstanceId=" + this.rumInstanceId + ", launchScenario=" + this.launchScenario + ", launchMethod=" + this.launchMethod + ", launchState=" + this.launchState + ")";
    }
}
