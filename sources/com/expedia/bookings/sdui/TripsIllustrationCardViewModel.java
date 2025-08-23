package com.expedia.bookings.sdui;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m33.InterfaceC46154c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsIllustrationCardViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsIllustrationCardViewModel;", "Lm33/c;", "Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "tag", "<init>", "(Lcom/expedia/bookings/data/DrawableResource;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)V", "component1", "()Lcom/expedia/bookings/data/DrawableResource;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(Lcom/expedia/bookings/data/DrawableResource;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lcom/expedia/bookings/sdui/TripsIllustrationCardViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/DrawableResource;", "getImage", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getTag", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsIllustrationCardViewModel implements InterfaceC46154c {
    public static final int $stable = 8;

    @NotNull
    private final DrawableResource image;
    private final SDUIImpressionAnalytics tag;

    public TripsIllustrationCardViewModel(@NotNull DrawableResource image, SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = image;
        this.tag = sDUIImpressionAnalytics;
    }

    public static /* synthetic */ TripsIllustrationCardViewModel copy$default(TripsIllustrationCardViewModel tripsIllustrationCardViewModel, DrawableResource drawableResource, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            drawableResource = tripsIllustrationCardViewModel.image;
        }
        if ((i14 & 2) != 0) {
            sDUIImpressionAnalytics = tripsIllustrationCardViewModel.tag;
        }
        return tripsIllustrationCardViewModel.copy(drawableResource, sDUIImpressionAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DrawableResource getImage() {
        return this.image;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIImpressionAnalytics getTag() {
        return this.tag;
    }

    @NotNull
    public final TripsIllustrationCardViewModel copy(@NotNull DrawableResource image, SDUIImpressionAnalytics tag) {
        Intrinsics.checkNotNullParameter(image, "image");
        return new TripsIllustrationCardViewModel(image, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsIllustrationCardViewModel)) {
            return false;
        }
        TripsIllustrationCardViewModel tripsIllustrationCardViewModel = (TripsIllustrationCardViewModel) other;
        return Intrinsics.m123810e(this.image, tripsIllustrationCardViewModel.image) && Intrinsics.m123810e(this.tag, tripsIllustrationCardViewModel.tag);
    }

    @Override // m33.InterfaceC46154c
    @NotNull
    public DrawableResource getImage() {
        return this.image;
    }

    public int hashCode() {
        int iHashCode = this.image.hashCode() * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.tag;
        return iHashCode + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsIllustrationCardViewModel(image=" + this.image + ", tag=" + this.tag + ")";
    }

    @Override // kotlin.InterfaceC7551p
    public SDUIImpressionAnalytics getTag() {
        return this.tag;
    }
}
