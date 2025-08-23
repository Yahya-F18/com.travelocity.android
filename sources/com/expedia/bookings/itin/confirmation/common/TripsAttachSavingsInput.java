package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.l34;
import md0.mt0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsAttachSavingsViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b&\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015R\u0016\u0010)\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsInput;", "", "Lmd0/mt0;", "lob", "Lmd0/l34;", "variant", "", MJExtensionShareKt.SHARE_TRIP_TRIPID, "orderID", "", "displayDelay", "<init>", "(Lmd0/mt0;Lmd0/l34;Ljava/lang/String;Ljava/lang/String;J)V", "component1", "()Lmd0/mt0;", "component2", "()Lmd0/l34;", "component3", "()Ljava/lang/String;", "component4", "component5", "()J", "copy", "(Lmd0/mt0;Lmd0/l34;Ljava/lang/String;Ljava/lang/String;J)Lcom/expedia/bookings/itin/confirmation/common/TripsAttachSavingsInput;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/mt0;", "getLob", "Lmd0/l34;", "getVariant", "Ljava/lang/String;", "getTripID", "getOrderID", "J", "getDisplayDelay", "_isCacheTripsSavingsResponse", "Z", "isCacheTripsSavingsResponse", "()Z", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripsAttachSavingsInput {
    public static final int $stable = 8;
    private boolean _isCacheTripsSavingsResponse;
    private final long displayDelay;

    @NotNull
    private final mt0 lob;

    @NotNull
    private final String orderID;

    @NotNull
    private final String tripID;

    @NotNull
    private final l34 variant;

    public TripsAttachSavingsInput(@NotNull mt0 lob, @NotNull l34 variant, @NotNull String tripID, @NotNull String orderID, long j14) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(tripID, "tripID");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        this.lob = lob;
        this.variant = variant;
        this.tripID = tripID;
        this.orderID = orderID;
        this.displayDelay = j14;
    }

    public static /* synthetic */ TripsAttachSavingsInput copy$default(TripsAttachSavingsInput tripsAttachSavingsInput, mt0 mt0Var, l34 l34Var, String str, String str2, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            mt0Var = tripsAttachSavingsInput.lob;
        }
        if ((i14 & 2) != 0) {
            l34Var = tripsAttachSavingsInput.variant;
        }
        if ((i14 & 4) != 0) {
            str = tripsAttachSavingsInput.tripID;
        }
        if ((i14 & 8) != 0) {
            str2 = tripsAttachSavingsInput.orderID;
        }
        if ((i14 & 16) != 0) {
            j14 = tripsAttachSavingsInput.displayDelay;
        }
        long j15 = j14;
        return tripsAttachSavingsInput.copy(mt0Var, l34Var, str, str2, j15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final mt0 getLob() {
        return this.lob;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final l34 getVariant() {
        return this.variant;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTripID() {
        return this.tripID;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getOrderID() {
        return this.orderID;
    }

    /* renamed from: component5, reason: from getter */
    public final long getDisplayDelay() {
        return this.displayDelay;
    }

    @NotNull
    public final TripsAttachSavingsInput copy(@NotNull mt0 lob, @NotNull l34 variant, @NotNull String tripID, @NotNull String orderID, long displayDelay) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(tripID, "tripID");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        return new TripsAttachSavingsInput(lob, variant, tripID, orderID, displayDelay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsAttachSavingsInput)) {
            return false;
        }
        TripsAttachSavingsInput tripsAttachSavingsInput = (TripsAttachSavingsInput) other;
        return this.lob == tripsAttachSavingsInput.lob && this.variant == tripsAttachSavingsInput.variant && Intrinsics.m123810e(this.tripID, tripsAttachSavingsInput.tripID) && Intrinsics.m123810e(this.orderID, tripsAttachSavingsInput.orderID) && this.displayDelay == tripsAttachSavingsInput.displayDelay;
    }

    public final long getDisplayDelay() {
        return this.displayDelay;
    }

    @NotNull
    public final mt0 getLob() {
        return this.lob;
    }

    @NotNull
    public final String getOrderID() {
        return this.orderID;
    }

    @NotNull
    public final String getTripID() {
        return this.tripID;
    }

    @NotNull
    public final l34 getVariant() {
        return this.variant;
    }

    public int hashCode() {
        return (((((((this.lob.hashCode() * 31) + this.variant.hashCode()) * 31) + this.tripID.hashCode()) * 31) + this.orderID.hashCode()) * 31) + Long.hashCode(this.displayDelay);
    }

    public final boolean isCacheTripsSavingsResponse() {
        boolean z14 = this._isCacheTripsSavingsResponse;
        this._isCacheTripsSavingsResponse = true;
        return z14;
    }

    @NotNull
    public String toString() {
        return "TripsAttachSavingsInput(lob=" + this.lob + ", variant=" + this.variant + ", tripID=" + this.tripID + ", orderID=" + this.orderID + ", displayDelay=" + this.displayDelay + ")";
    }

    public /* synthetic */ TripsAttachSavingsInput(mt0 mt0Var, l34 l34Var, String str, String str2, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(mt0Var, l34Var, str, str2, (i14 & 16) != 0 ? 4000L : j14);
    }
}
