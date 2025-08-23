package com.expedia.bookings.data.p075lx;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LxCrossSellParams.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LxCrossSellParams;", "", "location", "", "activityStartDate", "Lorg/joda/time/LocalDate;", "activityEndDate", "<init>", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getLocation", "()Ljava/lang/String;", "getActivityStartDate", "()Lorg/joda/time/LocalDate;", "getActivityEndDate", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LxCrossSellParams {

    @NotNull
    private final LocalDate activityEndDate;

    @NotNull
    private final LocalDate activityStartDate;

    @NotNull
    private final String location;

    public LxCrossSellParams(@NotNull String location, @NotNull LocalDate activityStartDate, @NotNull LocalDate activityEndDate) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(activityStartDate, "activityStartDate");
        Intrinsics.checkNotNullParameter(activityEndDate, "activityEndDate");
        this.location = location;
        this.activityStartDate = activityStartDate;
        this.activityEndDate = activityEndDate;
    }

    public static /* synthetic */ LxCrossSellParams copy$default(LxCrossSellParams lxCrossSellParams, String str, LocalDate localDate, LocalDate localDate2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lxCrossSellParams.location;
        }
        if ((i14 & 2) != 0) {
            localDate = lxCrossSellParams.activityStartDate;
        }
        if ((i14 & 4) != 0) {
            localDate2 = lxCrossSellParams.activityEndDate;
        }
        return lxCrossSellParams.copy(str, localDate, localDate2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LocalDate getActivityStartDate() {
        return this.activityStartDate;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final LocalDate getActivityEndDate() {
        return this.activityEndDate;
    }

    @NotNull
    public final LxCrossSellParams copy(@NotNull String location, @NotNull LocalDate activityStartDate, @NotNull LocalDate activityEndDate) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(activityStartDate, "activityStartDate");
        Intrinsics.checkNotNullParameter(activityEndDate, "activityEndDate");
        return new LxCrossSellParams(location, activityStartDate, activityEndDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LxCrossSellParams)) {
            return false;
        }
        LxCrossSellParams lxCrossSellParams = (LxCrossSellParams) other;
        return Intrinsics.m123810e(this.location, lxCrossSellParams.location) && Intrinsics.m123810e(this.activityStartDate, lxCrossSellParams.activityStartDate) && Intrinsics.m123810e(this.activityEndDate, lxCrossSellParams.activityEndDate);
    }

    @NotNull
    public final LocalDate getActivityEndDate() {
        return this.activityEndDate;
    }

    @NotNull
    public final LocalDate getActivityStartDate() {
        return this.activityStartDate;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    public int hashCode() {
        return (((this.location.hashCode() * 31) + this.activityStartDate.hashCode()) * 31) + this.activityEndDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "LxCrossSellParams(location=" + this.location + ", activityStartDate=" + this.activityStartDate + ", activityEndDate=" + this.activityEndDate + ")";
    }
}
