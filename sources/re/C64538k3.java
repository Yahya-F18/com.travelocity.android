package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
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
import re.BookingServicingClientActionFragment;

/* compiled from: BookingServicingClientActionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/k3;", "Lma/a;", "Lre/g3$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/g3$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/g3$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.k3 */
/* loaded from: classes13.dex */
public final class C64538k3 implements InterfaceC46460a<BookingServicingClientActionFragment.Destination> {

    /* renamed from: a */
    @NotNull
    public static final C64538k3 f257859a = new C64538k3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f257861c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingClientActionFragment.Destination fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        BookingServicingCancelView bookingServicingCancelViewFromJson;
        BookingServicingPreviousView bookingServicingPreviousViewFromJson;
        BookingServicingChangeView bookingServicingChangeViewFromJson;
        BookingServicingAcceptView bookingServicingAcceptViewFromJson;
        BookingServicingSearchView bookingServicingSearchViewFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingHeadsUpView bookingServicingHeadsUpViewFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingCancelView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingCancelViewFromJson = C64497j1.f257638a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingCancelViewFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingPreviousView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingPreviousViewFromJson = C65213y9.f261193a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingPreviousViewFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingChangeView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingChangeViewFromJson = C64082a3.f255555a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingChangeViewFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingAcceptView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingAcceptViewFromJson = C64639m0.f258322a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingAcceptViewFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingSearchView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingSearchViewFromJson = C64905rc.f259641a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingSearchViewFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingHeadsUpView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingHeadsUpViewFromJson = C64265e8.f256530a.fromJson(reader, customScalarAdapters);
        }
        return new BookingServicingClientActionFragment.Destination(strFromJson, bookingServicingCancelViewFromJson, bookingServicingPreviousViewFromJson, bookingServicingChangeViewFromJson, bookingServicingAcceptViewFromJson, bookingServicingSearchViewFromJson, bookingServicingHeadsUpViewFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingClientActionFragment.Destination value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getBookingServicingCancelView() != null) {
            C64497j1.f257638a.toJson(writer, customScalarAdapters, value.getBookingServicingCancelView());
        }
        if (value.getBookingServicingPreviousView() != null) {
            C65213y9.f261193a.toJson(writer, customScalarAdapters, value.getBookingServicingPreviousView());
        }
        if (value.getBookingServicingChangeView() != null) {
            C64082a3.f255555a.toJson(writer, customScalarAdapters, value.getBookingServicingChangeView());
        }
        if (value.getBookingServicingAcceptView() != null) {
            C64639m0.f258322a.toJson(writer, customScalarAdapters, value.getBookingServicingAcceptView());
        }
        if (value.getBookingServicingSearchView() != null) {
            C64905rc.f259641a.toJson(writer, customScalarAdapters, value.getBookingServicingSearchView());
        }
        if (value.getBookingServicingHeadsUpView() != null) {
            C64265e8.f256530a.toJson(writer, customScalarAdapters, value.getBookingServicingHeadsUpView());
        }
    }
}
