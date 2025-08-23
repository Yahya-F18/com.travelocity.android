package cp2;

import bp2.FlexibleDatesIncludeWeekendExtData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexibleDatesContentState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "Lbp2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;)Lbp2/e;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp2.f */
/* loaded from: classes2.dex */
public final class C20425f {
    @NotNull
    /* renamed from: a */
    public static final FlexibleDatesIncludeWeekendExtData m59383a(@NotNull FlexibleDatesContentState flexibleDatesContentState) {
        Intrinsics.checkNotNullParameter(flexibleDatesContentState, "<this>");
        return new FlexibleDatesIncludeWeekendExtData(flexibleDatesContentState.getLastIncludeWeekendState(), flexibleDatesContentState.getIncludeWeekendEnabled(), flexibleDatesContentState.getIsIncludeWeekendForciblyPrevSelection());
    }
}
