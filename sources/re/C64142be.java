package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BookingServicingSummaryFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/be;", "Lma/a;", "Lre/ae;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/ae;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/ae;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.be */
/* loaded from: classes13.dex */
public final class C64142be implements InterfaceC46460a<BookingServicingSummaryFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64142be f255848a = new C64142be();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f255850c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingSummaryFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        BookingServicingCardFragment bookingServicingCardFragmentFromJson;
        BookingServicingFlightRefundSummaryCardFragment bookingServicingFlightRefundSummaryCardFragmentFromJson;
        BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragmentFromJson;
        BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragmentFromJson;
        BookingServicingMessagesFragment bookingServicingMessagesFragmentFromJson;
        BookingServicingMessagingElementFragment bookingServicingMessagingElementFragmentFromJson;
        BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragmentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingExternalComponent bookingServicingExternalComponentFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingCardFragmentFromJson = C64887r1.f259551a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingCardFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingFlightRefundSummaryCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingFlightRefundSummaryCardFragmentFromJson = C65024u5.f260275a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingFlightRefundSummaryCardFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingFlightsTripSummaryCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingFlightsTripSummaryCardFragmentFromJson = C65166x6.f260982a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingFlightsTripSummaryCardFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingItemsBreakdownCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingItemsBreakdownCardFragmentFromJson = C64702n8.f258636a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingItemsBreakdownCardFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingMessages"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingMessagesFragmentFromJson = C64326f9.f256774a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingMessagesFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingMessagingElement"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingMessagingElementFragmentFromJson = C64507j9.f257695a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingMessagingElementFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingFlightsTripDetailedCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingFlightsTripDetailedCardFragmentFromJson = C64939s6.f259789a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingFlightsTripDetailedCardFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingExternalComponent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingExternalComponentFromJson = C64262e5.f256512a.fromJson(reader, customScalarAdapters);
        }
        return new BookingServicingSummaryFragment(strFromJson, bookingServicingCardFragmentFromJson, bookingServicingFlightRefundSummaryCardFragmentFromJson, bookingServicingFlightsTripSummaryCardFragmentFromJson, bookingServicingItemsBreakdownCardFragmentFromJson, bookingServicingMessagesFragmentFromJson, bookingServicingMessagingElementFragmentFromJson, bookingServicingFlightsTripDetailedCardFragmentFromJson, bookingServicingExternalComponentFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingSummaryFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getBookingServicingCardFragment() != null) {
            C64887r1.f259551a.toJson(writer, customScalarAdapters, value.getBookingServicingCardFragment());
        }
        if (value.getBookingServicingFlightRefundSummaryCardFragment() != null) {
            C65024u5.f260275a.toJson(writer, customScalarAdapters, value.getBookingServicingFlightRefundSummaryCardFragment());
        }
        if (value.getBookingServicingFlightsTripSummaryCardFragment() != null) {
            C65166x6.f260982a.toJson(writer, customScalarAdapters, value.getBookingServicingFlightsTripSummaryCardFragment());
        }
        if (value.getBookingServicingItemsBreakdownCardFragment() != null) {
            C64702n8.f258636a.toJson(writer, customScalarAdapters, value.getBookingServicingItemsBreakdownCardFragment());
        }
        if (value.getBookingServicingMessagesFragment() != null) {
            C64326f9.f256774a.toJson(writer, customScalarAdapters, value.getBookingServicingMessagesFragment());
        }
        if (value.getBookingServicingMessagingElementFragment() != null) {
            C64507j9.f257695a.toJson(writer, customScalarAdapters, value.getBookingServicingMessagingElementFragment());
        }
        if (value.getBookingServicingFlightsTripDetailedCardFragment() != null) {
            C64939s6.f259789a.toJson(writer, customScalarAdapters, value.getBookingServicingFlightsTripDetailedCardFragment());
        }
        if (value.getBookingServicingExternalComponent() != null) {
            C64262e5.f256512a.toJson(writer, customScalarAdapters, value.getBookingServicingExternalComponent());
        }
    }
}
