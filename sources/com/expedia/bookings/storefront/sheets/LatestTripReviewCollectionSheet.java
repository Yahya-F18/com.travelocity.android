package com.expedia.bookings.storefront.sheets;

import androidx.compose.material.C2844z0;
import f00.ReviewCollectionSheet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LatestTripReviewCollectionSheet.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/storefront/sheets/LatestTripReviewCollectionSheet;", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetItem;", "Lf00/v0;", "sheet", "Landroidx/compose/material/z0;", "state", "<init>", "(Lf00/v0;Landroidx/compose/material/z0;)V", "component1", "()Lf00/v0;", "component2", "()Landroidx/compose/material/z0;", "copy", "(Lf00/v0;Landroidx/compose/material/z0;)Lcom/expedia/bookings/storefront/sheets/LatestTripReviewCollectionSheet;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lf00/v0;", "getSheet", "Landroidx/compose/material/z0;", "getState", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetId;", "id", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetId;", "getId", "()Lcom/expedia/bookings/storefront/sheets/StorefrontSheetId;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LatestTripReviewCollectionSheet implements StorefrontSheetItem {
    public static final int $stable = 8;

    @NotNull
    private final StorefrontSheetId id;

    @NotNull
    private final ReviewCollectionSheet sheet;

    @NotNull
    private final C2844z0 state;

    public LatestTripReviewCollectionSheet(@NotNull ReviewCollectionSheet sheet, @NotNull C2844z0 state) {
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(state, "state");
        this.sheet = sheet;
        this.state = state;
        this.id = StorefrontSheetId.LATEST_TRIP_REVIEW_COLLECTION_SHEET;
    }

    public static /* synthetic */ LatestTripReviewCollectionSheet copy$default(LatestTripReviewCollectionSheet latestTripReviewCollectionSheet, ReviewCollectionSheet reviewCollectionSheet, C2844z0 c2844z0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            reviewCollectionSheet = latestTripReviewCollectionSheet.sheet;
        }
        if ((i14 & 2) != 0) {
            c2844z0 = latestTripReviewCollectionSheet.state;
        }
        return latestTripReviewCollectionSheet.copy(reviewCollectionSheet, c2844z0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ReviewCollectionSheet getSheet() {
        return this.sheet;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final C2844z0 getState() {
        return this.state;
    }

    @NotNull
    public final LatestTripReviewCollectionSheet copy(@NotNull ReviewCollectionSheet sheet, @NotNull C2844z0 state) {
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(state, "state");
        return new LatestTripReviewCollectionSheet(sheet, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestTripReviewCollectionSheet)) {
            return false;
        }
        LatestTripReviewCollectionSheet latestTripReviewCollectionSheet = (LatestTripReviewCollectionSheet) other;
        return Intrinsics.m123810e(this.sheet, latestTripReviewCollectionSheet.sheet) && Intrinsics.m123810e(this.state, latestTripReviewCollectionSheet.state);
    }

    @Override // com.expedia.bookings.storefront.sheets.StorefrontSheetItem
    @NotNull
    public StorefrontSheetId getId() {
        return this.id;
    }

    @NotNull
    public final ReviewCollectionSheet getSheet() {
        return this.sheet;
    }

    @NotNull
    public final C2844z0 getState() {
        return this.state;
    }

    public int hashCode() {
        return (this.sheet.hashCode() * 31) + this.state.hashCode();
    }

    @NotNull
    public String toString() {
        return "LatestTripReviewCollectionSheet(sheet=" + this.sheet + ", state=" + this.state + ")";
    }
}
