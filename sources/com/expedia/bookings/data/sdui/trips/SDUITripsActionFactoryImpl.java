package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.Coords;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUILineOfBusinessDomainKt;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.SDUIUriFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cr3;
import md0.cw3;
import md0.cx3;
import md0.wq3;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.CopyToClipboardAction;
import s30.TripCreationMetadata;
import s30.TripsAcceptInviteAndNavigateToOverviewAction;
import s30.TripsAction;
import s30.TripsAddToCalendarAction;
import s30.TripsChangeItemDatesAction;
import s30.TripsCreateEmptyTrip;
import s30.TripsCreateTripFromItem;
import s30.TripsCreateTripFromItemAction;
import s30.TripsCreateTripFromMovedItem;
import s30.TripsFormAction;
import s30.TripsInvite;
import s30.TripsInviteAction;
import s30.TripsLinkAction;
import s30.TripsMapAction;
import s30.TripsMapData;
import s30.TripsMapDirectionsAction;
import s30.TripsMoveItemToTripAction;
import s30.TripsMoveTripItemData;
import s30.TripsNavigateToManageBookingAction;
import s30.TripsNavigateToViewAction;
import s30.TripsOpenChangeDatesDatePickerAction;
import s30.TripsOpenCreateNewTripDrawerForItemAction;
import s30.TripsOpenDrawerAction;
import s30.TripsOpenEditTripDrawerAction;
import s30.TripsOpenEmailDrawerAction;
import s30.TripsOpenFullScreenDialogAction;
import s30.TripsOpenInviteDrawerAction;
import s30.TripsOpenInviteTripItemDrawerAction;
import s30.TripsOpenMoveTripItemDrawerAction;
import s30.TripsOpenSaveToTripDrawerAction;
import s30.TripsSaveItemToTripAction;
import s30.TripsSaveNewTripAction;
import s30.TripsSendItineraryEmail;
import s30.TripsUnsaveItemFromTripAction;
import s30.TripsUpdateTrip;
import s30.TripsUpdateTripAction;
import s30.TripsVirtualAgentInitAction;

/* compiled from: SDUITripsActionFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "Lcom/expedia/bookings/data/sdui/SDUIUriFactory;", "uriFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogActionFactory;", "fullScreenDialogActionFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;", "emitSignalFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIUriFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogActionFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;)V", "Ls30/d2;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "create", "(Ls30/d2;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "Lcom/expedia/bookings/data/sdui/SDUIUriFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsActionFactoryImpl implements SDUITripsActionFactory {

    @NotNull
    private final SDUITripsEmitSignalFactory emitSignalFactory;

    @NotNull
    private final SDUITripsFullScreenDialogActionFactory fullScreenDialogActionFactory;

    @NotNull
    private final SDUIUriFactory uriFactory;

    public SDUITripsActionFactoryImpl(@NotNull SDUIUriFactory uriFactory, @NotNull SDUITripsFullScreenDialogActionFactory fullScreenDialogActionFactory, @NotNull SDUITripsEmitSignalFactory emitSignalFactory) {
        Intrinsics.checkNotNullParameter(uriFactory, "uriFactory");
        Intrinsics.checkNotNullParameter(fullScreenDialogActionFactory, "fullScreenDialogActionFactory");
        Intrinsics.checkNotNullParameter(emitSignalFactory, "emitSignalFactory");
        this.uriFactory = uriFactory;
        this.fullScreenDialogActionFactory = fullScreenDialogActionFactory;
        this.emitSignalFactory = emitSignalFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsActionFactory
    public SDUITripsAction create(@NotNull TripsAction action) {
        SDUITripPlan sDUITripPlan;
        SDUITripItem sDUITripItem;
        TripsCreateTripFromMovedItem tripsCreateTripFromMovedItem;
        TripsCreateTripFromMovedItem.Item item;
        TripsCreateTripFromItem tripsCreateTripFromItem;
        TripsInvite.Overview overview;
        TripsInvite.Overview overview2;
        String tripViewId;
        SDUITripCreationMetadata sDUITripCreationMetadata;
        TripsCreateEmptyTrip tripsCreateEmptyTrip;
        TripsCreateEmptyTrip.Metadata metadata;
        TripCreationMetadata tripCreationMetadata;
        SDUITripPlan sDUITripPlan2;
        SDUITripItem sDUITripItem2;
        List listM123527n;
        List<TripsUpdateTrip.EmitSignal> listM212622a;
        TripsUpdateTrip.Overview overview3;
        TripsUpdateTrip.Overview overview4;
        String tripViewId2;
        String tripViewId3;
        String tripItemId;
        TripsSendItineraryEmail tripsSendItineraryEmail;
        ClickstreamAnalytics clickstreamAnalytics;
        SDUITripPlan sDUITripPlan3;
        SDUITripCreationMetadata sDUITripCreationMetadata2;
        TripCreationMetadata tripCreationMetadata2;
        SDUITripPlan sDUITripPlan4;
        SDUITripItem sDUITripItem3;
        SDUITripCreationMetadata sDUITripCreationMetadata3;
        TripCreationMetadata tripCreationMetadata3;
        SDUITripPlan sDUITripPlan5;
        SDUITripItem sDUITripItem4;
        List listM123527n2;
        TripsLinkAction.ClickstreamAnalytics clickstreamAnalytics2;
        ClickstreamAnalytics clickstreamAnalytics3;
        Intrinsics.checkNotNullParameter(action, "action");
        SDUIAnalytics sDUIAnalytics$default = SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics(), null, 1, null);
        boolean enabledForOfflineView = action.getTripsActionFields().getEnabledForOfflineView();
        TripsMapAction tripsMapAction = action.getTripsMapAction();
        TripsMapDirectionsAction tripsMapDirectionsAction = action.getTripsMapDirectionsAction();
        TripsVirtualAgentInitAction tripsVirtualAgentInitAction = action.getTripsVirtualAgentInitAction();
        TripsLinkAction tripsLinkAction = action.getTripsLinkAction();
        SDUIClickstreamAnalytics sDUIClickstreamAnalytics = (tripsLinkAction == null || (clickstreamAnalytics2 = tripsLinkAction.getClickstreamAnalytics()) == null || (clickstreamAnalytics3 = clickstreamAnalytics2.getClickstreamAnalytics()) == null) ? null : SDUIAnalyticsExtensionsKt.toSDUIClickstreamAnalytics(clickstreamAnalytics3);
        TripsOpenFullScreenDialogAction tripsOpenFullScreenDialogAction = action.getTripsOpenFullScreenDialogAction();
        CopyToClipboardAction copyToClipboardAction = action.getCopyToClipboardAction();
        TripsNavigateToManageBookingAction tripsNavigateToManageBookingAction = action.getTripsNavigateToManageBookingAction();
        TripsSaveItemToTripAction tripsSaveItemToTripAction = action.getTripsSaveItemToTripAction();
        TripsUnsaveItemFromTripAction tripsUnsaveItemFromTripAction = action.getTripsUnsaveItemFromTripAction();
        TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction = action.getTripsOpenEmailDrawerAction();
        TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction = action.getTripsOpenEditTripDrawerAction();
        TripsOpenInviteDrawerAction tripsOpenInviteDrawerAction = action.getTripsOpenInviteDrawerAction();
        TripsUpdateTripAction tripsUpdateTripAction = action.getTripsUpdateTripAction();
        TripsInviteAction tripsInviteAction = action.getTripsInviteAction();
        TripsOpenCreateNewTripDrawerForItemAction tripsOpenCreateNewTripDrawerForItemAction = action.getTripsOpenCreateNewTripDrawerForItemAction();
        TripsSaveNewTripAction tripsSaveNewTripAction = action.getTripsSaveNewTripAction();
        boolean zM123810e = Intrinsics.m123810e(action.get__typename(), "TripsDismissDrawerAction");
        boolean zM123810e2 = Intrinsics.m123810e(action.get__typename(), "TripsOpenCreateNewTripDrawerAction");
        TripsCreateTripFromItemAction tripsCreateTripFromItemAction = action.getTripsCreateTripFromItemAction();
        TripsNavigateToViewAction tripsNavigateToViewAction = action.getTripsNavigateToViewAction();
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction = action.getTripsOpenMoveTripItemDrawerAction();
        TripsMoveItemToTripAction tripsMoveItemToTripAction = action.getTripsMoveItemToTripAction();
        TripsOpenSaveToTripDrawerAction tripsOpenSaveToTripDrawerAction = action.getTripsOpenSaveToTripDrawerAction();
        TripsFormAction tripsFormAction = action.getTripsFormAction();
        TripsAcceptInviteAndNavigateToOverviewAction tripsAcceptInviteAndNavigateToOverviewAction = action.getTripsAcceptInviteAndNavigateToOverviewAction();
        TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerAction = action.getTripsOpenChangeDatesDatePickerAction();
        TripsChangeItemDatesAction tripsChangeItemDatesAction = action.getTripsChangeItemDatesAction();
        boolean zM123810e3 = Intrinsics.m123810e(action.get__typename(), "TripsDismissAction");
        TripsOpenDrawerAction tripsOpenDrawerAction = action.getTripsOpenDrawerAction();
        TripsAddToCalendarAction tripsAddToCalendarAction = action.getTripsAddToCalendarAction();
        TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction = action.getTripsOpenInviteTripItemDrawerAction();
        if (tripsLinkAction != null) {
            SDUIUri sDUIUriCreate = this.uriFactory.create(tripsLinkAction.getResource().getUri());
            if (sDUIUriCreate == null) {
                return null;
            }
            sDUIAnalytics$default.setClickstreamAnalytics(sDUIClickstreamAnalytics);
            return new SDUITripsAction.UILink(sDUIAnalytics$default, enabledForOfflineView, sDUIUriCreate, tripsLinkAction.getTarget() == cx3.f189468g);
        }
        if (tripsMapAction != null) {
            TripsMapData tripsMapData = tripsMapAction.getData().getTripsMapData();
            Coords coordsCoordinates = SDUIExtensionsKt.coordinates(tripsMapData);
            return new SDUITripsAction.MapAction(sDUIAnalytics$default, enabledForOfflineView, coordsCoordinates.getLat(), coordsCoordinates.getLng(), tripsMapData.getZoom());
        }
        if (tripsMapDirectionsAction != null) {
            Coords coordsCoordinates2 = SDUIExtensionsKt.coordinates(tripsMapDirectionsAction.getData().getTripsMapData());
            double lat = coordsCoordinates2.getLat();
            double lng = coordsCoordinates2.getLng();
            return new SDUITripsAction.UILink(sDUIAnalytics$default, enabledForOfflineView, new SDUIUri.Geo("geo:0,0?q=" + lat + "," + lng, new Coords(lat, lng), null), false);
        }
        if (tripsVirtualAgentInitAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsVirtualAgentInitAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenFullScreenDialogAction != null) {
            return this.fullScreenDialogActionFactory.create(tripsOpenFullScreenDialogAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (copyToClipboardAction != null) {
            return SDUITripsActionExtensionsKt.toSDUICopyToClipboardAction(copyToClipboardAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsNavigateToManageBookingAction != null) {
            TripsNavigateToManageBookingAction.Item item2 = tripsNavigateToManageBookingAction.getItem();
            return new SDUITripsAction.ManageBookingAction(sDUIAnalytics$default, enabledForOfflineView, new SDUITripItem(item2.getTripItemId(), item2.getTripViewId(), item2.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null));
        }
        if (tripsSaveItemToTripAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsSaveItemToTripAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsUnsaveItemFromTripAction != null) {
            TripsUnsaveItemFromTripAction.TripItem tripItem = tripsUnsaveItemFromTripAction.getTripItem();
            return new SDUITripsAction.UnsaveTripItemAction(sDUIAnalytics$default, enabledForOfflineView, SDUILineOfBusinessDomainKt.toSDUILineOfBusiness(tripsUnsaveItemFromTripAction.getLineOfBusiness()), tripItem.getTripItemId(), tripItem.getTripViewId(), tripItem.getFilter(), tripsUnsaveItemFromTripAction.getTripEntity());
        }
        if (tripsOpenEmailDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenEmailDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenEditTripDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenEditTripDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenInviteDrawerAction != null) {
            TripsOpenInviteDrawerAction.Overview overview5 = tripsOpenInviteDrawerAction.getOverview();
            return new SDUITripsAction.OpenInviteDrawerAction(sDUIAnalytics$default, enabledForOfflineView, new SDUITripOverviewItem(overview5.getTripViewId(), overview5.getFilter(), (String) null, (List) null, 4, (DefaultConstructorMarker) null));
        }
        if (tripsOpenDrawerAction != null) {
            return SDUITripsOpenDrawerActionKt.toSDUITripsAction(tripsOpenDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenMoveTripItemDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenMoveTripItemDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsUpdateTripAction != null) {
            TripsUpdateTripAction.Overview overview6 = tripsUpdateTripAction.getOverview();
            SDUITripOverviewItem sDUITripOverviewItem = new SDUITripOverviewItem(overview6.getTripViewId(), overview6.getFilter(), (String) null, (List) null, 12, (DefaultConstructorMarker) null);
            List<String> listM212774b = tripsUpdateTripAction.m212774b();
            List<TripsUpdateTripAction.EmitSignal> listM212773a = tripsUpdateTripAction.m212773a();
            if (listM212773a != null) {
                listM123527n2 = new ArrayList();
                Iterator<T> it = listM212773a.iterator();
                while (it.hasNext()) {
                    SDUITripsEmitSignal sDUITripsEmitSignalCreate = this.emitSignalFactory.create(((TripsUpdateTripAction.EmitSignal) it.next()).getTripsEmitSignal());
                    if (sDUITripsEmitSignalCreate != null) {
                        listM123527n2.add(sDUITripsEmitSignalCreate);
                    }
                }
            } else {
                listM123527n2 = C41063f.m123527n();
            }
            return new SDUITripsAction.UpdateEditTripAction(sDUIAnalytics$default, enabledForOfflineView, sDUITripOverviewItem, listM212774b, listM123527n2);
        }
        if (tripsInviteAction != null) {
            TripsInviteAction.Overview overview7 = tripsInviteAction.getOverview();
            return new SDUITripsAction.TripsInviteAction(sDUIAnalytics$default, enabledForOfflineView, new SDUITripOverviewItem(overview7.getTripViewId(), overview7.getFilter(), (String) null, (List) null, 12, (DefaultConstructorMarker) null), tripsInviteAction.m211972a());
        }
        if (tripsOpenCreateNewTripDrawerForItemAction != null) {
            TripsOpenCreateNewTripDrawerForItemAction.CreateTripMetadata createTripMetadata = tripsOpenCreateNewTripDrawerForItemAction.getCreateTripMetadata();
            if (createTripMetadata == null || (tripCreationMetadata3 = createTripMetadata.getTripCreationMetadata()) == null) {
                sDUITripCreationMetadata3 = null;
            } else {
                wq3 entryPoint = tripCreationMetadata3.getEntryPoint();
                TripCreationMetadata.SaveItemInput saveItemInput = tripCreationMetadata3.getSaveItemInput();
                if (saveItemInput != null) {
                    String itemId = saveItemInput.getItemId();
                    TripCreationMetadata.Attributes attributes = saveItemInput.getAttributes();
                    sDUITripPlan5 = new SDUITripPlan(itemId, saveItemInput.getPageLocation(), attributes != null ? SDUITripsSaveItemAttributesKt.toSDUITripsItemAttributes(attributes) : null);
                } else {
                    sDUITripPlan5 = null;
                }
                TripCreationMetadata.MoveItem moveItem = tripCreationMetadata3.getMoveItem();
                if (moveItem != null) {
                    String tripItemId2 = moveItem.getTripItemId();
                    String tripViewId4 = moveItem.getTripViewId();
                    String filter = moveItem.getFilter();
                    cr3 tripEntity = moveItem.getTripEntity();
                    sDUITripItem4 = new SDUITripItem(tripItemId2, tripViewId4, filter, tripEntity != null ? SDUITripEntityKt.toSDUITripEntity(tripEntity) : null, (List) null, 16, (DefaultConstructorMarker) null);
                } else {
                    sDUITripItem4 = null;
                }
                sDUITripCreationMetadata3 = new SDUITripCreationMetadata(entryPoint, sDUITripPlan5, sDUITripItem4);
            }
            return new SDUITripsAction.OpenCreateNewTripDrawerForItemAction(sDUIAnalytics$default, enabledForOfflineView, sDUITripCreationMetadata3);
        }
        if (tripsSaveNewTripAction != null) {
            TripsSaveNewTripAction.Metadata metadata2 = tripsSaveNewTripAction.getMetadata();
            if (metadata2 == null || (tripCreationMetadata2 = metadata2.getTripCreationMetadata()) == null) {
                sDUITripCreationMetadata2 = null;
            } else {
                wq3 entryPoint2 = tripCreationMetadata2.getEntryPoint();
                TripCreationMetadata.SaveItemInput saveItemInput2 = tripCreationMetadata2.getSaveItemInput();
                if (saveItemInput2 != null) {
                    String itemId2 = saveItemInput2.getItemId();
                    TripCreationMetadata.Attributes attributes2 = saveItemInput2.getAttributes();
                    sDUITripPlan4 = new SDUITripPlan(itemId2, saveItemInput2.getPageLocation(), attributes2 != null ? SDUITripsSaveItemAttributesKt.toSDUITripsItemAttributes(attributes2) : null);
                } else {
                    sDUITripPlan4 = null;
                }
                TripCreationMetadata.MoveItem moveItem2 = tripCreationMetadata2.getMoveItem();
                if (moveItem2 != null) {
                    String tripItemId3 = moveItem2.getTripItemId();
                    String tripViewId5 = moveItem2.getTripViewId();
                    String filter2 = moveItem2.getFilter();
                    cr3 tripEntity2 = moveItem2.getTripEntity();
                    sDUITripItem3 = new SDUITripItem(tripItemId3, tripViewId5, filter2, tripEntity2 != null ? SDUITripEntityKt.toSDUITripEntity(tripEntity2) : null, (List) null, 16, (DefaultConstructorMarker) null);
                } else {
                    sDUITripItem3 = null;
                }
                sDUITripCreationMetadata2 = new SDUITripCreationMetadata(entryPoint2, sDUITripPlan4, sDUITripItem3);
            }
            return new SDUITripsAction.SaveNewTripAction(sDUIAnalytics$default, tripsSaveNewTripAction.m211405a(), enabledForOfflineView, sDUITripCreationMetadata2);
        }
        if (zM123810e) {
            return new SDUITripsAction.DismissDrawerAction(sDUIAnalytics$default, enabledForOfflineView);
        }
        if (zM123810e2) {
            return new SDUITripsAction.TripsOpenCreateNewTripDrawerAction(sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsCreateTripFromItemAction != null) {
            TripsCreateTripFromItemAction.SaveItemInput saveItemInput3 = tripsCreateTripFromItemAction.getSaveItemInput();
            if (saveItemInput3 != null) {
                String itemId3 = saveItemInput3.getItemId();
                TripsCreateTripFromItemAction.Attributes attributes3 = saveItemInput3.getAttributes();
                sDUITripPlan3 = new SDUITripPlan(itemId3, saveItemInput3.getPageLocation(), attributes3 != null ? SDUITripsSaveItemAttributesKt.toSDUITripsItemAttributes(attributes3) : null);
            } else {
                sDUITripPlan3 = null;
            }
            return new SDUITripsAction.CreateTripFromItemAction(sDUIAnalytics$default, enabledForOfflineView, tripsCreateTripFromItemAction.m211332a(), sDUITripPlan3, null);
        }
        if (tripsNavigateToViewAction != null) {
            TripsNavigateToViewAction.ClickstreamAnalytics clickstreamAnalytics4 = tripsNavigateToViewAction.getClickstreamAnalytics();
            sDUIAnalytics$default.setClickstreamAnalytics((clickstreamAnalytics4 == null || (clickstreamAnalytics = clickstreamAnalytics4.getClickstreamAnalytics()) == null) ? null : SDUIAnalyticsExtensionsKt.toSDUIClickstreamAnalytics(clickstreamAnalytics));
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsNavigateToViewAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsMoveItemToTripAction != null) {
            TripsMoveTripItemData tripsMoveTripItemData = tripsMoveItemToTripAction.getData().getTripsMoveTripItemData();
            TripsMoveTripItemData.Item item3 = tripsMoveTripItemData.getItem();
            String tripItemId4 = item3.getTripItemId();
            String tripViewId6 = item3.getTripViewId();
            String filter3 = item3.getFilter();
            cr3 tripEntity3 = item3.getTripEntity();
            return new SDUITripsAction.MoveItemToTripAction(sDUIAnalytics$default, enabledForOfflineView, new SDUITripItem(tripItemId4, tripViewId6, filter3, tripEntity3 != null ? SDUITripEntityKt.toSDUITripEntity(tripEntity3) : null, (List) null, 16, (DefaultConstructorMarker) null), tripsMoveTripItemData.getToTripId(), tripsMoveTripItemData.getToTripName());
        }
        if (tripsOpenSaveToTripDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenSaveToTripDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if ((tripsFormAction != null ? tripsFormAction.getType() : null) != cw3.f189440k) {
            if ((tripsFormAction != null ? tripsFormAction.getType() : null) != cw3.f189437h) {
                if ((tripsFormAction != null ? tripsFormAction.getType() : null) == cw3.f189441l) {
                    TripsFormAction.FormData formData = tripsFormAction.getFormData();
                    TripsSendItineraryEmail.Item item4 = (formData == null || (tripsSendItineraryEmail = formData.getTripsSendItineraryEmail()) == null) ? null : tripsSendItineraryEmail.getItem();
                    return new SDUITripsAction.SendItineraryEmailAction(SDUIAnalyticsExtensionsKt.toSDUIAnalytics(tripsFormAction.getAnalytics().getClientSideAnalytics()), enabledForOfflineView, new SDUITripItem((item4 == null || (tripItemId = item4.getTripItemId()) == null) ? "" : tripItemId, (item4 == null || (tripViewId3 = item4.getTripViewId()) == null) ? "" : tripViewId3, item4 != null ? item4.getFilter() : null, (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null), tripsFormAction.m212730e());
                }
                if ((tripsFormAction != null ? tripsFormAction.getType() : null) == cw3.f189442m) {
                    TripsFormAction.FormData formData2 = tripsFormAction.getFormData();
                    TripsUpdateTrip tripsUpdateTrip = formData2 != null ? formData2.getTripsUpdateTrip() : null;
                    SDUIAnalytics sDUIAnalytics = SDUIAnalyticsExtensionsKt.toSDUIAnalytics(tripsFormAction.getAnalytics().getClientSideAnalytics());
                    SDUITripOverviewItem sDUITripOverviewItem2 = new SDUITripOverviewItem((tripsUpdateTrip == null || (overview4 = tripsUpdateTrip.getOverview()) == null || (tripViewId2 = overview4.getTripViewId()) == null) ? "" : tripViewId2, (tripsUpdateTrip == null || (overview3 = tripsUpdateTrip.getOverview()) == null) ? null : overview3.getFilter(), (String) null, (List) null, 12, (DefaultConstructorMarker) null);
                    List<String> listM212730e = tripsFormAction.m212730e();
                    if (tripsUpdateTrip == null || (listM212622a = tripsUpdateTrip.m212622a()) == null) {
                        listM123527n = C41063f.m123527n();
                    } else {
                        listM123527n = new ArrayList();
                        Iterator<T> it4 = listM212622a.iterator();
                        while (it4.hasNext()) {
                            SDUITripsEmitSignal sDUITripsEmitSignalCreate2 = this.emitSignalFactory.create(((TripsUpdateTrip.EmitSignal) it4.next()).getTripsEmitSignal());
                            if (sDUITripsEmitSignalCreate2 != null) {
                                listM123527n.add(sDUITripsEmitSignalCreate2);
                            }
                        }
                    }
                    return new SDUITripsAction.UpdateEditTripAction(sDUIAnalytics, enabledForOfflineView, sDUITripOverviewItem2, listM212730e, listM123527n);
                }
                if ((tripsFormAction != null ? tripsFormAction.getType() : null) == cw3.f189439j) {
                    TripsFormAction.FormData formData3 = tripsFormAction.getFormData();
                    if (formData3 == null || (tripsCreateEmptyTrip = formData3.getTripsCreateEmptyTrip()) == null || (metadata = tripsCreateEmptyTrip.getMetadata()) == null || (tripCreationMetadata = metadata.getTripCreationMetadata()) == null) {
                        sDUITripCreationMetadata = null;
                    } else {
                        wq3 entryPoint3 = tripCreationMetadata.getEntryPoint();
                        TripCreationMetadata.SaveItemInput saveItemInput4 = tripCreationMetadata.getSaveItemInput();
                        if (saveItemInput4 != null) {
                            String itemId4 = saveItemInput4.getItemId();
                            zl2 pageLocation = saveItemInput4.getPageLocation();
                            TripCreationMetadata.Attributes attributes4 = saveItemInput4.getAttributes();
                            sDUITripPlan2 = new SDUITripPlan(itemId4, pageLocation, attributes4 != null ? SDUITripsSaveItemAttributesKt.toSDUITripsItemAttributes(attributes4) : null);
                        } else {
                            sDUITripPlan2 = null;
                        }
                        TripCreationMetadata.MoveItem moveItem3 = tripCreationMetadata.getMoveItem();
                        if (moveItem3 != null) {
                            String tripItemId5 = moveItem3.getTripItemId();
                            String tripViewId7 = moveItem3.getTripViewId();
                            String filter4 = moveItem3.getFilter();
                            cr3 tripEntity4 = moveItem3.getTripEntity();
                            sDUITripItem2 = new SDUITripItem(tripItemId5, tripViewId7, filter4, tripEntity4 != null ? SDUITripEntityKt.toSDUITripEntity(tripEntity4) : null, (List) null, 16, (DefaultConstructorMarker) null);
                        } else {
                            sDUITripItem2 = null;
                        }
                        sDUITripCreationMetadata = new SDUITripCreationMetadata(entryPoint3, sDUITripPlan2, sDUITripItem2);
                    }
                    return new SDUITripsAction.SaveNewTripAction(SDUIAnalyticsExtensionsKt.toSDUIAnalytics(tripsFormAction.getAnalytics().getClientSideAnalytics()), tripsFormAction.m212730e(), enabledForOfflineView, sDUITripCreationMetadata);
                }
                if ((tripsFormAction != null ? tripsFormAction.getType() : null) == cw3.f189438i) {
                    TripsFormAction.FormData formData4 = tripsFormAction.getFormData();
                    TripsInvite tripsInvite = formData4 != null ? formData4.getTripsInvite() : null;
                    return new SDUITripsAction.TripsInviteAction(sDUIAnalytics$default, enabledForOfflineView, new SDUITripOverviewItem((tripsInvite == null || (overview2 = tripsInvite.getOverview()) == null || (tripViewId = overview2.getTripViewId()) == null) ? "" : tripViewId, (tripsInvite == null || (overview = tripsInvite.getOverview()) == null) ? null : overview.getFilter(), (String) null, (List) null, 12, (DefaultConstructorMarker) null), tripsFormAction.m212730e());
                }
                if ((tripsFormAction != null ? tripsFormAction.getType() : null) != cw3.f189436g) {
                    if (tripsAcceptInviteAndNavigateToOverviewAction != null) {
                        TripsAcceptInviteAndNavigateToOverviewAction.Overview overview8 = tripsAcceptInviteAndNavigateToOverviewAction.getOverview();
                        return new SDUITripsAction.AcceptInviteAndNavigateToOverviewAction(sDUIAnalytics$default, enabledForOfflineView, new SDUITripOverviewItem(overview8.getTripViewId(), overview8.getFilter(), overview8.getInviteId(), (List) null, 8, (DefaultConstructorMarker) null));
                    }
                    if (tripsOpenChangeDatesDatePickerAction != null) {
                        return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenChangeDatesDatePickerAction, sDUIAnalytics$default, enabledForOfflineView);
                    }
                    if (tripsChangeItemDatesAction != null) {
                        return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsChangeItemDatesAction, sDUIAnalytics$default, enabledForOfflineView);
                    }
                    if (zM123810e3) {
                        return new SDUITripsAction.DismissAction(sDUIAnalytics$default, enabledForOfflineView);
                    }
                    if (tripsAddToCalendarAction != null) {
                        return SDUITripsAddToCalendarActionExtensionKt.toSDUITripsAction(tripsAddToCalendarAction, sDUIAnalytics$default, enabledForOfflineView);
                    }
                    if (tripsOpenInviteTripItemDrawerAction != null) {
                        return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenInviteTripItemDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
                    }
                    return null;
                }
                TripsFormAction.FormData formData5 = tripsFormAction.getFormData();
                if (formData5 == null || (tripsCreateTripFromItem = formData5.getTripsCreateTripFromItem()) == null) {
                    sDUITripPlan = null;
                } else {
                    String itemId5 = tripsCreateTripFromItem.getInput().getItemId();
                    zl2 pageLocation2 = tripsCreateTripFromItem.getInput().getPageLocation();
                    TripsCreateTripFromItem.Attributes attributes5 = tripsCreateTripFromItem.getInput().getAttributes();
                    sDUITripPlan = new SDUITripPlan(itemId5, pageLocation2, attributes5 != null ? SDUITripsSaveItemAttributesKt.toSDUITripsItemAttributes(attributes5) : null);
                }
                TripsFormAction.FormData formData6 = tripsFormAction.getFormData();
                if (formData6 == null || (tripsCreateTripFromMovedItem = formData6.getTripsCreateTripFromMovedItem()) == null || (item = tripsCreateTripFromMovedItem.getItem()) == null) {
                    sDUITripItem = null;
                } else {
                    String tripItemId6 = item.getTripItemId();
                    String tripViewId8 = item.getTripViewId();
                    String filter5 = item.getFilter();
                    cr3 tripEntity5 = item.getTripEntity();
                    sDUITripItem = new SDUITripItem(tripItemId6, tripViewId8, filter5, tripEntity5 != null ? SDUITripEntityKt.toSDUITripEntity(tripEntity5) : null, (List) null, 16, (DefaultConstructorMarker) null);
                }
                return new SDUITripsAction.CreateTripFromItemAction(sDUIAnalytics$default, enabledForOfflineView, tripsFormAction.m212730e(), sDUITripPlan, sDUITripItem);
            }
        }
        return new SDUITripsAction.TripsFormAction(SDUIAnalyticsExtensionsKt.toSDUIAnalytics(tripsFormAction.getAnalytics().getClientSideAnalytics()), enabledForOfflineView, tripsFormAction.getType(), tripsFormAction.m212730e());
    }
}
