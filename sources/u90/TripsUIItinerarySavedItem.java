package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import e60.TripItemPricePrimer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x60.TripsUIUnsaveTrigger;
import y40.TripsPlannedItemCardAction;

/* compiled from: TripsUIItinerarySavedItem.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\u0006 #'\u001e!%BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b!\u0010\u0015R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b%\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b)\u00102R \u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b6\u00107\u001a\u0004\b,\u00105¨\u00068"}, m122960d2 = {"Lu90/l5;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lu90/l5$a;", "cardAction", "Lu90/l5$b;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lu90/l5$c;", "pricePrimer", "primary", "", "Lu90/l5$d;", "secondaries", "Lu90/l5$e;", "trigger", "Lu90/l5$f;", "unsaveTrigger", "<init>", "(Ljava/lang/String;Lu90/l5$a;Lu90/l5$b;Lu90/l5$c;Ljava/lang/String;Ljava/util/List;Lu90/l5$e;Lu90/l5$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lu90/l5$a;", "b", "()Lu90/l5$a;", PhoneLaunchActivity.TAG, "Lu90/l5$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lu90/l5$b;", "g", "Lu90/l5$c;", "()Lu90/l5$c;", "h", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "Lu90/l5$e;", "()Lu90/l5$e;", "k", "Lu90/l5$f;", "()Lu90/l5$f;", "getUnsaveTrigger$annotations", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.l5, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItinerarySavedItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CardAction cardAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Image image;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PricePrimer pricePrimer;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Secondary> secondaries;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Trigger trigger;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final UnsaveTrigger unsaveTrigger;

    /* compiled from: TripsUIItinerarySavedItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/l5$a;", "", "", "__typename", "Ly40/i;", "tripsPlannedItemCardAction", "<init>", "(Ljava/lang/String;Ly40/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ly40/i;", "()Ly40/i;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.l5$a, reason: from toString */
    public static final /* data */ class CardAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsPlannedItemCardAction tripsPlannedItemCardAction;

        public CardAction(@NotNull String __typename, @NotNull TripsPlannedItemCardAction tripsPlannedItemCardAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsPlannedItemCardAction, "tripsPlannedItemCardAction");
            this.__typename = __typename;
            this.tripsPlannedItemCardAction = tripsPlannedItemCardAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsPlannedItemCardAction getTripsPlannedItemCardAction() {
            return this.tripsPlannedItemCardAction;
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
            if (!(other instanceof CardAction)) {
                return false;
            }
            CardAction cardAction = (CardAction) other;
            return Intrinsics.m123810e(this.__typename, cardAction.__typename) && Intrinsics.m123810e(this.tripsPlannedItemCardAction, cardAction.tripsPlannedItemCardAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsPlannedItemCardAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardAction(__typename=" + this.__typename + ", tripsPlannedItemCardAction=" + this.tripsPlannedItemCardAction + ")";
        }
    }

    /* compiled from: TripsUIItinerarySavedItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/l5$b;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.l5$b, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: TripsUIItinerarySavedItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/l5$c;", "", "", "__typename", "Le60/a;", "tripItemPricePrimer", "<init>", "(Ljava/lang/String;Le60/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le60/a;", "()Le60/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.l5$c, reason: from toString */
    public static final /* data */ class PricePrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemPricePrimer tripItemPricePrimer;

        public PricePrimer(@NotNull String __typename, @NotNull TripItemPricePrimer tripItemPricePrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripItemPricePrimer, "tripItemPricePrimer");
            this.__typename = __typename;
            this.tripItemPricePrimer = tripItemPricePrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemPricePrimer getTripItemPricePrimer() {
            return this.tripItemPricePrimer;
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
            if (!(other instanceof PricePrimer)) {
                return false;
            }
            PricePrimer pricePrimer = (PricePrimer) other;
            return Intrinsics.m123810e(this.__typename, pricePrimer.__typename) && Intrinsics.m123810e(this.tripItemPricePrimer, pricePrimer.tripItemPricePrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripItemPricePrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePrimer(__typename=" + this.__typename + ", tripItemPricePrimer=" + this.tripItemPricePrimer + ")";
        }
    }

    /* compiled from: TripsUIItinerarySavedItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/l5$d;", "", "", "__typename", "Lu90/t5;", "tripsUIItinerarySavedItemSecondary", "<init>", "(Ljava/lang/String;Lu90/t5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/t5;", "()Lu90/t5;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.l5$d, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItinerarySavedItemSecondary tripsUIItinerarySavedItemSecondary;

        public Secondary(@NotNull String __typename, @NotNull TripsUIItinerarySavedItemSecondary tripsUIItinerarySavedItemSecondary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItinerarySavedItemSecondary, "tripsUIItinerarySavedItemSecondary");
            this.__typename = __typename;
            this.tripsUIItinerarySavedItemSecondary = tripsUIItinerarySavedItemSecondary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItinerarySavedItemSecondary getTripsUIItinerarySavedItemSecondary() {
            return this.tripsUIItinerarySavedItemSecondary;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.tripsUIItinerarySavedItemSecondary, secondary.tripsUIItinerarySavedItemSecondary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItinerarySavedItemSecondary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", tripsUIItinerarySavedItemSecondary=" + this.tripsUIItinerarySavedItemSecondary + ")";
        }
    }

    /* compiled from: TripsUIItinerarySavedItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/l5$e;", "", "", "__typename", "Lu90/v5;", "tripsUIItinerarySavedItemTrigger", "<init>", "(Ljava/lang/String;Lu90/v5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/v5;", "()Lu90/v5;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.l5$e, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItinerarySavedItemTrigger tripsUIItinerarySavedItemTrigger;

        public Trigger(@NotNull String __typename, @NotNull TripsUIItinerarySavedItemTrigger tripsUIItinerarySavedItemTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItinerarySavedItemTrigger, "tripsUIItinerarySavedItemTrigger");
            this.__typename = __typename;
            this.tripsUIItinerarySavedItemTrigger = tripsUIItinerarySavedItemTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItinerarySavedItemTrigger getTripsUIItinerarySavedItemTrigger() {
            return this.tripsUIItinerarySavedItemTrigger;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.tripsUIItinerarySavedItemTrigger, trigger.tripsUIItinerarySavedItemTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItinerarySavedItemTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", tripsUIItinerarySavedItemTrigger=" + this.tripsUIItinerarySavedItemTrigger + ")";
        }
    }

    /* compiled from: TripsUIItinerarySavedItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/l5$f;", "", "", "__typename", "Lx60/y1;", "tripsUIUnsaveTrigger", "<init>", "(Ljava/lang/String;Lx60/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx60/y1;", "()Lx60/y1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.l5$f, reason: from toString */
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

    public TripsUIItinerarySavedItem(String str, @NotNull CardAction cardAction, Image image, PricePrimer pricePrimer, @NotNull String primary, @NotNull List<Secondary> secondaries, @NotNull Trigger trigger, @NotNull UnsaveTrigger unsaveTrigger) {
        Intrinsics.checkNotNullParameter(cardAction, "cardAction");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(unsaveTrigger, "unsaveTrigger");
        this.accessibility = str;
        this.cardAction = cardAction;
        this.image = image;
        this.pricePrimer = pricePrimer;
        this.primary = primary;
        this.secondaries = secondaries;
        this.trigger = trigger;
        this.unsaveTrigger = unsaveTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CardAction getCardAction() {
        return this.cardAction;
    }

    /* renamed from: c, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* renamed from: d, reason: from getter */
    public final PricePrimer getPricePrimer() {
        return this.pricePrimer;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItinerarySavedItem)) {
            return false;
        }
        TripsUIItinerarySavedItem tripsUIItinerarySavedItem = (TripsUIItinerarySavedItem) other;
        return Intrinsics.m123810e(this.accessibility, tripsUIItinerarySavedItem.accessibility) && Intrinsics.m123810e(this.cardAction, tripsUIItinerarySavedItem.cardAction) && Intrinsics.m123810e(this.image, tripsUIItinerarySavedItem.image) && Intrinsics.m123810e(this.pricePrimer, tripsUIItinerarySavedItem.pricePrimer) && Intrinsics.m123810e(this.primary, tripsUIItinerarySavedItem.primary) && Intrinsics.m123810e(this.secondaries, tripsUIItinerarySavedItem.secondaries) && Intrinsics.m123810e(this.trigger, tripsUIItinerarySavedItem.trigger) && Intrinsics.m123810e(this.unsaveTrigger, tripsUIItinerarySavedItem.unsaveTrigger);
    }

    @NotNull
    /* renamed from: f */
    public final List<Secondary> m235700f() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Trigger getTrigger() {
        return this.trigger;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final UnsaveTrigger getUnsaveTrigger() {
        return this.unsaveTrigger;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.cardAction.hashCode()) * 31;
        Image image = this.image;
        int iHashCode2 = (iHashCode + (image == null ? 0 : image.hashCode())) * 31;
        PricePrimer pricePrimer = this.pricePrimer;
        return ((((((((iHashCode2 + (pricePrimer != null ? pricePrimer.hashCode() : 0)) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.trigger.hashCode()) * 31) + this.unsaveTrigger.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIItinerarySavedItem(accessibility=" + this.accessibility + ", cardAction=" + this.cardAction + ", image=" + this.image + ", pricePrimer=" + this.pricePrimer + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", trigger=" + this.trigger + ", unsaveTrigger=" + this.unsaveTrigger + ")";
    }
}
