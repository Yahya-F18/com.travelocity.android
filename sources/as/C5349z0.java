package as;

import as.FlightsExperienceActionButtonFragment;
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
import p185dq.C22908d1;
import p185dq.C22910e0;
import p185dq.C22915h;
import p185dq.FlightClickActionFragment;
import p185dq.FlightResourceLinkActionFragment;
import p185dq.FlightsStepperActionFragment;
import p415lq.C44824nf;
import p415lq.FlightsSelectionActionFragment;
import p714wr.C80471k5;
import p714wr.FlightsClientActionFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsExperienceActionButtonFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/z0;", "Lma/a;", "Las/x0$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/x0$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/x0$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.z0 */
/* loaded from: classes14.dex */
public final class C5349z0 implements InterfaceC46460a<FlightsExperienceActionButtonFragment.ClientAction> {

    /* renamed from: a */
    @NotNull
    public static final C5349z0 f28982a = new C5349z0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f28984c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsExperienceActionButtonFragment.ClientAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        FlightsSelectionActionFragment flightsSelectionActionFragmentFromJson;
        FlightsStepperActionFragment flightsStepperActionFragmentM67103a;
        FlightResourceLinkActionFragment flightResourceLinkActionFragmentM67112a;
        FlightsTriggerDialogOrSheetAction flightsTriggerDialogOrSheetActionM24897a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightClickActionFragment flightClickActionFragmentM67139a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        reader.rewind();
        FlightsClientActionFragment flightsClientActionFragmentM254476a = C80471k5.f332710a.fromJson(reader, customScalarAdapters);
        if (C46487n.m146445c(C46487n.m146453k("FlightsSelectionAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsSelectionActionFragmentFromJson = C44824nf.f180070a.fromJson(reader, customScalarAdapters);
        } else {
            flightsSelectionActionFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsStepperAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsStepperActionFragmentM67103a = C22908d1.f79311a.fromJson(reader, customScalarAdapters);
        } else {
            flightsStepperActionFragmentM67103a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsResourceLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightResourceLinkActionFragmentM67112a = C22910e0.f79321a.fromJson(reader, customScalarAdapters);
        } else {
            flightResourceLinkActionFragmentM67112a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsTriggerDialogOrSheetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsTriggerDialogOrSheetActionM24897a = C5333w5.f28900a.fromJson(reader, customScalarAdapters);
        } else {
            flightsTriggerDialogOrSheetActionM24897a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsClickAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightClickActionFragmentM67139a = C22915h.f79352a.fromJson(reader, customScalarAdapters);
        }
        return new FlightsExperienceActionButtonFragment.ClientAction(strFromJson, flightsClientActionFragmentM254476a, flightsSelectionActionFragmentFromJson, flightsStepperActionFragmentM67103a, flightResourceLinkActionFragmentM67112a, flightsTriggerDialogOrSheetActionM24897a, flightClickActionFragmentM67139a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsExperienceActionButtonFragment.ClientAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        C80471k5.f332710a.toJson(writer, customScalarAdapters, value.getFlightsClientActionFragment());
        if (value.getFlightsSelectionActionFragment() != null) {
            C44824nf.f180070a.toJson(writer, customScalarAdapters, value.getFlightsSelectionActionFragment());
        }
        if (value.getFlightsStepperActionFragment() != null) {
            C22908d1.f79311a.toJson(writer, customScalarAdapters, value.getFlightsStepperActionFragment());
        }
        if (value.getFlightResourceLinkActionFragment() != null) {
            C22910e0.f79321a.toJson(writer, customScalarAdapters, value.getFlightResourceLinkActionFragment());
        }
        if (value.getFlightsTriggerDialogOrSheetAction() != null) {
            C5333w5.f28900a.toJson(writer, customScalarAdapters, value.getFlightsTriggerDialogOrSheetAction());
        }
        if (value.getFlightClickActionFragment() != null) {
            C22915h.f79352a.toJson(writer, customScalarAdapters, value.getFlightClickActionFragment());
        }
    }
}
