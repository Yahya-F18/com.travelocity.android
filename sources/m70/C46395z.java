package m70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import m70.TripsUIBookingSummaryContentFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIBookingSummaryContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lm70/z;", "Lma/a;", "Lm70/r;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lm70/r;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lm70/r;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m70.z */
/* loaded from: classes16.dex */
public final class C46395z implements InterfaceC46460a<TripsUIBookingSummaryContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C46395z f186066a = new C46395z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "secondaries", "additionalInformation", "bookingSummaryInformation", "bookedByInfo", "actionCards", "bookingElements", "bookingSummaryCTAs");

    /* renamed from: c */
    public static final int f186068c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIBookingSummaryContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        TripsUIBookingSummaryContentFragment.BookedByInfo bookedByInfo = null;
        List list4 = null;
        TripsUIBookingSummaryContentFragment.BookingElements bookingElements = null;
        List list5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C46393y.f186060a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C46383t.f186024a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46391x.f186054a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bookedByInfo = (TripsUIBookingSummaryContentFragment.BookedByInfo) C46463b.m146338b(C46463b.m146339c(C46385u.f186030a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46381s.f186018a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bookingElements = (TripsUIBookingSummaryContentFragment.BookingElements) C46463b.m146339c(C46387v.f186042a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46389w.f186048a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (bookingElements != null) {
                        return new TripsUIBookingSummaryContentFragment(strFromJson, list, list2, list3, bookedByInfo, list4, bookingElements, list5);
                    }
                    C46471f.m146418a(reader, "bookingElements");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIBookingSummaryContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C46393y.f186060a, false, 1, null))).toJson(writer, customScalarAdapters, value.m146131h());
        writer.mo193593r0("additionalInformation");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C46383t.f186024a, false, 1, null))).toJson(writer, customScalarAdapters, value.m146125b());
        writer.mo193593r0("bookingSummaryInformation");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46391x.f186054a, true))).toJson(writer, customScalarAdapters, value.m146129f());
        writer.mo193593r0("bookedByInfo");
        C46463b.m146338b(C46463b.m146339c(C46385u.f186030a, true)).toJson(writer, customScalarAdapters, value.getBookedByInfo());
        writer.mo193593r0("actionCards");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46381s.f186018a, true))).toJson(writer, customScalarAdapters, value.m146124a());
        writer.mo193593r0("bookingElements");
        C46463b.m146339c(C46387v.f186042a, true).toJson(writer, customScalarAdapters, value.getBookingElements());
        writer.mo193593r0("bookingSummaryCTAs");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46389w.f186048a, true))).toJson(writer, customScalarAdapters, value.m146128e());
    }
}
