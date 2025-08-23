package hw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import e60.TripsItemCardMedia;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x60.TripsItemCardGallery;
import x60.TripsItemCardMediaGalleryImageCarousel;

/* compiled from: TripsItemCardMediaType.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0004\u0003\u0002\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m122960d2 = {"Lhw2/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Lhw2/b$a;", "Lhw2/b$b;", "Lhw2/b$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw2.b */
/* loaded from: classes2.dex */
public interface InterfaceC33205b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f125121a;

    /* compiled from: TripsItemCardMediaType.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhw2/b$a;", "Lhw2/b;", "Lx60/s0;", "gallery", "<init>", "(Lx60/s0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lx60/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx60/s0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hw2.b$a, reason: from toString */
    public static final /* data */ class CardGallery implements InterfaceC33205b {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsItemCardGallery gallery;

        public CardGallery(@NotNull TripsItemCardGallery gallery) {
            Intrinsics.checkNotNullParameter(gallery, "gallery");
            this.gallery = gallery;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsItemCardGallery getGallery() {
            return this.gallery;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CardGallery) && Intrinsics.m123810e(this.gallery, ((CardGallery) other).gallery);
        }

        public int hashCode() {
            return this.gallery.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardGallery(gallery=" + this.gallery + ")";
        }
    }

    /* compiled from: TripsItemCardMediaType.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhw2/b$b;", "Lhw2/b;", "Lx60/k1;", "carousel", "<init>", "(Lx60/k1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lx60/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx60/k1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hw2.b$b, reason: from toString */
    public static final /* data */ class CardGalleryImageCarousel implements InterfaceC33205b {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsItemCardMediaGalleryImageCarousel carousel;

        public CardGalleryImageCarousel(@NotNull TripsItemCardMediaGalleryImageCarousel carousel) {
            Intrinsics.checkNotNullParameter(carousel, "carousel");
            this.carousel = carousel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsItemCardMediaGalleryImageCarousel getCarousel() {
            return this.carousel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CardGalleryImageCarousel) && Intrinsics.m123810e(this.carousel, ((CardGalleryImageCarousel) other).carousel);
        }

        public int hashCode() {
            return this.carousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardGalleryImageCarousel(carousel=" + this.carousel + ")";
        }
    }

    /* compiled from: TripsItemCardMediaType.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhw2/b$c;", "Lhw2/b;", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Lke/c2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lke/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/c2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hw2.b$c, reason: from toString */
    public static final /* data */ class CardImage implements InterfaceC33205b {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public CardImage(@NotNull Image image) {
            Intrinsics.checkNotNullParameter(image, "image");
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CardImage) && Intrinsics.m123810e(this.image, ((CardImage) other).image);
        }

        public int hashCode() {
            return this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardImage(image=" + this.image + ")";
        }
    }

    /* compiled from: TripsItemCardMediaType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lhw2/b$d;", "", "<init>", "()V", "Le60/c;", "media", "Lhw2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le60/c;)Lhw2/b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hw2.b$d, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f125121a = new Companion();

        /* renamed from: a */
        public final InterfaceC33205b m98359a(@NotNull TripsItemCardMedia media) {
            Intrinsics.checkNotNullParameter(media, "media");
            if (media.getImage() != null) {
                return new CardImage(media.getImage());
            }
            if (media.getTripsItemCardGallery() != null) {
                return new CardGallery(media.getTripsItemCardGallery());
            }
            if (media.getTripsItemCardMediaGalleryImageCarousel() != null) {
                return new CardGalleryImageCarousel(media.getTripsItemCardMediaGalleryImageCarousel());
            }
            return null;
        }
    }
}
