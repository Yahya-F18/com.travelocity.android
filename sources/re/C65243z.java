package re;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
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
import md0.EnumC50532sp;
import nd0.C54867y2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingChangeFlightInputType;

/* compiled from: BookingChangeFlightInputTypeImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/z;", "Lma/a;", "Lre/y;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/y;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/y;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.z */
/* loaded from: classes13.dex */
public final class C65243z implements InterfaceC46460a<BookingChangeFlightInputType> {

    /* renamed from: a */
    @NotNull
    public static final C65243z f261370a = new C65243z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(CancelUrlParams.airRecordLocatorParam, "client", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "flightSearchCriteria", "opaqueId", "selectedChanges", "tripId", "tripItemId", "tripViewId");

    /* renamed from: c */
    public static final int f261372c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingChangeFlightInputType fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        EnumC50532sp enumC50532sp = null;
        String strFromJson2 = null;
        BookingChangeFlightInputType.FlightSearchCriteria flightSearchCriteria = null;
        String strFromJson3 = null;
        List list = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    enumC50532sp = (EnumC50532sp) C46463b.m146338b(C54867y2.f217267a).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    flightSearchCriteria = (BookingChangeFlightInputType.FlightSearchCriteria) C46463b.m146338b(C46463b.m146339c(C64077a0.f255531a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C64118b0.f255741a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson4 != null) {
                        return new BookingChangeFlightInputType(strFromJson, enumC50532sp, strFromJson2, flightSearchCriteria, strFromJson3, list, strFromJson4, strFromJson5, strFromJson6);
                    }
                    C46471f.m146418a(reader, "tripId");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingChangeFlightInputType value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CancelUrlParams.airRecordLocatorParam);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAirRecordLocator());
        writer.mo193593r0("client");
        C46463b.m146338b(C54867y2.f217267a).toJson(writer, customScalarAdapters, value.getClient());
        writer.mo193593r0(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG);
        c46496r0.toJson(writer, customScalarAdapters, value.getConversationId());
        writer.mo193593r0("flightSearchCriteria");
        C46463b.m146338b(C46463b.m146339c(C64077a0.f255531a, true)).toJson(writer, customScalarAdapters, value.getFlightSearchCriteria());
        writer.mo193593r0("opaqueId");
        c46496r0.toJson(writer, customScalarAdapters, value.getOpaqueId());
        writer.mo193593r0("selectedChanges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C64118b0.f255741a, false, 1, null))).toJson(writer, customScalarAdapters, value.m203875f());
        writer.mo193593r0("tripId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTripId());
        writer.mo193593r0("tripItemId");
        c46496r0.toJson(writer, customScalarAdapters, value.getTripItemId());
        writer.mo193593r0("tripViewId");
        c46496r0.toJson(writer, customScalarAdapters, value.getTripViewId());
    }
}
