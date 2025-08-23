package com.expedia.bookings.reviews.recycler.adapter.item.filter;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.ButtonDetails;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterType;
import com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.Option;
import com.expedia.bookings.androidcommon.filters.viewmodel.ToolbarDetails;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.FilterOption;
import com.expedia.bookings.data.hotels.SortAndFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsCompositeFilterAdapter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsCompositeFilterAdapter;", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "adapt", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "filters", "multiSelectOptions", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "data", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ReviewsCompositeFilterAdapter implements CompositeFilterAdapter<SortAndFilter> {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public ReviewsCompositeFilterAdapter(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    private final MultiSelectOptions multiSelectOptions(SortAndFilter data) {
        List<FilterOption> options = data.getOptions();
        ArrayList<FilterOption> arrayList = new ArrayList();
        for (Object obj : options) {
            FilterOption filterOption = (FilterOption) obj;
            if (filterOption.getLabel() != null && filterOption.getOptionValue() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (FilterOption filterOption2 : arrayList) {
            String label = filterOption2.getLabel();
            Intrinsics.m123812g(label);
            String optionValue = filterOption2.getOptionValue();
            Intrinsics.m123812g(optionValue);
            arrayList2.add(new Option(label, null, new ReviewOptionValue(optionValue), false, false, filterOption2.isSelected(), null, null, null, false, null, 2010, null));
        }
        return new MultiSelectOptions(FilterType.MULTI_SELECT, data.getName(), "", "", arrayList2, Integer.valueOf(data.getOptions().size()));
    }

    @Override // com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter
    @NotNull
    public CompositeFilterOptions adapt(@NotNull SortAndFilter filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        return new CompositeFilterOptions("", C41062e.m123518e(multiSelectOptions(filters)), new ToolbarDetails(this.stringSource.fetch(C10001R.string.traveler_type_title), new ButtonDetails(this.stringSource.fetch(C10001R.string.sort_and_filter_clear), false, null, 6, null), null, 4, null), new ButtonDetails(this.stringSource.fetch(C10001R.string.filter_apply), true, null));
    }
}
