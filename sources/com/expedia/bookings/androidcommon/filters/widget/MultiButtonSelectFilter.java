package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterState;
import com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.Option;
import com.expedia.bookings.androidcommon.filters.viewmodel.ToggleButtonViewModel;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.util.NotNullObservableProperty;
import com.expedia.util.Optional;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: MultiButtonSelectFilter.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0016H\u0014¢\u0006\u0004\b$\u0010\u001eR\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R+\u00102\u001a\u00020*2\u0006\u0010+\u001a\u00020*8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/MultiButtonSelectFilter;", "Landroid/widget/LinearLayout;", "Lcom/expedia/bookings/androidcommon/filters/widget/FilterSection;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", UrlParamsAndKeys.optionsParam, "", "getNumberOfColumns", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;)I", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "filterOptions", "", "getMaxWidthCard", "(Ljava/util/List;)D", "numberOfRows", "cardsInARow", "", "clearSelections", "(II)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;", "updatedOption", "updateSelections", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;)V", "setSelections", "()V", "Landroid/widget/TableRow;", "row", "currentOption", "addButton", "(Landroid/widget/TableRow;Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;)V", "onDetachedFromWindow", "sizingTwo", "I", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;)V", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MultiButtonSelectFilter extends LinearLayout implements FilterSection {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(MultiButtonSelectFilter.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    private final int sizingTwo;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiButtonSelectFilter(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.sizingTwo = context.getResources().getDimensionPixelSize(C18515R.dimen.sizing__2x);
        this.compositeDisposable = new C83961b();
        View.inflate(context, C10001R.layout.button_multi_select_filter_section, this);
        this.viewModel = new NotNullObservableProperty<MultiSelectFilterViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiButtonSelectFilter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(MultiSelectFilterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                MultiSelectFilterViewModel multiSelectFilterViewModel = newValue;
                View viewFindViewById = this.this$0.findViewById(C10001R.id.button_multi_select_group_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById, multiSelectFilterViewModel.getOptions().getTitle());
                int size = multiSelectFilterViewModel.getOptions().getFilterOptions().size();
                final int numberOfColumns = this.this$0.getNumberOfColumns(multiSelectFilterViewModel.getOptions());
                final int iCeil = (int) Math.ceil(size / numberOfColumns);
                int i14 = 0;
                for (int i15 = 0; i15 < iCeil; i15++) {
                    TableRow tableRow = new TableRow(context);
                    for (int i16 = 0; i16 < numberOfColumns; i16++) {
                        if (i14 < size) {
                            this.this$0.addButton(tableRow, multiSelectFilterViewModel.getOptions().getFilterOptions().get(i14));
                            i14++;
                        }
                    }
                    ((TableLayout) this.this$0.findViewById(C10001R.id.table_layout)).addView(tableRow, new TableLayout.LayoutParams(0, -1, 1.0f));
                }
                C78332b<Optional<? extends FilterAnalytics>> clearFilter = multiSelectFilterViewModel.getClearFilter();
                final MultiButtonSelectFilter multiButtonSelectFilter = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = clearFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiButtonSelectFilter$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Optional<? extends FilterAnalytics> optional) {
                        multiButtonSelectFilter.clearSelections(iCeil, numberOfColumns);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
                C78332b<Unit> setSelections = multiSelectFilterViewModel.getSetSelections();
                final MultiButtonSelectFilter multiButtonSelectFilter2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = setSelections.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiButtonSelectFilter$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        multiButtonSelectFilter2.setSelections();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.compositeDisposable);
                C78332b<FilterState> otherFilterStateChange = multiSelectFilterViewModel.getOtherFilterStateChange();
                final MultiButtonSelectFilter multiButtonSelectFilter3 = this.this$0;
                AbstractC80849q<FilterState> abstractC80849qFilter = otherFilterStateChange.filter(new InterfaceC88527q() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiButtonSelectFilter$viewModel$2$4
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(FilterState filterState) {
                        return !filterState.getSectionsPassedThrough().contains(Integer.valueOf(multiButtonSelectFilter3.getViewModel().getSectionId()));
                    }
                });
                final MultiButtonSelectFilter multiButtonSelectFilter4 = this.this$0;
                abstractC80849qFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiButtonSelectFilter$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(FilterState filterState) {
                        MultiButtonSelectFilter multiButtonSelectFilter5 = multiButtonSelectFilter4;
                        Intrinsics.m123812g(filterState);
                        multiButtonSelectFilter5.updateSelections(filterState);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addButton(TableRow row, final Option currentOption) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ToggleButtonView toggleButtonView = new ToggleButtonView(context);
        toggleButtonView.setTag(currentOption.getValue());
        toggleButtonView.setViewModel(new ToggleButtonViewModel(currentOption.getLabel(), currentOption.getSecondaryLabel(), true, currentOption.getIconId(), currentOption.isStacked()));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.setMarginEnd(this.sizingTwo);
        layoutParams.bottomMargin = this.sizingTwo;
        row.addView(toggleButtonView, layoutParams);
        InterfaceC83962c interfaceC83962cSubscribe = toggleButtonView.getViewModel().getSelectedState().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiButtonSelectFilter.addButton.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                MultiButtonSelectFilter.this.getViewModel().getCheckboxState().onNext(new Pair<>(currentOption, bool));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        toggleButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiButtonSelectFilter.addButton$lambda$7(currentOption, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addButton$lambda$7(Option option, MultiButtonSelectFilter multiButtonSelectFilter, View view) {
        Intrinsics.m123813h(view, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.widget.ToggleButtonView");
        FilterAnalytics analytics = ((ToggleButtonView) view).isSelected() ? option.getAnalytics() : option.getDeselectAnalytics();
        if (analytics != null) {
            multiButtonSelectFilter.getViewModel().getAnalyticsSubject().onNext(analytics);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearSelections(int numberOfRows, int cardsInARow) {
        TableLayout tableLayout = (TableLayout) findViewById(C10001R.id.table_layout);
        for (int i14 = 0; i14 < numberOfRows; i14++) {
            View childAt = tableLayout.getChildAt(i14);
            Intrinsics.m123813h(childAt, "null cannot be cast to non-null type android.widget.TableRow");
            TableRow tableRow = (TableRow) childAt;
            for (int i15 = 0; i15 < cardsInARow; i15++) {
                View childAt2 = tableRow.getChildAt(i15);
                if (childAt2 != null && childAt2.isSelected()) {
                    ((ToggleButtonView) childAt2).toggle();
                }
            }
        }
    }

    private final double getMaxWidthCard(List<Option> filterOptions) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(getContext().getResources().getDimensionPixelSize(C18515R.dimen.button_toggle__label__font_size));
        double d14 = MapConstants.DEFAULT_COORDINATE;
        for (Option option : filterOptions) {
            double dMeasureText = textPaint.measureText(option.getLabel());
            if (dMeasureText > d14) {
                d14 = dMeasureText;
            }
            double dMeasureText2 = textPaint.measureText(option.getSecondaryLabel());
            if (dMeasureText2 > d14) {
                d14 = dMeasureText2;
            }
        }
        return d14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getNumberOfColumns(MultiSelectOptions options) {
        Integer displayCountSetting = options.getDisplayCountSetting();
        int iIntValue = displayCountSetting != null ? displayCountSetting.intValue() : options.getFilterOptions().size();
        List<Option> filterOptions = options.getFilterOptions();
        if ((filterOptions instanceof Collection) && filterOptions.isEmpty()) {
            return iIntValue;
        }
        Iterator<T> it = filterOptions.iterator();
        while (it.hasNext()) {
            if (((Option) it.next()).isStacked()) {
                return (int) Math.ceil(Resources.getSystem().getDisplayMetrics().widthPixels / getMaxWidthCard(options.getFilterOptions()));
            }
        }
        return iIntValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelections() {
        TableLayout tableLayout = (TableLayout) findViewById(C10001R.id.table_layout);
        for (Option option : getViewModel().getOptions().getFilterOptions()) {
            ToggleButtonView toggleButtonView = (ToggleButtonView) tableLayout.findViewWithTag(option.getValue());
            if (option.isChecked() != toggleButtonView.isSelected()) {
                toggleButtonView.toggle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSelections(FilterState updatedOption) {
        ToggleButtonView toggleButtonView = (ToggleButtonView) ((TableLayout) findViewById(C10001R.id.table_layout)).findViewWithTag(updatedOption.getFilter().getValue());
        if (toggleButtonView != null) {
            if (updatedOption.getState() != toggleButtonView.isSelected()) {
                toggleButtonView.toggle();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.compositeDisposable.dispose();
        getViewModel().dispose();
        super.onDetachedFromWindow();
    }

    public void setViewModel(@NotNull MultiSelectFilterViewModel multiSelectFilterViewModel) {
        Intrinsics.checkNotNullParameter(multiSelectFilterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], multiSelectFilterViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.filters.widget.FilterSection
    @NotNull
    public MultiSelectFilterViewModel getViewModel() {
        return (MultiSelectFilterViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }
}
