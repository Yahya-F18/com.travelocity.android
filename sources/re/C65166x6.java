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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingFlightsTripSummaryCardFragment;

/* compiled from: BookingServicingFlightsTripSummaryCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/x6;", "Lma/a;", "Lre/v6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/v6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/v6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.x6 */
/* loaded from: classes13.dex */
public final class C65166x6 implements InterfaceC46460a<BookingServicingFlightsTripSummaryCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65166x6 f260982a = new C65166x6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "tripSummaryDescription", "tripSummaryAnalytics", "tripSummaryHeading", "legs", "subheading", "travelers", "travelersTripType", "tripSummaryExpando");

    /* renamed from: c */
    public static final int f260984c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingFlightsTripSummaryCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingFlightsTripSummaryCardFragment.Badge badge = null;
        List listFromJson = null;
        List list = null;
        String strFromJson = null;
        List listFromJson2 = null;
        String strFromJson2 = null;
        List list2 = null;
        String strFromJson3 = null;
        BookingServicingFlightsTripSummaryCardFragment.TripSummaryExpando tripSummaryExpando = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    badge = (BookingServicingFlightsTripSummaryCardFragment.Badge) C46463b.m146338b(C46463b.m146339c(C65122w6.f260739a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C64130b7.f255796a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64086a7.f255579a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C65210y6.f261175a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65255z6.f261423a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    tripSummaryExpando = (BookingServicingFlightsTripSummaryCardFragment.TripSummaryExpando) C46463b.m146338b(C46463b.m146339c(C64182c7.f256056a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "tripSummaryDescription");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new BookingServicingFlightsTripSummaryCardFragment(badge, listFromJson, list, strFromJson, listFromJson2, strFromJson2, list2, strFromJson3, tripSummaryExpando);
                    }
                    C46471f.m146418a(reader, "legs");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingFlightsTripSummaryCardFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C65122w6.f260739a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("tripSummaryDescription");
        C46463b.m146337a(C46463b.m146339c(C64130b7.f255796a, true)).toJson(writer, customScalarAdapters, value.m203389g());
        writer.mo193593r0("tripSummaryAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64086a7.f255579a, true))).toJson(writer, customScalarAdapters, value.m203388f());
        writer.mo193593r0("tripSummaryHeading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getTripSummaryHeading());
        writer.mo193593r0("legs");
        C46463b.m146337a(C46463b.m146339c(C65210y6.f261175a, true)).toJson(writer, customScalarAdapters, value.m203384b());
        writer.mo193593r0("subheading");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubheading());
        writer.mo193593r0("travelers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65255z6.f261423a, true))).toJson(writer, customScalarAdapters, value.m203386d());
        writer.mo193593r0("travelersTripType");
        c46496r0.toJson(writer, customScalarAdapters, value.getTravelersTripType());
        writer.mo193593r0("tripSummaryExpando");
        C46463b.m146338b(C46463b.m146339c(C64182c7.f256056a, true)).toJson(writer, customScalarAdapters, value.getTripSummaryExpando());
    }
}
