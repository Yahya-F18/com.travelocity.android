package vg3;

import com.expedia.bookings.androidcommon.uilistitem.SearchEntryLobItem;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchToolsLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingProductSelectorItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lvg3/a;", "", "Lcom/expedia/search/utils/SearchToolsLogger;", "logger", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "<init>", "(Lcom/expedia/search/utils/SearchToolsLogger;Lcom/expedia/search/utils/SearchFormHelper;)V", "", "isLastActivitySignalWarm", "Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", "Lcom/expedia/search/utils/SearchToolsLogger;", "b", "Lcom/expedia/search/utils/SearchFormHelper;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vg3.a */
/* loaded from: classes6.dex */
public final class C77766a {

    /* renamed from: c */
    public static final int f317271c = SearchFormHelper.$stable | SearchToolsLogger.$stable;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SearchToolsLogger logger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SearchFormHelper searchFormHelper;

    public C77766a(@NotNull SearchToolsLogger logger, @NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        this.logger = logger;
        this.searchFormHelper = searchFormHelper;
    }

    /* renamed from: a */
    public final SearchEntryLobItem m243900a(boolean isLastActivitySignalWarm) {
        return new SearchEntryLobItem(null, this.logger, isLastActivitySignalWarm, this.searchFormHelper.isSearchLocationPackagesBFFEnabled(), 1, null);
    }
}
