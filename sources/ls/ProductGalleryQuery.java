package ls;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import ms.C53111a;
import ms.C53113c;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductImageGallery;
import ps.C60913a;
import qa.InterfaceC62145g;

/* compiled from: ProductGalleryQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(+%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Lls/a;", "Lma/y0;", "Lls/a$b;", "Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "<init>", "(Lmd0/u40;Lmd0/jx2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/jx2;", "()Lmd0/jx2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ls.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ProductGalleryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f181366d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductIdentifierInput productIdentifier;

    /* compiled from: ProductGalleryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lls/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ls.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m142495a() {
            return "query ProductGallery($context: ContextInput!, $productIdentifier: ProductIdentifierInput!) { productGallery(context: $context, productIdentifier: $productIdentifier) { __typename ...productImageGallery } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment productImage on ProductImage { aspectRatio url description analytics { __typename ...clientSideAnalytics } }  fragment productImageInfo on ProductImageInfo { image { __typename ...productImage } lowResImage { __typename ...productImage } analytics { trackingId imageId subjectId __typename } actionAccessibility description __typename }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsOverlayButton on EGDSOverlayButton { accessibility action { __typename ...uiLinkAction } analytics { __typename ...clientSideAnalytics } disabled egdsElementId icon { __typename ...icon } primary }  fragment productVideoAction on ProductVideoAction { actionType button { __typename ...egdsOverlayButton } clickAnalytics }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment productVideoCreator on ProductVideoCreator { authorName profileImage { __typename ...productImage } }  fragment resolution on Resolution { aspectRatio url }  fragment productVideoThumbnail on ProductVideoThumbnail { imageResolutions { __typename ...resolution } thumbnailClickAnalytics videoResolutions { __typename ...resolution } }  fragment productVideoInfo on ProductVideoInfo { actions { __typename ...productVideoAction } videoAnalytics: analytics caption { __typename ...egdsPlainText } creator { __typename ...productVideoCreator } videoDescription: description { __typename ...egdsPlainText } duration errorAnalytics resolutions { __typename ...resolution } thumbnail { __typename ...productVideoThumbnail } videoType }  fragment productCategorizedContent on ProductCategorizedContent { __typename ... on ProductImageInfo { __typename ...productImageInfo } ... on ProductVideoInfo { __typename ...productVideoInfo } }  fragment productDialogTriggerButton on ProductDialogTriggerButton { __typename button { __typename ... on UISecondaryButton { accessibility primary analytics { __typename ...clientSideAnalytics } } } dialogId }  fragment productCategorizedImages on ProductCategorizedImages { accessibilityLabel categoryContent { __typename ...productCategorizedContent } categoryId categoryName galleryButton { __typename ...productDialogTriggerButton } clientSideAnalytics { __typename ...clientSideAnalytics } images { __typename ...productImageInfo } __typename }  fragment egdsToolbarActionButton on EGDSToolbarActionButton { __typename ... on EGDSOverlayButton { __typename ...egdsOverlayButton } }  fragment productDialogToolbar on ProductDialogToolbar { title actions { __typename ...egdsToolbarActionButton } icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } __typename }  fragment productDialogTriggerMessage on ProductDialogTriggerMessage { accessibilityLabel value icon { __typename ...icon } clientSideAnalytics { __typename ...clientSideAnalytics } __typename }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment productScrollToButton on ProductScrollToButton { button { __typename ...uiPrimaryButton } targetRef }  fragment productGalleryDialog on ProductGalleryDialog { toolbar { __typename ...productDialogToolbar } trigger { __typename ...productDialogTriggerMessage } primaryButton { __typename ...productScrollToButton } }  fragment galleryButton on EGDSOverlayButton { accessibility icon { __typename ...icon } action { __typename ...uiLinkAction } analytics { __typename ...clientSideAnalytics } }  fragment productImageGallery on ProductImageGallery { __typename productIdentifierId accessibilityLabel categoryIdAll categorizedImages { __typename ...productCategorizedImages } featured { __typename ...productImageInfo } mediaGalleryDialog { __typename ...productGalleryDialog } thumbnailGalleryDialog { __typename ...productGalleryDialog } galleryButtons { __typename ...galleryButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ProductGalleryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lls/a$b;", "Lma/y0$a;", "Lls/a$c;", "productGallery", "<init>", "(Lls/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lls/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lls/a$c;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ls.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ProductGallery productGallery;

        public Data(ProductGallery productGallery) {
            this.productGallery = productGallery;
        }

        /* renamed from: a, reason: from getter */
        public final ProductGallery getProductGallery() {
            return this.productGallery;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.productGallery, ((Data) other).productGallery);
        }

        public int hashCode() {
            ProductGallery productGallery = this.productGallery;
            if (productGallery == null) {
                return 0;
            }
            return productGallery.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(productGallery=" + this.productGallery + ")";
        }
    }

    /* compiled from: ProductGalleryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lls/a$c;", "", "", "__typename", "Lns/m0;", "productImageGallery", "<init>", "(Ljava/lang/String;Lns/m0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lns/m0;", "()Lns/m0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ls.a$c, reason: from toString */
    public static final /* data */ class ProductGallery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductImageGallery productImageGallery;

        public ProductGallery(@NotNull String __typename, @NotNull ProductImageGallery productImageGallery) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productImageGallery, "productImageGallery");
            this.__typename = __typename;
            this.productImageGallery = productImageGallery;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductImageGallery getProductImageGallery() {
            return this.productImageGallery;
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
            if (!(other instanceof ProductGallery)) {
                return false;
            }
            ProductGallery productGallery = (ProductGallery) other;
            return Intrinsics.m123810e(this.__typename, productGallery.__typename) && Intrinsics.m123810e(this.productImageGallery, productGallery.productImageGallery);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productImageGallery.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductGallery(__typename=" + this.__typename + ", productImageGallery=" + this.productImageGallery + ")";
        }
    }

    public ProductGalleryQuery(@NotNull ContextInput context, @NotNull ProductIdentifierInput productIdentifier) {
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
        return C46463b.m146340d(C53111a.f212968a, false, 1, null);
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
        return INSTANCE.m142495a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductGalleryQuery)) {
            return false;
        }
        ProductGalleryQuery productGalleryQuery = (ProductGalleryQuery) other;
        return Intrinsics.m123810e(this.context, productGalleryQuery.context) && Intrinsics.m123810e(this.productIdentifier, productGalleryQuery.productIdentifier);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.productIdentifier.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b759c67e1419a6d5981ae907ac3d52801e8591d6423f912ebec8dc46147d4ee1";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ProductGallery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C60913a.f242451a.m190279a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C53113c.f212974a.m166733a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ProductGalleryQuery(context=" + this.context + ", productIdentifier=" + this.productIdentifier + ")";
    }
}
