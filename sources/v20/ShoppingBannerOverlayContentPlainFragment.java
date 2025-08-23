package v20;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardShoppingButton;
import p714wr.ShoppingLinkFragment;

/* compiled from: ShoppingBannerOverlayContentPlainFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0016\u0019\u001cB/\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lv20/k0;", "Lma/m0;", "", "Lv20/k0$a;", "actionTriggers", "", GrowthMobileProviderImpl.MESSAGE, "title", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v20.k0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ShoppingBannerOverlayContentPlainFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<ActionTrigger> actionTriggers;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> message;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String title;

    /* compiled from: ShoppingBannerOverlayContentPlainFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lv20/k0$a;", "", "", "__typename", "Lv20/k0$b;", "onShoppingButton", "Lv20/k0$c;", "onShoppingLink", "<init>", "(Ljava/lang/String;Lv20/k0$b;Lv20/k0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lv20/k0$b;", "()Lv20/k0$b;", "Lv20/k0$c;", "()Lv20/k0$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.k0$a, reason: from toString */
    public static final /* data */ class ActionTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingButton onShoppingButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnShoppingLink onShoppingLink;

        public ActionTrigger(@NotNull String __typename, OnShoppingButton onShoppingButton, OnShoppingLink onShoppingLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingButton = onShoppingButton;
            this.onShoppingLink = onShoppingLink;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingButton getOnShoppingButton() {
            return this.onShoppingButton;
        }

        /* renamed from: b, reason: from getter */
        public final OnShoppingLink getOnShoppingLink() {
            return this.onShoppingLink;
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
            if (!(other instanceof ActionTrigger)) {
                return false;
            }
            ActionTrigger actionTrigger = (ActionTrigger) other;
            return Intrinsics.m123810e(this.__typename, actionTrigger.__typename) && Intrinsics.m123810e(this.onShoppingButton, actionTrigger.onShoppingButton) && Intrinsics.m123810e(this.onShoppingLink, actionTrigger.onShoppingLink);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingButton onShoppingButton = this.onShoppingButton;
            int iHashCode2 = (iHashCode + (onShoppingButton == null ? 0 : onShoppingButton.hashCode())) * 31;
            OnShoppingLink onShoppingLink = this.onShoppingLink;
            return iHashCode2 + (onShoppingLink != null ? onShoppingLink.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActionTrigger(__typename=" + this.__typename + ", onShoppingButton=" + this.onShoppingButton + ", onShoppingLink=" + this.onShoppingLink + ")";
        }
    }

    /* compiled from: ShoppingBannerOverlayContentPlainFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv20/k0$b;", "", "", "__typename", "Loy/y6;", "lodgingCardShoppingButton", "<init>", "(Ljava/lang/String;Loy/y6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/y6;", "()Loy/y6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.k0$b, reason: from toString */
    public static final /* data */ class OnShoppingButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardShoppingButton lodgingCardShoppingButton;

        public OnShoppingButton(@NotNull String __typename, @NotNull LodgingCardShoppingButton lodgingCardShoppingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardShoppingButton, "lodgingCardShoppingButton");
            this.__typename = __typename;
            this.lodgingCardShoppingButton = lodgingCardShoppingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardShoppingButton getLodgingCardShoppingButton() {
            return this.lodgingCardShoppingButton;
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
            if (!(other instanceof OnShoppingButton)) {
                return false;
            }
            OnShoppingButton onShoppingButton = (OnShoppingButton) other;
            return Intrinsics.m123810e(this.__typename, onShoppingButton.__typename) && Intrinsics.m123810e(this.lodgingCardShoppingButton, onShoppingButton.lodgingCardShoppingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardShoppingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingButton(__typename=" + this.__typename + ", lodgingCardShoppingButton=" + this.lodgingCardShoppingButton + ")";
        }
    }

    /* compiled from: ShoppingBannerOverlayContentPlainFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv20/k0$c;", "", "", "__typename", "Lwr/qj;", "shoppingLinkFragment", "<init>", "(Ljava/lang/String;Lwr/qj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/qj;", "()Lwr/qj;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v20.k0$c, reason: from toString */
    public static final /* data */ class OnShoppingLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingLinkFragment shoppingLinkFragment;

        public OnShoppingLink(@NotNull String __typename, @NotNull ShoppingLinkFragment shoppingLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingLinkFragment, "shoppingLinkFragment");
            this.__typename = __typename;
            this.shoppingLinkFragment = shoppingLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingLinkFragment getShoppingLinkFragment() {
            return this.shoppingLinkFragment;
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
            if (!(other instanceof OnShoppingLink)) {
                return false;
            }
            OnShoppingLink onShoppingLink = (OnShoppingLink) other;
            return Intrinsics.m123810e(this.__typename, onShoppingLink.__typename) && Intrinsics.m123810e(this.shoppingLinkFragment, onShoppingLink.shoppingLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingLink(__typename=" + this.__typename + ", shoppingLinkFragment=" + this.shoppingLinkFragment + ")";
        }
    }

    public ShoppingBannerOverlayContentPlainFragment(List<ActionTrigger> list, @NotNull List<String> message, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.actionTriggers = list;
        this.message = message;
        this.title = str;
    }

    /* renamed from: a */
    public final List<ActionTrigger> m242270a() {
        return this.actionTriggers;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m242271b() {
        return this.message;
    }

    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingBannerOverlayContentPlainFragment)) {
            return false;
        }
        ShoppingBannerOverlayContentPlainFragment shoppingBannerOverlayContentPlainFragment = (ShoppingBannerOverlayContentPlainFragment) other;
        return Intrinsics.m123810e(this.actionTriggers, shoppingBannerOverlayContentPlainFragment.actionTriggers) && Intrinsics.m123810e(this.message, shoppingBannerOverlayContentPlainFragment.message) && Intrinsics.m123810e(this.title, shoppingBannerOverlayContentPlainFragment.title);
    }

    public int hashCode() {
        List<ActionTrigger> list = this.actionTriggers;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.message.hashCode()) * 31;
        String str = this.title;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingBannerOverlayContentPlainFragment(actionTriggers=" + this.actionTriggers + ", message=" + this.message + ", title=" + this.title + ")";
    }
}
