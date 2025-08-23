package tl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarRecommendationCard.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bA\b\u0087\b\u0018\u00002\u00020\u0001:/8%9:;<=>?@'ABCD#EF3 GHIJKLMNO1PQRS.TUV\u001e)WXY5Z![BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010,\u001a\u0004\b%\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b)\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b!\u00107¨\u0006\\"}, m122960d2 = {"Ltl/w4;", "Lma/m0;", "", "__typename", "Ltl/w4$x;", IconElement.JSON_PROPERTY_ICON, "Ltl/w4$f;", "action", "Ltl/w4$d0;", "onDateTimeRecommendationCard", "Ltl/w4$f0;", "onLocationRecommendationCard", "Ltl/w4$g0;", "onPartnerRecommendationCard", "Ltl/w4$c0;", "onAlternateRecommendationCard", "Ltl/w4$e0;", "onLimitedResultMessageOnRecommendationCard", "<init>", "(Ljava/lang/String;Ltl/w4$x;Ltl/w4$f;Ltl/w4$d0;Ltl/w4$f0;Ltl/w4$g0;Ltl/w4$c0;Ltl/w4$e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", "Ltl/w4$x;", "b", "()Ltl/w4$x;", PhoneLaunchActivity.TAG, "Ltl/w4$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltl/w4$f;", "g", "Ltl/w4$d0;", "()Ltl/w4$d0;", "Ltl/w4$f0;", "()Ltl/w4$f0;", "i", "Ltl/w4$g0;", "()Ltl/w4$g0;", "j", "Ltl/w4$c0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltl/w4$c0;", "k", "Ltl/w4$e0;", "()Ltl/w4$e0;", "x", "d0", "f0", "g0", "c0", "e0", "s", "q0", "n0", "t", "b0", "m", "r", "j0", "u", "a0", "u0", "l0", "l", "q", "h0", "r0", "o0", "p0", "n", "p", "i0", "s0", "o", "y", Defaults.ABLY_VERSION_PARAM, "z", "t0", "m0", "w", "k0", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.w4, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarRecommendationCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnDateTimeRecommendationCard onDateTimeRecommendationCard;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnLocationRecommendationCard onLocationRecommendationCard;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final OnPartnerRecommendationCard onPartnerRecommendationCard;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final OnAlternateRecommendationCard onAlternateRecommendationCard;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final OnLimitedResultMessageOnRecommendationCard onLimitedResultMessageOnRecommendationCard;

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$a;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action1(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.carAction, action1.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$a0;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$a0, reason: from toString */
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

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$b;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$b, reason: from toString */
    public static final /* data */ class Action2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action2(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof Action2)) {
                return false;
            }
            Action2 action2 = (Action2) other;
            return Intrinsics.m123810e(this.__typename, action2.__typename) && Intrinsics.m123810e(this.carAction, action2.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action2(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$b0;", "", "", "__typename", "Ltl/b8;", "carsRichText", "<init>", "(Ljava/lang/String;Ltl/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/b8;", "()Ltl/b8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$b0, reason: from toString */
    public static final /* data */ class Location {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarsRichText carsRichText;

        public Location(@NotNull String __typename, @NotNull CarsRichText carsRichText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carsRichText, "carsRichText");
            this.__typename = __typename;
            this.carsRichText = carsRichText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarsRichText getCarsRichText() {
            return this.carsRichText;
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
            if (!(other instanceof Location)) {
                return false;
            }
            Location location = (Location) other;
            return Intrinsics.m123810e(this.__typename, location.__typename) && Intrinsics.m123810e(this.carsRichText, location.carsRichText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carsRichText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Location(__typename=" + this.__typename + ", carsRichText=" + this.carsRichText + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$c;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$c, reason: from toString */
    public static final /* data */ class Action3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action3(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof Action3)) {
                return false;
            }
            Action3 action3 = (Action3) other;
            return Intrinsics.m123810e(this.__typename, action3.__typename) && Intrinsics.m123810e(this.carAction, action3.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action3(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b \u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b#\u00100¨\u00061"}, m122960d2 = {"Ltl/w4$c0;", "", "Ltl/w4$v;", IconElement.JSON_PROPERTY_ICON, "Ltl/w4$d;", "action", "Ltl/w4$g;", "analytics", "Ltl/w4$z;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Ltl/w4$t0;", "title", "Ltl/w4$m0;", "subText", "Ltl/w4$k;", "button", "<init>", "(Ltl/w4$v;Ltl/w4$d;Ltl/w4$g;Ltl/w4$z;Ltl/w4$t0;Ltl/w4$m0;Ltl/w4$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/w4$v;", "d", "()Ltl/w4$v;", "b", "Ltl/w4$d;", "()Ltl/w4$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltl/w4$g;", "()Ltl/w4$g;", "Ltl/w4$z;", "e", "()Ltl/w4$z;", "Ltl/w4$t0;", "g", "()Ltl/w4$t0;", PhoneLaunchActivity.TAG, "Ltl/w4$m0;", "()Ltl/w4$m0;", "Ltl/w4$k;", "()Ltl/w4$k;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$c0, reason: from toString */
    public static final /* data */ class OnAlternateRecommendationCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon4 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Action4 action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Analytics1 analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Image2 image;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Title3 title;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final SubText2 subText;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Button2 button;

        public OnAlternateRecommendationCard(Icon4 icon4, Action4 action4, Analytics1 analytics1, Image2 image2, Title3 title3, SubText2 subText2, Button2 button2) {
            this.icon = icon4;
            this.action = action4;
            this.analytics = analytics1;
            this.image = image2;
            this.title = title3;
            this.subText = subText2;
            this.button = button2;
        }

        /* renamed from: a, reason: from getter */
        public final Action4 getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final Analytics1 getAnalytics() {
            return this.analytics;
        }

        /* renamed from: c, reason: from getter */
        public final Button2 getButton() {
            return this.button;
        }

        /* renamed from: d, reason: from getter */
        public final Icon4 getIcon() {
            return this.icon;
        }

        /* renamed from: e, reason: from getter */
        public final Image2 getImage() {
            return this.image;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAlternateRecommendationCard)) {
                return false;
            }
            OnAlternateRecommendationCard onAlternateRecommendationCard = (OnAlternateRecommendationCard) other;
            return Intrinsics.m123810e(this.icon, onAlternateRecommendationCard.icon) && Intrinsics.m123810e(this.action, onAlternateRecommendationCard.action) && Intrinsics.m123810e(this.analytics, onAlternateRecommendationCard.analytics) && Intrinsics.m123810e(this.image, onAlternateRecommendationCard.image) && Intrinsics.m123810e(this.title, onAlternateRecommendationCard.title) && Intrinsics.m123810e(this.subText, onAlternateRecommendationCard.subText) && Intrinsics.m123810e(this.button, onAlternateRecommendationCard.button);
        }

        /* renamed from: f, reason: from getter */
        public final SubText2 getSubText() {
            return this.subText;
        }

        /* renamed from: g, reason: from getter */
        public final Title3 getTitle() {
            return this.title;
        }

        public int hashCode() {
            Icon4 icon4 = this.icon;
            int iHashCode = (icon4 == null ? 0 : icon4.hashCode()) * 31;
            Action4 action4 = this.action;
            int iHashCode2 = (iHashCode + (action4 == null ? 0 : action4.hashCode())) * 31;
            Analytics1 analytics1 = this.analytics;
            int iHashCode3 = (iHashCode2 + (analytics1 == null ? 0 : analytics1.hashCode())) * 31;
            Image2 image2 = this.image;
            int iHashCode4 = (iHashCode3 + (image2 == null ? 0 : image2.hashCode())) * 31;
            Title3 title3 = this.title;
            int iHashCode5 = (iHashCode4 + (title3 == null ? 0 : title3.hashCode())) * 31;
            SubText2 subText2 = this.subText;
            int iHashCode6 = (iHashCode5 + (subText2 == null ? 0 : subText2.hashCode())) * 31;
            Button2 button2 = this.button;
            return iHashCode6 + (button2 != null ? button2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnAlternateRecommendationCard(icon=" + this.icon + ", action=" + this.action + ", analytics=" + this.analytics + ", image=" + this.image + ", title=" + this.title + ", subText=" + this.subText + ", button=" + this.button + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$d;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$d, reason: from toString */
    public static final /* data */ class Action4 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action4(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof Action4)) {
                return false;
            }
            Action4 action4 = (Action4) other;
            return Intrinsics.m123810e(this.__typename, action4.__typename) && Intrinsics.m123810e(this.carAction, action4.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action4(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Ltl/w4$d0;", "", "Ltl/w4$s;", IconElement.JSON_PROPERTY_ICON, "Ltl/w4$q0;", TextNodeElement.JSON_PROPERTY_TEXT, "Ltl/w4$n0;", "subText", "Ltl/w4$a;", "action", "<init>", "(Ltl/w4$s;Ltl/w4$q0;Ltl/w4$n0;Ltl/w4$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/w4$s;", "b", "()Ltl/w4$s;", "Ltl/w4$q0;", "d", "()Ltl/w4$q0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltl/w4$n0;", "()Ltl/w4$n0;", "Ltl/w4$a;", "()Ltl/w4$a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$d0, reason: from toString */
    public static final /* data */ class OnDateTimeRecommendationCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon1 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Text text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SubText subText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Action1 action;

        public OnDateTimeRecommendationCard(Icon1 icon1, Text text, SubText subText, Action1 action1) {
            this.icon = icon1;
            this.text = text;
            this.subText = subText;
            this.action = action1;
        }

        /* renamed from: a, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final SubText getSubText() {
            return this.subText;
        }

        /* renamed from: d, reason: from getter */
        public final Text getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDateTimeRecommendationCard)) {
                return false;
            }
            OnDateTimeRecommendationCard onDateTimeRecommendationCard = (OnDateTimeRecommendationCard) other;
            return Intrinsics.m123810e(this.icon, onDateTimeRecommendationCard.icon) && Intrinsics.m123810e(this.text, onDateTimeRecommendationCard.text) && Intrinsics.m123810e(this.subText, onDateTimeRecommendationCard.subText) && Intrinsics.m123810e(this.action, onDateTimeRecommendationCard.action);
        }

        public int hashCode() {
            Icon1 icon1 = this.icon;
            int iHashCode = (icon1 == null ? 0 : icon1.hashCode()) * 31;
            Text text = this.text;
            int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
            SubText subText = this.subText;
            int iHashCode3 = (iHashCode2 + (subText == null ? 0 : subText.hashCode())) * 31;
            Action1 action1 = this.action;
            return iHashCode3 + (action1 != null ? action1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnDateTimeRecommendationCard(icon=" + this.icon + ", text=" + this.text + ", subText=" + this.subText + ", action=" + this.action + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$e;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$e, reason: from toString */
    public static final /* data */ class Action5 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action5(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof Action5)) {
                return false;
            }
            Action5 action5 = (Action5) other;
            return Intrinsics.m123810e(this.__typename, action5.__typename) && Intrinsics.m123810e(this.carAction, action5.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action5(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ltl/w4$e0;", "", "Ltl/w4$w;", IconElement.JSON_PROPERTY_ICON, "Ltl/w4$e;", "action", "Ltl/w4$k0;", "recommendationDialog", "<init>", "(Ltl/w4$w;Ltl/w4$e;Ltl/w4$k0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/w4$w;", "b", "()Ltl/w4$w;", "Ltl/w4$e;", "()Ltl/w4$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltl/w4$k0;", "()Ltl/w4$k0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$e0, reason: from toString */
    public static final /* data */ class OnLimitedResultMessageOnRecommendationCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon5 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Action5 action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final RecommendationDialog recommendationDialog;

        public OnLimitedResultMessageOnRecommendationCard(Icon5 icon5, Action5 action5, RecommendationDialog recommendationDialog) {
            this.icon = icon5;
            this.action = action5;
            this.recommendationDialog = recommendationDialog;
        }

        /* renamed from: a, reason: from getter */
        public final Action5 getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final Icon5 getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final RecommendationDialog getRecommendationDialog() {
            return this.recommendationDialog;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLimitedResultMessageOnRecommendationCard)) {
                return false;
            }
            OnLimitedResultMessageOnRecommendationCard onLimitedResultMessageOnRecommendationCard = (OnLimitedResultMessageOnRecommendationCard) other;
            return Intrinsics.m123810e(this.icon, onLimitedResultMessageOnRecommendationCard.icon) && Intrinsics.m123810e(this.action, onLimitedResultMessageOnRecommendationCard.action) && Intrinsics.m123810e(this.recommendationDialog, onLimitedResultMessageOnRecommendationCard.recommendationDialog);
        }

        public int hashCode() {
            Icon5 icon5 = this.icon;
            int iHashCode = (icon5 == null ? 0 : icon5.hashCode()) * 31;
            Action5 action5 = this.action;
            int iHashCode2 = (iHashCode + (action5 == null ? 0 : action5.hashCode())) * 31;
            RecommendationDialog recommendationDialog = this.recommendationDialog;
            return iHashCode2 + (recommendationDialog != null ? recommendationDialog.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnLimitedResultMessageOnRecommendationCard(icon=" + this.icon + ", action=" + this.action + ", recommendationDialog=" + this.recommendationDialog + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$f;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$f, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.carAction, action.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b\"\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b\u001a\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006,"}, m122960d2 = {"Ltl/w4$f0;", "", "Ltl/w4$t;", IconElement.JSON_PROPERTY_ICON, "Ltl/w4$b0;", "location", "Ltl/w4$m;", "city", "Ltl/w4$r;", "distanceText", "Ltl/w4$b;", "action", "Ltl/w4$j0;", "pickUpLocation", "<init>", "(Ltl/w4$t;Ltl/w4$b0;Ltl/w4$m;Ltl/w4$r;Ltl/w4$b;Ltl/w4$j0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/w4$t;", "d", "()Ltl/w4$t;", "b", "Ltl/w4$b0;", "e", "()Ltl/w4$b0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltl/w4$m;", "()Ltl/w4$m;", "Ltl/w4$r;", "()Ltl/w4$r;", "Ltl/w4$b;", "()Ltl/w4$b;", PhoneLaunchActivity.TAG, "Ltl/w4$j0;", "()Ltl/w4$j0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$f0, reason: from toString */
    public static final /* data */ class OnLocationRecommendationCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon2 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Location location;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final City city;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DistanceText distanceText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Action2 action;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PickUpLocation pickUpLocation;

        public OnLocationRecommendationCard(Icon2 icon2, Location location, City city, DistanceText distanceText, Action2 action2, PickUpLocation pickUpLocation) {
            this.icon = icon2;
            this.location = location;
            this.city = city;
            this.distanceText = distanceText;
            this.action = action2;
            this.pickUpLocation = pickUpLocation;
        }

        /* renamed from: a, reason: from getter */
        public final Action2 getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final City getCity() {
            return this.city;
        }

        /* renamed from: c, reason: from getter */
        public final DistanceText getDistanceText() {
            return this.distanceText;
        }

        /* renamed from: d, reason: from getter */
        public final Icon2 getIcon() {
            return this.icon;
        }

        /* renamed from: e, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLocationRecommendationCard)) {
                return false;
            }
            OnLocationRecommendationCard onLocationRecommendationCard = (OnLocationRecommendationCard) other;
            return Intrinsics.m123810e(this.icon, onLocationRecommendationCard.icon) && Intrinsics.m123810e(this.location, onLocationRecommendationCard.location) && Intrinsics.m123810e(this.city, onLocationRecommendationCard.city) && Intrinsics.m123810e(this.distanceText, onLocationRecommendationCard.distanceText) && Intrinsics.m123810e(this.action, onLocationRecommendationCard.action) && Intrinsics.m123810e(this.pickUpLocation, onLocationRecommendationCard.pickUpLocation);
        }

        /* renamed from: f, reason: from getter */
        public final PickUpLocation getPickUpLocation() {
            return this.pickUpLocation;
        }

        public int hashCode() {
            Icon2 icon2 = this.icon;
            int iHashCode = (icon2 == null ? 0 : icon2.hashCode()) * 31;
            Location location = this.location;
            int iHashCode2 = (iHashCode + (location == null ? 0 : location.hashCode())) * 31;
            City city = this.city;
            int iHashCode3 = (iHashCode2 + (city == null ? 0 : city.hashCode())) * 31;
            DistanceText distanceText = this.distanceText;
            int iHashCode4 = (iHashCode3 + (distanceText == null ? 0 : distanceText.hashCode())) * 31;
            Action2 action2 = this.action;
            int iHashCode5 = (iHashCode4 + (action2 == null ? 0 : action2.hashCode())) * 31;
            PickUpLocation pickUpLocation = this.pickUpLocation;
            return iHashCode5 + (pickUpLocation != null ? pickUpLocation.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnLocationRecommendationCard(icon=" + this.icon + ", location=" + this.location + ", city=" + this.city + ", distanceText=" + this.distanceText + ", action=" + this.action + ", pickUpLocation=" + this.pickUpLocation + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$g;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$g, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof Analytics1)) {
                return false;
            }
            Analytics1 analytics1 = (Analytics1) other;
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics1.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b%\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b-\u00104\u001a\u0004\b(\u00105¨\u00066"}, m122960d2 = {"Ltl/w4$g0;", "", "Ltl/w4$u;", IconElement.JSON_PROPERTY_ICON, "Ltl/w4$c;", "action", "Ltl/w4$h;", "analytics", "Ltl/w4$a0;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Ltl/w4$u0;", "title", "Ltl/w4$l0;", "subText", "Ltl/w4$l;", "button", "Ltl/w4$q;", "dialog", "<init>", "(Ltl/w4$u;Ltl/w4$c;Ltl/w4$h;Ltl/w4$a0;Ltl/w4$u0;Ltl/w4$l0;Ltl/w4$l;Ltl/w4$q;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/w4$u;", "e", "()Ltl/w4$u;", "b", "Ltl/w4$c;", "()Ltl/w4$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltl/w4$h;", "()Ltl/w4$h;", "d", "Ltl/w4$a0;", PhoneLaunchActivity.TAG, "()Ltl/w4$a0;", "Ltl/w4$u0;", "h", "()Ltl/w4$u0;", "Ltl/w4$l0;", "g", "()Ltl/w4$l0;", "Ltl/w4$l;", "()Ltl/w4$l;", "Ltl/w4$q;", "()Ltl/w4$q;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$g0, reason: from toString */
    public static final /* data */ class OnPartnerRecommendationCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon3 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Action3 action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Image image;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Title title;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final SubText1 subText;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Button button;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final Dialog dialog;

        public OnPartnerRecommendationCard(Icon3 icon3, Action3 action3, Analytics analytics, Image image, Title title, SubText1 subText1, Button button, Dialog dialog) {
            this.icon = icon3;
            this.action = action3;
            this.analytics = analytics;
            this.image = image;
            this.title = title;
            this.subText = subText1;
            this.button = button;
            this.dialog = dialog;
        }

        /* renamed from: a, reason: from getter */
        public final Action3 getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: c, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: d, reason: from getter */
        public final Dialog getDialog() {
            return this.dialog;
        }

        /* renamed from: e, reason: from getter */
        public final Icon3 getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPartnerRecommendationCard)) {
                return false;
            }
            OnPartnerRecommendationCard onPartnerRecommendationCard = (OnPartnerRecommendationCard) other;
            return Intrinsics.m123810e(this.icon, onPartnerRecommendationCard.icon) && Intrinsics.m123810e(this.action, onPartnerRecommendationCard.action) && Intrinsics.m123810e(this.analytics, onPartnerRecommendationCard.analytics) && Intrinsics.m123810e(this.image, onPartnerRecommendationCard.image) && Intrinsics.m123810e(this.title, onPartnerRecommendationCard.title) && Intrinsics.m123810e(this.subText, onPartnerRecommendationCard.subText) && Intrinsics.m123810e(this.button, onPartnerRecommendationCard.button) && Intrinsics.m123810e(this.dialog, onPartnerRecommendationCard.dialog);
        }

        /* renamed from: f, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        /* renamed from: g, reason: from getter */
        public final SubText1 getSubText() {
            return this.subText;
        }

        /* renamed from: h, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public int hashCode() {
            Icon3 icon3 = this.icon;
            int iHashCode = (icon3 == null ? 0 : icon3.hashCode()) * 31;
            Action3 action3 = this.action;
            int iHashCode2 = (iHashCode + (action3 == null ? 0 : action3.hashCode())) * 31;
            Analytics analytics = this.analytics;
            int iHashCode3 = (iHashCode2 + (analytics == null ? 0 : analytics.hashCode())) * 31;
            Image image = this.image;
            int iHashCode4 = (iHashCode3 + (image == null ? 0 : image.hashCode())) * 31;
            Title title = this.title;
            int iHashCode5 = (iHashCode4 + (title == null ? 0 : title.hashCode())) * 31;
            SubText1 subText1 = this.subText;
            int iHashCode6 = (iHashCode5 + (subText1 == null ? 0 : subText1.hashCode())) * 31;
            Button button = this.button;
            int iHashCode7 = (iHashCode6 + (button == null ? 0 : button.hashCode())) * 31;
            Dialog dialog = this.dialog;
            return iHashCode7 + (dialog != null ? dialog.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnPartnerRecommendationCard(icon=" + this.icon + ", action=" + this.action + ", analytics=" + this.analytics + ", image=" + this.image + ", title=" + this.title + ", subText=" + this.subText + ", button=" + this.button + ", dialog=" + this.dialog + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$h;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$h, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R#\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001d\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b!\u0010-R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b'\u0010.\u001a\u0004\b%\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u00100\u001a\u0004\b)\u00101¨\u00062"}, m122960d2 = {"Ltl/w4$h0;", "", "Ltl/w4$r0;", "title", "Ltl/w4$o0;", "subTitle", "", "Ltl/w4$p0;", TextNodeElement.JSON_PROPERTY_TEXT, "Ltl/w4$j;", "button", "Ltl/w4$n;", "closeDialog", "Ltl/w4$p;", "content", "Ltl/w4$y;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ltl/w4$r0;Ltl/w4$o0;Ljava/util/List;Ltl/w4$j;Ltl/w4$n;Ltl/w4$p;Ltl/w4$y;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/w4$r0;", "g", "()Ltl/w4$r0;", "b", "Ltl/w4$o0;", "e", "()Ltl/w4$o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "d", "Ltl/w4$j;", "()Ltl/w4$j;", "Ltl/w4$n;", "()Ltl/w4$n;", "Ltl/w4$p;", "()Ltl/w4$p;", "Ltl/w4$y;", "()Ltl/w4$y;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$h0, reason: from toString */
    public static final /* data */ class OnPartnerRecommendationDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Title1 title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SubTitle subTitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<List<Text1>> text;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button1 button;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloseDialog closeDialog;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image1 image;

        /* JADX WARN: Multi-variable type inference failed */
        public OnPartnerRecommendationDialog(@NotNull Title1 title, @NotNull SubTitle subTitle, @NotNull List<? extends List<Text1>> text, @NotNull Button1 button, @NotNull CloseDialog closeDialog, @NotNull Content content, @NotNull Image1 image) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(closeDialog, "closeDialog");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(image, "image");
            this.title = title;
            this.subTitle = subTitle;
            this.text = text;
            this.button = button;
            this.closeDialog = closeDialog;
            this.content = content;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Button1 getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CloseDialog getCloseDialog() {
            return this.closeDialog;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Image1 getImage() {
            return this.image;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final SubTitle getSubTitle() {
            return this.subTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPartnerRecommendationDialog)) {
                return false;
            }
            OnPartnerRecommendationDialog onPartnerRecommendationDialog = (OnPartnerRecommendationDialog) other;
            return Intrinsics.m123810e(this.title, onPartnerRecommendationDialog.title) && Intrinsics.m123810e(this.subTitle, onPartnerRecommendationDialog.subTitle) && Intrinsics.m123810e(this.text, onPartnerRecommendationDialog.text) && Intrinsics.m123810e(this.button, onPartnerRecommendationDialog.button) && Intrinsics.m123810e(this.closeDialog, onPartnerRecommendationDialog.closeDialog) && Intrinsics.m123810e(this.content, onPartnerRecommendationDialog.content) && Intrinsics.m123810e(this.image, onPartnerRecommendationDialog.image);
        }

        @NotNull
        /* renamed from: f */
        public final List<List<Text1>> m230566f() {
            return this.text;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final Title1 getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.text.hashCode()) * 31) + this.button.hashCode()) * 31) + this.closeDialog.hashCode()) * 31) + this.content.hashCode()) * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPartnerRecommendationDialog(title=" + this.title + ", subTitle=" + this.subTitle + ", text=" + this.text + ", button=" + this.button + ", closeDialog=" + this.closeDialog + ", content=" + this.content + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$i;", "", "", "__typename", "Ltl/o8;", "dialogContentCarPhrase", "<init>", "(Ljava/lang/String;Ltl/o8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/o8;", "()Ltl/o8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$i, reason: from toString */
    public static final /* data */ class Body {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DialogContentCarPhrase dialogContentCarPhrase;

        public Body(@NotNull String __typename, @NotNull DialogContentCarPhrase dialogContentCarPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dialogContentCarPhrase, "dialogContentCarPhrase");
            this.__typename = __typename;
            this.dialogContentCarPhrase = dialogContentCarPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DialogContentCarPhrase getDialogContentCarPhrase() {
            return this.dialogContentCarPhrase;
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
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.m123810e(this.__typename, body.__typename) && Intrinsics.m123810e(this.dialogContentCarPhrase, body.dialogContentCarPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dialogContentCarPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(__typename=" + this.__typename + ", dialogContentCarPhrase=" + this.dialogContentCarPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ltl/w4$i0;", "", "Ltl/w4$s0;", "title", "", "Ltl/w4$i;", "body", "Ltl/w4$o;", "confidenceMessage", "<init>", "(Ltl/w4$s0;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/w4$s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltl/w4$s0;", "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$i0, reason: from toString */
    public static final /* data */ class OnPartnerRecommendationDialogContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Title2 title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<List<Body>> body;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ConfidenceMessage> confidenceMessage;

        /* JADX WARN: Multi-variable type inference failed */
        public OnPartnerRecommendationDialogContent(@NotNull Title2 title, @NotNull List<? extends List<Body>> body, @NotNull List<ConfidenceMessage> confidenceMessage) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(confidenceMessage, "confidenceMessage");
            this.title = title;
            this.body = body;
            this.confidenceMessage = confidenceMessage;
        }

        @NotNull
        /* renamed from: a */
        public final List<List<Body>> m230570a() {
            return this.body;
        }

        @NotNull
        /* renamed from: b */
        public final List<ConfidenceMessage> m230571b() {
            return this.confidenceMessage;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Title2 getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPartnerRecommendationDialogContent)) {
                return false;
            }
            OnPartnerRecommendationDialogContent onPartnerRecommendationDialogContent = (OnPartnerRecommendationDialogContent) other;
            return Intrinsics.m123810e(this.title, onPartnerRecommendationDialogContent.title) && Intrinsics.m123810e(this.body, onPartnerRecommendationDialogContent.body) && Intrinsics.m123810e(this.confidenceMessage, onPartnerRecommendationDialogContent.confidenceMessage);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + this.confidenceMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPartnerRecommendationDialogContent(title=" + this.title + ", body=" + this.body + ", confidenceMessage=" + this.confidenceMessage + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$j;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$j, reason: from toString */
    public static final /* data */ class Button1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public Button1(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof Button1)) {
                return false;
            }
            Button1 button1 = (Button1) other;
            return Intrinsics.m123810e(this.__typename, button1.__typename) && Intrinsics.m123810e(this.carActionableItem, button1.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button1(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$j0;", "", "", "__typename", "Ltl/d7;", "carSearchLocation", "<init>", "(Ljava/lang/String;Ltl/d7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d7;", "()Ltl/d7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$j0, reason: from toString */
    public static final /* data */ class PickUpLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchLocation carSearchLocation;

        public PickUpLocation(@NotNull String __typename, @NotNull CarSearchLocation carSearchLocation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carSearchLocation, "carSearchLocation");
            this.__typename = __typename;
            this.carSearchLocation = carSearchLocation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchLocation getCarSearchLocation() {
            return this.carSearchLocation;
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
            if (!(other instanceof PickUpLocation)) {
                return false;
            }
            PickUpLocation pickUpLocation = (PickUpLocation) other;
            return Intrinsics.m123810e(this.__typename, pickUpLocation.__typename) && Intrinsics.m123810e(this.carSearchLocation, pickUpLocation.carSearchLocation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carSearchLocation.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpLocation(__typename=" + this.__typename + ", carSearchLocation=" + this.carSearchLocation + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$k;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$k, reason: from toString */
    public static final /* data */ class Button2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public Button2(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof Button2)) {
                return false;
            }
            Button2 button2 = (Button2) other;
            return Intrinsics.m123810e(this.__typename, button2.__typename) && Intrinsics.m123810e(this.carActionableItem, button2.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button2(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$k0;", "", "", "__typename", "Ltl/t7;", "carsDialog", "<init>", "(Ljava/lang/String;Ltl/t7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/t7;", "()Ltl/t7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$k0, reason: from toString */
    public static final /* data */ class RecommendationDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarsDialog carsDialog;

        public RecommendationDialog(@NotNull String __typename, @NotNull CarsDialog carsDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carsDialog, "carsDialog");
            this.__typename = __typename;
            this.carsDialog = carsDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarsDialog getCarsDialog() {
            return this.carsDialog;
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
            if (!(other instanceof RecommendationDialog)) {
                return false;
            }
            RecommendationDialog recommendationDialog = (RecommendationDialog) other;
            return Intrinsics.m123810e(this.__typename, recommendationDialog.__typename) && Intrinsics.m123810e(this.carsDialog, recommendationDialog.carsDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carsDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendationDialog(__typename=" + this.__typename + ", carsDialog=" + this.carsDialog + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$l;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$l, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public Button(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.carActionableItem, button.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$l0;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$l0, reason: from toString */
    public static final /* data */ class SubText1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public SubText1(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof SubText1)) {
                return false;
            }
            SubText1 subText1 = (SubText1) other;
            return Intrinsics.m123810e(this.__typename, subText1.__typename) && Intrinsics.m123810e(this.carPhrase, subText1.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubText1(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$m;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$m, reason: from toString */
    public static final /* data */ class City {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public City(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof City)) {
                return false;
            }
            City city = (City) other;
            return Intrinsics.m123810e(this.__typename, city.__typename) && Intrinsics.m123810e(this.carPhrase, city.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "City(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$m0;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$m0, reason: from toString */
    public static final /* data */ class SubText2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public SubText2(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof SubText2)) {
                return false;
            }
            SubText2 subText2 = (SubText2) other;
            return Intrinsics.m123810e(this.__typename, subText2.__typename) && Intrinsics.m123810e(this.carPhrase, subText2.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubText2(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$n;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$n, reason: from toString */
    public static final /* data */ class CloseDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public CloseDialog(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof CloseDialog)) {
                return false;
            }
            CloseDialog closeDialog = (CloseDialog) other;
            return Intrinsics.m123810e(this.__typename, closeDialog.__typename) && Intrinsics.m123810e(this.carAction, closeDialog.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseDialog(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$n0;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$n0, reason: from toString */
    public static final /* data */ class SubText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public SubText(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof SubText)) {
                return false;
            }
            SubText subText = (SubText) other;
            return Intrinsics.m123810e(this.__typename, subText.__typename) && Intrinsics.m123810e(this.carPhrase, subText.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubText(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$o;", "", "", "__typename", "Ltl/o8;", "dialogContentCarPhrase", "<init>", "(Ljava/lang/String;Ltl/o8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/o8;", "()Ltl/o8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$o, reason: from toString */
    public static final /* data */ class ConfidenceMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DialogContentCarPhrase dialogContentCarPhrase;

        public ConfidenceMessage(@NotNull String __typename, @NotNull DialogContentCarPhrase dialogContentCarPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dialogContentCarPhrase, "dialogContentCarPhrase");
            this.__typename = __typename;
            this.dialogContentCarPhrase = dialogContentCarPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DialogContentCarPhrase getDialogContentCarPhrase() {
            return this.dialogContentCarPhrase;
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
            if (!(other instanceof ConfidenceMessage)) {
                return false;
            }
            ConfidenceMessage confidenceMessage = (ConfidenceMessage) other;
            return Intrinsics.m123810e(this.__typename, confidenceMessage.__typename) && Intrinsics.m123810e(this.dialogContentCarPhrase, confidenceMessage.dialogContentCarPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dialogContentCarPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConfidenceMessage(__typename=" + this.__typename + ", dialogContentCarPhrase=" + this.dialogContentCarPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$o0;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$o0, reason: from toString */
    public static final /* data */ class SubTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public SubTitle(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof SubTitle)) {
                return false;
            }
            SubTitle subTitle = (SubTitle) other;
            return Intrinsics.m123810e(this.__typename, subTitle.__typename) && Intrinsics.m123810e(this.carPhrase, subTitle.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubTitle(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$p;", "", "", "__typename", "Ltl/w4$i0;", "onPartnerRecommendationDialogContent", "<init>", "(Ljava/lang/String;Ltl/w4$i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/w4$i0;", "()Ltl/w4$i0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$p, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnPartnerRecommendationDialogContent onPartnerRecommendationDialogContent;

        public Content(@NotNull String __typename, @NotNull OnPartnerRecommendationDialogContent onPartnerRecommendationDialogContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onPartnerRecommendationDialogContent, "onPartnerRecommendationDialogContent");
            this.__typename = __typename;
            this.onPartnerRecommendationDialogContent = onPartnerRecommendationDialogContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnPartnerRecommendationDialogContent getOnPartnerRecommendationDialogContent() {
            return this.onPartnerRecommendationDialogContent;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.onPartnerRecommendationDialogContent, content.onPartnerRecommendationDialogContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onPartnerRecommendationDialogContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", onPartnerRecommendationDialogContent=" + this.onPartnerRecommendationDialogContent + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$p0;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$p0, reason: from toString */
    public static final /* data */ class Text1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public Text1(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof Text1)) {
                return false;
            }
            Text1 text1 = (Text1) other;
            return Intrinsics.m123810e(this.__typename, text1.__typename) && Intrinsics.m123810e(this.carPhrase, text1.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Text1(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$q;", "", "", "__typename", "Ltl/w4$h0;", "onPartnerRecommendationDialog", "<init>", "(Ljava/lang/String;Ltl/w4$h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/w4$h0;", "()Ltl/w4$h0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$q, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnPartnerRecommendationDialog onPartnerRecommendationDialog;

        public Dialog(@NotNull String __typename, @NotNull OnPartnerRecommendationDialog onPartnerRecommendationDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onPartnerRecommendationDialog, "onPartnerRecommendationDialog");
            this.__typename = __typename;
            this.onPartnerRecommendationDialog = onPartnerRecommendationDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnPartnerRecommendationDialog getOnPartnerRecommendationDialog() {
            return this.onPartnerRecommendationDialog;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.onPartnerRecommendationDialog, dialog.onPartnerRecommendationDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onPartnerRecommendationDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", onPartnerRecommendationDialog=" + this.onPartnerRecommendationDialog + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$q0;", "", "", "__typename", "Ltl/b8;", "carsRichText", "<init>", "(Ljava/lang/String;Ltl/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/b8;", "()Ltl/b8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$q0, reason: from toString */
    public static final /* data */ class Text {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarsRichText carsRichText;

        public Text(@NotNull String __typename, @NotNull CarsRichText carsRichText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carsRichText, "carsRichText");
            this.__typename = __typename;
            this.carsRichText = carsRichText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarsRichText getCarsRichText() {
            return this.carsRichText;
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
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.m123810e(this.__typename, text.__typename) && Intrinsics.m123810e(this.carsRichText, text.carsRichText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carsRichText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Text(__typename=" + this.__typename + ", carsRichText=" + this.carsRichText + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$r;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$r, reason: from toString */
    public static final /* data */ class DistanceText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public DistanceText(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof DistanceText)) {
                return false;
            }
            DistanceText distanceText = (DistanceText) other;
            return Intrinsics.m123810e(this.__typename, distanceText.__typename) && Intrinsics.m123810e(this.carPhrase, distanceText.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "DistanceText(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$r0;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$r0, reason: from toString */
    public static final /* data */ class Title1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public Title1(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof Title1)) {
                return false;
            }
            Title1 title1 = (Title1) other;
            return Intrinsics.m123810e(this.__typename, title1.__typename) && Intrinsics.m123810e(this.carPhrase, title1.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title1(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$s;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$s, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon1(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.__typename, icon1.__typename) && Intrinsics.m123810e(this.icon, icon1.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$s0;", "", "", "__typename", "Ltl/o8;", "dialogContentCarPhrase", "<init>", "(Ljava/lang/String;Ltl/o8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/o8;", "()Ltl/o8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$s0, reason: from toString */
    public static final /* data */ class Title2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DialogContentCarPhrase dialogContentCarPhrase;

        public Title2(@NotNull String __typename, @NotNull DialogContentCarPhrase dialogContentCarPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dialogContentCarPhrase, "dialogContentCarPhrase");
            this.__typename = __typename;
            this.dialogContentCarPhrase = dialogContentCarPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DialogContentCarPhrase getDialogContentCarPhrase() {
            return this.dialogContentCarPhrase;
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
            if (!(other instanceof Title2)) {
                return false;
            }
            Title2 title2 = (Title2) other;
            return Intrinsics.m123810e(this.__typename, title2.__typename) && Intrinsics.m123810e(this.dialogContentCarPhrase, title2.dialogContentCarPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dialogContentCarPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title2(__typename=" + this.__typename + ", dialogContentCarPhrase=" + this.dialogContentCarPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$t;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$t, reason: from toString */
    public static final /* data */ class Icon2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon2(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon2)) {
                return false;
            }
            Icon2 icon2 = (Icon2) other;
            return Intrinsics.m123810e(this.__typename, icon2.__typename) && Intrinsics.m123810e(this.icon, icon2.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon2(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$t0;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$t0, reason: from toString */
    public static final /* data */ class Title3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public Title3(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof Title3)) {
                return false;
            }
            Title3 title3 = (Title3) other;
            return Intrinsics.m123810e(this.__typename, title3.__typename) && Intrinsics.m123810e(this.carPhrase, title3.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title3(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$u;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$u, reason: from toString */
    public static final /* data */ class Icon3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon3(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon3)) {
                return false;
            }
            Icon3 icon3 = (Icon3) other;
            return Intrinsics.m123810e(this.__typename, icon3.__typename) && Intrinsics.m123810e(this.icon, icon3.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon3(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$u0;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$u0, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public Title(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.carPhrase, title.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$v;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$v, reason: from toString */
    public static final /* data */ class Icon4 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon4(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon4)) {
                return false;
            }
            Icon4 icon4 = (Icon4) other;
            return Intrinsics.m123810e(this.__typename, icon4.__typename) && Intrinsics.m123810e(this.icon, icon4.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon4(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$w;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$w, reason: from toString */
    public static final /* data */ class Icon5 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon5(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon5)) {
                return false;
            }
            Icon5 icon5 = (Icon5) other;
            return Intrinsics.m123810e(this.__typename, icon5.__typename) && Intrinsics.m123810e(this.icon, icon5.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon5(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$x;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$x, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$y;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$y, reason: from toString */
    public static final /* data */ class Image1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image1(@NotNull String __typename, @NotNull ke.Image image) {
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
            if (!(other instanceof Image1)) {
                return false;
            }
            Image1 image1 = (Image1) other;
            return Intrinsics.m123810e(this.__typename, image1.__typename) && Intrinsics.m123810e(this.image, image1.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image1(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CarRecommendationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w4$z;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w4$z, reason: from toString */
    public static final /* data */ class Image2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image2(@NotNull String __typename, @NotNull ke.Image image) {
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
            if (!(other instanceof Image2)) {
                return false;
            }
            Image2 image2 = (Image2) other;
            return Intrinsics.m123810e(this.__typename, image2.__typename) && Intrinsics.m123810e(this.image, image2.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image2(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    public CarRecommendationCard(@NotNull String __typename, Icon icon, Action action, OnDateTimeRecommendationCard onDateTimeRecommendationCard, OnLocationRecommendationCard onLocationRecommendationCard, OnPartnerRecommendationCard onPartnerRecommendationCard, OnAlternateRecommendationCard onAlternateRecommendationCard, OnLimitedResultMessageOnRecommendationCard onLimitedResultMessageOnRecommendationCard) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.icon = icon;
        this.action = action;
        this.onDateTimeRecommendationCard = onDateTimeRecommendationCard;
        this.onLocationRecommendationCard = onLocationRecommendationCard;
        this.onPartnerRecommendationCard = onPartnerRecommendationCard;
        this.onAlternateRecommendationCard = onAlternateRecommendationCard;
        this.onLimitedResultMessageOnRecommendationCard = onLimitedResultMessageOnRecommendationCard;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: c, reason: from getter */
    public final OnAlternateRecommendationCard getOnAlternateRecommendationCard() {
        return this.onAlternateRecommendationCard;
    }

    /* renamed from: d, reason: from getter */
    public final OnDateTimeRecommendationCard getOnDateTimeRecommendationCard() {
        return this.onDateTimeRecommendationCard;
    }

    /* renamed from: e, reason: from getter */
    public final OnLimitedResultMessageOnRecommendationCard getOnLimitedResultMessageOnRecommendationCard() {
        return this.onLimitedResultMessageOnRecommendationCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarRecommendationCard)) {
            return false;
        }
        CarRecommendationCard carRecommendationCard = (CarRecommendationCard) other;
        return Intrinsics.m123810e(this.__typename, carRecommendationCard.__typename) && Intrinsics.m123810e(this.icon, carRecommendationCard.icon) && Intrinsics.m123810e(this.action, carRecommendationCard.action) && Intrinsics.m123810e(this.onDateTimeRecommendationCard, carRecommendationCard.onDateTimeRecommendationCard) && Intrinsics.m123810e(this.onLocationRecommendationCard, carRecommendationCard.onLocationRecommendationCard) && Intrinsics.m123810e(this.onPartnerRecommendationCard, carRecommendationCard.onPartnerRecommendationCard) && Intrinsics.m123810e(this.onAlternateRecommendationCard, carRecommendationCard.onAlternateRecommendationCard) && Intrinsics.m123810e(this.onLimitedResultMessageOnRecommendationCard, carRecommendationCard.onLimitedResultMessageOnRecommendationCard);
    }

    /* renamed from: f, reason: from getter */
    public final OnLocationRecommendationCard getOnLocationRecommendationCard() {
        return this.onLocationRecommendationCard;
    }

    /* renamed from: g, reason: from getter */
    public final OnPartnerRecommendationCard getOnPartnerRecommendationCard() {
        return this.onPartnerRecommendationCard;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Action action = this.action;
        int iHashCode3 = (iHashCode2 + (action == null ? 0 : action.hashCode())) * 31;
        OnDateTimeRecommendationCard onDateTimeRecommendationCard = this.onDateTimeRecommendationCard;
        int iHashCode4 = (iHashCode3 + (onDateTimeRecommendationCard == null ? 0 : onDateTimeRecommendationCard.hashCode())) * 31;
        OnLocationRecommendationCard onLocationRecommendationCard = this.onLocationRecommendationCard;
        int iHashCode5 = (iHashCode4 + (onLocationRecommendationCard == null ? 0 : onLocationRecommendationCard.hashCode())) * 31;
        OnPartnerRecommendationCard onPartnerRecommendationCard = this.onPartnerRecommendationCard;
        int iHashCode6 = (iHashCode5 + (onPartnerRecommendationCard == null ? 0 : onPartnerRecommendationCard.hashCode())) * 31;
        OnAlternateRecommendationCard onAlternateRecommendationCard = this.onAlternateRecommendationCard;
        int iHashCode7 = (iHashCode6 + (onAlternateRecommendationCard == null ? 0 : onAlternateRecommendationCard.hashCode())) * 31;
        OnLimitedResultMessageOnRecommendationCard onLimitedResultMessageOnRecommendationCard = this.onLimitedResultMessageOnRecommendationCard;
        return iHashCode7 + (onLimitedResultMessageOnRecommendationCard != null ? onLimitedResultMessageOnRecommendationCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarRecommendationCard(__typename=" + this.__typename + ", icon=" + this.icon + ", action=" + this.action + ", onDateTimeRecommendationCard=" + this.onDateTimeRecommendationCard + ", onLocationRecommendationCard=" + this.onLocationRecommendationCard + ", onPartnerRecommendationCard=" + this.onPartnerRecommendationCard + ", onAlternateRecommendationCard=" + this.onAlternateRecommendationCard + ", onLimitedResultMessageOnRecommendationCard=" + this.onLimitedResultMessageOnRecommendationCard + ")";
    }
}
