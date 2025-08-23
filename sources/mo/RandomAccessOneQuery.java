package mo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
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
import no.C55734a;
import no.C55736c;
import org.jetbrains.annotations.NotNull;
import p485oo.RandomAccessOneContentResponse;
import p546qo.C62718a;
import qa.InterfaceC62145g;

/* compiled from: RandomAccessOneQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003)+&B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-¨\u0006/"}, m122960d2 = {"Lmo/a;", "Lma/y0;", "Lmo/a$b;", "Lmd0/u40;", "context", "", "featureId", "Lmd0/jx2;", "productIdentifier", "<init>", "(Lmd0/u40;Ljava/lang/String;Lmd0/jx2;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/jx2;", "()Lmd0/jx2;", "d", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class RandomAccessOneQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f210686e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String featureId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductIdentifierInput productIdentifier;

    /* compiled from: RandomAccessOneQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmo/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mo.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m165385a() {
            return "query RandomAccessOne($context: ContextInput!, $featureId: String!, $productIdentifier: ProductIdentifierInput!) { randomAccessOne(context: $context, featureId: $featureId, productIdentifier: $productIdentifier) { __typename ...randomAccessOneContentResponse } }  fragment experimentalCardFeaturedHeader on ExperimentalCardFeaturedHeader { tag text }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment experimentalLinkAction on ExperimentalLinkAction { target url modal { id queryKey } clickEvent { __typename ...clientSideAnalytics } }  fragment experimentalCardLink on ExperimentalCardLink { text action { __typename ...experimentalLinkAction } }  fragment experimentalCardConfig on ExperimentalCardConfig { border background overflow padded selected featuredHeader { __typename ...experimentalCardFeaturedHeader } featuredImage { __typename ...image } link { __typename ...experimentalCardLink } size }  fragment experimentalCarouselAnalytics on ExperimentalCarouselAnalytics { viewed { __typename ...clientSideAnalytics } scrollEvent { __typename ...clientSideAnalytics } }  fragment breakpointConfig on BreakpointConfig { lg md sm xl }  fragment experimentalCarouselConfig on ExperimentalCarouselConfig { analytics { __typename ...experimentalCarouselAnalytics } hideNav imagesList { __typename ...image } itemsVisible { __typename ...breakpointConfig } nextButton prevButton naturalWidth peek }  fragment uisPrimeClientAnalytics on ClientSideAnalytics { eventType linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment experimentalAnalytics on ExperimentalAnalytics { appendToReferrerId client { __typename ...uisPrimeClientAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment experimentalLink on ExperimentalLink { disabled text icon { __typename ...icon } iconPosition action { __typename ...experimentalLinkAction } inlineSpaceV2 }  fragment experimentalAction on ExperimentalAction { analytics { __typename ...experimentalAnalytics } data { __typename ...experimentalLink } typeV2 }  fragment experimentalPadding on ExperimentalPadding { bottom end start top }  fragment experimentalFlexContainer on ExperimentalFlexContainer { direction horizontal vertical spaceBetween padding { __typename ...experimentalPadding } }  fragment experimentalImpressionTracker on ExperimentalImpressionTracker { analytics { __typename ...clientSideAnalytics } trackOnce }  fragment experimentalFlexContainerConfig on ExperimentalContainerConfig { action { __typename ...experimentalAction } flex { __typename ...experimentalFlexContainer } impression { __typename ...experimentalImpressionTracker } }  fragment gridILayoutItem on ExperimentalLayoutGridItem { colSpan }  fragment experimentalLayoutGrid on ExperimentalLayoutGrid { columns gridItem { __typename ...gridILayoutItem } spaceV2 }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment experimentalInfoSectionDescriptions on ExperimentalInfoSectionDescriptions { showAsList texts }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment illustration on Illustration { url id description egdsElementId }  fragment experimentalInfoSectionSubTitle on ExperimentalInfoSectionSubTitle { linesToDisplay overflowV2 spaceV2 text { __typename ...egdsStylizedTextFragment } icon { __typename ...icon } illustration { __typename ...illustration } }  fragment experimentalSpacing on ExperimentalSpacing { marginSpace paddingSpace }  fragment experimentalInfoSectionTitle on ExperimentalInfoSectionTitle { linesToDisplay overflowV2 spacing { __typename ...experimentalSpacing } text { __typename ...egdsStylizedTextFragment } icon { __typename ...icon } illustration { __typename ...illustration } }  fragment experimentalInfoSectionButton on ExperimentalButton { action { __typename ...experimentalAction } type isFullWidth }  fragment experimentalInfoSection on ExperimentalInfoSection { badge { __typename ...egdsStandardBadge } descriptions { __typename ...experimentalInfoSectionDescriptions } links { __typename ...experimentalAction } subTitle { __typename ...experimentalInfoSectionSubTitle } title { __typename ...experimentalInfoSectionTitle } buttons { __typename ...experimentalInfoSectionButton } }  fragment experimentalIntersection on ExperimentalIntersectionTracker { analytics { __typename ...uisPrimeClientAnalytics } trackOnce }  fragment experimentalImage on ExperimentalImage { aspectRatio aspectRatioV2 description imageFit lazyLoading placeholder roundedCorner source useBlank }  fragment experimentalMediaConfig on ExperimentalMediaConfig { image { __typename ...experimentalImage } }  fragment experimentalModalId on ExperimentalModal { id queryKey }  fragment experimentalModalToolbar on ExperimentalModalToolbar { analytics { __typename ...experimentalAnalytics } closeLabel navType title }  fragment experimentalModalConfig on ExperimentalModalConfig { fullWidth isExpanded modalId { __typename ...experimentalModalId } position sideSheetLayout toolbar { __typename ...experimentalModalToolbar } type }  fragment experimentalRatingConfig on ExperimentalRatingConfig { accessibility iconId rating }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsParagraph on EGDSParagraph { text style }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egdsSheet on EGDSSheet { closeAnalytics { __typename ...uisPrimeClientSideAnalytics } sheetType }  fragment closeType on CloseType { __typename ...egdsSheet }  fragment popUpMessage on PopUpMessage { title openAnalytics { __typename ...clientSideAnalytics } content { __typename ...egdsGraphicText ...egdsPlainText ...egdsInlineLink ...egdsParagraph } close { __typename ...closeType } }  fragment productTextInfoSection on ProductTextInfoSection { title { __typename ...egdsStylizedTextFragment } accessibilityText message { __typename ...popUpMessage } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } theme icon { __typename ...icon } }  fragment experimentalTab on ExperimentalTab { analytics { __typename ...experimentalAnalytics } disabled target title }  fragment experimentalTabsConfig on ExperimentalTabsConfig { border isJumpLink scrollTo selectedIndex tabs { __typename ...experimentalTab } type }  fragment experimentalClickableConfig on ExperimentalClickableConfig { __typename action { __typename ...experimentalAction } }  fragment experimentalConfig on ExperimentalConfig { card { __typename ...experimentalCardConfig } carousel { __typename ...experimentalCarouselConfig } container { __typename ...experimentalFlexContainerConfig } grid { __typename ...experimentalLayoutGrid } infoSection { __typename ...experimentalInfoSection } intersection { __typename ...experimentalIntersection } media { __typename ...experimentalMediaConfig } modal { __typename ...experimentalModalConfig } spacing { __typename ...experimentalSpacing } rating { __typename ...experimentalRatingConfig } textIconTooltip { __typename ...productTextInfoSection } tabs { __typename ...experimentalTabsConfig } clickable { __typename ...experimentalClickableConfig } }  fragment experimentalSignalEvent on ExperimentalSignalEvent { id successEvent { __typename ...uisPrimeClientSideAnalytics } }  fragment experimentalAccessibilityNode on ExperimentalAccessibilityNode { description importantForAccessibility role mergeDescendants }  fragment experimentalMetadata on ExperimentalMetadata { id name signalEvents { __typename ...experimentalSignalEvent } accessibilityNode { __typename ...experimentalAccessibilityNode } }  fragment experimentalComponent on ExperimentalComponent { typeClass config { __typename ...experimentalConfig } metadata { __typename ...experimentalMetadata } type }  fragment experimentalComponentWrapper on ExperimentalComponentWrapper { id childrenIds element { __typename ...experimentalComponent } }  fragment randomAccessOneContentResponse on RandomAccessOneContentResponse { id mapping { __typename ...experimentalComponentWrapper } metadata { __typename ...experimentalMetadata } }";
        }

        public Companion() {
        }
    }

    /* compiled from: RandomAccessOneQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmo/a$b;", "Lma/y0$a;", "Lmo/a$c;", "randomAccessOne", "<init>", "(Lmo/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmo/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmo/a$c;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mo.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final RandomAccessOne randomAccessOne;

        public Data(@NotNull RandomAccessOne randomAccessOne) {
            Intrinsics.checkNotNullParameter(randomAccessOne, "randomAccessOne");
            this.randomAccessOne = randomAccessOne;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RandomAccessOne getRandomAccessOne() {
            return this.randomAccessOne;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.randomAccessOne, ((Data) other).randomAccessOne);
        }

        public int hashCode() {
            return this.randomAccessOne.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(randomAccessOne=" + this.randomAccessOne + ")";
        }
    }

    /* compiled from: RandomAccessOneQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmo/a$c;", "", "", "__typename", "Loo/j4;", "randomAccessOneContentResponse", "<init>", "(Ljava/lang/String;Loo/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loo/j4;", "()Loo/j4;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mo.a$c, reason: from toString */
    public static final /* data */ class RandomAccessOne {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RandomAccessOneContentResponse randomAccessOneContentResponse;

        public RandomAccessOne(@NotNull String __typename, @NotNull RandomAccessOneContentResponse randomAccessOneContentResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(randomAccessOneContentResponse, "randomAccessOneContentResponse");
            this.__typename = __typename;
            this.randomAccessOneContentResponse = randomAccessOneContentResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RandomAccessOneContentResponse getRandomAccessOneContentResponse() {
            return this.randomAccessOneContentResponse;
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
            if (!(other instanceof RandomAccessOne)) {
                return false;
            }
            RandomAccessOne randomAccessOne = (RandomAccessOne) other;
            return Intrinsics.m123810e(this.__typename, randomAccessOne.__typename) && Intrinsics.m123810e(this.randomAccessOneContentResponse, randomAccessOne.randomAccessOneContentResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.randomAccessOneContentResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "RandomAccessOne(__typename=" + this.__typename + ", randomAccessOneContentResponse=" + this.randomAccessOneContentResponse + ")";
        }
    }

    public RandomAccessOneQuery(@NotNull ContextInput context, @NotNull String featureId, @NotNull ProductIdentifierInput productIdentifier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        this.context = context;
        this.featureId = featureId;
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
        return C46463b.m146340d(C55734a.f220897a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFeatureId() {
        return this.featureId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ProductIdentifierInput getProductIdentifier() {
        return this.productIdentifier;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m165385a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RandomAccessOneQuery)) {
            return false;
        }
        RandomAccessOneQuery randomAccessOneQuery = (RandomAccessOneQuery) other;
        return Intrinsics.m123810e(this.context, randomAccessOneQuery.context) && Intrinsics.m123810e(this.featureId, randomAccessOneQuery.featureId) && Intrinsics.m123810e(this.productIdentifier, randomAccessOneQuery.productIdentifier);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.featureId.hashCode()) * 31) + this.productIdentifier.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b6252488613f46dd3d991f0b6bd979d0ae7b9ee7d946bf5a651d468c24dbd7bb";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "RandomAccessOne";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62718a.f250053a.m195413a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C55736c.f220903a.m173911a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "RandomAccessOneQuery(context=" + this.context + ", featureId=" + this.featureId + ", productIdentifier=" + this.productIdentifier + ")";
    }
}
