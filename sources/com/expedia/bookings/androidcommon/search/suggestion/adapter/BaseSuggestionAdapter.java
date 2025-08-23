package com.expedia.bookings.androidcommon.search.suggestion.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.SelectedSuggestionViewHolder;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.SuggestionViewHolder;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.TwoLineSuggestionViewHolder;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem;
import com.expedia.bookings.androidcommon.utils.suggestion.QueryableBaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.androidcommon.utils.suggestion.SuggestionTrackingData;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.travelgraph.SearchInfo;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.android.p064ui.components.TextView;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: BaseSuggestionAdapter.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\b'\u0018\u00002\u00020\u0001:\n@ABCDEFGHIB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\tH\u0004¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R(\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00104\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u00107\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00105R\u0014\u00108\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u00105R\u0014\u00109\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u00105R\u0014\u0010:\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u00105R\u0014\u0010;\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b;\u00105R\u0014\u0010<\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u00105R\u0014\u0010=\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u00105R\u001a\u0010>\u001a\u00020\t8\u0004X\u0084D¢\u0006\f\n\u0004\b>\u00105\u001a\u0004\b?\u0010\u000b¨\u0006J"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "Lcom/expedia/bookings/androidcommon/utils/suggestion/QueryableBaseSuggestionAdapter;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "viewModel", "<init>", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;)V", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "getSuggestionViewModel", "()Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "", "getItemCount", "()I", "Landroid/content/Context;", "context", "Landroid/view/LayoutInflater;", "getViewInflater", "(Landroid/content/Context;)Landroid/view/LayoutInflater;", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "Landroidx/recyclerview/widget/RecyclerView$e0;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "", "getItemId", "(I)J", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestion", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "getSuggestionTrackingData", "(Lcom/expedia/bookings/data/SuggestionV4;I)Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "", "shouldDisplayDivider", "(I)Z", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewtype/SuggestionDataItem;", "suggestionItems", "Ljava/util/List;", "getSuggestionItems", "()Ljava/util/List;", "setSuggestionItems", "(Ljava/util/List;)V", "typeSuggestionV4", "I", "typeLabel", "typeCurrentLocation", "typeRecentSearch", "typeRawQuery", "typeSelectedLocation", "typeSelectedLocationLabel", "googleSearchLogo", "suggestionDropdownVariant", "offlineRecentSearchType", "getOfflineRecentSearchType", "SuggestionLabelViewHolder", "SelectedLocationLabelViewHolder", "RawQueryViewHolder", "CurrentLocationViewHolder", "GoogleLogoViewHolder", "SearchInfoViewHolder", "SuggestionClickListener", "SelectedSuggestionCancelListener", "ClearAllClickListener", "SearchInfoClickListener", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseSuggestionAdapter extends QueryableBaseSuggestionAdapter {
    public static final int $stable = 8;
    private final int googleSearchLogo;
    private final int offlineRecentSearchType;
    private final int suggestionDropdownVariant;

    @NotNull
    private List<? extends SuggestionDataItem> suggestionItems;
    private final int typeCurrentLocation;
    private final int typeLabel;
    private final int typeRawQuery;
    private final int typeRecentSearch;
    private final int typeSelectedLocation;
    private final int typeSelectedLocationLabel;
    private final int typeSuggestionV4;

    @NotNull
    private final BaseSuggestionAdapterViewModel viewModel;

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$ClearAllClickListener;", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class ClearAllClickListener implements View.OnClickListener {
        public ClearAllClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v14) {
            BaseSuggestionAdapter.this.getViewModel().getClearAllSelectedLocationObserver().onNext(new Object());
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$CurrentLocationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CurrentLocationViewHolder extends RecyclerView.AbstractC4667e0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CurrentLocationViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$GoogleLogoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "root", "<init>", "(Landroid/view/View;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class GoogleLogoViewHolder extends RecyclerView.AbstractC4667e0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoogleLogoViewHolder(@NotNull View root) {
            super(root);
            Intrinsics.checkNotNullParameter(root, "root");
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$RawQueryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/ViewGroup;", "view", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "vm", "<init>", "(Landroid/view/ViewGroup;Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;)V", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "getVm", "()Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "Lcom/eg/android/ui/components/TextView;", "textView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getTextView", "()Lcom/eg/android/ui/components/TextView;", "textView", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RawQueryViewHolder extends RecyclerView.AbstractC4667e0 {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(RawQueryViewHolder.class, "textView", "getTextView()Lcom/eg/android/ui/components/TextView;", 0))};

        /* renamed from: textView$delegate, reason: from kotlin metadata */
        @NotNull
        private final ReadOnlyProperty textView;

        @NotNull
        private final BaseSuggestionViewModel vm;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RawQueryViewHolder(@NotNull ViewGroup view, @NotNull BaseSuggestionViewModel vm4) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(vm4, "vm");
            this.vm = vm4;
            this.textView = KotterKnifeKt.bindView(this, C10001R.id.title_textview);
            ObservableViewExtensionsKt.subscribeText(vm4.getTitleObservable(), getTextView());
        }

        @NotNull
        public final TextView getTextView() {
            return (TextView) this.textView.getValue(this, $$delegatedProperties[0]);
        }

        @NotNull
        public final BaseSuggestionViewModel getVm() {
            return this.vm;
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$SearchInfoClickListener;", "Landroid/view/View$OnClickListener;", "searchInfo", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "<init>", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;Lcom/expedia/bookings/data/travelgraph/SearchInfo;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class SearchInfoClickListener implements View.OnClickListener {

        @NotNull
        private final SearchInfo searchInfo;
        final /* synthetic */ BaseSuggestionAdapter this$0;

        public SearchInfoClickListener(@NotNull BaseSuggestionAdapter baseSuggestionAdapter, SearchInfo searchInfo) {
            Intrinsics.checkNotNullParameter(searchInfo, "searchInfo");
            this.this$0 = baseSuggestionAdapter;
            this.searchInfo = searchInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v14) {
            this.this$0.getViewModel().getSearchInfoSelectedSubject().onNext(this.searchInfo);
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$SearchInfoViewHolder;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewholder/SuggestionViewHolder;", "itemView", "Landroid/view/ViewGroup;", "vm", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "<init>", "(Landroid/view/ViewGroup;Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SearchInfoViewHolder extends SuggestionViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchInfoViewHolder(@NotNull ViewGroup itemView, @NotNull BaseSuggestionViewModel vm4) {
            super(itemView, vm4);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(vm4, "vm");
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$SelectedLocationLabelViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "vm", "<init>", "(Landroid/view/View;Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;)V", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "getVm", "()Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "Lcom/eg/android/ui/components/TextView;", "clearAll$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getClearAll", "()Lcom/eg/android/ui/components/TextView;", "clearAll", "label$delegate", "getLabel", PillElement.JSON_PROPERTY_LABEL, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SelectedLocationLabelViewHolder extends RecyclerView.AbstractC4667e0 {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(SelectedLocationLabelViewHolder.class, "clearAll", "getClearAll()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SelectedLocationLabelViewHolder.class, PillElement.JSON_PROPERTY_LABEL, "getLabel()Lcom/eg/android/ui/components/TextView;", 0))};

        /* renamed from: clearAll$delegate, reason: from kotlin metadata */
        @NotNull
        private final ReadOnlyProperty clearAll;

        /* renamed from: label$delegate, reason: from kotlin metadata */
        @NotNull
        private final ReadOnlyProperty label;

        @NotNull
        private final BaseSuggestionViewModel vm;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedLocationLabelViewHolder(@NotNull View view, @NotNull BaseSuggestionViewModel vm4) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(vm4, "vm");
            this.vm = vm4;
            this.clearAll = KotterKnifeKt.bindView(this, C10001R.id.clear_all);
            this.label = KotterKnifeKt.bindView(this, C10001R.id.label);
            ObservableViewExtensionsKt.subscribeText(vm4.getSuggestionLabelTitleObservable(), getLabel());
        }

        @NotNull
        public final TextView getClearAll() {
            return (TextView) this.clearAll.getValue(this, $$delegatedProperties[0]);
        }

        @NotNull
        public final TextView getLabel() {
            return (TextView) this.label.getValue(this, $$delegatedProperties[1]);
        }

        @NotNull
        public final BaseSuggestionViewModel getVm() {
            return this.vm;
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$SelectedSuggestionCancelListener;", "Landroid/view/View$OnClickListener;", "suggestion", "Lcom/expedia/bookings/data/SuggestionV4;", "position", "", "<init>", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;Lcom/expedia/bookings/data/SuggestionV4;I)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class SelectedSuggestionCancelListener implements View.OnClickListener {
        private final int position;

        @NotNull
        private final SuggestionV4 suggestion;
        final /* synthetic */ BaseSuggestionAdapter this$0;

        public SelectedSuggestionCancelListener(@NotNull BaseSuggestionAdapter baseSuggestionAdapter, SuggestionV4 suggestion, int i14) {
            Intrinsics.checkNotNullParameter(suggestion, "suggestion");
            this.this$0 = baseSuggestionAdapter;
            this.suggestion = suggestion;
            this.position = i14;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v14) {
            if (v14 != null) {
                BaseSuggestionAdapter baseSuggestionAdapter = this.this$0;
                SearchSuggestion searchSuggestion = new SearchSuggestion(this.suggestion);
                if (v14.getId() == C10001R.id.title_textview) {
                    searchSuggestion.setRemoved(false);
                    baseSuggestionAdapter.getViewModel().getSuggestionSelectedSubject().onNext(searchSuggestion);
                } else {
                    searchSuggestion.setRemoved(true);
                    baseSuggestionAdapter.getViewModel().getSuggestionSelectedSubject().onNext(searchSuggestion);
                }
            }
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$SuggestionClickListener;", "Landroid/view/View$OnClickListener;", "suggestion", "Lcom/expedia/bookings/data/SuggestionV4;", "position", "", "<init>", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;Lcom/expedia/bookings/data/SuggestionV4;I)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class SuggestionClickListener implements View.OnClickListener {
        private final int position;

        @NotNull
        private final SuggestionV4 suggestion;
        final /* synthetic */ BaseSuggestionAdapter this$0;

        public SuggestionClickListener(@NotNull BaseSuggestionAdapter baseSuggestionAdapter, SuggestionV4 suggestion, int i14) {
            Intrinsics.checkNotNullParameter(suggestion, "suggestion");
            this.this$0 = baseSuggestionAdapter;
            this.suggestion = suggestion;
            this.position = i14;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v14) {
            if (Constants.RAW_TEXT_SEARCH.equals(this.suggestion.type)) {
                SuggestionV4.RegionNames regionNames = this.suggestion.regionNames;
                regionNames.displayName = regionNames.shortName;
            }
            SearchSuggestion searchSuggestion = new SearchSuggestion(this.suggestion);
            searchSuggestion.setTrackingData(this.this$0.getSuggestionTrackingData(this.suggestion, this.position));
            this.this$0.getViewModel().getSuggestionSelectedSubject().onNext(searchSuggestion);
        }
    }

    /* compiled from: BaseSuggestionAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter$SuggestionLabelViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/eg/android/ui/components/TextView;", "suggestionLabel", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "vm", "<init>", "(Lcom/eg/android/ui/components/TextView;Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;)V", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "getVm", "()Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SuggestionLabelViewHolder extends RecyclerView.AbstractC4667e0 {

        @NotNull
        private final BaseSuggestionViewModel vm;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuggestionLabelViewHolder(@NotNull TextView suggestionLabel, @NotNull BaseSuggestionViewModel vm4) {
            super(suggestionLabel);
            Intrinsics.checkNotNullParameter(suggestionLabel, "suggestionLabel");
            Intrinsics.checkNotNullParameter(vm4, "vm");
            this.vm = vm4;
            ObservableViewExtensionsKt.subscribeText(vm4.getSuggestionLabelTitleObservable(), suggestionLabel);
        }

        @NotNull
        public final BaseSuggestionViewModel getVm() {
            return this.vm;
        }
    }

    public BaseSuggestionAdapter(@NotNull BaseSuggestionAdapterViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.suggestionItems = C41063f.m123527n();
        this.typeSuggestionV4 = 1;
        this.typeLabel = 2;
        this.typeCurrentLocation = 3;
        this.typeRecentSearch = 4;
        this.typeRawQuery = 5;
        this.typeSelectedLocation = 6;
        this.typeSelectedLocationLabel = 7;
        this.googleSearchLogo = 8;
        this.suggestionDropdownVariant = 9;
        this.offlineRecentSearchType = 10;
        getViewModel().getSuggestionItemsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<? extends SuggestionDataItem> list) {
                BaseSuggestionAdapter.this.setSuggestionItems(list);
                BaseSuggestionAdapter.this.notifyDataSetChanged();
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.suggestionItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        SuggestionDataItem suggestionDataItem = this.suggestionItems.get(position);
        if (suggestionDataItem instanceof SuggestionDataItem.SuggestionDropDown) {
            return this.typeSuggestionV4;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.SearchInfoDropDown) {
            return this.typeRecentSearch;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.Label) {
            return this.typeLabel;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.CurrentLocation) {
            return this.typeCurrentLocation;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.RawQuery) {
            return this.typeRawQuery;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.SelectedDropDown) {
            return this.typeSelectedLocation;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.SelectedLocationLabel) {
            return this.typeSelectedLocationLabel;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.GoogleSearchLogo) {
            return this.googleSearchLogo;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.SuggestionDropDownVariant) {
            return this.suggestionDropdownVariant;
        }
        if (suggestionDataItem instanceof SuggestionDataItem.OfflineRecentSearchInfo) {
            return this.offlineRecentSearchType;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getOfflineRecentSearchType() {
        return this.offlineRecentSearchType;
    }

    @NotNull
    public final List<SuggestionDataItem> getSuggestionItems() {
        return this.suggestionItems;
    }

    public SuggestionTrackingData getSuggestionTrackingData(@NotNull SuggestionV4 suggestion, int position) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        return null;
    }

    @NotNull
    public abstract BaseSuggestionViewModel getSuggestionViewModel();

    @NotNull
    public LayoutInflater getViewInflater(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        return layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof SearchInfoViewHolder) {
            SuggestionDataItem suggestionDataItem = this.suggestionItems.get(position);
            Intrinsics.m123813h(suggestionDataItem, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.SearchInfoDropDown");
            SuggestionDataItem.SearchInfoDropDown searchInfoDropDown = (SuggestionDataItem.SearchInfoDropDown) suggestionDataItem;
            SearchInfoViewHolder searchInfoViewHolder = (SearchInfoViewHolder) holder;
            searchInfoViewHolder.getVm().bind(searchInfoDropDown.getSearchInfo());
            searchInfoViewHolder.displayDivider(shouldDisplayDivider(position));
            holder.itemView.setOnClickListener(new SearchInfoClickListener(this, searchInfoDropDown.getSearchInfo()));
            return;
        }
        if (holder instanceof SuggestionViewHolder) {
            SuggestionDataItem suggestionDataItem2 = this.suggestionItems.get(position);
            Intrinsics.m123813h(suggestionDataItem2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.SuggestionDropDown");
            SuggestionDataItem.SuggestionDropDown suggestionDropDown = (SuggestionDataItem.SuggestionDropDown) suggestionDataItem2;
            SuggestionViewHolder suggestionViewHolder = (SuggestionViewHolder) holder;
            suggestionViewHolder.getVm().bind(suggestionDropDown.getSuggestion());
            suggestionViewHolder.displayDivider(shouldDisplayDivider(position));
            holder.itemView.setOnClickListener(new SuggestionClickListener(this, suggestionDropDown.getSuggestion(), position));
            return;
        }
        if (holder instanceof SelectedSuggestionViewHolder) {
            SuggestionDataItem suggestionDataItem3 = this.suggestionItems.get(position);
            Intrinsics.m123813h(suggestionDataItem3, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.SelectedDropDown");
            SuggestionDataItem.SelectedDropDown selectedDropDown = (SuggestionDataItem.SelectedDropDown) suggestionDataItem3;
            SelectedSuggestionViewHolder selectedSuggestionViewHolder = (SelectedSuggestionViewHolder) holder;
            selectedSuggestionViewHolder.getVm().bind(selectedDropDown.getSuggestion());
            selectedSuggestionViewHolder.getCancel().setOnClickListener(new SelectedSuggestionCancelListener(this, selectedDropDown.getSuggestion(), position));
            selectedSuggestionViewHolder.getTitle().setOnClickListener(new SelectedSuggestionCancelListener(this, selectedDropDown.getSuggestion(), position));
            return;
        }
        if (holder instanceof CurrentLocationViewHolder) {
            SuggestionDataItem suggestionDataItem4 = this.suggestionItems.get(position);
            Intrinsics.m123813h(suggestionDataItem4, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.CurrentLocation");
            holder.itemView.setOnClickListener(new SuggestionClickListener(this, ((SuggestionDataItem.CurrentLocation) suggestionDataItem4).getSuggestion(), position));
            return;
        }
        if (holder instanceof SuggestionLabelViewHolder) {
            SuggestionDataItem suggestionDataItem5 = this.suggestionItems.get(position);
            Intrinsics.m123813h(suggestionDataItem5, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.Label");
            ((SuggestionLabelViewHolder) holder).getVm().bindLabel(((SuggestionDataItem.Label) suggestionDataItem5).getSuggestionLabel());
            return;
        }
        if (holder instanceof SelectedLocationLabelViewHolder) {
            SuggestionDataItem suggestionDataItem6 = this.suggestionItems.get(position);
            Intrinsics.m123813h(suggestionDataItem6, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.SelectedLocationLabel");
            SelectedLocationLabelViewHolder selectedLocationLabelViewHolder = (SelectedLocationLabelViewHolder) holder;
            selectedLocationLabelViewHolder.getVm().bindLabel(((SuggestionDataItem.SelectedLocationLabel) suggestionDataItem6).getSuggestionLabel());
            selectedLocationLabelViewHolder.getClearAll().setOnClickListener(new ClearAllClickListener());
            return;
        }
        if (holder instanceof RawQueryViewHolder) {
            SuggestionDataItem suggestionDataItem7 = this.suggestionItems.get(position);
            Intrinsics.m123813h(suggestionDataItem7, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.RawQuery");
            SuggestionDataItem.RawQuery rawQuery = (SuggestionDataItem.RawQuery) suggestionDataItem7;
            ((RawQueryViewHolder) holder).getVm().bind(rawQuery.getSuggestion());
            holder.itemView.setOnClickListener(new SuggestionClickListener(this, rawQuery.getSuggestion(), position));
            return;
        }
        if (holder instanceof TwoLineSuggestionViewHolder) {
            SuggestionDataItem suggestionDataItem8 = this.suggestionItems.get(position);
            Intrinsics.m123813h(suggestionDataItem8, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.SuggestionDropDownVariant");
            SuggestionDataItem.SuggestionDropDownVariant suggestionDropDownVariant = (SuggestionDataItem.SuggestionDropDownVariant) suggestionDataItem8;
            ((TwoLineSuggestionViewHolder) holder).getVm().bind(suggestionDropDownVariant.getSuggestion());
            holder.itemView.setOnClickListener(new SuggestionClickListener(this, suggestionDropDownVariant.getSuggestion(), position));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        BaseSuggestionViewModel suggestionViewModel = getSuggestionViewModel();
        if (viewType == this.typeLabel) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewInflate = getViewInflater(context).inflate(C10001R.layout.suggestion_dropdown_label, parent, false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
            return new SuggestionLabelViewHolder((TextView) viewInflate, suggestionViewModel);
        }
        if (viewType == this.typeSelectedLocationLabel) {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            View viewInflate2 = getViewInflater(context2).inflate(C10001R.layout.selected_location_label, parent, false);
            Intrinsics.m123812g(viewInflate2);
            return new SelectedLocationLabelViewHolder(viewInflate2, suggestionViewModel);
        }
        if (viewType == this.typeCurrentLocation) {
            Context context3 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            View viewInflate3 = getViewInflater(context3).inflate(C10001R.layout.suggestion_dropdown_current_location, parent, false);
            Intrinsics.m123812g(viewInflate3);
            return new CurrentLocationViewHolder(viewInflate3);
        }
        if (viewType == this.typeRecentSearch) {
            Context context4 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            View viewInflate4 = getViewInflater(context4).inflate(C10001R.layout.suggestion_dropdown_item, parent, false);
            Intrinsics.m123813h(viewInflate4, "null cannot be cast to non-null type android.view.ViewGroup");
            return new SearchInfoViewHolder((ViewGroup) viewInflate4, suggestionViewModel);
        }
        if (viewType == this.typeRawQuery) {
            Context context5 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            View viewInflate5 = getViewInflater(context5).inflate(C10001R.layout.suggestion_dropdown_raw_query, parent, false);
            Intrinsics.m123813h(viewInflate5, "null cannot be cast to non-null type android.view.ViewGroup");
            return new RawQueryViewHolder((ViewGroup) viewInflate5, suggestionViewModel);
        }
        if (viewType == this.typeSelectedLocation) {
            Context context6 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            View viewInflate6 = getViewInflater(context6).inflate(C10001R.layout.selected_suggestion_dropdown, parent, false);
            Intrinsics.m123813h(viewInflate6, "null cannot be cast to non-null type android.view.ViewGroup");
            return new SelectedSuggestionViewHolder((ViewGroup) viewInflate6, suggestionViewModel);
        }
        if (viewType == this.googleSearchLogo) {
            Context context7 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            View viewInflate7 = getViewInflater(context7).inflate(C10001R.layout.layout_google_search_logo, parent, false);
            Intrinsics.m123812g(viewInflate7);
            return new GoogleLogoViewHolder(viewInflate7);
        }
        if (viewType == this.suggestionDropdownVariant) {
            Context context8 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            View viewInflate8 = getViewInflater(context8).inflate(C10001R.layout.two_line_typeahead_suggestion_dropdown_item, parent, false);
            Intrinsics.m123813h(viewInflate8, "null cannot be cast to non-null type android.view.ViewGroup");
            return new TwoLineSuggestionViewHolder((ViewGroup) viewInflate8, suggestionViewModel);
        }
        Context context9 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        View viewInflate9 = getViewInflater(context9).inflate(C10001R.layout.suggestion_dropdown_item, parent, false);
        Intrinsics.m123813h(viewInflate9, "null cannot be cast to non-null type android.view.ViewGroup");
        return new SuggestionViewHolder((ViewGroup) viewInflate9, suggestionViewModel);
    }

    public final void setSuggestionItems(@NotNull List<? extends SuggestionDataItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.suggestionItems = list;
    }

    public final boolean shouldDisplayDivider(int position) {
        int i14 = position + 1;
        return i14 < this.suggestionItems.size() && getItemViewType(i14) != this.typeLabel;
    }

    @Override // com.expedia.bookings.androidcommon.utils.suggestion.QueryableBaseSuggestionAdapter
    @NotNull
    public BaseSuggestionAdapterViewModel getViewModel() {
        return this.viewModel;
    }
}
