package v52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsShoppingTextSectionFragment;
import v52.StableFlightsShoppingTextSectionContent;

/* compiled from: StableFlightsShoppingTextSectionContent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwr/tc;", "Lv52/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwr/tc;)Lv52/g;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v52.h */
/* loaded from: classes19.dex */
public final class C77288h {
    @NotNull
    /* renamed from: a */
    public static final StableFlightsShoppingTextSectionContent m242578a(@NotNull FlightsShoppingTextSectionFragment flightsShoppingTextSectionFragment) {
        Intrinsics.checkNotNullParameter(flightsShoppingTextSectionFragment, "<this>");
        List<FlightsShoppingTextSectionFragment.Content> listM255185a = flightsShoppingTextSectionFragment.m255185a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM255185a, 10));
        for (FlightsShoppingTextSectionFragment.Content content : listM255185a) {
            arrayList.add(new StableFlightsShoppingTextSectionContent.StableContent(content.getOnEGDSPlainText(), content.getOnEGDSStylizedText(), content.getOnEGDSSpannableText()));
        }
        return new StableFlightsShoppingTextSectionContent(arrayList);
    }
}
