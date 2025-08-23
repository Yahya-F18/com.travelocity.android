package com.expedia.bookings.androidcommon.reviews;

import androidx.compose.material.C2844z0;
import androidx.compose.material.EnumC2708a1;
import aw3.InterfaceC5604i;
import d00.TripsReviewCollectionQuery;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewSheetController.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetController;", "", "Landroidx/compose/material/a1;", "drawerValue", "", "onDrawerStateChange", "(Landroidx/compose/material/a1;)Z", "", "observeDrawerState", "()V", "closeSheet", "Law3/i;", "Ld00/e$h;", "getReviewSheetFlow", "()Law3/i;", "reviewSheetFlow", "Landroidx/compose/material/z0;", "getDrawerState", "()Landroidx/compose/material/z0;", "drawerState", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ReviewSheetController {
    void closeSheet();

    @NotNull
    C2844z0 getDrawerState();

    @NotNull
    InterfaceC5604i<TripsReviewCollectionQuery.TripsReviewCollection> getReviewSheetFlow();

    void observeDrawerState();

    boolean onDrawerStateChange(@NotNull EnumC2708a1 drawerValue);
}
