package com.expedia.bookings.sdui.bottomSheet;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIDateRange;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.trips.SDUIFlightSearchCriteriaDataKt;
import com.expedia.bookings.data.sdui.trips.SDUIPropertyRoom;
import com.expedia.bookings.data.sdui.trips.SDUITripCreationMetadata;
import com.expedia.bookings.data.sdui.trips.SDUITripEntity;
import com.expedia.bookings.data.sdui.trips.SDUITripEntityKt;
import com.expedia.bookings.data.sdui.trips.SDUITripItem;
import com.expedia.bookings.data.sdui.trips.SDUITripPlan;
import com.expedia.bookings.data.sdui.trips.SDUITripsSaveItemAttributes;
import com.expedia.bookings.data.sdui.trips.SDUITripsToggleStatusKt;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.TripsFormInputHolder;
import com.expedia.bookings.sdui.TripsFormInputValue;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.sdui.signal.TripsEmitSignalHandler;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import i33.C33582f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.DateRangeInput;
import md0.GraphQLPairInput;
import md0.TripCreationMetadataInput;
import md0.TripItemInput;
import md0.TripsPlanInput;
import md0.TripsSaveActivityAttributesInput;
import md0.TripsSaveItemAttributesInput;
import md0.TripsSaveStayAttributesInput;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: TripsDrawerActionHandler.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandlerImpl;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionHandler;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "tripsRepo", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "formInputHolder", "Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandler;", "handleEmitSignals", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserver;", "drawerDismissObserver", "<init>", "(Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;Lcom/expedia/bookings/sdui/TripsFormInputHolder;Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandler;Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserver;)V", "", "", "inputs", "Lmd0/df1;", "getFormFieldInputs", "(Ljava/util/List;)Ljava/util/List;", "", "hasValidationErrorOnAction", "(Ljava/util/List;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", C20314k.a.f69536h, "Lmd0/m04;", "tripsSaveItemAttributesAdapter", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;)Lmd0/m04;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "handle", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)Law3/i;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "handleObserved", "handleDismiss", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)Z", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandler;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserver;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsDrawerActionHandlerImpl implements TripsDrawerActionHandler {
    public static final int $stable = 0;

    @NotNull
    private final TripsDrawerDismissObserver drawerDismissObserver;

    @NotNull
    private final TripsFormInputHolder formInputHolder;

    @NotNull
    private final TripsEmitSignalHandler handleEmitSignals;

    @NotNull
    private final SDUITripsViewRepo tripsRepo;

    public TripsDrawerActionHandlerImpl(@NotNull SDUITripsViewRepo tripsRepo, @NotNull TripsFormInputHolder formInputHolder, @NotNull TripsEmitSignalHandler handleEmitSignals, @NotNull TripsDrawerDismissObserver drawerDismissObserver) {
        Intrinsics.checkNotNullParameter(tripsRepo, "tripsRepo");
        Intrinsics.checkNotNullParameter(formInputHolder, "formInputHolder");
        Intrinsics.checkNotNullParameter(handleEmitSignals, "handleEmitSignals");
        Intrinsics.checkNotNullParameter(drawerDismissObserver, "drawerDismissObserver");
        this.tripsRepo = tripsRepo;
        this.formInputHolder = formInputHolder;
        this.handleEmitSignals = handleEmitSignals;
        this.drawerDismissObserver = drawerDismissObserver;
    }

    private final List<GraphQLPairInput> getFormFieldInputs(List<String> inputs) {
        ArrayList arrayList = new ArrayList();
        for (String str : inputs) {
            TripsFormInputValue input = this.formInputHolder.getInput(str);
            GraphQLPairInput graphQLPairInput = input != null ? new GraphQLPairInput(str, input.getValue()) : null;
            if (graphQLPairInput != null) {
                arrayList.add(graphQLPairInput);
            }
        }
        return arrayList;
    }

    private final boolean hasValidationErrorOnAction(List<String> inputs) {
        Iterator<T> it = inputs.iterator();
        while (it.hasNext()) {
            TripsFormInputValue input = this.formInputHolder.getInput((String) it.next());
            if (input != null) {
                if (input.getHasError()) {
                    return true;
                }
                String strMo99712a = C33582f.m99718c().mo99712a(input.getValue(), input.getValidations());
                if (strMo99712a.length() > 0) {
                    C78332b<String> listener = input.getListener();
                    if (listener != null) {
                        listener.onNext(strMo99712a);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private final TripsSaveItemAttributesInput tripsSaveItemAttributesAdapter(SDUITripsSaveItemAttributes attributes) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146517a = companion.m146517a();
        AbstractC46506w0 abstractC46506w0M146517a2 = companion.m146517a();
        AbstractC46506w0 abstractC46506w0M146517a3 = companion.m146517a();
        ArrayList arrayList = null;
        if (attributes instanceof SDUITripsSaveItemAttributes.TripsSaveStayAttributes) {
            SDUITripsSaveItemAttributes.TripsSaveStayAttributes tripsSaveStayAttributes = (SDUITripsSaveItemAttributes.TripsSaveStayAttributes) attributes;
            SDUIDate checkInDate = tripsSaveStayAttributes.getCheckInDate();
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(checkInDate != null ? SDUIExtensionsKt.toDateInput(checkInDate) : null);
            SDUIDate checkoutDate = tripsSaveStayAttributes.getCheckoutDate();
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(checkoutDate != null ? SDUIExtensionsKt.toDateInput(checkoutDate) : null);
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(tripsSaveStayAttributes.getRegionId());
            List<SDUIPropertyRoom> roomConfiguration = tripsSaveStayAttributes.getRoomConfiguration();
            if (roomConfiguration != null) {
                List<SDUIPropertyRoom> list = roomConfiguration;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(SDUIExtensionsKt.toPropertyRoomInput((SDUIPropertyRoom) it.next()));
                }
            }
            abstractC46506w0M146517a2 = companion.m146519c(new TripsSaveStayAttributesInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, companion.m146519c(arrayList)));
        } else if (attributes instanceof SDUITripsSaveItemAttributes.TripsSaveActivityAttributes) {
            SDUITripsSaveItemAttributes.TripsSaveActivityAttributes tripsSaveActivityAttributes = (SDUITripsSaveItemAttributes.TripsSaveActivityAttributes) attributes;
            SDUIDateRange dateRange = tripsSaveActivityAttributes.getDateRange();
            abstractC46506w0M146517a = companion.m146519c(new TripsSaveActivityAttributesInput(companion.m146519c(dateRange != null ? SDUIExtensionsKt.toDateRangeInput(dateRange) : null), companion.m146519c(tripsSaveActivityAttributes.getRegionId())));
        } else {
            if (!(attributes instanceof SDUITripsSaveItemAttributes.TripsSaveFlightSearchAttributes)) {
                throw new NoWhenBranchMatchedException();
            }
            abstractC46506w0M146517a3 = companion.m146518b(SDUIFlightSearchCriteriaDataKt.toGraphType(((SDUITripsSaveItemAttributes.TripsSaveFlightSearchAttributes) attributes).getSearchCriteria()));
        }
        return new TripsSaveItemAttributesInput(abstractC46506w0M146517a, null, abstractC46506w0M146517a3, null, abstractC46506w0M146517a2, 10, null);
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionHandler
    public InterfaceC5604i<EGResult<?>> handle(@NotNull TripsAction action) {
        TripsPlanInput tripsPlanInput;
        TripItemInput tripItemInput;
        String itemId;
        SDUITripItem moveItem;
        SDUITripPlan saveItemInput;
        Intrinsics.checkNotNullParameter(action, "action");
        String itemId2 = null;
        TripCreationMetadataInput tripCreationMetadataInput = null;
        if (action instanceof TripsAction.SendItineraryEmailAction) {
            TripsAction.SendItineraryEmailAction sendItineraryEmailAction = (TripsAction.SendItineraryEmailAction) action;
            if (!hasValidationErrorOnAction(sendItineraryEmailAction.getInputs())) {
                return this.tripsRepo.sendItineraryEmail(sendItineraryEmailAction.getTripViewId(), sendItineraryEmailAction.getTripItemId(), sendItineraryEmailAction.getFilter(), getFormFieldInputs(sendItineraryEmailAction.getInputs()));
            }
        } else if (action instanceof TripsAction.TripsInviteAction) {
            TripsAction.TripsInviteAction tripsInviteAction = (TripsAction.TripsInviteAction) action;
            if (!hasValidationErrorOnAction(tripsInviteAction.getInputs())) {
                return this.tripsRepo.sendInviteToTrip(tripsInviteAction.getTripViewId(), tripsInviteAction.getFilter(), getFormFieldInputs(tripsInviteAction.getInputs()));
            }
        } else {
            if (action instanceof TripsAction.OpenEditTripDrawerAction) {
                TripsAction.OpenEditTripDrawerAction openEditTripDrawerAction = (TripsAction.OpenEditTripDrawerAction) action;
                return this.tripsRepo.editTrip(openEditTripDrawerAction.getTripViewId(), openEditTripDrawerAction.getFilter());
            }
            if (action instanceof TripsAction.OpenEmailDrawerAction) {
                TripsAction.OpenEmailDrawerAction openEmailDrawerAction = (TripsAction.OpenEmailDrawerAction) action;
                return this.tripsRepo.itemEmailItinerary(openEmailDrawerAction.getTripViewId(), openEmailDrawerAction.getTripItemId(), openEmailDrawerAction.getFilter());
            }
            if (action instanceof TripsAction.OpenInviteDrawerAction) {
                TripsAction.OpenInviteDrawerAction openInviteDrawerAction = (TripsAction.OpenInviteDrawerAction) action;
                return this.tripsRepo.inviteToTrip(openInviteDrawerAction.getTripViewId(), openInviteDrawerAction.getFilter());
            }
            if (action instanceof TripsAction.OpenMoveTripItemDrawerAction) {
                TripsAction.OpenMoveTripItemDrawerAction openMoveTripItemDrawerAction = (TripsAction.OpenMoveTripItemDrawerAction) action;
                String tripViewId = openMoveTripItemDrawerAction.getTripViewId();
                String itemId3 = openMoveTripItemDrawerAction.getItemId();
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(openMoveTripItemDrawerAction.getFilter());
                SDUITripEntity tripEntity = openMoveTripItemDrawerAction.getTripEntity();
                return this.tripsRepo.moveTripItem(new TripItemInput(abstractC46506w0M146519c, null, companion.m146519c(tripEntity != null ? SDUITripEntityKt.toTripEntity(tripEntity) : null), itemId3, tripViewId, null, 34, null));
            }
            if (action instanceof TripsAction.OpenCreateNewTripDrawerForItemAction) {
                TripsAction.OpenCreateNewTripDrawerForItemAction openCreateNewTripDrawerForItemAction = (TripsAction.OpenCreateNewTripDrawerForItemAction) action;
                SDUITripCreationMetadata tripCreationMetadata = openCreateNewTripDrawerForItemAction.getTripCreationMetadata();
                if (tripCreationMetadata == null || (saveItemInput = tripCreationMetadata.getSaveItemInput()) == null) {
                    tripsPlanInput = null;
                } else {
                    String itemId4 = saveItemInput.getItemId();
                    AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(saveItemInput.getPageLocation());
                    SDUITripsSaveItemAttributes attributes = saveItemInput.getAttributes();
                    tripsPlanInput = new TripsPlanInput(companion2.m146519c(attributes != null ? tripsSaveItemAttributesAdapter(attributes) : null), itemId4, abstractC46506w0M146519c2, null, null, null, null, Constants.SWIPE_MIN_DISTANCE, null);
                }
                SDUITripCreationMetadata tripCreationMetadata2 = openCreateNewTripDrawerForItemAction.getTripCreationMetadata();
                if (tripCreationMetadata2 == null || (moveItem = tripCreationMetadata2.getMoveItem()) == null) {
                    tripItemInput = null;
                } else {
                    String itemId5 = moveItem.getItemId();
                    String viewId = moveItem.getViewId();
                    AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0 abstractC46506w0M146519c3 = companion3.m146519c(moveItem.getFilter());
                    SDUITripEntity tripEntity2 = moveItem.getTripEntity();
                    tripItemInput = new TripItemInput(abstractC46506w0M146519c3, null, companion3.m146519c(tripEntity2 != null ? SDUITripEntityKt.toTripEntity(tripEntity2) : null), itemId5, viewId, null, 34, null);
                }
                SDUITripCreationMetadata tripCreationMetadata3 = openCreateNewTripDrawerForItemAction.getTripCreationMetadata();
                if (tripCreationMetadata3 != null) {
                    AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0 abstractC46506w0M146519c4 = companion4.m146519c(tripCreationMetadata3.getEntryPoint());
                    SDUITripPlan saveItemInput2 = tripCreationMetadata3.getSaveItemInput();
                    if (saveItemInput2 == null || (itemId = saveItemInput2.getItemId()) == null) {
                        SDUITripItem moveItem2 = tripCreationMetadata3.getMoveItem();
                        if (moveItem2 != null) {
                            itemId2 = moveItem2.getItemId();
                        }
                    } else {
                        itemId2 = itemId;
                    }
                    tripCreationMetadataInput = new TripCreationMetadataInput(abstractC46506w0M146519c4, companion4.m146519c(itemId2), companion4.m146519c(tripItemInput), companion4.m146519c(tripsPlanInput));
                }
                return this.tripsRepo.tripCreation(tripCreationMetadataInput);
            }
            if (action instanceof TripsAction.OpenTripsPlan) {
                return this.tripsRepo.tripsPlan(((TripsAction.OpenTripsPlan) action).getItemId(), null, null);
            }
            if (action instanceof TripsAction.TripsOpenCreateNewTripDrawerAction) {
                return SDUITripsViewRepo.DefaultImpls.tripCreation$default(this.tripsRepo, null, 1, null);
            }
            if (action instanceof TripsAction.CreateTripFromItemAction) {
                TripsAction.CreateTripFromItemAction createTripFromItemAction = (TripsAction.CreateTripFromItemAction) action;
                if (!hasValidationErrorOnAction(createTripFromItemAction.getInputIds())) {
                    if (createTripFromItemAction.getSaveItemInput() != null) {
                        SDUITripPlan saveItemInput3 = createTripFromItemAction.getSaveItemInput();
                        Intrinsics.m123812g(saveItemInput3);
                        String itemId6 = saveItemInput3.getItemId();
                        AbstractC46506w0.Companion companion5 = AbstractC46506w0.INSTANCE;
                        SDUITripPlan saveItemInput4 = createTripFromItemAction.getSaveItemInput();
                        Intrinsics.m123812g(saveItemInput4);
                        AbstractC46506w0 abstractC46506w0M146519c5 = companion5.m146519c(saveItemInput4.getPageLocation());
                        SDUITripPlan saveItemInput5 = createTripFromItemAction.getSaveItemInput();
                        Intrinsics.m123812g(saveItemInput5);
                        SDUITripsSaveItemAttributes attributes2 = saveItemInput5.getAttributes();
                        return this.tripsRepo.saveItemToTrip(new TripsPlanInput(companion5.m146519c(attributes2 != null ? tripsSaveItemAttributesAdapter(attributes2) : null), itemId6, abstractC46506w0M146519c5, null, null, null, null, Constants.SWIPE_MIN_DISTANCE, null), getFormFieldInputs(createTripFromItemAction.getInputIds()), "");
                    }
                    if (createTripFromItemAction.getMoveItem() != null) {
                        SDUITripsViewRepo sDUITripsViewRepo = this.tripsRepo;
                        SDUITripItem moveItem3 = createTripFromItemAction.getMoveItem();
                        Intrinsics.m123812g(moveItem3);
                        String itemId7 = moveItem3.getItemId();
                        SDUITripItem moveItem4 = createTripFromItemAction.getMoveItem();
                        Intrinsics.m123812g(moveItem4);
                        String viewId2 = moveItem4.getViewId();
                        AbstractC46506w0.Companion companion6 = AbstractC46506w0.INSTANCE;
                        SDUITripItem moveItem5 = createTripFromItemAction.getMoveItem();
                        Intrinsics.m123812g(moveItem5);
                        AbstractC46506w0 abstractC46506w0M146519c6 = companion6.m146519c(moveItem5.getFilter());
                        SDUITripItem moveItem6 = createTripFromItemAction.getMoveItem();
                        Intrinsics.m123812g(moveItem6);
                        SDUITripEntity tripEntity3 = moveItem6.getTripEntity();
                        return sDUITripsViewRepo.moveTripItemToTrip(new TripItemInput(abstractC46506w0M146519c6, null, companion6.m146519c(tripEntity3 != null ? SDUITripEntityKt.toTripEntity(tripEntity3) : null), itemId7, viewId2, null, 34, null), null, null, getFormFieldInputs(createTripFromItemAction.getInputIds()));
                    }
                }
            } else {
                if (action instanceof TripsAction.TripsMoveItemToTripAction) {
                    SDUITripsViewRepo sDUITripsViewRepo2 = this.tripsRepo;
                    TripsAction.TripsMoveItemToTripAction tripsMoveItemToTripAction = (TripsAction.TripsMoveItemToTripAction) action;
                    String itemId8 = tripsMoveItemToTripAction.getItemId();
                    String tripViewId2 = tripsMoveItemToTripAction.getTripViewId();
                    AbstractC46506w0.Companion companion7 = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0 abstractC46506w0M146519c7 = companion7.m146519c(tripsMoveItemToTripAction.getFilter());
                    SDUITripEntity tripEntity4 = tripsMoveItemToTripAction.getTripEntity();
                    return sDUITripsViewRepo2.moveTripItemToTrip(new TripItemInput(abstractC46506w0M146519c7, null, companion7.m146519c(tripEntity4 != null ? SDUITripEntityKt.toTripEntity(tripEntity4) : null), itemId8, tripViewId2, null, 34, null), tripsMoveItemToTripAction.getToTripId(), tripsMoveItemToTripAction.getToTripName(), null);
                }
                if (action instanceof TripsAction.OpenSaveToTripDrawerAction) {
                    SDUITripsViewRepo sDUITripsViewRepo3 = this.tripsRepo;
                    TripsAction.OpenSaveToTripDrawerAction openSaveToTripDrawerAction = (TripsAction.OpenSaveToTripDrawerAction) action;
                    String itemId9 = openSaveToTripDrawerAction.getItemId();
                    zl2 pageLocation = openSaveToTripDrawerAction.getPageLocation();
                    SDUITripsSaveItemAttributes attributes3 = openSaveToTripDrawerAction.getAttributes();
                    return sDUITripsViewRepo3.tripsPlan(itemId9, attributes3 != null ? tripsSaveItemAttributesAdapter(attributes3) : null, pageLocation);
                }
                if (action instanceof TripsAction.AcceptInviteAndNavigateToOverviewAction) {
                    TripsAction.AcceptInviteAndNavigateToOverviewAction acceptInviteAndNavigateToOverviewAction = (TripsAction.AcceptInviteAndNavigateToOverviewAction) action;
                    return this.tripsRepo.acceptInvite(acceptInviteAndNavigateToOverviewAction.getInviteId(), acceptInviteAndNavigateToOverviewAction.getTripViewId());
                }
                if (action instanceof TripsAction.ChangeItemDatesAction) {
                    SDUITripsViewRepo sDUITripsViewRepo4 = this.tripsRepo;
                    TripsAction.ChangeItemDatesAction changeItemDatesAction = (TripsAction.ChangeItemDatesAction) action;
                    SDUIDateRange dateRange = changeItemDatesAction.getDateRange();
                    Intrinsics.m123812g(dateRange);
                    DateInput dateInput = SDUIExtensionsKt.toDateInput(dateRange.getStart());
                    SDUIDateRange dateRange2 = changeItemDatesAction.getDateRange();
                    Intrinsics.m123812g(dateRange2);
                    return sDUITripsViewRepo4.updateItemDates(new DateRangeInput(SDUIExtensionsKt.toDateInput(dateRange2.getEnd()), dateInput), changeItemDatesAction.getTripEntity(), new TripItemInput(AbstractC46506w0.INSTANCE.m146519c(changeItemDatesAction.getFilter()), null, null, changeItemDatesAction.getItemId(), changeItemDatesAction.getTripViewId(), null, 38, null));
                }
                if (action instanceof TripsAction.PriceAlertAction) {
                    TripsAction.PriceAlertAction priceAlertAction = (TripsAction.PriceAlertAction) action;
                    this.handleEmitSignals.emit(priceAlertAction.getEmitSignals());
                    return this.tripsRepo.updateItemPriceAlertStatus(SDUITripsToggleStatusKt.toTripsToggleStatus(priceAlertAction.getAlertStatus()), new TripItemInput(AbstractC46506w0.INSTANCE.m146519c(priceAlertAction.getFilter()), null, null, priceAlertAction.getItemId(), priceAlertAction.getTripViewId(), null, 38, null));
                }
            }
        }
        return null;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionHandler
    public boolean handleDismiss(@NotNull TripsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if ((action instanceof TripsAction.DismissDrawerAction) || (action instanceof TripsAction.DismissAction)) {
            return true;
        }
        if ((action instanceof TripsAction.SaveTripItemAction) || (action instanceof TripsAction.UnsaveTripItemAction)) {
            this.drawerDismissObserver.emit(action);
            return true;
        }
        if (action instanceof TripsAction.SaveNewTripAction) {
            boolean zHasValidationErrorOnAction = hasValidationErrorOnAction(((TripsAction.SaveNewTripAction) action).getInputIds());
            if (!zHasValidationErrorOnAction) {
                this.drawerDismissObserver.emit(action);
            }
            return !zHasValidationErrorOnAction;
        }
        if (!(action instanceof TripsAction.UpdateEditTripAction)) {
            return action instanceof TripsAction.TripsViewAction ? ((TripsAction.TripsViewAction) action).getOpenModalContainer() : action instanceof TripsAction.CreateTripFromItemAction;
        }
        TripsAction.UpdateEditTripAction updateEditTripAction = (TripsAction.UpdateEditTripAction) action;
        boolean zHasValidationErrorOnAction2 = hasValidationErrorOnAction(updateEditTripAction.getInputs());
        if (!zHasValidationErrorOnAction2) {
            this.handleEmitSignals.emit(updateEditTripAction.getEmitSignals());
            this.drawerDismissObserver.emit(action);
        }
        return !zHasValidationErrorOnAction2;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionHandler
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> handleObserved(@NotNull TripsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof TripsAction.UpdateEditTripAction) {
            TripsAction.UpdateEditTripAction updateEditTripAction = (TripsAction.UpdateEditTripAction) action;
            return this.tripsRepo.updateEditTrip(updateEditTripAction.getTripViewId(), updateEditTripAction.getFilter(), getFormFieldInputs(updateEditTripAction.getInputs()));
        }
        if (!(action instanceof TripsAction.SaveTripItemAction)) {
            if (!(action instanceof TripsAction.UnsaveTripItemAction)) {
                return action instanceof TripsAction.SaveNewTripAction ? this.tripsRepo.createTrip(getFormFieldInputs(((TripsAction.SaveNewTripAction) action).getInputIds())) : C5608k.m25650A();
            }
            TripsAction.UnsaveTripItemAction unsaveTripItemAction = (TripsAction.UnsaveTripItemAction) action;
            return this.tripsRepo.unsaveItemFromTrip(unsaveTripItemAction.getTripEntity(), new TripItemInput(AbstractC46506w0.INSTANCE.m146519c(unsaveTripItemAction.getFilter()), null, null, unsaveTripItemAction.getTripItemId(), unsaveTripItemAction.getTripViewId(), null, 38, null));
        }
        TripsAction.SaveTripItemAction saveTripItemAction = (TripsAction.SaveTripItemAction) action;
        String itemId = saveTripItemAction.getItemId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(saveTripItemAction.getPageLocation());
        SDUITripsSaveItemAttributes attributes = saveTripItemAction.getAttributes();
        return this.tripsRepo.saveItemToTrip(new TripsPlanInput(companion.m146519c(attributes != null ? tripsSaveItemAttributesAdapter(attributes) : null), itemId, abstractC46506w0M146519c, null, null, null, null, Constants.SWIPE_MIN_DISTANCE, null), C41063f.m123527n(), saveTripItemAction.getTripId());
    }
}
