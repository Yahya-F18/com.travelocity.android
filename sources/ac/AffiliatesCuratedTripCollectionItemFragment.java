package ac;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesBadgeFragment;
import p237fc.AffiliatesInwardLinkAction;
import p378kc.AffiliatesIconText;

/* compiled from: AffiliatesCuratedTripCollectionItemFragment.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001:\u0007!%(\u001f#&*B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0016R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b\u001f\u0010)R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b#\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b&\u00100R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b*\u00103R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b+\u0010)¨\u00065"}, m122960d2 = {"Lac/z;", "Lma/m0;", "Lac/z$a;", "cardLinkAction", "", "curatedTripId", "", "Lac/z$b;", "description", "Lac/z$c;", "heading", "Lac/z$d;", "hero", "Lac/z$e;", "location", "Lac/z$f;", "shopDetails", "Lac/z$g;", C20314k.a.f69535g, "<init>", "(Lac/z$a;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lac/z$d;Lac/z$e;Lac/z$f;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lac/z$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lac/z$a;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "h", "Lac/z$d;", "()Lac/z$d;", "i", "Lac/z$e;", "()Lac/z$e;", "j", "Lac/z$f;", "()Lac/z$f;", "k", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.z, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesCuratedTripCollectionItemFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CardLinkAction cardLinkAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String curatedTripId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Description> description;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Heading> heading;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Hero hero;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Location location;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ShopDetails shopDetails;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Tag> tags;

    /* compiled from: AffiliatesCuratedTripCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/z$a;", "", "", "__typename", "Lfc/d1;", "affiliatesInwardLinkAction", "<init>", "(Ljava/lang/String;Lfc/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/d1;", "()Lfc/d1;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.z$a, reason: from toString */
    public static final /* data */ class CardLinkAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesInwardLinkAction affiliatesInwardLinkAction;

        public CardLinkAction(@NotNull String __typename, @NotNull AffiliatesInwardLinkAction affiliatesInwardLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesInwardLinkAction, "affiliatesInwardLinkAction");
            this.__typename = __typename;
            this.affiliatesInwardLinkAction = affiliatesInwardLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesInwardLinkAction getAffiliatesInwardLinkAction() {
            return this.affiliatesInwardLinkAction;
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
            if (!(other instanceof CardLinkAction)) {
                return false;
            }
            CardLinkAction cardLinkAction = (CardLinkAction) other;
            return Intrinsics.m123810e(this.__typename, cardLinkAction.__typename) && Intrinsics.m123810e(this.affiliatesInwardLinkAction, cardLinkAction.affiliatesInwardLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesInwardLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardLinkAction(__typename=" + this.__typename + ", affiliatesInwardLinkAction=" + this.affiliatesInwardLinkAction + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/z$b;", "", "", "__typename", "Lac/p5;", "affiliatesSpannableTextFragment", "<init>", "(Ljava/lang/String;Lac/p5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/p5;", "()Lac/p5;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.z$b, reason: from toString */
    public static final /* data */ class Description {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableTextFragment affiliatesSpannableTextFragment;

        public Description(@NotNull String __typename, @NotNull AffiliatesSpannableTextFragment affiliatesSpannableTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableTextFragment, "affiliatesSpannableTextFragment");
            this.__typename = __typename;
            this.affiliatesSpannableTextFragment = affiliatesSpannableTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableTextFragment getAffiliatesSpannableTextFragment() {
            return this.affiliatesSpannableTextFragment;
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
            if (!(other instanceof Description)) {
                return false;
            }
            Description description = (Description) other;
            return Intrinsics.m123810e(this.__typename, description.__typename) && Intrinsics.m123810e(this.affiliatesSpannableTextFragment, description.affiliatesSpannableTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(__typename=" + this.__typename + ", affiliatesSpannableTextFragment=" + this.affiliatesSpannableTextFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/z$c;", "", "", "__typename", "Lac/p5;", "affiliatesSpannableTextFragment", "<init>", "(Ljava/lang/String;Lac/p5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/p5;", "()Lac/p5;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.z$c, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableTextFragment affiliatesSpannableTextFragment;

        public Heading(@NotNull String __typename, @NotNull AffiliatesSpannableTextFragment affiliatesSpannableTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableTextFragment, "affiliatesSpannableTextFragment");
            this.__typename = __typename;
            this.affiliatesSpannableTextFragment = affiliatesSpannableTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableTextFragment getAffiliatesSpannableTextFragment() {
            return this.affiliatesSpannableTextFragment;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.affiliatesSpannableTextFragment, heading.affiliatesSpannableTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", affiliatesSpannableTextFragment=" + this.affiliatesSpannableTextFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/z$d;", "", "", "__typename", "Lac/o6;", "mediaItem", "<init>", "(Ljava/lang/String;Lac/o6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/o6;", "()Lac/o6;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.z$d, reason: from toString */
    public static final /* data */ class Hero {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MediaItem mediaItem;

        public Hero(@NotNull String __typename, @NotNull MediaItem mediaItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
            this.__typename = __typename;
            this.mediaItem = mediaItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MediaItem getMediaItem() {
            return this.mediaItem;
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
            if (!(other instanceof Hero)) {
                return false;
            }
            Hero hero = (Hero) other;
            return Intrinsics.m123810e(this.__typename, hero.__typename) && Intrinsics.m123810e(this.mediaItem, hero.mediaItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mediaItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Hero(__typename=" + this.__typename + ", mediaItem=" + this.mediaItem + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/z$e;", "", "", "__typename", "Lkc/ce;", "affiliatesIconText", "<init>", "(Ljava/lang/String;Lkc/ce;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ce;", "()Lkc/ce;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.z$e, reason: from toString */
    public static final /* data */ class Location {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesIconText affiliatesIconText;

        public Location(@NotNull String __typename, @NotNull AffiliatesIconText affiliatesIconText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesIconText, "affiliatesIconText");
            this.__typename = __typename;
            this.affiliatesIconText = affiliatesIconText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesIconText getAffiliatesIconText() {
            return this.affiliatesIconText;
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
            return Intrinsics.m123810e(this.__typename, location.__typename) && Intrinsics.m123810e(this.affiliatesIconText, location.affiliatesIconText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesIconText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Location(__typename=" + this.__typename + ", affiliatesIconText=" + this.affiliatesIconText + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/z$f;", "", "", "__typename", "Lac/k;", "affiliateCreatorShopFragment", "<init>", "(Ljava/lang/String;Lac/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/k;", "()Lac/k;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.z$f, reason: from toString */
    public static final /* data */ class ShopDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateCreatorShopFragment affiliateCreatorShopFragment;

        public ShopDetails(@NotNull String __typename, @NotNull AffiliateCreatorShopFragment affiliateCreatorShopFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateCreatorShopFragment, "affiliateCreatorShopFragment");
            this.__typename = __typename;
            this.affiliateCreatorShopFragment = affiliateCreatorShopFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateCreatorShopFragment getAffiliateCreatorShopFragment() {
            return this.affiliateCreatorShopFragment;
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
            if (!(other instanceof ShopDetails)) {
                return false;
            }
            ShopDetails shopDetails = (ShopDetails) other;
            return Intrinsics.m123810e(this.__typename, shopDetails.__typename) && Intrinsics.m123810e(this.affiliateCreatorShopFragment, shopDetails.affiliateCreatorShopFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateCreatorShopFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShopDetails(__typename=" + this.__typename + ", affiliateCreatorShopFragment=" + this.affiliateCreatorShopFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/z$g;", "", "", "__typename", "Lfc/h;", "affiliatesBadgeFragment", "<init>", "(Ljava/lang/String;Lfc/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/h;", "()Lfc/h;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.z$g, reason: from toString */
    public static final /* data */ class Tag {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesBadgeFragment affiliatesBadgeFragment;

        public Tag(@NotNull String __typename, @NotNull AffiliatesBadgeFragment affiliatesBadgeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesBadgeFragment, "affiliatesBadgeFragment");
            this.__typename = __typename;
            this.affiliatesBadgeFragment = affiliatesBadgeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesBadgeFragment getAffiliatesBadgeFragment() {
            return this.affiliatesBadgeFragment;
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
            if (!(other instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) other;
            return Intrinsics.m123810e(this.__typename, tag.__typename) && Intrinsics.m123810e(this.affiliatesBadgeFragment, tag.affiliatesBadgeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesBadgeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Tag(__typename=" + this.__typename + ", affiliatesBadgeFragment=" + this.affiliatesBadgeFragment + ")";
        }
    }

    public AffiliatesCuratedTripCollectionItemFragment(@NotNull CardLinkAction cardLinkAction, @NotNull String curatedTripId, @NotNull List<Description> description, @NotNull List<Heading> heading, @NotNull Hero hero, Location location, ShopDetails shopDetails, @NotNull List<Tag> tags) {
        Intrinsics.checkNotNullParameter(cardLinkAction, "cardLinkAction");
        Intrinsics.checkNotNullParameter(curatedTripId, "curatedTripId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(hero, "hero");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.cardLinkAction = cardLinkAction;
        this.curatedTripId = curatedTripId;
        this.description = description;
        this.heading = heading;
        this.hero = hero;
        this.location = location;
        this.shopDetails = shopDetails;
        this.tags = tags;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CardLinkAction getCardLinkAction() {
        return this.cardLinkAction;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCuratedTripId() {
        return this.curatedTripId;
    }

    @NotNull
    /* renamed from: c */
    public final List<Description> m2008c() {
        return this.description;
    }

    @NotNull
    /* renamed from: d */
    public final List<Heading> m2009d() {
        return this.heading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Hero getHero() {
        return this.hero;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCuratedTripCollectionItemFragment)) {
            return false;
        }
        AffiliatesCuratedTripCollectionItemFragment affiliatesCuratedTripCollectionItemFragment = (AffiliatesCuratedTripCollectionItemFragment) other;
        return Intrinsics.m123810e(this.cardLinkAction, affiliatesCuratedTripCollectionItemFragment.cardLinkAction) && Intrinsics.m123810e(this.curatedTripId, affiliatesCuratedTripCollectionItemFragment.curatedTripId) && Intrinsics.m123810e(this.description, affiliatesCuratedTripCollectionItemFragment.description) && Intrinsics.m123810e(this.heading, affiliatesCuratedTripCollectionItemFragment.heading) && Intrinsics.m123810e(this.hero, affiliatesCuratedTripCollectionItemFragment.hero) && Intrinsics.m123810e(this.location, affiliatesCuratedTripCollectionItemFragment.location) && Intrinsics.m123810e(this.shopDetails, affiliatesCuratedTripCollectionItemFragment.shopDetails) && Intrinsics.m123810e(this.tags, affiliatesCuratedTripCollectionItemFragment.tags);
    }

    /* renamed from: f, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* renamed from: g, reason: from getter */
    public final ShopDetails getShopDetails() {
        return this.shopDetails;
    }

    @NotNull
    /* renamed from: h */
    public final List<Tag> m2013h() {
        return this.tags;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.cardLinkAction.hashCode() * 31) + this.curatedTripId.hashCode()) * 31) + this.description.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.hero.hashCode()) * 31;
        Location location = this.location;
        int iHashCode2 = (iHashCode + (location == null ? 0 : location.hashCode())) * 31;
        ShopDetails shopDetails = this.shopDetails;
        return ((iHashCode2 + (shopDetails != null ? shopDetails.hashCode() : 0)) * 31) + this.tags.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCuratedTripCollectionItemFragment(cardLinkAction=" + this.cardLinkAction + ", curatedTripId=" + this.curatedTripId + ", description=" + this.description + ", heading=" + this.heading + ", hero=" + this.hero + ", location=" + this.location + ", shopDetails=" + this.shopDetails + ", tags=" + this.tags + ")";
    }
}
