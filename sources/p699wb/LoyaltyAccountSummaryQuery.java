package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsStandardBadge;
import ke.EgdsThemeProvider;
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
import md0.t52;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79529k0;
import p734xb.C82123k9;
import p734xb.C82243q9;
import p813zj.LoyaltyAccountBadge;
import qa.InterfaceC62145g;
import re.LoyaltyAccountTraveler;
import re.LoyaltyRewardsValueSection;
import re.LoyaltyViewRewardsLinkSection;

/* compiled from: LoyaltyAccountSummaryQuery.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\t01'2*345-B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00066"}, m122960d2 = {"Lwb/k0;", "Lma/y0;", "Lwb/k0$d;", "Lmd0/u40;", "context", "Lmd0/t52;", "strategy", "Lma/w0;", "", "viewId", "<init>", "(Lmd0/u40;Lmd0/t52;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/t52;", "()Lmd0/t52;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "e", "g", "h", "i", PhoneLaunchActivity.TAG, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.k0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class LoyaltyAccountSummaryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f325054e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final t52 strategy;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> viewId;

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/k0$a;", "", "", "__typename", "Lre/j10;", "loyaltyRewardsValueSection", "<init>", "(Ljava/lang/String;Lre/j10;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/j10;", "()Lre/j10;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$a, reason: from toString */
    public static final /* data */ class AvailableValueSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyRewardsValueSection loyaltyRewardsValueSection;

        public AvailableValueSection(@NotNull String __typename, @NotNull LoyaltyRewardsValueSection loyaltyRewardsValueSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyRewardsValueSection, "loyaltyRewardsValueSection");
            this.__typename = __typename;
            this.loyaltyRewardsValueSection = loyaltyRewardsValueSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyRewardsValueSection getLoyaltyRewardsValueSection() {
            return this.loyaltyRewardsValueSection;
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
            if (!(other instanceof AvailableValueSection)) {
                return false;
            }
            AvailableValueSection availableValueSection = (AvailableValueSection) other;
            return Intrinsics.m123810e(this.__typename, availableValueSection.__typename) && Intrinsics.m123810e(this.loyaltyRewardsValueSection, availableValueSection.loyaltyRewardsValueSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyRewardsValueSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "AvailableValueSection(__typename=" + this.__typename + ", loyaltyRewardsValueSection=" + this.loyaltyRewardsValueSection + ")";
        }
    }

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/k0$b;", "", "", "__typename", "Lzj/n1;", "loyaltyAccountBadge", "<init>", "(Ljava/lang/String;Lzj/n1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n1;", "()Lzj/n1;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyAccountBadge loyaltyAccountBadge;

        public Badge(@NotNull String __typename, @NotNull LoyaltyAccountBadge loyaltyAccountBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyAccountBadge, "loyaltyAccountBadge");
            this.__typename = __typename;
            this.loyaltyAccountBadge = loyaltyAccountBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyAccountBadge getLoyaltyAccountBadge() {
            return this.loyaltyAccountBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.loyaltyAccountBadge, badge.loyaltyAccountBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyAccountBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", loyaltyAccountBadge=" + this.loyaltyAccountBadge + ")";
        }
    }

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/k0$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248709a() {
            return "query LoyaltyAccountSummary($context: ContextInput!, $strategy: LoyaltyExperienceStrategy!, $viewId: String) { loyaltyAccountSummary(context: $context, strategy: $strategy, viewId: $viewId) { availableValueSection { __typename ...loyaltyRewardsValueSection } tierBadge { __typename ...egdsStandardBadge } badge { __typename ...loyaltyAccountBadge } traveler { __typename ...loyaltyAccountTraveler } viewRewardsLinkSection { __typename ...loyaltyViewRewardsLinkSection } theme { __typename ...egdsThemeProvider } } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment loyaltyAnchoredCurrencyDescription on LoyaltyAnchoredCurrencyDescription { balance { __typename ...egdsStylizedText } subtitle { __typename ...egdsStylizedText } }  fragment clickstreamAnalyticsData on ClickstreamAnalyticsData { eventName eventVersion payload }  fragment loyaltyIconInfoContentSection on LoyaltyIconInfoContentSection { description heading actionText contents { __typename ... on LoyaltyStylizedText { stylizedText { __typename ...egdsStylizedText } } ... on LoyaltyAnchoredCurrencySection { anchoredBalance { __typename ...loyaltyAnchoredCurrencyDescription } posaBalance { __typename ...loyaltyAnchoredCurrencyDescription } transferIcon { __typename ...icon } } } analytics { __typename ...clickstreamAnalyticsData } }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment loyaltyUniversalPopUpButtonElement on LoyaltyUniversalPopUpButtonElement { __typename ... on UITertiaryButton { __typename ...uITertiaryButton } }  fragment loyaltyUniversalPopUpButton on LoyaltyUniversalPopUpButton { analytics { __typename ...clickstreamAnalyticsData } button { __typename ...loyaltyUniversalPopUpButtonElement } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment loyaltyLobRewardsExplanation on LoyaltyLobRewardsExplanation { icon { __typename ...uiGraphicFragment } subtitle { __typename ...egdsStylizedText } title { __typename ...egdsStylizedText } }  fragment loyaltyStandardLink on LoyaltyStandardLink { analytics { __typename ...clickstreamAnalyticsData } link { __typename ...egdsStandardLink } }  fragment loyaltyAnchoredCurrencySection on LoyaltyAnchoredCurrencySection { anchoredBalance { __typename ...loyaltyAnchoredCurrencyDescription } posaBalance { __typename ...loyaltyAnchoredCurrencyDescription } transferIcon { __typename ...icon } }  fragment loyaltyUniversalPopUpSectionContent on LoyaltyUniversalPopUpSectionContent { __typename ... on EGDSStylizedText { __typename ...egdsStylizedText } ... on LoyaltyLobRewardsExplanation { __typename ...loyaltyLobRewardsExplanation } ... on LoyaltyStandardLink { __typename ...loyaltyStandardLink } ... on LoyaltyAnchoredCurrencySection { __typename ...loyaltyAnchoredCurrencySection } }  fragment loyaltyUniversalPopUpDialogSection on LoyaltyUniversalPopUpDialogSection { alignment content { __typename ...loyaltyUniversalPopUpSectionContent } header }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment UIToolbarActionsFragment on UIToolbarActions { __typename primary { __typename ...uiTertiaryButtonFragment } secondaries { __typename ...uiTertiaryButtonFragment } }  fragment uiToolbarFragment on UIToolbar { __typename primary secondaries actions { __typename ...UIToolbarActionsFragment } }  fragment loyaltyUniversalPopUpDialog on LoyaltyUniversalPopUpDialog { dismissButton { __typename ...loyaltyUniversalPopUpButton } impressionAnalytics { __typename ...clickstreamAnalyticsData } sections { __typename ...loyaltyUniversalPopUpDialogSection } toolbar { __typename ...uiToolbarFragment } type }  fragment loyaltyIconAndDescription on LoyaltyIconAndDescription { iconInfoContentSection { __typename ...loyaltyIconInfoContentSection } infoIcon { __typename ...icon } analytics { __typename ...clickstreamAnalyticsData } dialog { __typename ...loyaltyUniversalPopUpDialog } }  fragment loyaltyProgramTitle on LoyaltyProgramTitle { infoIconAndDescription { __typename ...loyaltyIconAndDescription } superScript text }  fragment loyaltyRewardsValueSection on LoyaltyRewardsValueSection { rewardsAmount supportingMessages { __typename ...egdsPlainText ...egdsStandardLink } title { __typename ...loyaltyProgramTitle } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment loyaltyAccountBadge on LoyaltyAccountBadge { tier { __typename ...egdsStandardBadge } separator creditCardIcon { __typename ...mark } }  fragment loyaltyAccountTraveler on LoyaltyAccountTraveler { emailAddress title }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment loyaltyViewRewardsLinkSection on LoyaltyViewRewardsLinkSection { containerLink { __typename ...egdsInlineLink } rewardsIcon { __typename ...icon } containerLinkAnalytics { __typename ...clickstreamAnalyticsData } rewardsText triggerIcon { __typename ...icon } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/k0$d;", "Lma/y0$a;", "Lwb/k0$e;", "loyaltyAccountSummary", "<init>", "(Lwb/k0$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/k0$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/k0$e;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LoyaltyAccountSummary loyaltyAccountSummary;

        public Data(LoyaltyAccountSummary loyaltyAccountSummary) {
            this.loyaltyAccountSummary = loyaltyAccountSummary;
        }

        /* renamed from: a, reason: from getter */
        public final LoyaltyAccountSummary getLoyaltyAccountSummary() {
            return this.loyaltyAccountSummary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.loyaltyAccountSummary, ((Data) other).loyaltyAccountSummary);
        }

        public int hashCode() {
            LoyaltyAccountSummary loyaltyAccountSummary = this.loyaltyAccountSummary;
            if (loyaltyAccountSummary == null) {
                return 0;
            }
            return loyaltyAccountSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(loyaltyAccountSummary=" + this.loyaltyAccountSummary + ")";
        }
    }

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b#\u0010-¨\u0006."}, m122960d2 = {"Lwb/k0$e;", "", "Lwb/k0$a;", "availableValueSection", "Lwb/k0$g;", "tierBadge", "Lwb/k0$b;", "badge", "Lwb/k0$h;", "traveler", "Lwb/k0$i;", "viewRewardsLinkSection", "Lwb/k0$f;", "theme", "<init>", "(Lwb/k0$a;Lwb/k0$g;Lwb/k0$b;Lwb/k0$h;Lwb/k0$i;Lwb/k0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/k0$a;", "()Lwb/k0$a;", "b", "Lwb/k0$g;", "d", "()Lwb/k0$g;", "getTierBadge$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/k0$b;", "()Lwb/k0$b;", "Lwb/k0$h;", "e", "()Lwb/k0$h;", "Lwb/k0$i;", PhoneLaunchActivity.TAG, "()Lwb/k0$i;", "Lwb/k0$f;", "()Lwb/k0$f;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$e, reason: from toString */
    public static final /* data */ class LoyaltyAccountSummary {

        /* renamed from: g */
        public static final int f325063g = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final AvailableValueSection availableValueSection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TierBadge tierBadge;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Badge badge;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Traveler traveler;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ViewRewardsLinkSection viewRewardsLinkSection;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Theme theme;

        public LoyaltyAccountSummary(AvailableValueSection availableValueSection, TierBadge tierBadge, Badge badge, Traveler traveler, ViewRewardsLinkSection viewRewardsLinkSection, Theme theme) {
            this.availableValueSection = availableValueSection;
            this.tierBadge = tierBadge;
            this.badge = badge;
            this.traveler = traveler;
            this.viewRewardsLinkSection = viewRewardsLinkSection;
            this.theme = theme;
        }

        /* renamed from: a, reason: from getter */
        public final AvailableValueSection getAvailableValueSection() {
            return this.availableValueSection;
        }

        /* renamed from: b, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        /* renamed from: c, reason: from getter */
        public final Theme getTheme() {
            return this.theme;
        }

        /* renamed from: d, reason: from getter */
        public final TierBadge getTierBadge() {
            return this.tierBadge;
        }

        /* renamed from: e, reason: from getter */
        public final Traveler getTraveler() {
            return this.traveler;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyAccountSummary)) {
                return false;
            }
            LoyaltyAccountSummary loyaltyAccountSummary = (LoyaltyAccountSummary) other;
            return Intrinsics.m123810e(this.availableValueSection, loyaltyAccountSummary.availableValueSection) && Intrinsics.m123810e(this.tierBadge, loyaltyAccountSummary.tierBadge) && Intrinsics.m123810e(this.badge, loyaltyAccountSummary.badge) && Intrinsics.m123810e(this.traveler, loyaltyAccountSummary.traveler) && Intrinsics.m123810e(this.viewRewardsLinkSection, loyaltyAccountSummary.viewRewardsLinkSection) && Intrinsics.m123810e(this.theme, loyaltyAccountSummary.theme);
        }

        /* renamed from: f, reason: from getter */
        public final ViewRewardsLinkSection getViewRewardsLinkSection() {
            return this.viewRewardsLinkSection;
        }

        public int hashCode() {
            AvailableValueSection availableValueSection = this.availableValueSection;
            int iHashCode = (availableValueSection == null ? 0 : availableValueSection.hashCode()) * 31;
            TierBadge tierBadge = this.tierBadge;
            int iHashCode2 = (iHashCode + (tierBadge == null ? 0 : tierBadge.hashCode())) * 31;
            Badge badge = this.badge;
            int iHashCode3 = (iHashCode2 + (badge == null ? 0 : badge.hashCode())) * 31;
            Traveler traveler = this.traveler;
            int iHashCode4 = (iHashCode3 + (traveler == null ? 0 : traveler.hashCode())) * 31;
            ViewRewardsLinkSection viewRewardsLinkSection = this.viewRewardsLinkSection;
            int iHashCode5 = (iHashCode4 + (viewRewardsLinkSection == null ? 0 : viewRewardsLinkSection.hashCode())) * 31;
            Theme theme = this.theme;
            return iHashCode5 + (theme != null ? theme.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LoyaltyAccountSummary(availableValueSection=" + this.availableValueSection + ", tierBadge=" + this.tierBadge + ", badge=" + this.badge + ", traveler=" + this.traveler + ", viewRewardsLinkSection=" + this.viewRewardsLinkSection + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/k0$f;", "", "", "__typename", "Lke/k1;", "egdsThemeProvider", "<init>", "(Ljava/lang/String;Lke/k1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/k1;", "()Lke/k1;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$f, reason: from toString */
    public static final /* data */ class Theme {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsThemeProvider egdsThemeProvider;

        public Theme(@NotNull String __typename, @NotNull EgdsThemeProvider egdsThemeProvider) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsThemeProvider, "egdsThemeProvider");
            this.__typename = __typename;
            this.egdsThemeProvider = egdsThemeProvider;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsThemeProvider getEgdsThemeProvider() {
            return this.egdsThemeProvider;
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
            return Intrinsics.m123810e(this.__typename, theme.__typename) && Intrinsics.m123810e(this.egdsThemeProvider, theme.egdsThemeProvider);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsThemeProvider.hashCode();
        }

        @NotNull
        public String toString() {
            return "Theme(__typename=" + this.__typename + ", egdsThemeProvider=" + this.egdsThemeProvider + ")";
        }
    }

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/k0$g;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$g, reason: from toString */
    public static final /* data */ class TierBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public TierBadge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof TierBadge)) {
                return false;
            }
            TierBadge tierBadge = (TierBadge) other;
            return Intrinsics.m123810e(this.__typename, tierBadge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, tierBadge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "TierBadge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/k0$h;", "", "", "__typename", "Lre/dz;", "loyaltyAccountTraveler", "<init>", "(Ljava/lang/String;Lre/dz;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/dz;", "()Lre/dz;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$h, reason: from toString */
    public static final /* data */ class Traveler {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyAccountTraveler loyaltyAccountTraveler;

        public Traveler(@NotNull String __typename, @NotNull LoyaltyAccountTraveler loyaltyAccountTraveler) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyAccountTraveler, "loyaltyAccountTraveler");
            this.__typename = __typename;
            this.loyaltyAccountTraveler = loyaltyAccountTraveler;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyAccountTraveler getLoyaltyAccountTraveler() {
            return this.loyaltyAccountTraveler;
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
            if (!(other instanceof Traveler)) {
                return false;
            }
            Traveler traveler = (Traveler) other;
            return Intrinsics.m123810e(this.__typename, traveler.__typename) && Intrinsics.m123810e(this.loyaltyAccountTraveler, traveler.loyaltyAccountTraveler);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyAccountTraveler.hashCode();
        }

        @NotNull
        public String toString() {
            return "Traveler(__typename=" + this.__typename + ", loyaltyAccountTraveler=" + this.loyaltyAccountTraveler + ")";
        }
    }

    /* compiled from: LoyaltyAccountSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/k0$i;", "", "", "__typename", "Lre/n20;", "loyaltyViewRewardsLinkSection", "<init>", "(Ljava/lang/String;Lre/n20;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/n20;", "()Lre/n20;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k0$i, reason: from toString */
    public static final /* data */ class ViewRewardsLinkSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection;

        public ViewRewardsLinkSection(@NotNull String __typename, @NotNull LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyViewRewardsLinkSection, "loyaltyViewRewardsLinkSection");
            this.__typename = __typename;
            this.loyaltyViewRewardsLinkSection = loyaltyViewRewardsLinkSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyViewRewardsLinkSection getLoyaltyViewRewardsLinkSection() {
            return this.loyaltyViewRewardsLinkSection;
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
            if (!(other instanceof ViewRewardsLinkSection)) {
                return false;
            }
            ViewRewardsLinkSection viewRewardsLinkSection = (ViewRewardsLinkSection) other;
            return Intrinsics.m123810e(this.__typename, viewRewardsLinkSection.__typename) && Intrinsics.m123810e(this.loyaltyViewRewardsLinkSection, viewRewardsLinkSection.loyaltyViewRewardsLinkSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyViewRewardsLinkSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewRewardsLinkSection(__typename=" + this.__typename + ", loyaltyViewRewardsLinkSection=" + this.loyaltyViewRewardsLinkSection + ")";
        }
    }

    public LoyaltyAccountSummaryQuery(@NotNull ContextInput context, @NotNull t52 strategy, @NotNull AbstractC46506w0<String> viewId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        this.context = context;
        this.strategy = strategy;
        this.viewId = viewId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82123k9.f339360a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final t52 getStrategy() {
        return this.strategy;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m248704c() {
        return this.viewId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248709a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyAccountSummaryQuery)) {
            return false;
        }
        LoyaltyAccountSummaryQuery loyaltyAccountSummaryQuery = (LoyaltyAccountSummaryQuery) other;
        return Intrinsics.m123810e(this.context, loyaltyAccountSummaryQuery.context) && this.strategy == loyaltyAccountSummaryQuery.strategy && Intrinsics.m123810e(this.viewId, loyaltyAccountSummaryQuery.viewId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.strategy.hashCode()) * 31) + this.viewId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "09db6c4506781af298da4d9ef1a7f99ffc27077f3b26ce0d181b7819523061ac";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LoyaltyAccountSummary";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79529k0.f328041a.m250705a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82243q9.f339688a.m260028a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LoyaltyAccountSummaryQuery(context=" + this.context + ", strategy=" + this.strategy + ", viewId=" + this.viewId + ")";
    }
}
