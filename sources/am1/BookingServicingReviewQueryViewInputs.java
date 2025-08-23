package am1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.BookingServicingReviewInput;
import md0.BookingServicingStrategyInput;
import org.jetbrains.annotations.NotNull;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: BookingServicingReviewQueryView.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, m122960d2 = {"Lam1/a;", "", "Lmd0/nt;", "strategy", "Lmd0/xs;", "reviewInput", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "<init>", "(Lmd0/nt;Lmd0/xs;Lwz2/a;Luz2/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/nt;", "d", "()Lmd0/nt;", "b", "Lmd0/xs;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/xs;", "Lwz2/a;", "()Lwz2/a;", "Luz2/f;", "()Luz2/f;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: am1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingReviewQueryViewInputs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingStrategyInput strategy;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingReviewInput reviewInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81214a cacheStrategy;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC76865f fetchStrategy;

    public BookingServicingReviewQueryViewInputs(@NotNull BookingServicingStrategyInput strategy, @NotNull BookingServicingReviewInput reviewInput, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(reviewInput, "reviewInput");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        this.strategy = strategy;
        this.reviewInput = reviewInput;
        this.cacheStrategy = cacheStrategy;
        this.fetchStrategy = fetchStrategy;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC81214a getCacheStrategy() {
        return this.cacheStrategy;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC76865f getFetchStrategy() {
        return this.fetchStrategy;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final BookingServicingReviewInput getReviewInput() {
        return this.reviewInput;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final BookingServicingStrategyInput getStrategy() {
        return this.strategy;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingReviewQueryViewInputs)) {
            return false;
        }
        BookingServicingReviewQueryViewInputs bookingServicingReviewQueryViewInputs = (BookingServicingReviewQueryViewInputs) other;
        return Intrinsics.m123810e(this.strategy, bookingServicingReviewQueryViewInputs.strategy) && Intrinsics.m123810e(this.reviewInput, bookingServicingReviewQueryViewInputs.reviewInput) && this.cacheStrategy == bookingServicingReviewQueryViewInputs.cacheStrategy && this.fetchStrategy == bookingServicingReviewQueryViewInputs.fetchStrategy;
    }

    public int hashCode() {
        return (((((this.strategy.hashCode() * 31) + this.reviewInput.hashCode()) * 31) + this.cacheStrategy.hashCode()) * 31) + this.fetchStrategy.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingReviewQueryViewInputs(strategy=" + this.strategy + ", reviewInput=" + this.reviewInput + ", cacheStrategy=" + this.cacheStrategy + ", fetchStrategy=" + this.fetchStrategy + ")";
    }
}
