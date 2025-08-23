package p716wu;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurancePricePresentation;
import p390ku.InsurtechBenefitSection;
import p390ku.InsurtechInfoSectionFragment;
import p390ku.InsurtechModuleHeading;

/* compiled from: InsurtechShoppingStaticCard.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001d\u001e \u001b*BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001b\u0010'R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b\u001e\u0010'R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010'¨\u0006+"}, m122960d2 = {"Lwu/h0;", "Lma/m0;", "", "id", "Lwu/h0$b;", AppsFlyerConstants.PRICE, "Lwu/h0$e;", "staticCardHeading", "", "Lwu/h0$c;", "staticCardContent", "Lwu/h0$d;", "staticCardFooter", "Lwu/h0$a;", "displayAnalytics", "<init>", "(Ljava/lang/String;Lwu/h0$b;Lwu/h0$e;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lwu/h0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwu/h0$b;", PhoneLaunchActivity.TAG, "Lwu/h0$e;", "()Lwu/h0$e;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wu.h0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechShoppingStaticCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Price price;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final StaticCardHeading staticCardHeading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<StaticCardContent> staticCardContent;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<StaticCardFooter> staticCardFooter;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalytic> displayAnalytics;

    /* compiled from: InsurtechShoppingStaticCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwu/h0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wu.h0$a, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: InsurtechShoppingStaticCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwu/h0$b;", "", "", "__typename", "Lku/e;", "insurancePricePresentation", "<init>", "(Ljava/lang/String;Lku/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/e;", "()Lku/e;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wu.h0$b, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurancePricePresentation insurancePricePresentation;

        public Price(@NotNull String __typename, @NotNull InsurancePricePresentation insurancePricePresentation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurancePricePresentation, "insurancePricePresentation");
            this.__typename = __typename;
            this.insurancePricePresentation = insurancePricePresentation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurancePricePresentation getInsurancePricePresentation() {
            return this.insurancePricePresentation;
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
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.insurancePricePresentation, price.insurancePricePresentation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurancePricePresentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", insurancePricePresentation=" + this.insurancePricePresentation + ")";
        }
    }

    /* compiled from: InsurtechShoppingStaticCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwu/h0$c;", "", "", "__typename", "Lku/u0;", "insurtechBenefitSection", "<init>", "(Ljava/lang/String;Lku/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/u0;", "()Lku/u0;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wu.h0$c, reason: from toString */
    public static final /* data */ class StaticCardContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechBenefitSection insurtechBenefitSection;

        public StaticCardContent(@NotNull String __typename, @NotNull InsurtechBenefitSection insurtechBenefitSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechBenefitSection, "insurtechBenefitSection");
            this.__typename = __typename;
            this.insurtechBenefitSection = insurtechBenefitSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechBenefitSection getInsurtechBenefitSection() {
            return this.insurtechBenefitSection;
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
            if (!(other instanceof StaticCardContent)) {
                return false;
            }
            StaticCardContent staticCardContent = (StaticCardContent) other;
            return Intrinsics.m123810e(this.__typename, staticCardContent.__typename) && Intrinsics.m123810e(this.insurtechBenefitSection, staticCardContent.insurtechBenefitSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechBenefitSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "StaticCardContent(__typename=" + this.__typename + ", insurtechBenefitSection=" + this.insurtechBenefitSection + ")";
        }
    }

    /* compiled from: InsurtechShoppingStaticCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwu/h0$d;", "", "", "__typename", "Lku/a3;", "insurtechInfoSectionFragment", "<init>", "(Ljava/lang/String;Lku/a3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/a3;", "()Lku/a3;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wu.h0$d, reason: from toString */
    public static final /* data */ class StaticCardFooter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechInfoSectionFragment insurtechInfoSectionFragment;

        public StaticCardFooter(@NotNull String __typename, @NotNull InsurtechInfoSectionFragment insurtechInfoSectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechInfoSectionFragment, "insurtechInfoSectionFragment");
            this.__typename = __typename;
            this.insurtechInfoSectionFragment = insurtechInfoSectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechInfoSectionFragment getInsurtechInfoSectionFragment() {
            return this.insurtechInfoSectionFragment;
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
            if (!(other instanceof StaticCardFooter)) {
                return false;
            }
            StaticCardFooter staticCardFooter = (StaticCardFooter) other;
            return Intrinsics.m123810e(this.__typename, staticCardFooter.__typename) && Intrinsics.m123810e(this.insurtechInfoSectionFragment, staticCardFooter.insurtechInfoSectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechInfoSectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StaticCardFooter(__typename=" + this.__typename + ", insurtechInfoSectionFragment=" + this.insurtechInfoSectionFragment + ")";
        }
    }

    /* compiled from: InsurtechShoppingStaticCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwu/h0$e;", "", "", "__typename", "Lku/x3;", "insurtechModuleHeading", "<init>", "(Ljava/lang/String;Lku/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/x3;", "()Lku/x3;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wu.h0$e, reason: from toString */
    public static final /* data */ class StaticCardHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechModuleHeading insurtechModuleHeading;

        public StaticCardHeading(@NotNull String __typename, @NotNull InsurtechModuleHeading insurtechModuleHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechModuleHeading, "insurtechModuleHeading");
            this.__typename = __typename;
            this.insurtechModuleHeading = insurtechModuleHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechModuleHeading getInsurtechModuleHeading() {
            return this.insurtechModuleHeading;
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
            if (!(other instanceof StaticCardHeading)) {
                return false;
            }
            StaticCardHeading staticCardHeading = (StaticCardHeading) other;
            return Intrinsics.m123810e(this.__typename, staticCardHeading.__typename) && Intrinsics.m123810e(this.insurtechModuleHeading, staticCardHeading.insurtechModuleHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechModuleHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "StaticCardHeading(__typename=" + this.__typename + ", insurtechModuleHeading=" + this.insurtechModuleHeading + ")";
        }
    }

    public InsurtechShoppingStaticCard(String str, Price price, StaticCardHeading staticCardHeading, List<StaticCardContent> list, List<StaticCardFooter> list2, List<DisplayAnalytic> list3) {
        this.id = str;
        this.price = price;
        this.staticCardHeading = staticCardHeading;
        this.staticCardContent = list;
        this.staticCardFooter = list2;
        this.displayAnalytics = list3;
    }

    /* renamed from: a */
    public final List<DisplayAnalytic> m255937a() {
        return this.displayAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: c, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* renamed from: d */
    public final List<StaticCardContent> m255940d() {
        return this.staticCardContent;
    }

    /* renamed from: e */
    public final List<StaticCardFooter> m255941e() {
        return this.staticCardFooter;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechShoppingStaticCard)) {
            return false;
        }
        InsurtechShoppingStaticCard insurtechShoppingStaticCard = (InsurtechShoppingStaticCard) other;
        return Intrinsics.m123810e(this.id, insurtechShoppingStaticCard.id) && Intrinsics.m123810e(this.price, insurtechShoppingStaticCard.price) && Intrinsics.m123810e(this.staticCardHeading, insurtechShoppingStaticCard.staticCardHeading) && Intrinsics.m123810e(this.staticCardContent, insurtechShoppingStaticCard.staticCardContent) && Intrinsics.m123810e(this.staticCardFooter, insurtechShoppingStaticCard.staticCardFooter) && Intrinsics.m123810e(this.displayAnalytics, insurtechShoppingStaticCard.displayAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final StaticCardHeading getStaticCardHeading() {
        return this.staticCardHeading;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Price price = this.price;
        int iHashCode2 = (iHashCode + (price == null ? 0 : price.hashCode())) * 31;
        StaticCardHeading staticCardHeading = this.staticCardHeading;
        int iHashCode3 = (iHashCode2 + (staticCardHeading == null ? 0 : staticCardHeading.hashCode())) * 31;
        List<StaticCardContent> list = this.staticCardContent;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<StaticCardFooter> list2 = this.staticCardFooter;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<DisplayAnalytic> list3 = this.displayAnalytics;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechShoppingStaticCard(id=" + this.id + ", price=" + this.price + ", staticCardHeading=" + this.staticCardHeading + ", staticCardContent=" + this.staticCardContent + ", staticCardFooter=" + this.staticCardFooter + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
