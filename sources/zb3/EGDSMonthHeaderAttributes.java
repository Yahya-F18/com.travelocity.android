package zb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSMonthHeaderAttributes.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzb3/p;", "", "Lzb3/j;", "monthTitle", "Lzb3/m;", "weekdays", "<init>", "(Lzb3/j;Lzb3/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzb3/j;", "()Lzb3/j;", "b", "Lzb3/m;", "()Lzb3/m;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.p, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSMonthHeaderAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSCalendarMonthTitleAttributes monthTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSCalendarWeekdaysAttributes weekdays;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSMonthHeaderAttributes() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSCalendarMonthTitleAttributes getMonthTitle() {
        return this.monthTitle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSCalendarWeekdaysAttributes getWeekdays() {
        return this.weekdays;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSMonthHeaderAttributes)) {
            return false;
        }
        EGDSMonthHeaderAttributes eGDSMonthHeaderAttributes = (EGDSMonthHeaderAttributes) other;
        return Intrinsics.m123810e(this.monthTitle, eGDSMonthHeaderAttributes.monthTitle) && Intrinsics.m123810e(this.weekdays, eGDSMonthHeaderAttributes.weekdays);
    }

    public int hashCode() {
        return (this.monthTitle.hashCode() * 31) + this.weekdays.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSMonthHeaderAttributes(monthTitle=" + this.monthTitle + ", weekdays=" + this.weekdays + ")";
    }

    public EGDSMonthHeaderAttributes(@NotNull EGDSCalendarMonthTitleAttributes monthTitle, @NotNull EGDSCalendarWeekdaysAttributes weekdays) {
        Intrinsics.checkNotNullParameter(monthTitle, "monthTitle");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        this.monthTitle = monthTitle;
        this.weekdays = weekdays;
    }

    public /* synthetic */ EGDSMonthHeaderAttributes(EGDSCalendarMonthTitleAttributes eGDSCalendarMonthTitleAttributes, EGDSCalendarWeekdaysAttributes eGDSCalendarWeekdaysAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new EGDSCalendarMonthTitleAttributes(null, false, false, 7, null) : eGDSCalendarMonthTitleAttributes, (i14 & 2) != 0 ? new EGDSCalendarWeekdaysAttributes(null, null, 3, null) : eGDSCalendarWeekdaysAttributes);
    }
}
