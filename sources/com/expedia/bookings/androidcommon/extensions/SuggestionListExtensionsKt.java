package com.expedia.bookings.androidcommon.extensions;

import com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.RecentSearchInfo;
import com.expedia.bookings.data.travelgraph.SearchInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SuggestionListExtensions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u001a\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u001a\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001*\b\u0012\u0004\u0012\u00020\b0\u0001\u001a\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001*\b\u0012\u0004\u0012\u00020\u000b0\u0001¨\u0006\f"}, m122960d2 = {"toDataItemList", "", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewtype/SuggestionDataItem$SuggestionDropDown;", "Lcom/expedia/bookings/data/SuggestionV4;", "toSelectedDataItemList", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewtype/SuggestionDataItem$SelectedDropDown;", "toSearchInfoDataItemList", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewtype/SuggestionDataItem$SearchInfoDropDown;", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "toRecentSearchInfoDataItemList", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewtype/SuggestionDataItem$OfflineRecentSearchInfo;", "Lcom/expedia/bookings/data/cars/RecentSearchInfo;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SuggestionListExtensionsKt {
    @NotNull
    public static final List<SuggestionDataItem.SuggestionDropDown> toDataItemList(@NotNull List<? extends SuggestionV4> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<? extends SuggestionV4> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new SuggestionDataItem.SuggestionDropDown((SuggestionV4) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final List<SuggestionDataItem.OfflineRecentSearchInfo> toRecentSearchInfoDataItemList(@NotNull List<RecentSearchInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<RecentSearchInfo> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new SuggestionDataItem.OfflineRecentSearchInfo((RecentSearchInfo) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final List<SuggestionDataItem.SearchInfoDropDown> toSearchInfoDataItemList(@NotNull List<SearchInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<SearchInfo> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new SuggestionDataItem.SearchInfoDropDown((SearchInfo) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final List<SuggestionDataItem.SelectedDropDown> toSelectedDataItemList(@NotNull List<? extends SuggestionV4> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<? extends SuggestionV4> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new SuggestionDataItem.SelectedDropDown((SuggestionV4) it.next()));
        }
        return arrayList;
    }
}
