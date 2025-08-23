package gg;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsStandardMessagingCard;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.hs2;
import md0.j00;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDialogFragment;
import p755xw.FlightNaturalKey;
import p755xw.GroundTransfersNaturalKey;
import p755xw.MishopUIEmptyStateErrorElement;
import p755xw.MishopUIFullscreenDialog;
import p755xw.MishopUIInstallmentPlan;
import p755xw.MishopUINonFullscreenDialog;
import p755xw.MishopUIText;
import p755xw.PropertyNaturalKey;
import p813zj.Money;

/* compiled from: MishopUIPriceDetailViewFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u0016\u001f \u0019\u0014!\"#$%\u001d&\u0016'()*\u001b+,-.\u0017B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006/"}, m122960d2 = {"Lgg/a;", "Lma/m0;", "", "__typename", "Lgg/a$m;", "onMishopUIPriceDetailViewSuccess", "Lgg/a$l;", "onMishopUIPriceDetailViewFailure", "<init>", "(Ljava/lang/String;Lgg/a$m;Lgg/a$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lgg/a$m;", "b", "()Lgg/a$m;", PhoneLaunchActivity.TAG, "Lgg/a$l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgg/a$l;", "m", "l", "g", "q", "h", "r", "j", Defaults.ABLY_VERSION_PARAM, "i", "n", "o", "p", "u", "t", "k", "s", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gg.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class MishopUIPriceDetailViewFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnMishopUIPriceDetailViewFailure onMishopUIPriceDetailViewFailure;

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lgg/a$a;", "", "", "offerToken", "productToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$a, reason: from toString */
    public static final /* data */ class Activity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String productToken;

        public Activity(@NotNull String offerToken, @NotNull String productToken) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            Intrinsics.checkNotNullParameter(productToken, "productToken");
            this.offerToken = offerToken;
            this.productToken = productToken;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getProductToken() {
            return this.productToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Activity)) {
                return false;
            }
            Activity activity = (Activity) other;
            return Intrinsics.m123810e(this.offerToken, activity.offerToken) && Intrinsics.m123810e(this.productToken, activity.productToken);
        }

        public int hashCode() {
            return (this.offerToken.hashCode() * 31) + this.productToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "Activity(offerToken=" + this.offerToken + ", productToken=" + this.productToken + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b,\u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b\u001f\u0010+¨\u00060"}, m122960d2 = {"Lgg/a$b;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lgg/a$d;", "clickAnalytics", "Lgg/a$g;", "errorAnalytics", "Lgg/a$q;", "products", "", "Lmd0/hs2;", "responseOptions", TextNodeElement.JSON_PROPERTY_TEXT, "Lgg/a$v;", "totalPrice", "Lgg/a$c;", "checkoutOptions", "<init>", "(Ljava/lang/String;Lgg/a$d;Lgg/a$g;Lgg/a$q;Ljava/util/List;Ljava/lang/String;Lgg/a$v;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgg/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lgg/a$d;", "Lgg/a$g;", "d", "()Lgg/a$g;", "Lgg/a$q;", "e", "()Lgg/a$q;", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "g", "Lgg/a$v;", "h", "()Lgg/a$v;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$b, reason: from toString */
    public static final /* data */ class CheckoutButtonPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickAnalytics clickAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorAnalytics errorAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Products products;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<hs2> responseOptions;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final TotalPrice totalPrice;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<CheckoutOption> checkoutOptions;

        /* JADX WARN: Multi-variable type inference failed */
        public CheckoutButtonPrimer(@NotNull String accessibility, @NotNull ClickAnalytics clickAnalytics, @NotNull ErrorAnalytics errorAnalytics, @NotNull Products products, @NotNull List<? extends hs2> responseOptions, @NotNull String text, TotalPrice totalPrice, @NotNull List<CheckoutOption> checkoutOptions) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
            Intrinsics.checkNotNullParameter(errorAnalytics, "errorAnalytics");
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(responseOptions, "responseOptions");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
            this.accessibility = accessibility;
            this.clickAnalytics = clickAnalytics;
            this.errorAnalytics = errorAnalytics;
            this.products = products;
            this.responseOptions = responseOptions;
            this.text = text;
            this.totalPrice = totalPrice;
            this.checkoutOptions = checkoutOptions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b */
        public final List<CheckoutOption> m89062b() {
            return this.checkoutOptions;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ClickAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ErrorAnalytics getErrorAnalytics() {
            return this.errorAnalytics;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Products getProducts() {
            return this.products;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutButtonPrimer)) {
                return false;
            }
            CheckoutButtonPrimer checkoutButtonPrimer = (CheckoutButtonPrimer) other;
            return Intrinsics.m123810e(this.accessibility, checkoutButtonPrimer.accessibility) && Intrinsics.m123810e(this.clickAnalytics, checkoutButtonPrimer.clickAnalytics) && Intrinsics.m123810e(this.errorAnalytics, checkoutButtonPrimer.errorAnalytics) && Intrinsics.m123810e(this.products, checkoutButtonPrimer.products) && Intrinsics.m123810e(this.responseOptions, checkoutButtonPrimer.responseOptions) && Intrinsics.m123810e(this.text, checkoutButtonPrimer.text) && Intrinsics.m123810e(this.totalPrice, checkoutButtonPrimer.totalPrice) && Intrinsics.m123810e(this.checkoutOptions, checkoutButtonPrimer.checkoutOptions);
        }

        @NotNull
        /* renamed from: f */
        public final List<hs2> m89066f() {
            return this.responseOptions;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: h, reason: from getter */
        public final TotalPrice getTotalPrice() {
            return this.totalPrice;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.accessibility.hashCode() * 31) + this.clickAnalytics.hashCode()) * 31) + this.errorAnalytics.hashCode()) * 31) + this.products.hashCode()) * 31) + this.responseOptions.hashCode()) * 31) + this.text.hashCode()) * 31;
            TotalPrice totalPrice = this.totalPrice;
            return ((iHashCode + (totalPrice == null ? 0 : totalPrice.hashCode())) * 31) + this.checkoutOptions.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckoutButtonPrimer(accessibility=" + this.accessibility + ", clickAnalytics=" + this.clickAnalytics + ", errorAnalytics=" + this.errorAnalytics + ", products=" + this.products + ", responseOptions=" + this.responseOptions + ", text=" + this.text + ", totalPrice=" + this.totalPrice + ", checkoutOptions=" + this.checkoutOptions + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lgg/a$c;", "", "Lmd0/j00;", "type", "", "value", "<init>", "(Lmd0/j00;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/j00;", "()Lmd0/j00;", "b", "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$c, reason: from toString */
    public static final /* data */ class CheckoutOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final j00 type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public CheckoutOption(@NotNull j00 type, @NotNull String value) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            this.type = type;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final j00 getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutOption)) {
                return false;
            }
            CheckoutOption checkoutOption = (CheckoutOption) other;
            return this.type == checkoutOption.type && Intrinsics.m123810e(this.value, checkoutOption.value);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckoutOption(type=" + this.type + ", value=" + this.value + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$d, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$e;", "", "", "__typename", "Lxw/l0;", "mishopUIEmptyStateErrorElement", "<init>", "(Ljava/lang/String;Lxw/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l0;", "()Lxw/l0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$e, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIEmptyStateErrorElement mishopUIEmptyStateErrorElement;

        public Content(@NotNull String __typename, @NotNull MishopUIEmptyStateErrorElement mishopUIEmptyStateErrorElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIEmptyStateErrorElement, "mishopUIEmptyStateErrorElement");
            this.__typename = __typename;
            this.mishopUIEmptyStateErrorElement = mishopUIEmptyStateErrorElement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIEmptyStateErrorElement getMishopUIEmptyStateErrorElement() {
            return this.mishopUIEmptyStateErrorElement;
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
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.mishopUIEmptyStateErrorElement, content.mishopUIEmptyStateErrorElement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIEmptyStateErrorElement.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", mishopUIEmptyStateErrorElement=" + this.mishopUIEmptyStateErrorElement + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$f;", "", "", "__typename", "Lxw/h2;", "mishopUIText", "<init>", "(Ljava/lang/String;Lxw/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/h2;", "()Lxw/h2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$f, reason: from toString */
    public static final /* data */ class DisplayPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIText mishopUIText;

        public DisplayPrice(@NotNull String __typename, @NotNull MishopUIText mishopUIText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIText, "mishopUIText");
            this.__typename = __typename;
            this.mishopUIText = mishopUIText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIText getMishopUIText() {
            return this.mishopUIText;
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
            if (!(other instanceof DisplayPrice)) {
                return false;
            }
            DisplayPrice displayPrice = (DisplayPrice) other;
            return Intrinsics.m123810e(this.__typename, displayPrice.__typename) && Intrinsics.m123810e(this.mishopUIText, displayPrice.mishopUIText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIText.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayPrice(__typename=" + this.__typename + ", mishopUIText=" + this.mishopUIText + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$g;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$g, reason: from toString */
    public static final /* data */ class ErrorAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ErrorAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ErrorAnalytics)) {
                return false;
            }
            ErrorAnalytics errorAnalytics = (ErrorAnalytics) other;
            return Intrinsics.m123810e(this.__typename, errorAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, errorAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$h;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$h, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        public Flight(@NotNull String __typename, @NotNull FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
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
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.m123810e(this.__typename, flight.__typename) && Intrinsics.m123810e(this.flightNaturalKey, flight.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$i;", "", "", "__typename", "Llq/a5;", "flightsDialogFragment", "<init>", "(Ljava/lang/String;Llq/a5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/a5;", "()Llq/a5;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$i, reason: from toString */
    public static final /* data */ class FlightsAncillaryAlertDialogList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogFragment flightsDialogFragment;

        public FlightsAncillaryAlertDialogList(@NotNull String __typename, @NotNull FlightsDialogFragment flightsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDialogFragment, "flightsDialogFragment");
            this.__typename = __typename;
            this.flightsDialogFragment = flightsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDialogFragment getFlightsDialogFragment() {
            return this.flightsDialogFragment;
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
            if (!(other instanceof FlightsAncillaryAlertDialogList)) {
                return false;
            }
            FlightsAncillaryAlertDialogList flightsAncillaryAlertDialogList = (FlightsAncillaryAlertDialogList) other;
            return Intrinsics.m123810e(this.__typename, flightsAncillaryAlertDialogList.__typename) && Intrinsics.m123810e(this.flightsDialogFragment, flightsAncillaryAlertDialogList.flightsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillaryAlertDialogList(__typename=" + this.__typename + ", flightsDialogFragment=" + this.flightsDialogFragment + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$j;", "", "", "__typename", "Lxw/o;", "groundTransfersNaturalKey", "<init>", "(Ljava/lang/String;Lxw/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/o;", "()Lxw/o;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$j, reason: from toString */
    public static final /* data */ class GroundTransfer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final GroundTransfersNaturalKey groundTransfersNaturalKey;

        public GroundTransfer(@NotNull String __typename, @NotNull GroundTransfersNaturalKey groundTransfersNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(groundTransfersNaturalKey, "groundTransfersNaturalKey");
            this.__typename = __typename;
            this.groundTransfersNaturalKey = groundTransfersNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GroundTransfersNaturalKey getGroundTransfersNaturalKey() {
            return this.groundTransfersNaturalKey;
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
            if (!(other instanceof GroundTransfer)) {
                return false;
            }
            GroundTransfer groundTransfer = (GroundTransfer) other;
            return Intrinsics.m123810e(this.__typename, groundTransfer.__typename) && Intrinsics.m123810e(this.groundTransfersNaturalKey, groundTransfer.groundTransfersNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.groundTransfersNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "GroundTransfer(__typename=" + this.__typename + ", groundTransfersNaturalKey=" + this.groundTransfersNaturalKey + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$k;", "", "", "__typename", "Lxw/u1;", "mishopUIInstallmentPlan", "<init>", "(Ljava/lang/String;Lxw/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/u1;", "()Lxw/u1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$k, reason: from toString */
    public static final /* data */ class InstallmentPlan {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIInstallmentPlan mishopUIInstallmentPlan;

        public InstallmentPlan(@NotNull String __typename, @NotNull MishopUIInstallmentPlan mishopUIInstallmentPlan) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIInstallmentPlan, "mishopUIInstallmentPlan");
            this.__typename = __typename;
            this.mishopUIInstallmentPlan = mishopUIInstallmentPlan;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIInstallmentPlan getMishopUIInstallmentPlan() {
            return this.mishopUIInstallmentPlan;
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
            if (!(other instanceof InstallmentPlan)) {
                return false;
            }
            InstallmentPlan installmentPlan = (InstallmentPlan) other;
            return Intrinsics.m123810e(this.__typename, installmentPlan.__typename) && Intrinsics.m123810e(this.mishopUIInstallmentPlan, installmentPlan.mishopUIInstallmentPlan);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIInstallmentPlan.hashCode();
        }

        @NotNull
        public String toString() {
            return "InstallmentPlan(__typename=" + this.__typename + ", mishopUIInstallmentPlan=" + this.mishopUIInstallmentPlan + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lgg/a$l;", "", "Lgg/a$e;", "content", "<init>", "(Lgg/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgg/a$e;", "()Lgg/a$e;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$l, reason: from toString */
    public static final /* data */ class OnMishopUIPriceDetailViewFailure {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        public OnMishopUIPriceDetailViewFailure(@NotNull Content content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMishopUIPriceDetailViewFailure) && Intrinsics.m123810e(this.content, ((OnMishopUIPriceDetailViewFailure) other).content);
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIPriceDetailViewFailure(content=" + this.content + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001f\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'¨\u0006("}, m122960d2 = {"Lgg/a$m;", "", "Lgg/a$b;", "checkoutButtonPrimer", "", "Lgg/a$i;", "flightsAncillaryAlertDialogList", "Lgg/a$n;", "pricePresentationAndSummary", "Lgg/a$k;", "installmentPlan", "Lgg/a$s;", "reassuranceCard", "<init>", "(Lgg/a$b;Ljava/util/List;Lgg/a$n;Lgg/a$k;Lgg/a$s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgg/a$b;", "()Lgg/a$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgg/a$n;", "d", "()Lgg/a$n;", "Lgg/a$k;", "()Lgg/a$k;", "e", "Lgg/a$s;", "()Lgg/a$s;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$m, reason: from toString */
    public static final /* data */ class OnMishopUIPriceDetailViewSuccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CheckoutButtonPrimer checkoutButtonPrimer;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<FlightsAncillaryAlertDialogList> flightsAncillaryAlertDialogList;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PricePresentationAndSummary pricePresentationAndSummary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final InstallmentPlan installmentPlan;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ReassuranceCard reassuranceCard;

        public OnMishopUIPriceDetailViewSuccess(@NotNull CheckoutButtonPrimer checkoutButtonPrimer, List<FlightsAncillaryAlertDialogList> list, @NotNull PricePresentationAndSummary pricePresentationAndSummary, InstallmentPlan installmentPlan, ReassuranceCard reassuranceCard) {
            Intrinsics.checkNotNullParameter(checkoutButtonPrimer, "checkoutButtonPrimer");
            Intrinsics.checkNotNullParameter(pricePresentationAndSummary, "pricePresentationAndSummary");
            this.checkoutButtonPrimer = checkoutButtonPrimer;
            this.flightsAncillaryAlertDialogList = list;
            this.pricePresentationAndSummary = pricePresentationAndSummary;
            this.installmentPlan = installmentPlan;
            this.reassuranceCard = reassuranceCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CheckoutButtonPrimer getCheckoutButtonPrimer() {
            return this.checkoutButtonPrimer;
        }

        /* renamed from: b */
        public final List<FlightsAncillaryAlertDialogList> m89089b() {
            return this.flightsAncillaryAlertDialogList;
        }

        /* renamed from: c, reason: from getter */
        public final InstallmentPlan getInstallmentPlan() {
            return this.installmentPlan;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PricePresentationAndSummary getPricePresentationAndSummary() {
            return this.pricePresentationAndSummary;
        }

        /* renamed from: e, reason: from getter */
        public final ReassuranceCard getReassuranceCard() {
            return this.reassuranceCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIPriceDetailViewSuccess)) {
                return false;
            }
            OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess = (OnMishopUIPriceDetailViewSuccess) other;
            return Intrinsics.m123810e(this.checkoutButtonPrimer, onMishopUIPriceDetailViewSuccess.checkoutButtonPrimer) && Intrinsics.m123810e(this.flightsAncillaryAlertDialogList, onMishopUIPriceDetailViewSuccess.flightsAncillaryAlertDialogList) && Intrinsics.m123810e(this.pricePresentationAndSummary, onMishopUIPriceDetailViewSuccess.pricePresentationAndSummary) && Intrinsics.m123810e(this.installmentPlan, onMishopUIPriceDetailViewSuccess.installmentPlan) && Intrinsics.m123810e(this.reassuranceCard, onMishopUIPriceDetailViewSuccess.reassuranceCard);
        }

        public int hashCode() {
            int iHashCode = this.checkoutButtonPrimer.hashCode() * 31;
            List<FlightsAncillaryAlertDialogList> list = this.flightsAncillaryAlertDialogList;
            int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.pricePresentationAndSummary.hashCode()) * 31;
            InstallmentPlan installmentPlan = this.installmentPlan;
            int iHashCode3 = (iHashCode2 + (installmentPlan == null ? 0 : installmentPlan.hashCode())) * 31;
            ReassuranceCard reassuranceCard = this.reassuranceCard;
            return iHashCode3 + (reassuranceCard != null ? reassuranceCard.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnMishopUIPriceDetailViewSuccess(checkoutButtonPrimer=" + this.checkoutButtonPrimer + ", flightsAncillaryAlertDialogList=" + this.flightsAncillaryAlertDialogList + ", pricePresentationAndSummary=" + this.pricePresentationAndSummary + ", installmentPlan=" + this.installmentPlan + ", reassuranceCard=" + this.reassuranceCard + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lgg/a$n;", "", "Lgg/a$o;", "pricePresentationDialog", "Lgg/a$p;", "priceSummary", "<init>", "(Lgg/a$o;Lgg/a$p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgg/a$o;", "()Lgg/a$o;", "b", "Lgg/a$p;", "()Lgg/a$p;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$n, reason: from toString */
    public static final /* data */ class PricePresentationAndSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PricePresentationDialog pricePresentationDialog;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceSummary priceSummary;

        public PricePresentationAndSummary(@NotNull PricePresentationDialog pricePresentationDialog, @NotNull PriceSummary priceSummary) {
            Intrinsics.checkNotNullParameter(pricePresentationDialog, "pricePresentationDialog");
            Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
            this.pricePresentationDialog = pricePresentationDialog;
            this.priceSummary = priceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PricePresentationDialog getPricePresentationDialog() {
            return this.pricePresentationDialog;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PriceSummary getPriceSummary() {
            return this.priceSummary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PricePresentationAndSummary)) {
                return false;
            }
            PricePresentationAndSummary pricePresentationAndSummary = (PricePresentationAndSummary) other;
            return Intrinsics.m123810e(this.pricePresentationDialog, pricePresentationAndSummary.pricePresentationDialog) && Intrinsics.m123810e(this.priceSummary, pricePresentationAndSummary.priceSummary);
        }

        public int hashCode() {
            return (this.pricePresentationDialog.hashCode() * 31) + this.priceSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePresentationAndSummary(pricePresentationDialog=" + this.pricePresentationDialog + ", priceSummary=" + this.priceSummary + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$o;", "", "", "__typename", "Lxw/y0;", "mishopUIFullscreenDialog", "<init>", "(Ljava/lang/String;Lxw/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y0;", "()Lxw/y0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$o, reason: from toString */
    public static final /* data */ class PricePresentationDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIFullscreenDialog mishopUIFullscreenDialog;

        public PricePresentationDialog(@NotNull String __typename, @NotNull MishopUIFullscreenDialog mishopUIFullscreenDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIFullscreenDialog, "mishopUIFullscreenDialog");
            this.__typename = __typename;
            this.mishopUIFullscreenDialog = mishopUIFullscreenDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIFullscreenDialog getMishopUIFullscreenDialog() {
            return this.mishopUIFullscreenDialog;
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
            if (!(other instanceof PricePresentationDialog)) {
                return false;
            }
            PricePresentationDialog pricePresentationDialog = (PricePresentationDialog) other;
            return Intrinsics.m123810e(this.__typename, pricePresentationDialog.__typename) && Intrinsics.m123810e(this.mishopUIFullscreenDialog, pricePresentationDialog.mishopUIFullscreenDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIFullscreenDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePresentationDialog(__typename=" + this.__typename + ", mishopUIFullscreenDialog=" + this.mishopUIFullscreenDialog + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, m122960d2 = {"Lgg/a$p;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lgg/a$f;", "displayPrice", "Lgg/a$u;", "title", "Lgg/a$t;", "strikeThroughPriceDialog", "<init>", "(Ljava/lang/String;Lgg/a$f;Lgg/a$u;Lgg/a$t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgg/a$f;", "()Lgg/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgg/a$u;", "d", "()Lgg/a$u;", "Lgg/a$t;", "()Lgg/a$t;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$p, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DisplayPrice displayPrice;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Title title;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final StrikeThroughPriceDialog strikeThroughPriceDialog;

        public PriceSummary(String str, @NotNull DisplayPrice displayPrice, @NotNull Title title, StrikeThroughPriceDialog strikeThroughPriceDialog) {
            Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
            Intrinsics.checkNotNullParameter(title, "title");
            this.accessibility = str;
            this.displayPrice = displayPrice;
            this.title = title;
            this.strikeThroughPriceDialog = strikeThroughPriceDialog;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DisplayPrice getDisplayPrice() {
            return this.displayPrice;
        }

        /* renamed from: c, reason: from getter */
        public final StrikeThroughPriceDialog getStrikeThroughPriceDialog() {
            return this.strikeThroughPriceDialog;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.accessibility, priceSummary.accessibility) && Intrinsics.m123810e(this.displayPrice, priceSummary.displayPrice) && Intrinsics.m123810e(this.title, priceSummary.title) && Intrinsics.m123810e(this.strikeThroughPriceDialog, priceSummary.strikeThroughPriceDialog);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.displayPrice.hashCode()) * 31) + this.title.hashCode()) * 31;
            StrikeThroughPriceDialog strikeThroughPriceDialog = this.strikeThroughPriceDialog;
            return iHashCode + (strikeThroughPriceDialog != null ? strikeThroughPriceDialog.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PriceSummary(accessibility=" + this.accessibility + ", displayPrice=" + this.displayPrice + ", title=" + this.title + ", strikeThroughPriceDialog=" + this.strikeThroughPriceDialog + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lgg/a$q;", "", "", "Lgg/a$h;", "flights", "Lgg/a$r;", "properties", "Lgg/a$j;", "groundTransfers", "Lgg/a$a;", "activities", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$q, reason: from toString */
    public static final /* data */ class Products {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Flight> flights;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Property> properties;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<GroundTransfer> groundTransfers;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<Activity> activities;

        public Products(List<Flight> list, List<Property> list2, List<GroundTransfer> list3, List<Activity> list4) {
            this.flights = list;
            this.properties = list2;
            this.groundTransfers = list3;
            this.activities = list4;
        }

        /* renamed from: a */
        public final List<Activity> m89101a() {
            return this.activities;
        }

        /* renamed from: b */
        public final List<Flight> m89102b() {
            return this.flights;
        }

        /* renamed from: c */
        public final List<GroundTransfer> m89103c() {
            return this.groundTransfers;
        }

        /* renamed from: d */
        public final List<Property> m89104d() {
            return this.properties;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Products)) {
                return false;
            }
            Products products = (Products) other;
            return Intrinsics.m123810e(this.flights, products.flights) && Intrinsics.m123810e(this.properties, products.properties) && Intrinsics.m123810e(this.groundTransfers, products.groundTransfers) && Intrinsics.m123810e(this.activities, products.activities);
        }

        public int hashCode() {
            List<Flight> list = this.flights;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Property> list2 = this.properties;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<GroundTransfer> list3 = this.groundTransfers;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<Activity> list4 = this.activities;
            return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Products(flights=" + this.flights + ", properties=" + this.properties + ", groundTransfers=" + this.groundTransfers + ", activities=" + this.activities + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$r;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y2;", "()Lxw/y2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$r, reason: from toString */
    public static final /* data */ class Property {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyNaturalKey propertyNaturalKey;

        public Property(@NotNull String __typename, @NotNull PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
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
            if (!(other instanceof Property)) {
                return false;
            }
            Property property = (Property) other;
            return Intrinsics.m123810e(this.__typename, property.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, property.propertyNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$s;", "", "", "__typename", "Lge/b8;", "egdsStandardMessagingCard", "<init>", "(Ljava/lang/String;Lge/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b8;", "()Lge/b8;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$s, reason: from toString */
    public static final /* data */ class ReassuranceCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardMessagingCard egdsStandardMessagingCard;

        public ReassuranceCard(@NotNull String __typename, @NotNull EgdsStandardMessagingCard egdsStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardMessagingCard, "egdsStandardMessagingCard");
            this.__typename = __typename;
            this.egdsStandardMessagingCard = egdsStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardMessagingCard getEgdsStandardMessagingCard() {
            return this.egdsStandardMessagingCard;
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
            if (!(other instanceof ReassuranceCard)) {
                return false;
            }
            ReassuranceCard reassuranceCard = (ReassuranceCard) other;
            return Intrinsics.m123810e(this.__typename, reassuranceCard.__typename) && Intrinsics.m123810e(this.egdsStandardMessagingCard, reassuranceCard.egdsStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReassuranceCard(__typename=" + this.__typename + ", egdsStandardMessagingCard=" + this.egdsStandardMessagingCard + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$t;", "", "", "__typename", "Lxw/w1;", "mishopUINonFullscreenDialog", "<init>", "(Ljava/lang/String;Lxw/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/w1;", "()Lxw/w1;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$t, reason: from toString */
    public static final /* data */ class StrikeThroughPriceDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUINonFullscreenDialog mishopUINonFullscreenDialog;

        public StrikeThroughPriceDialog(@NotNull String __typename, @NotNull MishopUINonFullscreenDialog mishopUINonFullscreenDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUINonFullscreenDialog, "mishopUINonFullscreenDialog");
            this.__typename = __typename;
            this.mishopUINonFullscreenDialog = mishopUINonFullscreenDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUINonFullscreenDialog getMishopUINonFullscreenDialog() {
            return this.mishopUINonFullscreenDialog;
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
            if (!(other instanceof StrikeThroughPriceDialog)) {
                return false;
            }
            StrikeThroughPriceDialog strikeThroughPriceDialog = (StrikeThroughPriceDialog) other;
            return Intrinsics.m123810e(this.__typename, strikeThroughPriceDialog.__typename) && Intrinsics.m123810e(this.mishopUINonFullscreenDialog, strikeThroughPriceDialog.mishopUINonFullscreenDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUINonFullscreenDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrikeThroughPriceDialog(__typename=" + this.__typename + ", mishopUINonFullscreenDialog=" + this.mishopUINonFullscreenDialog + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$u;", "", "", "__typename", "Lxw/h2;", "mishopUIText", "<init>", "(Ljava/lang/String;Lxw/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/h2;", "()Lxw/h2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$u, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIText mishopUIText;

        public Title(@NotNull String __typename, @NotNull MishopUIText mishopUIText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIText, "mishopUIText");
            this.__typename = __typename;
            this.mishopUIText = mishopUIText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIText getMishopUIText() {
            return this.mishopUIText;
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
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.mishopUIText, title.mishopUIText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", mishopUIText=" + this.mishopUIText + ")";
        }
    }

    /* compiled from: MishopUIPriceDetailViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/a$v;", "", "", "__typename", "Lzj/m3;", "money", "<init>", "(Ljava/lang/String;Lzj/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/m3;", "()Lzj/m3;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.a$v, reason: from toString */
    public static final /* data */ class TotalPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Money money;

        public TotalPrice(@NotNull String __typename, @NotNull Money money) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(money, "money");
            this.__typename = __typename;
            this.money = money;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Money getMoney() {
            return this.money;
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
            if (!(other instanceof TotalPrice)) {
                return false;
            }
            TotalPrice totalPrice = (TotalPrice) other;
            return Intrinsics.m123810e(this.__typename, totalPrice.__typename) && Intrinsics.m123810e(this.money, totalPrice.money);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.money.hashCode();
        }

        @NotNull
        public String toString() {
            return "TotalPrice(__typename=" + this.__typename + ", money=" + this.money + ")";
        }
    }

    public MishopUIPriceDetailViewFragment(@NotNull String __typename, OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess, OnMishopUIPriceDetailViewFailure onMishopUIPriceDetailViewFailure) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onMishopUIPriceDetailViewSuccess = onMishopUIPriceDetailViewSuccess;
        this.onMishopUIPriceDetailViewFailure = onMishopUIPriceDetailViewFailure;
    }

    /* renamed from: a, reason: from getter */
    public final OnMishopUIPriceDetailViewFailure getOnMishopUIPriceDetailViewFailure() {
        return this.onMishopUIPriceDetailViewFailure;
    }

    /* renamed from: b, reason: from getter */
    public final OnMishopUIPriceDetailViewSuccess getOnMishopUIPriceDetailViewSuccess() {
        return this.onMishopUIPriceDetailViewSuccess;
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
        if (!(other instanceof MishopUIPriceDetailViewFragment)) {
            return false;
        }
        MishopUIPriceDetailViewFragment mishopUIPriceDetailViewFragment = (MishopUIPriceDetailViewFragment) other;
        return Intrinsics.m123810e(this.__typename, mishopUIPriceDetailViewFragment.__typename) && Intrinsics.m123810e(this.onMishopUIPriceDetailViewSuccess, mishopUIPriceDetailViewFragment.onMishopUIPriceDetailViewSuccess) && Intrinsics.m123810e(this.onMishopUIPriceDetailViewFailure, mishopUIPriceDetailViewFragment.onMishopUIPriceDetailViewFailure);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess = this.onMishopUIPriceDetailViewSuccess;
        int iHashCode2 = (iHashCode + (onMishopUIPriceDetailViewSuccess == null ? 0 : onMishopUIPriceDetailViewSuccess.hashCode())) * 31;
        OnMishopUIPriceDetailViewFailure onMishopUIPriceDetailViewFailure = this.onMishopUIPriceDetailViewFailure;
        return iHashCode2 + (onMishopUIPriceDetailViewFailure != null ? onMishopUIPriceDetailViewFailure.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MishopUIPriceDetailViewFragment(__typename=" + this.__typename + ", onMishopUIPriceDetailViewSuccess=" + this.onMishopUIPriceDetailViewSuccess + ", onMishopUIPriceDetailViewFailure=" + this.onMishopUIPriceDetailViewFailure + ")";
    }
}
