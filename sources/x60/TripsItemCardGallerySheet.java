package x60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.sa4;
import org.jetbrains.annotations.NotNull;
import t50.TripsUISheetToolbar;

/* compiled from: TripsItemCardGallerySheet.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\u001d!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b\u0017\u0010%¨\u0006("}, m122960d2 = {"Lx60/f1;", "Lma/m0;", "Lx60/f1$a;", "galleryToolbar", "Lmd0/sa4;", "initialLayout", "Lx60/f1$b;", "primer", "Lx60/f1$c;", "toolbar", "<init>", "(Lx60/f1$a;Lmd0/sa4;Lx60/f1$b;Lx60/f1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx60/f1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx60/f1$a;", "e", "Lmd0/sa4;", "b", "()Lmd0/sa4;", PhoneLaunchActivity.TAG, "Lx60/f1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx60/f1$b;", "g", "Lx60/f1$c;", "()Lx60/f1$c;", "getToolbar$annotations", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x60.f1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsItemCardGallerySheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final GalleryToolbar galleryToolbar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final sa4 initialLayout;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primer primer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* compiled from: TripsItemCardGallerySheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/f1$a;", "", "", "__typename", "Lx60/y;", "imageGallerySheetToolbar", "<init>", "(Ljava/lang/String;Lx60/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx60/y;", "()Lx60/y;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.f1$a, reason: from toString */
    public static final /* data */ class GalleryToolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImageGallerySheetToolbar imageGallerySheetToolbar;

        public GalleryToolbar(@NotNull String __typename, @NotNull ImageGallerySheetToolbar imageGallerySheetToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(imageGallerySheetToolbar, "imageGallerySheetToolbar");
            this.__typename = __typename;
            this.imageGallerySheetToolbar = imageGallerySheetToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ImageGallerySheetToolbar getImageGallerySheetToolbar() {
            return this.imageGallerySheetToolbar;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GalleryToolbar)) {
                return false;
            }
            GalleryToolbar galleryToolbar = (GalleryToolbar) other;
            return Intrinsics.m123810e(this.__typename, galleryToolbar.__typename) && Intrinsics.m123810e(this.imageGallerySheetToolbar, galleryToolbar.imageGallerySheetToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.imageGallerySheetToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "GalleryToolbar(__typename=" + this.__typename + ", imageGallerySheetToolbar=" + this.imageGallerySheetToolbar + ")";
        }
    }

    /* compiled from: TripsItemCardGallerySheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/f1$b;", "", "", "__typename", "Lx60/u;", "imageGalleryPrimer", "<init>", "(Ljava/lang/String;Lx60/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx60/u;", "()Lx60/u;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.f1$b, reason: from toString */
    public static final /* data */ class Primer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImageGalleryPrimer imageGalleryPrimer;

        public Primer(@NotNull String __typename, @NotNull ImageGalleryPrimer imageGalleryPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(imageGalleryPrimer, "imageGalleryPrimer");
            this.__typename = __typename;
            this.imageGalleryPrimer = imageGalleryPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ImageGalleryPrimer getImageGalleryPrimer() {
            return this.imageGalleryPrimer;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primer)) {
                return false;
            }
            Primer primer = (Primer) other;
            return Intrinsics.m123810e(this.__typename, primer.__typename) && Intrinsics.m123810e(this.imageGalleryPrimer, primer.imageGalleryPrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.imageGalleryPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primer(__typename=" + this.__typename + ", imageGalleryPrimer=" + this.imageGalleryPrimer + ")";
        }
    }

    /* compiled from: TripsItemCardGallerySheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/f1$c;", "", "", "__typename", "Lt50/g4;", "tripsUISheetToolbar", "<init>", "(Ljava/lang/String;Lt50/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/g4;", "()Lt50/g4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.f1$c, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISheetToolbar tripsUISheetToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsUISheetToolbar tripsUISheetToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISheetToolbar, "tripsUISheetToolbar");
            this.__typename = __typename;
            this.tripsUISheetToolbar = tripsUISheetToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISheetToolbar getTripsUISheetToolbar() {
            return this.tripsUISheetToolbar;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsUISheetToolbar, toolbar.tripsUISheetToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISheetToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsUISheetToolbar=" + this.tripsUISheetToolbar + ")";
        }
    }

    public TripsItemCardGallerySheet(@NotNull GalleryToolbar galleryToolbar, @NotNull sa4 initialLayout, @NotNull Primer primer, @NotNull Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(galleryToolbar, "galleryToolbar");
        Intrinsics.checkNotNullParameter(initialLayout, "initialLayout");
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        this.galleryToolbar = galleryToolbar;
        this.initialLayout = initialLayout;
        this.primer = primer;
        this.toolbar = toolbar;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final GalleryToolbar getGalleryToolbar() {
        return this.galleryToolbar;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final sa4 getInitialLayout() {
        return this.initialLayout;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Primer getPrimer() {
        return this.primer;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsItemCardGallerySheet)) {
            return false;
        }
        TripsItemCardGallerySheet tripsItemCardGallerySheet = (TripsItemCardGallerySheet) other;
        return Intrinsics.m123810e(this.galleryToolbar, tripsItemCardGallerySheet.galleryToolbar) && this.initialLayout == tripsItemCardGallerySheet.initialLayout && Intrinsics.m123810e(this.primer, tripsItemCardGallerySheet.primer) && Intrinsics.m123810e(this.toolbar, tripsItemCardGallerySheet.toolbar);
    }

    public int hashCode() {
        return (((((this.galleryToolbar.hashCode() * 31) + this.initialLayout.hashCode()) * 31) + this.primer.hashCode()) * 31) + this.toolbar.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsItemCardGallerySheet(galleryToolbar=" + this.galleryToolbar + ", initialLayout=" + this.initialLayout + ", primer=" + this.primer + ", toolbar=" + this.toolbar + ")";
    }
}
