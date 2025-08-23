package e60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x60.TripsItemCardGallery;
import x60.TripsItemCardMediaGalleryImageCarousel;

/* compiled from: TripsItemCardMedia.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Le60/c;", "Lma/m0;", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lx60/s0;", "tripsItemCardGallery", "Lx60/k1;", "tripsItemCardMediaGalleryImageCarousel", "<init>", "(Ljava/lang/String;Lke/c2;Lx60/s0;Lx60/k1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lke/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/c2;", PhoneLaunchActivity.TAG, "Lx60/s0;", "b", "()Lx60/s0;", "g", "Lx60/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx60/k1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsItemCardMedia implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Image image;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsItemCardGallery tripsItemCardGallery;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel;

    public TripsItemCardMedia(@NotNull String __typename, Image image, TripsItemCardGallery c81702s0, TripsItemCardMediaGalleryImageCarousel c81679k1) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.image = image;
        this.tripsItemCardGallery = c81702s0;
        this.tripsItemCardMediaGalleryImageCarousel = c81679k1;
    }

    /* renamed from: a, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* renamed from: b, reason: from getter */
    public final TripsItemCardGallery getTripsItemCardGallery() {
        return this.tripsItemCardGallery;
    }

    /* renamed from: c, reason: from getter */
    public final TripsItemCardMediaGalleryImageCarousel getTripsItemCardMediaGalleryImageCarousel() {
        return this.tripsItemCardMediaGalleryImageCarousel;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsItemCardMedia)) {
            return false;
        }
        TripsItemCardMedia tripsItemCardMedia = (TripsItemCardMedia) other;
        return Intrinsics.m123810e(this.__typename, tripsItemCardMedia.__typename) && Intrinsics.m123810e(this.image, tripsItemCardMedia.image) && Intrinsics.m123810e(this.tripsItemCardGallery, tripsItemCardMedia.tripsItemCardGallery) && Intrinsics.m123810e(this.tripsItemCardMediaGalleryImageCarousel, tripsItemCardMedia.tripsItemCardMediaGalleryImageCarousel);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Image image = this.image;
        int iHashCode2 = (iHashCode + (image == null ? 0 : image.hashCode())) * 31;
        TripsItemCardGallery c81702s0 = this.tripsItemCardGallery;
        int iHashCode3 = (iHashCode2 + (c81702s0 == null ? 0 : c81702s0.hashCode())) * 31;
        TripsItemCardMediaGalleryImageCarousel c81679k1 = this.tripsItemCardMediaGalleryImageCarousel;
        return iHashCode3 + (c81679k1 != null ? c81679k1.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsItemCardMedia(__typename=" + this.__typename + ", image=" + this.image + ", tripsItemCardGallery=" + this.tripsItemCardGallery + ", tripsItemCardMediaGalleryImageCarousel=" + this.tripsItemCardMediaGalleryImageCarousel + ")";
    }
}
