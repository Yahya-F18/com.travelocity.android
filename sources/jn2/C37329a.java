package jn2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import i00.AndroidProductDetailPageReviewsOverviewComponentQuery;
import k00.ReviewsCarouselCardFragment;
import k00.UISecondaryButtonFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import re.IconFragment;

/* compiled from: ProductReviewsOverviewExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005*\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\u0007\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Li00/a$o;", "", PhoneLaunchActivity.TAG, "(Li00/a$o;Landroidx/compose/runtime/a;I)I", "Li00/a$d;", "Lke/l;", "d", "(Li00/a$d;)Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lk00/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk00/j0;)Lke/l;", "b", "e", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jn2.a */
/* loaded from: classes2.dex */
public final class C37329a {
    /* renamed from: a */
    public static final ClientSideAnalytics m111571a(@NotNull ReviewsCarouselCardFragment reviewsCarouselCardFragment) {
        Intrinsics.checkNotNullParameter(reviewsCarouselCardFragment, "<this>");
        ReviewsCarouselCardFragment.ImpressionAnalytics impressionAnalytics = reviewsCarouselCardFragment.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m111572b(@NotNull AndroidProductDetailPageReviewsOverviewComponentQuery.Data data) {
        AndroidProductDetailPageReviewsOverviewComponentQuery.ImpressionAnalytics impressionAnalytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview = data.getReviewsOverview();
        if (reviewsOverview == null || (impressionAnalytics = reviewsOverview.getImpressionAnalytics()) == null) {
            return null;
        }
        return impressionAnalytics.getClientSideAnalytics();
    }

    /* renamed from: c */
    public static final ClientSideAnalytics m111573c(@NotNull AndroidProductDetailPageReviewsOverviewComponentQuery.Data data) {
        AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel carousel;
        AndroidProductDetailPageReviewsOverviewComponentQuery.PreviousButton previousButton;
        UISecondaryButtonFragment uISecondaryButtonFragment;
        UISecondaryButtonFragment.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview = data.getReviewsOverview();
        if (reviewsOverview == null || (carousel = reviewsOverview.getCarousel()) == null || (previousButton = carousel.getPreviousButton()) == null || (uISecondaryButtonFragment = previousButton.getUISecondaryButtonFragment()) == null || (analytics = uISecondaryButtonFragment.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: d */
    public static final ClientSideAnalytics m111574d(@NotNull AndroidProductDetailPageReviewsOverviewComponentQuery.Data data) {
        AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel carousel;
        AndroidProductDetailPageReviewsOverviewComponentQuery.NextButton nextButton;
        UISecondaryButtonFragment uISecondaryButtonFragment;
        UISecondaryButtonFragment.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview = data.getReviewsOverview();
        if (reviewsOverview == null || (carousel = reviewsOverview.getCarousel()) == null || (nextButton = carousel.getNextButton()) == null || (uISecondaryButtonFragment = nextButton.getUISecondaryButtonFragment()) == null || (analytics = uISecondaryButtonFragment.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: e */
    public static final ClientSideAnalytics m111575e(@NotNull AndroidProductDetailPageReviewsOverviewComponentQuery.Data data) {
        AndroidProductDetailPageReviewsOverviewComponentQuery.SeeAllReviewsButton seeAllReviewsButton;
        UISecondaryButtonFragment uISecondaryButtonFragment;
        UISecondaryButtonFragment.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview = data.getReviewsOverview();
        if (reviewsOverview == null || (seeAllReviewsButton = reviewsOverview.getSeeAllReviewsButton()) == null || (uISecondaryButtonFragment = seeAllReviewsButton.getUISecondaryButtonFragment()) == null || (analytics = uISecondaryButtonFragment.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: f */
    public static final int m111576f(@NotNull AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, InterfaceC3048a interfaceC3048a, int i14) {
        UISecondaryButtonFragment uISecondaryButtonFragment;
        UISecondaryButtonFragment.Icon icon;
        IconFragment iconFragment;
        Intrinsics.checkNotNullParameter(reviewsOverview, "<this>");
        interfaceC3048a.mo12271u(451087212);
        if (C3049b.m12463J()) {
            C3049b.m12472S(451087212, i14, -1, "com.eg.shareduicomponents.product.reviewsoverview.extensions.toDrawable (ProductReviewsOverviewExtensions.kt:11)");
        }
        AndroidProductDetailPageReviewsOverviewComponentQuery.SeeAllReviewsButton seeAllReviewsButton = reviewsOverview.getSeeAllReviewsButton();
        String token = (seeAllReviewsButton == null || (uISecondaryButtonFragment = seeAllReviewsButton.getUISecondaryButtonFragment()) == null || (icon = uISecondaryButtonFragment.getIcon()) == null || (iconFragment = icon.getIconFragment()) == null) ? null : iconFragment.getToken();
        Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048a, 0, 1) : null;
        int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__arrow_forward;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iIntValue;
    }
}
