package cp2;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalendarFlexDateState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcp2/b;", "", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "", "Lcp2/a;", UrlParamsAndKeys.optionsParam, "<init>", "(ILjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/util/List;)Lcp2/b;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "d", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CalendarFlexDateState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int selectedIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CalendarFlexDateOption> options;

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarFlexDateState() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ CalendarFlexDateState m59356b(CalendarFlexDateState calendarFlexDateState, int i14, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = calendarFlexDateState.selectedIndex;
        }
        if ((i15 & 2) != 0) {
            list = calendarFlexDateState.options;
        }
        return calendarFlexDateState.m59357a(i14, list);
    }

    @NotNull
    /* renamed from: a */
    public final CalendarFlexDateState m59357a(int selectedIndex, @NotNull List<CalendarFlexDateOption> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new CalendarFlexDateState(selectedIndex, options);
    }

    @NotNull
    /* renamed from: c */
    public final List<CalendarFlexDateOption> m59358c() {
        return this.options;
    }

    /* renamed from: d, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarFlexDateState)) {
            return false;
        }
        CalendarFlexDateState calendarFlexDateState = (CalendarFlexDateState) other;
        return this.selectedIndex == calendarFlexDateState.selectedIndex && Intrinsics.m123810e(this.options, calendarFlexDateState.options);
    }

    public int hashCode() {
        return (Integer.hashCode(this.selectedIndex) * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "CalendarFlexDateState(selectedIndex=" + this.selectedIndex + ", options=" + this.options + ")";
    }

    public CalendarFlexDateState(int i14, @NotNull List<CalendarFlexDateOption> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.selectedIndex = i14;
        this.options = options;
    }

    public /* synthetic */ CalendarFlexDateState(int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
