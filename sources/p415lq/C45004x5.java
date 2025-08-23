package p415lq;

import com.expedia.bookings.utils.Constants;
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
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsExperienceActionButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsExperienceActionButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/x5;", "Lma/a;", "Llq/u5$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/u5$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/u5$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.x5 */
/* loaded from: classes14.dex */
public final class C45004x5 implements InterfaceC46460a<FlightsExperienceActionButton.ClientAction> {

    /* renamed from: a */
    @NotNull
    public static final C45004x5 f180822a = new C45004x5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "analyticsList", "egcsAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsExperienceActionButton.ClientAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        FlightsReturnToPreviousAction flightsReturnToPreviousActionM140771a;
        FlightsResourceLinkAction flightsResourceLinkActionM141880a;
        FlightsResourceRedirectAction flightsResourceRedirectActionM140272a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsTriggerDialogOrSheetAction flightsTriggerDialogOrSheetActionM140274a = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C44985w5.f180753a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146340d(C45023y5.f180869a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsReturnToPreviousAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsReturnToPreviousActionM140771a = C44685gf.f179540a.fromJson(reader, customScalarAdapters);
        } else {
            flightsReturnToPreviousActionM140771a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsResourceLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsResourceLinkActionM141880a = C44956ue.f180672a.fromJson(reader, customScalarAdapters);
        } else {
            flightsResourceLinkActionM141880a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsResourceRedirectAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsResourceRedirectActionM140272a = C44565af.f179036a.fromJson(reader, customScalarAdapters);
        } else {
            flightsResourceRedirectActionM140272a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsTriggerDialogOrSheetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsTriggerDialogOrSheetActionM140274a = C44566ag.f179038a.fromJson(reader, customScalarAdapters);
        }
        FlightsTriggerDialogOrSheetAction flightsTriggerDialogOrSheetAction = flightsTriggerDialogOrSheetActionM140274a;
        if (listFromJson == null) {
            C46471f.m146418a(reader, "analyticsList");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new FlightsExperienceActionButton.ClientAction(strFromJson, strFromJson2, listFromJson, listFromJson2, flightsReturnToPreviousActionM140771a, flightsResourceLinkActionM141880a, flightsResourceRedirectActionM140272a, flightsTriggerDialogOrSheetAction);
        }
        C46471f.m146418a(reader, "egcsAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsExperienceActionButton.ClientAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analyticsList");
        C46463b.m146337a(C46463b.m146339c(C44985w5.f180753a, true)).toJson(writer, customScalarAdapters, value.m141833b());
        writer.mo193593r0("egcsAnalytics");
        C46463b.m146337a(C46463b.m146340d(C45023y5.f180869a, false, 1, null)).toJson(writer, customScalarAdapters, value.m141834c());
        if (value.getFlightsReturnToPreviousAction() != null) {
            C44685gf.f179540a.toJson(writer, customScalarAdapters, value.getFlightsReturnToPreviousAction());
        }
        if (value.getFlightsResourceLinkAction() != null) {
            C44956ue.f180672a.toJson(writer, customScalarAdapters, value.getFlightsResourceLinkAction());
        }
        if (value.getFlightsResourceRedirectAction() != null) {
            C44565af.f179036a.toJson(writer, customScalarAdapters, value.getFlightsResourceRedirectAction());
        }
        if (value.getFlightsTriggerDialogOrSheetAction() != null) {
            C44566ag.f179038a.toJson(writer, customScalarAdapters, value.getFlightsTriggerDialogOrSheetAction());
        }
    }
}
