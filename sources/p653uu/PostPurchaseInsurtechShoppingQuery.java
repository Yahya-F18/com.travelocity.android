package p653uu;

import com.appsflyer.AdRevenueScheme;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.clickstream.serde.Key;
import ge.EgdsStylizedText;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.InsurTechComponentPlacementInput;
import md0.InsurtechMetadataInput;
import md0.InsurtechShoppingCriteriaInput;
import md0.v33;
import md0.vv1;
import nu.InsurtechClickstreamAnalytics;
import nu.InsurtechCustomError;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechPageLevelInfoFragment;
import p390ku.InsurtechPriceSummary;
import p390ku.InsurtechResidencyModuleFragment;
import p390ku.InsurtechTestimonialFragment;
import p716wu.InsurtechPrimaryProductDetails;
import p716wu.InsurtechShoppingOffersFragment;
import p788yu.C86110b;
import qa.InterfaceC62145g;
import vu.C78345i;
import vu.C78356t;

/* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000e1:5;<=>?,@/9A3BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b1\u00107\u001a\u0004\b/\u00108R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t8\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b3\u00108¨\u0006B"}, m122960d2 = {"Luu/b;", "Lma/y0;", "Luu/b$d;", "Lmd0/u40;", "context", "Lmd0/yp1;", AdRevenueScheme.PLACEMENT, "Lmd0/iv1;", "shoppingCriteria", "Lma/w0;", "Lmd0/vv1;", "insurtechViewType", "Lmd0/ht1;", Key.METADATA, "<init>", "(Lmd0/u40;Lmd0/yp1;Lmd0/iv1;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/yp1;", "d", "()Lmd0/yp1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/iv1;", "e", "()Lmd0/iv1;", "Lma/w0;", "()Lma/w0;", PhoneLaunchActivity.TAG, "g", "i", "j", "k", "m", "h", "l", "n", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uu.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PostPurchaseInsurtechShoppingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f310033g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurTechComponentPlacementInput placement;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurtechShoppingCriteriaInput shoppingCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<vv1> insurtechViewType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsurtechMetadataInput> metadata;

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$a;", "", "", "__typename", "Lnu/q;", "insurtechClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lnu/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/q;", "()Lnu/q;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechClickstreamAnalytics insurtechClickstreamAnalytics;

        public Analytics(@NotNull String __typename, @NotNull InsurtechClickstreamAnalytics insurtechClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechClickstreamAnalytics, "insurtechClickstreamAnalytics");
            this.__typename = __typename;
            this.insurtechClickstreamAnalytics = insurtechClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechClickstreamAnalytics getInsurtechClickstreamAnalytics() {
            return this.insurtechClickstreamAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalytics, analytics.insurtechClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", insurtechClickstreamAnalytics=" + this.insurtechClickstreamAnalytics + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$b;", "", "", "__typename", "Lwu/b0;", "insurtechShoppingOffersFragment", "<init>", "(Ljava/lang/String;Lwu/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwu/b0;", "()Lwu/b0;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$b, reason: from toString */
    public static final /* data */ class Carousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechShoppingOffersFragment insurtechShoppingOffersFragment;

        public Carousel(@NotNull String __typename, @NotNull InsurtechShoppingOffersFragment insurtechShoppingOffersFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechShoppingOffersFragment, "insurtechShoppingOffersFragment");
            this.__typename = __typename;
            this.insurtechShoppingOffersFragment = insurtechShoppingOffersFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechShoppingOffersFragment getInsurtechShoppingOffersFragment() {
            return this.insurtechShoppingOffersFragment;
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
            if (!(other instanceof Carousel)) {
                return false;
            }
            Carousel carousel = (Carousel) other;
            return Intrinsics.m123810e(this.__typename, carousel.__typename) && Intrinsics.m123810e(this.insurtechShoppingOffersFragment, carousel.insurtechShoppingOffersFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechShoppingOffersFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Carousel(__typename=" + this.__typename + ", insurtechShoppingOffersFragment=" + this.insurtechShoppingOffersFragment + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Luu/b$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m239532a() {
            return "query PostPurchaseInsurtechShopping($context: ContextInput!, $placement: InsurTechComponentPlacementInput!, $shoppingCriteria: InsurtechShoppingCriteriaInput!, $insurtechViewType: InsurtechShoppingViewType, $metadata: InsurtechMetadataInput) { insurtechShopping(context: $context, placement: $placement, shoppingCriteria: $shoppingCriteria, insurtechViewType: $insurtechViewType, metadata: $metadata) { error { __typename ...insurtechCustomError } pageLevelInfo { __typename ...insurtechPageLevelInfoFragment } priceSummary { __typename ...insurtechPriceSummary } primaryProductDetails { __typename ...insurtechPrimaryProductDetails } shoppingCarousel { __typename ... on InsurtechShoppingCarouselSection { analytics { __typename ...insurtechClickstreamAnalytics } heading residencySection { __typename ...InsurtechResidencyModuleFragment } disclaimer carousel { __typename ...InsurtechShoppingOffersFragment } forceChoice { __typename ...egdsStylizedText } } } testimonial { __typename ...InsurtechTestimonialFragment } } }  fragment insurtechClickstreamAnalyticsData on InsurtechClickstreamAnalyticsData { referenceId eventName eventVersion payload }  fragment insurtechClickstreamAnalytics on InsurtechClickstreamAnalytics { egClickstreamAnalyticsData { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechCustomError on InsurtechCustomError { analytics { __typename ...insurtechClickstreamAnalytics } commonError message type }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment insurtechUiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment insurtechUpdateProductSelectionAction on InsurtechUpdateProductSelectionAction { accessibility analytics { __typename ...clientSideAnalytics } operationType productId responseId }  fragment upfunnelInsurtechSetResidencyAction on InsurtechSetResidencyAction { accessibility analytics { __typename ...clientSideAnalytics } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } residencyState value { countryCode regionCode } }  fragment insurtechResourceLinkActionFragment on InsurtechResourceLinkAction { accessibility analytics { __typename ...clientSideAnalytics } link { __typename ...uiLinkAction } }  fragment insurtechUpdateOfferAction on InsurtechUpdateOfferAction { failedMessage addInsurtechOfferConfirmationMessage removeInsurtechOfferConfirmationMessage successMessage egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } insuranceOfferToken: value }  fragment insurtechSetResidencyAction on InsurtechSetResidencyAction { value { countryCode regionCode } residencyState }  fragment insurtechCheckboxAction on InsurtechCheckboxAction { insuranceOfferToken addInsuranceMessage removeInsuranceMessage }  fragment insurtechGenericAction on InsurtechGenericAction { actionType accessibility analytics { __typename ...clientSideAnalytics } }  fragment insurtechCompletePurchaseAction on InsurtechCompletePurchaseAction { accessibility edgeToken insuranceRecordId parentTripId id: productId analytics { __typename ...clientSideAnalytics } clickAnalytics { __typename ... on InsurtechAnalyticsData { __typename ...insurtechClickstreamAnalytics } } }  fragment insurtechProductSelectAction on InsurtechProductSelectAction { accessibility insuranceRecordId parentTripId id: productId analytics { __typename ...clientSideAnalytics } clickAnalytics { __typename ... on InsurtechAnalyticsData { __typename ...insurtechClickstreamAnalytics } } }  fragment insurtechExperinceDialogTriggerAction on InsurtechDialogTriggerAction { accessibility analytics { __typename ...clientSideAnalytics } dialogId egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechNavigateNextViewAction on InsurtechNavigateNextViewAction { accessibility analytics { __typename ...clientSideAnalytics } viewId egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechActionFragment on InsurtechAction { __typename accessibility ...insurtechUpdateProductSelectionAction ...upfunnelInsurtechSetResidencyAction ...insurtechResourceLinkActionFragment ...insurtechUpdateOfferAction ...insurtechSetResidencyAction ...insurtechCheckboxAction ...insurtechGenericAction ...insurtechCompletePurchaseAction ...insurtechProductSelectAction ...insurtechExperinceDialogTriggerAction ...insurtechNavigateNextViewAction }  fragment upfunnelInsurtechLink on InsurtechLink { text linkIcon: icon { __typename ...icon } action { __typename ...insurtechActionFragment } }  fragment insurtechBanner on InsurtechBanner { banner { __typename ...insurtechUiBanner } id displayAnalytics { __typename ...clientSideAnalytics } actions { __typename ...upfunnelInsurtechLink } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment insurtechEGDSDialogFooter on EGDSDialogFooter { buttons { __typename ...uITertiaryButton ...uiPrimaryButton } }  fragment insurtechEgdsActionDialog on EGDSActionDialog { closeAnalytics { __typename ...clientSideAnalytics } footer { __typename ...insurtechEGDSDialogFooter } }  fragment insurtechDialogTriggerAction on InsurTechDialogTriggerAction { accessibility analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment insurtechExperienceDialogTrigger on InsurTechExperienceDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } clientAction { __typename ...insurtechDialogTriggerAction } insurtechDialogAction: dialogAction insurtechDialogId: dialogId disabled primary triggerType icon { __typename ...iconFragment } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment insurtechIconListItem on InsurtechIconListItem { icon { __typename ...icon } label subLabel content { __typename ...egdsTextWrapper } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechTextList on InsurtechTextList { items { __typename ...insurtechIconListItem } }  fragment insurtechBenefitSection on InsurtechBenefitSection { __typename dialogTrigger { __typename ...insurtechExperienceDialogTrigger } heading list { __typename ...insurtechTextList } }  fragment InsurtechUIGraphic on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment insurtechAuthor on InsurtechAuthor { graphic { __typename ...InsurtechUIGraphic } text }  fragment insurtechSocialProof on InsurtechSocialProof { description { text accessibility } graphic { __typename ...InsurtechUIGraphic } id }  fragment insurtechTestimonialBasicSection on InsurtechTestimonialBasicSection { author { __typename ...insurtechAuthor } content { text accessibility } header { text accessibility graphic { __typename ...InsurtechUIGraphic } trailingGraphics { __typename ... on Icon { __typename ...iconFragment } } } socialProof { __typename ...insurtechSocialProof } type id }  fragment InsurtechTestimonialSectionFragment on InsurtechTestimonialSectionTemplate { __typename ...insurtechTestimonialBasicSection }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment egdsRadioGroup on EGDSRadioGroup { errorMessage groupName options { __typename ...egdsRadioButton } selected }  fragment insurtechPricePresentation on InsurtechPricePresentation { text substring }  fragment insurtechHeadingTemplate on InsurtechViewHeading { header { __typename ...egdsHeading } subHeading id }  fragment insurtechPriceRadioButton on InsurtechPriceRadioButton { item { __typename ...egdsRadioButton } price { __typename ...insurtechPricePresentation } heading { __typename ...insurtechHeadingTemplate } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiPrimaryButtonFragment on UIPrimaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment insurtechPrimaryButtonFragment on InsurtechPrimaryButton { buttonAction: action { __typename ...insurtechActionFragment } button { __typename ...uiPrimaryButtonFragment } }  fragment uiSecondaryButtonFragment on UISecondaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment insurtechSecondaryButtonFragment on InsurtechSecondaryButton { buttonAction: action { __typename ...insurtechActionFragment } button { __typename ...uiSecondaryButtonFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment insurtechTertiaryButtonFragment on InsurtechTertiaryButton { buttonAction: action { __typename ...insurtechActionFragment } button { __typename ...uiTertiaryButtonFragment } }  fragment insurtechButtonFragment on InsurtechButton { __typename ...insurtechPrimaryButtonFragment ...insurtechSecondaryButtonFragment ...insurtechTertiaryButtonFragment }  fragment insurancePricePresentation on InsurtechPricePresentation { substring text totalPriceLabel }  fragment insurtechSelectionButtonSection on InsurtechSelectionButtonSection { __typename action { __typename ...insurtechButtonFragment } price { __typename ...insurancePricePresentation } }  fragment UpfunnelInsurtechSpannableText on InsurtechSpannableText { contents { __typename ...egdsPlainText ...egdsStandardLink ...upfunnelInsurtechLink ...egdsStylizedText ...insurtechExperienceDialogTrigger } }  fragment insurtechStandardLinkWrapper on InsurtechStandardLinkWrapper { link { __typename ...egdsStandardLink } }  fragment insurtechTextWrapperElement on InsurtechTextWrapperElement { __typename ...UpfunnelInsurtechSpannableText ...insurtechStandardLinkWrapper }  fragment insurtechTextWrapper on InsurtechTextWrapper { __typename text { __typename ...insurtechTextWrapperElement } }  fragment insurtechGraphicStylizedText on InsurtechGraphicStylizedText { grapic { __typename ...InsurtechUIGraphic } stylizedText { __typename ...egdsStylizedText } }  fragment insurtechSelectionSection on InsurtechSelectionSection { clickableElement { __typename ...upfunnelInsurtechLink ...insurtechButtonFragment } price { __typename ...insurancePricePresentation } selectedText { __typename ...insurtechGraphicStylizedText } }  fragment checkoutInsurtechShoppingModuleSection on InsurtechShoppingModuleSection { __typename ...insurtechBenefitSection ...insurtechSelectionButtonSection ...insurtechTextWrapper ...insurtechSelectionSection }  fragment insurtechShoppingRadioButtonSection on InsurtechShoppingRadioButtonSection { content { __typename ...checkoutInsurtechShoppingModuleSection } price { __typename ...insurancePricePresentation } }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment InsurtechTestimonialFragment on InsurtechTestimonial { expando { __typename ...egdsExpandoPeekFragment } header { __typename ... on TestimonialHeadingElements { __typename ...egdsIconText } } message }  fragment insurtechShoppingRadioButton on InsurtechShoppingRadioButton { action { __typename ...insurtechActionFragment } badge { __typename ...egdsBadge } body { __typename ...insurtechShoppingRadioButtonSection } item { __typename ...egdsRadioButton } label { __typename ...egdsStylizedText } price { __typename ...insurancePricePresentation } testimonial { __typename ...InsurtechTestimonialFragment } }  fragment insurtechRadioButton on InsurtechRadioButton { __typename ...insurtechPriceRadioButton ...insurtechShoppingRadioButton }  fragment insurtechRadioGroup on InsurtechRadioGroup { radioGroup { __typename ...egdsRadioGroup } options { __typename ...insurtechRadioButton } }  fragment offerIdentity on OfferIdentity { type value }  fragment insurtechRadioGroupWrapper on InsurtechRadioGroupWrapper { label required insurtechRadioGroup { __typename ...insurtechRadioGroup } action { __typename ...insurtechActionFragment } selectedOffer { __typename ...offerIdentity } coveredOfferTokens { __typename ...offerIdentity } targetOfferIdentity { __typename ...offerIdentity } }  fragment insurtechLink on InsurtechLink { text linkIcon: icon { __typename ...icon } action { __typename ...insurtechActionFragment } }  fragment FlightsResourceLinkActionFragment on FlightsResourceLinkAction { resource { __typename ...uri } }  fragment FlightsRedirectOrDialogFragment on FlightsRedirectOrDialog { nextPage { __typename ...uri } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment InsuranceCriteriaFragment on InsuranceSwitchToggleAction { insuranceCriteria { freePmpCustomerPlacement selectedProductId insuranceContinuationToken insuranceOfferToken } checkedAccessibilityAnnouncement uncheckedAccessibilityAnnouncement jcidWithoutInsurance: jcid }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment flightsSearchCriteriaChangeAction on FlightsSearchCriteriaChangeAction { accessibility searchCriteria { __typename ...flightsJourneySearchCriteria } }  fragment flightsNavigateToDetailsAction on FlightsNavigateToDetails { __typename accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } jcid flightsDetailsStepIndicatorJcid: stepIndicatorJcid obid }  fragment flightsBoundNavigationAction on FlightsBoundNavigation { accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } mipt flightsBoundNavigationJcid: jcid stepIndicatorJcid }  fragment FlightsClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightsDialogCloseActionFragment on FlightsDialogCloseAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightNaturalKey on FlightNaturalKey { offerToken productTokens travelers { age type } ancillaryId }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment CarNaturalKey on CarNaturalKey { offerToken }  fragment multiItemSelectProducts on MultiItemSelectProducts { analyticsList { __typename ...clientSideAnalytics } flightsOfferNaturalKeys { flightNaturalKey { __typename ...FlightNaturalKey } packagedProductsNaturalKeys { __typename ...PropertyNaturalKey ...CarNaturalKey } } multiItemPriceToken }  fragment ClientActionFragment on FlightsClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ...FlightsResourceLinkActionFragment ...FlightsRedirectOrDialogFragment ...FlightsSelectionActionFragment ...InsuranceCriteriaFragment ...flightsSearchCriteriaChangeAction ...flightsNavigateToDetailsAction ...flightsBoundNavigationAction ...FlightsClickActionFragment ...FlightsDialogCloseActionFragment ...multiItemSelectProducts }  fragment FlightsActionButtonFragment on FlightsActionButton { accessibility clientAction { __typename ...ClientActionFragment } disabled flightsButtonIconPosition: iconPosition icon { __typename ...icon } primary flightsButtonStyle: style width analytics { __typename ...clientSideAnalytics } }  fragment FlightsActionLinkFragment on FlightsActionLink { accessibility clientAction { __typename ...ClientActionFragment } disabled primary icon { __typename ...iconFragment } analytics { __typename ...clientSideAnalytics } flightsButtonIconPosition: iconPosition }  fragment FlightsDialogTriggerFragment on FlightsDialogTrigger { dialogAction dialogId dynamicDialogId trigger { __typename ...FlightsActionButtonFragment ...FlightsActionLinkFragment } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment flightsReturnToPreviousAction on FlightsReturnToPreviousAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment flightsResourceLinkAction on FlightsResourceLinkAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } target }  fragment flightsResourceRedirectAction on FlightsResourceRedirectAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } }  fragment flightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment FlightsExperienceActionButton on FlightsExperienceActionButton { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } clientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } ...flightsReturnToPreviousAction ...flightsResourceLinkAction ...flightsResourceRedirectAction ...flightsTriggerDialogOrSheetAction } disabled icon { __typename ...icon } iconPosition id primary style width }  fragment EGDSButtonFragment on EGDSButton { __typename ...FlightsDialogTriggerFragment ...FlightsActionButtonFragment ...FlightsExperienceActionButton }  fragment EGDSActionDialogFragment on EGDSActionDialog { __typename footer { __typename buttons { __typename ...EGDSButtonFragment } } }  fragment EGDSDialogFragment on EGDSDialog { __typename closeAnalytics { __typename ...clientSideAnalytics } ...EGDSActionDialogFragment ...egdsFullScreenDialog }  fragment insurtechDialogContent on InsurtechDialogContent { __typename ... on InsurtechTextDialog { text } }  fragment insurtechDialogTrigger on InsurtechDialogTrigger { action { __typename ...insurtechLink } dialogId dialog { __typename ...EGDSDialogFragment } dialogContent { __typename ...insurtechDialogContent } }  fragment insurtechSpannableTextElement on InsurtechSpannableTextElement { __typename ...egdsPlainText ...insurtechDialogTrigger ...insurtechPricePresentation ...insurtechLink }  fragment insurtechSpannableText on InsurtechSpannableText { contents { __typename ...insurtechSpannableTextElement } }  fragment insurtechNotice on InsurtechNotice { iconNotice: icon { __typename ...icon } content { __typename ...insurtechSpannableText } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsTextIconsList on EGDSTextIconList { listItems { __typename ...egdsTextIconListItem } size __typename }  fragment egdsTextList on EGDSTextList { __typename ...egdsUnorderedList ...egdsBulletedList ...egdsTextIconsList }  fragment insurtechLinkList on InsurtechLinkList { links { __typename ...insurtechLink } }  fragment insurtechElement on InsurtechElement { __typename ...insurtechRadioGroupWrapper ...insurtechSpannableText ...insurtechNotice ...insurtechLink ...egdsStandardLink ...egdsTextList ...egdsPlainText ...insurtechLinkList ...insurtechTextList ...insurtechExperienceDialogTrigger }  fragment insurtechBenefitDialogContent on InsurtechBenefitDialogContent { benefitSection { __typename ...insurtechBenefitSection } disclaimer link { __typename ...egdsStandardLink } testimonial { __typename ...InsurtechTestimonialSectionFragment } elements { __typename ...insurtechElement } }  fragment insurtechHeadingTextDialog on InsurtechHeadingTextDialog { __typename heading content }  fragment dialogIllustration on Illustration { __typename url }  fragment insurtechLearnMoreDialogContent on InsurtechLearnMoreDialogContent { __typename dialogContent: content { __typename ...egdsBulletedList ...egdsParagraph } graphic { __typename ...dialogIllustration } heading }  fragment insurtechTextDialog on InsurtechTextDialog { __typename text }  fragment egdsText on EGDSText { text }  fragment additionalInformationPopoverTextSection on AdditionalInformationPopoverTextSection { text { __typename ...egdsText } }  fragment egdsPriceUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment additionalInformationPopoverListSection on AdditionalInformationPopoverListSection { content { __typename items { text } ...egdsPriceUnorderedList ...egdsOrderedList } }  fragment additionalInformationPopoverGridSection on AdditionalInformationPopoverGridSection { subSections { header { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } items { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } enrichedValue { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } } }  fragment additionalInformationPopoverSection on AdditionalInformationPopoverSection { __typename ...additionalInformationPopoverTextSection ...additionalInformationPopoverListSection ...additionalInformationPopoverGridSection }  fragment additionalInformationPopover on AdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } secondaries enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment priceLineHeading on PriceLineHeading { primary additionalInfo { __typename ...additionalInformationPopover } icon { __typename ...icon } size }  fragment pricePresentationAdditionalInformationPopover on PricePresentationAdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsStackedDialogFooter on EGDSStackedDialogFooter { buttons { __typename ...egdsButton } }  fragment egdsDialogFooter on EGDSDialogFooter { __typename ...egdsStackedDialogFooter }  fragment pricePresentationAdditionalInformationDialog on PricePresentationAdditionalInformationDialog { closeAnalytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } footer { __typename ...egdsDialogFooter } icon { __typename ...icon } openAnalytics { __typename ...clientSideAnalytics } }  fragment priceLineText on PriceLineText { primary theme weight additionalInfo { __typename ...additionalInformationPopover } additionalInformation { __typename ...pricePresentationAdditionalInformationPopover ...pricePresentationAdditionalInformationDialog } graphic { __typename ...UIGraphicFragment } icon { __typename ...icon } }  fragment APIIcon on Icon { __typename description id iconSize: size theme title token withBackground }  fragment priceLineBadge on PriceLineBadge { badge { __typename accessibility egdsElementId size text theme graphic { __typename ...APIIcon ...mark } } }  fragment inlinePriceLineText on InlinePriceLineText { inlineItems { __typename ...priceLineText } }  fragment pricePresentationLineItemMessage on PricePresentationLineItemMessage { __typename ...priceLineHeading ...priceLineText ...priceLineBadge ...inlinePriceLineText }  fragment pricePresentationLineItemEntry on PricePresentationLineItemEntry { primaryMessage { __typename ...pricePresentationLineItemMessage } secondaryMessages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationLineItem on PricePresentationLineItem { name { __typename ...pricePresentationLineItemEntry } enrichedValue { __typename ...pricePresentationLineItemEntry } }  fragment pricePresentationSubSection on PricePresentationSubSection { header { __typename ...pricePresentationLineItem } items { __typename ...pricePresentationLineItem } }  fragment pricePresentationSection on PricePresentationSection { header { __typename ...pricePresentationLineItem } subSections { __typename ...pricePresentationSubSection } }  fragment pricePresentationFooter on PricePresentationFooter { header messages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationTitle on PricePresentationTitle { primary }  fragment pricePresentation on PricePresentation { header { primary } sections { __typename ...pricePresentationSection } footer { __typename ...pricePresentationFooter } title { __typename ...pricePresentationTitle } }  fragment insurtechPricePresentationDialogContent on InsurtechPricePresentationDialogContent { priceDetails { __typename ...pricePresentation } }  fragment insurtechBasicRadioButton on InsurtechBasicRadioButton { item { __typename ...egdsRadioButton } action { __typename ...insurtechActionFragment } }  fragment insurtechResidencyRadioGroup on InsurtechResidencyRadioGroup { options { __typename ...insurtechBasicRadioButton } }  fragment insurtechResidencyDialogContent on InsurtechResidencyDialogContent { disclaimer header residency { __typename ...insurtechResidencyRadioGroup } }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment insurtechBasicSelectButton on InsurtechBasicSelectButton { item { __typename ...egdsBasicOption } action { __typename ...insurtechActionFragment } }  fragment insurtechBasicSelectGroup on InsurtechBasicSelectGroup { id optionResidency: options { __typename ...insurtechBasicSelectButton } }  fragment insurtechResidencySelectGroupTemplate on InsurtechResidencySelectGroupTemplate { disclaimer headingTemplate: heading id residency { __typename ...insurtechBasicSelectGroup } }  fragment insurtechBenefitDialogHeading on InsurtechBenefitDialogHeading { graphic { __typename ...InsurtechUIGraphic } header subHeader { __typename ...UpfunnelInsurtechSpannableText } }  fragment insurtechDialogBasicHeading on InsurtechDialogBasicHeading { heading }  fragment insurtechDialogHeading on InsurtechDialogHeading { __typename ...insurtechBenefitDialogHeading ...insurtechDialogBasicHeading }  fragment insurtechActionDialogFooter on InsurtechActionDialogFooter { __typename actions { __typename ... on EGDSStandardLink { action { target resource { value } analytics { __typename ...clientSideAnalytics } accessibility } disabled size text } ... on UIPrimaryButton { analytics { __typename ...clientSideAnalytics } accessibility primary disabled } ...insurtechTertiaryButtonFragment ...insurtechSecondaryButtonFragment ...insurtechPrimaryButtonFragment } }  fragment insurtechSelectionButtonFooter on InsurtechSelectionButtonFooter { selectionSection { __typename ...insurtechSelectionButtonSection } }  fragment insurtechSelectionFooter on InsurtechSelectionFooter { selectionSection { __typename ...insurtechSelectionSection } }  fragment insurtechDialog on InsurtechDialog { __typename dialog { __typename ...egdsFullScreenDialog ...insurtechEgdsActionDialog } dialogContent { __typename ...insurtechBenefitDialogContent ...insurtechHeadingTextDialog ...insurtechLearnMoreDialogContent ...insurtechTextDialog ...insurtechPricePresentationDialogContent ...insurtechResidencyDialogContent ...insurtechResidencySelectGroupTemplate } dialogHeading { __typename ...insurtechDialogHeading } dialogFooter { __typename ...insurtechActionDialogFooter ...insurtechSelectionButtonFooter ...insurtechSelectionFooter } dialogId onDisplayAnalytics { __typename ...clientSideAnalytics } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } sheetType }  fragment uisPrimeMessages on ClientSideAnalytics { uisPrimeMessages { messageContent schemaName } }  fragment shoppingSortAndFilterAction on ShoppingSortAndFilterAction { actionType accessibility analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } }  fragment uiToolbar on UIToolbar { primary actions { primary { primary accessibility action { __typename ...shoppingSortAndFilterAction } analytics { __typename ...clientSideAnalytics } } secondaries { primary disabled action { __typename ...shoppingSortAndFilterAction } } } }  fragment insurtechUrgencySection on InsurtechUrgencySection { analytics { __typename ... on InsurtechAnalyticsData { __typename ...insurtechClickstreamAnalytics } } graphic { __typename ...InsurtechUIGraphic } message { __typename ...egdsStylizedText } }  fragment insurtechModuleHeading on InsurtechModuleHeading { graphic { __typename ...UIGraphicFragment } heading subHeading additionalInfo { __typename ...insurtechSpannableText } }  fragment insurtechPriceSummary on InsurtechPriceSummary { priceSummaryId price { __typename ... on InsurtechSpannableText { contents { __typename ...insurancePricePresentation } } } primaryAction { __typename ...insurtechButtonFragment } dialogTrigger { __typename ...insurtechExperienceDialogTrigger } }  fragment insurtechPageLevelInfoFragment on InsurtechPageLevelInfo { banners { __typename ...insurtechBanner } dialogs { __typename ...insurtechDialog } toolbar { __typename ...uiToolbar } urgencySection { __typename ...insurtechUrgencySection } insuranceContinuationToken heading { __typename ...insurtechModuleHeading } priceSummaries { __typename ...insurtechPriceSummary } redirectionUrl }  fragment egdsInsurtechExpandoCard on EGDSExpandoCard { expanded collapsedLabel expandedLabel collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsInsurtechImageCard on EGDSImageCard { description image { __typename ...image } title }  fragment egdsBasicSectionHeading on EGDSBasicSectionHeading { heading { __typename ...egdsHeading } subheading graphic { __typename ...UIGraphicFragment } }  fragment insurtechBreakupLineItemFragment on InsurtechBreakupLineItem { primary secondary graphic { __typename ...UIGraphicFragment } }  fragment insurtechBreakupSectionFragment on InsurtechBreakupSection { title content { __typename ...insurtechBreakupLineItemFragment } }  fragment insurtechPrimaryProductDetails on InsurtechPrimaryProductDetails { expando { __typename ...egdsInsurtechExpandoCard } productSummary { __typename ...egdsInsurtechImageCard } header { __typename ...egdsBasicSectionHeading } productSections { __typename ...insurtechBreakupSectionFragment } }  fragment InsurtechResidencySectionFragment on InsurtechResidencySection { __typename ...UpfunnelInsurtechSpannableText }  fragment InsurtechResidencyModuleFragment on InsurtechResidencyModule { heading errorMessage residencyDetails { __typename ...InsurtechResidencySectionFragment } graphic { __typename ...UIGraphicFragment } residencyNotAvailable { __typename ...insurtechBanner } content { __typename ...insurtechTextWrapperElement } egClickstreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } toolTip { __typename ...insurtechExperienceDialogTrigger } }  fragment InsurtechShoppingOffersEGDSCarouselFragment on EGDSCarousel { carouselId }  fragment insurtechShoppingModuleDisclaimerFooter on InsurtechShoppingModuleDisclaimerFooter { content { __typename ...insurtechTextWrapperElement } disclaimer }  fragment insurtechShoppingModuleSelectionButtonFooter on InsurtechShoppingModuleSelectionButtonFooter { content { __typename ...insurtechTextWrapperElement } selectionSection { __typename ...insurtechSelectionButtonSection } }  fragment insurtechShoppingModuleSelectionFooter on InsurtechShoppingModuleSelectionFooter { content { __typename ...insurtechTextWrapperElement } selectionSection { __typename ...insurtechSelectionSection } }  fragment insurtechShoppingModuleFooter on InsurtechShoppingModuleFooter { __typename ...insurtechShoppingModuleDisclaimerFooter ...insurtechShoppingModuleSelectionButtonFooter ...insurtechShoppingModuleSelectionFooter }  fragment postPurchaseInsurtechShoppingModule on InsurtechShoppingModule { id messageInfo { name value } heading { __typename ...insurtechModuleHeading } content { __typename ... on InsurtechShoppingModuleSection { __typename ...insurtechBenefitSection } } footer { __typename ...insurtechShoppingModuleFooter } displayAnalytics { __typename ...clientSideAnalytics } }  fragment InsurtechStandardLinkListFragment on InsurtechStandardLinkList { links { __typename ...egdsStandardLink } }  fragment InsurtechInfoSectionFragment on InsurtechInfoSection { links { __typename ...InsurtechStandardLinkListFragment } text { __typename ...UpfunnelInsurtechSpannableText } graphic { __typename ...InsurtechUIGraphic } }  fragment insurtechShoppingStaticCard on InsurtechShoppingStaticCard { id price { __typename ...insurancePricePresentation } staticCardHeading: heading { __typename ...insurtechModuleHeading } staticCardContent: content { __typename ...insurtechBenefitSection } staticCardFooter: footer { __typename ...InsurtechInfoSectionFragment } displayAnalytics { __typename ...clientSideAnalytics } }  fragment InsurtechShoppingOffersFragment on InsurtechShoppingOffers { carousel { __typename ...InsurtechShoppingOffersEGDSCarouselFragment } items { __typename ... on InsurtechShoppingModule { __typename ...postPurchaseInsurtechShoppingModule } ... on InsurtechShoppingStaticCard { __typename ...insurtechShoppingStaticCard } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Luu/b$d;", "Lma/y0$a;", "Luu/b$g;", "insurtechShopping", "<init>", "(Luu/b$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Luu/b$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luu/b$g;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechShopping insurtechShopping;

        public Data(@NotNull InsurtechShopping insurtechShopping) {
            Intrinsics.checkNotNullParameter(insurtechShopping, "insurtechShopping");
            this.insurtechShopping = insurtechShopping;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechShopping getInsurtechShopping() {
            return this.insurtechShopping;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.insurtechShopping, ((Data) other).insurtechShopping);
        }

        public int hashCode() {
            return this.insurtechShopping.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(insurtechShopping=" + this.insurtechShopping + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$e;", "", "", "__typename", "Lnu/v;", "insurtechCustomError", "<init>", "(Ljava/lang/String;Lnu/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/v;", "()Lnu/v;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$e, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechCustomError insurtechCustomError;

        public Error(@NotNull String __typename, @NotNull InsurtechCustomError insurtechCustomError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechCustomError, "insurtechCustomError");
            this.__typename = __typename;
            this.insurtechCustomError = insurtechCustomError;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechCustomError getInsurtechCustomError() {
            return this.insurtechCustomError;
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
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.__typename, error.__typename) && Intrinsics.m123810e(this.insurtechCustomError, error.insurtechCustomError);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechCustomError.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(__typename=" + this.__typename + ", insurtechCustomError=" + this.insurtechCustomError + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$f;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$f, reason: from toString */
    public static final /* data */ class ForceChoice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public ForceChoice(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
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
            if (!(other instanceof ForceChoice)) {
                return false;
            }
            ForceChoice forceChoice = (ForceChoice) other;
            return Intrinsics.m123810e(this.__typename, forceChoice.__typename) && Intrinsics.m123810e(this.egdsStylizedText, forceChoice.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ForceChoice(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,¨\u0006-"}, m122960d2 = {"Luu/b$g;", "", "", "Luu/b$e;", "error", "Luu/b$i;", "pageLevelInfo", "Luu/b$j;", "priceSummary", "Luu/b$k;", "primaryProductDetails", "Luu/b$m;", "shoppingCarousel", "Luu/b$n;", "testimonial", "<init>", "(Ljava/util/List;Luu/b$i;Luu/b$j;Luu/b$k;Luu/b$m;Luu/b$n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Luu/b$i;", "()Luu/b$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luu/b$j;", "()Luu/b$j;", "d", "Luu/b$k;", "()Luu/b$k;", "e", "Luu/b$m;", "()Luu/b$m;", PhoneLaunchActivity.TAG, "Luu/b$n;", "()Luu/b$n;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$g, reason: from toString */
    public static final /* data */ class InsurtechShopping {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Error> error;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PageLevelInfo pageLevelInfo;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PriceSummary priceSummary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PrimaryProductDetails primaryProductDetails;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ShoppingCarousel shoppingCarousel;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Testimonial testimonial;

        public InsurtechShopping(@NotNull List<Error> error, PageLevelInfo pageLevelInfo, PriceSummary priceSummary, PrimaryProductDetails primaryProductDetails, ShoppingCarousel shoppingCarousel, Testimonial testimonial) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
            this.pageLevelInfo = pageLevelInfo;
            this.priceSummary = priceSummary;
            this.primaryProductDetails = primaryProductDetails;
            this.shoppingCarousel = shoppingCarousel;
            this.testimonial = testimonial;
        }

        @NotNull
        /* renamed from: a */
        public final List<Error> m239538a() {
            return this.error;
        }

        /* renamed from: b, reason: from getter */
        public final PageLevelInfo getPageLevelInfo() {
            return this.pageLevelInfo;
        }

        /* renamed from: c, reason: from getter */
        public final PriceSummary getPriceSummary() {
            return this.priceSummary;
        }

        /* renamed from: d, reason: from getter */
        public final PrimaryProductDetails getPrimaryProductDetails() {
            return this.primaryProductDetails;
        }

        /* renamed from: e, reason: from getter */
        public final ShoppingCarousel getShoppingCarousel() {
            return this.shoppingCarousel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InsurtechShopping)) {
                return false;
            }
            InsurtechShopping insurtechShopping = (InsurtechShopping) other;
            return Intrinsics.m123810e(this.error, insurtechShopping.error) && Intrinsics.m123810e(this.pageLevelInfo, insurtechShopping.pageLevelInfo) && Intrinsics.m123810e(this.priceSummary, insurtechShopping.priceSummary) && Intrinsics.m123810e(this.primaryProductDetails, insurtechShopping.primaryProductDetails) && Intrinsics.m123810e(this.shoppingCarousel, insurtechShopping.shoppingCarousel) && Intrinsics.m123810e(this.testimonial, insurtechShopping.testimonial);
        }

        /* renamed from: f, reason: from getter */
        public final Testimonial getTestimonial() {
            return this.testimonial;
        }

        public int hashCode() {
            int iHashCode = this.error.hashCode() * 31;
            PageLevelInfo pageLevelInfo = this.pageLevelInfo;
            int iHashCode2 = (iHashCode + (pageLevelInfo == null ? 0 : pageLevelInfo.hashCode())) * 31;
            PriceSummary priceSummary = this.priceSummary;
            int iHashCode3 = (iHashCode2 + (priceSummary == null ? 0 : priceSummary.hashCode())) * 31;
            PrimaryProductDetails primaryProductDetails = this.primaryProductDetails;
            int iHashCode4 = (iHashCode3 + (primaryProductDetails == null ? 0 : primaryProductDetails.hashCode())) * 31;
            ShoppingCarousel shoppingCarousel = this.shoppingCarousel;
            int iHashCode5 = (iHashCode4 + (shoppingCarousel == null ? 0 : shoppingCarousel.hashCode())) * 31;
            Testimonial testimonial = this.testimonial;
            return iHashCode5 + (testimonial != null ? testimonial.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InsurtechShopping(error=" + this.error + ", pageLevelInfo=" + this.pageLevelInfo + ", priceSummary=" + this.priceSummary + ", primaryProductDetails=" + this.primaryProductDetails + ", shoppingCarousel=" + this.shoppingCarousel + ", testimonial=" + this.testimonial + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b\u001b\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b\"\u0010&¨\u0006'"}, m122960d2 = {"Luu/b$h;", "", "Luu/b$a;", "analytics", "", "heading", "Luu/b$l;", "residencySection", "disclaimer", "Luu/b$b;", "carousel", "Luu/b$f;", "forceChoice", "<init>", "(Luu/b$a;Ljava/lang/String;Luu/b$l;Ljava/lang/String;Luu/b$b;Luu/b$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luu/b$a;", "()Luu/b$a;", "b", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luu/b$l;", PhoneLaunchActivity.TAG, "()Luu/b$l;", "d", "Luu/b$b;", "()Luu/b$b;", "Luu/b$f;", "()Luu/b$f;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$h, reason: from toString */
    public static final /* data */ class OnInsurtechShoppingCarouselSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ResidencySection residencySection;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String disclaimer;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Carousel carousel;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ForceChoice forceChoice;

        public OnInsurtechShoppingCarouselSection(Analytics analytics, String str, ResidencySection residencySection, String str2, @NotNull Carousel carousel, ForceChoice forceChoice) {
            Intrinsics.checkNotNullParameter(carousel, "carousel");
            this.analytics = analytics;
            this.heading = str;
            this.residencySection = residencySection;
            this.disclaimer = str2;
            this.carousel = carousel;
            this.forceChoice = forceChoice;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Carousel getCarousel() {
            return this.carousel;
        }

        /* renamed from: c, reason: from getter */
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        /* renamed from: d, reason: from getter */
        public final ForceChoice getForceChoice() {
            return this.forceChoice;
        }

        /* renamed from: e, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnInsurtechShoppingCarouselSection)) {
                return false;
            }
            OnInsurtechShoppingCarouselSection onInsurtechShoppingCarouselSection = (OnInsurtechShoppingCarouselSection) other;
            return Intrinsics.m123810e(this.analytics, onInsurtechShoppingCarouselSection.analytics) && Intrinsics.m123810e(this.heading, onInsurtechShoppingCarouselSection.heading) && Intrinsics.m123810e(this.residencySection, onInsurtechShoppingCarouselSection.residencySection) && Intrinsics.m123810e(this.disclaimer, onInsurtechShoppingCarouselSection.disclaimer) && Intrinsics.m123810e(this.carousel, onInsurtechShoppingCarouselSection.carousel) && Intrinsics.m123810e(this.forceChoice, onInsurtechShoppingCarouselSection.forceChoice);
        }

        /* renamed from: f, reason: from getter */
        public final ResidencySection getResidencySection() {
            return this.residencySection;
        }

        public int hashCode() {
            Analytics analytics = this.analytics;
            int iHashCode = (analytics == null ? 0 : analytics.hashCode()) * 31;
            String str = this.heading;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ResidencySection residencySection = this.residencySection;
            int iHashCode3 = (iHashCode2 + (residencySection == null ? 0 : residencySection.hashCode())) * 31;
            String str2 = this.disclaimer;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.carousel.hashCode()) * 31;
            ForceChoice forceChoice = this.forceChoice;
            return iHashCode4 + (forceChoice != null ? forceChoice.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnInsurtechShoppingCarouselSection(analytics=" + this.analytics + ", heading=" + this.heading + ", residencySection=" + this.residencySection + ", disclaimer=" + this.disclaimer + ", carousel=" + this.carousel + ", forceChoice=" + this.forceChoice + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$i;", "", "", "__typename", "Lku/q4;", "insurtechPageLevelInfoFragment", "<init>", "(Ljava/lang/String;Lku/q4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/q4;", "()Lku/q4;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$i, reason: from toString */
    public static final /* data */ class PageLevelInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;

        public PageLevelInfo(@NotNull String __typename, @NotNull InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechPageLevelInfoFragment, "insurtechPageLevelInfoFragment");
            this.__typename = __typename;
            this.insurtechPageLevelInfoFragment = insurtechPageLevelInfoFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechPageLevelInfoFragment getInsurtechPageLevelInfoFragment() {
            return this.insurtechPageLevelInfoFragment;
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
            if (!(other instanceof PageLevelInfo)) {
                return false;
            }
            PageLevelInfo pageLevelInfo = (PageLevelInfo) other;
            return Intrinsics.m123810e(this.__typename, pageLevelInfo.__typename) && Intrinsics.m123810e(this.insurtechPageLevelInfoFragment, pageLevelInfo.insurtechPageLevelInfoFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechPageLevelInfoFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PageLevelInfo(__typename=" + this.__typename + ", insurtechPageLevelInfoFragment=" + this.insurtechPageLevelInfoFragment + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$j;", "", "", "__typename", "Lku/i5;", "insurtechPriceSummary", "<init>", "(Ljava/lang/String;Lku/i5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/i5;", "()Lku/i5;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$j, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechPriceSummary insurtechPriceSummary;

        public PriceSummary(@NotNull String __typename, @NotNull InsurtechPriceSummary insurtechPriceSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechPriceSummary, "insurtechPriceSummary");
            this.__typename = __typename;
            this.insurtechPriceSummary = insurtechPriceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechPriceSummary getInsurtechPriceSummary() {
            return this.insurtechPriceSummary;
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
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.__typename, priceSummary.__typename) && Intrinsics.m123810e(this.insurtechPriceSummary, priceSummary.insurtechPriceSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechPriceSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceSummary(__typename=" + this.__typename + ", insurtechPriceSummary=" + this.insurtechPriceSummary + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$k;", "", "", "__typename", "Lwu/t;", "insurtechPrimaryProductDetails", "<init>", "(Ljava/lang/String;Lwu/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwu/t;", "()Lwu/t;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$k, reason: from toString */
    public static final /* data */ class PrimaryProductDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechPrimaryProductDetails insurtechPrimaryProductDetails;

        public PrimaryProductDetails(@NotNull String __typename, @NotNull InsurtechPrimaryProductDetails insurtechPrimaryProductDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechPrimaryProductDetails, "insurtechPrimaryProductDetails");
            this.__typename = __typename;
            this.insurtechPrimaryProductDetails = insurtechPrimaryProductDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechPrimaryProductDetails getInsurtechPrimaryProductDetails() {
            return this.insurtechPrimaryProductDetails;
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
            if (!(other instanceof PrimaryProductDetails)) {
                return false;
            }
            PrimaryProductDetails primaryProductDetails = (PrimaryProductDetails) other;
            return Intrinsics.m123810e(this.__typename, primaryProductDetails.__typename) && Intrinsics.m123810e(this.insurtechPrimaryProductDetails, primaryProductDetails.insurtechPrimaryProductDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechPrimaryProductDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryProductDetails(__typename=" + this.__typename + ", insurtechPrimaryProductDetails=" + this.insurtechPrimaryProductDetails + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$l;", "", "", "__typename", "Lku/o6;", "insurtechResidencyModuleFragment", "<init>", "(Ljava/lang/String;Lku/o6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/o6;", "()Lku/o6;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$l, reason: from toString */
    public static final /* data */ class ResidencySection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechResidencyModuleFragment insurtechResidencyModuleFragment;

        public ResidencySection(@NotNull String __typename, @NotNull InsurtechResidencyModuleFragment insurtechResidencyModuleFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechResidencyModuleFragment, "insurtechResidencyModuleFragment");
            this.__typename = __typename;
            this.insurtechResidencyModuleFragment = insurtechResidencyModuleFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechResidencyModuleFragment getInsurtechResidencyModuleFragment() {
            return this.insurtechResidencyModuleFragment;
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
            if (!(other instanceof ResidencySection)) {
                return false;
            }
            ResidencySection residencySection = (ResidencySection) other;
            return Intrinsics.m123810e(this.__typename, residencySection.__typename) && Intrinsics.m123810e(this.insurtechResidencyModuleFragment, residencySection.insurtechResidencyModuleFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechResidencyModuleFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResidencySection(__typename=" + this.__typename + ", insurtechResidencyModuleFragment=" + this.insurtechResidencyModuleFragment + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$m;", "", "", "__typename", "Luu/b$h;", "onInsurtechShoppingCarouselSection", "<init>", "(Ljava/lang/String;Luu/b$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luu/b$h;", "()Luu/b$h;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$m, reason: from toString */
    public static final /* data */ class ShoppingCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnInsurtechShoppingCarouselSection onInsurtechShoppingCarouselSection;

        public ShoppingCarousel(@NotNull String __typename, @NotNull OnInsurtechShoppingCarouselSection onInsurtechShoppingCarouselSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onInsurtechShoppingCarouselSection, "onInsurtechShoppingCarouselSection");
            this.__typename = __typename;
            this.onInsurtechShoppingCarouselSection = onInsurtechShoppingCarouselSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnInsurtechShoppingCarouselSection getOnInsurtechShoppingCarouselSection() {
            return this.onInsurtechShoppingCarouselSection;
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
            if (!(other instanceof ShoppingCarousel)) {
                return false;
            }
            ShoppingCarousel shoppingCarousel = (ShoppingCarousel) other;
            return Intrinsics.m123810e(this.__typename, shoppingCarousel.__typename) && Intrinsics.m123810e(this.onInsurtechShoppingCarouselSection, shoppingCarousel.onInsurtechShoppingCarouselSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onInsurtechShoppingCarouselSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingCarousel(__typename=" + this.__typename + ", onInsurtechShoppingCarouselSection=" + this.onInsurtechShoppingCarouselSection + ")";
        }
    }

    /* compiled from: PostPurchaseInsurtechShoppingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luu/b$n;", "", "", "__typename", "Lku/na;", "insurtechTestimonialFragment", "<init>", "(Ljava/lang/String;Lku/na;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/na;", "()Lku/na;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uu.b$n, reason: from toString */
    public static final /* data */ class Testimonial {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechTestimonialFragment insurtechTestimonialFragment;

        public Testimonial(@NotNull String __typename, @NotNull InsurtechTestimonialFragment insurtechTestimonialFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechTestimonialFragment, "insurtechTestimonialFragment");
            this.__typename = __typename;
            this.insurtechTestimonialFragment = insurtechTestimonialFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechTestimonialFragment getInsurtechTestimonialFragment() {
            return this.insurtechTestimonialFragment;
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
            if (!(other instanceof Testimonial)) {
                return false;
            }
            Testimonial testimonial = (Testimonial) other;
            return Intrinsics.m123810e(this.__typename, testimonial.__typename) && Intrinsics.m123810e(this.insurtechTestimonialFragment, testimonial.insurtechTestimonialFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechTestimonialFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Testimonial(__typename=" + this.__typename + ", insurtechTestimonialFragment=" + this.insurtechTestimonialFragment + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PostPurchaseInsurtechShoppingQuery(@NotNull ContextInput context, @NotNull InsurTechComponentPlacementInput placement, @NotNull InsurtechShoppingCriteriaInput shoppingCriteria, @NotNull AbstractC46506w0<? extends vv1> insurtechViewType, @NotNull AbstractC46506w0<InsurtechMetadataInput> metadata) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(shoppingCriteria, "shoppingCriteria");
        Intrinsics.checkNotNullParameter(insurtechViewType, "insurtechViewType");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.context = context;
        this.placement = placement;
        this.shoppingCriteria = shoppingCriteria;
        this.insurtechViewType = insurtechViewType;
        this.metadata = metadata;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C78345i.f320927a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<vv1> m239524b() {
        return this.insurtechViewType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<InsurtechMetadataInput> m239525c() {
        return this.metadata;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InsurTechComponentPlacementInput getPlacement() {
        return this.placement;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m239532a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final InsurtechShoppingCriteriaInput getShoppingCriteria() {
        return this.shoppingCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPurchaseInsurtechShoppingQuery)) {
            return false;
        }
        PostPurchaseInsurtechShoppingQuery postPurchaseInsurtechShoppingQuery = (PostPurchaseInsurtechShoppingQuery) other;
        return Intrinsics.m123810e(this.context, postPurchaseInsurtechShoppingQuery.context) && Intrinsics.m123810e(this.placement, postPurchaseInsurtechShoppingQuery.placement) && Intrinsics.m123810e(this.shoppingCriteria, postPurchaseInsurtechShoppingQuery.shoppingCriteria) && Intrinsics.m123810e(this.insurtechViewType, postPurchaseInsurtechShoppingQuery.insurtechViewType) && Intrinsics.m123810e(this.metadata, postPurchaseInsurtechShoppingQuery.metadata);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.placement.hashCode()) * 31) + this.shoppingCriteria.hashCode()) * 31) + this.insurtechViewType.hashCode()) * 31) + this.metadata.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "0212bf395263b470acd53336dee5d9ee66c6e7705ed8361959b0044edeba3986";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PostPurchaseInsurtechShopping";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C86110b.f355227a.m270372a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C78356t.f320960a.m246117a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PostPurchaseInsurtechShoppingQuery(context=" + this.context + ", placement=" + this.placement + ", shoppingCriteria=" + this.shoppingCriteria + ", insurtechViewType=" + this.insurtechViewType + ", metadata=" + this.metadata + ")";
    }
}
