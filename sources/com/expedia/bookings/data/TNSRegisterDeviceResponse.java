package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TNSRegisterUserDeviceRequestBody.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/TNSRegisterDeviceResponse;", "", "activityId", "", "errorMessage", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActivityId", "()Ljava/lang/String;", "getErrorMessage", "getStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TNSRegisterDeviceResponse {

    @NotNull
    private final String activityId;

    @NotNull
    private final String errorMessage;

    @NotNull
    private final String status;

    public TNSRegisterDeviceResponse(@NotNull String activityId, @NotNull String errorMessage, @NotNull String status) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(status, "status");
        this.activityId = activityId;
        this.errorMessage = errorMessage;
        this.status = status;
    }

    public static /* synthetic */ TNSRegisterDeviceResponse copy$default(TNSRegisterDeviceResponse tNSRegisterDeviceResponse, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tNSRegisterDeviceResponse.activityId;
        }
        if ((i14 & 2) != 0) {
            str2 = tNSRegisterDeviceResponse.errorMessage;
        }
        if ((i14 & 4) != 0) {
            str3 = tNSRegisterDeviceResponse.status;
        }
        return tNSRegisterDeviceResponse.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final TNSRegisterDeviceResponse copy(@NotNull String activityId, @NotNull String errorMessage, @NotNull String status) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(status, "status");
        return new TNSRegisterDeviceResponse(activityId, errorMessage, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TNSRegisterDeviceResponse)) {
            return false;
        }
        TNSRegisterDeviceResponse tNSRegisterDeviceResponse = (TNSRegisterDeviceResponse) other;
        return Intrinsics.m123810e(this.activityId, tNSRegisterDeviceResponse.activityId) && Intrinsics.m123810e(this.errorMessage, tNSRegisterDeviceResponse.errorMessage) && Intrinsics.m123810e(this.status, tNSRegisterDeviceResponse.status);
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((this.activityId.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "TNSRegisterDeviceResponse(activityId=" + this.activityId + ", errorMessage=" + this.errorMessage + ", status=" + this.status + ")";
    }
}
