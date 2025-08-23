package com.expedia.p125lx.infosite.reviews.filter;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.ButtonDetails;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.Option;
import com.expedia.bookings.androidcommon.filters.viewmodel.SingleSelectOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.ToolbarDetails;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.p075lx.LXReviewsSortAndFilter;
import com.expedia.bookings.data.p075lx.LXReviewsSortOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsCompositeFilterAdapter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/filter/LXReviewsCompositeFilterAdapter;", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "adapt", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "filters", "singleSelectOption", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;", "data", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXReviewsCompositeFilterAdapter implements CompositeFilterAdapter<LXReviewsSortAndFilter> {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public LXReviewsCompositeFilterAdapter(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    private final SingleSelectOptions singleSelectOption(LXReviewsSortAndFilter data) {
        List<LXReviewsSortOption> options = data.getOptions();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(options, 10));
        for (LXReviewsSortOption lXReviewsSortOption : options) {
            arrayList.add(new Option(lXReviewsSortOption.getLabel(), null, new LXReviewOptionValue(lXReviewsSortOption.getSelectionId(), lXReviewsSortOption.getSelectionValue(), lXReviewsSortOption.getAnalytics()), false, false, lXReviewsSortOption.getSelected(), null, null, null, false, null, 2010, null));
        }
        return new SingleSelectOptions("", "", arrayList, 10, "");
    }

    @Override // com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter
    @NotNull
    public CompositeFilterOptions adapt(@NotNull LXReviewsSortAndFilter filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        return new CompositeFilterOptions("", C41062e.m123518e(singleSelectOption(filters)), new ToolbarDetails(filters.getHeading(), null, null, 4, null), new ButtonDetails(this.stringSource.fetch(C10001R.string.filter_apply), true, null));
    }
}
