package com.expedia.performance.analytics.collector.p134v1.model;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStreamCollectorRequest.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v1/model/DataStreamCollectorContext;", "", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "", "viewId", "viewName", C20314k.a.f69530b, Constants.APP_VERSION_COOKIE, "rumInstanceId", "connectionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDuaid", "()Ljava/lang/String;", "getViewId", "getViewName", "getPlatform", "getAppVersion", "getRumInstanceId", "getConnectionType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DataStreamCollectorContext {

    @NotNull
    private final String appVersion;

    @NotNull
    private final String connectionType;

    @NotNull
    private final String duaid;

    @NotNull
    private final String platform;

    @NotNull
    private final String rumInstanceId;
    private final String viewId;

    @InterfaceC55851c("screenId")
    @NotNull
    private final String viewName;

    public DataStreamCollectorContext(@NotNull String duaid, String str, @NotNull String viewName, @NotNull String platform, @NotNull String appVersion, @NotNull String rumInstanceId, @NotNull String connectionType) {
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(rumInstanceId, "rumInstanceId");
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        this.duaid = duaid;
        this.viewId = str;
        this.viewName = viewName;
        this.platform = platform;
        this.appVersion = appVersion;
        this.rumInstanceId = rumInstanceId;
        this.connectionType = connectionType;
    }

    public static /* synthetic */ DataStreamCollectorContext copy$default(DataStreamCollectorContext dataStreamCollectorContext, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = dataStreamCollectorContext.duaid;
        }
        if ((i14 & 2) != 0) {
            str2 = dataStreamCollectorContext.viewId;
        }
        if ((i14 & 4) != 0) {
            str3 = dataStreamCollectorContext.viewName;
        }
        if ((i14 & 8) != 0) {
            str4 = dataStreamCollectorContext.platform;
        }
        if ((i14 & 16) != 0) {
            str5 = dataStreamCollectorContext.appVersion;
        }
        if ((i14 & 32) != 0) {
            str6 = dataStreamCollectorContext.rumInstanceId;
        }
        if ((i14 & 64) != 0) {
            str7 = dataStreamCollectorContext.connectionType;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return dataStreamCollectorContext.copy(str, str2, str11, str4, str10, str8, str9);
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
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getRumInstanceId() {
        return this.rumInstanceId;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getConnectionType() {
        return this.connectionType;
    }

    @NotNull
    public final DataStreamCollectorContext copy(@NotNull String duaid, String viewId, @NotNull String viewName, @NotNull String platform, @NotNull String appVersion, @NotNull String rumInstanceId, @NotNull String connectionType) {
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(rumInstanceId, "rumInstanceId");
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        return new DataStreamCollectorContext(duaid, viewId, viewName, platform, appVersion, rumInstanceId, connectionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataStreamCollectorContext)) {
            return false;
        }
        DataStreamCollectorContext dataStreamCollectorContext = (DataStreamCollectorContext) other;
        return Intrinsics.m123810e(this.duaid, dataStreamCollectorContext.duaid) && Intrinsics.m123810e(this.viewId, dataStreamCollectorContext.viewId) && Intrinsics.m123810e(this.viewName, dataStreamCollectorContext.viewName) && Intrinsics.m123810e(this.platform, dataStreamCollectorContext.platform) && Intrinsics.m123810e(this.appVersion, dataStreamCollectorContext.appVersion) && Intrinsics.m123810e(this.rumInstanceId, dataStreamCollectorContext.rumInstanceId) && Intrinsics.m123810e(this.connectionType, dataStreamCollectorContext.connectionType);
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getConnectionType() {
        return this.connectionType;
    }

    @NotNull
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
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
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.viewName.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.rumInstanceId.hashCode()) * 31) + this.connectionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataStreamCollectorContext(duaid=" + this.duaid + ", viewId=" + this.viewId + ", viewName=" + this.viewName + ", platform=" + this.platform + ", appVersion=" + this.appVersion + ", rumInstanceId=" + this.rumInstanceId + ", connectionType=" + this.connectionType + ")";
    }
}
