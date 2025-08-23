package com.expedia.hotels.search.multiroom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView;
import com.expedia.bookings.androidcommon.search.travelerpicker.TravelerPickerErrorViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.Strings;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget;
import com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker;
import com.expedia.hotels.search.multiroom.roompicker.NewHotelMultiRoomPicker;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: HotelMultiRoomGuestWidget.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\nR\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001b\u0010\u001f\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010(R\"\u0010+\u001a\u00020*8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0017\u00102\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lcom/expedia/hotels/search/multiroom/HotelMultiRoomGuestWidget;", "Lcom/expedia/hotels/search/multiroom/base/BaseMultiRoomTravelerWidget;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "initializeWidget", "()V", "", "areChildAgesValid", "()Z", "omnitureTrackingRoomAdd", "Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "createRoomSelectionView", "()Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "onDetachedFromWindow", "", "maxRooms", "I", "getMaxRooms", "()I", "maxGuest", "getMaxGuest", "Landroid/widget/LinearLayout;", "roomsSelectionContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRoomsSelectionContainer", "()Landroid/widget/LinearLayout;", "roomsSelectionContainer", "Lcom/expedia/android/design/component/UDSButton;", "addRoomLabel$delegate", "getAddRoomLabel", "()Lcom/expedia/android/design/component/UDSButton;", "addRoomLabel", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", "errorSummaryView$delegate", "getErrorSummaryView", "()Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", "errorSummaryView", "Lcom/expedia/hotels/search/multiroom/HotelMultiRoomTravelerWidgetViewModel;", "viewModel", "Lcom/expedia/hotels/search/multiroom/HotelMultiRoomTravelerWidgetViewModel;", "getViewModel", "()Lcom/expedia/hotels/search/multiroom/HotelMultiRoomTravelerWidgetViewModel;", "setViewModel", "(Lcom/expedia/hotels/search/multiroom/HotelMultiRoomTravelerWidgetViewModel;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelMultiRoomGuestWidget extends BaseMultiRoomTravelerWidget {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelMultiRoomGuestWidget.class, "roomsSelectionContainer", "getRoomsSelectionContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelMultiRoomGuestWidget.class, "addRoomLabel", "getAddRoomLabel()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelMultiRoomGuestWidget.class, "errorSummaryView", "getErrorSummaryView()Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", 0))};
    public static final int $stable = 8;

    /* renamed from: addRoomLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty addRoomLabel;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: errorSummaryView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorSummaryView;
    private final int maxGuest;
    private final int maxRooms;

    /* renamed from: roomsSelectionContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomsSelectionContainer;
    public HotelMultiRoomTravelerWidgetViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelMultiRoomGuestWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.maxRooms = 8;
        this.maxGuest = 20;
        this.roomsSelectionContainer = KotterKnifeKt.bindView(this, C15181R.id.hotel_rooms_selection_container);
        this.addRoomLabel = KotterKnifeKt.bindView(this, C15181R.id.hotel_room_add_label);
        this.errorSummaryView = KotterKnifeKt.bindView(this, C15181R.id.error_summary_view);
        this.compositeDisposable = new C83961b();
        View.inflate(context, C15181R.layout.hotel_multi_room_selection_widget, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NewTravelerPickerErrorView getErrorSummaryView() {
        return (NewTravelerPickerErrorView) this.errorSummaryView.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    public boolean areChildAgesValid() {
        boolean zAreChildAgesValid = super.areChildAgesValid();
        getErrorSummaryView().getViewModel().getInvalidChildAges().onNext(Boolean.valueOf(!zAreChildAgesValid));
        return zAreChildAgesValid;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    @NotNull
    public BaseMultiRoomPicker createRoomSelectionView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C15181R.layout.new_hotel_multi_room_picker, (ViewGroup) getRoomsSelectionContainer(), false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.hotels.search.multiroom.roompicker.NewHotelMultiRoomPicker");
        NewHotelMultiRoomPicker newHotelMultiRoomPicker = (NewHotelMultiRoomPicker) viewInflate;
        newHotelMultiRoomPicker.initDependencies(getViewModel().getHotelTracking());
        return newHotelMultiRoomPicker;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    @NotNull
    public UDSButton getAddRoomLabel() {
        return (UDSButton) this.addRoomLabel.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    public int getMaxGuest() {
        return this.maxGuest;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    public int getMaxRooms() {
        return this.maxRooms;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    @NotNull
    public LinearLayout getRoomsSelectionContainer() {
        return (LinearLayout) this.roomsSelectionContainer.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    public void initializeWidget() {
        super.initializeWidget();
        getToolbar().setToolbarTitle(getViewModel().getTitle());
        NewTravelerPickerErrorView errorSummaryView = getErrorSummaryView();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        errorSummaryView.setViewModel(new TravelerPickerErrorViewModel(new StringProvider(context)));
        getErrorSummaryView().getViewModel().getShowErrorSummary().map(new InterfaceC88525o() { // from class: com.expedia.hotels.search.multiroom.HotelMultiRoomGuestWidget.initializeWidget.1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(Pair<String, String> errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return Boolean.valueOf(Strings.isEmpty(errorMessage.m122970e()));
            }
        }).doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.HotelMultiRoomGuestWidget.initializeWidget.2
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                HotelMultiRoomGuestWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.HotelMultiRoomGuestWidget.initializeWidget.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean enable) {
                Intrinsics.checkNotNullParameter(enable, "enable");
                HotelMultiRoomGuestWidget.this.getDoneButton().setEnabled(enable.booleanValue());
            }
        });
        getValidateTravelerObserver().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.HotelMultiRoomGuestWidget.initializeWidget.4
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                HotelMultiRoomGuestWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.HotelMultiRoomGuestWidget.initializeWidget.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (HotelMultiRoomGuestWidget.this.areChildAgesValid()) {
                    HotelMultiRoomGuestWidget.this.getShouldSaveChangesWhenClosingWidget().onNext(Boolean.TRUE);
                } else {
                    HotelMultiRoomGuestWidget.this.getScrollView().fullScroll(33);
                }
            }
        });
        getViewModel().getTravelerAndRoomsCount().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.HotelMultiRoomGuestWidget.initializeWidget.6
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                HotelMultiRoomGuestWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.HotelMultiRoomGuestWidget.initializeWidget.7
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, Integer> pair) {
                boolean childAgeInValid = HotelMultiRoomGuestWidget.this.getViewModel().getTravellersState(false).getChildAgeInValid();
                if (!childAgeInValid) {
                    HotelMultiRoomGuestWidget.this.getErrorSummaryView().getViewModel().getInvalidChildAges().onNext(Boolean.valueOf(childAgeInValid));
                }
                if (HotelMultiRoomGuestWidget.this.getDoneButton().isEnabled()) {
                    return;
                }
                HotelMultiRoomGuestWidget.this.areChildAgesValid();
            }
        });
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    public void omnitureTrackingRoomAdd() {
        getViewModel().trackHotelRoomAddOrRemove(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
    }

    public void setViewModel(@NotNull HotelMultiRoomTravelerWidgetViewModel hotelMultiRoomTravelerWidgetViewModel) {
        Intrinsics.checkNotNullParameter(hotelMultiRoomTravelerWidgetViewModel, "<set-?>");
        this.viewModel = hotelMultiRoomTravelerWidgetViewModel;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    @NotNull
    public HotelMultiRoomTravelerWidgetViewModel getViewModel() {
        HotelMultiRoomTravelerWidgetViewModel hotelMultiRoomTravelerWidgetViewModel = this.viewModel;
        if (hotelMultiRoomTravelerWidgetViewModel != null) {
            return hotelMultiRoomTravelerWidgetViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }
}
