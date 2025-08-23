package com.expedia.legacy.rateDetails.upsell;

import com.expedia.legacy.rateDetails.upsell.data.ShowMoreUpSellDialogData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellShowMoreDialogWidgetManager.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/UpsellShowMoreDialogWidgetManager;", "", "basicAmenity", "", "Lkotlin/Pair;", "", "", "cabinClass", "showMoreData", "Lcom/expedia/legacy/rateDetails/upsell/data/ShowMoreUpSellDialogData;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/expedia/legacy/rateDetails/upsell/data/ShowMoreUpSellDialogData;)V", "getBasicAmenity", "()Ljava/util/List;", "getCabinClass", "()Ljava/lang/String;", "getShowMoreData", "()Lcom/expedia/legacy/rateDetails/upsell/data/ShowMoreUpSellDialogData;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UpsellShowMoreDialogWidgetManager {
    public static final int $stable = 8;

    @NotNull
    private final List<Pair<Integer, String>> basicAmenity;

    @NotNull
    private final String cabinClass;

    @NotNull
    private final ShowMoreUpSellDialogData showMoreData;

    public UpsellShowMoreDialogWidgetManager(@NotNull List<Pair<Integer, String>> basicAmenity, @NotNull String cabinClass, @NotNull ShowMoreUpSellDialogData showMoreData) {
        Intrinsics.checkNotNullParameter(basicAmenity, "basicAmenity");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(showMoreData, "showMoreData");
        this.basicAmenity = basicAmenity;
        this.cabinClass = cabinClass;
        this.showMoreData = showMoreData;
    }

    @NotNull
    public final List<Pair<Integer, String>> getBasicAmenity() {
        return this.basicAmenity;
    }

    @NotNull
    public final String getCabinClass() {
        return this.cabinClass;
    }

    @NotNull
    public final ShowMoreUpSellDialogData getShowMoreData() {
        return this.showMoreData;
    }
}
