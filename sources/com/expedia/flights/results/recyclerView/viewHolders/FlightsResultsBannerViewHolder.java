package com.expedia.flights.results.recyclerView.viewHolders;

import com.expedia.android.design.component.UDSBanner;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.flights.network.data.FlightsResultsBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsResultsBannerViewHolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsBannerViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "root", "Lcom/expedia/android/design/component/UDSBanner;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "<init>", "(Lcom/expedia/android/design/component/UDSBanner;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "getRoot", "()Lcom/expedia/android/design/component/UDSBanner;", "getNamedDrawableFinder", "()Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "bind", "", "data", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultsBannerViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final UDSBanner root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsBannerViewHolder(@NotNull UDSBanner root, @NotNull NamedDrawableFinder namedDrawableFinder) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        this.root = root;
        this.namedDrawableFinder = namedDrawableFinder;
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof FlightsResultsBanner)) {
            this.root.setVisibility(8);
            return;
        }
        FlightsResultsBanner flightsResultsBanner = (FlightsResultsBanner) data;
        this.root.setBody(flightsResultsBanner.getMessage());
        this.root.setLeftIconImage(this.namedDrawableFinder.getIconDrawableFromName(flightsResultsBanner.getLeftIconId()));
    }

    @NotNull
    public final NamedDrawableFinder getNamedDrawableFinder() {
        return this.namedDrawableFinder;
    }

    @NotNull
    public final UDSBanner getRoot() {
        return this.root;
    }
}
