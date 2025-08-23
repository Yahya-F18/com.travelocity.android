package p188dt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import et.C25608b;
import et.C25614h;
import ge.EgdsIconRating;
import ht.C32972a;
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
import md0.ProductIdentifierInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p214em.ProductSupportingMessage;
import p248ft.ProductAddressDetails;
import p248ft.ProductHeadlineSupportingMessage;
import qa.InterfaceC62145g;

/* compiled from: ProductHeadlineQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\b+,%-./0(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00061"}, m122960d2 = {"Ldt/a;", "Lma/y0;", "Ldt/a$c;", "Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "<init>", "(Lmd0/u40;Lmd0/jx2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/jx2;", "()Lmd0/jx2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "g", "d", "e", "h", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dt.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ProductHeadlineQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f80484d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductIdentifierInput productIdentifier;

    /* compiled from: ProductHeadlineQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldt/a$a;", "", "", "__typename", "Lft/a;", "productAddressDetails", "<init>", "(Ljava/lang/String;Lft/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lft/a;", "()Lft/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt.a$a, reason: from toString */
    public static final /* data */ class AddressDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductAddressDetails productAddressDetails;

        public AddressDetails(@NotNull String __typename, @NotNull ProductAddressDetails productAddressDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productAddressDetails, "productAddressDetails");
            this.__typename = __typename;
            this.productAddressDetails = productAddressDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductAddressDetails getProductAddressDetails() {
            return this.productAddressDetails;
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
            if (!(other instanceof AddressDetails)) {
                return false;
            }
            AddressDetails addressDetails = (AddressDetails) other;
            return Intrinsics.m123810e(this.__typename, addressDetails.__typename) && Intrinsics.m123810e(this.productAddressDetails, addressDetails.productAddressDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productAddressDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddressDetails(__typename=" + this.__typename + ", productAddressDetails=" + this.productAddressDetails + ")";
        }
    }

    /* compiled from: ProductHeadlineQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ldt/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m67679a() {
            return "query ProductHeadline($context: ContextInput!, $productIdentifier: ProductIdentifierInput!) { productHeadline(context: $context, productIdentifier: $productIdentifier) { accessibilityLabel addressDetails { __typename ...productAddressDetails } primary secondary rating { __typename ...egdsIconRating } featuredMessages { __typename ...productSupportingMessage } highlights { __typename ...productHeadlineSupportingMessage } supportingMessages { __typename ...productSupportingMessage } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment shoppingLink on ShoppingLink { actionId text trailingIcon { __typename ...icon } accessibility clickStreamAnalytics __typename }  fragment shoppingProductHeader on ShoppingProductHeader { additionalText icon { __typename ...icon } text subText impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } link { __typename ...shoppingLink } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment mediaItem on ShoppingMediaItem { accessibility media { __typename ...image } }  fragment shoppingActionableIcon on ShoppingActionableIcon { actionId icon { __typename ...icon } }  fragment shoppingProductContentItem on ShoppingProductContentItem { __typename ... on EGDSPlainText { __typename text accessibility } ... on ShoppingProductContentGraphicsItem { __typename impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } clickStreamAnalytics leadingIcon { __typename ...icon } mediaItem { __typename ...mediaItem } state text subText additionalText actionId trailingIcon { __typename ...shoppingActionableIcon } } ... on ShoppingProductContentItemTexts { __typename contents type } ... on ShoppingProductContentItemMarkup { __typename content { markupType text } } }  fragment shoppingProductContent on ShoppingProductContent { header { __typename ...shoppingProductHeader } clickStreamAnalytics impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } maxColumns items { __typename ...shoppingProductContentItem } }  fragment shoppingProductContentElement on ShoppingProductContentElement { __typename ... on ShoppingProductContent { __typename ...shoppingProductContent } }  fragment shoppingProductContentElementGroup on ShoppingProductContentElementGroup { maxColumns elements { __typename ...shoppingProductContentElement } }  fragment shoppingProductContentSubSection on ShoppingProductContentSubSection { maxColumns header { __typename ...shoppingProductHeader } elements { __typename ...shoppingProductContentElementGroup } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment shoppingActionTrigger on ShoppingActionTrigger { __typename accessibility actionId triggerType analyticsPayload }  fragment shoppingButton on ShoppingButton { __typename actions { __typename ...shoppingActionTrigger } icon { __typename ...icon } buttonType primary accessibility }  fragment shoppingProductContentSectionAction on ShoppingProductContentSectionAction { __typename ... on ShoppingLink { __typename ...shoppingLink } ... on ShoppingButton { __typename ...shoppingButton } }  fragment shoppingProductContentSection on ShoppingProductContentSection { __typename header { __typename ...shoppingProductHeader } subSections { __typename ...shoppingProductContentSubSection } action { __typename ...shoppingProductContentSectionAction } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment productShoppingTab on ShoppingTab { tabId label accessibility contentId clickAnalytics { __typename ...clientSideAnalytics } clickStreamAnalytics }  fragment shoppingProductContentSheetTabsContent on ShoppingProductContentSheetTabsContent { __typename body { __typename ... on ShoppingTabs { navType selectedTabId tabs { __typename ...productShoppingTab } } } }  fragment shoppingProductContentSectionGroupContent on ShoppingProductContentSectionGroupContent { __typename ... on ShoppingProductContentSection { __typename ...shoppingProductContentSection } ... on ShoppingProductContentSheetTabsContent { __typename ...shoppingProductContentSheetTabsContent } ... on ShoppingButton { __typename ...shoppingButton } }  fragment shoppingProductContentSectionGroupContainer on ShoppingProductContentSectionGroupContainer { contentId content { __typename ...shoppingProductContentSectionGroupContent } }  fragment productLocationCoordinates on ProductLocationCoordinates { __typename latitude longitude }  fragment productAddressDetails on ProductAddressDetails { address { __typename address clickStreamAnalytics contents { __typename ...shoppingProductContentSectionGroupContainer } coordinates { __typename ...productLocationCoordinates } } clickStreamAnalytics link { __typename ...shoppingLink } }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStandardBadgeSupportingMessage on EGDSStandardBadge { accessibility egdsElementId badgeText: text theme size badgeGraphic: graphic { __typename ...UIGraphicFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment egdsHeading on EGDSHeading { text headingType }  fragment loyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId badgeText: text themeType: theme impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment dialogSpannableListItem on EGDSSpannableListItem { __typename graphic { __typename ...icon } listItemText: text { __typename ...egdsSpannableText } }  fragment dialogSpannableList on EGDSSpannableList { __typename items { __typename ...dialogSpannableListItem } listType }  fragment loyaltyDialogTextWithHeader on LoyaltyDialogTextWithHeader { header dialogText: text { __typename ...egdsStylizedText } }  fragment egdsExpandoListItemFragment on EGDSExpandoListItem { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } expandedLabel expanded }  fragment loyaltyEGDSExpandoListItem on LoyaltyExpandoListItem { expandoListItem { __typename ...egdsExpandoListItemFragment } loyaltyDialogContents { __typename ...egdsHeading ...loyaltyBadge ...dialogSpannableList ...egdsStylizedText } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }  fragment badgeTrigger on LoyaltyMoreInfoBadgeTrigger { badge { __typename ...loyaltyBadge } badgeShimmer icon { __typename ...icon } impressionAnalytics { __typename ...clientSideAnalytics } clickAnalytics { __typename ...clientSideAnalytics } }  fragment loyaltyDialogWithTrigger on LoyaltyDialogWithTrigger { dialogBody: dialog { additionalLink { accessibility analytics { __typename ...clientSideAnalytics } primary action { __typename ...uiLinkAction } } closeButton { __typename ...uiPrimaryButton } dismissDialogButton { __typename ...uiPrimaryButton } dialogImpressionAnalytics: impressionAnalytics { __typename ...clientSideAnalytics } sections { dialogImage: image { image { __typename ...image } position } contents { __typename ...egdsHeading ...loyaltyBadge ...dialogSpannableList ...egdsStylizedText ... on LoyaltyDialogMarkGroup { marks { __typename ...mark } } ...loyaltyDialogTextWithHeader ...loyaltyEGDSExpandoListItem } themeProvider { __typename ...egdsThemeProvider } contentAlignment } closeAnalytics { __typename ...clientSideAnalytics } themeProvider { __typename ...egdsThemeProvider } } trigger { __typename ...badgeTrigger ...egdsStandardLink } dialogDisplayTypes { sheetType viewSize } }  fragment productSupportingMessage on ProductSupportingMessage { __typename ...egdsGraphicText ...egdsInlineLink ...egdsPlainText ...egdsStandardBadgeSupportingMessage ...loyaltyDialogWithTrigger }  fragment productHeadlineSupportingMessage on ProductHeadlineSupportingMessage { __typename ... on EGDSPlainText { text accessibility } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ProductHeadlineQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldt/a$c;", "Lma/y0$a;", "Ldt/a$f;", "productHeadline", "<init>", "(Ldt/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldt/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldt/a$f;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ProductHeadline productHeadline;

        public Data(ProductHeadline productHeadline) {
            this.productHeadline = productHeadline;
        }

        /* renamed from: a, reason: from getter */
        public final ProductHeadline getProductHeadline() {
            return this.productHeadline;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.productHeadline, ((Data) other).productHeadline);
        }

        public int hashCode() {
            ProductHeadline productHeadline = this.productHeadline;
            if (productHeadline == null) {
                return 0;
            }
            return productHeadline.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(productHeadline=" + this.productHeadline + ")";
        }
    }

    /* compiled from: ProductHeadlineQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldt/a$d;", "", "", "__typename", "Lem/k;", "productSupportingMessage", "<init>", "(Ljava/lang/String;Lem/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/k;", "()Lem/k;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt.a$d, reason: from toString */
    public static final /* data */ class FeaturedMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductSupportingMessage productSupportingMessage;

        public FeaturedMessage(@NotNull String __typename, @NotNull ProductSupportingMessage productSupportingMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productSupportingMessage, "productSupportingMessage");
            this.__typename = __typename;
            this.productSupportingMessage = productSupportingMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductSupportingMessage getProductSupportingMessage() {
            return this.productSupportingMessage;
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
            if (!(other instanceof FeaturedMessage)) {
                return false;
            }
            FeaturedMessage featuredMessage = (FeaturedMessage) other;
            return Intrinsics.m123810e(this.__typename, featuredMessage.__typename) && Intrinsics.m123810e(this.productSupportingMessage, featuredMessage.productSupportingMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productSupportingMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeaturedMessage(__typename=" + this.__typename + ", productSupportingMessage=" + this.productSupportingMessage + ")";
        }
    }

    /* compiled from: ProductHeadlineQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldt/a$e;", "", "", "__typename", "Lft/g;", "productHeadlineSupportingMessage", "<init>", "(Ljava/lang/String;Lft/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lft/g;", "()Lft/g;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt.a$e, reason: from toString */
    public static final /* data */ class Highlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductHeadlineSupportingMessage productHeadlineSupportingMessage;

        public Highlight(@NotNull String __typename, @NotNull ProductHeadlineSupportingMessage productHeadlineSupportingMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productHeadlineSupportingMessage, "productHeadlineSupportingMessage");
            this.__typename = __typename;
            this.productHeadlineSupportingMessage = productHeadlineSupportingMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductHeadlineSupportingMessage getProductHeadlineSupportingMessage() {
            return this.productHeadlineSupportingMessage;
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
            if (!(other instanceof Highlight)) {
                return false;
            }
            Highlight highlight = (Highlight) other;
            return Intrinsics.m123810e(this.__typename, highlight.__typename) && Intrinsics.m123810e(this.productHeadlineSupportingMessage, highlight.productHeadlineSupportingMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productHeadlineSupportingMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Highlight(__typename=" + this.__typename + ", productHeadlineSupportingMessage=" + this.productHeadlineSupportingMessage + ")";
        }
    }

    /* compiled from: ProductHeadlineQuery.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b!\u0010)R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b#\u0010)R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b*\u0010)¨\u0006+"}, m122960d2 = {"Ldt/a$f;", "", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Ldt/a$a;", "addressDetails", "primary", "secondary", "Ldt/a$g;", "rating", "", "Ldt/a$d;", "featuredMessages", "Ldt/a$e;", "highlights", "Ldt/a$h;", "supportingMessages", "<init>", "(Ljava/lang/String;Ldt/a$a;Ljava/lang/String;Ljava/lang/String;Ldt/a$g;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldt/a$a;", "()Ldt/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "g", "Ldt/a$g;", PhoneLaunchActivity.TAG, "()Ldt/a$g;", "Ljava/util/List;", "()Ljava/util/List;", "h", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt.a$f, reason: from toString */
    public static final /* data */ class ProductHeadline {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AddressDetails addressDetails;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String secondary;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Rating rating;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FeaturedMessage> featuredMessages;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final List<Highlight> highlights;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SupportingMessage> supportingMessages;

        public ProductHeadline(String str, AddressDetails addressDetails, @NotNull String primary, String str2, Rating rating, @NotNull List<FeaturedMessage> featuredMessages, List<Highlight> list, @NotNull List<SupportingMessage> supportingMessages) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(featuredMessages, "featuredMessages");
            Intrinsics.checkNotNullParameter(supportingMessages, "supportingMessages");
            this.accessibilityLabel = str;
            this.addressDetails = addressDetails;
            this.primary = primary;
            this.secondary = str2;
            this.rating = rating;
            this.featuredMessages = featuredMessages;
            this.highlights = list;
            this.supportingMessages = supportingMessages;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b, reason: from getter */
        public final AddressDetails getAddressDetails() {
            return this.addressDetails;
        }

        @NotNull
        /* renamed from: c */
        public final List<FeaturedMessage> m67687c() {
            return this.featuredMessages;
        }

        /* renamed from: d */
        public final List<Highlight> m67688d() {
            return this.highlights;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductHeadline)) {
                return false;
            }
            ProductHeadline productHeadline = (ProductHeadline) other;
            return Intrinsics.m123810e(this.accessibilityLabel, productHeadline.accessibilityLabel) && Intrinsics.m123810e(this.addressDetails, productHeadline.addressDetails) && Intrinsics.m123810e(this.primary, productHeadline.primary) && Intrinsics.m123810e(this.secondary, productHeadline.secondary) && Intrinsics.m123810e(this.rating, productHeadline.rating) && Intrinsics.m123810e(this.featuredMessages, productHeadline.featuredMessages) && Intrinsics.m123810e(this.highlights, productHeadline.highlights) && Intrinsics.m123810e(this.supportingMessages, productHeadline.supportingMessages);
        }

        /* renamed from: f, reason: from getter */
        public final Rating getRating() {
            return this.rating;
        }

        /* renamed from: g, reason: from getter */
        public final String getSecondary() {
            return this.secondary;
        }

        @NotNull
        /* renamed from: h */
        public final List<SupportingMessage> m67692h() {
            return this.supportingMessages;
        }

        public int hashCode() {
            String str = this.accessibilityLabel;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            AddressDetails addressDetails = this.addressDetails;
            int iHashCode2 = (((iHashCode + (addressDetails == null ? 0 : addressDetails.hashCode())) * 31) + this.primary.hashCode()) * 31;
            String str2 = this.secondary;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Rating rating = this.rating;
            int iHashCode4 = (((iHashCode3 + (rating == null ? 0 : rating.hashCode())) * 31) + this.featuredMessages.hashCode()) * 31;
            List<Highlight> list = this.highlights;
            return ((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + this.supportingMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductHeadline(accessibilityLabel=" + this.accessibilityLabel + ", addressDetails=" + this.addressDetails + ", primary=" + this.primary + ", secondary=" + this.secondary + ", rating=" + this.rating + ", featuredMessages=" + this.featuredMessages + ", highlights=" + this.highlights + ", supportingMessages=" + this.supportingMessages + ")";
        }
    }

    /* compiled from: ProductHeadlineQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldt/a$g;", "", "", "__typename", "Lge/i4;", "egdsIconRating", "<init>", "(Ljava/lang/String;Lge/i4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/i4;", "()Lge/i4;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt.a$g, reason: from toString */
    public static final /* data */ class Rating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsIconRating egdsIconRating;

        public Rating(@NotNull String __typename, @NotNull EgdsIconRating egdsIconRating) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsIconRating, "egdsIconRating");
            this.__typename = __typename;
            this.egdsIconRating = egdsIconRating;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsIconRating getEgdsIconRating() {
            return this.egdsIconRating;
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
            if (!(other instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) other;
            return Intrinsics.m123810e(this.__typename, rating.__typename) && Intrinsics.m123810e(this.egdsIconRating, rating.egdsIconRating);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsIconRating.hashCode();
        }

        @NotNull
        public String toString() {
            return "Rating(__typename=" + this.__typename + ", egdsIconRating=" + this.egdsIconRating + ")";
        }
    }

    /* compiled from: ProductHeadlineQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldt/a$h;", "", "", "__typename", "Lem/k;", "productSupportingMessage", "<init>", "(Ljava/lang/String;Lem/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/k;", "()Lem/k;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt.a$h, reason: from toString */
    public static final /* data */ class SupportingMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductSupportingMessage productSupportingMessage;

        public SupportingMessage(@NotNull String __typename, @NotNull ProductSupportingMessage productSupportingMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productSupportingMessage, "productSupportingMessage");
            this.__typename = __typename;
            this.productSupportingMessage = productSupportingMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductSupportingMessage getProductSupportingMessage() {
            return this.productSupportingMessage;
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
            if (!(other instanceof SupportingMessage)) {
                return false;
            }
            SupportingMessage supportingMessage = (SupportingMessage) other;
            return Intrinsics.m123810e(this.__typename, supportingMessage.__typename) && Intrinsics.m123810e(this.productSupportingMessage, supportingMessage.productSupportingMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productSupportingMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "SupportingMessage(__typename=" + this.__typename + ", productSupportingMessage=" + this.productSupportingMessage + ")";
        }
    }

    public ProductHeadlineQuery(@NotNull ContextInput context, @NotNull ProductIdentifierInput productIdentifier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        this.context = context;
        this.productIdentifier = productIdentifier;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C25608b.f92579a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ProductIdentifierInput getProductIdentifier() {
        return this.productIdentifier;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m67679a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductHeadlineQuery)) {
            return false;
        }
        ProductHeadlineQuery productHeadlineQuery = (ProductHeadlineQuery) other;
        return Intrinsics.m123810e(this.context, productHeadlineQuery.context) && Intrinsics.m123810e(this.productIdentifier, productHeadlineQuery.productIdentifier);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.productIdentifier.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e716ad665956df77faa200992239838e7708d98ef524685a32692720c98ccd81";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return ProductDetailsIdentifiers.TEST_TAG_HEADLINE;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C32972a.f124299a.m97813a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C25614h.f92597a.m76169a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ProductHeadlineQuery(context=" + this.context + ", productIdentifier=" + this.productIdentifier + ")";
    }
}
