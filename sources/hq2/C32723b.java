package hq2;

import ap2.C5046a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EGDSDateRangePickerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingDateSelectorState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lhq2/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhq2/a;)Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.b */
/* loaded from: classes2.dex */
public final class C32723b {
    @NotNull
    /* renamed from: a */
    public static final String m96952a(@NotNull LodgingDateSelectorState lodgingDateSelectorState) {
        String dateFormat;
        Intrinsics.checkNotNullParameter(lodgingDateSelectorState, "<this>");
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(lodgingDateSelectorState.getDatePickerField());
        return (eGDSDateRangePickerFragmentM23859c == null || (dateFormat = eGDSDateRangePickerFragmentM23859c.getDateFormat()) == null) ? "MMM d" : dateFormat;
    }
}
