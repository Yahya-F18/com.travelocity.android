package com.expedia.hotels.reviews.dagger.modules;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.hotels.reviews.recycler.adapter.items.p119vm.HotelReviewHeaderViewModel;
import com.expedia.hotels.reviews.recycler.adapter.items.p119vm.HotelReviewRowViewModelImpl;
import com.expedia.hotels.reviews.repository.ReviewsNetworkDataSource;
import com.expedia.hotels.reviews.repository.ReviewsRepositoryImpl;
import com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;

/* compiled from: HotelReviewsModule.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u001a\u001a\u00020\u00192\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001e\u001a\u00020\u001d2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/hotels/reviews/dagger/modules/HotelReviewsModule;", "", "<init>", "()V", "Lcom/expedia/hotels/reviews/repository/ReviewsRepositoryImpl;", "reviewsRepositoryImpl", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "provideReviewsRepository", "(Lcom/expedia/hotels/reviews/repository/ReviewsRepositoryImpl;)Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/hotels/reviews/repository/ReviewsNetworkDataSource;", "provideReviewsDataSource", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lcom/expedia/hotels/reviews/repository/ReviewsNetworkDataSource;", "Lxt3/a;", "Lcom/expedia/hotels/reviews/viewmodel/HotelsReviewActivityViewModelImpl;", "viewModelProvider", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "factory", "Landroidx/appcompat/app/AppCompatActivity;", "appCompatActivity", "Lcom/expedia/bookings/reviews/viewmodel/ReviewsActivityViewModel;", "provideReviewsViewModel", "(Lxt3/a;Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;Landroidx/appcompat/app/AppCompatActivity;)Lcom/expedia/bookings/reviews/viewmodel/ReviewsActivityViewModel;", "Lcom/expedia/hotels/reviews/recycler/adapter/items/vm/HotelReviewRowViewModelImpl;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "provideReviewRowViewModel", "(Lxt3/a;Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;Landroidx/appcompat/app/AppCompatActivity;)Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "providesReviewHeaderViewModel", "()Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelReviewsModule {
    public static final int $stable = 0;

    @ReviewsScope
    @NotNull
    public final ReviewRowViewModel provideReviewRowViewModel(@NotNull InterfaceC83974a<HotelReviewRowViewModelImpl> viewModelProvider, @NotNull ViewModelFactory factory, @NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        return (ReviewRowViewModel) factory.newViewModel((FragmentActivity) appCompatActivity, (InterfaceC83974a) viewModelProvider);
    }

    @ReviewsScope
    @NotNull
    public final ReviewsNetworkDataSource provideReviewsDataSource(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new ReviewsNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider.getContextInput(), stringSource);
    }

    @ReviewsScope
    @NotNull
    public final ReviewsRepository provideReviewsRepository(@NotNull ReviewsRepositoryImpl reviewsRepositoryImpl) {
        Intrinsics.checkNotNullParameter(reviewsRepositoryImpl, "reviewsRepositoryImpl");
        return reviewsRepositoryImpl;
    }

    @ReviewsScope
    @NotNull
    public final ReviewsActivityViewModel provideReviewsViewModel(@NotNull InterfaceC83974a<HotelsReviewActivityViewModelImpl> viewModelProvider, @NotNull ViewModelFactory factory, @NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        return (ReviewsActivityViewModel) factory.newViewModel((FragmentActivity) appCompatActivity, (InterfaceC83974a) viewModelProvider);
    }

    @ReviewsScope
    @NotNull
    public final ReviewsHeaderViewModel providesReviewHeaderViewModel() {
        return new HotelReviewHeaderViewModel();
    }
}
