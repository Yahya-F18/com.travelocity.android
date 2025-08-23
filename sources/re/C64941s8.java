package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingJourneyDetailsExpandableFragment;

/* compiled from: BookingServicingJourneyDetailsExpandableFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/s8;", "Lma/a;", "Lre/q8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/q8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/q8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.s8 */
/* loaded from: classes13.dex */
public final class C64941s8 implements InterfaceC46460a<BookingServicingJourneyDetailsExpandableFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64941s8 f259804a = new C64941s8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayAnalytics", "badges", "details", "flightJourneyDetails", "link");

    /* renamed from: c */
    public static final int f259806c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingJourneyDetailsExpandableFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        BookingServicingJourneyDetailsExpandableFragment.Details details = null;
        BookingServicingJourneyDetailsExpandableFragment.FlightJourneyDetails flightJourneyDetails = null;
        BookingServicingJourneyDetailsExpandableFragment.Link link = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65027u8.f260293a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64896r8.f259602a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                details = (BookingServicingJourneyDetailsExpandableFragment.Details) C46463b.m146339c(C64990t8.f260060a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                flightJourneyDetails = (BookingServicingJourneyDetailsExpandableFragment.FlightJourneyDetails) C46463b.m146339c(C65075v8.f260539a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                link = (BookingServicingJourneyDetailsExpandableFragment.Link) C46463b.m146338b(C46463b.m146339c(C65124w8.f260763a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (details == null) {
            C46471f.m146418a(reader, "details");
            throw new KotlinNothingValueException();
        }
        if (flightJourneyDetails != null) {
            return new BookingServicingJourneyDetailsExpandableFragment(list, list2, details, flightJourneyDetails, link);
        }
        C46471f.m146418a(reader, "flightJourneyDetails");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingJourneyDetailsExpandableFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65027u8.f260293a, true))).toJson(writer, customScalarAdapters, value.m202457c());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64896r8.f259602a, true))).toJson(writer, customScalarAdapters, value.m202455a());
        writer.mo193593r0("details");
        C46463b.m146339c(C64990t8.f260060a, true).toJson(writer, customScalarAdapters, value.getDetails());
        writer.mo193593r0("flightJourneyDetails");
        C46463b.m146339c(C65075v8.f260539a, true).toJson(writer, customScalarAdapters, value.getFlightJourneyDetails());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146339c(C65124w8.f260763a, true)).toJson(writer, customScalarAdapters, value.getLink());
    }
}
