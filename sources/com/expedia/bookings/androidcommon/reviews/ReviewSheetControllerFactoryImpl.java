package com.expedia.bookings.androidcommon.reviews;

import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.IoUtilsWrapper;
import d00.TripsReviewCollectionQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: ReviewSheetControllerFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetControllerFactoryImpl;", "Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetControllerFactory;", "Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;", "ioUtils", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;)V", "Lxv3/o0;", "scope", "Law3/i;", "Ld00/e$h;", "upstream", "Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetController;", "create", "(Lxv3/o0;Law3/i;)Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetController;", "Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ReviewSheetControllerFactoryImpl implements ReviewSheetControllerFactory {
    public static final int $stable = 8;

    @NotNull
    private final IoUtilsWrapper ioUtils;

    public ReviewSheetControllerFactoryImpl(@NotNull IoUtilsWrapper ioUtils) {
        Intrinsics.checkNotNullParameter(ioUtils, "ioUtils");
        this.ioUtils = ioUtils;
    }

    @Override // com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerFactory
    @NotNull
    public ReviewSheetController create(@NotNull InterfaceC84103o0 scope, @NotNull InterfaceC5604i<TripsReviewCollectionQuery.TripsReviewCollection> upstream) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        return new ReviewSheetControllerImpl(upstream, scope, this.ioUtils);
    }
}
