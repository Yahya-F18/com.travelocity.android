package com.expedia.bookings.androidcommon.trustwidget;

import com.appsflyer.AdRevenueScheme;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EFRPayloadConfiguration.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;", "Ljava/io/Serializable;", AdRevenueScheme.PLACEMENT, "", "requestId", "reportSegment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlacement", "()Ljava/lang/String;", "getRequestId", "getReportSegment", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EFRPayloadConfiguration implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String placement;
    private final String reportSegment;

    @NotNull
    private final String requestId;

    public EFRPayloadConfiguration(@NotNull String placement, @NotNull String requestId, String str) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.placement = placement;
        this.requestId = requestId;
        this.reportSegment = str;
    }

    public static /* synthetic */ EFRPayloadConfiguration copy$default(EFRPayloadConfiguration eFRPayloadConfiguration, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eFRPayloadConfiguration.placement;
        }
        if ((i14 & 2) != 0) {
            str2 = eFRPayloadConfiguration.requestId;
        }
        if ((i14 & 4) != 0) {
            str3 = eFRPayloadConfiguration.reportSegment;
        }
        return eFRPayloadConfiguration.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPlacement() {
        return this.placement;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getReportSegment() {
        return this.reportSegment;
    }

    @NotNull
    public final EFRPayloadConfiguration copy(@NotNull String placement, @NotNull String requestId, String reportSegment) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new EFRPayloadConfiguration(placement, requestId, reportSegment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EFRPayloadConfiguration)) {
            return false;
        }
        EFRPayloadConfiguration eFRPayloadConfiguration = (EFRPayloadConfiguration) other;
        return Intrinsics.m123810e(this.placement, eFRPayloadConfiguration.placement) && Intrinsics.m123810e(this.requestId, eFRPayloadConfiguration.requestId) && Intrinsics.m123810e(this.reportSegment, eFRPayloadConfiguration.reportSegment);
    }

    @NotNull
    public final String getPlacement() {
        return this.placement;
    }

    public final String getReportSegment() {
        return this.reportSegment;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        int iHashCode = ((this.placement.hashCode() * 31) + this.requestId.hashCode()) * 31;
        String str = this.reportSegment;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EFRPayloadConfiguration(placement=" + this.placement + ", requestId=" + this.requestId + ", reportSegment=" + this.reportSegment + ")";
    }
}
