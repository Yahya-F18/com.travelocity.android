package re;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingClientActionFragment;

/* compiled from: BookingServicingClientActionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/i3;", "Lma/a;", "Lre/g3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/g3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/g3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.i3 */
/* loaded from: classes13.dex */
public final class C64455i3 implements InterfaceC46460a<BookingServicingClientActionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64455i3 f257441a = new C64455i3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "analyticsList");

    /* renamed from: c */
    public static final int f257443c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingClientActionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        BookingServicingClientActionFragment.OnBookingServicingCancellationAction onBookingServicingCancellationActionFromJson;
        BookingServicingClientActionFragment.OnBookingServicingChangeRedirectAction onBookingServicingChangeRedirectActionFromJson;
        BookingServicingClientActionFragment.OnBookingServicingCloseAction onBookingServicingCloseActionFromJson;
        BookingServicingClientActionFragment.OnBookingServicingRefetch onBookingServicingRefetchFromJson;
        BookingServicingClientActionFragment.OnBookingServicingResourceLinkAction onBookingServicingResourceLinkActionFromJson;
        BookingServicingClientActionFragment.OnBookingServicingAppNavigation onBookingServicingAppNavigationFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingClientActionFragment.OnBookingServicingDeeplinkAction onBookingServicingDeeplinkActionFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C64412h3.f257211a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingCancellationAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingCancellationActionFromJson = C64642m3.f258340a.fromJson(reader, customScalarAdapters);
        } else {
            onBookingServicingCancellationActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingChangeRedirectAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingChangeRedirectActionFromJson = C64689n3.f258582a.fromJson(reader, customScalarAdapters);
        } else {
            onBookingServicingChangeRedirectActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingCloseAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingCloseActionFromJson = C64747o3.f258826a.fromJson(reader, customScalarAdapters);
        } else {
            onBookingServicingCloseActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingRefetch"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingRefetchFromJson = C64852q3.f259358a.fromJson(reader, customScalarAdapters);
        } else {
            onBookingServicingRefetchFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingResourceLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingResourceLinkActionFromJson = C64891r3.f259566a.fromJson(reader, customScalarAdapters);
        } else {
            onBookingServicingResourceLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingAppNavigation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingAppNavigationFromJson = C64600l3.f258147a.fromJson(reader, customScalarAdapters);
        } else {
            onBookingServicingAppNavigationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingDeeplinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingDeeplinkActionFromJson = C64801p3.f259105a.fromJson(reader, customScalarAdapters);
        }
        BookingServicingClientActionFragment.OnBookingServicingDeeplinkAction onBookingServicingDeeplinkAction = onBookingServicingDeeplinkActionFromJson;
        if (listFromJson != null) {
            return new BookingServicingClientActionFragment(strFromJson, strFromJson2, listFromJson, onBookingServicingCancellationActionFromJson, onBookingServicingChangeRedirectActionFromJson, onBookingServicingCloseActionFromJson, onBookingServicingRefetchFromJson, onBookingServicingResourceLinkActionFromJson, onBookingServicingAppNavigationFromJson, onBookingServicingDeeplinkAction);
        }
        C46471f.m146418a(reader, "analyticsList");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingClientActionFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analyticsList");
        C46463b.m146337a(C46463b.m146339c(C64412h3.f257211a, true)).toJson(writer, customScalarAdapters, value.m200379b());
        if (value.getOnBookingServicingCancellationAction() != null) {
            C64642m3.f258340a.toJson(writer, customScalarAdapters, value.getOnBookingServicingCancellationAction());
        }
        if (value.getOnBookingServicingChangeRedirectAction() != null) {
            C64689n3.f258582a.toJson(writer, customScalarAdapters, value.getOnBookingServicingChangeRedirectAction());
        }
        if (value.getOnBookingServicingCloseAction() != null) {
            C64747o3.f258826a.toJson(writer, customScalarAdapters, value.getOnBookingServicingCloseAction());
        }
        if (value.getOnBookingServicingRefetch() != null) {
            C64852q3.f259358a.toJson(writer, customScalarAdapters, value.getOnBookingServicingRefetch());
        }
        if (value.getOnBookingServicingResourceLinkAction() != null) {
            C64891r3.f259566a.toJson(writer, customScalarAdapters, value.getOnBookingServicingResourceLinkAction());
        }
        if (value.getOnBookingServicingAppNavigation() != null) {
            C64600l3.f258147a.toJson(writer, customScalarAdapters, value.getOnBookingServicingAppNavigation());
        }
        if (value.getOnBookingServicingDeeplinkAction() != null) {
            C64801p3.f259105a.toJson(writer, customScalarAdapters, value.getOnBookingServicingDeeplinkAction());
        }
    }
}
