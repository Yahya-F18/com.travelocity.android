package com.expedia.bookings.services.lastActivitySignal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LastActivitySignalData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;", LastActivitySignalDataKt.EXPEDIA_USER_ID_KEY, "", "signal", "expiryTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExpediaUserId", "()Ljava/lang/String;", "getSignal", "getExpiryTimestamp", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LastActivitySignalDataModel implements LastActivitySignalData {

    @NotNull
    private final String expediaUserId;
    private final String expiryTimestamp;

    @NotNull
    private final String signal;

    public LastActivitySignalDataModel(@NotNull String expediaUserId, @NotNull String signal, String str) {
        Intrinsics.checkNotNullParameter(expediaUserId, "expediaUserId");
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.expediaUserId = expediaUserId;
        this.signal = signal;
        this.expiryTimestamp = str;
    }

    public static /* synthetic */ LastActivitySignalDataModel copy$default(LastActivitySignalDataModel lastActivitySignalDataModel, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lastActivitySignalDataModel.expediaUserId;
        }
        if ((i14 & 2) != 0) {
            str2 = lastActivitySignalDataModel.signal;
        }
        if ((i14 & 4) != 0) {
            str3 = lastActivitySignalDataModel.expiryTimestamp;
        }
        return lastActivitySignalDataModel.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getExpediaUserId() {
        return this.expediaUserId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSignal() {
        return this.signal;
    }

    /* renamed from: component3, reason: from getter */
    public final String getExpiryTimestamp() {
        return this.expiryTimestamp;
    }

    @NotNull
    public final LastActivitySignalDataModel copy(@NotNull String expediaUserId, @NotNull String signal, String expiryTimestamp) {
        Intrinsics.checkNotNullParameter(expediaUserId, "expediaUserId");
        Intrinsics.checkNotNullParameter(signal, "signal");
        return new LastActivitySignalDataModel(expediaUserId, signal, expiryTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastActivitySignalDataModel)) {
            return false;
        }
        LastActivitySignalDataModel lastActivitySignalDataModel = (LastActivitySignalDataModel) other;
        return Intrinsics.m123810e(this.expediaUserId, lastActivitySignalDataModel.expediaUserId) && Intrinsics.m123810e(this.signal, lastActivitySignalDataModel.signal) && Intrinsics.m123810e(this.expiryTimestamp, lastActivitySignalDataModel.expiryTimestamp);
    }

    @NotNull
    public final String getExpediaUserId() {
        return this.expediaUserId;
    }

    public final String getExpiryTimestamp() {
        return this.expiryTimestamp;
    }

    @NotNull
    public final String getSignal() {
        return this.signal;
    }

    public int hashCode() {
        int iHashCode = ((this.expediaUserId.hashCode() * 31) + this.signal.hashCode()) * 31;
        String str = this.expiryTimestamp;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "LastActivitySignalDataModel(expediaUserId=" + this.expediaUserId + ", signal=" + this.signal + ", expiryTimestamp=" + this.expiryTimestamp + ")";
    }

    public /* synthetic */ LastActivitySignalDataModel(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, str2, str3);
    }
}
