package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p714wr.EGDSStandardMessagingCardFragment;

/* compiled from: PackageSearchResultsListingFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\b\u001a)\u001c\u001f\u001d\"$'BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001d\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001a\u0010-¨\u0006."}, m122960d2 = {"Lre/u90;", "Lma/m0;", "", "__typename", "Lre/u90$d;", "onPackageCard", "Lre/u90$b;", "onEGDSHeading", "Lre/u90$f;", "onPackageUIMessagingCard", "Lre/u90$c;", "onEGDSStandardMessagingCard", "Lre/u90$e;", "onPackageUIClientIllustrationCard", "<init>", "(Ljava/lang/String;Lre/u90$d;Lre/u90$b;Lre/u90$f;Lre/u90$c;Lre/u90$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Lre/u90$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/u90$d;", "Lre/u90$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/u90$b;", "g", "Lre/u90$f;", "()Lre/u90$f;", "h", "Lre/u90$c;", "b", "()Lre/u90$c;", "i", "Lre/u90$e;", "()Lre/u90$e;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.u90, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PackageSearchResultsListingFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnPackageCard onPackageCard;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnEGDSHeading onEGDSHeading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnPackageUIMessagingCard onPackageUIMessagingCard;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnEGDSStandardMessagingCard onEGDSStandardMessagingCard;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final OnPackageUIClientIllustrationCard onPackageUIClientIllustrationCard;

    /* compiled from: PackageSearchResultsListingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u90$a;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u90$a, reason: from toString */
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

    /* compiled from: PackageSearchResultsListingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u90$b;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u90$b, reason: from toString */
    public static final /* data */ class OnEGDSHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public OnEGDSHeading(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof OnEGDSHeading)) {
                return false;
            }
            OnEGDSHeading onEGDSHeading = (OnEGDSHeading) other;
            return Intrinsics.m123810e(this.__typename, onEGDSHeading.__typename) && Intrinsics.m123810e(this.egdsHeading, onEGDSHeading.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSHeading(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: PackageSearchResultsListingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u90$c;", "", "", "__typename", "Lwr/x0;", "eGDSStandardMessagingCardFragment", "<init>", "(Ljava/lang/String;Lwr/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/x0;", "()Lwr/x0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u90$c, reason: from toString */
    public static final /* data */ class OnEGDSStandardMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment;

        public OnEGDSStandardMessagingCard(@NotNull String __typename, @NotNull EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSStandardMessagingCardFragment, "eGDSStandardMessagingCardFragment");
            this.__typename = __typename;
            this.eGDSStandardMessagingCardFragment = eGDSStandardMessagingCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSStandardMessagingCardFragment getEGDSStandardMessagingCardFragment() {
            return this.eGDSStandardMessagingCardFragment;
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
            if (!(other instanceof OnEGDSStandardMessagingCard)) {
                return false;
            }
            OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = (OnEGDSStandardMessagingCard) other;
            return Intrinsics.m123810e(this.__typename, onEGDSStandardMessagingCard.__typename) && Intrinsics.m123810e(this.eGDSStandardMessagingCardFragment, onEGDSStandardMessagingCard.eGDSStandardMessagingCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSStandardMessagingCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSStandardMessagingCard(__typename=" + this.__typename + ", eGDSStandardMessagingCardFragment=" + this.eGDSStandardMessagingCardFragment + ")";
        }
    }

    /* compiled from: PackageSearchResultsListingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u90$d;", "", "", "__typename", "Lre/z70;", "packageCard", "<init>", "(Ljava/lang/String;Lre/z70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/z70;", "()Lre/z70;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u90$d, reason: from toString */
    public static final /* data */ class OnPackageCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageCard packageCard;

        public OnPackageCard(@NotNull String __typename, @NotNull PackageCard packageCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageCard, "packageCard");
            this.__typename = __typename;
            this.packageCard = packageCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageCard getPackageCard() {
            return this.packageCard;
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
            if (!(other instanceof OnPackageCard)) {
                return false;
            }
            OnPackageCard onPackageCard = (OnPackageCard) other;
            return Intrinsics.m123810e(this.__typename, onPackageCard.__typename) && Intrinsics.m123810e(this.packageCard, onPackageCard.packageCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageCard(__typename=" + this.__typename + ", packageCard=" + this.packageCard + ")";
        }
    }

    /* compiled from: PackageSearchResultsListingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u90$e;", "", "", "heading", "Lmd0/g10;", "illustration", "<init>", "(Ljava/lang/String;Lmd0/g10;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/g10;", "()Lmd0/g10;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u90$e, reason: from toString */
    public static final /* data */ class OnPackageUIClientIllustrationCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final md0.g10 illustration;

        public OnPackageUIClientIllustrationCard(String str, @NotNull md0.g10 illustration) {
            Intrinsics.checkNotNullParameter(illustration, "illustration");
            this.heading = str;
            this.illustration = illustration;
        }

        /* renamed from: a, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final md0.g10 getIllustration() {
            return this.illustration;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPackageUIClientIllustrationCard)) {
                return false;
            }
            OnPackageUIClientIllustrationCard onPackageUIClientIllustrationCard = (OnPackageUIClientIllustrationCard) other;
            return Intrinsics.m123810e(this.heading, onPackageUIClientIllustrationCard.heading) && this.illustration == onPackageUIClientIllustrationCard.illustration;
        }

        public int hashCode() {
            String str = this.heading;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.illustration.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageUIClientIllustrationCard(heading=" + this.heading + ", illustration=" + this.illustration + ")";
        }
    }

    /* compiled from: PackageSearchResultsListingFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lre/u90$f;", "", "Lre/u90$a;", "graphic", "Lre/u90$g;", "primary", "", "Lre/u90$h;", "secondaries", "<init>", "(Lre/u90$a;Lre/u90$g;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/u90$a;", "()Lre/u90$a;", "b", "Lre/u90$g;", "()Lre/u90$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u90$f, reason: from toString */
    public static final /* data */ class OnPackageUIMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Primary primary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary> secondaries;

        public OnPackageUIMessagingCard(Graphic graphic, Primary primary, @NotNull List<Secondary> secondaries) {
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.graphic = graphic;
            this.primary = primary;
            this.secondaries = secondaries;
        }

        /* renamed from: a, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: b, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: c */
        public final List<Secondary> m203227c() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPackageUIMessagingCard)) {
                return false;
            }
            OnPackageUIMessagingCard onPackageUIMessagingCard = (OnPackageUIMessagingCard) other;
            return Intrinsics.m123810e(this.graphic, onPackageUIMessagingCard.graphic) && Intrinsics.m123810e(this.primary, onPackageUIMessagingCard.primary) && Intrinsics.m123810e(this.secondaries, onPackageUIMessagingCard.secondaries);
        }

        public int hashCode() {
            Graphic graphic = this.graphic;
            int iHashCode = (graphic == null ? 0 : graphic.hashCode()) * 31;
            Primary primary = this.primary;
            return ((iHashCode + (primary != null ? primary.hashCode() : 0)) * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageUIMessagingCard(graphic=" + this.graphic + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: PackageSearchResultsListingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u90$g;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u90$g, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public Primary(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.egdsHeading, primary.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: PackageSearchResultsListingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/u90$h;", "", "", "__typename", "Lre/hu;", "egdsTextFragment", "<init>", "(Ljava/lang/String;Lre/hu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hu;", "()Lre/hu;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.u90$h, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextFragment egdsTextFragment;

        public Secondary(@NotNull String __typename, @NotNull EgdsTextFragment egdsTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextFragment, "egdsTextFragment");
            this.__typename = __typename;
            this.egdsTextFragment = egdsTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextFragment getEgdsTextFragment() {
            return this.egdsTextFragment;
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
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.egdsTextFragment, secondary.egdsTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", egdsTextFragment=" + this.egdsTextFragment + ")";
        }
    }

    public PackageSearchResultsListingFragment(@NotNull String __typename, OnPackageCard onPackageCard, OnEGDSHeading onEGDSHeading, OnPackageUIMessagingCard onPackageUIMessagingCard, OnEGDSStandardMessagingCard onEGDSStandardMessagingCard, OnPackageUIClientIllustrationCard onPackageUIClientIllustrationCard) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onPackageCard = onPackageCard;
        this.onEGDSHeading = onEGDSHeading;
        this.onPackageUIMessagingCard = onPackageUIMessagingCard;
        this.onEGDSStandardMessagingCard = onEGDSStandardMessagingCard;
        this.onPackageUIClientIllustrationCard = onPackageUIClientIllustrationCard;
    }

    /* renamed from: a, reason: from getter */
    public final OnEGDSHeading getOnEGDSHeading() {
        return this.onEGDSHeading;
    }

    /* renamed from: b, reason: from getter */
    public final OnEGDSStandardMessagingCard getOnEGDSStandardMessagingCard() {
        return this.onEGDSStandardMessagingCard;
    }

    /* renamed from: c, reason: from getter */
    public final OnPackageCard getOnPackageCard() {
        return this.onPackageCard;
    }

    /* renamed from: d, reason: from getter */
    public final OnPackageUIClientIllustrationCard getOnPackageUIClientIllustrationCard() {
        return this.onPackageUIClientIllustrationCard;
    }

    /* renamed from: e, reason: from getter */
    public final OnPackageUIMessagingCard getOnPackageUIMessagingCard() {
        return this.onPackageUIMessagingCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchResultsListingFragment)) {
            return false;
        }
        PackageSearchResultsListingFragment packageSearchResultsListingFragment = (PackageSearchResultsListingFragment) other;
        return Intrinsics.m123810e(this.__typename, packageSearchResultsListingFragment.__typename) && Intrinsics.m123810e(this.onPackageCard, packageSearchResultsListingFragment.onPackageCard) && Intrinsics.m123810e(this.onEGDSHeading, packageSearchResultsListingFragment.onEGDSHeading) && Intrinsics.m123810e(this.onPackageUIMessagingCard, packageSearchResultsListingFragment.onPackageUIMessagingCard) && Intrinsics.m123810e(this.onEGDSStandardMessagingCard, packageSearchResultsListingFragment.onEGDSStandardMessagingCard) && Intrinsics.m123810e(this.onPackageUIClientIllustrationCard, packageSearchResultsListingFragment.onPackageUIClientIllustrationCard);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnPackageCard onPackageCard = this.onPackageCard;
        int iHashCode2 = (iHashCode + (onPackageCard == null ? 0 : onPackageCard.hashCode())) * 31;
        OnEGDSHeading onEGDSHeading = this.onEGDSHeading;
        int iHashCode3 = (iHashCode2 + (onEGDSHeading == null ? 0 : onEGDSHeading.hashCode())) * 31;
        OnPackageUIMessagingCard onPackageUIMessagingCard = this.onPackageUIMessagingCard;
        int iHashCode4 = (iHashCode3 + (onPackageUIMessagingCard == null ? 0 : onPackageUIMessagingCard.hashCode())) * 31;
        OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = this.onEGDSStandardMessagingCard;
        int iHashCode5 = (iHashCode4 + (onEGDSStandardMessagingCard == null ? 0 : onEGDSStandardMessagingCard.hashCode())) * 31;
        OnPackageUIClientIllustrationCard onPackageUIClientIllustrationCard = this.onPackageUIClientIllustrationCard;
        return iHashCode5 + (onPackageUIClientIllustrationCard != null ? onPackageUIClientIllustrationCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageSearchResultsListingFragment(__typename=" + this.__typename + ", onPackageCard=" + this.onPackageCard + ", onEGDSHeading=" + this.onEGDSHeading + ", onPackageUIMessagingCard=" + this.onPackageUIMessagingCard + ", onEGDSStandardMessagingCard=" + this.onEGDSStandardMessagingCard + ", onPackageUIClientIllustrationCard=" + this.onPackageUIClientIllustrationCard + ")";
    }
}
