package w52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsShoppingTextSectionFragment;
import v52.StableFlightsShoppingTextSectionContent;

/* compiled from: FlightsTertiarySectionContent.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "Lwr/tc;", "Lw52/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lw52/c;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w52.f */
/* loaded from: classes19.dex */
public final class C78894f {
    @NotNull
    /* renamed from: a */
    public static final FlightsTertiarySectionContent m247648a(@NotNull List<FlightsShoppingTextSectionFragment> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<FlightsShoppingTextSectionFragment.Content> listM255185a = ((FlightsShoppingTextSectionFragment) it.next()).m255185a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM255185a, 10));
            for (FlightsShoppingTextSectionFragment.Content content : listM255185a) {
                arrayList2.add(new StableFlightsShoppingTextSectionContent.StableContent(content.getOnEGDSPlainText(), content.getOnEGDSStylizedText(), content.getOnEGDSSpannableText()));
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        return new FlightsTertiarySectionContent(arrayList);
    }
}
