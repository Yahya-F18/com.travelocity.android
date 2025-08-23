package fc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Week.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfc3/c;", "", "", "Lfc3/a;", "days", "", "isFirstWeekOfTheMonth", "<init>", "(Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Z", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: fc3.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class Week {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InterfaceC26980a> days;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isFirstWeekOfTheMonth;

    /* JADX WARN: Multi-variable type inference failed */
    public Week(@NotNull List<? extends InterfaceC26980a> days, boolean z14) {
        Intrinsics.checkNotNullParameter(days, "days");
        this.days = days;
        this.isFirstWeekOfTheMonth = z14;
    }

    @NotNull
    /* renamed from: a */
    public final List<InterfaceC26980a> m80095a() {
        return this.days;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsFirstWeekOfTheMonth() {
        return this.isFirstWeekOfTheMonth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Week)) {
            return false;
        }
        Week week = (Week) other;
        return Intrinsics.m123810e(this.days, week.days) && this.isFirstWeekOfTheMonth == week.isFirstWeekOfTheMonth;
    }

    public int hashCode() {
        return (this.days.hashCode() * 31) + Boolean.hashCode(this.isFirstWeekOfTheMonth);
    }

    @NotNull
    public String toString() {
        return "Week(days=" + this.days + ", isFirstWeekOfTheMonth=" + this.isFirstWeekOfTheMonth + ")";
    }
}
