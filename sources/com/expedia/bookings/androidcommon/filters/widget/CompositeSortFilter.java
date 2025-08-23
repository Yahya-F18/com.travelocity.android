package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.factory.FilterSectionFactoryImpl;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterSectionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterState;
import com.expedia.util.NotNullObservableProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88514d;
import zs3.InterfaceC88517g;

/* compiled from: CompositeSortFilter.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR+\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/CompositeSortFilter;", "Landroid/widget/LinearLayout;", "Lcom/expedia/bookings/androidcommon/filters/widget/FilterSection;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterSectionViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterSectionViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterSectionViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CompositeSortFilter extends LinearLayout implements FilterSection {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(CompositeSortFilter.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterSectionViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeSortFilter(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, C10001R.layout.composite_sort_filter, this);
        this.viewModel = new NotNullObservableProperty<CompositeFilterSectionViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter$special$$inlined$notNullAndObservable$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(CompositeFilterSectionViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                CompositeFilterSectionViewModel compositeFilterSectionViewModel = newValue;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                View viewFindViewById = this.this$0.findViewById(C10001R.id.composite_filter_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById, compositeFilterSectionViewModel.getOptions().getTitle());
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it = compositeFilterSectionViewModel.getOptions().getFilterOptions().iterator();
                while (it.hasNext()) {
                    final FilterSection filterSectionBuild = FilterSectionFactoryImpl.INSTANCE.build(context, (FilterOptions) it.next());
                    this.this$0.getViewModel().getSetSelections().subscribe(filterSectionBuild.getViewModel().getSetSelections());
                    this.this$0.getViewModel().getSearchSuggestion().subscribe(filterSectionBuild.getViewModel().getSearchSuggestion());
                    arrayList.add(filterSectionBuild.getViewModel().getFilterSectionState());
                    arrayList2.add(filterSectionBuild.getViewModel().getFilterStateChange());
                    arrayList3.add(filterSectionBuild.getViewModel().getAnalyticsSubject());
                    this.this$0.getViewModel().getOtherFilterStateChange().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter$viewModel$2$1$1
                        @Override // zs3.InterfaceC88517g
                        public final void accept(FilterState filterState) {
                            if (filterState.getSectionsPassedThrough().contains(Integer.valueOf(filterSectionBuild.getViewModel().getSectionId()))) {
                                return;
                            }
                            filterSectionBuild.getViewModel().getOtherFilterStateChange().onNext(filterState);
                        }
                    });
                    arrayList4.add(filterSectionBuild.getViewModel().getFilterFieldClick());
                    compositeFilterSectionViewModel.getClearFilter().subscribe(filterSectionBuild.getViewModel().getClearFilter());
                    LinearLayout linearLayout = (LinearLayout) this.this$0.findViewById(C10001R.id.main_container);
                    Intrinsics.m123813h(filterSectionBuild, "null cannot be cast to non-null type android.view.View");
                    linearLayout.addView((View) filterSectionBuild);
                }
                AbstractC80849q.merge(arrayList).subscribe(this.this$0.getViewModel().getFilterSectionState());
                AbstractC80849q.merge(arrayList3).subscribe(this.this$0.getViewModel().getAnalyticsSubject());
                AbstractC80849q abstractC80849qMerge = AbstractC80849q.merge(arrayList2);
                final CompositeSortFilter compositeSortFilter = this.this$0;
                abstractC80849qMerge.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(FilterState it4) {
                        Intrinsics.checkNotNullParameter(it4, "it");
                        List listT1 = CollectionsKt.m123358t1(it4.getSectionsPassedThrough());
                        listT1.add(Integer.valueOf(compositeSortFilter.getViewModel().getSectionId()));
                        compositeSortFilter.getViewModel().getFilterStateChange().onNext(FilterState.copy$default(it4, listT1, null, false, 6, null));
                    }
                });
                AbstractC80849q abstractC80849qDistinctUntilChanged = AbstractC80849q.merge(arrayList2).distinctUntilChanged((InterfaceC88514d) new InterfaceC88514d() { // from class: com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter$viewModel$2$3
                    @Override // zs3.InterfaceC88514d
                    public final boolean test(FilterState v14, FilterState v24) {
                        Intrinsics.checkNotNullParameter(v14, "v1");
                        Intrinsics.checkNotNullParameter(v24, "v2");
                        return v14.getState() == v24.getState() && Intrinsics.m123810e(v14.getFilter().getValue(), v24.getFilter().getValue());
                    }
                });
                final CompositeSortFilter compositeSortFilter2 = this.this$0;
                abstractC80849qDistinctUntilChanged.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(FilterState it4) {
                        Intrinsics.checkNotNullParameter(it4, "it");
                        compositeSortFilter2.getViewModel().getOtherFilterStateChange().onNext(it4);
                    }
                });
                AbstractC80849q.merge(arrayList4).subscribe(this.this$0.getViewModel().getFilterFieldClick());
            }
        };
    }

    public void setViewModel(@NotNull CompositeFilterSectionViewModel compositeFilterSectionViewModel) {
        Intrinsics.checkNotNullParameter(compositeFilterSectionViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], compositeFilterSectionViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.filters.widget.FilterSection
    @NotNull
    public CompositeFilterSectionViewModel getViewModel() {
        return (CompositeFilterSectionViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }
}
