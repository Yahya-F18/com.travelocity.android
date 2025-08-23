package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.OptionValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.RangeFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingRangeFilterValue;
import com.expedia.util.NotNullObservableProperty;
import com.expedia.util.Optional;
import com.p063eg.android.p064ui.components.EGDSSlider;
import ie.RangeValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingRangeFilterOption;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: RangeFilter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/RangeFilter;", "Landroid/widget/LinearLayout;", "Lcom/expedia/bookings/androidcommon/filters/widget/FilterSection;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onDetachedFromWindow", "()V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeFilterViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeFilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeFilterViewModel;)V", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class RangeFilter extends LinearLayout implements FilterSection {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(RangeFilter.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeFilterViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RangeFilter(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, C10001R.layout.range_filter_section, this);
        this.compositeDisposable = new C83961b();
        this.viewModel = new NotNullObservableProperty<RangeFilterViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.RangeFilter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(RangeFilterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final RangeFilterViewModel rangeFilterViewModel = newValue;
                ((TextView) this.this$0.findViewById(C10001R.id.slider_title)).setText(rangeFilterViewModel.getOptions().getTitle());
                final EGDSSlider eGDSSlider = (EGDSSlider) this.this$0.findViewById(C10001R.id.slider);
                OptionValue value = rangeFilterViewModel.getOptions().getFilterOptions().getValue();
                Intrinsics.m123813h(value, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingRangeFilterValue");
                final ShoppingRangeFilterValue shoppingRangeFilterValue = (ShoppingRangeFilterValue) value;
                eGDSSlider.setLabelFormatter(new EGDSSlider.InterfaceC8875b() { // from class: com.expedia.bookings.androidcommon.filters.widget.RangeFilter$viewModel$2$1
                    @Override // com.p063eg.android.p064ui.components.EGDSSlider.InterfaceC8875b
                    public String format(int value2) {
                        return rangeFilterViewModel.getFormattedLabel(value2);
                    }
                });
                eGDSSlider.setOnValuesChanged(new EGDSSlider.InterfaceC8876c() { // from class: com.expedia.bookings.androidcommon.filters.widget.RangeFilter$viewModel$2$2
                    @Override // com.p063eg.android.p064ui.components.EGDSSlider.InterfaceC8876c
                    public void getValues(int minValue, int maxValue) {
                        ShoppingRangeFilterValue shoppingRangeFilterValue2 = new ShoppingRangeFilterValue(rangeFilterViewModel.getOptions().getId(), new ShoppingRangeFilterOption.Selected("", new RangeValue("", minValue, maxValue)));
                        rangeFilterViewModel.getCurrentSelected().onNext(shoppingRangeFilterValue2);
                        rangeFilterViewModel.fireAnalytics(shoppingRangeFilterValue2);
                    }
                });
                eGDSSlider.m35509f(rangeFilterViewModel.getOptions().getMinValue(), rangeFilterViewModel.getOptions().getMaxValue());
                eGDSSlider.setStep(rangeFilterViewModel.getOptions().getStep());
                rangeFilterViewModel.getSetSelections().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.RangeFilter$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        eGDSSlider.m35510g(shoppingRangeFilterValue.getOption().getRangeValue().m101695g(), shoppingRangeFilterValue.getOption().getRangeValue().m101694f());
                        rangeFilterViewModel.getCurrentSelected().onNext(new ShoppingRangeFilterValue(rangeFilterViewModel.getOptions().getId(), new ShoppingRangeFilterOption.Selected("", new RangeValue(shoppingRangeFilterValue.getOption().getRangeValue().getId(), shoppingRangeFilterValue.getOption().getRangeValue().m101695g(), shoppingRangeFilterValue.getOption().getRangeValue().m101694f()))));
                    }
                });
                rangeFilterViewModel.getClearFilter().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.RangeFilter$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Optional<? extends FilterAnalytics> optional) {
                        eGDSSlider.m35510g(rangeFilterViewModel.getOptions().getMinValue(), rangeFilterViewModel.getOptions().getMaxValue());
                        rangeFilterViewModel.getClearRange().onNext(Unit.f159932a);
                    }
                });
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewModel().dispose();
        this.compositeDisposable.dispose();
    }

    public void setViewModel(@NotNull RangeFilterViewModel rangeFilterViewModel) {
        Intrinsics.checkNotNullParameter(rangeFilterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], rangeFilterViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.filters.widget.FilterSection
    @NotNull
    public RangeFilterViewModel getViewModel() {
        return (RangeFilterViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }
}
