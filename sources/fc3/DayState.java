package fc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ec3.InterfaceC24583d;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Day.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010 \u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\"\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001b¨\u0006#"}, m122960d2 = {"Lfc3/b;", "Lfc3/a;", "day", "Lec3/d;", "selectionState", "<init>", "(Lfc3/a;Lec3/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc3/a;", "b", "Lec3/d;", "d", "()Lec3/d;", "Ljava/time/LocalDate;", "()Ljava/time/LocalDate;", "date", "()Z", "isCurrentDay", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isFromCurrentMonth", "e", "isSelected", PhoneLaunchActivity.TAG, "isSelectionHandle", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: fc3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DayState implements InterfaceC26980a {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC26980a day;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC24583d selectionState;

    public DayState(@NotNull InterfaceC26980a day, @NotNull InterfaceC24583d selectionState) {
        Intrinsics.checkNotNullParameter(day, "day");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        this.day = day;
        this.selectionState = selectionState;
    }

    @Override // fc3.InterfaceC26980a
    /* renamed from: a */
    public boolean getIsCurrentDay() {
        return this.day.getIsCurrentDay();
    }

    @Override // fc3.InterfaceC26980a
    @NotNull
    /* renamed from: b */
    public LocalDate getDate() {
        return this.day.getDate();
    }

    @Override // fc3.InterfaceC26980a
    /* renamed from: c */
    public boolean getIsFromCurrentMonth() {
        return this.day.getIsFromCurrentMonth();
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InterfaceC24583d getSelectionState() {
        return this.selectionState;
    }

    /* renamed from: e */
    public final boolean m80093e() {
        return this.selectionState.mo72602d(getDate());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayState)) {
            return false;
        }
        DayState dayState = (DayState) other;
        return Intrinsics.m123810e(this.day, dayState.day) && Intrinsics.m123810e(this.selectionState, dayState.selectionState);
    }

    /* renamed from: f */
    public final boolean m80094f() {
        return this.selectionState.mo72599a(getDate());
    }

    public int hashCode() {
        return (this.day.hashCode() * 31) + this.selectionState.hashCode();
    }

    @NotNull
    public String toString() {
        return "DayState(day=" + this.day + ", selectionState=" + this.selectionState + ")";
    }
}
