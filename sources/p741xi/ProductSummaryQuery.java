package p741xi;

import bj.C6618a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductSummaryInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p777yi.C85485b;
import p777yi.C85490g;
import p812zi.ProductAmenitiesSection;
import p812zi.ProductAttributesSection;
import p812zi.ProductBenefitsSection;
import p812zi.ProductDetailsHeader;
import p812zi.ProductPoliciesSection;
import p812zi.ProductSupplierSection;
import p812zi.ProductTravelScheduleSection;
import qa.InterfaceC62145g;

/* compiled from: ProductSummaryQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007+,-.%/(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00060"}, m122960d2 = {"Lxi/a;", "Lma/y0;", "Lxi/a$c;", "Lmd0/u40;", "context", "Lmd0/vy2;", "productSummaryInput", "<init>", "(Lmd0/u40;Lmd0/vy2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/vy2;", "()Lmd0/vy2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", PhoneLaunchActivity.TAG, "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ProductSummaryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f342603d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductSummaryInput productSummaryInput;

    /* compiled from: ProductSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b$\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b'\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, m122960d2 = {"Lxi/a$a;", "", "", "__typename", "Lzi/a;", "productAmenitiesSection", "Lzi/e;", "productAttributesSection", "Lzi/l;", "productBenefitsSection", "Lzi/z;", "productPoliciesSection", "Lzi/f0;", "productSupplierSection", "Lzi/o0;", "productTravelScheduleSection", "<init>", "(Ljava/lang/String;Lzi/a;Lzi/e;Lzi/l;Lzi/z;Lzi/f0;Lzi/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lzi/a;", "()Lzi/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzi/e;", "()Lzi/e;", "d", "Lzi/l;", "()Lzi/l;", "e", "Lzi/z;", "()Lzi/z;", PhoneLaunchActivity.TAG, "Lzi/f0;", "()Lzi/f0;", "Lzi/o0;", "()Lzi/o0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xi.a$a, reason: from toString */
    public static final /* data */ class Body {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ProductAmenitiesSection productAmenitiesSection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ProductAttributesSection productAttributesSection;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ProductBenefitsSection productBenefitsSection;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ProductPoliciesSection productPoliciesSection;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ProductSupplierSection productSupplierSection;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ProductTravelScheduleSection productTravelScheduleSection;

        public Body(@NotNull String __typename, ProductAmenitiesSection productAmenitiesSection, ProductAttributesSection productAttributesSection, ProductBenefitsSection productBenefitsSection, ProductPoliciesSection productPoliciesSection, ProductSupplierSection productSupplierSection, ProductTravelScheduleSection productTravelScheduleSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.productAmenitiesSection = productAmenitiesSection;
            this.productAttributesSection = productAttributesSection;
            this.productBenefitsSection = productBenefitsSection;
            this.productPoliciesSection = productPoliciesSection;
            this.productSupplierSection = productSupplierSection;
            this.productTravelScheduleSection = productTravelScheduleSection;
        }

        /* renamed from: a, reason: from getter */
        public final ProductAmenitiesSection getProductAmenitiesSection() {
            return this.productAmenitiesSection;
        }

        /* renamed from: b, reason: from getter */
        public final ProductAttributesSection getProductAttributesSection() {
            return this.productAttributesSection;
        }

        /* renamed from: c, reason: from getter */
        public final ProductBenefitsSection getProductBenefitsSection() {
            return this.productBenefitsSection;
        }

        /* renamed from: d, reason: from getter */
        public final ProductPoliciesSection getProductPoliciesSection() {
            return this.productPoliciesSection;
        }

        /* renamed from: e, reason: from getter */
        public final ProductSupplierSection getProductSupplierSection() {
            return this.productSupplierSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.m123810e(this.__typename, body.__typename) && Intrinsics.m123810e(this.productAmenitiesSection, body.productAmenitiesSection) && Intrinsics.m123810e(this.productAttributesSection, body.productAttributesSection) && Intrinsics.m123810e(this.productBenefitsSection, body.productBenefitsSection) && Intrinsics.m123810e(this.productPoliciesSection, body.productPoliciesSection) && Intrinsics.m123810e(this.productSupplierSection, body.productSupplierSection) && Intrinsics.m123810e(this.productTravelScheduleSection, body.productTravelScheduleSection);
        }

        /* renamed from: f, reason: from getter */
        public final ProductTravelScheduleSection getProductTravelScheduleSection() {
            return this.productTravelScheduleSection;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ProductAmenitiesSection productAmenitiesSection = this.productAmenitiesSection;
            int iHashCode2 = (iHashCode + (productAmenitiesSection == null ? 0 : productAmenitiesSection.hashCode())) * 31;
            ProductAttributesSection productAttributesSection = this.productAttributesSection;
            int iHashCode3 = (iHashCode2 + (productAttributesSection == null ? 0 : productAttributesSection.hashCode())) * 31;
            ProductBenefitsSection productBenefitsSection = this.productBenefitsSection;
            int iHashCode4 = (iHashCode3 + (productBenefitsSection == null ? 0 : productBenefitsSection.hashCode())) * 31;
            ProductPoliciesSection productPoliciesSection = this.productPoliciesSection;
            int iHashCode5 = (iHashCode4 + (productPoliciesSection == null ? 0 : productPoliciesSection.hashCode())) * 31;
            ProductSupplierSection productSupplierSection = this.productSupplierSection;
            int iHashCode6 = (iHashCode5 + (productSupplierSection == null ? 0 : productSupplierSection.hashCode())) * 31;
            ProductTravelScheduleSection productTravelScheduleSection = this.productTravelScheduleSection;
            return iHashCode6 + (productTravelScheduleSection != null ? productTravelScheduleSection.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Body(__typename=" + this.__typename + ", productAmenitiesSection=" + this.productAmenitiesSection + ", productAttributesSection=" + this.productAttributesSection + ", productBenefitsSection=" + this.productBenefitsSection + ", productPoliciesSection=" + this.productPoliciesSection + ", productSupplierSection=" + this.productSupplierSection + ", productTravelScheduleSection=" + this.productTravelScheduleSection + ")";
        }
    }

    /* compiled from: ProductSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lxi/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xi.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m262072a() {
            return "query ProductSummary($context: ContextInput!, $productSummaryInput: ProductSummaryInput!) { productSummary(context: $context, productSummaryInput: $productSummaryInput) { header { __typename ...productDetailsHeader } elements { __typename ...productAmenitiesSection ...productAttributesSection ...productBenefitsSection ...productPoliciesSection ...productSupplierSection ...productTravelScheduleSection } body { __typename ...productAmenitiesSection ...productAttributesSection ...productBenefitsSection ...productPoliciesSection ...productSupplierSection ...productTravelScheduleSection } footer { __typename ...productAmenitiesSection ...productAttributesSection ...productBenefitsSection ...productPoliciesSection ...productSupplierSection ...productTravelScheduleSection } } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment productBadge on ProductBadge { __typename ... on EGDSLoyaltyBadge { __typename ...egdsLoyaltyBadge } ... on EGDSStandardBadge { __typename ...egdsStandardBadge } }  fragment productDetailsHeader on ProductDetailsHeader { heading { __typename ...egdsHeading } headerImage { aspectRatio description url width } badges { __typename ...productBadge } description ratingSummary { accessibilityLabel primary secondary supportingMessages { __typename ... on EGDSPlainText { text } } theme icon { __typename ...icon } } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsTextIconListFragment on EGDSTextIconList { listItems { text style icon { __typename ...icon } } textIconListSize: size }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment productAmenitiesSection on ProductAmenitiesSection { elementID title { __typename ...egdsStylizedText } list { __typename ...egdsBulletedList ...egdsOrderedList ...egdsTextIconListFragment ...egdsUnorderedList } }  fragment productSummaryNestedLevelOneStandardListItem on EGDSNestedLevelOneIconListItem { style text icon { __typename ...icon } }  fragment productTextIconList on EGDSTextIconList { egdsElementId size listItems { egdsElementId text style subText icon { __typename ...icon } nestedLevelOneList { items { __typename ...egdsNestedLevelOneStandardListItem ...productSummaryNestedLevelOneStandardListItem } size type } } }  fragment productAttributesSection on ProductAttributesSection { elementID attributes { __typename ...productTextIconList } }  fragment egdsTextListItem on EGDSTextListItem { __typename ...egdsTextStandardListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem }  fragment productBenefitsSection on ProductBenefitsSection { badges { __typename ...egdsStandardBadge } summary { __typename ...egdsTextListItem } benefitBadges { __typename ...productBadge } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsParagraph on EGDSParagraph { text style }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egdsSheet on EGDSSheet { closeAnalytics { __typename ...uisPrimeClientSideAnalytics } sheetType }  fragment closeType on CloseType { __typename ...egdsSheet }  fragment popUpMessage on PopUpMessage { title openAnalytics { __typename ...clientSideAnalytics } content { __typename ...egdsGraphicText ...egdsPlainText ...egdsInlineLink ...egdsParagraph } close { __typename ...closeType } }  fragment productTextInfoSection on ProductTextInfoSection { title { __typename ...egdsStylizedTextFragment } accessibilityText message { __typename ...popUpMessage } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } theme icon { __typename ...icon } }  fragment productPoliciesSection on ProductPoliciesSection { elementID policyDescription details { __typename ...productTextInfoSection } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment productSupplierSection on ProductSupplierSection { elementID description logo { __typename ...image } }  fragment productTravelScheduleSection on ProductTravelScheduleSection { badge { __typename ...egdsStandardBadge } elementID label { __typename ...egdsStylizedText } bulletins { __typename ...productTextInfoSection } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ProductSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lxi/a$c;", "Lma/y0$a;", "Lxi/a$g;", "productSummary", "<init>", "(Lxi/a$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lxi/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxi/a$g;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xi.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ProductSummary productSummary;

        public Data(ProductSummary productSummary) {
            this.productSummary = productSummary;
        }

        /* renamed from: a, reason: from getter */
        public final ProductSummary getProductSummary() {
            return this.productSummary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.productSummary, ((Data) other).productSummary);
        }

        public int hashCode() {
            ProductSummary productSummary = this.productSummary;
            if (productSummary == null) {
                return 0;
            }
            return productSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(productSummary=" + this.productSummary + ")";
        }
    }

    /* compiled from: ProductSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b$\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b'\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, m122960d2 = {"Lxi/a$d;", "", "", "__typename", "Lzi/a;", "productAmenitiesSection", "Lzi/e;", "productAttributesSection", "Lzi/l;", "productBenefitsSection", "Lzi/z;", "productPoliciesSection", "Lzi/f0;", "productSupplierSection", "Lzi/o0;", "productTravelScheduleSection", "<init>", "(Ljava/lang/String;Lzi/a;Lzi/e;Lzi/l;Lzi/z;Lzi/f0;Lzi/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lzi/a;", "()Lzi/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzi/e;", "()Lzi/e;", "d", "Lzi/l;", "()Lzi/l;", "e", "Lzi/z;", "()Lzi/z;", PhoneLaunchActivity.TAG, "Lzi/f0;", "()Lzi/f0;", "Lzi/o0;", "()Lzi/o0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xi.a$d, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ProductAmenitiesSection productAmenitiesSection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ProductAttributesSection productAttributesSection;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ProductBenefitsSection productBenefitsSection;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ProductPoliciesSection productPoliciesSection;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ProductSupplierSection productSupplierSection;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ProductTravelScheduleSection productTravelScheduleSection;

        public Element(@NotNull String __typename, ProductAmenitiesSection productAmenitiesSection, ProductAttributesSection productAttributesSection, ProductBenefitsSection productBenefitsSection, ProductPoliciesSection productPoliciesSection, ProductSupplierSection productSupplierSection, ProductTravelScheduleSection productTravelScheduleSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.productAmenitiesSection = productAmenitiesSection;
            this.productAttributesSection = productAttributesSection;
            this.productBenefitsSection = productBenefitsSection;
            this.productPoliciesSection = productPoliciesSection;
            this.productSupplierSection = productSupplierSection;
            this.productTravelScheduleSection = productTravelScheduleSection;
        }

        /* renamed from: a, reason: from getter */
        public final ProductAmenitiesSection getProductAmenitiesSection() {
            return this.productAmenitiesSection;
        }

        /* renamed from: b, reason: from getter */
        public final ProductAttributesSection getProductAttributesSection() {
            return this.productAttributesSection;
        }

        /* renamed from: c, reason: from getter */
        public final ProductBenefitsSection getProductBenefitsSection() {
            return this.productBenefitsSection;
        }

        /* renamed from: d, reason: from getter */
        public final ProductPoliciesSection getProductPoliciesSection() {
            return this.productPoliciesSection;
        }

        /* renamed from: e, reason: from getter */
        public final ProductSupplierSection getProductSupplierSection() {
            return this.productSupplierSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.productAmenitiesSection, element.productAmenitiesSection) && Intrinsics.m123810e(this.productAttributesSection, element.productAttributesSection) && Intrinsics.m123810e(this.productBenefitsSection, element.productBenefitsSection) && Intrinsics.m123810e(this.productPoliciesSection, element.productPoliciesSection) && Intrinsics.m123810e(this.productSupplierSection, element.productSupplierSection) && Intrinsics.m123810e(this.productTravelScheduleSection, element.productTravelScheduleSection);
        }

        /* renamed from: f, reason: from getter */
        public final ProductTravelScheduleSection getProductTravelScheduleSection() {
            return this.productTravelScheduleSection;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ProductAmenitiesSection productAmenitiesSection = this.productAmenitiesSection;
            int iHashCode2 = (iHashCode + (productAmenitiesSection == null ? 0 : productAmenitiesSection.hashCode())) * 31;
            ProductAttributesSection productAttributesSection = this.productAttributesSection;
            int iHashCode3 = (iHashCode2 + (productAttributesSection == null ? 0 : productAttributesSection.hashCode())) * 31;
            ProductBenefitsSection productBenefitsSection = this.productBenefitsSection;
            int iHashCode4 = (iHashCode3 + (productBenefitsSection == null ? 0 : productBenefitsSection.hashCode())) * 31;
            ProductPoliciesSection productPoliciesSection = this.productPoliciesSection;
            int iHashCode5 = (iHashCode4 + (productPoliciesSection == null ? 0 : productPoliciesSection.hashCode())) * 31;
            ProductSupplierSection productSupplierSection = this.productSupplierSection;
            int iHashCode6 = (iHashCode5 + (productSupplierSection == null ? 0 : productSupplierSection.hashCode())) * 31;
            ProductTravelScheduleSection productTravelScheduleSection = this.productTravelScheduleSection;
            return iHashCode6 + (productTravelScheduleSection != null ? productTravelScheduleSection.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", productAmenitiesSection=" + this.productAmenitiesSection + ", productAttributesSection=" + this.productAttributesSection + ", productBenefitsSection=" + this.productBenefitsSection + ", productPoliciesSection=" + this.productPoliciesSection + ", productSupplierSection=" + this.productSupplierSection + ", productTravelScheduleSection=" + this.productTravelScheduleSection + ")";
        }
    }

    /* compiled from: ProductSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b$\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b'\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, m122960d2 = {"Lxi/a$e;", "", "", "__typename", "Lzi/a;", "productAmenitiesSection", "Lzi/e;", "productAttributesSection", "Lzi/l;", "productBenefitsSection", "Lzi/z;", "productPoliciesSection", "Lzi/f0;", "productSupplierSection", "Lzi/o0;", "productTravelScheduleSection", "<init>", "(Ljava/lang/String;Lzi/a;Lzi/e;Lzi/l;Lzi/z;Lzi/f0;Lzi/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lzi/a;", "()Lzi/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzi/e;", "()Lzi/e;", "d", "Lzi/l;", "()Lzi/l;", "e", "Lzi/z;", "()Lzi/z;", PhoneLaunchActivity.TAG, "Lzi/f0;", "()Lzi/f0;", "Lzi/o0;", "()Lzi/o0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xi.a$e, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ProductAmenitiesSection productAmenitiesSection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ProductAttributesSection productAttributesSection;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ProductBenefitsSection productBenefitsSection;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ProductPoliciesSection productPoliciesSection;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ProductSupplierSection productSupplierSection;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ProductTravelScheduleSection productTravelScheduleSection;

        public Footer(@NotNull String __typename, ProductAmenitiesSection productAmenitiesSection, ProductAttributesSection productAttributesSection, ProductBenefitsSection productBenefitsSection, ProductPoliciesSection productPoliciesSection, ProductSupplierSection productSupplierSection, ProductTravelScheduleSection productTravelScheduleSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.productAmenitiesSection = productAmenitiesSection;
            this.productAttributesSection = productAttributesSection;
            this.productBenefitsSection = productBenefitsSection;
            this.productPoliciesSection = productPoliciesSection;
            this.productSupplierSection = productSupplierSection;
            this.productTravelScheduleSection = productTravelScheduleSection;
        }

        /* renamed from: a, reason: from getter */
        public final ProductAmenitiesSection getProductAmenitiesSection() {
            return this.productAmenitiesSection;
        }

        /* renamed from: b, reason: from getter */
        public final ProductAttributesSection getProductAttributesSection() {
            return this.productAttributesSection;
        }

        /* renamed from: c, reason: from getter */
        public final ProductBenefitsSection getProductBenefitsSection() {
            return this.productBenefitsSection;
        }

        /* renamed from: d, reason: from getter */
        public final ProductPoliciesSection getProductPoliciesSection() {
            return this.productPoliciesSection;
        }

        /* renamed from: e, reason: from getter */
        public final ProductSupplierSection getProductSupplierSection() {
            return this.productSupplierSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.productAmenitiesSection, footer.productAmenitiesSection) && Intrinsics.m123810e(this.productAttributesSection, footer.productAttributesSection) && Intrinsics.m123810e(this.productBenefitsSection, footer.productBenefitsSection) && Intrinsics.m123810e(this.productPoliciesSection, footer.productPoliciesSection) && Intrinsics.m123810e(this.productSupplierSection, footer.productSupplierSection) && Intrinsics.m123810e(this.productTravelScheduleSection, footer.productTravelScheduleSection);
        }

        /* renamed from: f, reason: from getter */
        public final ProductTravelScheduleSection getProductTravelScheduleSection() {
            return this.productTravelScheduleSection;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ProductAmenitiesSection productAmenitiesSection = this.productAmenitiesSection;
            int iHashCode2 = (iHashCode + (productAmenitiesSection == null ? 0 : productAmenitiesSection.hashCode())) * 31;
            ProductAttributesSection productAttributesSection = this.productAttributesSection;
            int iHashCode3 = (iHashCode2 + (productAttributesSection == null ? 0 : productAttributesSection.hashCode())) * 31;
            ProductBenefitsSection productBenefitsSection = this.productBenefitsSection;
            int iHashCode4 = (iHashCode3 + (productBenefitsSection == null ? 0 : productBenefitsSection.hashCode())) * 31;
            ProductPoliciesSection productPoliciesSection = this.productPoliciesSection;
            int iHashCode5 = (iHashCode4 + (productPoliciesSection == null ? 0 : productPoliciesSection.hashCode())) * 31;
            ProductSupplierSection productSupplierSection = this.productSupplierSection;
            int iHashCode6 = (iHashCode5 + (productSupplierSection == null ? 0 : productSupplierSection.hashCode())) * 31;
            ProductTravelScheduleSection productTravelScheduleSection = this.productTravelScheduleSection;
            return iHashCode6 + (productTravelScheduleSection != null ? productTravelScheduleSection.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", productAmenitiesSection=" + this.productAmenitiesSection + ", productAttributesSection=" + this.productAttributesSection + ", productBenefitsSection=" + this.productBenefitsSection + ", productPoliciesSection=" + this.productPoliciesSection + ", productSupplierSection=" + this.productSupplierSection + ", productTravelScheduleSection=" + this.productTravelScheduleSection + ")";
        }
    }

    /* compiled from: ProductSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxi/a$f;", "", "", "__typename", "Lzi/q;", "productDetailsHeader", "<init>", "(Ljava/lang/String;Lzi/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzi/q;", "()Lzi/q;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xi.a$f, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductDetailsHeader productDetailsHeader;

        public Header(@NotNull String __typename, @NotNull ProductDetailsHeader productDetailsHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productDetailsHeader, "productDetailsHeader");
            this.__typename = __typename;
            this.productDetailsHeader = productDetailsHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductDetailsHeader getProductDetailsHeader() {
            return this.productDetailsHeader;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.productDetailsHeader, header.productDetailsHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productDetailsHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", productDetailsHeader=" + this.productDetailsHeader + ")";
        }
    }

    /* compiled from: ProductSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lxi/a$g;", "", "Lxi/a$f;", "header", "", "Lxi/a$d;", "elements", "Lxi/a$a;", "body", "Lxi/a$e;", "footer", "<init>", "(Lxi/a$f;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxi/a$f;", "d", "()Lxi/a$f;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xi.a$g, reason: from toString */
    public static final /* data */ class ProductSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Header header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Element> elements;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Body> body;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Footer> footer;

        public ProductSummary(@NotNull Header header, @NotNull List<Element> elements, List<Body> list, @NotNull List<Footer> footer) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(elements, "elements");
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.header = header;
            this.elements = elements;
            this.body = list;
            this.footer = footer;
        }

        /* renamed from: a */
        public final List<Body> m262090a() {
            return this.body;
        }

        @NotNull
        /* renamed from: b */
        public final List<Element> m262091b() {
            return this.elements;
        }

        @NotNull
        /* renamed from: c */
        public final List<Footer> m262092c() {
            return this.footer;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductSummary)) {
                return false;
            }
            ProductSummary productSummary = (ProductSummary) other;
            return Intrinsics.m123810e(this.header, productSummary.header) && Intrinsics.m123810e(this.elements, productSummary.elements) && Intrinsics.m123810e(this.body, productSummary.body) && Intrinsics.m123810e(this.footer, productSummary.footer);
        }

        public int hashCode() {
            int iHashCode = ((this.header.hashCode() * 31) + this.elements.hashCode()) * 31;
            List<Body> list = this.body;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.footer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductSummary(header=" + this.header + ", elements=" + this.elements + ", body=" + this.body + ", footer=" + this.footer + ")";
        }
    }

    public ProductSummaryQuery(@NotNull ContextInput context, @NotNull ProductSummaryInput productSummaryInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productSummaryInput, "productSummaryInput");
        this.context = context;
        this.productSummaryInput = productSummaryInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C85485b.f352820a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ProductSummaryInput getProductSummaryInput() {
        return this.productSummaryInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m262072a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSummaryQuery)) {
            return false;
        }
        ProductSummaryQuery productSummaryQuery = (ProductSummaryQuery) other;
        return Intrinsics.m123810e(this.context, productSummaryQuery.context) && Intrinsics.m123810e(this.productSummaryInput, productSummaryQuery.productSummaryInput);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.productSummaryInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1f38a0db6c5060fddd8daedf7ad62b698b245e26fe0281a9dd1ce841b25f9658";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ProductSummary";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C6618a.f34773a.m28756a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C85490g.f352835a.m268647a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ProductSummaryQuery(context=" + this.context + ", productSummaryInput=" + this.productSummaryInput + ")";
    }
}
