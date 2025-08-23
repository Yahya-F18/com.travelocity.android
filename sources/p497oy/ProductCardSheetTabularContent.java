package p497oy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cf3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCardSheetTabularContent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u001b\u001f\u0018\u0015B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Loy/nb;", "Lma/m0;", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Loy/nb$a;", "cardSheetTabularBody", "Loy/nb$b;", "footer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Loy/nb$a;Loy/nb$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Loy/nb$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Loy/nb$a;", "g", "Loy/nb$b;", "b", "()Loy/nb$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.nb, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ProductCardSheetTabularContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CardSheetTabularBody cardSheetTabularBody;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Footer footer;

    /* compiled from: ProductCardSheetTabularContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/nb$a;", "", "", "__typename", "Loy/nb$c;", "onShoppingTabs", "<init>", "(Ljava/lang/String;Loy/nb$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/nb$c;", "()Loy/nb$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.nb$a, reason: from toString */
    public static final /* data */ class CardSheetTabularBody {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnShoppingTabs onShoppingTabs;

        public CardSheetTabularBody(@NotNull String __typename, @NotNull OnShoppingTabs onShoppingTabs) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onShoppingTabs, "onShoppingTabs");
            this.__typename = __typename;
            this.onShoppingTabs = onShoppingTabs;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnShoppingTabs getOnShoppingTabs() {
            return this.onShoppingTabs;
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
            if (!(other instanceof CardSheetTabularBody)) {
                return false;
            }
            CardSheetTabularBody cardSheetTabularBody = (CardSheetTabularBody) other;
            return Intrinsics.m123810e(this.__typename, cardSheetTabularBody.__typename) && Intrinsics.m123810e(this.onShoppingTabs, cardSheetTabularBody.onShoppingTabs);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onShoppingTabs.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardSheetTabularBody(__typename=" + this.__typename + ", onShoppingTabs=" + this.onShoppingTabs + ")";
        }
    }

    /* compiled from: ProductCardSheetTabularContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/nb$b;", "", "", "__typename", "Loy/ue;", "shoppingProductCardSheetPriceAndButtonFooter", "<init>", "(Ljava/lang/String;Loy/ue;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ue;", "()Loy/ue;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.nb$b, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductCardSheetPriceAndButtonFooter shoppingProductCardSheetPriceAndButtonFooter;

        public Footer(@NotNull String __typename, @NotNull ShoppingProductCardSheetPriceAndButtonFooter shoppingProductCardSheetPriceAndButtonFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductCardSheetPriceAndButtonFooter, "shoppingProductCardSheetPriceAndButtonFooter");
            this.__typename = __typename;
            this.shoppingProductCardSheetPriceAndButtonFooter = shoppingProductCardSheetPriceAndButtonFooter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductCardSheetPriceAndButtonFooter getShoppingProductCardSheetPriceAndButtonFooter() {
            return this.shoppingProductCardSheetPriceAndButtonFooter;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.shoppingProductCardSheetPriceAndButtonFooter, footer.shoppingProductCardSheetPriceAndButtonFooter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductCardSheetPriceAndButtonFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", shoppingProductCardSheetPriceAndButtonFooter=" + this.shoppingProductCardSheetPriceAndButtonFooter + ")";
        }
    }

    /* compiled from: ProductCardSheetTabularContent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Loy/nb$c;", "", "Lmd0/cf3;", "navType", "", "selectedTabId", "", "Loy/nb$d;", "tabs", "<init>", "(Lmd0/cf3;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/cf3;", "()Lmd0/cf3;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.nb$c, reason: from toString */
    public static final /* data */ class OnShoppingTabs {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final cf3 navType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String selectedTabId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Tab> tabs;

        public OnShoppingTabs(cf3 cf3Var, String str, List<Tab> list) {
            this.navType = cf3Var;
            this.selectedTabId = str;
            this.tabs = list;
        }

        /* renamed from: a, reason: from getter */
        public final cf3 getNavType() {
            return this.navType;
        }

        /* renamed from: b, reason: from getter */
        public final String getSelectedTabId() {
            return this.selectedTabId;
        }

        /* renamed from: c */
        public final List<Tab> m183838c() {
            return this.tabs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingTabs)) {
                return false;
            }
            OnShoppingTabs onShoppingTabs = (OnShoppingTabs) other;
            return this.navType == onShoppingTabs.navType && Intrinsics.m123810e(this.selectedTabId, onShoppingTabs.selectedTabId) && Intrinsics.m123810e(this.tabs, onShoppingTabs.tabs);
        }

        public int hashCode() {
            cf3 cf3Var = this.navType;
            int iHashCode = (cf3Var == null ? 0 : cf3Var.hashCode()) * 31;
            String str = this.selectedTabId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<Tab> list = this.tabs;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnShoppingTabs(navType=" + this.navType + ", selectedTabId=" + this.selectedTabId + ", tabs=" + this.tabs + ")";
        }
    }

    /* compiled from: ProductCardSheetTabularContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/nb$d;", "", "", "__typename", "Loy/kf;", "shoppingTab", "<init>", "(Ljava/lang/String;Loy/kf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/kf;", "()Loy/kf;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.nb$d, reason: from toString */
    public static final /* data */ class Tab {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingTab shoppingTab;

        public Tab(@NotNull String __typename, @NotNull ShoppingTab shoppingTab) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingTab, "shoppingTab");
            this.__typename = __typename;
            this.shoppingTab = shoppingTab;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingTab getShoppingTab() {
            return this.shoppingTab;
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
            if (!(other instanceof Tab)) {
                return false;
            }
            Tab tab = (Tab) other;
            return Intrinsics.m123810e(this.__typename, tab.__typename) && Intrinsics.m123810e(this.shoppingTab, tab.shoppingTab);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingTab.hashCode();
        }

        @NotNull
        public String toString() {
            return "Tab(__typename=" + this.__typename + ", shoppingTab=" + this.shoppingTab + ")";
        }
    }

    public ProductCardSheetTabularContent(String str, String str2, @NotNull CardSheetTabularBody cardSheetTabularBody, Footer footer) {
        Intrinsics.checkNotNullParameter(cardSheetTabularBody, "cardSheetTabularBody");
        this.title = str;
        this.subtitle = str2;
        this.cardSheetTabularBody = cardSheetTabularBody;
        this.footer = footer;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CardSheetTabularBody getCardSheetTabularBody() {
        return this.cardSheetTabularBody;
    }

    /* renamed from: b, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductCardSheetTabularContent)) {
            return false;
        }
        ProductCardSheetTabularContent productCardSheetTabularContent = (ProductCardSheetTabularContent) other;
        return Intrinsics.m123810e(this.title, productCardSheetTabularContent.title) && Intrinsics.m123810e(this.subtitle, productCardSheetTabularContent.subtitle) && Intrinsics.m123810e(this.cardSheetTabularBody, productCardSheetTabularContent.cardSheetTabularBody) && Intrinsics.m123810e(this.footer, productCardSheetTabularContent.footer);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.cardSheetTabularBody.hashCode()) * 31;
        Footer footer = this.footer;
        return iHashCode2 + (footer != null ? footer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductCardSheetTabularContent(title=" + this.title + ", subtitle=" + this.subtitle + ", cardSheetTabularBody=" + this.cardSheetTabularBody + ", footer=" + this.footer + ")";
    }
}
