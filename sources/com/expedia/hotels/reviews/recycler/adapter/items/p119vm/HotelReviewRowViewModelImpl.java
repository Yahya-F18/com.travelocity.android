package com.expedia.hotels.reviews.recycler.adapter.items.p119vm;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.bookings.data.hotels.TranslationInfo;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelReviewRowViewModelImpl.kt */
@ReviewsScope
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u0019\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u0019\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00192\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/hotels/reviews/recycler/adapter/items/vm/HotelReviewRowViewModelImpl;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "reviewsRepository", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "reviewsTracking", "<init>", "(Lcom/expedia/bookings/reviews/repository/ReviewsRepository;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;)V", "Lcom/expedia/bookings/data/hotels/NewReview;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "", "getRatingWithDescription", "(Lcom/expedia/bookings/data/hotels/NewReview;)Ljava/lang/String;", "getRatingAccessibilityLabel", PillElement.JSON_PROPERTY_LABEL, "getRatingAccessiblityText", "(Ljava/lang/String;)Ljava/lang/String;", "getAuthor", "getDate", "getContent", "getTranslateReviewCtaText", "getStayDuration", "Lvt3/a;", "translateReview", "(Lcom/expedia/bookings/data/hotels/NewReview;)Lvt3/a;", "", "onCleared", "()V", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelReviewRowViewModelImpl extends AbstractC4086d1 implements ReviewRowViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final ReviewsRepository reviewsRepository;

    @NotNull
    private final ReviewsTracking reviewsTracking;

    @NotNull
    private final StringSource stringSource;

    public HotelReviewRowViewModelImpl(@NotNull ReviewsRepository reviewsRepository, @NotNull StringSource stringSource, @NotNull ReviewsTracking reviewsTracking) {
        Intrinsics.checkNotNullParameter(reviewsRepository, "reviewsRepository");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(reviewsTracking, "reviewsTracking");
        this.reviewsRepository = reviewsRepository;
        this.stringSource = stringSource;
        this.reviewsTracking = reviewsTracking;
        this.compositeDisposable = new C83961b();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getAuthor(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return review.getAuthor();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    @NotNull
    public String getContent(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        String translatedText = review.getTranslatedText();
        return (!review.isTranslated() || translatedText == null) ? StringsKt.m130352t1(review.getText()).toString() : StringsKt.m130352t1(translatedText).toString();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getDate(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return review.getSubmissionDate();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getRatingAccessibilityLabel(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return review.getRating().getRatingAccessibilityText();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    @NotNull
    public String getRatingAccessiblityText(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return "";
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    @NotNull
    public String getRatingWithDescription(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        StringSource stringSource = this.stringSource;
        int i14 = C15181R.string.user_review_TEMPLATE;
        Pair pairM122991a = TuplesKt.m122991a(Navigation.NAV_CUSTOMER_RECOMMENDATION, review.getRating().getRatingScore());
        String superlative = review.getRating().getSuperlative();
        if (superlative == null) {
            superlative = "";
        }
        return stringSource.fetchWithPhrase(i14, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("superlative", superlative)));
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getStayDuration(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return review.getStayDuration();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getTranslateReviewCtaText(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        TranslationInfo translationInfo = review.getTranslationInfo();
        if (translationInfo != null) {
            return review.isTranslated() ? translationInfo.getSeeOriginalText() : translationInfo.getTranslationCallToActionLabel();
        }
        return null;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public C78331a<String> translateReview(@NotNull final NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        final C78331a<String> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        final TranslationInfo translationInfo = review.getTranslationInfo();
        if (translationInfo == null) {
            return null;
        }
        if (review.isTranslated()) {
            review.setTranslated(false);
            c78331aM246046c.onNext(translationInfo.getTranslationCallToActionLabel());
            return c78331aM246046c;
        }
        if (review.getTranslatedText() != null) {
            review.setTranslated(true);
            c78331aM246046c.onNext(translationInfo.getSeeOriginalText());
            return c78331aM246046c;
        }
        ReviewsRepository reviewsRepository = this.reviewsRepository;
        String hotelId = review.getHotelId();
        String reviewId = review.getReviewId();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        InterfaceC83962c interfaceC83962cSubscribe = reviewsRepository.translateReview(hotelId, reviewId, locale).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.recycler.adapter.items.vm.HotelReviewRowViewModelImpl.translateReview.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<NewReview> resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                if (resp instanceof EGResult.Success) {
                    review.setTranslatedText(((NewReview) ((EGResult.Success) resp).getData()).getText());
                    review.setTranslated(true);
                    c78331aM246046c.onNext(translationInfo.getSeeOriginalText());
                    this.reviewsTracking.trackTranslateClick(null);
                    return;
                }
                if (resp instanceof EGResult.Loading) {
                    c78331aM246046c.onNext(translationInfo.getLoadingTranslationText());
                } else {
                    if (!(resp instanceof EGResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    review.setTranslated(false);
                    c78331aM246046c.onNext(translationInfo.getTranslationCallToActionLabel());
                    this.reviewsTracking.trackTranslateClick(((EGResult.Error) resp).getThrowable().getMessage());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        return c78331aM246046c;
    }
}
