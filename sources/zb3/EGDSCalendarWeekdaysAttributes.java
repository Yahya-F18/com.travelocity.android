package zb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.DayOfWeek;
import java.time.temporal.WeekFields;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSMonthHeaderAttributes.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzb3/m;", "", "Lzb3/l;", "weekDayFormat", "Ljava/time/DayOfWeek;", "firstDayOfTheWeek", "<init>", "(Lzb3/l;Ljava/time/DayOfWeek;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzb3/l;", "b", "()Lzb3/l;", "Ljava/time/DayOfWeek;", "()Ljava/time/DayOfWeek;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.m, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSCalendarWeekdaysAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC87076l weekDayFormat;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DayOfWeek firstDayOfTheWeek;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSCalendarWeekdaysAttributes() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DayOfWeek getFirstDayOfTheWeek() {
        return this.firstDayOfTheWeek;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC87076l getWeekDayFormat() {
        return this.weekDayFormat;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCalendarWeekdaysAttributes)) {
            return false;
        }
        EGDSCalendarWeekdaysAttributes eGDSCalendarWeekdaysAttributes = (EGDSCalendarWeekdaysAttributes) other;
        return this.weekDayFormat == eGDSCalendarWeekdaysAttributes.weekDayFormat && this.firstDayOfTheWeek == eGDSCalendarWeekdaysAttributes.firstDayOfTheWeek;
    }

    public int hashCode() {
        return (this.weekDayFormat.hashCode() * 31) + this.firstDayOfTheWeek.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSCalendarWeekdaysAttributes(weekDayFormat=" + this.weekDayFormat + ", firstDayOfTheWeek=" + this.firstDayOfTheWeek + ")";
    }

    public EGDSCalendarWeekdaysAttributes(@NotNull EnumC87076l weekDayFormat, @NotNull DayOfWeek firstDayOfTheWeek) {
        Intrinsics.checkNotNullParameter(weekDayFormat, "weekDayFormat");
        Intrinsics.checkNotNullParameter(firstDayOfTheWeek, "firstDayOfTheWeek");
        this.weekDayFormat = weekDayFormat;
        this.firstDayOfTheWeek = firstDayOfTheWeek;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EGDSCalendarWeekdaysAttributes(EnumC87076l enumC87076l, DayOfWeek dayOfWeek, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        enumC87076l = (i14 & 1) != 0 ? EnumC87076l.f360016e : enumC87076l;
        if ((i14 & 2) != 0) {
            dayOfWeek = WeekFields.of(Locale.getDefault()).getFirstDayOfWeek();
            Intrinsics.checkNotNullExpressionValue(dayOfWeek, "getFirstDayOfWeek(...)");
        }
        this(enumC87076l, dayOfWeek);
    }
}
