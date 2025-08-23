package com.expedia.cars.search.suggestion;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.SuggestionViewHolder;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem;
import com.expedia.bookings.androidcommon.utils.suggestion.SuggestionTrackingData;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.RecentSearchInfo;
import com.expedia.cars.C13193R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: CarsSuggestionAdapter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/cars/search/suggestion/CarsSuggestionAdapter;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "viewModel", "<init>", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;)V", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "getSuggestionViewModel", "()Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$e0;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestion", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "getSuggestionTrackingData", "(Lcom/expedia/bookings/data/SuggestionV4;I)Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "RecentSearchInfoClickListener", "CarRecentSearchViewHolder", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarsSuggestionAdapter extends BaseSuggestionAdapter {
    public static final int $stable = 0;

    /* compiled from: CarsSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/search/suggestion/CarsSuggestionAdapter$CarRecentSearchViewHolder;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewholder/SuggestionViewHolder;", "itemView", "Landroid/view/ViewGroup;", "vm", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "<init>", "(Landroid/view/ViewGroup;Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;)V", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CarRecentSearchViewHolder extends SuggestionViewHolder {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarRecentSearchViewHolder(@NotNull ViewGroup itemView, @NotNull BaseSuggestionViewModel vm4) {
            super(itemView, vm4);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(vm4, "vm");
        }
    }

    /* compiled from: CarsSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/search/suggestion/CarsSuggestionAdapter$RecentSearchInfoClickListener;", "Landroid/view/View$OnClickListener;", "recentSearchInfo", "Lcom/expedia/bookings/data/cars/RecentSearchInfo;", "<init>", "(Lcom/expedia/cars/search/suggestion/CarsSuggestionAdapter;Lcom/expedia/bookings/data/cars/RecentSearchInfo;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class RecentSearchInfoClickListener implements View.OnClickListener {

        @NotNull
        private final RecentSearchInfo recentSearchInfo;
        final /* synthetic */ CarsSuggestionAdapter this$0;

        public RecentSearchInfoClickListener(@NotNull CarsSuggestionAdapter carsSuggestionAdapter, RecentSearchInfo recentSearchInfo) {
            Intrinsics.checkNotNullParameter(recentSearchInfo, "recentSearchInfo");
            this.this$0 = carsSuggestionAdapter;
            this.recentSearchInfo = recentSearchInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v14) {
            C78332b<RecentSearchInfo> recentSearchInfo;
            BaseSuggestionAdapterViewModel viewModel = this.this$0.getViewModel();
            CarSuggestionAdapterViewModel carSuggestionAdapterViewModel = viewModel instanceof CarSuggestionAdapterViewModel ? (CarSuggestionAdapterViewModel) viewModel : null;
            if (carSuggestionAdapterViewModel == null || (recentSearchInfo = carSuggestionAdapterViewModel.getRecentSearchInfo()) == null) {
                return;
            }
            recentSearchInfo.onNext(this.recentSearchInfo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarsSuggestionAdapter(@NotNull BaseSuggestionAdapterViewModel viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter
    @NotNull
    public SuggestionTrackingData getSuggestionTrackingData(@NotNull SuggestionV4 suggestion, int position) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        SuggestionTrackingData suggestionTrackingData = new SuggestionTrackingData();
        suggestionTrackingData.setUserSelectedEssQueryResponse(getViewModel().getIsShowingUserQueryEssResponse());
        suggestionTrackingData.setUserHadEditedQuery(getViewModel().getUserHadInputQuery());
        suggestionTrackingData.setChild(suggestion.isChild());
        suggestionTrackingData.setSelectedSuggestionPosition(position + 1);
        List<SuggestionDataItem> suggestionItems = getSuggestionItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : suggestionItems) {
            if (obj instanceof SuggestionDataItem.SuggestionDropDownVariant) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((SuggestionDataItem.SuggestionDropDownVariant) it.next()).getSuggestion());
        }
        suggestionTrackingData.setSuggestions(arrayList2);
        suggestionTrackingData.setSuggestionsShownCount(arrayList.size());
        suggestionTrackingData.setQueryString(getViewModel().getLastQuery());
        suggestionTrackingData.updateData(suggestion);
        return suggestionTrackingData;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter
    @NotNull
    public BaseSuggestionViewModel getSuggestionViewModel() {
        return new CarsSuggestionViewModel(getViewModel().getStringSource());
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof CarRecentSearchViewHolder)) {
            super.onBindViewHolder(holder, position);
            return;
        }
        SuggestionDataItem suggestionDataItem = getSuggestionItems().get(position);
        Intrinsics.m123813h(suggestionDataItem, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.OfflineRecentSearchInfo");
        SuggestionDataItem.OfflineRecentSearchInfo offlineRecentSearchInfo = (SuggestionDataItem.OfflineRecentSearchInfo) suggestionDataItem;
        CarRecentSearchViewHolder carRecentSearchViewHolder = (CarRecentSearchViewHolder) holder;
        BaseSuggestionViewModel vm4 = carRecentSearchViewHolder.getVm();
        CarsSuggestionViewModel carsSuggestionViewModel = vm4 instanceof CarsSuggestionViewModel ? (CarsSuggestionViewModel) vm4 : null;
        if (carsSuggestionViewModel != null) {
            carsSuggestionViewModel.bind(offlineRecentSearchInfo.getRecentSearchInfo());
        }
        holder.itemView.setOnClickListener(new RecentSearchInfoClickListener(this, offlineRecentSearchInfo.getRecentSearchInfo()));
        carRecentSearchViewHolder.displayDivider(shouldDisplayDivider(position));
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.AbstractC4667e0 abstractC4667e0OnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
        if (viewType != getOfflineRecentSearchType()) {
            return abstractC4667e0OnCreateViewHolder;
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = getViewInflater(context).inflate(C13193R.layout.suggestion_cars_recent_search_dropdown, parent, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new CarRecentSearchViewHolder((ViewGroup) viewInflate, getSuggestionViewModel());
    }
}
