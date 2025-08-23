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

/* compiled from: TripsActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/j2;", "Lma/a;", "Ls30/d2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/d2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/d2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.j2 */
/* loaded from: classes16.dex */
public final class C67425j2 implements InterfaceC46460a<TripsAction> {

    /* renamed from: a */
    @NotNull
    public static final C67425j2 f269860a = new C67425j2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsLinkAction tripsLinkActionM212837a;
        TripsMapAction tripsMapActionFromJson;
        TripsMapDirectionsAction tripsMapDirectionsActionFromJson;
        CopyToClipboardAction copyToClipboardActionM211789a;
        TripsNavigateToManageBookingAction tripsNavigateToManageBookingActionFromJson;
        TripsOpenFullScreenDialogAction tripsOpenFullScreenDialogActionFromJson;
        TripsVirtualAgentInitAction tripsVirtualAgentInitActionM211562a;
        TripsSaveItemToTripAction tripsSaveItemToTripActionM211299a;
        TripsUnsaveItemFromTripAction tripsUnsaveItemFromTripActionM212502a;
        TripsOpenEmailDrawerAction tripsOpenEmailDrawerActionFromJson;
        TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerActionFromJson;
        TripsOpenInviteDrawerAction tripsOpenInviteDrawerActionFromJson;
        TripsUpdateTripAction tripsUpdateTripActionM213006a;
        TripsInviteAction tripsInviteActionM212208a;
        TripsOpenCreateNewTripDrawerForItemAction tripsOpenCreateNewTripDrawerForItemActionFromJson;
        TripsSaveNewTripAction tripsSaveNewTripActionM211614a;
        TripsCreateTripFromItemAction tripsCreateTripFromItemActionM212529a;
        TripsNavigateToViewAction tripsNavigateToViewActionM210777a;
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerActionM212217a;
        TripsMoveItemToTripAction tripsMoveItemToTripActionFromJson;
        TripsOpenSaveToTripDrawerAction tripsOpenSaveToTripDrawerActionM211608a;
        TripsFormAction tripsFormActionM210593a;
        TripsAcceptInviteAndNavigateToOverviewAction tripsAcceptInviteAndNavigateToOverviewActionFromJson;
        TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerActionFromJson;
        TripsChangeItemDatesAction tripsChangeItemDatesActionFromJson;
        TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogActionFromJson;
        TripsOpenDrawerAction tripsOpenDrawerActionM212757a;
        TripsAddToCalendarAction tripsAddToCalendarActionM211949a;
        TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsShareTripAction tripsShareTripActionM210790a = null;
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
            tripsLinkActionM212837a = C67789wd.f271127a.fromJson(reader, customScalarAdapters);
        } else {
            tripsLinkActionM212837a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsMapAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsMapActionFromJson = C67870zd.f271343a.fromJson(reader, customScalarAdapters);
        } else {
            tripsMapActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsMapDirectionsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsMapDirectionsActionFromJson = C67465ke.f269978a.fromJson(reader, customScalarAdapters);
        } else {
            tripsMapDirectionsActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CopyToClipboardAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            copyToClipboardActionM211789a = C67505m.f270079a.fromJson(reader, customScalarAdapters);
        } else {
            copyToClipboardActionM211789a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsNavigateToManageBookingAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsNavigateToManageBookingActionFromJson = C67845yf.f271278a.fromJson(reader, customScalarAdapters);
        } else {
            tripsNavigateToManageBookingActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenFullScreenDialogAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenFullScreenDialogActionFromJson = C67301eh.f269306a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenFullScreenDialogActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsVirtualAgentInitAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsVirtualAgentInitActionM211562a = C67421iq.f269852a.fromJson(reader, customScalarAdapters);
        } else {
            tripsVirtualAgentInitActionM211562a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveItemToTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSaveItemToTripActionM211299a = C67361gl.f269589a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSaveItemToTripActionM211299a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUnsaveItemFromTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUnsaveItemFromTripActionM212502a = C67719to.f270792a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUnsaveItemFromTripActionM212502a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenEmailDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenEmailDrawerActionFromJson = C67218bh.f269012a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenEmailDrawerActionFromJson = null;
        }
        TripsLinkAction tripsLinkAction = tripsLinkActionM212837a;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenEditTripDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenEditTripDrawerActionFromJson = C67846yg.f271280a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenEditTripDrawerActionFromJson = null;
        }
        TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction = tripsOpenEditTripDrawerActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenInviteDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenInviteDrawerActionFromJson = C67385hh.f269687a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenInviteDrawerActionFromJson = null;
        }
        TripsOpenInviteDrawerAction tripsOpenInviteDrawerAction = tripsOpenInviteDrawerActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsUpdateTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUpdateTripActionM213006a = C67854yo.f271296a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUpdateTripActionM213006a = null;
        }
        TripsUpdateTripAction tripsUpdateTripAction = tripsUpdateTripActionM213006a;
        if (C46487n.m146445c(C46487n.m146453k("TripsInviteAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsInviteActionM212208a = C67627qd.f270498a.fromJson(reader, customScalarAdapters);
        } else {
            tripsInviteActionM212208a = null;
        }
        TripsInviteAction tripsInviteAction = tripsInviteActionM212208a;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenCreateNewTripDrawerForItemAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenCreateNewTripDrawerForItemActionFromJson = C67576og.f270270a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenCreateNewTripDrawerForItemActionFromJson = null;
        }
        TripsOpenCreateNewTripDrawerForItemAction tripsOpenCreateNewTripDrawerForItemAction = tripsOpenCreateNewTripDrawerForItemActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveNewTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSaveNewTripActionM211614a = C67444jl.f269904a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSaveNewTripActionM211614a = null;
        }
        TripsSaveNewTripAction tripsSaveNewTripAction = tripsSaveNewTripActionM211614a;
        if (C46487n.m146445c(C46487n.m146453k("TripsCreateTripFromItemAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCreateTripFromItemActionM212529a = C67728u6.f270819a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCreateTripFromItemActionM212529a = null;
        }
        TripsCreateTripFromItemAction tripsCreateTripFromItemAction = tripsCreateTripFromItemActionM212529a;
        if (C46487n.m146445c(C46487n.m146453k("TripsNavigateToViewAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsNavigateToViewActionM210777a = C67245cg.f269067a.fromJson(reader, customScalarAdapters);
        } else {
            tripsNavigateToViewActionM210777a = null;
        }
        TripsNavigateToViewAction tripsNavigateToViewAction = tripsNavigateToViewActionM210777a;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenMoveTripItemDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenMoveTripItemDrawerActionM212217a = C67631qh.f270507a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenMoveTripItemDrawerActionM212217a = null;
        }
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction = tripsOpenMoveTripItemDrawerActionM212217a;
        if (C46487n.m146445c(C46487n.m146453k("TripsMoveItemToTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsMoveItemToTripActionFromJson = C67683sf.f270681a.fromJson(reader, customScalarAdapters);
        } else {
            tripsMoveItemToTripActionFromJson = null;
        }
        TripsMoveItemToTripAction tripsMoveItemToTripAction = tripsMoveItemToTripActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenSaveToTripDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenSaveToTripDrawerActionM211608a = C67441ji.f269898a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenSaveToTripDrawerActionM211608a = null;
        }
        TripsOpenSaveToTripDrawerAction tripsOpenSaveToTripDrawerAction = tripsOpenSaveToTripDrawerActionM211608a;
        if (C46487n.m146445c(C46487n.m146453k("TripsFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsFormActionM210593a = C67184ab.f268883a.fromJson(reader, customScalarAdapters);
        } else {
            tripsFormActionM210593a = null;
        }
        TripsFormAction tripsFormAction = tripsFormActionM210593a;
        if (C46487n.m146445c(C46487n.m146453k("TripsAcceptInviteAndNavigateToOverviewAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsAcceptInviteAndNavigateToOverviewActionFromJson = C67231c2.f269038a.fromJson(reader, customScalarAdapters);
        } else {
            tripsAcceptInviteAndNavigateToOverviewActionFromJson = null;
        }
        TripsAcceptInviteAndNavigateToOverviewAction tripsAcceptInviteAndNavigateToOverviewAction = tripsAcceptInviteAndNavigateToOverviewActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenChangeDatesDatePickerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenChangeDatesDatePickerActionFromJson = C67495lg.f270053a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenChangeDatesDatePickerActionFromJson = null;
        }
        TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerAction = tripsOpenChangeDatesDatePickerActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsChangeItemDatesAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsChangeItemDatesActionFromJson = C67537n4.f270178a.fromJson(reader, customScalarAdapters);
        } else {
            tripsChangeItemDatesActionFromJson = null;
        }
        TripsChangeItemDatesAction tripsChangeItemDatesAction = tripsChangeItemDatesActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenRequestSystemNotificationsDialogAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenRequestSystemNotificationDialogActionFromJson = C67712th.f270778a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenRequestSystemNotificationDialogActionFromJson = null;
        }
        TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction = tripsOpenRequestSystemNotificationDialogActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenDrawerActionM212757a = C67765vg.f271047a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenDrawerActionM212757a = null;
        }
        TripsOpenDrawerAction tripsOpenDrawerAction = tripsOpenDrawerActionM212757a;
        if (C46487n.m146445c(C46487n.m146453k("TripsAddToCalendarAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsAddToCalendarActionM211949a = C67562o2.f270239a.fromJson(reader, customScalarAdapters);
        } else {
            tripsAddToCalendarActionM211949a = null;
        }
        TripsAddToCalendarAction tripsAddToCalendarAction = tripsAddToCalendarActionM211949a;
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenInviteTripItemDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenInviteTripItemDrawerActionFromJson = C67468kh.f269984a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenInviteTripItemDrawerActionFromJson = null;
        }
        TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction = tripsOpenInviteTripItemDrawerActionFromJson;
        if (C46487n.m146445c(C46487n.m146453k("TripsShareTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsShareTripActionM210790a = C67251cm.f269080a.fromJson(reader, customScalarAdapters);
        }
        return new TripsAction(strFromJson, tripsActionFieldsFromJson, tripsLinkAction, tripsMapActionFromJson, tripsMapDirectionsActionFromJson, copyToClipboardActionM211789a, tripsNavigateToManageBookingActionFromJson, tripsOpenFullScreenDialogActionFromJson, tripsVirtualAgentInitActionM211562a, tripsSaveItemToTripActionM211299a, tripsUnsaveItemFromTripActionM212502a, tripsOpenEmailDrawerActionFromJson, tripsOpenEditTripDrawerAction, tripsOpenInviteDrawerAction, tripsUpdateTripAction, tripsInviteAction, tripsOpenCreateNewTripDrawerForItemAction, tripsSaveNewTripAction, tripsCreateTripFromItemAction, tripsNavigateToViewAction, tripsOpenMoveTripItemDrawerAction, tripsMoveItemToTripAction, tripsOpenSaveToTripDrawerAction, tripsFormAction, tripsAcceptInviteAndNavigateToOverviewAction, tripsOpenChangeDatesDatePickerAction, tripsChangeItemDatesAction, tripsOpenRequestSystemNotificationDialogAction, tripsOpenDrawerAction, tripsAddToCalendarAction, tripsOpenInviteTripItemDrawerAction, tripsShareTripActionM210790a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        C67398i2.f269723a.toJson(writer, customScalarAdapters, value.getTripsActionFields());
        if (value.getTripsLinkAction() != null) {
            C67789wd.f271127a.toJson(writer, customScalarAdapters, value.getTripsLinkAction());
        }
        if (value.getTripsMapAction() != null) {
            C67870zd.f271343a.toJson(writer, customScalarAdapters, value.getTripsMapAction());
        }
        if (value.getTripsMapDirectionsAction() != null) {
            C67465ke.f269978a.toJson(writer, customScalarAdapters, value.getTripsMapDirectionsAction());
        }
        if (value.getCopyToClipboardAction() != null) {
            C67505m.f270079a.toJson(writer, customScalarAdapters, value.getCopyToClipboardAction());
        }
        if (value.getTripsNavigateToManageBookingAction() != null) {
            C67845yf.f271278a.toJson(writer, customScalarAdapters, value.getTripsNavigateToManageBookingAction());
        }
        if (value.getTripsOpenFullScreenDialogAction() != null) {
            C67301eh.f269306a.toJson(writer, customScalarAdapters, value.getTripsOpenFullScreenDialogAction());
        }
        if (value.getTripsVirtualAgentInitAction() != null) {
            C67421iq.f269852a.toJson(writer, customScalarAdapters, value.getTripsVirtualAgentInitAction());
        }
        if (value.getTripsSaveItemToTripAction() != null) {
            C67361gl.f269589a.toJson(writer, customScalarAdapters, value.getTripsSaveItemToTripAction());
        }
        if (value.getTripsUnsaveItemFromTripAction() != null) {
            C67719to.f270792a.toJson(writer, customScalarAdapters, value.getTripsUnsaveItemFromTripAction());
        }
        if (value.getTripsOpenEmailDrawerAction() != null) {
            C67218bh.f269012a.toJson(writer, customScalarAdapters, value.getTripsOpenEmailDrawerAction());
        }
        if (value.getTripsOpenEditTripDrawerAction() != null) {
            C67846yg.f271280a.toJson(writer, customScalarAdapters, value.getTripsOpenEditTripDrawerAction());
        }
        if (value.getTripsOpenInviteDrawerAction() != null) {
            C67385hh.f269687a.toJson(writer, customScalarAdapters, value.getTripsOpenInviteDrawerAction());
        }
        if (value.getTripsUpdateTripAction() != null) {
            C67854yo.f271296a.toJson(writer, customScalarAdapters, value.getTripsUpdateTripAction());
        }
        if (value.getTripsInviteAction() != null) {
            C67627qd.f270498a.toJson(writer, customScalarAdapters, value.getTripsInviteAction());
        }
        if (value.getTripsOpenCreateNewTripDrawerForItemAction() != null) {
            C67576og.f270270a.toJson(writer, customScalarAdapters, value.getTripsOpenCreateNewTripDrawerForItemAction());
        }
        if (value.getTripsSaveNewTripAction() != null) {
            C67444jl.f269904a.toJson(writer, customScalarAdapters, value.getTripsSaveNewTripAction());
        }
        if (value.getTripsCreateTripFromItemAction() != null) {
            C67728u6.f270819a.toJson(writer, customScalarAdapters, value.getTripsCreateTripFromItemAction());
        }
        if (value.getTripsNavigateToViewAction() != null) {
            C67245cg.f269067a.toJson(writer, customScalarAdapters, value.getTripsNavigateToViewAction());
        }
        if (value.getTripsOpenMoveTripItemDrawerAction() != null) {
            C67631qh.f270507a.toJson(writer, customScalarAdapters, value.getTripsOpenMoveTripItemDrawerAction());
        }
        if (value.getTripsMoveItemToTripAction() != null) {
            C67683sf.f270681a.toJson(writer, customScalarAdapters, value.getTripsMoveItemToTripAction());
        }
        if (value.getTripsOpenSaveToTripDrawerAction() != null) {
            C67441ji.f269898a.toJson(writer, customScalarAdapters, value.getTripsOpenSaveToTripDrawerAction());
        }
        if (value.getTripsFormAction() != null) {
            C67184ab.f268883a.toJson(writer, customScalarAdapters, value.getTripsFormAction());
        }
        if (value.getTripsAcceptInviteAndNavigateToOverviewAction() != null) {
            C67231c2.f269038a.toJson(writer, customScalarAdapters, value.getTripsAcceptInviteAndNavigateToOverviewAction());
        }
        if (value.getTripsOpenChangeDatesDatePickerAction() != null) {
            C67495lg.f270053a.toJson(writer, customScalarAdapters, value.getTripsOpenChangeDatesDatePickerAction());
        }
        if (value.getTripsChangeItemDatesAction() != null) {
            C67537n4.f270178a.toJson(writer, customScalarAdapters, value.getTripsChangeItemDatesAction());
        }
        if (value.getTripsOpenRequestSystemNotificationDialogAction() != null) {
            C67712th.f270778a.toJson(writer, customScalarAdapters, value.getTripsOpenRequestSystemNotificationDialogAction());
        }
        if (value.getTripsOpenDrawerAction() != null) {
            C67765vg.f271047a.toJson(writer, customScalarAdapters, value.getTripsOpenDrawerAction());
        }
        if (value.getTripsAddToCalendarAction() != null) {
            C67562o2.f270239a.toJson(writer, customScalarAdapters, value.getTripsAddToCalendarAction());
        }
        if (value.getTripsOpenInviteTripItemDrawerAction() != null) {
            C67468kh.f269984a.toJson(writer, customScalarAdapters, value.getTripsOpenInviteTripItemDrawerAction());
        }
        if (value.getTripsShareTripAction() != null) {
            C67251cm.f269080a.toJson(writer, customScalarAdapters, value.getTripsShareTripAction());
        }
    }
}
