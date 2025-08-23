package p182dl;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import p213el.C25023b;
import p213el.C25024c;
import p214em.ShoppingProductContentSectionGroup;
import p243fl.C27442a;
import qa.InterfaceC62145g;

/* compiled from: ProductAmenitiesQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+%(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Ldl/a;", "Lma/y0;", "Ldl/a$c;", "Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "<init>", "(Lmd0/u40;Lmd0/jx2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/jx2;", "()Lmd0/jx2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ProductAmenitiesQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f76876d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductIdentifierInput productIdentifier;

    /* compiled from: ProductAmenitiesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldl/a$a;", "", "", "__typename", "Lem/y1;", "shoppingProductContentSectionGroup", "<init>", "(Ljava/lang/String;Lem/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/y1;", "()Lem/y1;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl.a$a, reason: from toString */
    public static final /* data */ class Amenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductContentSectionGroup shoppingProductContentSectionGroup;

        public Amenities(@NotNull String __typename, @NotNull ShoppingProductContentSectionGroup shoppingProductContentSectionGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductContentSectionGroup, "shoppingProductContentSectionGroup");
            this.__typename = __typename;
            this.shoppingProductContentSectionGroup = shoppingProductContentSectionGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductContentSectionGroup getShoppingProductContentSectionGroup() {
            return this.shoppingProductContentSectionGroup;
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
            if (!(other instanceof Amenities)) {
                return false;
            }
            Amenities amenities = (Amenities) other;
            return Intrinsics.m123810e(this.__typename, amenities.__typename) && Intrinsics.m123810e(this.shoppingProductContentSectionGroup, amenities.shoppingProductContentSectionGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductContentSectionGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "Amenities(__typename=" + this.__typename + ", shoppingProductContentSectionGroup=" + this.shoppingProductContentSectionGroup + ")";
        }
    }

    /* compiled from: ProductAmenitiesQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ldl/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m65127a() {
            return "query ProductAmenities($context: ContextInput!, $productIdentifier: ProductIdentifierInput!) { amenities(context: $context, productIdentifier: $productIdentifier) { __typename ...shoppingProductContentSectionGroup } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment shoppingLink on ShoppingLink { actionId text trailingIcon { __typename ...icon } accessibility clickStreamAnalytics __typename }  fragment shoppingProductHeader on ShoppingProductHeader { additionalText icon { __typename ...icon } text subText impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } link { __typename ...shoppingLink } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment mediaItem on ShoppingMediaItem { accessibility media { __typename ...image } }  fragment shoppingActionableIcon on ShoppingActionableIcon { actionId icon { __typename ...icon } }  fragment shoppingProductContentItem on ShoppingProductContentItem { __typename ... on EGDSPlainText { __typename text accessibility } ... on ShoppingProductContentGraphicsItem { __typename impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } clickStreamAnalytics leadingIcon { __typename ...icon } mediaItem { __typename ...mediaItem } state text subText additionalText actionId trailingIcon { __typename ...shoppingActionableIcon } } ... on ShoppingProductContentItemTexts { __typename contents type } ... on ShoppingProductContentItemMarkup { __typename content { markupType text } } }  fragment shoppingProductContent on ShoppingProductContent { header { __typename ...shoppingProductHeader } clickStreamAnalytics impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } maxColumns items { __typename ...shoppingProductContentItem } }  fragment shoppingProductContentElement on ShoppingProductContentElement { __typename ... on ShoppingProductContent { __typename ...shoppingProductContent } }  fragment shoppingProductContentElementGroup on ShoppingProductContentElementGroup { maxColumns elements { __typename ...shoppingProductContentElement } }  fragment shoppingProductContentSubSection on ShoppingProductContentSubSection { maxColumns header { __typename ...shoppingProductHeader } elements { __typename ...shoppingProductContentElementGroup } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment shoppingActionTrigger on ShoppingActionTrigger { __typename accessibility actionId triggerType analyticsPayload }  fragment shoppingButton on ShoppingButton { __typename actions { __typename ...shoppingActionTrigger } icon { __typename ...icon } buttonType primary accessibility }  fragment shoppingProductContentSectionAction on ShoppingProductContentSectionAction { __typename ... on ShoppingLink { __typename ...shoppingLink } ... on ShoppingButton { __typename ...shoppingButton } }  fragment shoppingProductContentSection on ShoppingProductContentSection { __typename header { __typename ...shoppingProductHeader } subSections { __typename ...shoppingProductContentSubSection } action { __typename ...shoppingProductContentSectionAction } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment shoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingNavigateToURI on ShoppingNavigateToURI { accessibility actionId analytics { __typename ...clientSideAnalytics } resource { __typename value ... on HttpURI { value relativePath } } target event { __typename ...clickStreamEventFragment } }  fragment shoppingScrollsToView on ShoppingScrollsToView { __typename actionId analytics { __typename ...clientSideAnalytics } event { __typename ...clickStreamEventFragment } targetRef }  fragment functionParams on ShoppingBasicFunctionParams { key value }  fragment shoppingInvokeFunction on ShoppingInvokeFunction { accessibility analytics { __typename ...clientSideAnalytics } actionId paramsId name functionType functionParams { __typename ...functionParams } }  fragment shoppingOverlay on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetType sheetTypes { sheetType viewSize __typename } } }  fragment shoppingOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...shoppingOverlay } }  fragment shoppingProductJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...shoppingNavigateToOverlay } ... on ShoppingNavigateToURI { __typename ...shoppingNavigateToURI } ... on ShoppingScrollsToView { __typename ...shoppingScrollsToView } ... on ShoppingInvokeFunction { __typename ...shoppingInvokeFunction } } overlays { __typename ...shoppingOverlayContainer } }  fragment productShoppingTab on ShoppingTab { tabId label accessibility contentId clickAnalytics { __typename ...clientSideAnalytics } clickStreamAnalytics }  fragment shoppingProductContentSheetTabsContent on ShoppingProductContentSheetTabsContent { __typename body { __typename ... on ShoppingTabs { navType selectedTabId tabs { __typename ...productShoppingTab } } } }  fragment shoppingProductContentSectionGroupContent on ShoppingProductContentSectionGroupContent { __typename ... on ShoppingProductContentSection { __typename ...shoppingProductContentSection } ... on ShoppingProductContentSheetTabsContent { __typename ...shoppingProductContentSheetTabsContent } ... on ShoppingButton { __typename ...shoppingButton } }  fragment shoppingProductContentSectionGroupContainer on ShoppingProductContentSectionGroupContainer { contentId content { __typename ...shoppingProductContentSectionGroupContent } }  fragment shoppingProductContentSectionGroup on ShoppingProductContentSectionGroup { __typename header { __typename ...shoppingProductHeader } sections { __typename ...shoppingProductContentSection } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } contents { __typename ...shoppingProductContentSectionGroupContainer } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ProductAmenitiesQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldl/a$c;", "Lma/y0$a;", "Ldl/a$a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "<init>", "(Ldl/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldl/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldl/a$a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Amenities amenities;

        public Data(@NotNull Amenities amenities) {
            Intrinsics.checkNotNullParameter(amenities, "amenities");
            this.amenities = amenities;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Amenities getAmenities() {
            return this.amenities;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.amenities, ((Data) other).amenities);
        }

        public int hashCode() {
            return this.amenities.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(amenities=" + this.amenities + ")";
        }
    }

    public ProductAmenitiesQuery(@NotNull ContextInput context, @NotNull ProductIdentifierInput productIdentifier) {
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
        return C46463b.m146340d(C25023b.f89951a, false, 1, null);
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
        return INSTANCE.m65127a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductAmenitiesQuery)) {
            return false;
        }
        ProductAmenitiesQuery productAmenitiesQuery = (ProductAmenitiesQuery) other;
        return Intrinsics.m123810e(this.context, productAmenitiesQuery.context) && Intrinsics.m123810e(this.productIdentifier, productAmenitiesQuery.productIdentifier);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.productIdentifier.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b1f11fc000792363473936b3f8546db9413d8f7c4fb0424a6a42820b486290b0";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return ProductDetailsIdentifiers.TEST_TAG_AMENITIES;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C27442a.f100965a.m81695a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C25024c.f89954a.m74367a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ProductAmenitiesQuery(context=" + this.context + ", productIdentifier=" + this.productIdentifier + ")";
    }
}
