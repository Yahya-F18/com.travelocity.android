package w52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsShoppingOfferContent;
import p714wr.FlightsShoppingTextSectionFragment;

/* compiled from: FlightsTertiarySectionContentData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwr/oc;", "Lw52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwr/oc;)Lw52/d;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w52.e */
/* loaded from: classes19.dex */
public final class C78893e {
    @NotNull
    /* renamed from: a */
    public static final FlightsTertiarySectionContentData m247647a(@NotNull FlightsShoppingOfferContent flightsShoppingOfferContent) {
        Intrinsics.checkNotNullParameter(flightsShoppingOfferContent, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = flightsShoppingOfferContent.m254819c().iterator();
        while (it.hasNext()) {
            FlightsShoppingTextSectionFragment flightsShoppingTextSectionFragment = ((FlightsShoppingOfferContent.TertiarySection) it.next()).getFlightsShoppingTextSectionFragment();
            if (flightsShoppingTextSectionFragment != null) {
                arrayList.add(flightsShoppingTextSectionFragment);
            }
        }
        return new FlightsTertiarySectionContentData(C78894f.m247648a(arrayList));
    }
}
