package com.expedia.p125lx.infosite.reviews.viewmodel;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.utils.GuestRatingFormatter;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: LXReviewsRowViewModel.kt */
@ReviewsScope
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00132\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/viewmodel/LXReviewsRowViewModel;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "guestRatingFormatter", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/GuestRatingFormatter;)V", "Lcom/expedia/bookings/data/hotels/NewReview;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "", "getRatingWithDescription", "(Lcom/expedia/bookings/data/hotels/NewReview;)Ljava/lang/String;", "getAuthor", "getDate", "getContent", "getStayDuration", "getTranslateReviewCtaText", "Lvt3/a;", "translateReview", "(Lcom/expedia/bookings/data/hotels/NewReview;)Lvt3/a;", "getRatingAccessibilityLabel", PillElement.JSON_PROPERTY_LABEL, "getRatingAccessiblityText", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXReviewsRowViewModel extends AbstractC4086d1 implements ReviewRowViewModel {
    public static final int $stable = 8;

    @NotNull
    private final GuestRatingFormatter guestRatingFormatter;

    @NotNull
    private final StringSource stringSource;

    public LXReviewsRowViewModel(@NotNull StringSource stringSource, @NotNull GuestRatingFormatter guestRatingFormatter) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(guestRatingFormatter, "guestRatingFormatter");
        this.stringSource = stringSource;
        this.guestRatingFormatter = guestRatingFormatter;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getAuthor(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return null;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    @NotNull
    public String getContent(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return "";
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getDate(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return null;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getRatingAccessibilityLabel(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return null;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    @NotNull
    public String getRatingAccessiblityText(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return this.stringSource.fetchWithPhrase(C10001R.string.hotel_rating_bar_cont_desc_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("rating", new Regex("/5").replace(label, "")), TuplesKt.m122991a("maximum", String.valueOf(this.guestRatingFormatter.getMaxRating()))));
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    @NotNull
    public String getRatingWithDescription(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return "";
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getStayDuration(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return null;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public String getTranslateReviewCtaText(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return null;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel
    public C78331a<String> translateReview(@NotNull NewReview review) {
        Intrinsics.checkNotNullParameter(review, "review");
        return null;
    }
}
