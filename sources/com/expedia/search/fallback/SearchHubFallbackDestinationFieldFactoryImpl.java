package com.expedia.search.fallback;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIconTheme;
import com.expedia.bookings.data.sdui.SDUIOpenTypeAheadAction;
import com.expedia.bookings.data.sdui.SDUISpotlight;
import com.expedia.bookings.data.sdui.search.SDUISearchFormInputField;
import com.expedia.bookings.data.sdui.search.TypeaheadInfo;
import com.expedia.search.SearchFormLOB;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHubFallbackDestinationFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/search/fallback/SearchHubFallbackDestinationFieldFactoryImpl;", "Lcom/expedia/search/fallback/SearchHubFallbackDestinationFieldFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "createDestinationField", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "lob", "Lcom/expedia/search/SearchFormLOB;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchHubFallbackDestinationFieldFactoryImpl implements SearchHubFallbackDestinationFieldFactory {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public SearchHubFallbackDestinationFieldFactoryImpl(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.search.fallback.SearchHubFallbackDestinationFieldFactory
    @NotNull
    public SDUISearchFormInputField createDestinationField(@NotNull SearchFormLOB lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        return new SDUISearchFormInputField("destination_field", this.stringSource.fetch(C10001R.string.enter_destination_hint), null, new SDUIIcon(ClickstreamConstants.SEARCH_CATEGORY, "", (SDUIIconTheme) null, (String) null, (SDUISpotlight) null, 28, (DefaultConstructorMarker) null), null, null, null, new SDUIOpenTypeAheadAction(new TypeaheadInfo(null, false, "HOTELS", null, null, false, null, "ta_hierarchy|google|consistent_display"), new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null), null, 4, null), C41063f.m123527n());
    }
}
