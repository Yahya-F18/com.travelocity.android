package com.expedia.bookings.androidcommon.travelerselector.selectioncontainer;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.androidcommon.travelerselector.errorview.TravelerSelectorErrorViewModel;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.DoneButtonClickListener;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.InfantSeatSelectionChangeListener;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.RemoveRoomClickListener;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerAgeChangedListener;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerCountChangeListener;
import com.expedia.bookings.androidcommon.travelerselector.infantseatselector.InfantSeatSelectionViewModel;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorValidator;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: TravelerSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B=\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u0019J\r\u0010\u001e\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u0019J'\u0010#\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0015H\u0016¢\u0006\u0004\b%\u0010\u0019J\u000f\u0010&\u001a\u00020\u0015H\u0016¢\u0006\u0004\b&\u0010\u0019J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010/R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010:\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020'0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020'0>8\u0006¢\u0006\f\n\u0004\bC\u0010@\u001a\u0004\bD\u0010BR\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020!0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010K\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020!0>8\u0006¢\u0006\f\n\u0004\bO\u0010@\u001a\u0004\bP\u0010BR\u0017\u0010R\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U¨\u0006V"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewModel;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/RemoveRoomClickListener;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/InfantSeatSelectionChangeListener;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorValidator;", "travelerSelectorValidator", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "selectorInputConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "travelerSelectionInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "tracker", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;", "doneButtonListener", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorValidator;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;)V", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;", "config", "", "checkForInfantCountChange", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;)V", "onInfantCountChange", "()V", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Room;", "getInitialStepDataList", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Room;", "onAddRoomClick", "onDoneButtonClick", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepData;", "travelerInfo", "", "isCountIncremented", "onTravelerCountChanged", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepData;Z)V", "onTravelerAgeChanged", "onSeatSelectionChanged", "", "roomPosition", "onRemoveRoomClick", "(I)V", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorValidator;", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "getSelectorInputConfig", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "getProductFlavourFeatureConfig", "()Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;", "", ShareLogConstants.ROOMS, "Ljava/util/List;", "getRooms", "()Ljava/util/List;", "showAddRoom", "Z", "getShowAddRoom", "()Z", "Lvt3/b;", "onRoomItemAdded", "Lvt3/b;", "getOnRoomItemAdded", "()Lvt3/b;", "onRoomItemRemoved", "getOnRoomItemRemoved", "Lvt3/a;", "infantSeatOptionsVisibilitySubject", "Lvt3/a;", "getInfantSeatOptionsVisibilitySubject", "()Lvt3/a;", "Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionViewModel;", "infantSeatSelectionViewModel", "Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionViewModel;", "getInfantSeatSelectionViewModel", "()Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionViewModel;", "addRoomButtonVisibilitySubject", "getAddRoomButtonVisibilitySubject", "Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorViewModel;", "errorViewModel", "Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorViewModel;", "getErrorViewModel", "()Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorViewModel;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TravelerSelectorViewModel implements RemoveRoomClickListener, TravelerCountChangeListener, TravelerAgeChangedListener, InfantSeatSelectionChangeListener {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Boolean> addRoomButtonVisibilitySubject;
    private final DoneButtonClickListener doneButtonListener;

    @NotNull
    private final TravelerSelectorErrorViewModel errorViewModel;

    @NotNull
    private final C78331a<Boolean> infantSeatOptionsVisibilitySubject;

    @NotNull
    private final InfantSeatSelectionViewModel infantSeatSelectionViewModel;

    @NotNull
    private final C78332b<Integer> onRoomItemAdded;

    @NotNull
    private final C78332b<Integer> onRoomItemRemoved;
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final List<Room> rooms;

    @NotNull
    private final TravelerSelectorInputConfig selectorInputConfig;
    private final boolean showAddRoom;
    private final TravelerSelectorTracker tracker;

    @NotNull
    private final TravelerSelectionInfo travelerSelectionInfo;

    @NotNull
    private final TravelerSelectorValidator travelerSelectorValidator;

    public TravelerSelectorViewModel(@NotNull TravelerSelectorValidator travelerSelectorValidator, @NotNull TravelerSelectorInputConfig selectorInputConfig, @NotNull TravelerSelectionInfo travelerSelectionInfo, TravelerSelectorTracker travelerSelectorTracker, ProductFlavourFeatureConfig productFlavourFeatureConfig, DoneButtonClickListener doneButtonClickListener) {
        Object next;
        Intrinsics.checkNotNullParameter(travelerSelectorValidator, "travelerSelectorValidator");
        Intrinsics.checkNotNullParameter(selectorInputConfig, "selectorInputConfig");
        Intrinsics.checkNotNullParameter(travelerSelectionInfo, "travelerSelectionInfo");
        this.travelerSelectorValidator = travelerSelectorValidator;
        this.selectorInputConfig = selectorInputConfig;
        this.travelerSelectionInfo = travelerSelectionInfo;
        this.tracker = travelerSelectorTracker;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.doneButtonListener = doneButtonClickListener;
        boolean z14 = false;
        if (selectorInputConfig.getValidations().getMaxRooms() > 1) {
            if (!(productFlavourFeatureConfig != null ? productFlavourFeatureConfig.shouldRemoveRoomsTexts() : false)) {
                z14 = true;
            }
        }
        this.showAddRoom = z14;
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.onRoomItemAdded = c78332bM246056c;
        C78332b<Integer> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.onRoomItemRemoved = c78332bM246056c2;
        C78331a<Boolean> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.infantSeatOptionsVisibilitySubject = c78331aM246046c;
        this.infantSeatSelectionViewModel = new InfantSeatSelectionViewModel(travelerSelectionInfo, selectorInputConfig.getAirLineAgeRules(), this);
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.addRoomButtonVisibilitySubject = c78332bM246056c3;
        this.errorViewModel = travelerSelectorValidator.getErrorViewModel();
        if (travelerSelectionInfo.getRooms() == null) {
            travelerSelectionInfo.setRooms(C41063f.m123533t(getInitialStepDataList()));
        }
        List<Room> rooms = travelerSelectionInfo.getRooms();
        Intrinsics.m123812g(rooms);
        this.rooms = rooms;
        Iterator<T> it = selectorInputConfig.getStepConfigList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((StepInputConfig) next).getRequireInfantSeatInput()) {
                    break;
                }
            }
        }
        if (next != null) {
            onInfantCountChange();
        }
    }

    private final void checkForInfantCountChange(StepInputConfig config) {
        if (config.getRequireInfantSeatInput()) {
            onInfantCountChange();
        }
    }

    private final Room getInitialStepDataList() {
        ArrayList arrayList = new ArrayList();
        for (StepInputConfig stepInputConfig : this.selectorInputConfig.getStepConfigList()) {
            arrayList.add(new StepData(stepInputConfig.getTravelerType(), stepInputConfig.getMinVal(), null, 4, null));
        }
        return new Room(arrayList);
    }

    private final void onInfantCountChange() {
        boolean z14;
        Object next;
        Iterator<Room> it = this.rooms.iterator();
        while (true) {
            if (!it.hasNext()) {
                z14 = false;
                break;
            }
            Iterator<T> it4 = it.next().getTravelersInfo().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                StepData stepData = (StepData) next;
                if (stepData.getTravelerType() == TravelerType.INFANT && stepData.getTravelerCount() > 0) {
                    break;
                }
            }
            if (((StepData) next) != null) {
                z14 = true;
                break;
            }
        }
        this.infantSeatOptionsVisibilitySubject.onNext(Boolean.valueOf(z14));
    }

    @NotNull
    public final C78332b<Boolean> getAddRoomButtonVisibilitySubject() {
        return this.addRoomButtonVisibilitySubject;
    }

    @NotNull
    public final TravelerSelectorErrorViewModel getErrorViewModel() {
        return this.errorViewModel;
    }

    @NotNull
    public final C78331a<Boolean> getInfantSeatOptionsVisibilitySubject() {
        return this.infantSeatOptionsVisibilitySubject;
    }

    @NotNull
    public final InfantSeatSelectionViewModel getInfantSeatSelectionViewModel() {
        return this.infantSeatSelectionViewModel;
    }

    @NotNull
    public final C78332b<Integer> getOnRoomItemAdded() {
        return this.onRoomItemAdded;
    }

    @NotNull
    public final C78332b<Integer> getOnRoomItemRemoved() {
        return this.onRoomItemRemoved;
    }

    public final ProductFlavourFeatureConfig getProductFlavourFeatureConfig() {
        return this.productFlavourFeatureConfig;
    }

    @NotNull
    public final List<Room> getRooms() {
        return this.rooms;
    }

    @NotNull
    public final TravelerSelectorInputConfig getSelectorInputConfig() {
        return this.selectorInputConfig;
    }

    public final boolean getShowAddRoom() {
        return this.showAddRoom;
    }

    public final void onAddRoomClick() {
        List<Room> rooms = this.travelerSelectionInfo.getRooms();
        if (rooms != null) {
            rooms.add(getInitialStepDataList());
        }
        List<Room> rooms2 = this.travelerSelectionInfo.getRooms();
        if (rooms2 != null) {
            this.onRoomItemAdded.onNext(Integer.valueOf(rooms2.size() - 1));
        }
        this.addRoomButtonVisibilitySubject.onNext(Boolean.valueOf(this.rooms.size() < this.selectorInputConfig.getValidations().getMaxRooms()));
        this.travelerSelectorValidator.validateForm();
    }

    public final void onDoneButtonClick() {
        this.travelerSelectorValidator.setSDUIDoneButtonClicked(true);
        if (this.travelerSelectorValidator.validateForm()) {
            DoneButtonClickListener doneButtonClickListener = this.doneButtonListener;
            if (doneButtonClickListener != null) {
                doneButtonClickListener.onDoneClick(this.travelerSelectionInfo);
            }
            TravelerSelectorTracker travelerSelectorTracker = this.tracker;
            if (travelerSelectorTracker != null) {
                travelerSelectorTracker.trackTravelerSelectorDoneClicked();
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.travelerselector.eventListeners.RemoveRoomClickListener
    public void onRemoveRoomClick(int roomPosition) {
        Object next;
        List<Room> rooms = this.travelerSelectionInfo.getRooms();
        if (rooms != null) {
            rooms.remove(roomPosition);
        }
        this.onRoomItemRemoved.onNext(Integer.valueOf(roomPosition));
        this.addRoomButtonVisibilitySubject.onNext(Boolean.TRUE);
        Iterator<T> it = this.selectorInputConfig.getStepConfigList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((StepInputConfig) next).getRequireInfantSeatInput()) {
                    break;
                }
            }
        }
        if (next != null) {
            onInfantCountChange();
        }
        this.travelerSelectorValidator.validateForm();
    }

    @Override // com.expedia.bookings.androidcommon.travelerselector.eventListeners.InfantSeatSelectionChangeListener
    public void onSeatSelectionChanged() {
        this.travelerSelectorValidator.validateForm();
    }

    @Override // com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerAgeChangedListener
    public void onTravelerAgeChanged() {
        this.travelerSelectorValidator.validateForm();
    }

    @Override // com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerCountChangeListener
    public void onTravelerCountChanged(@NotNull StepInputConfig config, @NotNull StepData travelerInfo, boolean isCountIncremented) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(travelerInfo, "travelerInfo");
        checkForInfantCountChange(config);
        this.travelerSelectorValidator.validateForm();
        if (isCountIncremented) {
            TravelerSelectorTracker travelerSelectorTracker = this.tracker;
            if (travelerSelectorTracker != null) {
                travelerSelectorTracker.trackTravelerAdded(travelerInfo.getTravelerType());
                return;
            }
            return;
        }
        TravelerSelectorTracker travelerSelectorTracker2 = this.tracker;
        if (travelerSelectorTracker2 != null) {
            travelerSelectorTracker2.trackTravelerRemoved(travelerInfo.getTravelerType());
        }
    }
}
