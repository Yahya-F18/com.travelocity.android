package s30;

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

/* compiled from: TripsMenuListItemActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/ff;", "Lma/a;", "Ls30/ef;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/ef;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/ef;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ff */
/* loaded from: classes16.dex */
public final class C67327ff implements InterfaceC46460a<TripsMenuListItemAction> {

    /* renamed from: a */
    @NotNull
    public static final C67327ff f269406a = new C67327ff();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsMenuListItemAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsLinkAction tripsLinkActionFromJson;
        TripsOpenDialogAction tripsOpenDialogActionFromJson;
        TripsNavigateToViewAction tripsNavigateToViewActionFromJson;
        TripsSaveItemToTripAction tripsSaveItemToTripActionFromJson;
        TripsOpenEmailDrawerAction tripsOpenEmailDrawerActionFromJson;
        TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerActionFromJson;
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerActionFromJson;
        TripsOpenSaveToTripDrawerAction tripsOpenSaveToTripDrawerActionFromJson;
        TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerActionFromJson;
        TripsVirtualAgentInitAction tripsVirtualAgentInitActionFromJson;
        TripsAddToWalletAction tripsAddToWalletActionFromJson;
        TripsAddToCalendarAction tripsAddToCalendarActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        reader.rewind();
        TripsActionFields tripsActionFieldsFromJson = C67398i2.f269723a.fromJson(reader, customScalarAdapters);
        if (C46487n.m146445c(C46487n.m146453k("TripsLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsLinkActionFromJson = C67789wd.f271127a.fromJson(reader, customScalarAdapters);
        } else {
            tripsLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenDialogAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenDialogActionFromJson = C67657rg.f270598a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenDialogActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsNavigateToViewAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsNavigateToViewActionFromJson = C67245cg.f269067a.fromJson(reader, customScalarAdapters);
        } else {
            tripsNavigateToViewActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveItemToTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSaveItemToTripActionFromJson = C67361gl.f269589a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSaveItemToTripActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenEmailDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenEmailDrawerActionFromJson = C67218bh.f269012a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenEmailDrawerActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenEditTripDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenEditTripDrawerActionFromJson = C67846yg.f271280a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenEditTripDrawerActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenMoveTripItemDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenMoveTripItemDrawerActionFromJson = C67631qh.f270507a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenMoveTripItemDrawerActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenSaveToTripDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenSaveToTripDrawerActionFromJson = C67441ji.f269898a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenSaveToTripDrawerActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenChangeDatesDatePickerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenChangeDatesDatePickerActionFromJson = C67495lg.f270053a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenChangeDatesDatePickerActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsVirtualAgentInitAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsVirtualAgentInitActionFromJson = C67421iq.f269852a.fromJson(reader, customScalarAdapters);
        } else {
            tripsVirtualAgentInitActionFromJson = null;
        }
        TripsLinkAction tripsLinkAction = tripsLinkActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsAddToWalletAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsAddToWalletActionFromJson = C67670s2.f270643a.fromJson(reader, customScalarAdapters);
        } else {
            tripsAddToWalletActionFromJson = null;
        }
        TripsAddToWalletAction tripsAddToWalletAction = tripsAddToWalletActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsAddToCalendarAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsAddToCalendarActionFromJson = C67562o2.f270239a.fromJson(reader, customScalarAdapters);
        } else {
            tripsAddToCalendarActionFromJson = null;
        }
        TripsAddToCalendarAction tripsAddToCalendarAction = tripsAddToCalendarActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenInviteTripItemDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenInviteTripItemDrawerActionFromJson = C67468kh.f269984a.fromJson(reader, customScalarAdapters);
        }
        return new TripsMenuListItemAction(strFromJson, tripsActionFieldsFromJson, tripsLinkAction, tripsOpenDialogActionFromJson, tripsNavigateToViewActionFromJson, tripsSaveItemToTripActionFromJson, tripsOpenEmailDrawerActionFromJson, tripsOpenEditTripDrawerActionFromJson, tripsOpenMoveTripItemDrawerActionFromJson, tripsOpenSaveToTripDrawerActionFromJson, tripsOpenChangeDatesDatePickerActionFromJson, tripsVirtualAgentInitActionFromJson, tripsAddToWalletAction, tripsAddToCalendarAction, tripsOpenInviteTripItemDrawerActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsMenuListItemAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        C67398i2.f269723a.toJson(writer, customScalarAdapters, value.getTripsActionFields());
        if (value.getTripsLinkAction() != null) {
            C67789wd.f271127a.toJson(writer, customScalarAdapters, value.getTripsLinkAction());
        }
        if (value.getTripsOpenDialogAction() != null) {
            C67657rg.f270598a.toJson(writer, customScalarAdapters, value.getTripsOpenDialogAction());
        }
        if (value.getTripsNavigateToViewAction() != null) {
            C67245cg.f269067a.toJson(writer, customScalarAdapters, value.getTripsNavigateToViewAction());
        }
        if (value.getTripsSaveItemToTripAction() != null) {
            C67361gl.f269589a.toJson(writer, customScalarAdapters, value.getTripsSaveItemToTripAction());
        }
        if (value.getTripsOpenEmailDrawerAction() != null) {
            C67218bh.f269012a.toJson(writer, customScalarAdapters, value.getTripsOpenEmailDrawerAction());
        }
        if (value.getTripsOpenEditTripDrawerAction() != null) {
            C67846yg.f271280a.toJson(writer, customScalarAdapters, value.getTripsOpenEditTripDrawerAction());
        }
        if (value.getTripsOpenMoveTripItemDrawerAction() != null) {
            C67631qh.f270507a.toJson(writer, customScalarAdapters, value.getTripsOpenMoveTripItemDrawerAction());
        }
        if (value.getTripsOpenSaveToTripDrawerAction() != null) {
            C67441ji.f269898a.toJson(writer, customScalarAdapters, value.getTripsOpenSaveToTripDrawerAction());
        }
        if (value.getTripsOpenChangeDatesDatePickerAction() != null) {
            C67495lg.f270053a.toJson(writer, customScalarAdapters, value.getTripsOpenChangeDatesDatePickerAction());
        }
        if (value.getTripsVirtualAgentInitAction() != null) {
            C67421iq.f269852a.toJson(writer, customScalarAdapters, value.getTripsVirtualAgentInitAction());
        }
        if (value.getTripsAddToWalletAction() != null) {
            C67670s2.f270643a.toJson(writer, customScalarAdapters, value.getTripsAddToWalletAction());
        }
        if (value.getTripsAddToCalendarAction() != null) {
            C67562o2.f270239a.toJson(writer, customScalarAdapters, value.getTripsAddToCalendarAction());
        }
        if (value.getTripsOpenInviteTripItemDrawerAction() != null) {
            C67468kh.f269984a.toJson(writer, customScalarAdapters, value.getTripsOpenInviteTripItemDrawerAction());
        }
    }
}
