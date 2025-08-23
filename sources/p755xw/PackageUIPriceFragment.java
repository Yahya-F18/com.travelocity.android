package p755xw;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageUIPriceFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0017\u001b\u0015\u001fB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, m122960d2 = {"Lxw/q2;", "Lma/m0;", "Lxw/q2$c;", "priceDisplay", "", "Lxw/q2$b;", "messageItems", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Lxw/q2$c;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lxw/q2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxw/q2$c;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xw.q2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PackageUIPriceFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceDisplay priceDisplay;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<MessageItem> messageItems;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* compiled from: PackageUIPriceFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/q2$a;", "", "", "__typename", "Lxw/l2;", "packageUIDisclaimerDialog", "<init>", "(Ljava/lang/String;Lxw/l2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l2;", "()Lxw/l2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.q2$a, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageUIDisclaimerDialog packageUIDisclaimerDialog;

        public Disclaimer(@NotNull String __typename, @NotNull PackageUIDisclaimerDialog packageUIDisclaimerDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageUIDisclaimerDialog, "packageUIDisclaimerDialog");
            this.__typename = __typename;
            this.packageUIDisclaimerDialog = packageUIDisclaimerDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageUIDisclaimerDialog getPackageUIDisclaimerDialog() {
            return this.packageUIDisclaimerDialog;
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
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.__typename, disclaimer.__typename) && Intrinsics.m123810e(this.packageUIDisclaimerDialog, disclaimer.packageUIDisclaimerDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageUIDisclaimerDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(__typename=" + this.__typename + ", packageUIDisclaimerDialog=" + this.packageUIDisclaimerDialog + ")";
        }
    }

    /* compiled from: PackageUIPriceFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lxw/q2$b;", "", "", "__typename", "Lge/p6;", "egdsPlainText", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/p6;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge/p6;", "()Lge/p6;", "Lge/c9;", "()Lge/c9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.q2$b, reason: from toString */
    public static final /* data */ class MessageItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsPlainText egdsPlainText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        public MessageItem(@NotNull String __typename, EgdsPlainText egdsPlainText, EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsPlainText = egdsPlainText;
            this.egdsStylizedText = egdsStylizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof MessageItem)) {
                return false;
            }
            MessageItem messageItem = (MessageItem) other;
            return Intrinsics.m123810e(this.__typename, messageItem.__typename) && Intrinsics.m123810e(this.egdsPlainText, messageItem.egdsPlainText) && Intrinsics.m123810e(this.egdsStylizedText, messageItem.egdsStylizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsPlainText egdsPlainText = this.egdsPlainText;
            int iHashCode2 = (iHashCode + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            return iHashCode2 + (egdsStylizedText != null ? egdsStylizedText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MessageItem(__typename=" + this.__typename + ", egdsPlainText=" + this.egdsPlainText + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: PackageUIPriceFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/q2$c;", "", "", AppsFlyerConstants.PRICE, "Lxw/q2$d;", "strikethroughPrice", "<init>", "(Ljava/lang/String;Lxw/q2$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/q2$d;", "()Lxw/q2$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.q2$c, reason: from toString */
    public static final /* data */ class PriceDisplay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final StrikethroughPrice strikethroughPrice;

        public PriceDisplay(@NotNull String price, StrikethroughPrice strikethroughPrice) {
            Intrinsics.checkNotNullParameter(price, "price");
            this.price = price;
            this.strikethroughPrice = strikethroughPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        /* renamed from: b, reason: from getter */
        public final StrikethroughPrice getStrikethroughPrice() {
            return this.strikethroughPrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceDisplay)) {
                return false;
            }
            PriceDisplay priceDisplay = (PriceDisplay) other;
            return Intrinsics.m123810e(this.price, priceDisplay.price) && Intrinsics.m123810e(this.strikethroughPrice, priceDisplay.strikethroughPrice);
        }

        public int hashCode() {
            int iHashCode = this.price.hashCode() * 31;
            StrikethroughPrice strikethroughPrice = this.strikethroughPrice;
            return iHashCode + (strikethroughPrice == null ? 0 : strikethroughPrice.hashCode());
        }

        @NotNull
        public String toString() {
            return "PriceDisplay(price=" + this.price + ", strikethroughPrice=" + this.strikethroughPrice + ")";
        }
    }

    /* compiled from: PackageUIPriceFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/q2$d;", "", "", AppsFlyerConstants.PRICE, "Lxw/q2$a;", "disclaimer", "<init>", "(Ljava/lang/String;Lxw/q2$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/q2$a;", "()Lxw/q2$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.q2$d, reason: from toString */
    public static final /* data */ class StrikethroughPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Disclaimer disclaimer;

        public StrikethroughPrice(@NotNull String price, @NotNull Disclaimer disclaimer) {
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
            this.price = price;
            this.disclaimer = disclaimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Disclaimer getDisclaimer() {
            return this.disclaimer;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StrikethroughPrice)) {
                return false;
            }
            StrikethroughPrice strikethroughPrice = (StrikethroughPrice) other;
            return Intrinsics.m123810e(this.price, strikethroughPrice.price) && Intrinsics.m123810e(this.disclaimer, strikethroughPrice.disclaimer);
        }

        public int hashCode() {
            return (this.price.hashCode() * 31) + this.disclaimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrikethroughPrice(price=" + this.price + ", disclaimer=" + this.disclaimer + ")";
        }
    }

    public PackageUIPriceFragment(@NotNull PriceDisplay priceDisplay, @NotNull List<MessageItem> messageItems, @NotNull String accessibility) {
        Intrinsics.checkNotNullParameter(priceDisplay, "priceDisplay");
        Intrinsics.checkNotNullParameter(messageItems, "messageItems");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        this.priceDisplay = priceDisplay;
        this.messageItems = messageItems;
        this.accessibility = accessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<MessageItem> m264996b() {
        return this.messageItems;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PriceDisplay getPriceDisplay() {
        return this.priceDisplay;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageUIPriceFragment)) {
            return false;
        }
        PackageUIPriceFragment packageUIPriceFragment = (PackageUIPriceFragment) other;
        return Intrinsics.m123810e(this.priceDisplay, packageUIPriceFragment.priceDisplay) && Intrinsics.m123810e(this.messageItems, packageUIPriceFragment.messageItems) && Intrinsics.m123810e(this.accessibility, packageUIPriceFragment.accessibility);
    }

    public int hashCode() {
        return (((this.priceDisplay.hashCode() * 31) + this.messageItems.hashCode()) * 31) + this.accessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackageUIPriceFragment(priceDisplay=" + this.priceDisplay + ", messageItems=" + this.messageItems + ", accessibility=" + this.accessibility + ")";
    }
}
