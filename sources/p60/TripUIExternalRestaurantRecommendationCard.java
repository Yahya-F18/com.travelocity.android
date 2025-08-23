package p60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e60.TripsItemCardMedia;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import t50.TripsUIEnrichedSecondary;

/* compiled from: TripUIExternalRestaurantRecommendationCard.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001:\u00077+ $(\":Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b(\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010/R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b&\u00100\u001a\u0004\b-\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b \u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b9\u0010,\u001a\u0004\b:\u0010\u0017¨\u0006;"}, m122960d2 = {"Lp60/h;", "Lma/m0;", "Lp60/h$b;", "addToItineraryButton", "Lp60/h$g;", "spotlightCard", "Lp60/h$d;", "media", "", "primary", "Lp60/h$e;", "rating", "", "Lp60/h$f;", "secondaries", "Lp60/h$c;", "logo", "Lp60/h$a;", "action", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Lp60/h$b;Lp60/h$g;Lp60/h$d;Ljava/lang/String;Lp60/h$e;Ljava/util/List;Lp60/h$c;Lp60/h$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lp60/h$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lp60/h$b;", "e", "Lp60/h$g;", "i", "()Lp60/h$g;", PhoneLaunchActivity.TAG, "Lp60/h$d;", "()Lp60/h$d;", "g", "Ljava/lang/String;", "h", "Lp60/h$e;", "()Lp60/h$e;", "Ljava/util/List;", "()Ljava/util/List;", "j", "Lp60/h$c;", "()Lp60/h$c;", "k", "Lp60/h$a;", "b", "()Lp60/h$a;", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.h, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripUIExternalRestaurantRecommendationCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AddToItineraryButton addToItineraryButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SpotlightCard spotlightCard;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Media media;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Rating rating;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Secondary> secondaries;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Logo logo;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* compiled from: TripUIExternalRestaurantRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/h$a;", "", "", "__typename", "Lp60/w0;", "tripsUIExternalRecommendationCardAction", "<init>", "(Ljava/lang/String;Lp60/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/w0;", "()Lp60/w0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.h$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIExternalRecommendationCardAction tripsUIExternalRecommendationCardAction;

        public Action(@NotNull String __typename, @NotNull TripsUIExternalRecommendationCardAction tripsUIExternalRecommendationCardAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIExternalRecommendationCardAction, "tripsUIExternalRecommendationCardAction");
            this.__typename = __typename;
            this.tripsUIExternalRecommendationCardAction = tripsUIExternalRecommendationCardAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIExternalRecommendationCardAction getTripsUIExternalRecommendationCardAction() {
            return this.tripsUIExternalRecommendationCardAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.tripsUIExternalRecommendationCardAction, action.tripsUIExternalRecommendationCardAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIExternalRecommendationCardAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", tripsUIExternalRecommendationCardAction=" + this.tripsUIExternalRecommendationCardAction + ")";
        }
    }

    /* compiled from: TripUIExternalRestaurantRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/h$b;", "", "", "__typename", "Lp60/c1;", "tripsUIExternalRecommendationItemAddToItineraryButton", "<init>", "(Ljava/lang/String;Lp60/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/c1;", "()Lp60/c1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.h$b, reason: from toString */
    public static final /* data */ class AddToItineraryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIExternalRecommendationItemAddToItineraryButton tripsUIExternalRecommendationItemAddToItineraryButton;

        public AddToItineraryButton(@NotNull String __typename, TripsUIExternalRecommendationItemAddToItineraryButton tripsUIExternalRecommendationItemAddToItineraryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIExternalRecommendationItemAddToItineraryButton = tripsUIExternalRecommendationItemAddToItineraryButton;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIExternalRecommendationItemAddToItineraryButton getTripsUIExternalRecommendationItemAddToItineraryButton() {
            return this.tripsUIExternalRecommendationItemAddToItineraryButton;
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
            if (!(other instanceof AddToItineraryButton)) {
                return false;
            }
            AddToItineraryButton addToItineraryButton = (AddToItineraryButton) other;
            return Intrinsics.m123810e(this.__typename, addToItineraryButton.__typename) && Intrinsics.m123810e(this.tripsUIExternalRecommendationItemAddToItineraryButton, addToItineraryButton.tripsUIExternalRecommendationItemAddToItineraryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIExternalRecommendationItemAddToItineraryButton tripsUIExternalRecommendationItemAddToItineraryButton = this.tripsUIExternalRecommendationItemAddToItineraryButton;
            return iHashCode + (tripsUIExternalRecommendationItemAddToItineraryButton == null ? 0 : tripsUIExternalRecommendationItemAddToItineraryButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "AddToItineraryButton(__typename=" + this.__typename + ", tripsUIExternalRecommendationItemAddToItineraryButton=" + this.tripsUIExternalRecommendationItemAddToItineraryButton + ")";
        }
    }

    /* compiled from: TripUIExternalRestaurantRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/h$c;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.h$c, reason: from toString */
    public static final /* data */ class Logo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Logo(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof Logo)) {
                return false;
            }
            Logo logo = (Logo) other;
            return Intrinsics.m123810e(this.__typename, logo.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, logo.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Logo(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: TripUIExternalRestaurantRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/h$d;", "", "", "__typename", "Le60/c;", "tripsItemCardMedia", "<init>", "(Ljava/lang/String;Le60/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le60/c;", "()Le60/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.h$d, reason: from toString */
    public static final /* data */ class Media {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsItemCardMedia tripsItemCardMedia;

        public Media(@NotNull String __typename, @NotNull TripsItemCardMedia tripsItemCardMedia) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsItemCardMedia, "tripsItemCardMedia");
            this.__typename = __typename;
            this.tripsItemCardMedia = tripsItemCardMedia;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsItemCardMedia getTripsItemCardMedia() {
            return this.tripsItemCardMedia;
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
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return Intrinsics.m123810e(this.__typename, media.__typename) && Intrinsics.m123810e(this.tripsItemCardMedia, media.tripsItemCardMedia);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsItemCardMedia.hashCode();
        }

        @NotNull
        public String toString() {
            return "Media(__typename=" + this.__typename + ", tripsItemCardMedia=" + this.tripsItemCardMedia + ")";
        }
    }

    /* compiled from: TripUIExternalRestaurantRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/h$e;", "", "", "__typename", "Lp60/p0;", "tripsUIExternalRating", "<init>", "(Ljava/lang/String;Lp60/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/p0;", "()Lp60/p0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.h$e, reason: from toString */
    public static final /* data */ class Rating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIExternalRating tripsUIExternalRating;

        public Rating(@NotNull String __typename, @NotNull TripsUIExternalRating tripsUIExternalRating) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIExternalRating, "tripsUIExternalRating");
            this.__typename = __typename;
            this.tripsUIExternalRating = tripsUIExternalRating;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIExternalRating getTripsUIExternalRating() {
            return this.tripsUIExternalRating;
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
            if (!(other instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) other;
            return Intrinsics.m123810e(this.__typename, rating.__typename) && Intrinsics.m123810e(this.tripsUIExternalRating, rating.tripsUIExternalRating);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIExternalRating.hashCode();
        }

        @NotNull
        public String toString() {
            return "Rating(__typename=" + this.__typename + ", tripsUIExternalRating=" + this.tripsUIExternalRating + ")";
        }
    }

    /* compiled from: TripUIExternalRestaurantRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/h$f;", "", "", "__typename", "Lt50/r2;", "tripsUIEnrichedSecondary", "<init>", "(Ljava/lang/String;Lt50/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/r2;", "()Lt50/r2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.h$f, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIEnrichedSecondary tripsUIEnrichedSecondary;

        public Secondary(@NotNull String __typename, @NotNull TripsUIEnrichedSecondary tripsUIEnrichedSecondary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIEnrichedSecondary, "tripsUIEnrichedSecondary");
            this.__typename = __typename;
            this.tripsUIEnrichedSecondary = tripsUIEnrichedSecondary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIEnrichedSecondary getTripsUIEnrichedSecondary() {
            return this.tripsUIEnrichedSecondary;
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
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.tripsUIEnrichedSecondary, secondary.tripsUIEnrichedSecondary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIEnrichedSecondary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", tripsUIEnrichedSecondary=" + this.tripsUIEnrichedSecondary + ")";
        }
    }

    /* compiled from: TripUIExternalRestaurantRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/h$g;", "", "", "__typename", "Lp60/f3;", "tripsUISpotlight", "<init>", "(Ljava/lang/String;Lp60/f3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/f3;", "()Lp60/f3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.h$g, reason: from toString */
    public static final /* data */ class SpotlightCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISpotlight tripsUISpotlight;

        public SpotlightCard(@NotNull String __typename, @NotNull TripsUISpotlight tripsUISpotlight) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISpotlight, "tripsUISpotlight");
            this.__typename = __typename;
            this.tripsUISpotlight = tripsUISpotlight;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISpotlight getTripsUISpotlight() {
            return this.tripsUISpotlight;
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
            if (!(other instanceof SpotlightCard)) {
                return false;
            }
            SpotlightCard spotlightCard = (SpotlightCard) other;
            return Intrinsics.m123810e(this.__typename, spotlightCard.__typename) && Intrinsics.m123810e(this.tripsUISpotlight, spotlightCard.tripsUISpotlight);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISpotlight.hashCode();
        }

        @NotNull
        public String toString() {
            return "SpotlightCard(__typename=" + this.__typename + ", tripsUISpotlight=" + this.tripsUISpotlight + ")";
        }
    }

    public TripUIExternalRestaurantRecommendationCard(AddToItineraryButton addToItineraryButton, SpotlightCard spotlightCard, Media media, @NotNull String primary, Rating rating, @NotNull List<Secondary> secondaries, Logo logo, Action action, String str) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.addToItineraryButton = addToItineraryButton;
        this.spotlightCard = spotlightCard;
        this.media = media;
        this.primary = primary;
        this.rating = rating;
        this.secondaries = secondaries;
        this.logo = logo;
        this.action = action;
        this.accessibility = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: c, reason: from getter */
    public final AddToItineraryButton getAddToItineraryButton() {
        return this.addToItineraryButton;
    }

    /* renamed from: d, reason: from getter */
    public final Logo getLogo() {
        return this.logo;
    }

    /* renamed from: e, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripUIExternalRestaurantRecommendationCard)) {
            return false;
        }
        TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCard = (TripUIExternalRestaurantRecommendationCard) other;
        return Intrinsics.m123810e(this.addToItineraryButton, tripUIExternalRestaurantRecommendationCard.addToItineraryButton) && Intrinsics.m123810e(this.spotlightCard, tripUIExternalRestaurantRecommendationCard.spotlightCard) && Intrinsics.m123810e(this.media, tripUIExternalRestaurantRecommendationCard.media) && Intrinsics.m123810e(this.primary, tripUIExternalRestaurantRecommendationCard.primary) && Intrinsics.m123810e(this.rating, tripUIExternalRestaurantRecommendationCard.rating) && Intrinsics.m123810e(this.secondaries, tripUIExternalRestaurantRecommendationCard.secondaries) && Intrinsics.m123810e(this.logo, tripUIExternalRestaurantRecommendationCard.logo) && Intrinsics.m123810e(this.action, tripUIExternalRestaurantRecommendationCard.action) && Intrinsics.m123810e(this.accessibility, tripUIExternalRestaurantRecommendationCard.accessibility);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: g, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    @NotNull
    /* renamed from: h */
    public final List<Secondary> m186228h() {
        return this.secondaries;
    }

    public int hashCode() {
        AddToItineraryButton addToItineraryButton = this.addToItineraryButton;
        int iHashCode = (addToItineraryButton == null ? 0 : addToItineraryButton.hashCode()) * 31;
        SpotlightCard spotlightCard = this.spotlightCard;
        int iHashCode2 = (iHashCode + (spotlightCard == null ? 0 : spotlightCard.hashCode())) * 31;
        Media media = this.media;
        int iHashCode3 = (((iHashCode2 + (media == null ? 0 : media.hashCode())) * 31) + this.primary.hashCode()) * 31;
        Rating rating = this.rating;
        int iHashCode4 = (((iHashCode3 + (rating == null ? 0 : rating.hashCode())) * 31) + this.secondaries.hashCode()) * 31;
        Logo logo = this.logo;
        int iHashCode5 = (iHashCode4 + (logo == null ? 0 : logo.hashCode())) * 31;
        Action action = this.action;
        int iHashCode6 = (iHashCode5 + (action == null ? 0 : action.hashCode())) * 31;
        String str = this.accessibility;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SpotlightCard getSpotlightCard() {
        return this.spotlightCard;
    }

    @NotNull
    public String toString() {
        return "TripUIExternalRestaurantRecommendationCard(addToItineraryButton=" + this.addToItineraryButton + ", spotlightCard=" + this.spotlightCard + ", media=" + this.media + ", primary=" + this.primary + ", rating=" + this.rating + ", secondaries=" + this.secondaries + ", logo=" + this.logo + ", action=" + this.action + ", accessibility=" + this.accessibility + ")";
    }
}
