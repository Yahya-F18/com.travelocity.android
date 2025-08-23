package j30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import k30.C38644f;
import k30.C38648j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l30.TravellerSearchDialogCTAFragment;
import l30.TravellerSearchSummary;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.v33;
import n30.C53650b;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: TravellerSearchQuery.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000701-2'3*B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00064"}, m122960d2 = {"Lj30/b;", "Lma/y0;", "Lj30/b$d;", "Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "Lma/w0;", "", "searchTerm", "<init>", "(Lmd0/u40;Lmd0/jx2;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/jx2;", "()Lmd0/jx2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "g", "e", PhoneLaunchActivity.TAG, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j30.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class TravellerSearchQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f138418e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductIdentifierInput productIdentifier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> searchTerm;

    /* compiled from: TravellerSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj30/b$a;", "", "", "__typename", "Ll30/r1;", "travellerSearchDialogCTAFragment", "<init>", "(Ljava/lang/String;Ll30/r1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll30/r1;", "()Ll30/r1;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j30.b$a, reason: from toString */
    public static final /* data */ class CallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravellerSearchDialogCTAFragment travellerSearchDialogCTAFragment;

        public CallToAction(@NotNull String __typename, @NotNull TravellerSearchDialogCTAFragment travellerSearchDialogCTAFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travellerSearchDialogCTAFragment, "travellerSearchDialogCTAFragment");
            this.__typename = __typename;
            this.travellerSearchDialogCTAFragment = travellerSearchDialogCTAFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravellerSearchDialogCTAFragment getTravellerSearchDialogCTAFragment() {
            return this.travellerSearchDialogCTAFragment;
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
            if (!(other instanceof CallToAction)) {
                return false;
            }
            CallToAction callToAction = (CallToAction) other;
            return Intrinsics.m123810e(this.__typename, callToAction.__typename) && Intrinsics.m123810e(this.travellerSearchDialogCTAFragment, callToAction.travellerSearchDialogCTAFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travellerSearchDialogCTAFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallToAction(__typename=" + this.__typename + ", travellerSearchDialogCTAFragment=" + this.travellerSearchDialogCTAFragment + ")";
        }
    }

    /* compiled from: TravellerSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lj30/b$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j30.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m108012a() {
            return "query travellerSearchQuery($context: ContextInput!, $productIdentifier: ProductIdentifierInput!, $searchTerm: String) { travellerSearch(context: $context, productIdentifier: $productIdentifier, searchTerm: $searchTerm) { content { __typename ...travellerSearchSummary } review { __typename ...travellerSearchSummary } callToAction { __typename ...travellerSearchDialogCTAFragment } theme { __typename ...theme } noResultsMessage accessibility disclaimerText } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment plainText on EGDSPlainText { text accessibility }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment uiGraphicMark on Mark { __typename id description orientation token url { __typename ...httpURI } markSize: size }  fragment graphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url egdsElementId } ... on Mark { __typename ...uiGraphicMark } }  fragment graphicText on EGDSGraphicText { text graphic { __typename ...graphicFragment } }  fragment highlightedText on EGDSSpannableText { text inlineContent { __typename ... on EGDSPlainText { __typename ...plainText } ... on EGDSStylizedText { __typename ...egdsStylizedTextFragment } ... on EGDSGraphicText { __typename ...graphicText } } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment linkAction on UILinkAction { accessibility resource { __typename ...uri } target useRelativePath analytics { __typename ...clientSideAnalytics } }  fragment inlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...linkAction } }  fragment submitDisplay on EGDSSpannableText { text }  fragment travellerSearchFeedback on TravellerSearchFeedbackAction { clickEvent { __typename ...clickStreamEventFragment } clickAction { clickAnalytics { __typename ...clientSideAnalytics } clickEvent { __typename ...clickStreamEventFragment } } directFeedbackCallToAction { promptId eager contextValues { key value } callToAction { __typename ...inlineLink } postSubmitDisplay { __typename ...submitDisplay } } }  fragment reviewSummaryItems on ReviewSummary { footer { primary { text } text } highlightedText { __typename ...highlightedText } }  fragment itemSummary on ItemSummary { impressionAnalytics { clickAnalytics { __typename ...clientSideAnalytics } clickEvent { __typename ...clickStreamEventFragment } __typename } itemHeader reviewItems: items { __typename ...reviewSummaryItems } __typename }  fragment travellerSearchSummary on TravellerSearchSummary { heading subHeading description { graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } text __typename } highlightedText { __typename ...highlightedText } travellerSearchFeedback { title travellerSearchFeedbackActions { __typename ...travellerSearchFeedback } } items { __typename ...reviewSummaryItems } itemSummary { __typename ...itemSummary } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment action on TravellerClickAction { clickAnalytics { __typename ...clientSideAnalytics } clickEvent { __typename ...clickStreamEventFragment } __typename }  fragment travellerSearchDialogCTAFragment on TravellerSearchDialogCTA { button { __typename ...egdsButton } targetRef impressionAnalytics { __typename ...action } __typename }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment theme on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }";
        }

        public Companion() {
        }
    }

    /* compiled from: TravellerSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj30/b$c;", "", "", "__typename", "Ll30/l2;", "travellerSearchSummary", "<init>", "(Ljava/lang/String;Ll30/l2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll30/l2;", "()Ll30/l2;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j30.b$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravellerSearchSummary travellerSearchSummary;

        public Content(@NotNull String __typename, @NotNull TravellerSearchSummary travellerSearchSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travellerSearchSummary, "travellerSearchSummary");
            this.__typename = __typename;
            this.travellerSearchSummary = travellerSearchSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravellerSearchSummary getTravellerSearchSummary() {
            return this.travellerSearchSummary;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.travellerSearchSummary, content.travellerSearchSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travellerSearchSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", travellerSearchSummary=" + this.travellerSearchSummary + ")";
        }
    }

    /* compiled from: TravellerSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lj30/b$d;", "Lma/y0$a;", "Lj30/b$g;", "travellerSearch", "<init>", "(Lj30/b$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lj30/b$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lj30/b$g;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j30.b$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TravellerSearch travellerSearch;

        public Data(TravellerSearch travellerSearch) {
            this.travellerSearch = travellerSearch;
        }

        /* renamed from: a, reason: from getter */
        public final TravellerSearch getTravellerSearch() {
            return this.travellerSearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.travellerSearch, ((Data) other).travellerSearch);
        }

        public int hashCode() {
            TravellerSearch travellerSearch = this.travellerSearch;
            if (travellerSearch == null) {
                return 0;
            }
            return travellerSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(travellerSearch=" + this.travellerSearch + ")";
        }
    }

    /* compiled from: TravellerSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj30/b$e;", "", "", "__typename", "Ll30/l2;", "travellerSearchSummary", "<init>", "(Ljava/lang/String;Ll30/l2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll30/l2;", "()Ll30/l2;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j30.b$e, reason: from toString */
    public static final /* data */ class Review {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravellerSearchSummary travellerSearchSummary;

        public Review(@NotNull String __typename, @NotNull TravellerSearchSummary travellerSearchSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travellerSearchSummary, "travellerSearchSummary");
            this.__typename = __typename;
            this.travellerSearchSummary = travellerSearchSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravellerSearchSummary getTravellerSearchSummary() {
            return this.travellerSearchSummary;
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
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return Intrinsics.m123810e(this.__typename, review.__typename) && Intrinsics.m123810e(this.travellerSearchSummary, review.travellerSearchSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travellerSearchSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Review(__typename=" + this.__typename + ", travellerSearchSummary=" + this.travellerSearchSummary + ")";
        }
    }

    /* compiled from: TravellerSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj30/b$f;", "", "", "__typename", "Ll30/y0;", "theme", "<init>", "(Ljava/lang/String;Ll30/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll30/y0;", "()Ll30/y0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j30.b$f, reason: from toString */
    public static final /* data */ class Theme {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final l30.Theme theme;

        public Theme(@NotNull String __typename, @NotNull l30.Theme theme) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(theme, "theme");
            this.__typename = __typename;
            this.theme = theme;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final l30.Theme getTheme() {
            return this.theme;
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
            if (!(other instanceof Theme)) {
                return false;
            }
            Theme theme = (Theme) other;
            return Intrinsics.m123810e(this.__typename, theme.__typename) && Intrinsics.m123810e(this.theme, theme.theme);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.theme.hashCode();
        }

        @NotNull
        public String toString() {
            return "Theme(__typename=" + this.__typename + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: TravellerSearchQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\u0011R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b#\u0010\u0011¨\u0006)"}, m122960d2 = {"Lj30/b$g;", "", "Lj30/b$c;", "content", "Lj30/b$e;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "Lj30/b$a;", "callToAction", "Lj30/b$f;", "theme", "", "noResultsMessage", Constants.HOTEL_FILTER_ACCESSIBILITY, "disclaimerText", "<init>", "(Lj30/b$c;Lj30/b$e;Lj30/b$a;Lj30/b$f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lj30/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lj30/b$c;", "b", "Lj30/b$e;", PhoneLaunchActivity.TAG, "()Lj30/b$e;", "Lj30/b$a;", "()Lj30/b$a;", "d", "Lj30/b$f;", "g", "()Lj30/b$f;", "e", "Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j30.b$g, reason: from toString */
    public static final /* data */ class TravellerSearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Content content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Review review;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CallToAction callToAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Theme theme;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String noResultsMessage;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String disclaimerText;

        public TravellerSearch(Content content, Review review, CallToAction callToAction, Theme theme, String str, String str2, String str3) {
            this.content = content;
            this.review = review;
            this.callToAction = callToAction;
            this.theme = theme;
            this.noResultsMessage = str;
            this.accessibility = str2;
            this.disclaimerText = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final CallToAction getCallToAction() {
            return this.callToAction;
        }

        /* renamed from: c, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        /* renamed from: d, reason: from getter */
        public final String getDisclaimerText() {
            return this.disclaimerText;
        }

        /* renamed from: e, reason: from getter */
        public final String getNoResultsMessage() {
            return this.noResultsMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravellerSearch)) {
                return false;
            }
            TravellerSearch travellerSearch = (TravellerSearch) other;
            return Intrinsics.m123810e(this.content, travellerSearch.content) && Intrinsics.m123810e(this.review, travellerSearch.review) && Intrinsics.m123810e(this.callToAction, travellerSearch.callToAction) && Intrinsics.m123810e(this.theme, travellerSearch.theme) && Intrinsics.m123810e(this.noResultsMessage, travellerSearch.noResultsMessage) && Intrinsics.m123810e(this.accessibility, travellerSearch.accessibility) && Intrinsics.m123810e(this.disclaimerText, travellerSearch.disclaimerText);
        }

        /* renamed from: f, reason: from getter */
        public final Review getReview() {
            return this.review;
        }

        /* renamed from: g, reason: from getter */
        public final Theme getTheme() {
            return this.theme;
        }

        public int hashCode() {
            Content content = this.content;
            int iHashCode = (content == null ? 0 : content.hashCode()) * 31;
            Review review = this.review;
            int iHashCode2 = (iHashCode + (review == null ? 0 : review.hashCode())) * 31;
            CallToAction callToAction = this.callToAction;
            int iHashCode3 = (iHashCode2 + (callToAction == null ? 0 : callToAction.hashCode())) * 31;
            Theme theme = this.theme;
            int iHashCode4 = (iHashCode3 + (theme == null ? 0 : theme.hashCode())) * 31;
            String str = this.noResultsMessage;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.accessibility;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.disclaimerText;
            return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TravellerSearch(content=" + this.content + ", review=" + this.review + ", callToAction=" + this.callToAction + ", theme=" + this.theme + ", noResultsMessage=" + this.noResultsMessage + ", accessibility=" + this.accessibility + ", disclaimerText=" + this.disclaimerText + ")";
        }
    }

    public TravellerSearchQuery(@NotNull ContextInput context, @NotNull ProductIdentifierInput productIdentifier, @NotNull AbstractC46506w0<String> searchTerm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        this.context = context;
        this.productIdentifier = productIdentifier;
        this.searchTerm = searchTerm;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C38644f.f149465a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ProductIdentifierInput getProductIdentifier() {
        return this.productIdentifier;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m108009c() {
        return this.searchTerm;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m108012a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravellerSearchQuery)) {
            return false;
        }
        TravellerSearchQuery travellerSearchQuery = (TravellerSearchQuery) other;
        return Intrinsics.m123810e(this.context, travellerSearchQuery.context) && Intrinsics.m123810e(this.productIdentifier, travellerSearchQuery.productIdentifier) && Intrinsics.m123810e(this.searchTerm, travellerSearchQuery.searchTerm);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.productIdentifier.hashCode()) * 31) + this.searchTerm.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "2e8c9e186126b8b91f7f33a45dd75b7950ca34b1218e5495394ff737069172b8";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "travellerSearchQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C53650b.f214917a.m168262a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C38648j.f149477a.m115574a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "TravellerSearchQuery(context=" + this.context + ", productIdentifier=" + this.productIdentifier + ", searchTerm=" + this.searchTerm + ")";
    }

    public /* synthetic */ TravellerSearchQuery(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, productIdentifierInput, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
