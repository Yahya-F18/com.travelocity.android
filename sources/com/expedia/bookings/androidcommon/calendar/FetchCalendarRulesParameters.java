package com.expedia.bookings.androidcommon.calendar;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: FetchCalendarRulesParameters.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/FetchCalendarRulesParameters;", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FetchCalendarRulesParameters {
    public static final int $stable = 8;
    private final LocalDate endDate;
    private final LocalDate startDate;

    /* JADX WARN: Multi-variable type inference failed */
    public FetchCalendarRulesParameters() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FetchCalendarRulesParameters copy$default(FetchCalendarRulesParameters fetchCalendarRulesParameters, LocalDate localDate, LocalDate localDate2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            localDate = fetchCalendarRulesParameters.startDate;
        }
        if ((i14 & 2) != 0) {
            localDate2 = fetchCalendarRulesParameters.endDate;
        }
        return fetchCalendarRulesParameters.copy(localDate, localDate2);
    }

    /* renamed from: component1, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    /* renamed from: component2, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final FetchCalendarRulesParameters copy(LocalDate startDate, LocalDate endDate) {
        return new FetchCalendarRulesParameters(startDate, endDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchCalendarRulesParameters)) {
            return false;
        }
        FetchCalendarRulesParameters fetchCalendarRulesParameters = (FetchCalendarRulesParameters) other;
        return Intrinsics.m123810e(this.startDate, fetchCalendarRulesParameters.startDate) && Intrinsics.m123810e(this.endDate, fetchCalendarRulesParameters.endDate);
    }

    public final LocalDate getEndDate() {
        return this.endDate;
    }

    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        LocalDate localDate = this.startDate;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        LocalDate localDate2 = this.endDate;
        return iHashCode + (localDate2 != null ? localDate2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FetchCalendarRulesParameters(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }

    public FetchCalendarRulesParameters(LocalDate localDate, LocalDate localDate2) {
        this.startDate = localDate;
        this.endDate = localDate2;
    }

    public /* synthetic */ FetchCalendarRulesParameters(LocalDate localDate, LocalDate localDate2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : localDate, (i14 & 2) != 0 ? null : localDate2);
    }
}
