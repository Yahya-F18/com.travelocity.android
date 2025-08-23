package x20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import d30.C21216e;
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
import md0.SponsoredContentContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import y20.C84706q;
import y20.C84710u;
import z20.MarqueeSponsoredContent;

/* compiled from: MarqueesSponsoredQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005(,+-%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006."}, m122960d2 = {"Lx20/e;", "Lma/y0;", "Lx20/e$b;", "Lmd0/u40;", "context", "Lmd0/sl3;", "sponsoredContentContext", "<init>", "(Lmd0/u40;Lmd0/sl3;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/sl3;", "()Lmd0/sl3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x20.e, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class MarqueesSponsoredQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f336717d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SponsoredContentContextInput sponsoredContentContext;

    /* compiled from: MarqueesSponsoredQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lx20/e$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m257976a() {
            return "query marqueesSponsored($context: ContextInput!, $sponsoredContentContext: SponsoredContentContextInput!) { sponsoredContent { marquees(context: $context, sponsoredContentContext: $sponsoredContentContext) { primary { __typename ...marqueeSponsoredContent } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment adTransparencyButton on AdTransparencyButton { accessibility disabled primary size icon { __typename ...icon } analyticsPayload actionId }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment adTransparencyTrigger on AdTransparencyTrigger { adTransparencyId adTransparencyButton { __typename ...adTransparencyButton } adTransparencyOverlaySkeleton { title error { description icon { __typename ...icon } button { __typename ...uiPrimaryButton } allowedRetryAttempts exceededAttemptsMessage } } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment sponsoredContentLogo on SponsoredContentLogo { standard { description url { value } size } darkMode { description url { value } size } }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment videoResource on VideoResource { url { __typename ...uri } thumbnail { __typename ...uri } }  fragment sponsoredContentVideoAnalytics on SponsoredContentVideoAnalytics { closeAnalytics { __typename ...clientSideAnalytics } firstQuartileAnalytics { __typename ...clientSideAnalytics } midpointAnalytics { __typename ...clientSideAnalytics } thirdQuartileAnalytics { __typename ...clientSideAnalytics } videoCompleteAnalytics { __typename ...clientSideAnalytics } videoBufferingAnalytics { __typename ...clientSideAnalytics } pauseAnalytics { __typename ...clientSideAnalytics } resumeAnalytics { __typename ...clientSideAnalytics } closeAnalytics { __typename ...clientSideAnalytics } muteAnalytics { __typename ...clientSideAnalytics } unmuteAnalytics { __typename ...clientSideAnalytics } viewAnalytics { __typename ...clientSideAnalytics } previewClickAnalytics { __typename ...clientSideAnalytics } orientationChangeAnalytics { __typename ...clientSideAnalytics } }  fragment videoAnalyticsPayload on SponsoredVideoAnalyticsPayload { videoBufferingAnalytics videoMuteAnalytics videoPauseAnalytics videoPlayAnalytics videoPresentedAnalytics videoProgressAnalytics videoUnmuteAnalytics }  fragment videoTextTrack on VideoTextTrack { label src srclang }  fragment sponsoredContentVideo on SponsoredContentVideo { description previewDuration videoAccessibility volumeButtonAccessibility url { __typename ...uri } link { analytics { __typename ...clientSideAnalytics } } thumbnail { __typename ...uri } firstQuartileAnalytics { __typename ...uisPrimeClientSideAnalytics } midpointAnalytics { __typename ...uisPrimeClientSideAnalytics } muteAnalytics { __typename ...uisPrimeClientSideAnalytics } thirdQuartileAnalytics { __typename ...uisPrimeClientSideAnalytics } unmuteAnalytics { __typename ...uisPrimeClientSideAnalytics } videoBufferingAnalytics { __typename ...uisPrimeClientSideAnalytics } videoCompleteAnalytics { __typename ...uisPrimeClientSideAnalytics } viewAnalytics { __typename ...uisPrimeClientSideAnalytics } verticalVideo { __typename ...videoResource } horizontalVideo { __typename ...videoResource } analytics { __typename ...sponsoredContentVideoAnalytics } videoAnalyticsPayload { __typename ...videoAnalyticsPayload } audioDescriptions { __typename ...videoTextTrack } closedCaptions { __typename ...videoTextTrack } }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsOverlayButton on EGDSOverlayButton { accessibility action { __typename ...uiLinkAction } analytics { __typename ...clientSideAnalytics } disabled egdsElementId icon { __typename ...icon } primary }  fragment marqueeSponsoredContent on SponsoredContentMarquee { adTransparencyTrigger { __typename ...adTransparencyTrigger } badge { text } heading paragraph image { __typename ...image } logo { __typename ...sponsoredContentLogo } link { analytics { __typename ...clientSideIncludeURLsAnalytics } resource { __typename ...uri } } beacons { renderBeacons viewabilityBeacon } viewedImpressionAnalytics { __typename ...uisPrimeClientSideAnalytics } video { __typename ...sponsoredContentVideo } callToAction { __typename ...egdsOverlayButton } presentedAnalytics selectedAnalytics }";
        }

        public Companion() {
        }
    }

    /* compiled from: MarqueesSponsoredQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lx20/e$b;", "Lma/y0$a;", "Lx20/e$e;", "sponsoredContent", "<init>", "(Lx20/e$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx20/e$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx20/e$e;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.e$b, reason: from toString */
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

    /* compiled from: MarqueesSponsoredQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lx20/e$c;", "", "", "Lx20/e$d;", "primary", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.e$c, reason: from toString */
    public static final /* data */ class Marquees {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Primary> primary;

        public Marquees(@NotNull List<Primary> primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
        }

        @NotNull
        /* renamed from: a */
        public final List<Primary> m257978a() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Marquees) && Intrinsics.m123810e(this.primary, ((Marquees) other).primary);
        }

        public int hashCode() {
            return this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Marquees(primary=" + this.primary + ")";
        }
    }

    /* compiled from: MarqueesSponsoredQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx20/e$d;", "", "", "__typename", "Lz20/b1;", "marqueeSponsoredContent", "<init>", "(Ljava/lang/String;Lz20/b1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/b1;", "()Lz20/b1;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.e$d, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MarqueeSponsoredContent marqueeSponsoredContent;

        public Primary(@NotNull String __typename, @NotNull MarqueeSponsoredContent marqueeSponsoredContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(marqueeSponsoredContent, "marqueeSponsoredContent");
            this.__typename = __typename;
            this.marqueeSponsoredContent = marqueeSponsoredContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MarqueeSponsoredContent getMarqueeSponsoredContent() {
            return this.marqueeSponsoredContent;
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
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.marqueeSponsoredContent, primary.marqueeSponsoredContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.marqueeSponsoredContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", marqueeSponsoredContent=" + this.marqueeSponsoredContent + ")";
        }
    }

    /* compiled from: MarqueesSponsoredQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lx20/e$e;", "", "Lx20/e$c;", "marquees", "<init>", "(Lx20/e$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx20/e$c;", "()Lx20/e$c;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x20.e$e, reason: from toString */
    public static final /* data */ class SponsoredContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Marquees marquees;

        public SponsoredContent(Marquees marquees) {
            this.marquees = marquees;
        }

        /* renamed from: a, reason: from getter */
        public final Marquees getMarquees() {
            return this.marquees;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SponsoredContent) && Intrinsics.m123810e(this.marquees, ((SponsoredContent) other).marquees);
        }

        public int hashCode() {
            Marquees marquees = this.marquees;
            if (marquees == null) {
                return 0;
            }
            return marquees.hashCode();
        }

        @NotNull
        public String toString() {
            return "SponsoredContent(marquees=" + this.marquees + ")";
        }
    }

    public MarqueesSponsoredQuery(@NotNull ContextInput context, @NotNull SponsoredContentContextInput sponsoredContentContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sponsoredContentContext, "sponsoredContentContext");
        this.context = context;
        this.sponsoredContentContext = sponsoredContentContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C84706q.f348892a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SponsoredContentContextInput getSponsoredContentContext() {
        return this.sponsoredContentContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m257976a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarqueesSponsoredQuery)) {
            return false;
        }
        MarqueesSponsoredQuery marqueesSponsoredQuery = (MarqueesSponsoredQuery) other;
        return Intrinsics.m123810e(this.context, marqueesSponsoredQuery.context) && Intrinsics.m123810e(this.sponsoredContentContext, marqueesSponsoredQuery.sponsoredContentContext);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.sponsoredContentContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "425fe8fe7df255261547c6318ae65c63c32aa5db75124a82cbbebdadd7b7064d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "marqueesSponsored";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C21216e.f73122a.m62355a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C84710u.f348904a.m266701a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "MarqueesSponsoredQuery(context=" + this.context + ", sponsoredContentContext=" + this.sponsoredContentContext + ")";
    }
}
