package com.expedia.hotels.search.travelerpicker;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.expedia.android.design.component.UDSStepInput;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerView;
import com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerViewModel;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.search.widgets.NewChildAgeSpinnerAdapter;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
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
import zs3.InterfaceC88517g;

/* compiled from: NewHotelTravelerPickerWidget.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001c\u0010\u0016R\u001b\u0010\u001e\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000f\u001a\u0004\b\u001f\u0010\u0016R\u001b\u0010!\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u000f\u001a\u0004\b\"\u0010\u0016R\u001b\u0010$\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000f\u001a\u0004\b%\u0010\u0016R!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u000f\u001a\u0004\b/\u00100R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u000f\u001a\u0004\b3\u00100R\u001b\u00105\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u000f\u001a\u0004\b6\u00100R\u001b\u00108\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u000f\u001a\u0004\b9\u00100R+\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006D"}, m122960d2 = {"Lcom/expedia/hotels/search/travelerpicker/NewHotelTravelerPickerWidget;", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/BaseTravelerPickerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getViewModel", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/BaseTravelerPickerViewModel;", "adultStepInput", "Lcom/expedia/android/design/component/UDSStepInput;", "getAdultStepInput", "()Lcom/expedia/android/design/component/UDSStepInput;", "adultStepInput$delegate", "Lkotlin/properties/ReadOnlyProperty;", "childStepInput", "getChildStepInput", "childStepInput$delegate", "child1", "Landroid/widget/Spinner;", "getChild1", "()Landroid/widget/Spinner;", "child1$delegate", "child2", "getChild2", "child2$delegate", "child3", "getChild3", "child3$delegate", "child4", "getChild4", "child4$delegate", "child5", "getChild5", "child5$delegate", "child6", "getChild6", "child6$delegate", "childSpinners", "", "getChildSpinners", "()Ljava/util/List;", "childSpinners$delegate", "Lkotlin/Lazy;", "childParentContainer", "Landroid/view/View;", "getChildParentContainer", "()Landroid/view/View;", "childParentContainer$delegate", "childAgesTopContainer", "getChildAgesTopContainer", "childAgesTopContainer$delegate", "childMiddleContainer", "getChildMiddleContainer", "childMiddleContainer$delegate", "childBottomContainer", "getChildBottomContainer", "childBottomContainer$delegate", "<set-?>", "Lcom/expedia/hotels/search/travelerpicker/TravelerPickerViewModel;", "viewmodel", "getViewmodel", "()Lcom/expedia/hotels/search/travelerpicker/TravelerPickerViewModel;", "setViewmodel", "(Lcom/expedia/hotels/search/travelerpicker/TravelerPickerViewModel;)V", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class NewHotelTravelerPickerWidget extends BaseTravelerPickerView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "adultStepInput", "getAdultStepInput()Lcom/expedia/android/design/component/UDSStepInput;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "childStepInput", "getChildStepInput()Lcom/expedia/android/design/component/UDSStepInput;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "child1", "getChild1()Landroid/widget/Spinner;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "child2", "getChild2()Landroid/widget/Spinner;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "child3", "getChild3()Landroid/widget/Spinner;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "child4", "getChild4()Landroid/widget/Spinner;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "child5", "getChild5()Landroid/widget/Spinner;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "child6", "getChild6()Landroid/widget/Spinner;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "childParentContainer", "getChildParentContainer()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "childAgesTopContainer", "getChildAgesTopContainer()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "childMiddleContainer", "getChildMiddleContainer()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(NewHotelTravelerPickerWidget.class, "childBottomContainer", "getChildBottomContainer()Landroid/view/View;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(NewHotelTravelerPickerWidget.class, "viewmodel", "getViewmodel()Lcom/expedia/hotels/search/travelerpicker/TravelerPickerViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: adultStepInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty adultStepInput;

    /* renamed from: child1$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty child1;

    /* renamed from: child2$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty child2;

    /* renamed from: child3$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty child3;

    /* renamed from: child4$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty child4;

    /* renamed from: child5$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty child5;

    /* renamed from: child6$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty child6;

    /* renamed from: childAgesTopContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty childAgesTopContainer;

    /* renamed from: childBottomContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty childBottomContainer;

    /* renamed from: childMiddleContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty childMiddleContainer;

    /* renamed from: childParentContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty childParentContainer;

    /* renamed from: childSpinners$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy childSpinners;

    /* renamed from: childStepInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty childStepInput;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewHotelTravelerPickerWidget(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.adultStepInput = KotterKnifeKt.bindView(this, C15181R.id.adult_step_input);
        this.childStepInput = KotterKnifeKt.bindView(this, C15181R.id.child_step_input);
        this.child1 = KotterKnifeKt.bindView(this, C15181R.id.child_spinner_1);
        this.child2 = KotterKnifeKt.bindView(this, C15181R.id.child_spinner_2);
        this.child3 = KotterKnifeKt.bindView(this, C15181R.id.child_spinner_3);
        this.child4 = KotterKnifeKt.bindView(this, C15181R.id.child_spinner_4);
        this.child5 = KotterKnifeKt.bindView(this, C15181R.id.child_spinner_5);
        this.child6 = KotterKnifeKt.bindView(this, C15181R.id.child_spinner_6);
        this.childSpinners = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.search.travelerpicker.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NewHotelTravelerPickerWidget.childSpinners_delegate$lambda$0(this.f52716d);
            }
        });
        this.childParentContainer = KotterKnifeKt.bindView(this, C15181R.id.child_parent_container);
        this.childAgesTopContainer = KotterKnifeKt.bindView(this, C15181R.id.children_ages_top_container);
        this.childMiddleContainer = KotterKnifeKt.bindView(this, C15181R.id.children_ages_middle_container);
        this.childBottomContainer = KotterKnifeKt.bindView(this, C15181R.id.children_ages_bottom_container);
        this.viewmodel = new NotNullObservableProperty<TravelerPickerViewModel>() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TravelerPickerViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final TravelerPickerViewModel travelerPickerViewModel = newValue;
                this.this$0.getAdultStepInput().setDecrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerPickerViewModel.getDecrementAdultsObserver().onNext(Unit.f159932a);
                    }
                });
                this.this$0.getAdultStepInput().setIncrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerPickerViewModel.getIncrementAdultsObserver().onNext(Unit.f159932a);
                    }
                });
                this.this$0.getChildStepInput().setDecrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerPickerViewModel.getDecrementChildrenObserver().onNext(Unit.f159932a);
                    }
                });
                this.this$0.getChildStepInput().setIncrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerPickerViewModel.getIncrementChildrenObserver().onNext(Unit.f159932a);
                    }
                });
                C78331a<Boolean> enableAdultIncrementStream = travelerPickerViewModel.getEnableAdultIncrementStream();
                final NewHotelTravelerPickerWidget newHotelTravelerPickerWidget = this.this$0;
                enableAdultIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput adultStepInput = newHotelTravelerPickerWidget.getAdultStepInput();
                        Intrinsics.m123812g(bool);
                        adultStepInput.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableAdultDecrementStream = travelerPickerViewModel.getEnableAdultDecrementStream();
                final NewHotelTravelerPickerWidget newHotelTravelerPickerWidget2 = this.this$0;
                enableAdultDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput adultStepInput = newHotelTravelerPickerWidget2.getAdultStepInput();
                        Intrinsics.m123812g(bool);
                        adultStepInput.enableMinus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableChildIncrementStream = travelerPickerViewModel.getEnableChildIncrementStream();
                final NewHotelTravelerPickerWidget newHotelTravelerPickerWidget3 = this.this$0;
                enableChildIncrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput childStepInput = newHotelTravelerPickerWidget3.getChildStepInput();
                        Intrinsics.m123812g(bool);
                        childStepInput.enablePlus(bool.booleanValue());
                    }
                });
                C78331a<Boolean> enableChildDecrementStream = travelerPickerViewModel.getEnableChildDecrementStream();
                final NewHotelTravelerPickerWidget newHotelTravelerPickerWidget4 = this.this$0;
                enableChildDecrementStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        UDSStepInput childStepInput = newHotelTravelerPickerWidget4.getChildStepInput();
                        Intrinsics.m123812g(bool);
                        childStepInput.enableMinus(bool.booleanValue());
                    }
                });
                final int i14 = 0;
                for (Object obj : this.this$0.getChildSpinners()) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    final Spinner spinner = (Spinner) obj;
                    spinner.setBackground(null);
                    spinner.setAdapter((SpinnerAdapter) new NewChildAgeSpinnerAdapter(this.this$0.getViewmodel().getStringSource().fetchWithPhrase(C15181R.string.child_number_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("number", String.valueOf(i15)))), this.this$0.getViewmodel().getStringSource().fetch(C10001R.string.select_child_age)));
                    spinner.setEnabled(true);
                    spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$9$1
                        @Override // android.widget.AdapterView.OnItemSelectedListener
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id4) {
                            if (position > 0 && (spinner.getChildAt(0) instanceof UDSFormField)) {
                                View childAt = spinner.getChildAt(0);
                                Intrinsics.m123813h(childAt, "null cannot be cast to non-null type com.eg.android.ui.components.input.UDSFormField");
                                ((UDSFormField) childAt).setErrorVisibility(false);
                            }
                            travelerPickerViewModel.getChildAgeSelectedObserver().onNext(new Pair<>(Integer.valueOf(i14), Integer.valueOf(position == 0 ? TravelerPickerViewModel.INSTANCE.getINVALID_CHILD_AGE() : position - 1)));
                            ViewExtensionsKt.setAccessibilityHoverFocus(spinner);
                        }

                        @Override // android.widget.AdapterView.OnItemSelectedListener
                        public void onNothingSelected(AdapterView<?> parent) {
                        }
                    });
                    i14 = i15;
                }
                C78331a<TravelerParams> initialTravelerParamsObservable = travelerPickerViewModel.getInitialTravelerParamsObservable();
                final NewHotelTravelerPickerWidget newHotelTravelerPickerWidget5 = this.this$0;
                initialTravelerParamsObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TravelerParams travelerParams) {
                        newHotelTravelerPickerWidget5.getAdultStepInput().setStepValue(travelerParams.getNumberOfAdults());
                        newHotelTravelerPickerWidget5.getChildStepInput().setStepValue(travelerParams.getChildrenAges().size());
                    }
                });
                C78331a<TravelerParams> travelerParamsObservable = travelerPickerViewModel.getTravelerParamsObservable();
                final NewHotelTravelerPickerWidget newHotelTravelerPickerWidget6 = this.this$0;
                final Context context2 = context;
                travelerParamsObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TravelerParams travelerParams) {
                        newHotelTravelerPickerWidget6.getChildAgesTopContainer().setVisibility(travelerParams.getChildrenAges().size() > 0 ? 0 : 8);
                        newHotelTravelerPickerWidget6.getChildMiddleContainer().setVisibility(travelerParams.getChildrenAges().size() > 2 ? 0 : 8);
                        newHotelTravelerPickerWidget6.getChildBottomContainer().setVisibility(travelerParams.getChildrenAges().size() > 4 ? 0 : 8);
                        newHotelTravelerPickerWidget6.getChildParentContainer().setVisibility(travelerParams.getChildrenAges().size() > 0 ? 0 : 8);
                        List childSpinners = newHotelTravelerPickerWidget6.getChildSpinners();
                        NewHotelTravelerPickerWidget newHotelTravelerPickerWidget7 = newHotelTravelerPickerWidget6;
                        Context context3 = context2;
                        int i16 = 0;
                        for (T t14 : childSpinners) {
                            int i17 = i16 + 1;
                            if (i16 < 0) {
                                C41063f.m123537x();
                            }
                            Spinner spinner2 = (Spinner) t14;
                            AdapterView.OnItemSelectedListener onItemSelectedListener = spinner2.getOnItemSelectedListener();
                            spinner2.setOnItemSelectedListener(null);
                            if (i16 >= travelerParams.getChildrenAges().size()) {
                                spinner2.setVisibility(8);
                                spinner2.setSelection(0);
                                if (spinner2.getChildAt(0) instanceof UDSFormField) {
                                    View childAt = spinner2.getChildAt(0);
                                    Intrinsics.m123813h(childAt, "null cannot be cast to non-null type com.eg.android.ui.components.input.UDSFormField");
                                    ((UDSFormField) childAt).setErrorVisibility(false);
                                }
                                newHotelTravelerPickerWidget7.getViewmodel().updateChildAge(i16, TravelerPickerViewModel.INSTANCE.getINVALID_CHILD_AGE());
                            } else {
                                if (travelerParams.getChildrenAges().get(i16).intValue() != TravelerPickerViewModel.INSTANCE.getINVALID_CHILD_AGE()) {
                                    spinner2.setSelection(travelerParams.getChildrenAges().get(i16).intValue() + 1);
                                }
                                StrUtils strUtils = StrUtils.INSTANCE;
                                Resources resources = newHotelTravelerPickerWidget7.getResources();
                                Object selectedItem = spinner2.getSelectedItem();
                                Intrinsics.m123813h(selectedItem, "null cannot be cast to non-null type kotlin.Int");
                                spinner2.setContentDescription(C37921a.m113651c(context3, C10001R.string.search_child_age_drop_down_cont_desc_TEMPLATE).m113661k("childnumber", i17).m113662l("currentselection", strUtils.getNewTravelerPickerChildAgeText(resources, ((Integer) selectedItem).intValue())).m113657b().toString());
                                spinner2.setVisibility(0);
                            }
                            spinner2.setOnItemSelectedListener(onItemSelectedListener);
                            i16 = i17;
                        }
                    }
                });
                C78332b<List<Integer>> validateChildSpinners = travelerPickerViewModel.getValidateChildSpinners();
                final NewHotelTravelerPickerWidget newHotelTravelerPickerWidget7 = this.this$0;
                validateChildSpinners.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<Integer> list) {
                        Iterator<Integer> it = list.iterator();
                        while (it.hasNext()) {
                            final int iIntValue = it.next().intValue();
                            Spinner spinner2 = (Spinner) newHotelTravelerPickerWidget7.getChildSpinners().get(iIntValue);
                            final NewHotelTravelerPickerWidget newHotelTravelerPickerWidget8 = newHotelTravelerPickerWidget7;
                            spinner2.post(new Runnable() { // from class: com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget$viewmodel$2$12.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    View childAt = ((Spinner) newHotelTravelerPickerWidget8.getChildSpinners().get(iIntValue)).getChildAt(0);
                                    Intrinsics.m123813h(childAt, "null cannot be cast to non-null type com.eg.android.ui.components.input.UDSFormField");
                                    ((UDSFormField) childAt).setErrorVisibility(true);
                                }
                            });
                        }
                    }
                });
            }
        };
        View.inflate(context, C15181R.layout.new_hotel_traveler_picker_widget, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List childSpinners_delegate$lambda$0(NewHotelTravelerPickerWidget newHotelTravelerPickerWidget) {
        return C41063f.m123530q(newHotelTravelerPickerWidget.getChild1(), newHotelTravelerPickerWidget.getChild2(), newHotelTravelerPickerWidget.getChild3(), newHotelTravelerPickerWidget.getChild4(), newHotelTravelerPickerWidget.getChild5(), newHotelTravelerPickerWidget.getChild6());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getChildAgesTopContainer() {
        return (View) this.childAgesTopContainer.getValue(this, $$delegatedProperties[9]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getChildBottomContainer() {
        return (View) this.childBottomContainer.getValue(this, $$delegatedProperties[11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getChildMiddleContainer() {
        return (View) this.childMiddleContainer.getValue(this, $$delegatedProperties[10]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getChildParentContainer() {
        return (View) this.childParentContainer.getValue(this, $$delegatedProperties[8]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Spinner> getChildSpinners() {
        return (List) this.childSpinners.getValue();
    }

    @NotNull
    public final UDSStepInput getAdultStepInput() {
        return (UDSStepInput) this.adultStepInput.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final Spinner getChild1() {
        return (Spinner) this.child1.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final Spinner getChild2() {
        return (Spinner) this.child2.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final Spinner getChild3() {
        return (Spinner) this.child3.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final Spinner getChild4() {
        return (Spinner) this.child4.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final Spinner getChild5() {
        return (Spinner) this.child5.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final Spinner getChild6() {
        return (Spinner) this.child6.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final UDSStepInput getChildStepInput() {
        return (UDSStepInput) this.childStepInput.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerView
    @NotNull
    public BaseTravelerPickerViewModel getViewModel() {
        return getViewmodel();
    }

    @NotNull
    public final TravelerPickerViewModel getViewmodel() {
        return (TravelerPickerViewModel) this.viewmodel.getValue(this, $$delegatedProperties[12]);
    }

    public final void setViewmodel(@NotNull TravelerPickerViewModel travelerPickerViewModel) {
        Intrinsics.checkNotNullParameter(travelerPickerViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[12], travelerPickerViewModel);
    }
}
