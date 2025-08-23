package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DecryptIdResponse.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/data/DecryptIdResponse;", "", "confirmationInfo", "", "error", "", "errorCode", "errorMessage", "itineraryId", "tripNumber", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationInfo", "()Ljava/lang/String;", "getError", "()Z", "getErrorCode", "getErrorMessage", "getItineraryId", "getTripNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DecryptIdResponse {

    @NotNull
    private final String confirmationInfo;
    private final boolean error;

    @NotNull
    private final String errorCode;

    @NotNull
    private final String errorMessage;

    @NotNull
    private final String itineraryId;

    @NotNull
    private final String tripNumber;

    public DecryptIdResponse(@NotNull String confirmationInfo, boolean z14, @NotNull String errorCode, @NotNull String errorMessage, @NotNull String itineraryId, @NotNull String tripNumber) {
        Intrinsics.checkNotNullParameter(confirmationInfo, "confirmationInfo");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        Intrinsics.checkNotNullParameter(tripNumber, "tripNumber");
        this.confirmationInfo = confirmationInfo;
        this.error = z14;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.itineraryId = itineraryId;
        this.tripNumber = tripNumber;
    }

    public static /* synthetic */ DecryptIdResponse copy$default(DecryptIdResponse decryptIdResponse, String str, boolean z14, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = decryptIdResponse.confirmationInfo;
        }
        if ((i14 & 2) != 0) {
            z14 = decryptIdResponse.error;
        }
        if ((i14 & 4) != 0) {
            str2 = decryptIdResponse.errorCode;
        }
        if ((i14 & 8) != 0) {
            str3 = decryptIdResponse.errorMessage;
        }
        if ((i14 & 16) != 0) {
            str4 = decryptIdResponse.itineraryId;
        }
        if ((i14 & 32) != 0) {
            str5 = decryptIdResponse.tripNumber;
        }
        String str6 = str4;
        String str7 = str5;
        return decryptIdResponse.copy(str, z14, str2, str3, str6, str7);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getConfirmationInfo() {
        return this.confirmationInfo;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getError() {
        return this.error;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getItineraryId() {
        return this.itineraryId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTripNumber() {
        return this.tripNumber;
    }

    @NotNull
    public final DecryptIdResponse copy(@NotNull String confirmationInfo, boolean error, @NotNull String errorCode, @NotNull String errorMessage, @NotNull String itineraryId, @NotNull String tripNumber) {
        Intrinsics.checkNotNullParameter(confirmationInfo, "confirmationInfo");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        Intrinsics.checkNotNullParameter(tripNumber, "tripNumber");
        return new DecryptIdResponse(confirmationInfo, error, errorCode, errorMessage, itineraryId, tripNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecryptIdResponse)) {
            return false;
        }
        DecryptIdResponse decryptIdResponse = (DecryptIdResponse) other;
        return Intrinsics.m123810e(this.confirmationInfo, decryptIdResponse.confirmationInfo) && this.error == decryptIdResponse.error && Intrinsics.m123810e(this.errorCode, decryptIdResponse.errorCode) && Intrinsics.m123810e(this.errorMessage, decryptIdResponse.errorMessage) && Intrinsics.m123810e(this.itineraryId, decryptIdResponse.itineraryId) && Intrinsics.m123810e(this.tripNumber, decryptIdResponse.tripNumber);
    }

    @NotNull
    public final String getConfirmationInfo() {
        return this.confirmationInfo;
    }

    public final boolean getError() {
        return this.error;
    }

    @NotNull
    public final String getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getItineraryId() {
        return this.itineraryId;
    }

    @NotNull
    public final String getTripNumber() {
        return this.tripNumber;
    }

    public int hashCode() {
        return (((((((((this.confirmationInfo.hashCode() * 31) + Boolean.hashCode(this.error)) * 31) + this.errorCode.hashCode()) * 31) + this.errorMessage.hashCode()) * 31) + this.itineraryId.hashCode()) * 31) + this.tripNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "DecryptIdResponse(confirmationInfo=" + this.confirmationInfo + ", error=" + this.error + ", errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ", itineraryId=" + this.itineraryId + ", tripNumber=" + this.tripNumber + ")";
    }
}
