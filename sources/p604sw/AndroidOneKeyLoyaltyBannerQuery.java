package p604sw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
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
import md0.OneKeyCashLoginCardDataInput;
import md0.PageLocationContextInput;
import md0.SearchContextInput;
import md0.ak2;
import md0.v33;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p655uw.OneKeyBurnSwitch;
import p655uw.OneKeyLoyaltyMessagingCard;
import p655uw.OneKeyMessagingCard;
import p655uw.OneKeyStandardMessagingCard;
import p718ww.C80989a;
import qa.InterfaceC62145g;
import tw.C74282a;
import tw.C74289h;

/* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\b5B9;=@A2B\u008b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0005\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J'\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b*\u0010\u0019J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b5\u0010?R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b@\u00106\u001a\u0004\b@\u00108R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00058\u0006¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b9\u00108R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00058\u0006¢\u0006\f\n\u0004\bA\u00106\u001a\u0004\bB\u00108R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00058\u0006¢\u0006\f\n\u0004\bB\u00106\u001a\u0004\bA\u00108R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\b=\u00108¨\u0006D"}, m122960d2 = {"Lsw/a;", "Lma/y0;", "Lsw/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "useLoyaltyCurrency", "Lmd0/zl2;", "pageLocation", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/ak2;", "packageType", "Lmd0/uh2;", "oneKeyCashLoginCardData", "Lmd0/g73;", "searchContext", "Lmd0/am2;", "pageLocationContext", "packageLOB", "<init>", "(Lmd0/u40;Lma/w0;Lmd0/zl2;Lmd0/xx1;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "i", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/zl2;", PhoneLaunchActivity.TAG, "()Lmd0/zl2;", "d", "Lmd0/xx1;", "()Lmd0/xx1;", "e", "g", "h", "j", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AndroidOneKeyLoyaltyBannerQuery implements InterfaceC46510y0<Data> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> useLoyaltyCurrency;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ak2> packageType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<OneKeyCashLoginCardDataInput> oneKeyCashLoginCardData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<SearchContextInput> searchContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PageLocationContextInput> pageLocationContext;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<xx1> packageLOB;

    /* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lsw/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m218540a() {
            return "query androidOneKeyLoyaltyBanner($context: ContextInput!, $useLoyaltyCurrency: Boolean, $pageLocation: PageLocation!, $lineOfBusiness: LineOfBusinessDomain!, $packageType: PackageType, $oneKeyCashLoginCardData: OneKeyCashLoginCardDataInput, $searchContext: SearchContextInput, $pageLocationContext: PageLocationContextInput, $packageLOB: LineOfBusinessDomain) { oneKeyLoyaltyBanner(context: $context, useLoyaltyCurrency: $useLoyaltyCurrency, pageLocation: $pageLocation, lineOfBusiness: $lineOfBusiness, packageType: $packageType, oneKeyCashLoginCardData: $oneKeyCashLoginCardData, searchContext: $searchContext, pageLocationContext: $pageLocationContext, packageLOB: $packageLOB) { element { __typename ... on OneKeyBurnSwitch { __typename ...oneKeyBurnSwitch } ... on EGDSStandardMessagingCard { __typename ...oneKeyStandardMessagingCard } ... on LoyaltyMessagingCard { __typename ...oneKeyLoyaltyMessagingCard } ... on OneKeyMessagingCard { __typename ...oneKeyMessagingCard } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsStandardSwitch on EGDSStandardSwitch { id enabled checked checkedLabel uncheckedLabel checkedDescription uncheckedDescription checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment oneKeyBurnSwitch on OneKeyBurnSwitch { switchGraphic: graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } } switch { __typename ...egdsStandardSwitch } impressionTracking { __typename ...clientSideAnalytics } }  fragment insurtechDialogTriggerAction on InsurTechDialogTriggerAction { accessibility analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment insurtechExperienceDialogTrigger on InsurTechExperienceDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } clientAction { __typename ...insurtechDialogTriggerAction } insurtechDialogAction: dialogAction insurtechDialogId: dialogId disabled primary triggerType icon { __typename ...iconFragment } }  fragment oneKeyStandardMessagingCard on EGDSStandardMessagingCard { message heading graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } ... on Illustration { id description url } } rightIcon { __typename ...icon } links { text action { target resource { value } analytics { __typename ...clientSideAnalytics } } } buttons { __typename ... on UIPrimaryButton { action { __typename ... on UILinkAction { target resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } ... on UITertiaryButton { action { __typename ... on UILinkAction { target resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } ...insurtechExperienceDialogTrigger } background impressionTracking { __typename ...clientSideAnalytics } }  fragment oneKeyLoyaltyMessagingCard on LoyaltyMessagingCard { card { __typename ...oneKeyStandardMessagingCard } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment loyaltyAnchoredCurrencyDescription on LoyaltyAnchoredCurrencyDescription { balance { __typename ...egdsStylizedText } subtitle { __typename ...egdsStylizedText } }  fragment clickstreamAnalyticsData on ClickstreamAnalyticsData { eventName eventVersion payload }  fragment loyaltyIconInfoContentSection on LoyaltyIconInfoContentSection { description heading actionText contents { __typename ... on LoyaltyStylizedText { stylizedText { __typename ...egdsStylizedText } } ... on LoyaltyAnchoredCurrencySection { anchoredBalance { __typename ...loyaltyAnchoredCurrencyDescription } posaBalance { __typename ...loyaltyAnchoredCurrencyDescription } transferIcon { __typename ...icon } } } analytics { __typename ...clickstreamAnalyticsData } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment oneKeyMessagingCard on OneKeyMessagingCard { oneKeyMessagingCardHeading: heading graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } ... on Illustration { id description url } } links { text action { target resource { value } analytics { __typename ...clientSideAnalytics } } } buttons { __typename ... on UIPrimaryButton { action { __typename ... on UILinkAction { target resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } ... on UITertiaryButton { action { __typename ... on UILinkAction { target resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } impressionTracking { __typename ...clientSideAnalytics } oneKeyMessagingCardMessage: message { contents { __typename ... on EGDSStylizedText { __typename ...egdsStylizedText } ... on LoyaltyMembershipAnchorCurrencyLink { dialog { __typename ...loyaltyIconInfoContentSection } link { __typename ...egdsInlineLink } } } text } disclaimer { __typename ... on EGDSStandardLink { __typename ...egdsStandardLink } ... on EGDSStylizedText { __typename ...egdsStylizedText } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsw/a$b;", "Lma/y0$a;", "Lsw/a$h;", "oneKeyLoyaltyBanner", "<init>", "(Lsw/a$h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsw/a$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsw/a$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OneKeyLoyaltyBanner oneKeyLoyaltyBanner;

        public Data(OneKeyLoyaltyBanner oneKeyLoyaltyBanner) {
            this.oneKeyLoyaltyBanner = oneKeyLoyaltyBanner;
        }

        /* renamed from: a, reason: from getter */
        public final OneKeyLoyaltyBanner getOneKeyLoyaltyBanner() {
            return this.oneKeyLoyaltyBanner;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.oneKeyLoyaltyBanner, ((Data) other).oneKeyLoyaltyBanner);
        }

        public int hashCode() {
            OneKeyLoyaltyBanner oneKeyLoyaltyBanner = this.oneKeyLoyaltyBanner;
            if (oneKeyLoyaltyBanner == null) {
                return 0;
            }
            return oneKeyLoyaltyBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(oneKeyLoyaltyBanner=" + this.oneKeyLoyaltyBanner + ")";
        }
    }

    /* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Lsw/a$c;", "", "", "__typename", "Lsw/a$f;", "onOneKeyBurnSwitch", "Lsw/a$d;", "onEGDSStandardMessagingCard", "Lsw/a$e;", "onLoyaltyMessagingCard", "Lsw/a$g;", "onOneKeyMessagingCard", "<init>", "(Ljava/lang/String;Lsw/a$f;Lsw/a$d;Lsw/a$e;Lsw/a$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lsw/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsw/a$f;", "Lsw/a$d;", "()Lsw/a$d;", "d", "Lsw/a$e;", "()Lsw/a$e;", "Lsw/a$g;", "()Lsw/a$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw.a$c, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnOneKeyBurnSwitch onOneKeyBurnSwitch;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSStandardMessagingCard onEGDSStandardMessagingCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnLoyaltyMessagingCard onLoyaltyMessagingCard;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final OnOneKeyMessagingCard onOneKeyMessagingCard;

        public Element(@NotNull String __typename, OnOneKeyBurnSwitch onOneKeyBurnSwitch, OnEGDSStandardMessagingCard onEGDSStandardMessagingCard, OnLoyaltyMessagingCard onLoyaltyMessagingCard, OnOneKeyMessagingCard onOneKeyMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onOneKeyBurnSwitch = onOneKeyBurnSwitch;
            this.onEGDSStandardMessagingCard = onEGDSStandardMessagingCard;
            this.onLoyaltyMessagingCard = onLoyaltyMessagingCard;
            this.onOneKeyMessagingCard = onOneKeyMessagingCard;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSStandardMessagingCard getOnEGDSStandardMessagingCard() {
            return this.onEGDSStandardMessagingCard;
        }

        /* renamed from: b, reason: from getter */
        public final OnLoyaltyMessagingCard getOnLoyaltyMessagingCard() {
            return this.onLoyaltyMessagingCard;
        }

        /* renamed from: c, reason: from getter */
        public final OnOneKeyBurnSwitch getOnOneKeyBurnSwitch() {
            return this.onOneKeyBurnSwitch;
        }

        /* renamed from: d, reason: from getter */
        public final OnOneKeyMessagingCard getOnOneKeyMessagingCard() {
            return this.onOneKeyMessagingCard;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.onOneKeyBurnSwitch, element.onOneKeyBurnSwitch) && Intrinsics.m123810e(this.onEGDSStandardMessagingCard, element.onEGDSStandardMessagingCard) && Intrinsics.m123810e(this.onLoyaltyMessagingCard, element.onLoyaltyMessagingCard) && Intrinsics.m123810e(this.onOneKeyMessagingCard, element.onOneKeyMessagingCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnOneKeyBurnSwitch onOneKeyBurnSwitch = this.onOneKeyBurnSwitch;
            int iHashCode2 = (iHashCode + (onOneKeyBurnSwitch == null ? 0 : onOneKeyBurnSwitch.hashCode())) * 31;
            OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = this.onEGDSStandardMessagingCard;
            int iHashCode3 = (iHashCode2 + (onEGDSStandardMessagingCard == null ? 0 : onEGDSStandardMessagingCard.hashCode())) * 31;
            OnLoyaltyMessagingCard onLoyaltyMessagingCard = this.onLoyaltyMessagingCard;
            int iHashCode4 = (iHashCode3 + (onLoyaltyMessagingCard == null ? 0 : onLoyaltyMessagingCard.hashCode())) * 31;
            OnOneKeyMessagingCard onOneKeyMessagingCard = this.onOneKeyMessagingCard;
            return iHashCode4 + (onOneKeyMessagingCard != null ? onOneKeyMessagingCard.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", onOneKeyBurnSwitch=" + this.onOneKeyBurnSwitch + ", onEGDSStandardMessagingCard=" + this.onEGDSStandardMessagingCard + ", onLoyaltyMessagingCard=" + this.onLoyaltyMessagingCard + ", onOneKeyMessagingCard=" + this.onOneKeyMessagingCard + ")";
        }
    }

    /* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsw/a$d;", "", "", "__typename", "Luw/z0;", "oneKeyStandardMessagingCard", "<init>", "(Ljava/lang/String;Luw/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luw/z0;", "()Luw/z0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw.a$d, reason: from toString */
    public static final /* data */ class OnEGDSStandardMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyStandardMessagingCard oneKeyStandardMessagingCard;

        public OnEGDSStandardMessagingCard(@NotNull String __typename, @NotNull OneKeyStandardMessagingCard oneKeyStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyStandardMessagingCard, "oneKeyStandardMessagingCard");
            this.__typename = __typename;
            this.oneKeyStandardMessagingCard = oneKeyStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyStandardMessagingCard getOneKeyStandardMessagingCard() {
            return this.oneKeyStandardMessagingCard;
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
            if (!(other instanceof OnEGDSStandardMessagingCard)) {
                return false;
            }
            OnEGDSStandardMessagingCard onEGDSStandardMessagingCard = (OnEGDSStandardMessagingCard) other;
            return Intrinsics.m123810e(this.__typename, onEGDSStandardMessagingCard.__typename) && Intrinsics.m123810e(this.oneKeyStandardMessagingCard, onEGDSStandardMessagingCard.oneKeyStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSStandardMessagingCard(__typename=" + this.__typename + ", oneKeyStandardMessagingCard=" + this.oneKeyStandardMessagingCard + ")";
        }
    }

    /* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsw/a$e;", "", "", "__typename", "Luw/r;", "oneKeyLoyaltyMessagingCard", "<init>", "(Ljava/lang/String;Luw/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luw/r;", "()Luw/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw.a$e, reason: from toString */
    public static final /* data */ class OnLoyaltyMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyLoyaltyMessagingCard oneKeyLoyaltyMessagingCard;

        public OnLoyaltyMessagingCard(@NotNull String __typename, @NotNull OneKeyLoyaltyMessagingCard oneKeyLoyaltyMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyLoyaltyMessagingCard, "oneKeyLoyaltyMessagingCard");
            this.__typename = __typename;
            this.oneKeyLoyaltyMessagingCard = oneKeyLoyaltyMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyLoyaltyMessagingCard getOneKeyLoyaltyMessagingCard() {
            return this.oneKeyLoyaltyMessagingCard;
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
            if (!(other instanceof OnLoyaltyMessagingCard)) {
                return false;
            }
            OnLoyaltyMessagingCard onLoyaltyMessagingCard = (OnLoyaltyMessagingCard) other;
            return Intrinsics.m123810e(this.__typename, onLoyaltyMessagingCard.__typename) && Intrinsics.m123810e(this.oneKeyLoyaltyMessagingCard, onLoyaltyMessagingCard.oneKeyLoyaltyMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyLoyaltyMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLoyaltyMessagingCard(__typename=" + this.__typename + ", oneKeyLoyaltyMessagingCard=" + this.oneKeyLoyaltyMessagingCard + ")";
        }
    }

    /* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsw/a$f;", "", "", "__typename", "Luw/k;", "oneKeyBurnSwitch", "<init>", "(Ljava/lang/String;Luw/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luw/k;", "()Luw/k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw.a$f, reason: from toString */
    public static final /* data */ class OnOneKeyBurnSwitch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyBurnSwitch oneKeyBurnSwitch;

        public OnOneKeyBurnSwitch(@NotNull String __typename, @NotNull OneKeyBurnSwitch oneKeyBurnSwitch) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyBurnSwitch, "oneKeyBurnSwitch");
            this.__typename = __typename;
            this.oneKeyBurnSwitch = oneKeyBurnSwitch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyBurnSwitch getOneKeyBurnSwitch() {
            return this.oneKeyBurnSwitch;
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
            if (!(other instanceof OnOneKeyBurnSwitch)) {
                return false;
            }
            OnOneKeyBurnSwitch onOneKeyBurnSwitch = (OnOneKeyBurnSwitch) other;
            return Intrinsics.m123810e(this.__typename, onOneKeyBurnSwitch.__typename) && Intrinsics.m123810e(this.oneKeyBurnSwitch, onOneKeyBurnSwitch.oneKeyBurnSwitch);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyBurnSwitch.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnOneKeyBurnSwitch(__typename=" + this.__typename + ", oneKeyBurnSwitch=" + this.oneKeyBurnSwitch + ")";
        }
    }

    /* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsw/a$g;", "", "", "__typename", "Luw/u;", "oneKeyMessagingCard", "<init>", "(Ljava/lang/String;Luw/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luw/u;", "()Luw/u;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw.a$g, reason: from toString */
    public static final /* data */ class OnOneKeyMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyMessagingCard oneKeyMessagingCard;

        public OnOneKeyMessagingCard(@NotNull String __typename, @NotNull OneKeyMessagingCard oneKeyMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyMessagingCard, "oneKeyMessagingCard");
            this.__typename = __typename;
            this.oneKeyMessagingCard = oneKeyMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyMessagingCard getOneKeyMessagingCard() {
            return this.oneKeyMessagingCard;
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
            if (!(other instanceof OnOneKeyMessagingCard)) {
                return false;
            }
            OnOneKeyMessagingCard onOneKeyMessagingCard = (OnOneKeyMessagingCard) other;
            return Intrinsics.m123810e(this.__typename, onOneKeyMessagingCard.__typename) && Intrinsics.m123810e(this.oneKeyMessagingCard, onOneKeyMessagingCard.oneKeyMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnOneKeyMessagingCard(__typename=" + this.__typename + ", oneKeyMessagingCard=" + this.oneKeyMessagingCard + ")";
        }
    }

    /* compiled from: AndroidOneKeyLoyaltyBannerQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsw/a$h;", "", "Lsw/a$c;", ModuleResponse.JSON_PROPERTY_ELEMENT, "<init>", "(Lsw/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsw/a$c;", "()Lsw/a$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw.a$h, reason: from toString */
    public static final /* data */ class OneKeyLoyaltyBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Element element;

        public OneKeyLoyaltyBanner(@NotNull Element element) {
            Intrinsics.checkNotNullParameter(element, "element");
            this.element = element;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Element getElement() {
            return this.element;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OneKeyLoyaltyBanner) && Intrinsics.m123810e(this.element, ((OneKeyLoyaltyBanner) other).element);
        }

        public int hashCode() {
            return this.element.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyLoyaltyBanner(element=" + this.element + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidOneKeyLoyaltyBannerQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<Boolean> useLoyaltyCurrency, @NotNull zl2 pageLocation, @NotNull xx1 lineOfBusiness, @NotNull AbstractC46506w0<? extends ak2> packageType, @NotNull AbstractC46506w0<OneKeyCashLoginCardDataInput> oneKeyCashLoginCardData, @NotNull AbstractC46506w0<SearchContextInput> searchContext, @NotNull AbstractC46506w0<PageLocationContextInput> pageLocationContext, @NotNull AbstractC46506w0<? extends xx1> packageLOB) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(useLoyaltyCurrency, "useLoyaltyCurrency");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(oneKeyCashLoginCardData, "oneKeyCashLoginCardData");
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        Intrinsics.checkNotNullParameter(pageLocationContext, "pageLocationContext");
        Intrinsics.checkNotNullParameter(packageLOB, "packageLOB");
        this.context = context;
        this.useLoyaltyCurrency = useLoyaltyCurrency;
        this.pageLocation = pageLocation;
        this.lineOfBusiness = lineOfBusiness;
        this.packageType = packageType;
        this.oneKeyCashLoginCardData = oneKeyCashLoginCardData;
        this.searchContext = searchContext;
        this.pageLocationContext = pageLocationContext;
        this.packageLOB = packageLOB;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C74282a.f300141a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<OneKeyCashLoginCardDataInput> m218533c() {
        return this.oneKeyCashLoginCardData;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<xx1> m218534d() {
        return this.packageLOB;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m218540a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<ak2> m218535e() {
        return this.packageType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidOneKeyLoyaltyBannerQuery)) {
            return false;
        }
        AndroidOneKeyLoyaltyBannerQuery androidOneKeyLoyaltyBannerQuery = (AndroidOneKeyLoyaltyBannerQuery) other;
        return Intrinsics.m123810e(this.context, androidOneKeyLoyaltyBannerQuery.context) && Intrinsics.m123810e(this.useLoyaltyCurrency, androidOneKeyLoyaltyBannerQuery.useLoyaltyCurrency) && this.pageLocation == androidOneKeyLoyaltyBannerQuery.pageLocation && this.lineOfBusiness == androidOneKeyLoyaltyBannerQuery.lineOfBusiness && Intrinsics.m123810e(this.packageType, androidOneKeyLoyaltyBannerQuery.packageType) && Intrinsics.m123810e(this.oneKeyCashLoginCardData, androidOneKeyLoyaltyBannerQuery.oneKeyCashLoginCardData) && Intrinsics.m123810e(this.searchContext, androidOneKeyLoyaltyBannerQuery.searchContext) && Intrinsics.m123810e(this.pageLocationContext, androidOneKeyLoyaltyBannerQuery.pageLocationContext) && Intrinsics.m123810e(this.packageLOB, androidOneKeyLoyaltyBannerQuery.packageLOB);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<PageLocationContextInput> m218537g() {
        return this.pageLocationContext;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<SearchContextInput> m218538h() {
        return this.searchContext;
    }

    public int hashCode() {
        return (((((((((((((((this.context.hashCode() * 31) + this.useLoyaltyCurrency.hashCode()) * 31) + this.pageLocation.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.packageType.hashCode()) * 31) + this.oneKeyCashLoginCardData.hashCode()) * 31) + this.searchContext.hashCode()) * 31) + this.pageLocationContext.hashCode()) * 31) + this.packageLOB.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<Boolean> m218539i() {
        return this.useLoyaltyCurrency;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "119d3fa36d61ee49d54b5d80b0debd01febfc0a6263cf0da25f8b83f89b12b8b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidOneKeyLoyaltyBanner";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C80989a.f334556a.m256202a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C74289h.f300155a.m234063a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidOneKeyLoyaltyBannerQuery(context=" + this.context + ", useLoyaltyCurrency=" + this.useLoyaltyCurrency + ", pageLocation=" + this.pageLocation + ", lineOfBusiness=" + this.lineOfBusiness + ", packageType=" + this.packageType + ", oneKeyCashLoginCardData=" + this.oneKeyCashLoginCardData + ", searchContext=" + this.searchContext + ", pageLocationContext=" + this.pageLocationContext + ", packageLOB=" + this.packageLOB + ")";
    }

    public /* synthetic */ AndroidOneKeyLoyaltyBannerQuery(ContextInput u40Var, AbstractC46506w0 abstractC46506w0, zl2 zl2Var, xx1 xx1Var, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(u40Var, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, zl2Var, xx1Var, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
