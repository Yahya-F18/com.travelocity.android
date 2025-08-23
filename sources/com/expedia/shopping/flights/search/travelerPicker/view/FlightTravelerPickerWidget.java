package com.expedia.shopping.flights.search.travelerPicker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSStepInput;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.data.TravelerState;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.Strings;
import com.expedia.legacy.search.p123vm.TravelerInfantSelectionManager;
import com.expedia.legacy.search.view.TravelerPickerInfantSelectionView;
import com.expedia.shopping.flights.search.travelerPicker.p145vm.FlightTravelerPickerViewModel;
import com.expedia.util.NotNullObservableProperty;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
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
import vt3.C78332b;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: FlightTravelerPickerWidget.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0014\u001a\u0004\b)\u0010*R\u001b\u0010.\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0014\u001a\u0004\b-\u0010*R\u001b\u00101\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0014\u001a\u0004\b0\u0010*R\u001b\u00104\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u0014\u001a\u0004\b3\u0010*R%\u00108\u001a\u0010\u0012\f\u0012\n 7*\u0004\u0018\u00010606058\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R+\u0010D\u001a\u00020<2\u0006\u0010=\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006E"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/travelerPicker/view/FlightTravelerPickerWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "areTravellersValid", "()Z", "requestInitialFocus", "", "setupWidgets", "(Z)V", "", "ANIMATION_DURATION", "J", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Lcom/expedia/android/design/component/UDSButton;", "doneButton$delegate", "getDoneButton", "()Lcom/expedia/android/design/component/UDSButton;", "doneButton", "Lcom/expedia/legacy/search/view/TravelerPickerInfantSelectionView;", "infantSelectionView$delegate", "getInfantSelectionView", "()Lcom/expedia/legacy/search/view/TravelerPickerInfantSelectionView;", "infantSelectionView", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", "errorView$delegate", "getErrorView", "()Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", "errorView", "Lcom/expedia/android/design/component/UDSStepInput;", "adultStepInput$delegate", "getAdultStepInput", "()Lcom/expedia/android/design/component/UDSStepInput;", "adultStepInput", "youthStepInput$delegate", "getYouthStepInput", "youthStepInput", "childStepInput$delegate", "getChildStepInput", "childStepInput", "infantStepInput$delegate", "getInfantStepInput", "infantStepInput", "Lvt3/a;", "Lcom/expedia/bookings/data/TravelerParams;", "kotlin.jvm.PlatformType", "travelersSubject", "Lvt3/a;", "getTravelersSubject", "()Lvt3/a;", "Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;", "setViewModel", "(Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;)V", "viewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlightTravelerPickerWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerWidget.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerWidget.class, "doneButton", "getDoneButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerWidget.class, "infantSelectionView", "getInfantSelectionView()Lcom/expedia/legacy/search/view/TravelerPickerInfantSelectionView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerWidget.class, "errorView", "getErrorView()Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerWidget.class, "adultStepInput", "getAdultStepInput()Lcom/expedia/android/design/component/UDSStepInput;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerWidget.class, "youthStepInput", "getYouthStepInput()Lcom/expedia/android/design/component/UDSStepInput;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerWidget.class, "childStepInput", "getChildStepInput()Lcom/expedia/android/design/component/UDSStepInput;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightTravelerPickerWidget.class, "infantStepInput", "getInfantStepInput()Lcom/expedia/android/design/component/UDSStepInput;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(FlightTravelerPickerWidget.class, "viewModel", "getViewModel()Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;", 0))};
    public static final int $stable = 8;
    private final long ANIMATION_DURATION;

    /* renamed from: adultStepInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty adultStepInput;

    /* renamed from: childStepInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty childStepInput;

    /* renamed from: doneButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty doneButton;

    /* renamed from: errorView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorView;

    /* renamed from: infantSelectionView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantSelectionView;

    /* renamed from: infantStepInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantStepInput;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    @NotNull
    private final C78331a<TravelerParams> travelersSubject;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* renamed from: youthStepInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty youthStepInput;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightTravelerPickerWidget(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.ANIMATION_DURATION = 250L;
        this.toolbar = KotterKnifeKt.bindView(this, C9869R.id.toolbar);
        this.doneButton = KotterKnifeKt.bindView(this, C9869R.id.done_button);
        this.infantSelectionView = KotterKnifeKt.bindView(this, C9869R.id.infant_seating_preference);
        this.errorView = KotterKnifeKt.bindView(this, C9869R.id.error_summary_view);
        this.adultStepInput = KotterKnifeKt.bindView(this, C9869R.id.adult_step_input);
        this.youthStepInput = KotterKnifeKt.bindView(this, C9869R.id.youth_step_input);
        this.childStepInput = KotterKnifeKt.bindView(this, C9869R.id.child_step_input);
        this.infantStepInput = KotterKnifeKt.bindView(this, C9869R.id.infant_step_input);
        C78331a<TravelerParams> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.travelersSubject = c78331aM246046c;
        this.viewModel = new NotNullObservableProperty<FlightTravelerPickerViewModel>() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(FlightTravelerPickerViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                this.this$0.getErrorView().setViewModel(this.this$0.getViewModel().getErrorSummaryViewModel());
                AbstractC80849q<R> map = this.this$0.getErrorView().getViewModel().getShowErrorSummary().map(new InterfaceC88525o() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88525o
                    public final Boolean apply(Pair<String, String> errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        return Boolean.valueOf(Strings.isEmpty(errorMessage.m122970e()));
                    }
                });
                final FlightTravelerPickerWidget flightTravelerPickerWidget = this.this$0;
                map.subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean enable) {
                        Intrinsics.checkNotNullParameter(enable, "enable");
                        flightTravelerPickerWidget.getDoneButton().setEnabled(enable.booleanValue());
                    }
                });
                UDSStepInput adultStepInput = this.this$0.getAdultStepInput();
                final FlightTravelerPickerWidget flightTravelerPickerWidget2 = this.this$0;
                adultStepInput.setDecrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget2.getViewModel().getDecrementAdultsObserver().onNext(Unit.f159932a);
                    }
                });
                UDSStepInput adultStepInput2 = this.this$0.getAdultStepInput();
                final FlightTravelerPickerWidget flightTravelerPickerWidget3 = this.this$0;
                adultStepInput2.setIncrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget3.getViewModel().getIncrementAdultsObserver().onNext(Unit.f159932a);
                    }
                });
                UDSStepInput youthStepInput = this.this$0.getYouthStepInput();
                final FlightTravelerPickerWidget flightTravelerPickerWidget4 = this.this$0;
                youthStepInput.setDecrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget4.getViewModel().getDecrementYouthObserver().onNext(Unit.f159932a);
                    }
                });
                UDSStepInput youthStepInput2 = this.this$0.getYouthStepInput();
                final FlightTravelerPickerWidget flightTravelerPickerWidget5 = this.this$0;
                youthStepInput2.setIncrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget5.getViewModel().getIncrementYouthObserver().onNext(Unit.f159932a);
                    }
                });
                UDSStepInput childStepInput = this.this$0.getChildStepInput();
                final FlightTravelerPickerWidget flightTravelerPickerWidget6 = this.this$0;
                childStepInput.setDecrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$7
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget6.getViewModel().getDecrementChildrenObserver().onNext(Unit.f159932a);
                    }
                });
                UDSStepInput childStepInput2 = this.this$0.getChildStepInput();
                final FlightTravelerPickerWidget flightTravelerPickerWidget7 = this.this$0;
                childStepInput2.setIncrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget7.getViewModel().getIncrementChildrenObserver().onNext(Unit.f159932a);
                    }
                });
                UDSStepInput infantStepInput = this.this$0.getInfantStepInput();
                final FlightTravelerPickerWidget flightTravelerPickerWidget8 = this.this$0;
                infantStepInput.setDecrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget8.getViewModel().getDecrementInfantObserver().onNext(Unit.f159932a);
                    }
                });
                UDSStepInput infantStepInput2 = this.this$0.getInfantStepInput();
                final FlightTravelerPickerWidget flightTravelerPickerWidget9 = this.this$0;
                infantStepInput2.setIncrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget9.getViewModel().getIncrementInfantObserver().onNext(Unit.f159932a);
                    }
                });
                C78331a<Integer> adultCountObservable = this.this$0.getViewModel().getAdultCountObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget10 = this.this$0;
                adultCountObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        flightTravelerPickerWidget10.getAdultStepInput().setStepValue(num.intValue());
                    }
                });
                C78331a<Integer> childCountObservable = this.this$0.getViewModel().getChildCountObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget11 = this.this$0;
                childCountObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        flightTravelerPickerWidget11.getChildStepInput().setStepValue(num.intValue());
                    }
                });
                C78331a<Integer> youthCountObservable = this.this$0.getViewModel().getYouthCountObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget12 = this.this$0;
                youthCountObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$13
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        flightTravelerPickerWidget12.getYouthStepInput().setStepValue(num.intValue());
                    }
                });
                C78331a<Integer> infantCountObservable = this.this$0.getViewModel().getInfantCountObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget13 = this.this$0;
                infantCountObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$14
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        flightTravelerPickerWidget13.getInfantStepInput().setStepValue(num.intValue());
                    }
                });
                C78331a<Boolean> enableAdultIncrementStream = this.this$0.getViewModel().getEnableAdultIncrementStream();
                final FlightTravelerPickerWidget flightTravelerPickerWidget14 = this.this$0;
                enableAdultIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$15
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput adultStepInput3 = flightTravelerPickerWidget14.getAdultStepInput();
                        Intrinsics.m123812g(bool);
                        adultStepInput3.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableAdultDecrementStream = this.this$0.getViewModel().getEnableAdultDecrementStream();
                final FlightTravelerPickerWidget flightTravelerPickerWidget15 = this.this$0;
                enableAdultDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$16
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput adultStepInput3 = flightTravelerPickerWidget15.getAdultStepInput();
                        Intrinsics.m123812g(bool);
                        adultStepInput3.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableChildIncrementStream = this.this$0.getViewModel().getEnableChildIncrementStream();
                final FlightTravelerPickerWidget flightTravelerPickerWidget16 = this.this$0;
                enableChildIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$17
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput childStepInput3 = flightTravelerPickerWidget16.getChildStepInput();
                        Intrinsics.m123812g(bool);
                        childStepInput3.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableChildDecrementStream = this.this$0.getViewModel().getEnableChildDecrementStream();
                final FlightTravelerPickerWidget flightTravelerPickerWidget17 = this.this$0;
                enableChildDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$18
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput childStepInput3 = flightTravelerPickerWidget17.getChildStepInput();
                        Intrinsics.m123812g(bool);
                        childStepInput3.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableYouthIncrementStream = this.this$0.getViewModel().getEnableYouthIncrementStream();
                final FlightTravelerPickerWidget flightTravelerPickerWidget18 = this.this$0;
                enableYouthIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$19
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput youthStepInput3 = flightTravelerPickerWidget18.getYouthStepInput();
                        Intrinsics.m123812g(bool);
                        youthStepInput3.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableYouthDecrementStream = this.this$0.getViewModel().getEnableYouthDecrementStream();
                final FlightTravelerPickerWidget flightTravelerPickerWidget19 = this.this$0;
                enableYouthDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$20
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput youthStepInput3 = flightTravelerPickerWidget19.getYouthStepInput();
                        Intrinsics.m123812g(bool);
                        youthStepInput3.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableInfantIncrementStream = this.this$0.getViewModel().getEnableInfantIncrementStream();
                final FlightTravelerPickerWidget flightTravelerPickerWidget20 = this.this$0;
                enableInfantIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$21
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput infantStepInput3 = flightTravelerPickerWidget20.getInfantStepInput();
                        Intrinsics.m123812g(bool);
                        infantStepInput3.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableInfantDecrementStream = this.this$0.getViewModel().getEnableInfantDecrementStream();
                final FlightTravelerPickerWidget flightTravelerPickerWidget21 = this.this$0;
                enableInfantDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$22
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput infantStepInput3 = flightTravelerPickerWidget21.getInfantStepInput();
                        Intrinsics.m123812g(bool);
                        infantStepInput3.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Unit> adultTravelerCountChangeObservable = this.this$0.getViewModel().getAdultTravelerCountChangeObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget22 = this.this$0;
                final Context context2 = context;
                adultTravelerCountChangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$23
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        flightTravelerPickerWidget22.getAdultStepInput().announceForAccessibility(context2.getResources().getQuantityString(C10001R.plurals.number_of_adults, flightTravelerPickerWidget22.getAdultStepInput().getStepValue(), Integer.valueOf(flightTravelerPickerWidget22.getAdultStepInput().getStepValue())));
                    }
                });
                C78331a<Unit> youthTravelerCountChangeObservable = this.this$0.getViewModel().getYouthTravelerCountChangeObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget23 = this.this$0;
                final Context context3 = context;
                youthTravelerCountChangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$24
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        flightTravelerPickerWidget23.getYouthStepInput().announceForAccessibility(context3.getResources().getQuantityString(C10001R.plurals.number_of_youth, flightTravelerPickerWidget23.getYouthStepInput().getStepValue(), Integer.valueOf(flightTravelerPickerWidget23.getYouthStepInput().getStepValue())));
                    }
                });
                C78331a<Unit> childTravelerCountChangeObservable = this.this$0.getViewModel().getChildTravelerCountChangeObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget24 = this.this$0;
                final Context context4 = context;
                childTravelerCountChangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$25
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        flightTravelerPickerWidget24.getChildStepInput().announceForAccessibility(context4.getResources().getQuantityString(C10001R.plurals.number_of_children, flightTravelerPickerWidget24.getChildStepInput().getStepValue(), Integer.valueOf(flightTravelerPickerWidget24.getChildStepInput().getStepValue())));
                    }
                });
                C78331a<Unit> infantTravelerCountChangeObservable = this.this$0.getViewModel().getInfantTravelerCountChangeObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget25 = this.this$0;
                final Context context5 = context;
                infantTravelerCountChangeObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$26
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        flightTravelerPickerWidget25.getInfantStepInput().announceForAccessibility(context5.getResources().getQuantityString(C10001R.plurals.number_of_infant, flightTravelerPickerWidget25.getInfantStepInput().getStepValue(), Integer.valueOf(flightTravelerPickerWidget25.getInfantStepInput().getStepValue())));
                    }
                });
                TravelerInfantSelectionManager manager = this.this$0.getInfantSelectionView().getManager();
                this.this$0.getViewModel().getTravelersCounts().subscribe(manager.getTravelersCounts());
                this.this$0.getViewModel().getMoreThanOneInfantObservable().subscribe(manager.getInfantInSeatObservable());
                C78331a<Boolean> infantPreferenceSeatingObservable = manager.getInfantPreferenceSeatingObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget26 = this.this$0;
                infantPreferenceSeatingObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$27
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (!bool.booleanValue()) {
                            if (flightTravelerPickerWidget26.getInfantSelectionView().getVisibility() == 0) {
                                flightTravelerPickerWidget26.getInfantSelectionView().setVisibility(8);
                            }
                        } else if (flightTravelerPickerWidget26.getInfantSelectionView().getVisibility() == 8) {
                            flightTravelerPickerWidget26.getInfantSelectionView().setVisibility(0);
                            ViewExtensionsKt.setFocusForView(flightTravelerPickerWidget26.getInfantSelectionView());
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(flightTravelerPickerWidget26.ANIMATION_DURATION);
                            flightTravelerPickerWidget26.getInfantSelectionView().startAnimation(alphaAnimation);
                        }
                    }
                });
                C78331a<TravelerParams> travelerParamsObservable = this.this$0.getViewModel().getTravelerParamsObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget27 = this.this$0;
                travelerParamsObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$28
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TravelerParams travelerParams) {
                        TravelerState travellersState = flightTravelerPickerWidget27.getViewModel().getTravellersState(Intrinsics.m123810e(flightTravelerPickerWidget27.getInfantSelectionView().getManager().isInfantInLapObservable().m246049e(), Boolean.TRUE));
                        boolean totalTravelerLimitExceeded = travellersState.getTotalTravelerLimitExceeded();
                        boolean tooManyInLap = travellersState.getTooManyInLap();
                        boolean tooManyInSeat = travellersState.getTooManyInSeat();
                        boolean tooManyUnder18travelers = travellersState.getTooManyUnder18travelers();
                        if (!tooManyUnder18travelers) {
                            flightTravelerPickerWidget27.getErrorView().getViewModel().getTooManyUnder18Travelers().onNext(Boolean.valueOf(tooManyUnder18travelers));
                        }
                        if (!totalTravelerLimitExceeded) {
                            flightTravelerPickerWidget27.getErrorView().getViewModel().getTooManyTravelers().onNext(Boolean.valueOf(totalTravelerLimitExceeded));
                        }
                        if (!tooManyInLap) {
                            flightTravelerPickerWidget27.getErrorView().getViewModel().getTooManyInfantsInLap().onNext(Boolean.valueOf(tooManyInLap));
                        }
                        if (!tooManyInSeat) {
                            flightTravelerPickerWidget27.getErrorView().getViewModel().getTooManyInfantsInSeat().onNext(Boolean.valueOf(tooManyInSeat));
                        }
                        if (flightTravelerPickerWidget27.getDoneButton().isEnabled()) {
                            return;
                        }
                        flightTravelerPickerWidget27.areTravellersValid();
                    }
                });
                C78331a<Boolean> c78331aIsInfantInLapObservable = manager.isInfantInLapObservable();
                final FlightTravelerPickerWidget flightTravelerPickerWidget28 = this.this$0;
                c78331aIsInfantInLapObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$29
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (flightTravelerPickerWidget28.getDoneButton().isEnabled() || bool.booleanValue()) {
                            return;
                        }
                        flightTravelerPickerWidget28.areTravellersValid();
                    }
                });
                C78332b<Boolean> validateTravelerObserver = this.this$0.getViewModel().getValidateTravelerObserver();
                final FlightTravelerPickerWidget flightTravelerPickerWidget29 = this.this$0;
                validateTravelerObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$30
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (flightTravelerPickerWidget29.areTravellersValid()) {
                            flightTravelerPickerWidget29.getViewModel().updateIsTravelerChanged();
                            flightTravelerPickerWidget29.getViewModel().getDoneButtonClicked().onNext(Boolean.TRUE);
                        }
                    }
                });
                C78332b<Boolean> doneButtonClicked = this.this$0.getViewModel().getDoneButtonClicked();
                final FlightTravelerPickerWidget flightTravelerPickerWidget30 = this.this$0;
                doneButtonClicked.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$31
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        if (!bool.booleanValue()) {
                            flightTravelerPickerWidget30.setupWidgets(false);
                            return;
                        }
                        flightTravelerPickerWidget30.getViewModel().setOldInfantPreferenceInLap(Intrinsics.m123810e(flightTravelerPickerWidget30.getInfantSelectionView().getManager().isInfantInLapObservable().m246049e(), Boolean.TRUE));
                        C78331a<TravelerParams> previousTravelerParamsObservable = flightTravelerPickerWidget30.getViewModel().getPreviousTravelerParamsObservable();
                        TravelerParams travelerParamsM246049e = flightTravelerPickerWidget30.getViewModel().getTravelerParamsObservable().m246049e();
                        Intrinsics.m123812g(travelerParamsM246049e);
                        previousTravelerParamsObservable.onNext(travelerParamsM246049e);
                    }
                });
                UDSButton doneButton = this.this$0.getDoneButton();
                final FlightTravelerPickerWidget flightTravelerPickerWidget31 = this.this$0;
                doneButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$32
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget31.getViewModel().getValidateTravelerObserver().onNext(Boolean.TRUE);
                    }
                });
                UDSToolbar toolbar = this.this$0.getToolbar();
                final FlightTravelerPickerWidget flightTravelerPickerWidget32 = this.this$0;
                toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.travelerPicker.view.FlightTravelerPickerWidget$viewModel$2$33
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        flightTravelerPickerWidget32.getViewModel().getDoneButtonClicked().onNext(Boolean.FALSE);
                    }
                });
                this.this$0.getViewModel().getTravelerParamsObservable().subscribe(this.this$0.getTravelersSubject());
            }
        };
        View.inflate(context, C9869R.layout.new_flight_traveler_picker_widget, this);
        getToolbar().setToolbarTitle(context.getString(C10001R.string.travelers));
        getDoneButton().setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean areTravellersValid() {
        TravelerState travellersState = getViewModel().getTravellersState(Intrinsics.m123810e(getInfantSelectionView().getManager().isInfantInLapObservable().m246049e(), Boolean.TRUE));
        boolean totalTravelerLimitExceeded = travellersState.getTotalTravelerLimitExceeded();
        boolean tooManyInLap = travellersState.getTooManyInLap();
        boolean tooManyInSeat = travellersState.getTooManyInSeat();
        boolean tooManyUnder18travelers = travellersState.getTooManyUnder18travelers();
        getErrorView().getViewModel().getTooManyTravelers().onNext(Boolean.valueOf(totalTravelerLimitExceeded));
        getErrorView().getViewModel().getTooManyUnder18Travelers().onNext(Boolean.valueOf(tooManyUnder18travelers));
        getErrorView().getViewModel().getTooManyInfantsInLap().onNext(Boolean.valueOf(tooManyInLap));
        getErrorView().getViewModel().getTooManyInfantsInSeat().onNext(Boolean.valueOf(tooManyInSeat));
        return (totalTravelerLimitExceeded || tooManyInLap || tooManyInSeat || tooManyUnder18travelers) ? false : true;
    }

    public static /* synthetic */ void setupWidgets$default(FlightTravelerPickerWidget flightTravelerPickerWidget, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        flightTravelerPickerWidget.setupWidgets(z14);
    }

    @NotNull
    public final UDSStepInput getAdultStepInput() {
        return (UDSStepInput) this.adultStepInput.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final UDSStepInput getChildStepInput() {
        return (UDSStepInput) this.childStepInput.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final UDSButton getDoneButton() {
        return (UDSButton) this.doneButton.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final NewTravelerPickerErrorView getErrorView() {
        return (NewTravelerPickerErrorView) this.errorView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TravelerPickerInfantSelectionView getInfantSelectionView() {
        return (TravelerPickerInfantSelectionView) this.infantSelectionView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final UDSStepInput getInfantStepInput() {
        return (UDSStepInput) this.infantStepInput.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C78331a<TravelerParams> getTravelersSubject() {
        return this.travelersSubject;
    }

    @NotNull
    public final FlightTravelerPickerViewModel getViewModel() {
        return (FlightTravelerPickerViewModel) this.viewModel.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final UDSStepInput getYouthStepInput() {
        return (UDSStepInput) this.youthStepInput.getValue(this, $$delegatedProperties[5]);
    }

    public final void setViewModel(@NotNull FlightTravelerPickerViewModel flightTravelerPickerViewModel) {
        Intrinsics.checkNotNullParameter(flightTravelerPickerViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[8], flightTravelerPickerViewModel);
    }

    public final void setupWidgets(boolean requestInitialFocus) {
        int i14;
        int i15;
        if (requestInitialFocus) {
            getToolbar().getToolbarNavIcon().sendAccessibilityEvent(8);
        }
        getInfantSelectionView().getManager().getInfantInSeatObservable().onNext(Boolean.valueOf(!getViewModel().getOldInfantPreferenceInLap()));
        C78331a<TravelerParams> travelerParamsObservable = getViewModel().getTravelerParamsObservable();
        TravelerParams travelerParamsM246049e = getViewModel().getPreviousTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e);
        travelerParamsObservable.onNext(travelerParamsM246049e);
        TravelerParams travelerParamsM246049e2 = getViewModel().getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e2);
        List<Integer> childrenAges = travelerParamsM246049e2.getChildrenAges();
        int i16 = 0;
        if ((childrenAges instanceof Collection) && childrenAges.isEmpty()) {
            i14 = 0;
        } else {
            Iterator<T> it = childrenAges.iterator();
            i14 = 0;
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() <= 1 && (i14 = i14 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        TravelerParams travelerParamsM246049e3 = getViewModel().getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e3);
        List<Integer> childrenAges2 = travelerParamsM246049e3.getChildrenAges();
        if ((childrenAges2 instanceof Collection) && childrenAges2.isEmpty()) {
            i15 = 0;
        } else {
            Iterator<T> it4 = childrenAges2.iterator();
            i15 = 0;
            while (it4.hasNext()) {
                int iIntValue = ((Number) it4.next()).intValue();
                if (2 <= iIntValue && iIntValue < 12 && (i15 = i15 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        TravelerParams travelerParamsM246049e4 = getViewModel().getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e4);
        List<Integer> childrenAges3 = travelerParamsM246049e4.getChildrenAges();
        if (!(childrenAges3 instanceof Collection) || !childrenAges3.isEmpty()) {
            Iterator<T> it5 = childrenAges3.iterator();
            while (it5.hasNext()) {
                int iIntValue2 = ((Number) it5.next()).intValue();
                if (12 <= iIntValue2 && iIntValue2 < 18 && (i16 = i16 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        C78331a<Integer> adultCountObservable = getViewModel().getAdultCountObservable();
        TravelerParams travelerParamsM246049e5 = getViewModel().getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e5);
        adultCountObservable.onNext(Integer.valueOf(travelerParamsM246049e5.getNumberOfAdults()));
        getViewModel().getChildCountObservable().onNext(Integer.valueOf(i15));
        getViewModel().getYouthCountObservable().onNext(Integer.valueOf(i16));
        getViewModel().getInfantCountObservable().onNext(Integer.valueOf(i14));
    }
}
