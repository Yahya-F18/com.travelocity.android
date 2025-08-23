package ic2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hc2.FlightDetailsHeaderRowData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDisclaimerPopnoteData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lhc2/b;", "Lic2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhc2/b;)Lic2/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic2.b */
/* loaded from: classes19.dex */
public final class C34040b {
    @NotNull
    /* renamed from: a */
    public static final FlightDisclaimerPopnoteData m101381a(@NotNull FlightDetailsHeaderRowData flightDetailsHeaderRowData) {
        Intrinsics.checkNotNullParameter(flightDetailsHeaderRowData, "<this>");
        return new FlightDisclaimerPopnoteData(flightDetailsHeaderRowData.getPopnoteContents(), flightDetailsHeaderRowData.getOverlayData());
    }
}
