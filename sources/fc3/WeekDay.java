package fc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Day.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lfc3/d;", "Lfc3/a;", "Ljava/time/LocalDate;", "date", "", "isCurrentDay", "isFromCurrentMonth", "<init>", "(Ljava/time/LocalDate;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/time/LocalDate;", "b", "()Ljava/time/LocalDate;", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: fc3.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class WeekDay implements InterfaceC26980a {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate date;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isCurrentDay;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isFromCurrentMonth;

    public WeekDay(@NotNull LocalDate date, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.date = date;
        this.isCurrentDay = z14;
        this.isFromCurrentMonth = z15;
    }

    @Override // fc3.InterfaceC26980a
    /* renamed from: a, reason: from getter */
    public boolean getIsCurrentDay() {
        return this.isCurrentDay;
    }

    @Override // fc3.InterfaceC26980a
    @NotNull
    /* renamed from: b, reason: from getter */
    public LocalDate getDate() {
        return this.date;
    }

    @Override // fc3.InterfaceC26980a
    /* renamed from: c, reason: from getter */
    public boolean getIsFromCurrentMonth() {
        return this.isFromCurrentMonth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeekDay)) {
            return false;
        }
        WeekDay weekDay = (WeekDay) other;
        return Intrinsics.m123810e(this.date, weekDay.date) && this.isCurrentDay == weekDay.isCurrentDay && this.isFromCurrentMonth == weekDay.isFromCurrentMonth;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + Boolean.hashCode(this.isCurrentDay)) * 31) + Boolean.hashCode(this.isFromCurrentMonth);
    }

    @NotNull
    public String toString() {
        return "WeekDay(date=" + this.date + ", isCurrentDay=" + this.isCurrentDay + ", isFromCurrentMonth=" + this.isFromCurrentMonth + ")";
    }
}
