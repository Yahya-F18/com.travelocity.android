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

/* compiled from: BookingServicingCardElementImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/p1;", "Lma/a;", "Lre/o1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/o1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/o1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.p1 */
/* loaded from: classes13.dex */
public final class C64799p1 implements InterfaceC46460a<BookingServicingCardElement> {

    /* renamed from: a */
    @NotNull
    public static final C64799p1 f259093a = new C64799p1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f259095c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingCardElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        BookingServicingCardCallToActionFragment bookingServicingCardCallToActionFragmentFromJson;
        BookingServicingCheckboxesAreaFragment bookingServicingCheckboxesAreaFragmentFromJson;
        BookingServicingTextFragment bookingServicingTextFragmentFromJson;
        BookingServicingTextsFragment bookingServicingTextsFragmentFromJson;
        BookingServicingSearchForm bookingServicingSearchFormFromJson;
        BookingServicingLink bookingServicingLinkFromJson;
        BookingServicingCustomTriggerDatePickerFragment bookingServicingCustomTriggerDatePickerFragmentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingCustomTriggerTravelerSelectorFragment bookingServicingCustomTriggerTravelerSelectorFragmentFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingCardCallToAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingCardCallToActionFragmentFromJson = C64640m1.f258328a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingCardCallToActionFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingCheckboxesArea"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingCheckboxesAreaFragmentFromJson = C64220d3.f256246a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingCheckboxesAreaFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingTextFragmentFromJson = C64426he.f257300a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingTextFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingTexts"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingTextsFragmentFromJson = C64612le.f258217a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingTextsFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingSearchForm"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingSearchFormFromJson = C64473ic.f257532a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingSearchFormFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingLinkFromJson = C65276z8.f261482a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingCustomTriggerDatePicker"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingCustomTriggerDatePickerFragmentFromJson = C65069v3.f260473a.fromJson(reader, customScalarAdapters);
        } else {
            bookingServicingCustomTriggerDatePickerFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingCustomTriggerTravelerSelector"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bookingServicingCustomTriggerTravelerSelectorFragmentFromJson = C64179c4.f256034a.fromJson(reader, customScalarAdapters);
        }
        return new BookingServicingCardElement(strFromJson, bookingServicingCardCallToActionFragmentFromJson, bookingServicingCheckboxesAreaFragmentFromJson, bookingServicingTextFragmentFromJson, bookingServicingTextsFragmentFromJson, bookingServicingSearchFormFromJson, bookingServicingLinkFromJson, bookingServicingCustomTriggerDatePickerFragmentFromJson, bookingServicingCustomTriggerTravelerSelectorFragmentFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingCardElement value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getBookingServicingCardCallToActionFragment() != null) {
            C64640m1.f258328a.toJson(writer, customScalarAdapters, value.getBookingServicingCardCallToActionFragment());
        }
        if (value.getBookingServicingCheckboxesAreaFragment() != null) {
            C64220d3.f256246a.toJson(writer, customScalarAdapters, value.getBookingServicingCheckboxesAreaFragment());
        }
        if (value.getBookingServicingTextFragment() != null) {
            C64426he.f257300a.toJson(writer, customScalarAdapters, value.getBookingServicingTextFragment());
        }
        if (value.getBookingServicingTextsFragment() != null) {
            C64612le.f258217a.toJson(writer, customScalarAdapters, value.getBookingServicingTextsFragment());
        }
        if (value.getBookingServicingSearchForm() != null) {
            C64473ic.f257532a.toJson(writer, customScalarAdapters, value.getBookingServicingSearchForm());
        }
        if (value.getBookingServicingLink() != null) {
            C65276z8.f261482a.toJson(writer, customScalarAdapters, value.getBookingServicingLink());
        }
        if (value.getBookingServicingCustomTriggerDatePickerFragment() != null) {
            C65069v3.f260473a.toJson(writer, customScalarAdapters, value.getBookingServicingCustomTriggerDatePickerFragment());
        }
        if (value.getBookingServicingCustomTriggerTravelerSelectorFragment() != null) {
            C64179c4.f256034a.toJson(writer, customScalarAdapters, value.getBookingServicingCustomTriggerTravelerSelectorFragment());
        }
    }
}
