package com.expedia.bookings.androidcommon.filters.factory;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterSectionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.DropdownFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.DropdownOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterType;
import com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.RangeFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.RangeOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.SingleSelectFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SingleSelectOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.TextInputFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.TextInputFilterViewModel;
import com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter;
import com.expedia.bookings.androidcommon.filters.widget.DropdownFilter;
import com.expedia.bookings.androidcommon.filters.widget.FilterSection;
import com.expedia.bookings.androidcommon.filters.widget.MultiButtonSelectFilter;
import com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter;
import com.expedia.bookings.androidcommon.filters.widget.RangeFilter;
import com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter;
import com.expedia.bookings.androidcommon.filters.widget.TextInputFilter;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSectionFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/factory/FilterSectionFactoryImpl;", "Lcom/expedia/bookings/androidcommon/filters/factory/FilterSectionFactory;", "<init>", "()V", "build", "Lcom/expedia/bookings/androidcommon/filters/widget/FilterSection;", "context", "Landroid/content/Context;", UrlParamsAndKeys.optionsParam, "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FilterSectionFactoryImpl implements FilterSectionFactory {
    public static final int $stable = 0;

    @NotNull
    public static final FilterSectionFactoryImpl INSTANCE = new FilterSectionFactoryImpl();

    /* compiled from: FilterSectionFactoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FilterType.values().length];
            try {
                iArr[FilterType.COMPOSITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterType.MULTI_SELECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilterType.SINGLE_SELECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilterType.DROPDOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilterType.INPUT_TEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FilterType.RANGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FilterType.BUTTON_MULTI_SELECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private FilterSectionFactoryImpl() {
    }

    @Override // com.expedia.bookings.androidcommon.filters.factory.FilterSectionFactory
    @SuppressLint({"InflateParams"})
    @NotNull
    public FilterSection build(@NotNull Context context, @NotNull FilterOptions options) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        switch (WhenMappings.$EnumSwitchMapping$0[options.getType().ordinal()]) {
            case 1:
                View viewInflate = layoutInflaterFrom.inflate(C10001R.layout.composite_filter_layout, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter");
                CompositeSortFilter compositeSortFilter = (CompositeSortFilter) viewInflate;
                compositeSortFilter.setViewModel(new CompositeFilterSectionViewModel((CompositeFilterOptions) options));
                return compositeSortFilter;
            case 2:
                View viewInflate2 = layoutInflaterFrom.inflate(C10001R.layout.multi_select_filter_layout, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter");
                MultiSelectFilter multiSelectFilter = (MultiSelectFilter) viewInflate2;
                multiSelectFilter.setViewModel(new MultiSelectFilterViewModel((MultiSelectOptions) options));
                return multiSelectFilter;
            case 3:
                View viewInflate3 = layoutInflaterFrom.inflate(C10001R.layout.single_select_filter_layout, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate3, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter");
                SingleSelectFilter singleSelectFilter = (SingleSelectFilter) viewInflate3;
                singleSelectFilter.setViewModel(new SingleSelectFilterViewModel((SingleSelectOptions) options));
                return singleSelectFilter;
            case 4:
                View viewInflate4 = layoutInflaterFrom.inflate(C10001R.layout.dropdown_filter_layout, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate4, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.widget.DropdownFilter");
                DropdownFilter dropdownFilter = (DropdownFilter) viewInflate4;
                dropdownFilter.setViewModel(new DropdownFilterViewModel((DropdownOptions) options));
                return dropdownFilter;
            case 5:
                View viewInflate5 = layoutInflaterFrom.inflate(C10001R.layout.text_input_filter_layout, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate5, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.widget.TextInputFilter");
                TextInputFilter textInputFilter = (TextInputFilter) viewInflate5;
                textInputFilter.setViewModel(new TextInputFilterViewModel((TextInputFilterOptions) options));
                return textInputFilter;
            case 6:
                View viewInflate6 = layoutInflaterFrom.inflate(C10001R.layout.range_input_filter_layout, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate6, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.widget.RangeFilter");
                RangeFilter rangeFilter = (RangeFilter) viewInflate6;
                rangeFilter.setViewModel(new RangeFilterViewModel((RangeOptions) options));
                return rangeFilter;
            case 7:
                View viewInflate7 = layoutInflaterFrom.inflate(C10001R.layout.button_multi_select_filter_layout, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate7, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.widget.MultiButtonSelectFilter");
                MultiButtonSelectFilter multiButtonSelectFilter = (MultiButtonSelectFilter) viewInflate7;
                multiButtonSelectFilter.setViewModel(new MultiSelectFilterViewModel((MultiSelectOptions) options));
                return multiButtonSelectFilter;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
