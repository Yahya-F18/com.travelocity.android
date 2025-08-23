package so;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import ro.AndroidFlightsResultsFlightsSearchQuery;

/* compiled from: AndroidFlightsResultsFlightsSearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lso/p0;", "Lma/a;", "Lro/c$r;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lro/c$r;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lro/c$r;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: so.p0 */
/* loaded from: classes14.dex */
public final class C69468p0 implements InterfaceC46460a<AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult> {

    /* renamed from: a */
    @NotNull
    public static final C69468p0 f278379a = new C69468p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityMessage", "appliedFilterAccessibility", "appliedSortingAccessibility", "pinnedListingUnavailableMessage", "listings", "flightsListingsAnalytics", "toasts");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List list = null;
        AndroidFlightsResultsFlightsSearchQuery.FlightsListingsAnalytics flightsListingsAnalytics = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69460m0.f278361a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    flightsListingsAnalytics = (AndroidFlightsResultsFlightsSearchQuery.FlightsListingsAnalytics) C46463b.m146340d(C69445h0.f278326a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69431c1.f278296a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (flightsListingsAnalytics != null) {
                        return new AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult(strFromJson, strFromJson2, strFromJson3, strFromJson4, list, flightsListingsAnalytics, list2);
                    }
                    C46471f.m146418a(reader, "flightsListingsAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("appliedFilterAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getAppliedFilterAccessibility());
        writer.mo193593r0("appliedSortingAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getAppliedSortingAccessibility());
        writer.mo193593r0("pinnedListingUnavailableMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getPinnedListingUnavailableMessage());
        writer.mo193593r0("listings");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69460m0.f278361a, true))).toJson(writer, customScalarAdapters, value.m206222e());
        writer.mo193593r0("flightsListingsAnalytics");
        C46463b.m146340d(C69445h0.f278326a, false, 1, null).toJson(writer, customScalarAdapters, value.getFlightsListingsAnalytics());
        writer.mo193593r0("toasts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69431c1.f278296a, true))).toJson(writer, customScalarAdapters, value.m206224g());
    }
}
