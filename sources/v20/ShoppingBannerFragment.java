package v20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingProductJoinListContainer;

/* compiled from: ShoppingBannerFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u001d\u001f\u001b#%!'BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001b\u0010\u0012R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b#\u0010.¨\u0006/"}, m122960d2 = {"Lv20/s;", "Lma/m0;", "Lv20/s$a;", "container", "Lv20/s$e;", "shoppingBannerContent", "", "shoppingBannerImpressionAnalytics", "", "Lv20/s$d;", "overlayContents", "Lv20/s$f;", "shoppingJoinListContainer", "Lv20/s$g;", "theme", "<init>", "(Lv20/s$a;Lv20/s$e;Ljava/lang/String;Ljava/util/List;Lv20/s$f;Lv20/s$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lv20/s$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv20/s$a;", "e", "Lv20/s$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv20/s$e;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Ljava/util/List;", "b", "()Ljava/util/List;", "h", "Lv20/s$f;", "()Lv20/s$f;", "i", "Lv20/s$g;", "()Lv20/s$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v20.s, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ShoppingBannerFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Container container;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingBannerContent shoppingBannerContent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String shoppingBannerImpressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<OverlayContent> overlayContents;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ShoppingJoinListContainer shoppingJoinListContainer;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Theme theme;

    /* compiled from: ShoppingBannerFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lv20/s$a;", "", "", "__typename", "Lv20/s$c;", "onShoppingBannerStaticContainer", "Lv20/s$b;", "onShoppingBannerExpandoContainer", "<init>", "(Ljava/lang/String;Lv20/s$c;Lv20/s$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lv20/s$c;", "()Lv20/s$c;", "Lv20/s$b;", "()Lv20/s$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.s$a, reason: from toString */
    public static final /* data */ class Container {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingBannerStaticContainer onShoppingBannerStaticContainer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnShoppingBannerExpandoContainer onShoppingBannerExpandoContainer;

        public Container(@NotNull String __typename, OnShoppingBannerStaticContainer onShoppingBannerStaticContainer, OnShoppingBannerExpandoContainer onShoppingBannerExpandoContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingBannerStaticContainer = onShoppingBannerStaticContainer;
            this.onShoppingBannerExpandoContainer = onShoppingBannerExpandoContainer;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingBannerExpandoContainer getOnShoppingBannerExpandoContainer() {
            return this.onShoppingBannerExpandoContainer;
        }

        /* renamed from: b, reason: from getter */
        public final OnShoppingBannerStaticContainer getOnShoppingBannerStaticContainer() {
            return this.onShoppingBannerStaticContainer;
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
            if (!(other instanceof Container)) {
                return false;
            }
            Container container = (Container) other;
            return Intrinsics.m123810e(this.__typename, container.__typename) && Intrinsics.m123810e(this.onShoppingBannerStaticContainer, container.onShoppingBannerStaticContainer) && Intrinsics.m123810e(this.onShoppingBannerExpandoContainer, container.onShoppingBannerExpandoContainer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingBannerStaticContainer onShoppingBannerStaticContainer = this.onShoppingBannerStaticContainer;
            int iHashCode2 = (iHashCode + (onShoppingBannerStaticContainer == null ? 0 : onShoppingBannerStaticContainer.hashCode())) * 31;
            OnShoppingBannerExpandoContainer onShoppingBannerExpandoContainer = this.onShoppingBannerExpandoContainer;
            return iHashCode2 + (onShoppingBannerExpandoContainer != null ? onShoppingBannerExpandoContainer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Container(__typename=" + this.__typename + ", onShoppingBannerStaticContainer=" + this.onShoppingBannerStaticContainer + ", onShoppingBannerExpandoContainer=" + this.onShoppingBannerExpandoContainer + ")";
        }
    }

    /* compiled from: ShoppingBannerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv20/s$b;", "", "", "__typename", "Lv20/q;", "shoppingBannerExpandoContainerFragment", "<init>", "(Ljava/lang/String;Lv20/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv20/q;", "()Lv20/q;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.s$b, reason: from toString */
    public static final /* data */ class OnShoppingBannerExpandoContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBannerExpandoContainerFragment shoppingBannerExpandoContainerFragment;

        public OnShoppingBannerExpandoContainer(@NotNull String __typename, @NotNull ShoppingBannerExpandoContainerFragment shoppingBannerExpandoContainerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBannerExpandoContainerFragment, "shoppingBannerExpandoContainerFragment");
            this.__typename = __typename;
            this.shoppingBannerExpandoContainerFragment = shoppingBannerExpandoContainerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBannerExpandoContainerFragment getShoppingBannerExpandoContainerFragment() {
            return this.shoppingBannerExpandoContainerFragment;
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
            if (!(other instanceof OnShoppingBannerExpandoContainer)) {
                return false;
            }
            OnShoppingBannerExpandoContainer onShoppingBannerExpandoContainer = (OnShoppingBannerExpandoContainer) other;
            return Intrinsics.m123810e(this.__typename, onShoppingBannerExpandoContainer.__typename) && Intrinsics.m123810e(this.shoppingBannerExpandoContainerFragment, onShoppingBannerExpandoContainer.shoppingBannerExpandoContainerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBannerExpandoContainerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingBannerExpandoContainer(__typename=" + this.__typename + ", shoppingBannerExpandoContainerFragment=" + this.shoppingBannerExpandoContainerFragment + ")";
        }
    }

    /* compiled from: ShoppingBannerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv20/s$c;", "", "", "__typename", "Lv20/p0;", "shoppingBannerStaticContainerFragment", "<init>", "(Ljava/lang/String;Lv20/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv20/p0;", "()Lv20/p0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.s$c, reason: from toString */
    public static final /* data */ class OnShoppingBannerStaticContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBannerStaticContainerFragment shoppingBannerStaticContainerFragment;

        public OnShoppingBannerStaticContainer(@NotNull String __typename, @NotNull ShoppingBannerStaticContainerFragment shoppingBannerStaticContainerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBannerStaticContainerFragment, "shoppingBannerStaticContainerFragment");
            this.__typename = __typename;
            this.shoppingBannerStaticContainerFragment = shoppingBannerStaticContainerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBannerStaticContainerFragment getShoppingBannerStaticContainerFragment() {
            return this.shoppingBannerStaticContainerFragment;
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
            if (!(other instanceof OnShoppingBannerStaticContainer)) {
                return false;
            }
            OnShoppingBannerStaticContainer onShoppingBannerStaticContainer = (OnShoppingBannerStaticContainer) other;
            return Intrinsics.m123810e(this.__typename, onShoppingBannerStaticContainer.__typename) && Intrinsics.m123810e(this.shoppingBannerStaticContainerFragment, onShoppingBannerStaticContainer.shoppingBannerStaticContainerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBannerStaticContainerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingBannerStaticContainer(__typename=" + this.__typename + ", shoppingBannerStaticContainerFragment=" + this.shoppingBannerStaticContainerFragment + ")";
        }
    }

    /* compiled from: ShoppingBannerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv20/s$d;", "", "", "__typename", "Lv20/g0;", "shoppingBannerOverlayContentGroupFragment", "<init>", "(Ljava/lang/String;Lv20/g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv20/g0;", "()Lv20/g0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.s$d, reason: from toString */
    public static final /* data */ class OverlayContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBannerOverlayContentGroupFragment shoppingBannerOverlayContentGroupFragment;

        public OverlayContent(@NotNull String __typename, @NotNull ShoppingBannerOverlayContentGroupFragment shoppingBannerOverlayContentGroupFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBannerOverlayContentGroupFragment, "shoppingBannerOverlayContentGroupFragment");
            this.__typename = __typename;
            this.shoppingBannerOverlayContentGroupFragment = shoppingBannerOverlayContentGroupFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBannerOverlayContentGroupFragment getShoppingBannerOverlayContentGroupFragment() {
            return this.shoppingBannerOverlayContentGroupFragment;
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
            if (!(other instanceof OverlayContent)) {
                return false;
            }
            OverlayContent overlayContent = (OverlayContent) other;
            return Intrinsics.m123810e(this.__typename, overlayContent.__typename) && Intrinsics.m123810e(this.shoppingBannerOverlayContentGroupFragment, overlayContent.shoppingBannerOverlayContentGroupFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBannerOverlayContentGroupFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OverlayContent(__typename=" + this.__typename + ", shoppingBannerOverlayContentGroupFragment=" + this.shoppingBannerOverlayContentGroupFragment + ")";
        }
    }

    /* compiled from: ShoppingBannerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv20/s$e;", "", "", "__typename", "Lv20/i;", "shoppingBannerContentFragment", "<init>", "(Ljava/lang/String;Lv20/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv20/i;", "()Lv20/i;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.s$e, reason: from toString */
    public static final /* data */ class ShoppingBannerContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBannerContentFragment shoppingBannerContentFragment;

        public ShoppingBannerContent(@NotNull String __typename, @NotNull ShoppingBannerContentFragment shoppingBannerContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBannerContentFragment, "shoppingBannerContentFragment");
            this.__typename = __typename;
            this.shoppingBannerContentFragment = shoppingBannerContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBannerContentFragment getShoppingBannerContentFragment() {
            return this.shoppingBannerContentFragment;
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
            if (!(other instanceof ShoppingBannerContent)) {
                return false;
            }
            ShoppingBannerContent shoppingBannerContent = (ShoppingBannerContent) other;
            return Intrinsics.m123810e(this.__typename, shoppingBannerContent.__typename) && Intrinsics.m123810e(this.shoppingBannerContentFragment, shoppingBannerContent.shoppingBannerContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBannerContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingBannerContent(__typename=" + this.__typename + ", shoppingBannerContentFragment=" + this.shoppingBannerContentFragment + ")";
        }
    }

    /* compiled from: ShoppingBannerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv20/s$f;", "", "", "__typename", "Lzx/k0;", "shoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lzx/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzx/k0;", "()Lzx/k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.s$f, reason: from toString */
    public static final /* data */ class ShoppingJoinListContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductJoinListContainer shoppingProductJoinListContainer;

        public ShoppingJoinListContainer(@NotNull String __typename, @NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "shoppingProductJoinListContainer");
            this.__typename = __typename;
            this.shoppingProductJoinListContainer = shoppingProductJoinListContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductJoinListContainer getShoppingProductJoinListContainer() {
            return this.shoppingProductJoinListContainer;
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
            if (!(other instanceof ShoppingJoinListContainer)) {
                return false;
            }
            ShoppingJoinListContainer shoppingJoinListContainer = (ShoppingJoinListContainer) other;
            return Intrinsics.m123810e(this.__typename, shoppingJoinListContainer.__typename) && Intrinsics.m123810e(this.shoppingProductJoinListContainer, shoppingJoinListContainer.shoppingProductJoinListContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductJoinListContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingJoinListContainer(__typename=" + this.__typename + ", shoppingProductJoinListContainer=" + this.shoppingProductJoinListContainer + ")";
        }
    }

    /* compiled from: ShoppingBannerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv20/s$g;", "", "", "__typename", "Lv20/s0;", "shoppingBannerThemeFragment", "<init>", "(Ljava/lang/String;Lv20/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv20/s0;", "()Lv20/s0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.s$g, reason: from toString */
    public static final /* data */ class Theme {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBannerThemeFragment shoppingBannerThemeFragment;

        public Theme(@NotNull String __typename, @NotNull ShoppingBannerThemeFragment shoppingBannerThemeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBannerThemeFragment, "shoppingBannerThemeFragment");
            this.__typename = __typename;
            this.shoppingBannerThemeFragment = shoppingBannerThemeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBannerThemeFragment getShoppingBannerThemeFragment() {
            return this.shoppingBannerThemeFragment;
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
            if (!(other instanceof Theme)) {
                return false;
            }
            Theme theme = (Theme) other;
            return Intrinsics.m123810e(this.__typename, theme.__typename) && Intrinsics.m123810e(this.shoppingBannerThemeFragment, theme.shoppingBannerThemeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBannerThemeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Theme(__typename=" + this.__typename + ", shoppingBannerThemeFragment=" + this.shoppingBannerThemeFragment + ")";
        }
    }

    public ShoppingBannerFragment(@NotNull Container container, @NotNull ShoppingBannerContent shoppingBannerContent, String str, List<OverlayContent> list, ShoppingJoinListContainer shoppingJoinListContainer, Theme theme) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(shoppingBannerContent, "shoppingBannerContent");
        this.container = container;
        this.shoppingBannerContent = shoppingBannerContent;
        this.shoppingBannerImpressionAnalytics = str;
        this.overlayContents = list;
        this.shoppingJoinListContainer = shoppingJoinListContainer;
        this.theme = theme;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Container getContainer() {
        return this.container;
    }

    /* renamed from: b */
    public final List<OverlayContent> m242309b() {
        return this.overlayContents;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ShoppingBannerContent getShoppingBannerContent() {
        return this.shoppingBannerContent;
    }

    /* renamed from: d, reason: from getter */
    public final String getShoppingBannerImpressionAnalytics() {
        return this.shoppingBannerImpressionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final ShoppingJoinListContainer getShoppingJoinListContainer() {
        return this.shoppingJoinListContainer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingBannerFragment)) {
            return false;
        }
        ShoppingBannerFragment shoppingBannerFragment = (ShoppingBannerFragment) other;
        return Intrinsics.m123810e(this.container, shoppingBannerFragment.container) && Intrinsics.m123810e(this.shoppingBannerContent, shoppingBannerFragment.shoppingBannerContent) && Intrinsics.m123810e(this.shoppingBannerImpressionAnalytics, shoppingBannerFragment.shoppingBannerImpressionAnalytics) && Intrinsics.m123810e(this.overlayContents, shoppingBannerFragment.overlayContents) && Intrinsics.m123810e(this.shoppingJoinListContainer, shoppingBannerFragment.shoppingJoinListContainer) && Intrinsics.m123810e(this.theme, shoppingBannerFragment.theme);
    }

    /* renamed from: f, reason: from getter */
    public final Theme getTheme() {
        return this.theme;
    }

    public int hashCode() {
        int iHashCode = ((this.container.hashCode() * 31) + this.shoppingBannerContent.hashCode()) * 31;
        String str = this.shoppingBannerImpressionAnalytics;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<OverlayContent> list = this.overlayContents;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
        int iHashCode4 = (iHashCode3 + (shoppingJoinListContainer == null ? 0 : shoppingJoinListContainer.hashCode())) * 31;
        Theme theme = this.theme;
        return iHashCode4 + (theme != null ? theme.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingBannerFragment(container=" + this.container + ", shoppingBannerContent=" + this.shoppingBannerContent + ", shoppingBannerImpressionAnalytics=" + this.shoppingBannerImpressionAnalytics + ", overlayContents=" + this.overlayContents + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ", theme=" + this.theme + ")";
    }
}
