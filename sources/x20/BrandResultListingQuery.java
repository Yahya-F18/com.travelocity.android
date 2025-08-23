package x20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import d30.C21212a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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
import y20.C84686b;
import y20.C84690d;

/* compiled from: BrandResultListingQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,0'*B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lx20/a;", "Lma/y0;", "Lx20/a$c;", "Lmd0/u40;", "context", "Lmd0/sl3;", "sponsoredContentContext", "Lmd0/ty2;", "shoppingCriteriaInput", "<init>", "(Lmd0/u40;Lmd0/sl3;Lmd0/ty2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/sl3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/sl3;", "Lmd0/ty2;", "()Lmd0/ty2;", "d", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x20.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class BrandResultListingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f336681e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SponsoredContentContextInput sponsoredContentContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductShoppingCriteriaInput shoppingCriteriaInput;

    /* compiled from: BrandResultListingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx20/a$a;", "", "", "__typename", "Lz20/k;", "brandResultListing", "<init>", "(Ljava/lang/String;Lz20/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/k;", "()Lz20/k;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.a$a, reason: from toString */
    public static final /* data */ class BrandResultListing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final z20.BrandResultListing brandResultListing;

        public BrandResultListing(@NotNull String __typename, @NotNull z20.BrandResultListing brandResultListing) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(brandResultListing, "brandResultListing");
            this.__typename = __typename;
            this.brandResultListing = brandResultListing;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final z20.BrandResultListing getBrandResultListing() {
            return this.brandResultListing;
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
            if (!(other instanceof BrandResultListing)) {
                return false;
            }
            BrandResultListing brandResultListing = (BrandResultListing) other;
            return Intrinsics.m123810e(this.__typename, brandResultListing.__typename) && Intrinsics.m123810e(this.brandResultListing, brandResultListing.brandResultListing);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.brandResultListing.hashCode();
        }

        @NotNull
        public String toString() {
            return "BrandResultListing(__typename=" + this.__typename + ", brandResultListing=" + this.brandResultListing + ")";
        }
    }

    /* compiled from: BrandResultListingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lx20/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m257947a() {
            return "query BrandResultListing($context: ContextInput!, $sponsoredContentContext: SponsoredContentContextInput!, $shoppingCriteriaInput: ProductShoppingCriteriaInput!) { sponsoredContent { brandResultListing(context: $context, sponsoredContentContext: $sponsoredContentContext, shoppingCriteriaInput: $shoppingCriteriaInput) { __typename ...brandResultListing } } }  fragment sponsoredContentAdBadge on EGDSStandardBadge { text theme accessibility }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment videoResource on VideoResource { url { __typename ...uri } thumbnail { __typename ...uri } }  fragment sponsoredContentVideoAnalytics on SponsoredContentVideoAnalytics { closeAnalytics { __typename ...clientSideAnalytics } firstQuartileAnalytics { __typename ...clientSideAnalytics } midpointAnalytics { __typename ...clientSideAnalytics } thirdQuartileAnalytics { __typename ...clientSideAnalytics } videoCompleteAnalytics { __typename ...clientSideAnalytics } videoBufferingAnalytics { __typename ...clientSideAnalytics } pauseAnalytics { __typename ...clientSideAnalytics } resumeAnalytics { __typename ...clientSideAnalytics } closeAnalytics { __typename ...clientSideAnalytics } muteAnalytics { __typename ...clientSideAnalytics } unmuteAnalytics { __typename ...clientSideAnalytics } viewAnalytics { __typename ...clientSideAnalytics } previewClickAnalytics { __typename ...clientSideAnalytics } orientationChangeAnalytics { __typename ...clientSideAnalytics } }  fragment videoAnalyticsPayload on SponsoredVideoAnalyticsPayload { videoBufferingAnalytics videoMuteAnalytics videoPauseAnalytics videoPlayAnalytics videoPresentedAnalytics videoProgressAnalytics videoUnmuteAnalytics }  fragment videoTextTrack on VideoTextTrack { label src srclang }  fragment sponsoredContentVideo on SponsoredContentVideo { description previewDuration videoAccessibility volumeButtonAccessibility url { __typename ...uri } link { analytics { __typename ...clientSideAnalytics } } thumbnail { __typename ...uri } firstQuartileAnalytics { __typename ...uisPrimeClientSideAnalytics } midpointAnalytics { __typename ...uisPrimeClientSideAnalytics } muteAnalytics { __typename ...uisPrimeClientSideAnalytics } thirdQuartileAnalytics { __typename ...uisPrimeClientSideAnalytics } unmuteAnalytics { __typename ...uisPrimeClientSideAnalytics } videoBufferingAnalytics { __typename ...uisPrimeClientSideAnalytics } videoCompleteAnalytics { __typename ...uisPrimeClientSideAnalytics } viewAnalytics { __typename ...uisPrimeClientSideAnalytics } verticalVideo { __typename ...videoResource } horizontalVideo { __typename ...videoResource } analytics { __typename ...sponsoredContentVideoAnalytics } videoAnalyticsPayload { __typename ...videoAnalyticsPayload } audioDescriptions { __typename ...videoTextTrack } closedCaptions { __typename ...videoTextTrack } }  fragment sponsoredContentLogo on SponsoredContentLogo { standard { description url { value } size } darkMode { description url { value } size } }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsOverlayButton on EGDSOverlayButton { accessibility action { __typename ...uiLinkAction } analytics { __typename ...clientSideAnalytics } disabled egdsElementId icon { __typename ...icon } primary }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment sponsoredContentBeacon on SponsoredContentBeacons { renderBeacons viewabilityBeacon }  fragment adTransparencyButton on AdTransparencyButton { accessibility disabled primary size icon { __typename ...icon } analyticsPayload actionId }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment adTransparencyTrigger on AdTransparencyTrigger { adTransparencyId adTransparencyButton { __typename ...adTransparencyButton } adTransparencyOverlaySkeleton { title error { description icon { __typename ...icon } button { __typename ...uiPrimaryButton } allowedRetryAttempts exceededAttemptsMessage } } }  fragment brandResultListing on SponsoredContentBrandResultListing { badge { __typename ...sponsoredContentAdBadge } heading paragraph feature { __typename ...image } video { __typename ...sponsoredContentVideo } logo { __typename ...sponsoredContentLogo } callToAction { __typename ...egdsOverlayButton } link { analytics { __typename ...clientSideIncludeURLsAnalytics } resource { __typename ...uri } } beacons { __typename ...sponsoredContentBeacon } impressionAnalytics { __typename ...clientSideAnalytics } adTransparencyTrigger { __typename ...adTransparencyTrigger } }";
        }

        public Companion() {
        }
    }

    /* compiled from: BrandResultListingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lx20/a$c;", "Lma/y0$a;", "Lx20/a$d;", "sponsoredContent", "<init>", "(Lx20/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx20/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx20/a$d;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.a$c, reason: from toString */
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

    /* compiled from: BrandResultListingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lx20/a$d;", "", "Lx20/a$a;", "brandResultListing", "<init>", "(Lx20/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx20/a$a;", "()Lx20/a$a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.a$d, reason: from toString */
    public static final /* data */ class SponsoredContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final BrandResultListing brandResultListing;

        public SponsoredContent(BrandResultListing brandResultListing) {
            this.brandResultListing = brandResultListing;
        }

        /* renamed from: a, reason: from getter */
        public final BrandResultListing getBrandResultListing() {
            return this.brandResultListing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SponsoredContent) && Intrinsics.m123810e(this.brandResultListing, ((SponsoredContent) other).brandResultListing);
        }

        public int hashCode() {
            BrandResultListing brandResultListing = this.brandResultListing;
            if (brandResultListing == null) {
                return 0;
            }
            return brandResultListing.hashCode();
        }

        @NotNull
        public String toString() {
            return "SponsoredContent(brandResultListing=" + this.brandResultListing + ")";
        }
    }

    public BrandResultListingQuery(@NotNull ContextInput context, @NotNull SponsoredContentContextInput sponsoredContentContext, @NotNull ProductShoppingCriteriaInput shoppingCriteriaInput) {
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
        return C46463b.m146340d(C84686b.f348844a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ProductShoppingCriteriaInput getShoppingCriteriaInput() {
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
        return INSTANCE.m257947a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrandResultListingQuery)) {
            return false;
        }
        BrandResultListingQuery brandResultListingQuery = (BrandResultListingQuery) other;
        return Intrinsics.m123810e(this.context, brandResultListingQuery.context) && Intrinsics.m123810e(this.sponsoredContentContext, brandResultListingQuery.sponsoredContentContext) && Intrinsics.m123810e(this.shoppingCriteriaInput, brandResultListingQuery.shoppingCriteriaInput);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.sponsoredContentContext.hashCode()) * 31) + this.shoppingCriteriaInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1ada57e7332aa7630726f3910f53e711cb0f0b16a1082165e36ef63bda060c4e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "BrandResultListing";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C21212a.f73102a.m62351a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C84690d.f348854a.m266666a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "BrandResultListingQuery(context=" + this.context + ", sponsoredContentContext=" + this.sponsoredContentContext + ", shoppingCriteriaInput=" + this.shoppingCriteriaInput + ")";
    }
}
