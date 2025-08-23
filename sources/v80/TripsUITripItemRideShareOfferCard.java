package v80;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import t50.TripsUIEnrichedSecondary;
import t50.TripsUiLinkAction;

/* compiled from: TripsUITripItemRideShareOfferCard.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c $\u001a\u001eB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001a\u0010(R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+¨\u0006,"}, m122960d2 = {"Lv80/y;", "Lma/m0;", "Lv80/y$a;", "action", "Lv80/y$b;", "graphic", "Lv80/y$c;", "primary", "", "Lv80/y$d;", "secondaries", "Lv80/y$e;", "trailingIcon", "<init>", "(Lv80/y$a;Lv80/y$b;Lv80/y$c;Ljava/util/List;Lv80/y$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lv80/y$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv80/y$a;", "e", "Lv80/y$b;", "b", "()Lv80/y$b;", PhoneLaunchActivity.TAG, "Lv80/y$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv80/y$c;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lv80/y$e;", "()Lv80/y$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v80.y, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUITripItemRideShareOfferCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Graphic graphic;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primary primary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Secondary> secondaries;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final TrailingIcon trailingIcon;

    /* compiled from: TripsUITripItemRideShareOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/y$a;", "", "", "__typename", "Lt50/h5;", "tripsUiLinkAction", "<init>", "(Ljava/lang/String;Lt50/h5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/h5;", "()Lt50/h5;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.y$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUiLinkAction tripsUiLinkAction;

        public Action(@NotNull String __typename, @NotNull TripsUiLinkAction tripsUiLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUiLinkAction, "tripsUiLinkAction");
            this.__typename = __typename;
            this.tripsUiLinkAction = tripsUiLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUiLinkAction getTripsUiLinkAction() {
            return this.tripsUiLinkAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.tripsUiLinkAction, action.tripsUiLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUiLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", tripsUiLinkAction=" + this.tripsUiLinkAction + ")";
        }
    }

    /* compiled from: TripsUITripItemRideShareOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/y$b;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.y$b, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: TripsUITripItemRideShareOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/y$c;", "", "", "__typename", "Lv80/f0;", "tripsUITripItemRideShareOfferPrimary", "<init>", "(Ljava/lang/String;Lv80/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv80/f0;", "()Lv80/f0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.y$c, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITripItemRideShareOfferPrimary tripsUITripItemRideShareOfferPrimary;

        public Primary(@NotNull String __typename, @NotNull TripsUITripItemRideShareOfferPrimary tripsUITripItemRideShareOfferPrimary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITripItemRideShareOfferPrimary, "tripsUITripItemRideShareOfferPrimary");
            this.__typename = __typename;
            this.tripsUITripItemRideShareOfferPrimary = tripsUITripItemRideShareOfferPrimary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITripItemRideShareOfferPrimary getTripsUITripItemRideShareOfferPrimary() {
            return this.tripsUITripItemRideShareOfferPrimary;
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
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.tripsUITripItemRideShareOfferPrimary, primary.tripsUITripItemRideShareOfferPrimary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITripItemRideShareOfferPrimary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", tripsUITripItemRideShareOfferPrimary=" + this.tripsUITripItemRideShareOfferPrimary + ")";
        }
    }

    /* compiled from: TripsUITripItemRideShareOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/y$d;", "", "", "__typename", "Lt50/r2;", "tripsUIEnrichedSecondary", "<init>", "(Ljava/lang/String;Lt50/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/r2;", "()Lt50/r2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.y$d, reason: from toString */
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

    /* compiled from: TripsUITripItemRideShareOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/y$e;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.y$e, reason: from toString */
    public static final /* data */ class TrailingIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public TrailingIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof TrailingIcon)) {
                return false;
            }
            TrailingIcon trailingIcon = (TrailingIcon) other;
            return Intrinsics.m123810e(this.__typename, trailingIcon.__typename) && Intrinsics.m123810e(this.icon, trailingIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrailingIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    public TripsUITripItemRideShareOfferCard(@NotNull Action action, @NotNull Graphic graphic, @NotNull Primary primary, List<Secondary> list, @NotNull TrailingIcon trailingIcon) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(trailingIcon, "trailingIcon");
        this.action = action;
        this.graphic = graphic;
        this.primary = primary;
        this.secondaries = list;
        this.trailingIcon = trailingIcon;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Primary getPrimary() {
        return this.primary;
    }

    /* renamed from: d */
    public final List<Secondary> m242839d() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TrailingIcon getTrailingIcon() {
        return this.trailingIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUITripItemRideShareOfferCard)) {
            return false;
        }
        TripsUITripItemRideShareOfferCard tripsUITripItemRideShareOfferCard = (TripsUITripItemRideShareOfferCard) other;
        return Intrinsics.m123810e(this.action, tripsUITripItemRideShareOfferCard.action) && Intrinsics.m123810e(this.graphic, tripsUITripItemRideShareOfferCard.graphic) && Intrinsics.m123810e(this.primary, tripsUITripItemRideShareOfferCard.primary) && Intrinsics.m123810e(this.secondaries, tripsUITripItemRideShareOfferCard.secondaries) && Intrinsics.m123810e(this.trailingIcon, tripsUITripItemRideShareOfferCard.trailingIcon);
    }

    public int hashCode() {
        int iHashCode = ((((this.action.hashCode() * 31) + this.graphic.hashCode()) * 31) + this.primary.hashCode()) * 31;
        List<Secondary> list = this.secondaries;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.trailingIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUITripItemRideShareOfferCard(action=" + this.action + ", graphic=" + this.graphic + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", trailingIcon=" + this.trailingIcon + ")";
    }
}
