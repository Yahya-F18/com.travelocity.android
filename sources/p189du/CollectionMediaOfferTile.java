package p189du;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsSpannableList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import us.IncentivesMediaFragment;
import us.IncentivesMediaTilePriceFragment;

/* compiled from: CollectionMediaOfferTile.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001d \u001b\"*.B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001b\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Ldu/k;", "Lma/m0;", "Ldu/k$e;", "media", "Ldu/k$c;", "content", "Ldu/k$d;", "details", "Ldu/k$f;", AppsFlyerConstants.PRICE, "Ldu/k$b;", "cardLink", "Ldu/k$a;", "action", "<init>", "(Ldu/k$e;Ldu/k$c;Ldu/k$d;Ldu/k$f;Ldu/k$b;Ldu/k$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldu/k$e;", "e", "()Ldu/k$e;", "Ldu/k$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldu/k$c;", PhoneLaunchActivity.TAG, "Ldu/k$d;", "()Ldu/k$d;", "g", "Ldu/k$f;", "()Ldu/k$f;", "h", "Ldu/k$b;", "b", "()Ldu/k$b;", "i", "Ldu/k$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldu/k$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du.k, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CollectionMediaOfferTile implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Media media;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Content content;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Details details;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Price price;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final CardLink cardLink;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Action action;

    /* compiled from: CollectionMediaOfferTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/k$a;", "", "", "__typename", "Ldu/z0;", "incentivesActionLinkFragment", "<init>", "(Ljava/lang/String;Ldu/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldu/z0;", "()Ldu/z0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.k$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IncentivesActionLinkFragment incentivesActionLinkFragment;

        public Action(@NotNull String __typename, @NotNull IncentivesActionLinkFragment incentivesActionLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(incentivesActionLinkFragment, "incentivesActionLinkFragment");
            this.__typename = __typename;
            this.incentivesActionLinkFragment = incentivesActionLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IncentivesActionLinkFragment getIncentivesActionLinkFragment() {
            return this.incentivesActionLinkFragment;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.incentivesActionLinkFragment, action.incentivesActionLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.incentivesActionLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", incentivesActionLinkFragment=" + this.incentivesActionLinkFragment + ")";
        }
    }

    /* compiled from: CollectionMediaOfferTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/k$b;", "", "", "__typename", "Ldu/z0;", "incentivesActionLinkFragment", "<init>", "(Ljava/lang/String;Ldu/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldu/z0;", "()Ldu/z0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.k$b, reason: from toString */
    public static final /* data */ class CardLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IncentivesActionLinkFragment incentivesActionLinkFragment;

        public CardLink(@NotNull String __typename, @NotNull IncentivesActionLinkFragment incentivesActionLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(incentivesActionLinkFragment, "incentivesActionLinkFragment");
            this.__typename = __typename;
            this.incentivesActionLinkFragment = incentivesActionLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IncentivesActionLinkFragment getIncentivesActionLinkFragment() {
            return this.incentivesActionLinkFragment;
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
            if (!(other instanceof CardLink)) {
                return false;
            }
            CardLink cardLink = (CardLink) other;
            return Intrinsics.m123810e(this.__typename, cardLink.__typename) && Intrinsics.m123810e(this.incentivesActionLinkFragment, cardLink.incentivesActionLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.incentivesActionLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardLink(__typename=" + this.__typename + ", incentivesActionLinkFragment=" + this.incentivesActionLinkFragment + ")";
        }
    }

    /* compiled from: CollectionMediaOfferTile.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ldu/k$c;", "", "", "title", "subTitle", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.k$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subTitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        public Content(@NotNull String title, String str, String str2) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.subTitle = str;
            this.description = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: b, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.title, content.title) && Intrinsics.m123810e(this.subTitle, content.subTitle) && Intrinsics.m123810e(this.description, content.description);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.subTitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(title=" + this.title + ", subTitle=" + this.subTitle + ", description=" + this.description + ")";
        }
    }

    /* compiled from: CollectionMediaOfferTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/k$d;", "", "", "__typename", "Lge/h7;", "egdsSpannableList", "<init>", "(Ljava/lang/String;Lge/h7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/h7;", "()Lge/h7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.k$d, reason: from toString */
    public static final /* data */ class Details {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableList egdsSpannableList;

        public Details(@NotNull String __typename, @NotNull EgdsSpannableList egdsSpannableList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableList, "egdsSpannableList");
            this.__typename = __typename;
            this.egdsSpannableList = egdsSpannableList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableList getEgdsSpannableList() {
            return this.egdsSpannableList;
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
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.m123810e(this.__typename, details.__typename) && Intrinsics.m123810e(this.egdsSpannableList, details.egdsSpannableList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableList.hashCode();
        }

        @NotNull
        public String toString() {
            return "Details(__typename=" + this.__typename + ", egdsSpannableList=" + this.egdsSpannableList + ")";
        }
    }

    /* compiled from: CollectionMediaOfferTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/k$e;", "", "", "__typename", "Lus/d1;", "incentivesMediaFragment", "<init>", "(Ljava/lang/String;Lus/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lus/d1;", "()Lus/d1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.k$e, reason: from toString */
    public static final /* data */ class Media {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IncentivesMediaFragment incentivesMediaFragment;

        public Media(@NotNull String __typename, @NotNull IncentivesMediaFragment incentivesMediaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(incentivesMediaFragment, "incentivesMediaFragment");
            this.__typename = __typename;
            this.incentivesMediaFragment = incentivesMediaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IncentivesMediaFragment getIncentivesMediaFragment() {
            return this.incentivesMediaFragment;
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
            return Intrinsics.m123810e(this.__typename, media.__typename) && Intrinsics.m123810e(this.incentivesMediaFragment, media.incentivesMediaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.incentivesMediaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Media(__typename=" + this.__typename + ", incentivesMediaFragment=" + this.incentivesMediaFragment + ")";
        }
    }

    /* compiled from: CollectionMediaOfferTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldu/k$f;", "", "", "__typename", "Lus/h1;", "incentivesMediaTilePriceFragment", "<init>", "(Ljava/lang/String;Lus/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lus/h1;", "()Lus/h1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du.k$f, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IncentivesMediaTilePriceFragment incentivesMediaTilePriceFragment;

        public Price(@NotNull String __typename, @NotNull IncentivesMediaTilePriceFragment incentivesMediaTilePriceFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(incentivesMediaTilePriceFragment, "incentivesMediaTilePriceFragment");
            this.__typename = __typename;
            this.incentivesMediaTilePriceFragment = incentivesMediaTilePriceFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IncentivesMediaTilePriceFragment getIncentivesMediaTilePriceFragment() {
            return this.incentivesMediaTilePriceFragment;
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
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.incentivesMediaTilePriceFragment, price.incentivesMediaTilePriceFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.incentivesMediaTilePriceFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", incentivesMediaTilePriceFragment=" + this.incentivesMediaTilePriceFragment + ")";
        }
    }

    public CollectionMediaOfferTile(@NotNull Media media, @NotNull Content content, Details details, @NotNull Price price, @NotNull CardLink cardLink, Action action) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(cardLink, "cardLink");
        this.media = media;
        this.content = content;
        this.details = details;
        this.price = price;
        this.cardLink = cardLink;
        this.action = action;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CardLink getCardLink() {
        return this.cardLink;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* renamed from: d, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionMediaOfferTile)) {
            return false;
        }
        CollectionMediaOfferTile collectionMediaOfferTile = (CollectionMediaOfferTile) other;
        return Intrinsics.m123810e(this.media, collectionMediaOfferTile.media) && Intrinsics.m123810e(this.content, collectionMediaOfferTile.content) && Intrinsics.m123810e(this.details, collectionMediaOfferTile.details) && Intrinsics.m123810e(this.price, collectionMediaOfferTile.price) && Intrinsics.m123810e(this.cardLink, collectionMediaOfferTile.cardLink) && Intrinsics.m123810e(this.action, collectionMediaOfferTile.action);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    public int hashCode() {
        int iHashCode = ((this.media.hashCode() * 31) + this.content.hashCode()) * 31;
        Details details = this.details;
        int iHashCode2 = (((((iHashCode + (details == null ? 0 : details.hashCode())) * 31) + this.price.hashCode()) * 31) + this.cardLink.hashCode()) * 31;
        Action action = this.action;
        return iHashCode2 + (action != null ? action.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CollectionMediaOfferTile(media=" + this.media + ", content=" + this.content + ", details=" + this.details + ", price=" + this.price + ", cardLink=" + this.cardLink + ", action=" + this.action + ")";
    }
}
