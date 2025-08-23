package com.expedia.p125lx.infosite.reviews.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.NoOpFilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.NoOpSortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.data.p075lx.LXReviewsSortAndFilter;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsFactory;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsCompositeFilterAdapter;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapperImpl;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterViewModel;
import com.expedia.p125lx.infosite.reviews.services.LXReviewsNetworkDataSource;
import com.expedia.p125lx.infosite.reviews.services.LXReviewsRepository;
import com.expedia.p125lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel;
import com.expedia.p125lx.infosite.reviews.viewmodel.LXReviewsHeaderViewModel;
import com.expedia.p125lx.infosite.reviews.viewmodel.LXReviewsRowViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;

/* compiled from: LXReviewsModule.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u001a\u001a\u00020\u00192\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001e\u001a\u00020\u001d2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u0010\u0016\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J'\u0010?\u001a\u0002062\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/dagger/LXReviewsModule;", "", "<init>", "()V", "Lcom/expedia/lx/infosite/reviews/services/LXReviewsRepository;", "reviewsRepositoryImpl", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "provideReviewsRepository", "(Lcom/expedia/lx/infosite/reviews/services/LXReviewsRepository;)Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/lx/infosite/reviews/services/LXReviewsNetworkDataSource;", "provideReviewsDataSource", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/Rx3ApolloSource;)Lcom/expedia/lx/infosite/reviews/services/LXReviewsNetworkDataSource;", "Lxt3/a;", "Lcom/expedia/lx/infosite/reviews/viewmodel/LXReviewsActivityViewModel;", "viewModelProvider", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "factory", "Landroidx/appcompat/app/AppCompatActivity;", "appCompatActivity", "Lcom/expedia/bookings/reviews/viewmodel/ReviewsActivityViewModel;", "provideReviewsViewModel", "(Lxt3/a;Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;Landroidx/appcompat/app/AppCompatActivity;)Lcom/expedia/bookings/reviews/viewmodel/ReviewsActivityViewModel;", "Lcom/expedia/lx/infosite/reviews/viewmodel/LXReviewsRowViewModel;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "provideReviewRowViewModel", "(Lxt3/a;Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;Landroidx/appcompat/app/AppCompatActivity;)Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewsCompositeFilterAdapter;", "lxFilterAdapter", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;", "provideReviewsFilterAdapter", "(Lcom/expedia/lx/infosite/reviews/filter/LXReviewsCompositeFilterAdapter;)Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterViewModel;", "lxFilterViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "provideReviewsFilterViewModel", "(Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterViewModel;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "provideFilterSearchSuggestionViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "provideSortAndFilterSharedUIViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapperImpl;", "lxReviewsFilterMapperImpl", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapper;", "provideReviewsFilterMapper", "(Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapperImpl;)Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapper;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsFactory;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "provideReviewAdapter", "(Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsFactory;)Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "inflaterSource", "reviewRowViewModel", "Lcom/expedia/lx/infosite/reviews/viewmodel/LXReviewsHeaderViewModel;", "headerViewModel", "provideReviewFactory", "(Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;Lcom/expedia/lx/infosite/reviews/viewmodel/LXReviewsHeaderViewModel;)Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsFactory;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXReviewsModule {
    public static final int $stable = 0;

    @ReviewsScope
    @NotNull
    public final FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel() {
        return new NoOpFilterSearchSuggestionViewModel();
    }

    @ReviewsScope
    @NotNull
    public final ReviewsRecyclerAdapter provideReviewAdapter(@NotNull ReviewsFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new ReviewsRecyclerAdapter(factory);
    }

    @ReviewsScope
    @NotNull
    public final ReviewsFactory provideReviewFactory(@NotNull EGLayoutInflater inflaterSource, @NotNull ReviewRowViewModel reviewRowViewModel, @NotNull LXReviewsHeaderViewModel headerViewModel) {
        Intrinsics.checkNotNullParameter(inflaterSource, "inflaterSource");
        Intrinsics.checkNotNullParameter(reviewRowViewModel, "reviewRowViewModel");
        Intrinsics.checkNotNullParameter(headerViewModel, "headerViewModel");
        return new ReviewsFactory(inflaterSource, reviewRowViewModel, headerViewModel);
    }

    @ReviewsScope
    @NotNull
    public final ReviewRowViewModel provideReviewRowViewModel(@NotNull InterfaceC83974a<LXReviewsRowViewModel> viewModelProvider, @NotNull ViewModelFactory factory, @NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        return (ReviewRowViewModel) factory.newViewModel((FragmentActivity) appCompatActivity, (InterfaceC83974a) viewModelProvider);
    }

    @ReviewsScope
    @NotNull
    public final LXReviewsNetworkDataSource provideReviewsDataSource(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new LXReviewsNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider.getContextInput(), rx3ApolloSource);
    }

    @ReviewsScope
    @NotNull
    public final CompositeFilterAdapter<LXReviewsSortAndFilter> provideReviewsFilterAdapter(@NotNull LXReviewsCompositeFilterAdapter lxFilterAdapter) {
        Intrinsics.checkNotNullParameter(lxFilterAdapter, "lxFilterAdapter");
        return lxFilterAdapter;
    }

    @ReviewsScope
    @NotNull
    public final LXReviewsFilterMapper provideReviewsFilterMapper(@NotNull LXReviewsFilterMapperImpl lxReviewsFilterMapperImpl) {
        Intrinsics.checkNotNullParameter(lxReviewsFilterMapperImpl, "lxReviewsFilterMapperImpl");
        return lxReviewsFilterMapperImpl;
    }

    @ReviewsScope
    @NotNull
    public final FilterViewModel provideReviewsFilterViewModel(@NotNull LXReviewsFilterViewModel lxFilterViewModel) {
        Intrinsics.checkNotNullParameter(lxFilterViewModel, "lxFilterViewModel");
        return lxFilterViewModel;
    }

    @ReviewsScope
    @NotNull
    public final ReviewsRepository provideReviewsRepository(@NotNull LXReviewsRepository reviewsRepositoryImpl) {
        Intrinsics.checkNotNullParameter(reviewsRepositoryImpl, "reviewsRepositoryImpl");
        return reviewsRepositoryImpl;
    }

    @ReviewsScope
    @NotNull
    public final ReviewsActivityViewModel provideReviewsViewModel(@NotNull InterfaceC83974a<LXReviewsActivityViewModel> viewModelProvider, @NotNull ViewModelFactory factory, @NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        return (ReviewsActivityViewModel) factory.newViewModel((FragmentActivity) appCompatActivity, (InterfaceC83974a) viewModelProvider);
    }

    @ReviewsScope
    @NotNull
    public final SortAndFilterSharedUIViewModel provideSortAndFilterSharedUIViewModel() {
        return new NoOpSortAndFilterSharedUIViewModel();
    }
}
