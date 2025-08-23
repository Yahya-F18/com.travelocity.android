package com.expedia.legacy.search.recentSearch.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.data.flights.RecentSearch;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.C14424R;
import com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: RecentSearchWidgetContainer.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010 \u001a\u00020!R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0014\u0010\u0015R+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\""}, m122960d2 = {"Lcom/expedia/legacy/search/recentSearch/view/RecentSearchWidgetContainer;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "recentSearchWidget", "getRecentSearchWidget", "()Landroid/widget/LinearLayout;", "recentSearchWidget$delegate", "recentSearchChevron", "Landroid/widget/ImageView;", "getRecentSearchChevron", "()Landroid/widget/ImageView;", "recentSearchChevron$delegate", "<set-?>", "Lcom/expedia/legacy/search/recentSearch/vm/RecentSearchViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/legacy/search/recentSearch/vm/RecentSearchViewModel;", "setViewModel", "(Lcom/expedia/legacy/search/recentSearch/vm/RecentSearchViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "setup", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RecentSearchWidgetContainer extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(RecentSearchWidgetContainer.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchWidgetContainer.class, "recentSearchWidget", "getRecentSearchWidget()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchWidgetContainer.class, "recentSearchChevron", "getRecentSearchChevron()Landroid/widget/ImageView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(RecentSearchWidgetContainer.class, "viewModel", "getViewModel()Lcom/expedia/legacy/search/recentSearch/vm/RecentSearchViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: recentSearchChevron$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recentSearchChevron;

    /* renamed from: recentSearchWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recentSearchWidget;

    /* renamed from: recyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recyclerView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSearchWidgetContainer(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.recyclerView = KotterKnifeKt.bindView(this, C14424R.id.recent_search_recyclerview);
        this.recentSearchWidget = KotterKnifeKt.bindView(this, C14424R.id.recent_search_widget);
        this.recentSearchChevron = KotterKnifeKt.bindView(this, C14424R.id.recent_search_header_chevron);
        this.viewModel = Delegates.f160366a.m123904a();
    }

    private final ImageView getRecentSearchChevron() {
        return (ImageView) this.recentSearchChevron.getValue(this, $$delegatedProperties[2]);
    }

    private final LinearLayout getRecentSearchWidget() {
        return (LinearLayout) this.recentSearchWidget.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final RecentSearchViewModel getViewModel() {
        return (RecentSearchViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setViewModel(@NotNull RecentSearchViewModel recentSearchViewModel) {
        Intrinsics.checkNotNullParameter(recentSearchViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], recentSearchViewModel);
    }

    public final void setup() {
        View.inflate(getContext(), C14424R.layout.recent_search_widget, this);
        getRecyclerView().setAdapter(null);
        getRecyclerView().setLayoutManager(null);
        RecyclerView recyclerView = getRecyclerView();
        C78332b<List<RecentSearch>> recentSearchesObservable = getViewModel().getRecentSearchesObservable();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setAdapter(new RecentSearchListAdapter(recentSearchesObservable, context, getViewModel().getSelectedRecentSearch(), getViewModel().getTrackRecentSearchClickObservable()));
        getRecentSearchChevron().setVisibility(8);
        getRecyclerView().setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ObservableViewExtensionsKt.subscribeVisibility(getViewModel().getRecentSearchVisibilityObservable(), getRecentSearchWidget());
    }
}
