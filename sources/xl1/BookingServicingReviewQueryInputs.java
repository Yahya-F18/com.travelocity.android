package xl1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.BookingServicingReviewInput;
import md0.BookingServicingStrategyInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingReviewRepo.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lxl1/a;", "", "Lmd0/u40;", "context", "Lmd0/nt;", "strategy", "Lmd0/xs;", "reviewInput", "<init>", "(Lmd0/u40;Lmd0/nt;Lmd0/xs;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/nt;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/nt;", "Lmd0/xs;", "()Lmd0/xs;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xl1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingReviewQueryInputs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingStrategyInput strategy;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingReviewInput reviewInput;

    public BookingServicingReviewQueryInputs(@NotNull ContextInput context, @NotNull BookingServicingStrategyInput strategy, @NotNull BookingServicingReviewInput reviewInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(reviewInput, "reviewInput");
        this.context = context;
        this.strategy = strategy;
        this.reviewInput = reviewInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final BookingServicingReviewInput getReviewInput() {
        return this.reviewInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final BookingServicingStrategyInput getStrategy() {
        return this.strategy;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingReviewQueryInputs)) {
            return false;
        }
        BookingServicingReviewQueryInputs bookingServicingReviewQueryInputs = (BookingServicingReviewQueryInputs) other;
        return Intrinsics.m123810e(this.context, bookingServicingReviewQueryInputs.context) && Intrinsics.m123810e(this.strategy, bookingServicingReviewQueryInputs.strategy) && Intrinsics.m123810e(this.reviewInput, bookingServicingReviewQueryInputs.reviewInput);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.strategy.hashCode()) * 31) + this.reviewInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingReviewQueryInputs(context=" + this.context + ", strategy=" + this.strategy + ", reviewInput=" + this.reviewInput + ")";
    }
}
