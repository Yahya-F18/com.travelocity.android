package zb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import jb3.C36374c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCalendarDates.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0013\u0010\u001f¨\u0006!"}, m122960d2 = {"Lzb3/g;", "", "Ljava/time/YearMonth;", "startMonth", "endMonth", "Ljava/time/LocalDate;", "today", "<init>", "(Ljava/time/YearMonth;Ljava/time/YearMonth;Ljava/time/LocalDate;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/time/YearMonth;", "getStartMonth", "()Ljava/time/YearMonth;", "b", "getEndMonth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/time/LocalDate;", "()Ljava/time/LocalDate;", "", "d", "Ljava/util/List;", "()Ljava/util/List;", "monthsList", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.g, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSCalendarDates {

    /* renamed from: e */
    public static final int f359993e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final YearMonth startMonth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final YearMonth endMonth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate today;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<YearMonth> monthsList;

    public EGDSCalendarDates() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final List<YearMonth> m273300a() {
        return this.monthsList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LocalDate getToday() {
        return this.today;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCalendarDates)) {
            return false;
        }
        EGDSCalendarDates eGDSCalendarDates = (EGDSCalendarDates) other;
        return Intrinsics.m123810e(this.startMonth, eGDSCalendarDates.startMonth) && Intrinsics.m123810e(this.endMonth, eGDSCalendarDates.endMonth) && Intrinsics.m123810e(this.today, eGDSCalendarDates.today);
    }

    public int hashCode() {
        return (((this.startMonth.hashCode() * 31) + this.endMonth.hashCode()) * 31) + this.today.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSCalendarDates(startMonth=" + this.startMonth + ", endMonth=" + this.endMonth + ", today=" + this.today + ")";
    }

    public EGDSCalendarDates(@NotNull YearMonth startMonth, @NotNull YearMonth endMonth, @NotNull LocalDate today) {
        Intrinsics.checkNotNullParameter(startMonth, "startMonth");
        Intrinsics.checkNotNullParameter(endMonth, "endMonth");
        Intrinsics.checkNotNullParameter(today, "today");
        this.startMonth = startMonth;
        this.endMonth = endMonth;
        this.today = today;
        this.monthsList = C36374c.m108752c(startMonth, endMonth);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EGDSCalendarDates(YearMonth yearMonth, YearMonth yearMonth2, LocalDate localDate, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 1) != 0) {
            yearMonth = YearMonth.now();
            Intrinsics.checkNotNullExpressionValue(yearMonth, "now(...)");
        }
        yearMonth2 = (i14 & 2) != 0 ? yearMonth : yearMonth2;
        if ((i14 & 4) != 0) {
            localDate = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDate, "now(...)");
        }
        this(yearMonth, yearMonth2, localDate);
    }
}
