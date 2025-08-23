package com.expedia.bookings.sdui;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x33.InterfaceC81549c;

/* compiled from: TripsMarkViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsMarkViewModel;", "Lx33/c;", "Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Lcom/expedia/bookings/data/DrawableResource;)V", "component1", "()Lcom/expedia/bookings/data/DrawableResource;", "copy", "(Lcom/expedia/bookings/data/DrawableResource;)Lcom/expedia/bookings/sdui/TripsMarkViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/DrawableResource;", "getImage", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsMarkViewModel implements InterfaceC81549c {
    public static final int $stable = 8;

    @NotNull
    private final DrawableResource image;

    public TripsMarkViewModel(@NotNull DrawableResource image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = image;
    }

    public static /* synthetic */ TripsMarkViewModel copy$default(TripsMarkViewModel tripsMarkViewModel, DrawableResource drawableResource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            drawableResource = tripsMarkViewModel.image;
        }
        return tripsMarkViewModel.copy(drawableResource);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DrawableResource getImage() {
        return this.image;
    }

    @NotNull
    public final TripsMarkViewModel copy(@NotNull DrawableResource image) {
        Intrinsics.checkNotNullParameter(image, "image");
        return new TripsMarkViewModel(image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsMarkViewModel) && Intrinsics.m123810e(this.image, ((TripsMarkViewModel) other).image);
    }

    @Override // x33.InterfaceC81549c
    @NotNull
    public DrawableResource getImage() {
        return this.image;
    }

    public int hashCode() {
        return this.image.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsMarkViewModel(image=" + this.image + ")";
    }
}
