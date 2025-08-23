package com.expedia.p125lx.infosite.reviews.widget;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.MoreInfo;
import com.expedia.bookings.reviews.viewmodel.ReviewDisclaimerPopUpViewModel;
import com.expedia.p125lx.dependency.LXDependencySource;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: ILXReviewWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u000eR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u000eR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u000eR\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/widget/ILXReviewWidgetViewModel;", "", "", "cleanUp", "()V", "lxReviewInfoIconDialogClickedClose", "lxReviewInfoIconDialogClickedOpen", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "", "getRecommendationScoreTextStream", "()Lvt3/b;", "recommendationScoreTextStream", "getRecommendationTextStream", "recommendationTextStream", "", "getReviewSectionVisibility", "reviewSectionVisibility", "getReviewsClickObserver", "reviewsClickObserver", "getShowBexApiReviews", "showBexApiReviews", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "getSeeAllReviewTextStream", "seeAllReviewTextStream", "Lcom/expedia/bookings/data/hotels/MoreInfo;", "getReviewCountAndDisclaimerStream", "reviewCountAndDisclaimerStream", "getSeeAllReviewContDesc", "seeAllReviewContDesc", "getRecommendatiionRating3pContentDescription", "recommendatiionRating3pContentDescription", "Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "getReviewDisclaimerPopUpViewModel", "()Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "reviewDisclaimerPopUpViewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ILXReviewWidgetViewModel {

    /* compiled from: ILXReviewWidgetViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void cleanUp(@NotNull ILXReviewWidgetViewModel iLXReviewWidgetViewModel) {
            iLXReviewWidgetViewModel.getCompositeDisposable().m264282e();
        }
    }

    void cleanUp();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    LXDependencySource getLxDependencySource();

    @NotNull
    C78332b<String> getRecommendatiionRating3pContentDescription();

    @NotNull
    C78332b<String> getRecommendationScoreTextStream();

    @NotNull
    C78332b<String> getRecommendationTextStream();

    @NotNull
    C78332b<MoreInfo> getReviewCountAndDisclaimerStream();

    @NotNull
    ReviewDisclaimerPopUpViewModel getReviewDisclaimerPopUpViewModel();

    @NotNull
    C78332b<Boolean> getReviewSectionVisibility();

    @NotNull
    C78332b<Unit> getReviewsClickObserver();

    @NotNull
    C78332b<String> getSeeAllReviewContDesc();

    @NotNull
    C78332b<String> getSeeAllReviewTextStream();

    @NotNull
    C78332b<String> getShowBexApiReviews();

    @NotNull
    StringSource getStringSource();

    void lxReviewInfoIconDialogClickedClose();

    void lxReviewInfoIconDialogClickedOpen();
}
