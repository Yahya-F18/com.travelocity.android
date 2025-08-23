package x60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import e60.TripsUIItemCardMediaGalleryImageAction;
import f50.TripsUICarousel;
import ge.EgdsStandardBadge;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItemCardMediaGalleryImageCarousel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001f!\u001d)#0BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b'\u0010-R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\u001d\u0010\u0014¨\u00064"}, m122960d2 = {"Lx60/k1;", "Lma/m0;", "Lx60/k1$c;", "carousel", "", "Lx60/k1$e;", "items", "Lx60/k1$d;", "imageGalleryButton", "Lx60/k1$b;", "badge", "Lx60/k1$f;", "unsaveTrigger", "Lx60/k1$a;", "action", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "<init>", "(Lx60/k1$c;Ljava/util/List;Lx60/k1$d;Lx60/k1$b;Lx60/k1$f;Lx60/k1$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx60/k1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx60/k1$c;", "e", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Lx60/k1$d;", "()Lx60/k1$d;", "g", "Lx60/k1$b;", "b", "()Lx60/k1$b;", "h", "Lx60/k1$f;", "()Lx60/k1$f;", "i", "Lx60/k1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx60/k1$a;", "j", "Ljava/lang/String;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x60.k1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsItemCardMediaGalleryImageCarousel implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Carousel carousel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ImageGalleryButton imageGalleryButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final UnsaveTrigger unsaveTrigger;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String identifier;

    /* compiled from: TripsItemCardMediaGalleryImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lx60/k1$a;", "", "", "__typename", "Lx60/s1;", "tripsUILinkAction", "Le60/g2;", "tripsUIItemCardMediaGalleryImageAction", "<init>", "(Ljava/lang/String;Lx60/s1;Le60/g2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lx60/s1;", "()Lx60/s1;", "Le60/g2;", "()Le60/g2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.k1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUILinkAction tripsUILinkAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIItemCardMediaGalleryImageAction tripsUIItemCardMediaGalleryImageAction;

        public Action(@NotNull String __typename, TripsUILinkAction tripsUILinkAction, TripsUIItemCardMediaGalleryImageAction tripsUIItemCardMediaGalleryImageAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUILinkAction = tripsUILinkAction;
            this.tripsUIItemCardMediaGalleryImageAction = tripsUIItemCardMediaGalleryImageAction;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIItemCardMediaGalleryImageAction getTripsUIItemCardMediaGalleryImageAction() {
            return this.tripsUIItemCardMediaGalleryImageAction;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUILinkAction getTripsUILinkAction() {
            return this.tripsUILinkAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.tripsUILinkAction, action.tripsUILinkAction) && Intrinsics.m123810e(this.tripsUIItemCardMediaGalleryImageAction, action.tripsUIItemCardMediaGalleryImageAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUILinkAction tripsUILinkAction = this.tripsUILinkAction;
            int iHashCode2 = (iHashCode + (tripsUILinkAction == null ? 0 : tripsUILinkAction.hashCode())) * 31;
            TripsUIItemCardMediaGalleryImageAction tripsUIItemCardMediaGalleryImageAction = this.tripsUIItemCardMediaGalleryImageAction;
            return iHashCode2 + (tripsUIItemCardMediaGalleryImageAction != null ? tripsUIItemCardMediaGalleryImageAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", tripsUILinkAction=" + this.tripsUILinkAction + ", tripsUIItemCardMediaGalleryImageAction=" + this.tripsUIItemCardMediaGalleryImageAction + ")";
        }
    }

    /* compiled from: TripsItemCardMediaGalleryImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/k1$b;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.k1$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, badge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: TripsItemCardMediaGalleryImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/k1$c;", "", "", "__typename", "Lf50/l;", "tripsUICarousel", "<init>", "(Ljava/lang/String;Lf50/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lf50/l;", "()Lf50/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.k1$c, reason: from toString */
    public static final /* data */ class Carousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICarousel tripsUICarousel;

        public Carousel(@NotNull String __typename, @NotNull TripsUICarousel tripsUICarousel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUICarousel, "tripsUICarousel");
            this.__typename = __typename;
            this.tripsUICarousel = tripsUICarousel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICarousel getTripsUICarousel() {
            return this.tripsUICarousel;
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
            if (!(other instanceof Carousel)) {
                return false;
            }
            Carousel carousel = (Carousel) other;
            return Intrinsics.m123810e(this.__typename, carousel.__typename) && Intrinsics.m123810e(this.tripsUICarousel, carousel.tripsUICarousel);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUICarousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Carousel(__typename=" + this.__typename + ", tripsUICarousel=" + this.tripsUICarousel + ")";
        }
    }

    /* compiled from: TripsItemCardMediaGalleryImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/k1$d;", "", "", "__typename", "Lx60/t0;", "tripsItemCardGalleryButton", "<init>", "(Ljava/lang/String;Lx60/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx60/t0;", "()Lx60/t0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.k1$d, reason: from toString */
    public static final /* data */ class ImageGalleryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsItemCardGalleryButton tripsItemCardGalleryButton;

        public ImageGalleryButton(@NotNull String __typename, @NotNull TripsItemCardGalleryButton tripsItemCardGalleryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsItemCardGalleryButton, "tripsItemCardGalleryButton");
            this.__typename = __typename;
            this.tripsItemCardGalleryButton = tripsItemCardGalleryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsItemCardGalleryButton getTripsItemCardGalleryButton() {
            return this.tripsItemCardGalleryButton;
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
            if (!(other instanceof ImageGalleryButton)) {
                return false;
            }
            ImageGalleryButton imageGalleryButton = (ImageGalleryButton) other;
            return Intrinsics.m123810e(this.__typename, imageGalleryButton.__typename) && Intrinsics.m123810e(this.tripsItemCardGalleryButton, imageGalleryButton.tripsItemCardGalleryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsItemCardGalleryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageGalleryButton(__typename=" + this.__typename + ", tripsItemCardGalleryButton=" + this.tripsItemCardGalleryButton + ")";
        }
    }

    /* compiled from: TripsItemCardMediaGalleryImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/k1$e;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.k1$e, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public Item(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.image, item.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: TripsItemCardMediaGalleryImageCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx60/k1$f;", "", "", "__typename", "Lx60/y1;", "tripsUIUnsaveTrigger", "<init>", "(Ljava/lang/String;Lx60/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx60/y1;", "()Lx60/y1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x60.k1$f, reason: from toString */
    public static final /* data */ class UnsaveTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIUnsaveTrigger tripsUIUnsaveTrigger;

        public UnsaveTrigger(@NotNull String __typename, @NotNull TripsUIUnsaveTrigger tripsUIUnsaveTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIUnsaveTrigger, "tripsUIUnsaveTrigger");
            this.__typename = __typename;
            this.tripsUIUnsaveTrigger = tripsUIUnsaveTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIUnsaveTrigger getTripsUIUnsaveTrigger() {
            return this.tripsUIUnsaveTrigger;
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
            if (!(other instanceof UnsaveTrigger)) {
                return false;
            }
            UnsaveTrigger unsaveTrigger = (UnsaveTrigger) other;
            return Intrinsics.m123810e(this.__typename, unsaveTrigger.__typename) && Intrinsics.m123810e(this.tripsUIUnsaveTrigger, unsaveTrigger.tripsUIUnsaveTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIUnsaveTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnsaveTrigger(__typename=" + this.__typename + ", tripsUIUnsaveTrigger=" + this.tripsUIUnsaveTrigger + ")";
        }
    }

    public TripsItemCardMediaGalleryImageCarousel(@NotNull Carousel carousel, @NotNull List<Item> items, ImageGalleryButton imageGalleryButton, Badge badge, UnsaveTrigger unsaveTrigger, @NotNull Action action, @NotNull String identifier) {
        Intrinsics.checkNotNullParameter(carousel, "carousel");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.carousel = carousel;
        this.items = items;
        this.imageGalleryButton = imageGalleryButton;
        this.badge = badge;
        this.unsaveTrigger = unsaveTrigger;
        this.action = action;
        this.identifier = identifier;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Carousel getCarousel() {
        return this.carousel;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* renamed from: e, reason: from getter */
    public final ImageGalleryButton getImageGalleryButton() {
        return this.imageGalleryButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsItemCardMediaGalleryImageCarousel)) {
            return false;
        }
        TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel = (TripsItemCardMediaGalleryImageCarousel) other;
        return Intrinsics.m123810e(this.carousel, tripsItemCardMediaGalleryImageCarousel.carousel) && Intrinsics.m123810e(this.items, tripsItemCardMediaGalleryImageCarousel.items) && Intrinsics.m123810e(this.imageGalleryButton, tripsItemCardMediaGalleryImageCarousel.imageGalleryButton) && Intrinsics.m123810e(this.badge, tripsItemCardMediaGalleryImageCarousel.badge) && Intrinsics.m123810e(this.unsaveTrigger, tripsItemCardMediaGalleryImageCarousel.unsaveTrigger) && Intrinsics.m123810e(this.action, tripsItemCardMediaGalleryImageCarousel.action) && Intrinsics.m123810e(this.identifier, tripsItemCardMediaGalleryImageCarousel.identifier);
    }

    @NotNull
    /* renamed from: f */
    public final List<Item> m258667f() {
        return this.items;
    }

    /* renamed from: g, reason: from getter */
    public final UnsaveTrigger getUnsaveTrigger() {
        return this.unsaveTrigger;
    }

    public int hashCode() {
        int iHashCode = ((this.carousel.hashCode() * 31) + this.items.hashCode()) * 31;
        ImageGalleryButton imageGalleryButton = this.imageGalleryButton;
        int iHashCode2 = (iHashCode + (imageGalleryButton == null ? 0 : imageGalleryButton.hashCode())) * 31;
        Badge badge = this.badge;
        int iHashCode3 = (iHashCode2 + (badge == null ? 0 : badge.hashCode())) * 31;
        UnsaveTrigger unsaveTrigger = this.unsaveTrigger;
        return ((((iHashCode3 + (unsaveTrigger != null ? unsaveTrigger.hashCode() : 0)) * 31) + this.action.hashCode()) * 31) + this.identifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsItemCardMediaGalleryImageCarousel(carousel=" + this.carousel + ", items=" + this.items + ", imageGalleryButton=" + this.imageGalleryButton + ", badge=" + this.badge + ", unsaveTrigger=" + this.unsaveTrigger + ", action=" + this.action + ", identifier=" + this.identifier + ")";
    }
}
