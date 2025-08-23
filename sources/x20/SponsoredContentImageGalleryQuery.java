package x20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import d30.C21218g;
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
import md0.ProductShoppingCriteriaInput;
import md0.SponsoredContentContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import y20.C84689c0;
import y20.C84695f0;
import z20.SponsoredContentImageGallery;

/* compiled from: SponsoredContentImageGalleryQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+1-(B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b+\u00100¨\u00062"}, m122960d2 = {"Lx20/g;", "Lma/y0;", "Lx20/g$b;", "Lmd0/u40;", "context", "Lmd0/sl3;", "sponsoredContentContext", "Lma/w0;", "Lmd0/ty2;", "shoppingCriteriaInput", "<init>", "(Lmd0/u40;Lmd0/sl3;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/sl3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/sl3;", "Lma/w0;", "()Lma/w0;", "d", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x20.g, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SponsoredContentImageGalleryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f336748e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SponsoredContentContextInput sponsoredContentContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ProductShoppingCriteriaInput> shoppingCriteriaInput;

    /* compiled from: SponsoredContentImageGalleryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lx20/g$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m258007a() {
            return "query SponsoredContentImageGallery($context: ContextInput!, $sponsoredContentContext: SponsoredContentContextInput!, $shoppingCriteriaInput: ProductShoppingCriteriaInput) { sponsoredContent { imageGallery(context: $context, sponsoredContentContext: $sponsoredContentContext, shoppingCriteriaInput: $shoppingCriteriaInput) { __typename ...sponsoredContentImageGallery } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment adTransparencyButton on AdTransparencyButton { accessibility disabled primary size icon { __typename ...icon } analyticsPayload actionId }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment adTransparencyTrigger on AdTransparencyTrigger { adTransparencyId adTransparencyButton { __typename ...adTransparencyButton } adTransparencyOverlaySkeleton { title error { description icon { __typename ...icon } button { __typename ...uiPrimaryButton } allowedRetryAttempts exceededAttemptsMessage } } }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment sponsoredContentLogo on SponsoredContentLogo { standard { description url { value } size } darkMode { description url { value } size } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment sponsoredContentImageGallery on SponsoredContentImageGallery { adTransparencyTrigger { __typename ...adTransparencyTrigger } badge { accessibility } beacons { viewabilityBeacon renderBeacons } heading link { analytics { __typename ...clientSideIncludeURLsAnalytics } resource { __typename ...uri } } logo { __typename ...sponsoredContentLogo } paragraph tiles { description title link { image { __typename ...image } } } impressionAnalytics { __typename ...clientSideAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SponsoredContentImageGalleryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lx20/g$b;", "Lma/y0$a;", "Lx20/g$d;", "sponsoredContent", "<init>", "(Lx20/g$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx20/g$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx20/g$d;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.g$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SponsoredContent sponsoredContent;

        public Data(@NotNull SponsoredContent sponsoredContent) {
            Intrinsics.checkNotNullParameter(sponsoredContent, "sponsoredContent");
            this.sponsoredContent = sponsoredContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContent getSponsoredContent() {
            return this.sponsoredContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.sponsoredContent, ((Data) other).sponsoredContent);
        }

        public int hashCode() {
            return this.sponsoredContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(sponsoredContent=" + this.sponsoredContent + ")";
        }
    }

    /* compiled from: SponsoredContentImageGalleryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx20/g$c;", "", "", "__typename", "Lz20/d2;", "sponsoredContentImageGallery", "<init>", "(Ljava/lang/String;Lz20/d2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/d2;", "()Lz20/d2;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.g$c, reason: from toString */
    public static final /* data */ class ImageGallery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SponsoredContentImageGallery sponsoredContentImageGallery;

        public ImageGallery(@NotNull String __typename, @NotNull SponsoredContentImageGallery sponsoredContentImageGallery) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sponsoredContentImageGallery, "sponsoredContentImageGallery");
            this.__typename = __typename;
            this.sponsoredContentImageGallery = sponsoredContentImageGallery;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentImageGallery getSponsoredContentImageGallery() {
            return this.sponsoredContentImageGallery;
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
            if (!(other instanceof ImageGallery)) {
                return false;
            }
            ImageGallery imageGallery = (ImageGallery) other;
            return Intrinsics.m123810e(this.__typename, imageGallery.__typename) && Intrinsics.m123810e(this.sponsoredContentImageGallery, imageGallery.sponsoredContentImageGallery);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sponsoredContentImageGallery.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageGallery(__typename=" + this.__typename + ", sponsoredContentImageGallery=" + this.sponsoredContentImageGallery + ")";
        }
    }

    /* compiled from: SponsoredContentImageGalleryQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lx20/g$d;", "", "Lx20/g$c;", "imageGallery", "<init>", "(Lx20/g$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx20/g$c;", "()Lx20/g$c;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.g$d, reason: from toString */
    public static final /* data */ class SponsoredContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ImageGallery imageGallery;

        public SponsoredContent(ImageGallery imageGallery) {
            this.imageGallery = imageGallery;
        }

        /* renamed from: a, reason: from getter */
        public final ImageGallery getImageGallery() {
            return this.imageGallery;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SponsoredContent) && Intrinsics.m123810e(this.imageGallery, ((SponsoredContent) other).imageGallery);
        }

        public int hashCode() {
            ImageGallery imageGallery = this.imageGallery;
            if (imageGallery == null) {
                return 0;
            }
            return imageGallery.hashCode();
        }

        @NotNull
        public String toString() {
            return "SponsoredContent(imageGallery=" + this.imageGallery + ")";
        }
    }

    public SponsoredContentImageGalleryQuery(@NotNull ContextInput context, @NotNull SponsoredContentContextInput sponsoredContentContext, @NotNull AbstractC46506w0<ProductShoppingCriteriaInput> shoppingCriteriaInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sponsoredContentContext, "sponsoredContentContext");
        Intrinsics.checkNotNullParameter(shoppingCriteriaInput, "shoppingCriteriaInput");
        this.context = context;
        this.sponsoredContentContext = sponsoredContentContext;
        this.shoppingCriteriaInput = shoppingCriteriaInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C84689c0.f348851a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ProductShoppingCriteriaInput> m258005b() {
        return this.shoppingCriteriaInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SponsoredContentContextInput getSponsoredContentContext() {
        return this.sponsoredContentContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m258007a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentImageGalleryQuery)) {
            return false;
        }
        SponsoredContentImageGalleryQuery sponsoredContentImageGalleryQuery = (SponsoredContentImageGalleryQuery) other;
        return Intrinsics.m123810e(this.context, sponsoredContentImageGalleryQuery.context) && Intrinsics.m123810e(this.sponsoredContentContext, sponsoredContentImageGalleryQuery.sponsoredContentContext) && Intrinsics.m123810e(this.shoppingCriteriaInput, sponsoredContentImageGalleryQuery.shoppingCriteriaInput);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.sponsoredContentContext.hashCode()) * 31) + this.shoppingCriteriaInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "f166e89eec5a0ada907b7ea289a954b680d62e0f5a744f6b23f6f3b1be05aa3e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SponsoredContentImageGallery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C21218g.f73135a.m62357a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C84695f0.f348867a.m266675a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SponsoredContentImageGalleryQuery(context=" + this.context + ", sponsoredContentContext=" + this.sponsoredContentContext + ", shoppingCriteriaInput=" + this.shoppingCriteriaInput + ")";
    }
}
