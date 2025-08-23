package ap2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zo2.InterfaceC88096c;

/* compiled from: FlexibleDatesContentStateHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lap2/i;", "", "Lap2/f;", "tracker", "<init>", "(Lap2/f;)V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "state", "Lzo2/c;", "action", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lzo2/c;)Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "Lap2/f;", "getTracker", "()Lap2/f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ap2.i */
/* loaded from: classes2.dex */
public class C5054i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5051f tracker;

    public C5054i(@NotNull C5051f tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.tracker = tracker;
    }

    @NotNull
    /* renamed from: a */
    public FlexibleDatesContentState m23931a(@NotNull FlexibleDatesContentState state, @NotNull InterfaceC88096c action) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC88096c.OnMustIncludeWeekendChanged) {
            InterfaceC88096c.OnMustIncludeWeekendChanged onMustIncludeWeekendChanged = (InterfaceC88096c.OnMustIncludeWeekendChanged) action;
            this.tracker.m23914g(onMustIncludeWeekendChanged.getState());
            return FlexibleDatesContentState.m36939b(state, null, onMustIncludeWeekendChanged.getState(), null, null, null, false, 61, null);
        }
        if (action instanceof InterfaceC88096c.OnSelectedNightChanged) {
            InterfaceC88096c.OnSelectedNightChanged onSelectedNightChanged = (InterfaceC88096c.OnSelectedNightChanged) action;
            this.tracker.m23917j(onSelectedNightChanged.getSelectedNight());
            return FlexibleDatesContentState.m36939b(state, onSelectedNightChanged.getSelectedNight(), null, null, null, null, false, 62, null);
        }
        if (action instanceof InterfaceC88096c.OnLastIncludeWeekendChanged) {
            return FlexibleDatesContentState.m36939b(state, null, null, null, ((InterfaceC88096c.OnLastIncludeWeekendChanged) action).getState(), null, false, 55, null);
        }
        if (action instanceof InterfaceC88096c.OnIncludeWeekendChanged) {
            InterfaceC88096c.OnIncludeWeekendChanged onIncludeWeekendChanged = (InterfaceC88096c.OnIncludeWeekendChanged) action;
            return FlexibleDatesContentState.m36939b(state, null, onIncludeWeekendChanged.getMustIncludeWeekendState(), null, null, Boolean.valueOf(onIncludeWeekendChanged.getIncludeWeekendEnabled()), onIncludeWeekendChanged.getIsIncludeWeekendForciblyPrevSelection(), 13, null);
        }
        if (!(action instanceof InterfaceC88096c.OnSelectedMonthsChanged)) {
            if (!(action instanceof InterfaceC88096c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.tracker.m23920m();
            Set<Integer> setM36944f = state.m36944f();
            return (setM36944f == null || setM36944f.isEmpty()) ? FlexibleDatesContentState.m36939b(state, null, null, C41081x.m123634j(0, 1), null, null, false, 59, null) : state;
        }
        InterfaceC88096c.OnSelectedMonthsChanged onSelectedMonthsChanged = (InterfaceC88096c.OnSelectedMonthsChanged) action;
        this.tracker.m23916i(onSelectedMonthsChanged.getMonthIndex(), onSelectedMonthsChanged.getIsSelected());
        Set<Integer> setM36944f2 = state.m36944f();
        if (setM36944f2 == null) {
            setM36944f2 = C41081x.m123629e();
        }
        return FlexibleDatesContentState.m36939b(state, null, null, onSelectedMonthsChanged.getIsSelected() ? C41082y.m123638n(setM36944f2, Integer.valueOf(onSelectedMonthsChanged.getMonthIndex())) : C41082y.m123636l(setM36944f2, Integer.valueOf(onSelectedMonthsChanged.getMonthIndex())), null, null, false, 59, null);
    }
}
