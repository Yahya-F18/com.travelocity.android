package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import ge.EgdsBadge;
import ge.EgdsLoyaltyBadge;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.bm0;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationBenefitDetail.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\u0007(%2#\u001d\u001f BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b#\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b \u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lre/ck;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lre/ck$c;", "heading", "Lre/ck$g;", "subHeading", "Lre/ck$b;", "detailDescription", "Lre/ck$f;", "showMorePeek", "Lre/ck$d;", "intermediateHeading", "Lre/ck$a;", "badge", "<init>", "(Ljava/lang/String;Ljava/util/List;Lre/ck$g;Lre/ck$b;Lre/ck$f;Lre/ck$d;Lre/ck$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lre/ck$g;", "g", "()Lre/ck$g;", "Lre/ck$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/ck$b;", "h", "Lre/ck$f;", "()Lre/ck$f;", "i", "Lre/ck$d;", "()Lre/ck$d;", "j", "Lre/ck$a;", "b", "()Lre/ck$a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ck, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardApplicationBenefitDetail implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Heading> heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final SubHeading subHeading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final DetailDescription detailDescription;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ShowMorePeek showMorePeek;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final IntermediateHeading intermediateHeading;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* compiled from: CreditCardApplicationBenefitDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ck$a;", "", "", "__typename", "Lge/s;", "egdsBadge", "<init>", "(Ljava/lang/String;Lge/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s;", "()Lge/s;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ck$a, reason: from toString */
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

    /* compiled from: CreditCardApplicationBenefitDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ck$b;", "", "", "__typename", "Lre/lq;", "creditCardSpannableText", "<init>", "(Ljava/lang/String;Lre/lq;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/lq;", "()Lre/lq;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ck$b, reason: from toString */
    public static final /* data */ class DetailDescription {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardSpannableText creditCardSpannableText;

        public DetailDescription(@NotNull String __typename, @NotNull CreditCardSpannableText creditCardSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardSpannableText, "creditCardSpannableText");
            this.__typename = __typename;
            this.creditCardSpannableText = creditCardSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardSpannableText getCreditCardSpannableText() {
            return this.creditCardSpannableText;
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
            if (!(other instanceof DetailDescription)) {
                return false;
            }
            DetailDescription detailDescription = (DetailDescription) other;
            return Intrinsics.m123810e(this.__typename, detailDescription.__typename) && Intrinsics.m123810e(this.creditCardSpannableText, detailDescription.creditCardSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailDescription(__typename=" + this.__typename + ", creditCardSpannableText=" + this.creditCardSpannableText + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitDetail.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Lre/ck$c;", "", "", "__typename", "Lre/ck$e;", "onEGDSStylizedText", "Lre/im;", "creditCardApplicationSizedHeading", "Lge/d5;", "egdsLoyaltyBadge", "<init>", "(Ljava/lang/String;Lre/ck$e;Lre/im;Lge/d5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lre/ck$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/ck$e;", "Lre/im;", "()Lre/im;", "Lge/d5;", "()Lge/d5;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ck$c, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSStylizedText onEGDSStylizedText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationSizedHeading creditCardApplicationSizedHeading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsLoyaltyBadge egdsLoyaltyBadge;

        public Heading(@NotNull String __typename, OnEGDSStylizedText onEGDSStylizedText, CreditCardApplicationSizedHeading c64482im, EgdsLoyaltyBadge egdsLoyaltyBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSStylizedText = onEGDSStylizedText;
            this.creditCardApplicationSizedHeading = c64482im;
            this.egdsLoyaltyBadge = egdsLoyaltyBadge;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationSizedHeading getCreditCardApplicationSizedHeading() {
            return this.creditCardApplicationSizedHeading;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsLoyaltyBadge getEgdsLoyaltyBadge() {
            return this.egdsLoyaltyBadge;
        }

        /* renamed from: c, reason: from getter */
        public final OnEGDSStylizedText getOnEGDSStylizedText() {
            return this.onEGDSStylizedText;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.onEGDSStylizedText, heading.onEGDSStylizedText) && Intrinsics.m123810e(this.creditCardApplicationSizedHeading, heading.creditCardApplicationSizedHeading) && Intrinsics.m123810e(this.egdsLoyaltyBadge, heading.egdsLoyaltyBadge);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSStylizedText onEGDSStylizedText = this.onEGDSStylizedText;
            int iHashCode2 = (iHashCode + (onEGDSStylizedText == null ? 0 : onEGDSStylizedText.hashCode())) * 31;
            CreditCardApplicationSizedHeading c64482im = this.creditCardApplicationSizedHeading;
            int iHashCode3 = (iHashCode2 + (c64482im == null ? 0 : c64482im.hashCode())) * 31;
            EgdsLoyaltyBadge egdsLoyaltyBadge = this.egdsLoyaltyBadge;
            return iHashCode3 + (egdsLoyaltyBadge != null ? egdsLoyaltyBadge.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", onEGDSStylizedText=" + this.onEGDSStylizedText + ", creditCardApplicationSizedHeading=" + this.creditCardApplicationSizedHeading + ", egdsLoyaltyBadge=" + this.egdsLoyaltyBadge + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ck$d;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ck$d, reason: from toString */
    public static final /* data */ class IntermediateHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public IntermediateHeading(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof IntermediateHeading)) {
                return false;
            }
            IntermediateHeading intermediateHeading = (IntermediateHeading) other;
            return Intrinsics.m123810e(this.__typename, intermediateHeading.__typename) && Intrinsics.m123810e(this.egdsStylizedText, intermediateHeading.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "IntermediateHeading(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitDetail.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Lre/ck$e;", "", "", "stylizedText", "Lmd0/sn3;", "stylizedTheme", "stylizedSize", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "Lmd0/bm0;", "decorative", "<init>", "(Ljava/lang/String;Lmd0/sn3;Ljava/lang/String;Lmd0/tn3;Lmd0/bm0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/sn3;", "d", "()Lmd0/sn3;", "Lmd0/tn3;", "e", "()Lmd0/tn3;", "Lmd0/bm0;", "()Lmd0/bm0;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ck$e, reason: from toString */
    public static final /* data */ class OnEGDSStylizedText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stylizedText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final sn3 stylizedTheme;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String stylizedSize;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final tn3 weight;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final bm0 decorative;

        public OnEGDSStylizedText(@NotNull String stylizedText, sn3 sn3Var, String str, tn3 tn3Var, bm0 bm0Var) {
            Intrinsics.checkNotNullParameter(stylizedText, "stylizedText");
            this.stylizedText = stylizedText;
            this.stylizedTheme = sn3Var;
            this.stylizedSize = str;
            this.weight = tn3Var;
            this.decorative = bm0Var;
        }

        /* renamed from: a, reason: from getter */
        public final bm0 getDecorative() {
            return this.decorative;
        }

        /* renamed from: b, reason: from getter */
        public final String getStylizedSize() {
            return this.stylizedSize;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getStylizedText() {
            return this.stylizedText;
        }

        /* renamed from: d, reason: from getter */
        public final sn3 getStylizedTheme() {
            return this.stylizedTheme;
        }

        /* renamed from: e, reason: from getter */
        public final tn3 getWeight() {
            return this.weight;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSStylizedText)) {
                return false;
            }
            OnEGDSStylizedText onEGDSStylizedText = (OnEGDSStylizedText) other;
            return Intrinsics.m123810e(this.stylizedText, onEGDSStylizedText.stylizedText) && this.stylizedTheme == onEGDSStylizedText.stylizedTheme && Intrinsics.m123810e(this.stylizedSize, onEGDSStylizedText.stylizedSize) && this.weight == onEGDSStylizedText.weight && this.decorative == onEGDSStylizedText.decorative;
        }

        public int hashCode() {
            int iHashCode = this.stylizedText.hashCode() * 31;
            sn3 sn3Var = this.stylizedTheme;
            int iHashCode2 = (iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
            String str = this.stylizedSize;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            tn3 tn3Var = this.weight;
            int iHashCode4 = (iHashCode3 + (tn3Var == null ? 0 : tn3Var.hashCode())) * 31;
            bm0 bm0Var = this.decorative;
            return iHashCode4 + (bm0Var != null ? bm0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnEGDSStylizedText(stylizedText=" + this.stylizedText + ", stylizedTheme=" + this.stylizedTheme + ", stylizedSize=" + this.stylizedSize + ", weight=" + this.weight + ", decorative=" + this.decorative + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ck$f;", "", "", "__typename", "Lre/ko;", "creditCardExpandoPeek", "<init>", "(Ljava/lang/String;Lre/ko;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ko;", "()Lre/ko;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ck$f, reason: from toString */
    public static final /* data */ class ShowMorePeek {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardExpandoPeek creditCardExpandoPeek;

        public ShowMorePeek(@NotNull String __typename, @NotNull CreditCardExpandoPeek creditCardExpandoPeek) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardExpandoPeek, "creditCardExpandoPeek");
            this.__typename = __typename;
            this.creditCardExpandoPeek = creditCardExpandoPeek;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardExpandoPeek getCreditCardExpandoPeek() {
            return this.creditCardExpandoPeek;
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
            if (!(other instanceof ShowMorePeek)) {
                return false;
            }
            ShowMorePeek showMorePeek = (ShowMorePeek) other;
            return Intrinsics.m123810e(this.__typename, showMorePeek.__typename) && Intrinsics.m123810e(this.creditCardExpandoPeek, showMorePeek.creditCardExpandoPeek);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardExpandoPeek.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowMorePeek(__typename=" + this.__typename + ", creditCardExpandoPeek=" + this.creditCardExpandoPeek + ")";
        }
    }

    /* compiled from: CreditCardApplicationBenefitDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ck$g;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ck$g, reason: from toString */
    public static final /* data */ class SubHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public SubHeading(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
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
            if (!(other instanceof SubHeading)) {
                return false;
            }
            SubHeading subHeading = (SubHeading) other;
            return Intrinsics.m123810e(this.__typename, subHeading.__typename) && Intrinsics.m123810e(this.egdsSpannableText, subHeading.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubHeading(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    public CreditCardApplicationBenefitDetail(String str, @NotNull List<Heading> heading, SubHeading subHeading, @NotNull DetailDescription detailDescription, ShowMorePeek showMorePeek, IntermediateHeading intermediateHeading, Badge badge) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(detailDescription, "detailDescription");
        this.accessibility = str;
        this.heading = heading;
        this.subHeading = subHeading;
        this.detailDescription = detailDescription;
        this.showMorePeek = showMorePeek;
        this.intermediateHeading = intermediateHeading;
        this.badge = badge;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DetailDescription getDetailDescription() {
        return this.detailDescription;
    }

    @NotNull
    /* renamed from: d */
    public final List<Heading> m199757d() {
        return this.heading;
    }

    /* renamed from: e, reason: from getter */
    public final IntermediateHeading getIntermediateHeading() {
        return this.intermediateHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationBenefitDetail)) {
            return false;
        }
        CreditCardApplicationBenefitDetail creditCardApplicationBenefitDetail = (CreditCardApplicationBenefitDetail) other;
        return Intrinsics.m123810e(this.accessibility, creditCardApplicationBenefitDetail.accessibility) && Intrinsics.m123810e(this.heading, creditCardApplicationBenefitDetail.heading) && Intrinsics.m123810e(this.subHeading, creditCardApplicationBenefitDetail.subHeading) && Intrinsics.m123810e(this.detailDescription, creditCardApplicationBenefitDetail.detailDescription) && Intrinsics.m123810e(this.showMorePeek, creditCardApplicationBenefitDetail.showMorePeek) && Intrinsics.m123810e(this.intermediateHeading, creditCardApplicationBenefitDetail.intermediateHeading) && Intrinsics.m123810e(this.badge, creditCardApplicationBenefitDetail.badge);
    }

    /* renamed from: f, reason: from getter */
    public final ShowMorePeek getShowMorePeek() {
        return this.showMorePeek;
    }

    /* renamed from: g, reason: from getter */
    public final SubHeading getSubHeading() {
        return this.subHeading;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.heading.hashCode()) * 31;
        SubHeading subHeading = this.subHeading;
        int iHashCode2 = (((iHashCode + (subHeading == null ? 0 : subHeading.hashCode())) * 31) + this.detailDescription.hashCode()) * 31;
        ShowMorePeek showMorePeek = this.showMorePeek;
        int iHashCode3 = (iHashCode2 + (showMorePeek == null ? 0 : showMorePeek.hashCode())) * 31;
        IntermediateHeading intermediateHeading = this.intermediateHeading;
        int iHashCode4 = (iHashCode3 + (intermediateHeading == null ? 0 : intermediateHeading.hashCode())) * 31;
        Badge badge = this.badge;
        return iHashCode4 + (badge != null ? badge.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationBenefitDetail(accessibility=" + this.accessibility + ", heading=" + this.heading + ", subHeading=" + this.subHeading + ", detailDescription=" + this.detailDescription + ", showMorePeek=" + this.showMorePeek + ", intermediateHeading=" + this.intermediateHeading + ", badge=" + this.badge + ")";
    }
}
