package p586rv;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicTabs;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingListingContainerHeaderFragment;
import sy.EgdsExpandoCardFragment;
import sy.RangeIndicatorCardFragment;
import v20.ShoppingBannerFragment;

/* compiled from: NestedListingContainerFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001:\u000b\u001f\u0018\u001b!'(#)%\u001d*B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006+"}, m122960d2 = {"Lrv/a;", "Lma/m0;", "Lrv/a$f;", "nestedContainerHeading", "", "Lrv/a$d;", "items", "Lrv/a$e;", "layout", "Lrv/a$c;", "impressionAnalytics", "<init>", "(Lrv/a$f;Ljava/util/List;Lrv/a$e;Lrv/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrv/a$f;", "()Lrv/a$f;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lrv/a$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrv/a$e;", "g", "Lrv/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrv/a$c;", "i", "k", "j", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rv.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class NestedListingContainerFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final NestedContainerHeading nestedContainerHeading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Layout layout;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrv/a$a;", "", "", "__typename", "Lsy/r2;", "egdsExpandoCardFragment", "<init>", "(Ljava/lang/String;Lsy/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/r2;", "()Lsy/r2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$a, reason: from toString */
    public static final /* data */ class Expando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsExpandoCardFragment egdsExpandoCardFragment;

        public Expando(@NotNull String __typename, @NotNull EgdsExpandoCardFragment egdsExpandoCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsExpandoCardFragment, "egdsExpandoCardFragment");
            this.__typename = __typename;
            this.egdsExpandoCardFragment = egdsExpandoCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsExpandoCardFragment getEgdsExpandoCardFragment() {
            return this.egdsExpandoCardFragment;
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
            if (!(other instanceof Expando)) {
                return false;
            }
            Expando expando = (Expando) other;
            return Intrinsics.m123810e(this.__typename, expando.__typename) && Intrinsics.m123810e(this.egdsExpandoCardFragment, expando.egdsExpandoCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsExpandoCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Expando(__typename=" + this.__typename + ", egdsExpandoCardFragment=" + this.egdsExpandoCardFragment + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrv/a$b;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$b, reason: from toString */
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

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrv/a$c;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$c, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, impressionAnalytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrv/a$d;", "", "", "__typename", "Lrv/a$i;", "onShoppingListingContainer", "Lrv/a$k;", "onShoppingRangeIndicatorCard", "<init>", "(Ljava/lang/String;Lrv/a$i;Lrv/a$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lrv/a$i;", "()Lrv/a$i;", "Lrv/a$k;", "()Lrv/a$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$d, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingListingContainer onShoppingListingContainer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnShoppingRangeIndicatorCard onShoppingRangeIndicatorCard;

        public Item(@NotNull String __typename, OnShoppingListingContainer onShoppingListingContainer, OnShoppingRangeIndicatorCard onShoppingRangeIndicatorCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingListingContainer = onShoppingListingContainer;
            this.onShoppingRangeIndicatorCard = onShoppingRangeIndicatorCard;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingListingContainer getOnShoppingListingContainer() {
            return this.onShoppingListingContainer;
        }

        /* renamed from: b, reason: from getter */
        public final OnShoppingRangeIndicatorCard getOnShoppingRangeIndicatorCard() {
            return this.onShoppingRangeIndicatorCard;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.onShoppingListingContainer, item.onShoppingListingContainer) && Intrinsics.m123810e(this.onShoppingRangeIndicatorCard, item.onShoppingRangeIndicatorCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingListingContainer onShoppingListingContainer = this.onShoppingListingContainer;
            int iHashCode2 = (iHashCode + (onShoppingListingContainer == null ? 0 : onShoppingListingContainer.hashCode())) * 31;
            OnShoppingRangeIndicatorCard onShoppingRangeIndicatorCard = this.onShoppingRangeIndicatorCard;
            return iHashCode2 + (onShoppingRangeIndicatorCard != null ? onShoppingRangeIndicatorCard.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", onShoppingListingContainer=" + this.onShoppingListingContainer + ", onShoppingRangeIndicatorCard=" + this.onShoppingRangeIndicatorCard + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Lrv/a$e;", "", "", "__typename", "Lrv/a$g;", "onEGDSBasicTabs", "Lrv/a$j;", "onShoppingListingExpandoCardContainer", "Lrv/a$h;", "onShoppingBanner", "<init>", "(Ljava/lang/String;Lrv/a$g;Lrv/a$j;Lrv/a$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lrv/a$g;", "()Lrv/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrv/a$j;", "()Lrv/a$j;", "Lrv/a$h;", "()Lrv/a$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$e, reason: from toString */
    public static final /* data */ class Layout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSBasicTabs onEGDSBasicTabs;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnShoppingListingExpandoCardContainer onShoppingListingExpandoCardContainer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnShoppingBanner onShoppingBanner;

        public Layout(@NotNull String __typename, OnEGDSBasicTabs onEGDSBasicTabs, OnShoppingListingExpandoCardContainer onShoppingListingExpandoCardContainer, OnShoppingBanner onShoppingBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSBasicTabs = onEGDSBasicTabs;
            this.onShoppingListingExpandoCardContainer = onShoppingListingExpandoCardContainer;
            this.onShoppingBanner = onShoppingBanner;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSBasicTabs getOnEGDSBasicTabs() {
            return this.onEGDSBasicTabs;
        }

        /* renamed from: b, reason: from getter */
        public final OnShoppingBanner getOnShoppingBanner() {
            return this.onShoppingBanner;
        }

        /* renamed from: c, reason: from getter */
        public final OnShoppingListingExpandoCardContainer getOnShoppingListingExpandoCardContainer() {
            return this.onShoppingListingExpandoCardContainer;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Layout)) {
                return false;
            }
            Layout layout = (Layout) other;
            return Intrinsics.m123810e(this.__typename, layout.__typename) && Intrinsics.m123810e(this.onEGDSBasicTabs, layout.onEGDSBasicTabs) && Intrinsics.m123810e(this.onShoppingListingExpandoCardContainer, layout.onShoppingListingExpandoCardContainer) && Intrinsics.m123810e(this.onShoppingBanner, layout.onShoppingBanner);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSBasicTabs onEGDSBasicTabs = this.onEGDSBasicTabs;
            int iHashCode2 = (iHashCode + (onEGDSBasicTabs == null ? 0 : onEGDSBasicTabs.hashCode())) * 31;
            OnShoppingListingExpandoCardContainer onShoppingListingExpandoCardContainer = this.onShoppingListingExpandoCardContainer;
            int iHashCode3 = (iHashCode2 + (onShoppingListingExpandoCardContainer == null ? 0 : onShoppingListingExpandoCardContainer.hashCode())) * 31;
            OnShoppingBanner onShoppingBanner = this.onShoppingBanner;
            return iHashCode3 + (onShoppingBanner != null ? onShoppingBanner.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Layout(__typename=" + this.__typename + ", onEGDSBasicTabs=" + this.onEGDSBasicTabs + ", onShoppingListingExpandoCardContainer=" + this.onShoppingListingExpandoCardContainer + ", onShoppingBanner=" + this.onShoppingBanner + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrv/a$f;", "", "", "__typename", "Luv/h;", "shoppingListingContainerHeaderFragment", "<init>", "(Ljava/lang/String;Luv/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luv/h;", "()Luv/h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$f, reason: from toString */
    public static final /* data */ class NestedContainerHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment;

        public NestedContainerHeading(@NotNull String __typename, @NotNull ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingListingContainerHeaderFragment, "shoppingListingContainerHeaderFragment");
            this.__typename = __typename;
            this.shoppingListingContainerHeaderFragment = shoppingListingContainerHeaderFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingListingContainerHeaderFragment getShoppingListingContainerHeaderFragment() {
            return this.shoppingListingContainerHeaderFragment;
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
            if (!(other instanceof NestedContainerHeading)) {
                return false;
            }
            NestedContainerHeading nestedContainerHeading = (NestedContainerHeading) other;
            return Intrinsics.m123810e(this.__typename, nestedContainerHeading.__typename) && Intrinsics.m123810e(this.shoppingListingContainerHeaderFragment, nestedContainerHeading.shoppingListingContainerHeaderFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingListingContainerHeaderFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NestedContainerHeading(__typename=" + this.__typename + ", shoppingListingContainerHeaderFragment=" + this.shoppingListingContainerHeaderFragment + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrv/a$g;", "", "", "__typename", "Lge/d1;", "egdsBasicTabs", "<init>", "(Ljava/lang/String;Lge/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/d1;", "()Lge/d1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$g, reason: from toString */
    public static final /* data */ class OnEGDSBasicTabs {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicTabs egdsBasicTabs;

        public OnEGDSBasicTabs(@NotNull String __typename, @NotNull EgdsBasicTabs egdsBasicTabs) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicTabs, "egdsBasicTabs");
            this.__typename = __typename;
            this.egdsBasicTabs = egdsBasicTabs;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicTabs getEgdsBasicTabs() {
            return this.egdsBasicTabs;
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
            if (!(other instanceof OnEGDSBasicTabs)) {
                return false;
            }
            OnEGDSBasicTabs onEGDSBasicTabs = (OnEGDSBasicTabs) other;
            return Intrinsics.m123810e(this.__typename, onEGDSBasicTabs.__typename) && Intrinsics.m123810e(this.egdsBasicTabs, onEGDSBasicTabs.egdsBasicTabs);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicTabs.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSBasicTabs(__typename=" + this.__typename + ", egdsBasicTabs=" + this.egdsBasicTabs + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrv/a$h;", "", "", "__typename", "Lv20/s;", "shoppingBannerFragment", "<init>", "(Ljava/lang/String;Lv20/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv20/s;", "()Lv20/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$h, reason: from toString */
    public static final /* data */ class OnShoppingBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBannerFragment shoppingBannerFragment;

        public OnShoppingBanner(@NotNull String __typename, @NotNull ShoppingBannerFragment shoppingBannerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBannerFragment, "shoppingBannerFragment");
            this.__typename = __typename;
            this.shoppingBannerFragment = shoppingBannerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBannerFragment getShoppingBannerFragment() {
            return this.shoppingBannerFragment;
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
            if (!(other instanceof OnShoppingBanner)) {
                return false;
            }
            OnShoppingBanner onShoppingBanner = (OnShoppingBanner) other;
            return Intrinsics.m123810e(this.__typename, onShoppingBanner.__typename) && Intrinsics.m123810e(this.shoppingBannerFragment, onShoppingBanner.shoppingBannerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBannerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingBanner(__typename=" + this.__typename + ", shoppingBannerFragment=" + this.shoppingBannerFragment + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrv/a$i;", "", "", "__typename", "Luv/g;", "shoppingListingContainer", "<init>", "(Ljava/lang/String;Luv/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luv/g;", "()Luv/g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$i, reason: from toString */
    public static final /* data */ class OnShoppingListingContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingListingContainer shoppingListingContainer;

        public OnShoppingListingContainer(@NotNull String __typename, @NotNull ShoppingListingContainer shoppingListingContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingListingContainer, "shoppingListingContainer");
            this.__typename = __typename;
            this.shoppingListingContainer = shoppingListingContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingListingContainer getShoppingListingContainer() {
            return this.shoppingListingContainer;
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
            if (!(other instanceof OnShoppingListingContainer)) {
                return false;
            }
            OnShoppingListingContainer onShoppingListingContainer = (OnShoppingListingContainer) other;
            return Intrinsics.m123810e(this.__typename, onShoppingListingContainer.__typename) && Intrinsics.m123810e(this.shoppingListingContainer, onShoppingListingContainer.shoppingListingContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingListingContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingListingContainer(__typename=" + this.__typename + ", shoppingListingContainer=" + this.shoppingListingContainer + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrv/a$j;", "", "Lrv/a$a;", "expando", "Lrv/a$b;", "graphic", "<init>", "(Lrv/a$a;Lrv/a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrv/a$a;", "()Lrv/a$a;", "b", "Lrv/a$b;", "()Lrv/a$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$j, reason: from toString */
    public static final /* data */ class OnShoppingListingExpandoCardContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Expando expando;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        public OnShoppingListingExpandoCardContainer(@NotNull Expando expando, Graphic graphic) {
            Intrinsics.checkNotNullParameter(expando, "expando");
            this.expando = expando;
            this.graphic = graphic;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Expando getExpando() {
            return this.expando;
        }

        /* renamed from: b, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingListingExpandoCardContainer)) {
                return false;
            }
            OnShoppingListingExpandoCardContainer onShoppingListingExpandoCardContainer = (OnShoppingListingExpandoCardContainer) other;
            return Intrinsics.m123810e(this.expando, onShoppingListingExpandoCardContainer.expando) && Intrinsics.m123810e(this.graphic, onShoppingListingExpandoCardContainer.graphic);
        }

        public int hashCode() {
            int iHashCode = this.expando.hashCode() * 31;
            Graphic graphic = this.graphic;
            return iHashCode + (graphic == null ? 0 : graphic.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnShoppingListingExpandoCardContainer(expando=" + this.expando + ", graphic=" + this.graphic + ")";
        }
    }

    /* compiled from: NestedListingContainerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrv/a$k;", "", "", "__typename", "Lsy/gt;", "rangeIndicatorCardFragment", "<init>", "(Ljava/lang/String;Lsy/gt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/gt;", "()Lsy/gt;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rv.a$k, reason: from toString */
    public static final /* data */ class OnShoppingRangeIndicatorCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RangeIndicatorCardFragment rangeIndicatorCardFragment;

        public OnShoppingRangeIndicatorCard(@NotNull String __typename, @NotNull RangeIndicatorCardFragment rangeIndicatorCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(rangeIndicatorCardFragment, "rangeIndicatorCardFragment");
            this.__typename = __typename;
            this.rangeIndicatorCardFragment = rangeIndicatorCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RangeIndicatorCardFragment getRangeIndicatorCardFragment() {
            return this.rangeIndicatorCardFragment;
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
            if (!(other instanceof OnShoppingRangeIndicatorCard)) {
                return false;
            }
            OnShoppingRangeIndicatorCard onShoppingRangeIndicatorCard = (OnShoppingRangeIndicatorCard) other;
            return Intrinsics.m123810e(this.__typename, onShoppingRangeIndicatorCard.__typename) && Intrinsics.m123810e(this.rangeIndicatorCardFragment, onShoppingRangeIndicatorCard.rangeIndicatorCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.rangeIndicatorCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingRangeIndicatorCard(__typename=" + this.__typename + ", rangeIndicatorCardFragment=" + this.rangeIndicatorCardFragment + ")";
        }
    }

    public NestedListingContainerFragment(NestedContainerHeading nestedContainerHeading, @NotNull List<Item> items, @NotNull Layout layout, ImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.nestedContainerHeading = nestedContainerHeading;
        this.items = items;
        this.layout = layout;
        this.impressionAnalytics = impressionAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<Item> m207219b() {
        return this.items;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Layout getLayout() {
        return this.layout;
    }

    /* renamed from: d, reason: from getter */
    public final NestedContainerHeading getNestedContainerHeading() {
        return this.nestedContainerHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NestedListingContainerFragment)) {
            return false;
        }
        NestedListingContainerFragment nestedListingContainerFragment = (NestedListingContainerFragment) other;
        return Intrinsics.m123810e(this.nestedContainerHeading, nestedListingContainerFragment.nestedContainerHeading) && Intrinsics.m123810e(this.items, nestedListingContainerFragment.items) && Intrinsics.m123810e(this.layout, nestedListingContainerFragment.layout) && Intrinsics.m123810e(this.impressionAnalytics, nestedListingContainerFragment.impressionAnalytics);
    }

    public int hashCode() {
        NestedContainerHeading nestedContainerHeading = this.nestedContainerHeading;
        int iHashCode = (((((nestedContainerHeading == null ? 0 : nestedContainerHeading.hashCode()) * 31) + this.items.hashCode()) * 31) + this.layout.hashCode()) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        return iHashCode + (impressionAnalytics != null ? impressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NestedListingContainerFragment(nestedContainerHeading=" + this.nestedContainerHeading + ", items=" + this.items + ", layout=" + this.layout + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
