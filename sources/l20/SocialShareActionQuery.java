package l20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m20.C45976b;
import m20.C45985k;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ShareDestinationContextInput;
import md0.sk3;
import md0.v33;
import md0.xx1;
import md0.y93;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import s20.FullAnalytics;
import u20.C74672a;

/* compiled from: SocialShareActionQuery.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000b0@.>?9A;B72B]\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b&\u0010\u0014J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u001b2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b0\u00105\u001a\u0004\b.\u00106R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b7\u0010=R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b>\u0010<\u001a\u0004\b;\u0010=R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b8\u0006¢\u0006\f\n\u0004\b9\u0010<\u001a\u0004\b>\u0010=¨\u0006C"}, m122960d2 = {"Ll20/a;", "Lma/y0;", "Ll20/a$c;", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/v93;", "destinationContext", "Lmd0/u40;", "context", "Lmd0/sk3;", "strategy", "Lma/w0;", "", "optionalPageId", "referrerUrl", "Lmd0/y93;", "shareType", "<init>", "(Lmd0/xx1;Lmd0/v93;Lmd0/u40;Lmd0/sk3;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xx1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/xx1;", "b", "Lmd0/v93;", "()Lmd0/v93;", "Lmd0/u40;", "()Lmd0/u40;", "d", "Lmd0/sk3;", "g", "()Lmd0/sk3;", "e", "Lma/w0;", "()Lma/w0;", PhoneLaunchActivity.TAG, "h", "k", "i", "j", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l20.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SocialShareActionQuery implements InterfaceC46510y0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareDestinationContextInput destinationContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final sk3 strategy;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> optionalPageId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referrerUrl;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<y93> shareType;

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll20/a$a;", "", "", "__typename", "Ll20/a$f;", "onSocialShareAnalytics", "<init>", "(Ljava/lang/String;Ll20/a$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll20/a$f;", "()Ll20/a$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnSocialShareAnalytics onSocialShareAnalytics;

        public Analytics(@NotNull String __typename, @NotNull OnSocialShareAnalytics onSocialShareAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onSocialShareAnalytics, "onSocialShareAnalytics");
            this.__typename = __typename;
            this.onSocialShareAnalytics = onSocialShareAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnSocialShareAnalytics getOnSocialShareAnalytics() {
            return this.onSocialShareAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.onSocialShareAnalytics, analytics.onSocialShareAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onSocialShareAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", onSocialShareAnalytics=" + this.onSocialShareAnalytics + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ll20/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m134919a() {
            return "query SocialShareAction($lineOfBusiness: LineOfBusinessDomain!, $destinationContext: ShareDestinationContextInput!, $context: ContextInput!, $strategy: SocialShareStrategy!, $optionalPageId: String, $referrerUrl: String, $shareType: ShareType) { socialShareAction(lineOfBusiness: $lineOfBusiness, destinationContext: $destinationContext, context: $context, strategy: $strategy, optionalPageId: $optionalPageId, referrerUrl: $referrerUrl, shareType: $shareType) { analytics { __typename ... on SocialShareAnalytics { __typename ...fullAnalytics } } serverSideErrorToast { __typename ... on SocialShareErrorToast { __typename ...serverSideErrorToast } } shareContent { __typename ... on EGDSSpannableText { __typename ...shareContent } } shareSheet { __typename ... on CustomSocialShareSheet { __typename ...shareSheet } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment fullAnalytics on SocialShareAnalytics { clickAnalytics { __typename ... on ClientSideAnalytics { __typename ...clientSideAnalytics } } closeAnalytics { __typename ... on ClientSideAnalytics { __typename ...clientSideAnalytics } } impressionAnalytics { __typename ... on ClientSideAnalytics { __typename ...clientSideAnalytics } } successAnalytics { __typename ... on ClientSideAnalytics { __typename ...clientSideAnalytics } } }  fragment serverSideErrorToast on SocialShareErrorToast { analytics { __typename ... on ClientSideAnalytics { __typename ...clientSideAnalytics } } text }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment shareContent on EGDSSpannableText { egdsElementId text inlineContent { __typename ... on EGDSPlainText { __typename ...egdsPlainText } ... on EGDSHeading { __typename ...egdsHeading } ... on EGDSStylizedText { __typename ...egdsStylizedText } ... on EGDSStandardLink { __typename ...egdsStandardLink } ... on EGDSGraphicText { __typename ...egdsGraphicText } ... on EGDSInlineLink { __typename ...egdsInlineLink } } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsImageCard on EGDSImageCard { description id image { __typename ...image } subTitle title }  fragment clipboardURI on ClipboardURI { __typename body value }  fragment fbMessengerURI on FBMessengerURI { __typename text value }  fragment smsToURI on SMSToURI { __typename body value }  fragment selfReferencedURI on SelfReferencedURI { value fragment }  fragment whatsappURI on WhatsappURI { __typename text value }  fragment allShareContent on SocialShareContent { shareUrl { __typename value ...clipboardURI ...fbMessengerURI ...geoURI ...httpURI ...mailToURI ...smsToURI ...selfReferencedURI ...telURI ...whatsappURI } }  fragment shareSheet on CustomSocialShareSheet { card { __typename ...egdsImageCard } revealActions { __typename ...clientSideAnalytics } socialMediaButtons { __typename graphic { __typename ...UIGraphicFragment } shareContent { __typename ...allShareContent } analytics { __typename ... on SocialShareAnalytics { __typename ...fullAnalytics } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ll20/a$c;", "Lma/y0$a;", "Ll20/a$k;", "socialShareAction", "<init>", "(Ll20/a$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ll20/a$k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll20/a$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SocialShareAction socialShareAction;

        public Data(@NotNull SocialShareAction socialShareAction) {
            Intrinsics.checkNotNullParameter(socialShareAction, "socialShareAction");
            this.socialShareAction = socialShareAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SocialShareAction getSocialShareAction() {
            return this.socialShareAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.socialShareAction, ((Data) other).socialShareAction);
        }

        public int hashCode() {
            return this.socialShareAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(socialShareAction=" + this.socialShareAction + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll20/a$d;", "", "", "__typename", "Ls20/a0;", "shareSheet", "<init>", "(Ljava/lang/String;Ls20/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls20/a0;", "()Ls20/a0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$d, reason: from toString */
    public static final /* data */ class OnCustomSocialShareSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s20.ShareSheet shareSheet;

        public OnCustomSocialShareSheet(@NotNull String __typename, @NotNull s20.ShareSheet shareSheet) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shareSheet, "shareSheet");
            this.__typename = __typename;
            this.shareSheet = shareSheet;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s20.ShareSheet getShareSheet() {
            return this.shareSheet;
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
            if (!(other instanceof OnCustomSocialShareSheet)) {
                return false;
            }
            OnCustomSocialShareSheet onCustomSocialShareSheet = (OnCustomSocialShareSheet) other;
            return Intrinsics.m123810e(this.__typename, onCustomSocialShareSheet.__typename) && Intrinsics.m123810e(this.shareSheet, onCustomSocialShareSheet.shareSheet);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shareSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCustomSocialShareSheet(__typename=" + this.__typename + ", shareSheet=" + this.shareSheet + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll20/a$e;", "", "", "__typename", "Ls20/r;", "shareContent", "<init>", "(Ljava/lang/String;Ls20/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls20/r;", "()Ls20/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$e, reason: from toString */
    public static final /* data */ class OnEGDSSpannableText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s20.ShareContent shareContent;

        public OnEGDSSpannableText(@NotNull String __typename, @NotNull s20.ShareContent shareContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shareContent, "shareContent");
            this.__typename = __typename;
            this.shareContent = shareContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s20.ShareContent getShareContent() {
            return this.shareContent;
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
            if (!(other instanceof OnEGDSSpannableText)) {
                return false;
            }
            OnEGDSSpannableText onEGDSSpannableText = (OnEGDSSpannableText) other;
            return Intrinsics.m123810e(this.__typename, onEGDSSpannableText.__typename) && Intrinsics.m123810e(this.shareContent, onEGDSSpannableText.shareContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shareContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSSpannableText(__typename=" + this.__typename + ", shareContent=" + this.shareContent + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll20/a$f;", "", "", "__typename", "Ls20/d;", "fullAnalytics", "<init>", "(Ljava/lang/String;Ls20/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls20/d;", "()Ls20/d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$f, reason: from toString */
    public static final /* data */ class OnSocialShareAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FullAnalytics fullAnalytics;

        public OnSocialShareAnalytics(@NotNull String __typename, @NotNull FullAnalytics fullAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fullAnalytics, "fullAnalytics");
            this.__typename = __typename;
            this.fullAnalytics = fullAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FullAnalytics getFullAnalytics() {
            return this.fullAnalytics;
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
            if (!(other instanceof OnSocialShareAnalytics)) {
                return false;
            }
            OnSocialShareAnalytics onSocialShareAnalytics = (OnSocialShareAnalytics) other;
            return Intrinsics.m123810e(this.__typename, onSocialShareAnalytics.__typename) && Intrinsics.m123810e(this.fullAnalytics, onSocialShareAnalytics.fullAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fullAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSocialShareAnalytics(__typename=" + this.__typename + ", fullAnalytics=" + this.fullAnalytics + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll20/a$g;", "", "", "__typename", "Ls20/n;", "serverSideErrorToast", "<init>", "(Ljava/lang/String;Ls20/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls20/n;", "()Ls20/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$g, reason: from toString */
    public static final /* data */ class OnSocialShareErrorToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s20.ServerSideErrorToast serverSideErrorToast;

        public OnSocialShareErrorToast(@NotNull String __typename, @NotNull s20.ServerSideErrorToast serverSideErrorToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(serverSideErrorToast, "serverSideErrorToast");
            this.__typename = __typename;
            this.serverSideErrorToast = serverSideErrorToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s20.ServerSideErrorToast getServerSideErrorToast() {
            return this.serverSideErrorToast;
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
            if (!(other instanceof OnSocialShareErrorToast)) {
                return false;
            }
            OnSocialShareErrorToast onSocialShareErrorToast = (OnSocialShareErrorToast) other;
            return Intrinsics.m123810e(this.__typename, onSocialShareErrorToast.__typename) && Intrinsics.m123810e(this.serverSideErrorToast, onSocialShareErrorToast.serverSideErrorToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.serverSideErrorToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSocialShareErrorToast(__typename=" + this.__typename + ", serverSideErrorToast=" + this.serverSideErrorToast + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll20/a$h;", "", "", "__typename", "Ll20/a$g;", "onSocialShareErrorToast", "<init>", "(Ljava/lang/String;Ll20/a$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll20/a$g;", "()Ll20/a$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$h, reason: from toString */
    public static final /* data */ class ServerSideErrorToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnSocialShareErrorToast onSocialShareErrorToast;

        public ServerSideErrorToast(@NotNull String __typename, @NotNull OnSocialShareErrorToast onSocialShareErrorToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onSocialShareErrorToast, "onSocialShareErrorToast");
            this.__typename = __typename;
            this.onSocialShareErrorToast = onSocialShareErrorToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnSocialShareErrorToast getOnSocialShareErrorToast() {
            return this.onSocialShareErrorToast;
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
            if (!(other instanceof ServerSideErrorToast)) {
                return false;
            }
            ServerSideErrorToast serverSideErrorToast = (ServerSideErrorToast) other;
            return Intrinsics.m123810e(this.__typename, serverSideErrorToast.__typename) && Intrinsics.m123810e(this.onSocialShareErrorToast, serverSideErrorToast.onSocialShareErrorToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onSocialShareErrorToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerSideErrorToast(__typename=" + this.__typename + ", onSocialShareErrorToast=" + this.onSocialShareErrorToast + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll20/a$i;", "", "", "__typename", "Ll20/a$e;", "onEGDSSpannableText", "<init>", "(Ljava/lang/String;Ll20/a$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll20/a$e;", "()Ll20/a$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$i, reason: from toString */
    public static final /* data */ class ShareContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGDSSpannableText onEGDSSpannableText;

        public ShareContent(@NotNull String __typename, @NotNull OnEGDSSpannableText onEGDSSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGDSSpannableText, "onEGDSSpannableText");
            this.__typename = __typename;
            this.onEGDSSpannableText = onEGDSSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnEGDSSpannableText getOnEGDSSpannableText() {
            return this.onEGDSSpannableText;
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
            if (!(other instanceof ShareContent)) {
                return false;
            }
            ShareContent shareContent = (ShareContent) other;
            return Intrinsics.m123810e(this.__typename, shareContent.__typename) && Intrinsics.m123810e(this.onEGDSSpannableText, shareContent.onEGDSSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onEGDSSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareContent(__typename=" + this.__typename + ", onEGDSSpannableText=" + this.onEGDSSpannableText + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll20/a$j;", "", "", "__typename", "Ll20/a$d;", "onCustomSocialShareSheet", "<init>", "(Ljava/lang/String;Ll20/a$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll20/a$d;", "()Ll20/a$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$j, reason: from toString */
    public static final /* data */ class ShareSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnCustomSocialShareSheet onCustomSocialShareSheet;

        public ShareSheet(@NotNull String __typename, @NotNull OnCustomSocialShareSheet onCustomSocialShareSheet) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onCustomSocialShareSheet, "onCustomSocialShareSheet");
            this.__typename = __typename;
            this.onCustomSocialShareSheet = onCustomSocialShareSheet;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnCustomSocialShareSheet getOnCustomSocialShareSheet() {
            return this.onCustomSocialShareSheet;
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
            if (!(other instanceof ShareSheet)) {
                return false;
            }
            ShareSheet shareSheet = (ShareSheet) other;
            return Intrinsics.m123810e(this.__typename, shareSheet.__typename) && Intrinsics.m123810e(this.onCustomSocialShareSheet, shareSheet.onCustomSocialShareSheet);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onCustomSocialShareSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareSheet(__typename=" + this.__typename + ", onCustomSocialShareSheet=" + this.onCustomSocialShareSheet + ")";
        }
    }

    /* compiled from: SocialShareActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Ll20/a$k;", "", "Ll20/a$a;", "analytics", "Ll20/a$h;", "serverSideErrorToast", "Ll20/a$i;", "shareContent", "Ll20/a$j;", "shareSheet", "<init>", "(Ll20/a$a;Ll20/a$h;Ll20/a$i;Ll20/a$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll20/a$a;", "()Ll20/a$a;", "b", "Ll20/a$h;", "()Ll20/a$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll20/a$i;", "()Ll20/a$i;", "d", "Ll20/a$j;", "()Ll20/a$j;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l20.a$k, reason: from toString */
    public static final /* data */ class SocialShareAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ServerSideErrorToast serverSideErrorToast;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ShareContent shareContent;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ShareSheet shareSheet;

        public SocialShareAction(Analytics analytics, ServerSideErrorToast serverSideErrorToast, ShareContent shareContent, ShareSheet shareSheet) {
            this.analytics = analytics;
            this.serverSideErrorToast = serverSideErrorToast;
            this.shareContent = shareContent;
            this.shareSheet = shareSheet;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final ServerSideErrorToast getServerSideErrorToast() {
            return this.serverSideErrorToast;
        }

        /* renamed from: c, reason: from getter */
        public final ShareContent getShareContent() {
            return this.shareContent;
        }

        /* renamed from: d, reason: from getter */
        public final ShareSheet getShareSheet() {
            return this.shareSheet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SocialShareAction)) {
                return false;
            }
            SocialShareAction socialShareAction = (SocialShareAction) other;
            return Intrinsics.m123810e(this.analytics, socialShareAction.analytics) && Intrinsics.m123810e(this.serverSideErrorToast, socialShareAction.serverSideErrorToast) && Intrinsics.m123810e(this.shareContent, socialShareAction.shareContent) && Intrinsics.m123810e(this.shareSheet, socialShareAction.shareSheet);
        }

        public int hashCode() {
            Analytics analytics = this.analytics;
            int iHashCode = (analytics == null ? 0 : analytics.hashCode()) * 31;
            ServerSideErrorToast serverSideErrorToast = this.serverSideErrorToast;
            int iHashCode2 = (iHashCode + (serverSideErrorToast == null ? 0 : serverSideErrorToast.hashCode())) * 31;
            ShareContent shareContent = this.shareContent;
            int iHashCode3 = (iHashCode2 + (shareContent == null ? 0 : shareContent.hashCode())) * 31;
            ShareSheet shareSheet = this.shareSheet;
            return iHashCode3 + (shareSheet != null ? shareSheet.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SocialShareAction(analytics=" + this.analytics + ", serverSideErrorToast=" + this.serverSideErrorToast + ", shareContent=" + this.shareContent + ", shareSheet=" + this.shareSheet + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialShareActionQuery(@NotNull xx1 lineOfBusiness, @NotNull ShareDestinationContextInput destinationContext, @NotNull ContextInput context, @NotNull sk3 strategy, @NotNull AbstractC46506w0<String> optionalPageId, @NotNull AbstractC46506w0<String> referrerUrl, @NotNull AbstractC46506w0<? extends y93> shareType) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(destinationContext, "destinationContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(optionalPageId, "optionalPageId");
        Intrinsics.checkNotNullParameter(referrerUrl, "referrerUrl");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        this.lineOfBusiness = lineOfBusiness;
        this.destinationContext = destinationContext;
        this.context = context;
        this.strategy = strategy;
        this.optionalPageId = optionalPageId;
        this.referrerUrl = referrerUrl;
        this.shareType = shareType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C45976b.f184841a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ShareDestinationContextInput getDestinationContext() {
        return this.destinationContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m134913d() {
        return this.optionalPageId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m134919a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m134914e() {
        return this.referrerUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialShareActionQuery)) {
            return false;
        }
        SocialShareActionQuery socialShareActionQuery = (SocialShareActionQuery) other;
        return this.lineOfBusiness == socialShareActionQuery.lineOfBusiness && Intrinsics.m123810e(this.destinationContext, socialShareActionQuery.destinationContext) && Intrinsics.m123810e(this.context, socialShareActionQuery.context) && this.strategy == socialShareActionQuery.strategy && Intrinsics.m123810e(this.optionalPageId, socialShareActionQuery.optionalPageId) && Intrinsics.m123810e(this.referrerUrl, socialShareActionQuery.referrerUrl) && Intrinsics.m123810e(this.shareType, socialShareActionQuery.shareType);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<y93> m134915f() {
        return this.shareType;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final sk3 getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        return (((((((((((this.lineOfBusiness.hashCode() * 31) + this.destinationContext.hashCode()) * 31) + this.context.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.optionalPageId.hashCode()) * 31) + this.referrerUrl.hashCode()) * 31) + this.shareType.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "16df47bdd159a725d7f24081524cab22e650ef42caec1840a34eb38069a2b32e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SocialShareAction";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C74672a.f301903a.m234854a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C45985k.f184859a.m144865a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SocialShareActionQuery(lineOfBusiness=" + this.lineOfBusiness + ", destinationContext=" + this.destinationContext + ", context=" + this.context + ", strategy=" + this.strategy + ", optionalPageId=" + this.optionalPageId + ", referrerUrl=" + this.referrerUrl + ", shareType=" + this.shareType + ")";
    }
}
