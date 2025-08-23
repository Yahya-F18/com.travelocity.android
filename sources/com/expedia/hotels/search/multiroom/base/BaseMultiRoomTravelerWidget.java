package com.expedia.hotels.search.multiroom.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerView;
import com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerViewModel;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.extensions.ObservableOld;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget;
import com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker;
import com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget;
import com.expedia.hotels.search.travelerpicker.TravelerPickerViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: BaseMultiRoomTravelerWidget.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\b2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\fH$¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010.R%\u00102\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u00010\u001d0\u001d008\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R%\u00106\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u00010\u001d0\u001d008\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0018088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010>R\u0014\u0010E\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010)R\u0014\u0010K\u001a\u00020H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006L"}, m122960d2 = {"Lcom/expedia/hotels/search/multiroom/base/BaseMultiRoomTravelerWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "roomNumber", "Lcom/expedia/bookings/data/TravelerParams;", "previousTravelerParams", "", "addTravelerPicker", "(ILcom/expedia/bookings/data/TravelerParams;)V", "removeRoom", "(I)V", "updateAddRoomsLabelVisibility", "()V", "roomsCount", "", "previousTravelerParamsList", "addRooms", "(ILjava/util/List;)V", "Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "createRoomSelectionView", "()Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "initializeWidget", "omnitureTrackingRoomAdd", "", "areChildAgesValid", "()Z", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Lcom/expedia/android/design/component/UDSButton;", "doneButton$delegate", "getDoneButton", "()Lcom/expedia/android/design/component/UDSButton;", "doneButton", "Landroid/widget/ScrollView;", "scrollView$delegate", "getScrollView", "()Landroid/widget/ScrollView;", "scrollView", "Lvt3/b;", "kotlin.jvm.PlatformType", "shouldSaveChangesWhenClosingWidget", "Lvt3/b;", "getShouldSaveChangesWhenClosingWidget", "()Lvt3/b;", "validateTravelerObserver", "getValidateTravelerObserver", "", "multiRoomPickers", "Ljava/util/List;", "currentRoomsCount", "I", "getMaxRooms", "()I", "maxRooms", "getMaxGuest", "maxGuest", "Landroid/widget/LinearLayout;", "getRoomsSelectionContainer", "()Landroid/widget/LinearLayout;", "roomsSelectionContainer", "getAddRoomLabel", "addRoomLabel", "Lcom/expedia/hotels/search/multiroom/base/BaseMultiRoomTravelerWidgetViewModel;", "getViewModel", "()Lcom/expedia/hotels/search/multiroom/base/BaseMultiRoomTravelerWidgetViewModel;", "viewModel", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class BaseMultiRoomTravelerWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(BaseMultiRoomTravelerWidget.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseMultiRoomTravelerWidget.class, "doneButton", "getDoneButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseMultiRoomTravelerWidget.class, "scrollView", "getScrollView()Landroid/widget/ScrollView;", 0))};
    public static final int $stable = 8;
    private int currentRoomsCount;

    /* renamed from: doneButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty doneButton;

    @NotNull
    private final List<BaseMultiRoomPicker> multiRoomPickers;

    /* renamed from: scrollView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty scrollView;

    @NotNull
    private final C78332b<Boolean> shouldSaveChangesWhenClosingWidget;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    @NotNull
    private final C78332b<Boolean> validateTravelerObserver;

    /* compiled from: BaseMultiRoomTravelerWidget.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget$initializeWidget$5 */
    public static final class C155575<T> implements InterfaceC88517g {
        public C155575() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$0(Boolean bool, BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget) {
            if (bool.booleanValue()) {
                baseMultiRoomTravelerWidget.getScrollView().fullScroll(130);
            }
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(final Boolean bool) {
            LinearLayout roomsSelectionContainer = BaseMultiRoomTravelerWidget.this.getRoomsSelectionContainer();
            final BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget = BaseMultiRoomTravelerWidget.this;
            roomsSelectionContainer.post(new Runnable() { // from class: com.expedia.hotels.search.multiroom.base.f
                @Override // java.lang.Runnable
                public final void run() {
                    BaseMultiRoomTravelerWidget.C155575.accept$lambda$0(bool, baseMultiRoomTravelerWidget);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMultiRoomTravelerWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = KotterKnifeKt.bindView(this, C15181R.id.toolbar);
        this.doneButton = KotterKnifeKt.bindView(this, C15181R.id.done_button);
        this.scrollView = KotterKnifeKt.bindView(this, C15181R.id.multi_room_scroll_view);
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.shouldSaveChangesWhenClosingWidget = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.validateTravelerObserver = c78332bM246056c2;
        this.multiRoomPickers = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addRooms$default(BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget, int i14, List list, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRooms");
        }
        if ((i15 & 2) != 0) {
            list = C41063f.m123527n();
        }
        baseMultiRoomTravelerWidget.addRooms(i14, list);
    }

    private final void addTravelerPicker(int roomNumber, TravelerParams previousTravelerParams) {
        BaseMultiRoomPicker baseMultiRoomPickerCreateRoomSelectionView = createRoomSelectionView();
        BaseTravelerPickerView travelerPicker = baseMultiRoomPickerCreateRoomSelectionView.getTravelerPicker();
        C78331a<TravelerParams> travelerParamsObservable = travelerPicker.getViewModel().getTravelerParamsObservable();
        if (previousTravelerParams != null) {
            travelerParamsObservable.onNext(previousTravelerParams);
            if (travelerPicker.getViewModel() instanceof TravelerPickerViewModel) {
                BaseTravelerPickerViewModel viewModel = travelerPicker.getViewModel();
                Intrinsics.m123813h(viewModel, "null cannot be cast to non-null type com.expedia.hotels.search.travelerpicker.TravelerPickerViewModel");
                ((TravelerPickerViewModel) viewModel).getInitialTravelerParamsObservable().onNext(previousTravelerParams);
            }
        }
        getViewModel().addTravelerStream(travelerParamsObservable);
        baseMultiRoomPickerCreateRoomSelectionView.setRoomNumber(roomNumber);
        baseMultiRoomPickerCreateRoomSelectionView.setRoomTitleVisibility(!getViewModel().getProductFlavourFeatureConfig().shouldRemoveRoomsTexts());
        baseMultiRoomPickerCreateRoomSelectionView.getRemoveRoomNumber().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget.addTravelerPicker.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget = BaseMultiRoomTravelerWidget.this;
                Intrinsics.m123812g(num);
                baseMultiRoomTravelerWidget.removeRoom(num.intValue());
            }
        });
        getRoomsSelectionContainer().addView(baseMultiRoomPickerCreateRoomSelectionView);
        this.multiRoomPickers.add(baseMultiRoomPickerCreateRoomSelectionView);
        this.currentRoomsCount++;
        updateAddRoomsLabelVisibility();
        getRoomsSelectionContainer().post(new Runnable() { // from class: com.expedia.hotels.search.multiroom.base.a
            @Override // java.lang.Runnable
            public final void run() {
                BaseMultiRoomTravelerWidget.addTravelerPicker$lambda$1(this.f52705d);
            }
        });
        AccessibilityUtil.INSTANCE.setFocusForView(baseMultiRoomPickerCreateRoomSelectionView);
    }

    public static /* synthetic */ void addTravelerPicker$default(BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget, int i14, TravelerParams travelerParams, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addTravelerPicker");
        }
        if ((i15 & 2) != 0) {
            travelerParams = null;
        }
        baseMultiRoomTravelerWidget.addTravelerPicker(i14, travelerParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTravelerPicker$lambda$1(BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget) {
        baseMultiRoomTravelerWidget.getScrollView().fullScroll(130);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeWidget$lambda$2(BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget, View view) {
        addTravelerPicker$default(baseMultiRoomTravelerWidget, baseMultiRoomTravelerWidget.currentRoomsCount + 1, null, 2, null);
        baseMultiRoomTravelerWidget.omnitureTrackingRoomAdd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeWidget$lambda$3(BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget, View view) {
        baseMultiRoomTravelerWidget.shouldSaveChangesWhenClosingWidget.onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeWidget$lambda$4(BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget, View view) {
        baseMultiRoomTravelerWidget.validateTravelerObserver.onNext(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeWidget$lambda$5(BaseMultiRoomTravelerWidget baseMultiRoomTravelerWidget, Boolean bool, List list) {
        if (!bool.booleanValue()) {
            int size = list.size();
            Intrinsics.m123812g(list);
            baseMultiRoomTravelerWidget.addRooms(size, list);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeRoom(int roomNumber) {
        BaseMultiRoomPicker baseMultiRoomPicker = this.multiRoomPickers.get(roomNumber - 1);
        getRoomsSelectionContainer().removeView(baseMultiRoomPicker);
        this.multiRoomPickers.remove(baseMultiRoomPicker);
        getViewModel().removeTravelerStream(baseMultiRoomPicker.getTravelerPicker().getViewModel().getTravelerParamsObservable());
        this.currentRoomsCount--;
        updateAddRoomsLabelVisibility();
        int i14 = 0;
        for (Object obj : this.multiRoomPickers) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ((BaseMultiRoomPicker) obj).setRoomNumber(i15);
            i14 = i15;
        }
    }

    private final void updateAddRoomsLabelVisibility() {
        getAddRoomLabel().setVisibility((this.currentRoomsCount == getMaxRooms() || getViewModel().getProductFlavourFeatureConfig().shouldRemoveRoomsTexts()) ? 8 : 0);
    }

    public final void addRooms(int roomsCount, @NotNull List<TravelerParams> previousTravelerParamsList) {
        Intrinsics.checkNotNullParameter(previousTravelerParamsList, "previousTravelerParamsList");
        while (true) {
            int i14 = this.currentRoomsCount;
            if (i14 == 0) {
                break;
            } else {
                removeRoom(i14);
            }
        }
        int i15 = 1;
        if (1 > roomsCount) {
            return;
        }
        while (true) {
            addTravelerPicker(i15, !previousTravelerParamsList.isEmpty() ? previousTravelerParamsList.get(i15 - 1) : null);
            if (i15 == roomsCount) {
                return;
            } else {
                i15++;
            }
        }
    }

    public boolean areChildAgesValid() {
        Iterator<BaseMultiRoomPicker> it = this.multiRoomPickers.iterator();
        boolean z14 = true;
        while (it.hasNext()) {
            BaseTravelerPickerView travelerPicker = it.next().getTravelerPicker();
            Intrinsics.m123813h(travelerPicker, "null cannot be cast to non-null type com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget");
            if (!((NewHotelTravelerPickerWidget) travelerPicker).getViewmodel().areChildAgesValid()) {
                z14 = false;
            }
        }
        return z14;
    }

    @NotNull
    public abstract BaseMultiRoomPicker createRoomSelectionView();

    @NotNull
    public abstract UDSButton getAddRoomLabel();

    @NotNull
    public final UDSButton getDoneButton() {
        return (UDSButton) this.doneButton.getValue(this, $$delegatedProperties[1]);
    }

    public abstract int getMaxGuest();

    public abstract int getMaxRooms();

    @NotNull
    public abstract LinearLayout getRoomsSelectionContainer();

    @NotNull
    public final ScrollView getScrollView() {
        return (ScrollView) this.scrollView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final C78332b<Boolean> getShouldSaveChangesWhenClosingWidget() {
        return this.shouldSaveChangesWhenClosingWidget;
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C78332b<Boolean> getValidateTravelerObserver() {
        return this.validateTravelerObserver;
    }

    @NotNull
    public abstract BaseMultiRoomTravelerWidgetViewModel getViewModel();

    public void initializeWidget() {
        getAddRoomLabel().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.multiroom.base.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseMultiRoomTravelerWidget.initializeWidget$lambda$2(this.f52706d, view);
            }
        });
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.multiroom.base.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseMultiRoomTravelerWidget.initializeWidget$lambda$3(this.f52707d, view);
            }
        });
        getDoneButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.multiroom.base.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseMultiRoomTravelerWidget.initializeWidget$lambda$4(this.f52708d, view);
            }
        });
        ObservableOld.INSTANCE.combineLatest(this.shouldSaveChangesWhenClosingWidget, getViewModel().getOldTravelerParams(), new Function2() { // from class: com.expedia.hotels.search.multiroom.base.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseMultiRoomTravelerWidget.initializeWidget$lambda$5(this.f52709d, (Boolean) obj, (List) obj2);
            }
        }).subscribe();
        getViewModel().getChildrenCountIncreases().subscribe(new C155575());
    }

    public abstract void omnitureTrackingRoomAdd();
}
