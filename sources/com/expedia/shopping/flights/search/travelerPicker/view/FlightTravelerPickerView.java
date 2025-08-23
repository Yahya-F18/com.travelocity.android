package com.expedia.shopping.flights.search.travelerPicker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerView;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.shared.TravelerCountSelector;
import com.expedia.shopping.flights.search.travelerPicker.p145vm.FlightTravelerPickerViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import zs3.InterfaceC88517g;

/* compiled from: FlightTravelerPickerView.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR+\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/travelerPicker/view/FlightTravelerPickerView;", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/BaseTravelerPickerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getViewModel", "Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;", "adultCountSelector", "Lcom/expedia/bookings/widget/shared/TravelerCountSelector;", "getAdultCountSelector", "()Lcom/expedia/bookings/widget/shared/TravelerCountSelector;", "adultCountSelector$delegate", "Lkotlin/properties/ReadOnlyProperty;", "childCountSelector", "getChildCountSelector", "childCountSelector$delegate", "youthCountSelector", "getYouthCountSelector", "youthCountSelector$delegate", "infantCountSelector", "getInfantCountSelector", "infantCountSelector$delegate", "<set-?>", "viewmodel", "getViewmodel", "()Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;", "setViewmodel", "(Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;)V", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlightTravelerPickerView extends BaseTravelerPickerView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerView.class, "adultCountSelector", "getAdultCountSelector()Lcom/expedia/bookings/widget/shared/TravelerCountSelector;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerView.class, "childCountSelector", "getChildCountSelector()Lcom/expedia/bookings/widget/shared/TravelerCountSelector;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerView.class, "youthCountSelector", "getYouthCountSelector()Lcom/expedia/bookings/widget/shared/TravelerCountSelector;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerView.class, "infantCountSelector", "getInfantCountSelector()Lcom/expedia/bookings/widget/shared/TravelerCountSelector;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(FlightTravelerPickerView.class, "viewmodel", "getViewmodel()Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: adultCountSelector$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty adultCountSelector;

    /* renamed from: childCountSelector$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty childCountSelector;

    /* renamed from: infantCountSelector$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantCountSelector;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* renamed from: youthCountSelector$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty youthCountSelector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightTravelerPickerView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.adultCountSelector = KotterKnifeKt.bindView(this, C9869R.id.adult_count_selector);
        this.childCountSelector = KotterKnifeKt.bindView(this, C9869R.id.child_count_selector);
        this.youthCountSelector = KotterKnifeKt.bindView(this, C9869R.id.youth_count_selector);
        this.infantCountSelector = KotterKnifeKt.bindView(this, C9869R.id.infant_count_selector);
        this.viewmodel = new NotNullObservableProperty<FlightTravelerPickerViewModel>() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(FlightTravelerPickerViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                FlightTravelerPickerViewModel flightTravelerPickerViewModel = newValue;
                this.this$0.getAdultCountSelector().getMinusClickedSubject().subscribe(flightTravelerPickerViewModel.getDecrementAdultsObserver());
                this.this$0.getAdultCountSelector().getPlusClickedSubject().subscribe(flightTravelerPickerViewModel.getIncrementAdultsObserver());
                this.this$0.getChildCountSelector().getMinusClickedSubject().subscribe(flightTravelerPickerViewModel.getDecrementChildrenObserver());
                this.this$0.getChildCountSelector().getPlusClickedSubject().subscribe(flightTravelerPickerViewModel.getIncrementChildrenObserver());
                this.this$0.getYouthCountSelector().getMinusClickedSubject().subscribe(flightTravelerPickerViewModel.getDecrementYouthObserver());
                this.this$0.getYouthCountSelector().getPlusClickedSubject().subscribe(flightTravelerPickerViewModel.getIncrementYouthObserver());
                this.this$0.getInfantCountSelector().getMinusClickedSubject().subscribe(flightTravelerPickerViewModel.getDecrementInfantObserver());
                this.this$0.getInfantCountSelector().getPlusClickedSubject().subscribe(flightTravelerPickerViewModel.getIncrementInfantObserver());
                ObservableViewExtensionsKt.subscribeText(flightTravelerPickerViewModel.getAdultTextObservable(), this.this$0.getAdultCountSelector().getTravelerText());
                ObservableViewExtensionsKt.subscribeText(flightTravelerPickerViewModel.getChildTextObservable(), this.this$0.getChildCountSelector().getTravelerText());
                ObservableViewExtensionsKt.subscribeText(flightTravelerPickerViewModel.getYouthTextObservable(), this.this$0.getYouthCountSelector().getTravelerText());
                ObservableViewExtensionsKt.subscribeText(flightTravelerPickerViewModel.getInfantTextObservable(), this.this$0.getInfantCountSelector().getTravelerText());
                C78331a<Boolean> enableAdultIncrementStream = flightTravelerPickerViewModel.getEnableAdultIncrementStream();
                final FlightTravelerPickerView flightTravelerPickerView = this.this$0;
                enableAdultIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        TravelerCountSelector adultCountSelector = flightTravelerPickerView.getAdultCountSelector();
                        Intrinsics.m123812g(bool);
                        adultCountSelector.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableAdultDecrementStream = flightTravelerPickerViewModel.getEnableAdultDecrementStream();
                final FlightTravelerPickerView flightTravelerPickerView2 = this.this$0;
                enableAdultDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        TravelerCountSelector adultCountSelector = flightTravelerPickerView2.getAdultCountSelector();
                        Intrinsics.m123812g(bool);
                        adultCountSelector.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableChildIncrementStream = flightTravelerPickerViewModel.getEnableChildIncrementStream();
                final FlightTravelerPickerView flightTravelerPickerView3 = this.this$0;
                enableChildIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        TravelerCountSelector childCountSelector = flightTravelerPickerView3.getChildCountSelector();
                        Intrinsics.m123812g(bool);
                        childCountSelector.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableChildDecrementStream = flightTravelerPickerViewModel.getEnableChildDecrementStream();
                final FlightTravelerPickerView flightTravelerPickerView4 = this.this$0;
                enableChildDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        TravelerCountSelector childCountSelector = flightTravelerPickerView4.getChildCountSelector();
                        Intrinsics.m123812g(bool);
                        childCountSelector.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableYouthIncrementStream = flightTravelerPickerViewModel.getEnableYouthIncrementStream();
                final FlightTravelerPickerView flightTravelerPickerView5 = this.this$0;
                enableYouthIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        TravelerCountSelector youthCountSelector = flightTravelerPickerView5.getYouthCountSelector();
                        Intrinsics.m123812g(bool);
                        youthCountSelector.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableYouthDecrementStream = flightTravelerPickerViewModel.getEnableYouthDecrementStream();
                final FlightTravelerPickerView flightTravelerPickerView6 = this.this$0;
                enableYouthDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        TravelerCountSelector youthCountSelector = flightTravelerPickerView6.getYouthCountSelector();
                        Intrinsics.m123812g(bool);
                        youthCountSelector.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableInfantIncrementStream = flightTravelerPickerViewModel.getEnableInfantIncrementStream();
                final FlightTravelerPickerView flightTravelerPickerView7 = this.this$0;
                enableInfantIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        TravelerCountSelector infantCountSelector = flightTravelerPickerView7.getInfantCountSelector();
                        Intrinsics.m123812g(bool);
                        infantCountSelector.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableInfantDecrementStream = flightTravelerPickerViewModel.getEnableInfantDecrementStream();
                final FlightTravelerPickerView flightTravelerPickerView8 = this.this$0;
                enableInfantDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        TravelerCountSelector infantCountSelector = flightTravelerPickerView8.getInfantCountSelector();
                        Intrinsics.m123812g(bool);
                        infantCountSelector.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Unit> adultTravelerCountChangeObservable = flightTravelerPickerViewModel.getAdultTravelerCountChangeObservable();
                final FlightTravelerPickerView flightTravelerPickerView9 = this.this$0;
                adultTravelerCountChangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        flightTravelerPickerView9.getAdultCountSelector().getTravelerPlus().announceForAccessibility(flightTravelerPickerView9.getAdultCountSelector().getTravelerText().getText());
                    }
                });
                C78331a<Unit> youthTravelerCountChangeObservable = flightTravelerPickerViewModel.getYouthTravelerCountChangeObservable();
                final FlightTravelerPickerView flightTravelerPickerView10 = this.this$0;
                youthTravelerCountChangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        flightTravelerPickerView10.getYouthCountSelector().getTravelerPlus().announceForAccessibility(flightTravelerPickerView10.getYouthCountSelector().getTravelerText().getText());
                    }
                });
                C78331a<Unit> childTravelerCountChangeObservable = flightTravelerPickerViewModel.getChildTravelerCountChangeObservable();
                final FlightTravelerPickerView flightTravelerPickerView11 = this.this$0;
                childTravelerCountChangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        flightTravelerPickerView11.getChildCountSelector().getTravelerPlus().announceForAccessibility(flightTravelerPickerView11.getChildCountSelector().getTravelerText().getText());
                    }
                });
                C78331a<Unit> infantTravelerCountChangeObservable = flightTravelerPickerViewModel.getInfantTravelerCountChangeObservable();
                final FlightTravelerPickerView flightTravelerPickerView12 = this.this$0;
                infantTravelerCountChangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerView$viewmodel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        flightTravelerPickerView12.getInfantCountSelector().getTravelerPlus().announceForAccessibility(flightTravelerPickerView12.getInfantCountSelector().getTravelerText().getText());
                    }
                });
            }
        };
        View.inflate(context, C9869R.layout.widget_flight_traveler_picker, this);
    }

    @NotNull
    public final TravelerCountSelector getAdultCountSelector() {
        return (TravelerCountSelector) this.adultCountSelector.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TravelerCountSelector getChildCountSelector() {
        return (TravelerCountSelector) this.childCountSelector.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TravelerCountSelector getInfantCountSelector() {
        return (TravelerCountSelector) this.infantCountSelector.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final FlightTravelerPickerViewModel getViewmodel() {
        return (FlightTravelerPickerViewModel) this.viewmodel.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TravelerCountSelector getYouthCountSelector() {
        return (TravelerCountSelector) this.youthCountSelector.getValue(this, $$delegatedProperties[2]);
    }

    public final void setViewmodel(@NotNull FlightTravelerPickerViewModel flightTravelerPickerViewModel) {
        Intrinsics.checkNotNullParameter(flightTravelerPickerViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[4], flightTravelerPickerViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerView
    @NotNull
    public FlightTravelerPickerViewModel getViewModel() {
        return getViewmodel();
    }
}
