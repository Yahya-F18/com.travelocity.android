package bm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServicingReviewQuery;
import re.BookingServicingReviewResponse;

/* compiled from: BookingServicingReviewVm.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcj/r$a;", "Lre/nb;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcj/r$a;)Lre/nb;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bm1.b */
/* loaded from: classes18.dex */
public final class C6737b {
    @NotNull
    /* renamed from: a */
    public static final BookingServicingReviewResponse m29130a(@NotNull BookingServicingReviewQuery.BookingServicingReview bookingServicingReview) {
        Intrinsics.checkNotNullParameter(bookingServicingReview, "<this>");
        return bookingServicingReview.getPresentation().getBookingServicingReviewResponse();
    }
}
