package com.expedia.bookings.androidcommon.travelerselector.stepinputageselector;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSStepInput;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.travelerselector.ageselector.AgeGridViewAdapter;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: TravelerAgePickerStepInputView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/stepinputageselector/TravelerAgePickerStepInputView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "stepInput", "Lcom/expedia/android/design/component/UDSStepInput;", "getStepInput", "()Lcom/expedia/android/design/component/UDSStepInput;", "stepInput$delegate", "Lkotlin/properties/ReadOnlyProperty;", "agePickerRv", "Landroidx/recyclerview/widget/RecyclerView;", "getAgePickerRv", "()Landroidx/recyclerview/widget/RecyclerView;", "agePickerRv$delegate", "<set-?>", "Lcom/expedia/bookings/androidcommon/travelerselector/stepinputageselector/TravelerAgePickerStepInputViewModel;", "viewmodel", "getViewmodel", "()Lcom/expedia/bookings/androidcommon/travelerselector/stepinputageselector/TravelerAgePickerStepInputViewModel;", "setViewmodel", "(Lcom/expedia/bookings/androidcommon/travelerselector/stepinputageselector/TravelerAgePickerStepInputViewModel;)V", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TravelerAgePickerStepInputView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TravelerAgePickerStepInputView.class, "stepInput", "getStepInput()Lcom/expedia/android/design/component/UDSStepInput;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerAgePickerStepInputView.class, "agePickerRv", "getAgePickerRv()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(TravelerAgePickerStepInputView.class, "viewmodel", "getViewmodel()Lcom/expedia/bookings/androidcommon/travelerselector/stepinputageselector/TravelerAgePickerStepInputViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: agePickerRv$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty agePickerRv;

    /* renamed from: stepInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stepInput;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelerAgePickerStepInputView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stepInput = KotterKnifeKt.bindView(this, C10001R.id.step_input);
        this.agePickerRv = KotterKnifeKt.bindView(this, C10001R.id.age_picker_rv);
        View.inflate(context, C10001R.layout.layout_traveler_age_picker_step_input_view, this);
        RecyclerView agePickerRv = getAgePickerRv();
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        agePickerRv.addItemDecoration(new AgePickerDecoration(resources));
        this.viewmodel = new NotNullObservableProperty<TravelerAgePickerStepInputViewModel>() { // from class: com.expedia.bookings.androidcommon.travelerselector.stepinputageselector.TravelerAgePickerStepInputView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TravelerAgePickerStepInputViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final TravelerAgePickerStepInputViewModel travelerAgePickerStepInputViewModel = newValue;
                this.this$0.getStepInput().setLabel(travelerAgePickerStepInputViewModel.getStepInputLabel());
                this.this$0.getStepInput().setLabelCaption(travelerAgePickerStepInputViewModel.getStepInputCaption());
                this.this$0.getStepInput().setDecrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.stepinputageselector.TravelerAgePickerStepInputView$viewmodel$2$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerAgePickerStepInputViewModel.decrementClicked();
                    }
                });
                this.this$0.getStepInput().setIncrementIconClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.stepinputageselector.TravelerAgePickerStepInputView$viewmodel$2$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerAgePickerStepInputViewModel.incrementClicked();
                    }
                });
                ObservableViewExtensionsKt.subscribeVisibility(travelerAgePickerStepInputViewModel.getShowAgePickerRecyclerViewObservable(), this.this$0.getAgePickerRv());
                C78332b<Integer> travelerCountObservable = travelerAgePickerStepInputViewModel.getTravelerCountObservable();
                final TravelerAgePickerStepInputView travelerAgePickerStepInputView = this.this$0;
                travelerCountObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.travelerselector.stepinputageselector.TravelerAgePickerStepInputView$viewmodel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        travelerAgePickerStepInputView.getStepInput().setStepValue(num.intValue());
                        travelerAgePickerStepInputView.getStepInput().setMaxStepValue(travelerAgePickerStepInputViewModel.getMaxStepValue());
                        travelerAgePickerStepInputView.getStepInput().setMinStepValue(travelerAgePickerStepInputViewModel.getMinStepValue());
                    }
                });
                C78332b<AgeGridViewAdapter> adapterObservable = travelerAgePickerStepInputViewModel.getAdapterObservable();
                final TravelerAgePickerStepInputView travelerAgePickerStepInputView2 = this.this$0;
                adapterObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.travelerselector.stepinputageselector.TravelerAgePickerStepInputView$viewmodel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(AgeGridViewAdapter ageGridViewAdapter) {
                        travelerAgePickerStepInputView2.getAgePickerRv().setAdapter(ageGridViewAdapter);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getAgePickerRv() {
        return (RecyclerView) this.agePickerRv.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSStepInput getStepInput() {
        return (UDSStepInput) this.stepInput.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TravelerAgePickerStepInputViewModel getViewmodel() {
        return (TravelerAgePickerStepInputViewModel) this.viewmodel.getValue(this, $$delegatedProperties[2]);
    }

    public final void setViewmodel(@NotNull TravelerAgePickerStepInputViewModel travelerAgePickerStepInputViewModel) {
        Intrinsics.checkNotNullParameter(travelerAgePickerStepInputViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[2], travelerAgePickerStepInputViewModel);
    }

    public /* synthetic */ TravelerAgePickerStepInputView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }
}
