package com.expedia.legacy.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView;
import com.expedia.bookings.androidcommon.search.travelerpicker.TravelerPickerErrorViewModel;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.data.TravelerCounts;
import com.expedia.bookings.data.TravelerState;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.Strings;
import com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget;
import com.expedia.hotels.search.multiroom.roompicker.BaseMultiRoomPicker;
import com.expedia.legacy.search.p123vm.PackageMultiRoomTravelerWidgetViewModel;
import com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget;
import com.expedia.packages.C16389R;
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

/* compiled from: PackageMultiRoomTravelerWidget.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\rJ\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\rR\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001b\u0010!\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\"\u0010(\u001a\u00020'8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00102\u001a\u00020.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u00106R\u0017\u00109\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lcom/expedia/legacy/search/view/PackageMultiRoomTravelerWidget;", "Lcom/expedia/hotels/search/multiroom/base/BaseMultiRoomTravelerWidget;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "shouldSaveChanges", "()Z", "", "initializeWidget", "()V", "areChildAgesValid", "omnitureTrackingRoomAdd", "Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "createRoomSelectionView", "()Lcom/expedia/hotels/search/multiroom/roompicker/BaseMultiRoomPicker;", "onFinishInflate", "onDestroy", "", "maxRooms", "I", "getMaxRooms", "()I", "maxGuest", "getMaxGuest", "Landroid/widget/LinearLayout;", "roomsSelectionContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRoomsSelectionContainer", "()Landroid/widget/LinearLayout;", "roomsSelectionContainer", "Lcom/expedia/android/design/component/UDSButton;", "addRoomLabel$delegate", "getAddRoomLabel", "()Lcom/expedia/android/design/component/UDSButton;", "addRoomLabel", "Lcom/expedia/legacy/search/vm/PackageMultiRoomTravelerWidgetViewModel;", "viewModel", "Lcom/expedia/legacy/search/vm/PackageMultiRoomTravelerWidgetViewModel;", "getViewModel", "()Lcom/expedia/legacy/search/vm/PackageMultiRoomTravelerWidgetViewModel;", "setViewModel", "(Lcom/expedia/legacy/search/vm/PackageMultiRoomTravelerWidgetViewModel;)V", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", "errorSummaryView$delegate", "getErrorSummaryView", "()Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", "errorSummaryView", "Lcom/expedia/legacy/search/view/TravelerPickerInfantSelectionView;", "infantSelectionView$delegate", "getInfantSelectionView", "()Lcom/expedia/legacy/search/view/TravelerPickerInfantSelectionView;", "infantSelectionView", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageMultiRoomTravelerWidget extends BaseMultiRoomTravelerWidget {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(PackageMultiRoomTravelerWidget.class, "roomsSelectionContainer", "getRoomsSelectionContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageMultiRoomTravelerWidget.class, "addRoomLabel", "getAddRoomLabel()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageMultiRoomTravelerWidget.class, "errorSummaryView", "getErrorSummaryView()Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackageMultiRoomTravelerWidget.class, "infantSelectionView", "getInfantSelectionView()Lcom/expedia/legacy/search/view/TravelerPickerInfantSelectionView;", 0))};
    public static final int $stable = 8;

    /* renamed from: addRoomLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty addRoomLabel;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: errorSummaryView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorSummaryView;

    /* renamed from: infantSelectionView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantSelectionView;
    private final int maxGuest;
    private final int maxRooms;

    /* renamed from: roomsSelectionContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomsSelectionContainer;
    public PackageMultiRoomTravelerWidgetViewModel viewModel;

    /* compiled from: PackageMultiRoomTravelerWidget.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget$initializeWidget$14 */
    public static final class C1592914<T> implements InterfaceC88517g {
        public C1592914() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$0(PackageMultiRoomTravelerWidget packageMultiRoomTravelerWidget) {
            packageMultiRoomTravelerWidget.getScrollView().fullScroll(130);
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Boolean bool) {
            if (!bool.booleanValue() || PackageMultiRoomTravelerWidget.this.getViewModel().getIsSelectedTabHC()) {
                if (PackageMultiRoomTravelerWidget.this.getInfantSelectionView().getVisibility() == 0) {
                    PackageMultiRoomTravelerWidget.this.getInfantSelectionView().setVisibility(8);
                }
            } else if (PackageMultiRoomTravelerWidget.this.getInfantSelectionView().getVisibility() == 8) {
                PackageMultiRoomTravelerWidget.this.getInfantSelectionView().setVisibility(0);
                ViewExtensionsKt.setFocusForView(PackageMultiRoomTravelerWidget.this.getInfantSelectionView());
                TravelerPickerInfantSelectionView infantSelectionView = PackageMultiRoomTravelerWidget.this.getInfantSelectionView();
                final PackageMultiRoomTravelerWidget packageMultiRoomTravelerWidget = PackageMultiRoomTravelerWidget.this;
                infantSelectionView.post(new Runnable() { // from class: com.expedia.legacy.search.view.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        PackageMultiRoomTravelerWidget.C1592914.accept$lambda$0(packageMultiRoomTravelerWidget);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageMultiRoomTravelerWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.maxRooms = 6;
        this.maxGuest = 6;
        this.roomsSelectionContainer = KotterKnifeKt.bindView(this, C16389R.id.rooms_selection_container);
        this.addRoomLabel = KotterKnifeKt.bindView(this, C16389R.id.room_add_label);
        this.errorSummaryView = KotterKnifeKt.bindView(this, C16389R.id.error_summary_view);
        this.infantSelectionView = KotterKnifeKt.bindView(this, C16389R.id.infant_seating_preference_view_multi_room);
        this.compositeDisposable = new C83961b();
        View.inflate(context, C16389R.layout.package_multi_room_selection_widget, this);
        getInfantSelectionView().getManager().getInfantInSeatObservable().onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldSaveChanges() {
        TravelerState travellersState = getViewModel().getTravellersState(Intrinsics.m123810e(getInfantSelectionView().getManager().isInfantInLapObservable().m246049e(), Boolean.TRUE));
        boolean totalTravelerLimitExceeded = travellersState.getTotalTravelerLimitExceeded();
        boolean tooManyInLap = travellersState.getTooManyInLap();
        boolean tooManyInSeat = travellersState.getTooManyInSeat();
        TravelerPickerErrorViewModel viewModel = getErrorSummaryView().getViewModel();
        viewModel.getTooManyTravelers().onNext(Boolean.valueOf(totalTravelerLimitExceeded));
        boolean z14 = (totalTravelerLimitExceeded || tooManyInLap || tooManyInSeat) ? false : true;
        if (getViewModel().getIsSelectedTabHC()) {
            return !totalTravelerLimitExceeded;
        }
        viewModel.getTooManyInfantsInLap().onNext(Boolean.valueOf(tooManyInLap));
        viewModel.getTooManyInfantsInSeat().onNext(Boolean.valueOf(tooManyInSeat));
        return z14;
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
        View viewInflate = LayoutInflater.from(getContext()).inflate(C16389R.layout.new_package_multi_room_picker, (ViewGroup) getRoomsSelectionContainer(), false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.legacy.search.view.NewPackageMultiRoomPicker");
        NewPackageMultiRoomPicker newPackageMultiRoomPicker = (NewPackageMultiRoomPicker) viewInflate;
        newPackageMultiRoomPicker.initDependencies(getViewModel().getPackagesSearchTracking());
        return newPackageMultiRoomPicker;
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

    @NotNull
    public final NewTravelerPickerErrorView getErrorSummaryView() {
        return (NewTravelerPickerErrorView) this.errorSummaryView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TravelerPickerInfantSelectionView getInfantSelectionView() {
        return (TravelerPickerInfantSelectionView) this.infantSelectionView.getValue(this, $$delegatedProperties[3]);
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
        getErrorSummaryView().getViewModel().getShowErrorSummary().map(new InterfaceC88525o() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(Pair<String, String> errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return Boolean.valueOf(Strings.isEmpty(errorMessage.m122970e()));
            }
        }).doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.2
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackageMultiRoomTravelerWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean enable) {
                Intrinsics.checkNotNullParameter(enable, "enable");
                PackageMultiRoomTravelerWidget.this.getDoneButton().setEnabled(enable.booleanValue());
            }
        });
        getViewModel().getTravelerAndRoomsCount().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.4
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackageMultiRoomTravelerWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, Integer> pair) {
                TravelerState travellersState = PackageMultiRoomTravelerWidget.this.getViewModel().getTravellersState(Intrinsics.m123810e(PackageMultiRoomTravelerWidget.this.getInfantSelectionView().getManager().isInfantInLapObservable().m246049e(), Boolean.TRUE));
                boolean totalTravelerLimitExceeded = travellersState.getTotalTravelerLimitExceeded();
                boolean tooManyInLap = travellersState.getTooManyInLap();
                boolean tooManyInSeat = travellersState.getTooManyInSeat();
                boolean childAgeInValid = travellersState.getChildAgeInValid();
                TravelerPickerErrorViewModel viewModel = PackageMultiRoomTravelerWidget.this.getErrorSummaryView().getViewModel();
                if (!totalTravelerLimitExceeded) {
                    viewModel.getTooManyTravelers().onNext(Boolean.valueOf(totalTravelerLimitExceeded));
                }
                if (!PackageMultiRoomTravelerWidget.this.getViewModel().getIsSelectedTabHC()) {
                    if (!tooManyInLap) {
                        viewModel.getTooManyInfantsInLap().onNext(Boolean.valueOf(tooManyInLap));
                    }
                    if (!tooManyInSeat) {
                        viewModel.getTooManyInfantsInSeat().onNext(Boolean.valueOf(tooManyInSeat));
                    }
                }
                if (!childAgeInValid) {
                    viewModel.getInvalidChildAges().onNext(Boolean.valueOf(childAgeInValid));
                }
                if (PackageMultiRoomTravelerWidget.this.getDoneButton().isEnabled()) {
                    return;
                }
                PackageMultiRoomTravelerWidget.this.shouldSaveChanges();
                PackageMultiRoomTravelerWidget.this.areChildAgesValid();
            }
        });
        getViewModel().getTravelersCounts().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.6
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackageMultiRoomTravelerWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.7
            @Override // zs3.InterfaceC88517g
            public final void accept(TravelerCounts travelerCounts) {
                PackageMultiRoomTravelerWidget.this.getInfantSelectionView().getManager().getTravelersCounts().onNext(travelerCounts);
            }
        });
        getValidateTravelerObserver().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.8
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackageMultiRoomTravelerWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.9
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (PackageMultiRoomTravelerWidget.this.shouldSaveChanges() && PackageMultiRoomTravelerWidget.this.areChildAgesValid()) {
                    PackageMultiRoomTravelerWidget.this.getShouldSaveChangesWhenClosingWidget().onNext(Boolean.TRUE);
                } else {
                    PackageMultiRoomTravelerWidget.this.getScrollView().fullScroll(33);
                }
            }
        });
        getInfantSelectionView().getManager().isInfantInLapObservable().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.10
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackageMultiRoomTravelerWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.11
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (PackageMultiRoomTravelerWidget.this.getDoneButton().isEnabled() || bool.booleanValue()) {
                    return;
                }
                PackageMultiRoomTravelerWidget.this.shouldSaveChanges();
            }
        });
        getShouldSaveChangesWhenClosingWidget().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.12
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackageMultiRoomTravelerWidget.this.getCompositeDisposable().mo25118a(it);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget.initializeWidget.13
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    PackageMultiRoomTravelerWidget.this.getViewModel().setOldInfantPreferenceInLap(Intrinsics.m123810e(PackageMultiRoomTravelerWidget.this.getInfantSelectionView().getManager().isInfantInLapObservable().m246049e(), Boolean.TRUE));
                } else {
                    PackageMultiRoomTravelerWidget.this.getInfantSelectionView().getManager().getInfantInSeatObservable().onNext(Boolean.valueOf(!PackageMultiRoomTravelerWidget.this.getViewModel().getOldInfantPreferenceInLap()));
                }
            }
        });
        getInfantSelectionView().getManager().getInfantPreferenceSeatingObservable().subscribe(new C1592914());
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    public void omnitureTrackingRoomAdd() {
        getViewModel().getPackagesSearchTracking().trackRoomAddOrRemove(true);
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        addView(C10637Ui.setUpStatusBar(getContext(), getToolbar(), null));
    }

    public void setViewModel(@NotNull PackageMultiRoomTravelerWidgetViewModel packageMultiRoomTravelerWidgetViewModel) {
        Intrinsics.checkNotNullParameter(packageMultiRoomTravelerWidgetViewModel, "<set-?>");
        this.viewModel = packageMultiRoomTravelerWidgetViewModel;
    }

    @Override // com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidget
    @NotNull
    public PackageMultiRoomTravelerWidgetViewModel getViewModel() {
        PackageMultiRoomTravelerWidgetViewModel packageMultiRoomTravelerWidgetViewModel = this.viewModel;
        if (packageMultiRoomTravelerWidgetViewModel != null) {
            return packageMultiRoomTravelerWidgetViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }
}
