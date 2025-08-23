package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsBadge;
import ge.EgdsInlineLink;
import ge.EgdsSpannableText;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationBenefitCardInfo.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001:\b$,&\"(37>B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b&\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\"\u0010.R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b,\u0010;R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"Lre/sj;", "Lma/m0;", "Lre/sj$f;", "cardImage", "Lre/sj$g;", "heading", "Lre/sj$e;", "cardFeeLink", "Lre/sj$d;", "benefitDetails", "", "Lre/sj$h;", OTUXParamsKeys.OT_UX_LINKS, "Lre/sj$b;", "applyButton", "Lre/sj$a;", "anniversaryBonus", "Lmd0/pa0;", "cardType", "Lre/sj$c;", "badge", "<init>", "(Lre/sj$f;Lre/sj$g;Lre/sj$e;Lre/sj$d;Ljava/util/List;Lre/sj$b;Lre/sj$a;Lmd0/pa0;Lre/sj$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/sj$f;", PhoneLaunchActivity.TAG, "()Lre/sj$f;", "e", "Lre/sj$g;", "h", "()Lre/sj$g;", "Lre/sj$e;", "()Lre/sj$e;", "g", "Lre/sj$d;", "()Lre/sj$d;", "Ljava/util/List;", "i", "()Ljava/util/List;", "Lre/sj$b;", "b", "()Lre/sj$b;", "j", "Lre/sj$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/sj$a;", "k", "Lmd0/pa0;", "()Lmd0/pa0;", "l", "Lre/sj$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/sj$c;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.sj, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardApplicationBenefitCardInfo implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CardImage cardImage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CardFeeLink cardFeeLink;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final BenefitDetails benefitDetails;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Link> links;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ApplyButton applyButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final AnniversaryBonus anniversaryBonus;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final md0.pa0 cardType;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* compiled from: CreditCardApplicationBenefitCardInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/sj$a;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.sj$a, reason: from toString */
    public static final /* data */ class AnniversaryBonus {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public AnniversaryBonus(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof AnniversaryBonus)) {
                return false;
            }
            AnniversaryBonus anniversaryBonus = (AnniversaryBonus) other;
            return Intrinsics.m123810e(this.__typename, anniversaryBonus.__typename) && Intrinsics.m123810e(this.egdsSpannableText, anniversaryBonus.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnniversaryBonus(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitCardInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/sj$b;", "", "", "__typename", "Lre/l;", "applyButton", "<init>", "(Ljava/lang/String;Lre/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/l;", "()Lre/l;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.sj$b, reason: from toString */
    public static final /* data */ class ApplyButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final re.ApplyButton applyButton;

        public ApplyButton(@NotNull String __typename, @NotNull re.ApplyButton applyButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(applyButton, "applyButton");
            this.__typename = __typename;
            this.applyButton = applyButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final re.ApplyButton getApplyButton() {
            return this.applyButton;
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
            if (!(other instanceof ApplyButton)) {
                return false;
            }
            ApplyButton applyButton = (ApplyButton) other;
            return Intrinsics.m123810e(this.__typename, applyButton.__typename) && Intrinsics.m123810e(this.applyButton, applyButton.applyButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.applyButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplyButton(__typename=" + this.__typename + ", applyButton=" + this.applyButton + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitCardInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/sj$c;", "", "", "__typename", "Lge/s;", "egdsBadge", "<init>", "(Ljava/lang/String;Lge/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s;", "()Lge/s;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.sj$c, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBadge egdsBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsBadge egdsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBadge, "egdsBadge");
            this.__typename = __typename;
            this.egdsBadge = egdsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBadge getEgdsBadge() {
            return this.egdsBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsBadge, badge.egdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsBadge=" + this.egdsBadge + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitCardInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/sj$d;", "", "", "__typename", "Lre/ck;", "creditCardApplicationBenefitDetail", "<init>", "(Ljava/lang/String;Lre/ck;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ck;", "()Lre/ck;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.sj$d, reason: from toString */
    public static final /* data */ class BenefitDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationBenefitDetail creditCardApplicationBenefitDetail;

        public BenefitDetails(@NotNull String __typename, @NotNull CreditCardApplicationBenefitDetail creditCardApplicationBenefitDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationBenefitDetail, "creditCardApplicationBenefitDetail");
            this.__typename = __typename;
            this.creditCardApplicationBenefitDetail = creditCardApplicationBenefitDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationBenefitDetail getCreditCardApplicationBenefitDetail() {
            return this.creditCardApplicationBenefitDetail;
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
            if (!(other instanceof BenefitDetails)) {
                return false;
            }
            BenefitDetails benefitDetails = (BenefitDetails) other;
            return Intrinsics.m123810e(this.__typename, benefitDetails.__typename) && Intrinsics.m123810e(this.creditCardApplicationBenefitDetail, benefitDetails.creditCardApplicationBenefitDetail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationBenefitDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "BenefitDetails(__typename=" + this.__typename + ", creditCardApplicationBenefitDetail=" + this.creditCardApplicationBenefitDetail + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitCardInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/sj$e;", "", "", "__typename", "Lge/y4;", "egdsInlineLink", "<init>", "(Ljava/lang/String;Lge/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y4;", "()Lge/y4;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.sj$e, reason: from toString */
    public static final /* data */ class CardFeeLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInlineLink egdsInlineLink;

        public CardFeeLink(@NotNull String __typename, @NotNull EgdsInlineLink egdsInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInlineLink, "egdsInlineLink");
            this.__typename = __typename;
            this.egdsInlineLink = egdsInlineLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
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
            if (!(other instanceof CardFeeLink)) {
                return false;
            }
            CardFeeLink cardFeeLink = (CardFeeLink) other;
            return Intrinsics.m123810e(this.__typename, cardFeeLink.__typename) && Intrinsics.m123810e(this.egdsInlineLink, cardFeeLink.egdsInlineLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInlineLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardFeeLink(__typename=" + this.__typename + ", egdsInlineLink=" + this.egdsInlineLink + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitCardInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/sj$f;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.sj$f, reason: from toString */
    public static final /* data */ class CardImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public CardImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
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
            if (!(other instanceof CardImage)) {
                return false;
            }
            CardImage cardImage = (CardImage) other;
            return Intrinsics.m123810e(this.__typename, cardImage.__typename) && Intrinsics.m123810e(this.image, cardImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitCardInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/sj$g;", "", "", "__typename", "Lre/np;", "creditCardPlainText", "<init>", "(Ljava/lang/String;Lre/np;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/np;", "()Lre/np;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.sj$g, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardPlainText creditCardPlainText;

        public Heading(@NotNull String __typename, @NotNull CreditCardPlainText creditCardPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardPlainText, "creditCardPlainText");
            this.__typename = __typename;
            this.creditCardPlainText = creditCardPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardPlainText getCreditCardPlainText() {
            return this.creditCardPlainText;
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
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.creditCardPlainText, heading.creditCardPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", creditCardPlainText=" + this.creditCardPlainText + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitCardInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/sj$h;", "", "", "__typename", "Lge/y4;", "egdsInlineLink", "<init>", "(Ljava/lang/String;Lge/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y4;", "()Lge/y4;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.sj$h, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInlineLink egdsInlineLink;

        public Link(@NotNull String __typename, @NotNull EgdsInlineLink egdsInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInlineLink, "egdsInlineLink");
            this.__typename = __typename;
            this.egdsInlineLink = egdsInlineLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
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
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.__typename, link.__typename) && Intrinsics.m123810e(this.egdsInlineLink, link.egdsInlineLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInlineLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(__typename=" + this.__typename + ", egdsInlineLink=" + this.egdsInlineLink + ")";
        }
    }

    public CreditCardApplicationBenefitCardInfo(@NotNull CardImage cardImage, @NotNull Heading heading, @NotNull CardFeeLink cardFeeLink, BenefitDetails benefitDetails, List<Link> list, @NotNull ApplyButton applyButton, AnniversaryBonus anniversaryBonus, @NotNull md0.pa0 cardType, Badge badge) {
        Intrinsics.checkNotNullParameter(cardImage, "cardImage");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(cardFeeLink, "cardFeeLink");
        Intrinsics.checkNotNullParameter(applyButton, "applyButton");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.cardImage = cardImage;
        this.heading = heading;
        this.cardFeeLink = cardFeeLink;
        this.benefitDetails = benefitDetails;
        this.links = list;
        this.applyButton = applyButton;
        this.anniversaryBonus = anniversaryBonus;
        this.cardType = cardType;
        this.badge = badge;
    }

    /* renamed from: a, reason: from getter */
    public final AnniversaryBonus getAnniversaryBonus() {
        return this.anniversaryBonus;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ApplyButton getApplyButton() {
        return this.applyButton;
    }

    /* renamed from: c, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: d, reason: from getter */
    public final BenefitDetails getBenefitDetails() {
        return this.benefitDetails;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final CardFeeLink getCardFeeLink() {
        return this.cardFeeLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationBenefitCardInfo)) {
            return false;
        }
        CreditCardApplicationBenefitCardInfo creditCardApplicationBenefitCardInfo = (CreditCardApplicationBenefitCardInfo) other;
        return Intrinsics.m123810e(this.cardImage, creditCardApplicationBenefitCardInfo.cardImage) && Intrinsics.m123810e(this.heading, creditCardApplicationBenefitCardInfo.heading) && Intrinsics.m123810e(this.cardFeeLink, creditCardApplicationBenefitCardInfo.cardFeeLink) && Intrinsics.m123810e(this.benefitDetails, creditCardApplicationBenefitCardInfo.benefitDetails) && Intrinsics.m123810e(this.links, creditCardApplicationBenefitCardInfo.links) && Intrinsics.m123810e(this.applyButton, creditCardApplicationBenefitCardInfo.applyButton) && Intrinsics.m123810e(this.anniversaryBonus, creditCardApplicationBenefitCardInfo.anniversaryBonus) && this.cardType == creditCardApplicationBenefitCardInfo.cardType && Intrinsics.m123810e(this.badge, creditCardApplicationBenefitCardInfo.badge);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final CardImage getCardImage() {
        return this.cardImage;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final md0.pa0 getCardType() {
        return this.cardType;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    public int hashCode() {
        int iHashCode = ((((this.cardImage.hashCode() * 31) + this.heading.hashCode()) * 31) + this.cardFeeLink.hashCode()) * 31;
        BenefitDetails benefitDetails = this.benefitDetails;
        int iHashCode2 = (iHashCode + (benefitDetails == null ? 0 : benefitDetails.hashCode())) * 31;
        List<Link> list = this.links;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.applyButton.hashCode()) * 31;
        AnniversaryBonus anniversaryBonus = this.anniversaryBonus;
        int iHashCode4 = (((iHashCode3 + (anniversaryBonus == null ? 0 : anniversaryBonus.hashCode())) * 31) + this.cardType.hashCode()) * 31;
        Badge badge = this.badge;
        return iHashCode4 + (badge != null ? badge.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<Link> m202862i() {
        return this.links;
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationBenefitCardInfo(cardImage=" + this.cardImage + ", heading=" + this.heading + ", cardFeeLink=" + this.cardFeeLink + ", benefitDetails=" + this.benefitDetails + ", links=" + this.links + ", applyButton=" + this.applyButton + ", anniversaryBonus=" + this.anniversaryBonus + ", cardType=" + this.cardType + ", badge=" + this.badge + ")";
    }
}
