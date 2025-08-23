package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79544p0;
import p734xb.C82104ja;
import p734xb.C82164ma;
import qa.InterfaceC62145g;
import re.OneKeyUniversalOnboardingContextualScreenFragment;
import re.OneKeyUniversalOnboardingWelcomeScreen;

/* compiled from: OneKeyUniversalOnboardingQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004&'(#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006)"}, m122960d2 = {"Lwb/p0;", "Lma/y0;", "Lwb/p0$b;", "Lmd0/u40;", "context", "<init>", "(Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.p0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class OneKeyUniversalOnboardingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f325293c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: OneKeyUniversalOnboardingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/p0$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.p0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248926a() {
            return "query OneKeyUniversalOnboarding($context: ContextInput!) { oneKeyUniversalOnboarding(context: $context) { screen { __typename ...OneKeyUniversalOnboardingWelcomeScreen ...OneKeyUniversalOnboardingContextualScreenFragment } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment OneKeyUniversalOnboardingBrandAssetCollection on OneKeyUniversalOnboardingBrandAssetCollection { alternateTitleImage { __typename ...UIGraphicFragment } titleImage { __typename ...UIGraphicFragment } brandLogos { __typename ...UIGraphicFragment } }  fragment OneKeyUniversalOnboardingPerkFragment on OneKeyUniversalOnboardingPerk { description icon { __typename ...icon } }  fragment UIPrimaryButtonFragment on UIPrimaryButton { primary accessibility disabled icon { description id size theme title withBackground __typename } analytics { linkName referrerId __typename } __typename }  fragment UITertiaryButtonFragment on UITertiaryButton { primary accessibility disabled icon { description id size theme title withBackground __typename } analytics { linkName referrerId __typename } __typename }  fragment EGDSOverlayButtonFragment on EGDSOverlayButton { primary accessibility disabled icon { description id size theme title withBackground __typename } analytics { linkName referrerId __typename } __typename }  fragment OnboardingButtonElementFragment on OneKeyUniversalOnboardingButtonElement { __typename ... on UIPrimaryButton { __typename ...UIPrimaryButtonFragment } ... on UITertiaryButton { __typename ...UITertiaryButtonFragment } ... on EGDSOverlayButton { __typename ...EGDSOverlayButtonFragment } }  fragment UILinkActionFragment on UILinkAction { analytics { __typename linkName referrerId eventType } resource { __typename value } target accessibility useRelativePath }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment OneKeyUniversalOnboardingOperationAction on OneKeyUniversalOnboardingOperationAction { actionType __typename }  fragment OneKeyUniversalOnboardingButtonAction on OneKeyUniversalOnboardingButtonAction { __typename ...UILinkActionFragment ...egdsDismissAction ...OneKeyUniversalOnboardingOperationAction }  fragment OneKeyUniversalOnboardingButtonFragment on OneKeyUniversalOnboardingButton { button { __typename ...OnboardingButtonElementFragment } action { __typename ...OneKeyUniversalOnboardingButtonAction } __typename }  fragment LoyaltyEgdsStandardLinkFragment on EGDSStandardLink { action { __typename ...UILinkActionFragment } disabled size text __typename }  fragment OneKeyUniversalOnboardingLinkFragment on OneKeyUniversalOnboardingLink { button { __typename ...OneKeyUniversalOnboardingButtonFragment } link { __typename ...LoyaltyEgdsStandardLinkFragment } }  fragment OneKeyClientSideAnalyticsFragment on ClientSideAnalytics { eventType linkName referrerId uisPrimeMessages { messageContent schemaName } urls }  fragment OneKeyUIPrimaryButton on UIPrimaryButton { accessibility analytics { __typename ...OneKeyClientSideAnalyticsFragment } disabled egdsElementId icon { __typename ...icon } primary }  fragment OneKeyUniversalOnboardingButton on OneKeyUniversalOnboardingButton { button { __typename ...OneKeyUIPrimaryButton } action { __typename ...OneKeyUniversalOnboardingButtonAction } }  fragment OneKeyUniversalOnboardingWelcomeScreen on OneKeyUniversalOnboardingWelcomeScreen { heroImage { __typename url description } brandAssets { __typename ...OneKeyUniversalOnboardingBrandAssetCollection } title perks { __typename ...OneKeyUniversalOnboardingPerkFragment } learnMoreLink { __typename ...OneKeyUniversalOnboardingLinkFragment } primaryButton { __typename ...OneKeyUniversalOnboardingButton } consentText termsAndConditionsLink { __typename ...OneKeyUniversalOnboardingLinkFragment } privacyLink { __typename ...OneKeyUniversalOnboardingLinkFragment } dismissButton { __typename ...OneKeyUniversalOnboardingButtonFragment } onLoadOperation { actionType } }  fragment OneKeyUniversalContextualOnboardingBalanceFragment on OneKeyUniversalContextualOnboardingBalance { balance title subTitles }  fragment OneKeyUniversalContextualOnboardingBenefitFragment on OneKeyUniversalContextualOnboardingBenefit { description icon { __typename ...icon } }  fragment OneKeyUniversalOnboardingBrandAssetCollectionFragment on OneKeyUniversalOnboardingBrandAssetCollection { brandLogos { __typename ...UIGraphicFragment } titleImage { __typename ...UIGraphicFragment } }  fragment clickstreamAnalyticsData on ClickstreamAnalyticsData { eventName eventVersion payload }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment loyaltyUniversalPopUpButtonElement on LoyaltyUniversalPopUpButtonElement { __typename ... on UITertiaryButton { __typename ...uITertiaryButton } }  fragment loyaltyUniversalPopUpButton on LoyaltyUniversalPopUpButton { analytics { __typename ...clickstreamAnalyticsData } button { __typename ...loyaltyUniversalPopUpButtonElement } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment loyaltyLobRewardsExplanation on LoyaltyLobRewardsExplanation { icon { __typename ...uiGraphicFragment } subtitle { __typename ...egdsStylizedText } title { __typename ...egdsStylizedText } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment loyaltyStandardLink on LoyaltyStandardLink { analytics { __typename ...clickstreamAnalyticsData } link { __typename ...egdsStandardLink } }  fragment loyaltyAnchoredCurrencyDescription on LoyaltyAnchoredCurrencyDescription { balance { __typename ...egdsStylizedText } subtitle { __typename ...egdsStylizedText } }  fragment loyaltyAnchoredCurrencySection on LoyaltyAnchoredCurrencySection { anchoredBalance { __typename ...loyaltyAnchoredCurrencyDescription } posaBalance { __typename ...loyaltyAnchoredCurrencyDescription } transferIcon { __typename ...icon } }  fragment loyaltyUniversalPopUpSectionContent on LoyaltyUniversalPopUpSectionContent { __typename ... on EGDSStylizedText { __typename ...egdsStylizedText } ... on LoyaltyLobRewardsExplanation { __typename ...loyaltyLobRewardsExplanation } ... on LoyaltyStandardLink { __typename ...loyaltyStandardLink } ... on LoyaltyAnchoredCurrencySection { __typename ...loyaltyAnchoredCurrencySection } }  fragment loyaltyUniversalPopUpDialogSection on LoyaltyUniversalPopUpDialogSection { alignment content { __typename ...loyaltyUniversalPopUpSectionContent } header }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment UIToolbarActionsFragment on UIToolbarActions { __typename primary { __typename ...uiTertiaryButtonFragment } secondaries { __typename ...uiTertiaryButtonFragment } }  fragment uiToolbarFragment on UIToolbar { __typename primary secondaries actions { __typename ...UIToolbarActionsFragment } }  fragment loyaltyUniversalPopUpDialog on LoyaltyUniversalPopUpDialog { dismissButton { __typename ...loyaltyUniversalPopUpButton } impressionAnalytics { __typename ...clickstreamAnalyticsData } sections { __typename ...loyaltyUniversalPopUpDialogSection } toolbar { __typename ...uiToolbarFragment } type }  fragment OneKeyUniversalOnboardingInfoSectionFragment on OneKeyUniversalOnboardingInfoSection { dialog { description heading primaryButton { __typename ...OneKeyUniversalOnboardingButton } } infoButton { __typename ...OneKeyUniversalOnboardingButtonFragment } infoDialog { __typename ...loyaltyUniversalPopUpDialog } }  fragment EGDSLoyaltyBadgeFragment on EGDSLoyaltyBadge { __typename accessibility egdsElementId badgeText: text badgeTheme: theme badgeSize: size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment OneKeyUniversalOnboardingContextualScreenFragment on OneKeyUniversalOnboardingContextualScreen { balanceSection { __typename ...OneKeyUniversalContextualOnboardingBalanceFragment } benefits { __typename ...OneKeyUniversalContextualOnboardingBenefitFragment } brandAssets { __typename ...OneKeyUniversalOnboardingBrandAssetCollectionFragment } dismissButton { __typename ...OneKeyUniversalOnboardingButton } oneKeyCashInfoSection { __typename ...OneKeyUniversalOnboardingInfoSectionFragment } primaryButton { __typename ...OneKeyUniversalOnboardingButton } primaryLink { __typename ...OneKeyUniversalOnboardingLinkFragment } tierBadge { __typename ...EGDSLoyaltyBadgeFragment } title }";
        }

        public Companion() {
        }
    }

    /* compiled from: OneKeyUniversalOnboardingQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/p0$b;", "Lma/y0$a;", "", "Lwb/p0$c;", "oneKeyUniversalOnboarding", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.p0$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<OneKeyUniversalOnboarding> oneKeyUniversalOnboarding;

        public Data(@NotNull List<OneKeyUniversalOnboarding> oneKeyUniversalOnboarding) {
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboarding, "oneKeyUniversalOnboarding");
            this.oneKeyUniversalOnboarding = oneKeyUniversalOnboarding;
        }

        @NotNull
        /* renamed from: a */
        public final List<OneKeyUniversalOnboarding> m248927a() {
            return this.oneKeyUniversalOnboarding;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.oneKeyUniversalOnboarding, ((Data) other).oneKeyUniversalOnboarding);
        }

        public int hashCode() {
            return this.oneKeyUniversalOnboarding.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(oneKeyUniversalOnboarding=" + this.oneKeyUniversalOnboarding + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/p0$c;", "", "Lwb/p0$d;", "screen", "<init>", "(Lwb/p0$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/p0$d;", "()Lwb/p0$d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.p0$c, reason: from toString */
    public static final /* data */ class OneKeyUniversalOnboarding {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Screen screen;

        public OneKeyUniversalOnboarding(@NotNull Screen screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            this.screen = screen;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Screen getScreen() {
            return this.screen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OneKeyUniversalOnboarding) && Intrinsics.m123810e(this.screen, ((OneKeyUniversalOnboarding) other).screen);
        }

        public int hashCode() {
            return this.screen.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyUniversalOnboarding(screen=" + this.screen + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/p0$d;", "", "", "__typename", "Lre/o70;", "oneKeyUniversalOnboardingWelcomeScreen", "Lre/p60;", "oneKeyUniversalOnboardingContextualScreenFragment", "<init>", "(Ljava/lang/String;Lre/o70;Lre/p60;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/o70;", "()Lre/o70;", "Lre/p60;", "()Lre/p60;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.p0$d, reason: from toString */
    public static final /* data */ class Screen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment;

        public Screen(@NotNull String __typename, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingWelcomeScreen = oneKeyUniversalOnboardingWelcomeScreen;
            this.oneKeyUniversalOnboardingContextualScreenFragment = oneKeyUniversalOnboardingContextualScreenFragment;
        }

        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingContextualScreenFragment getOneKeyUniversalOnboardingContextualScreenFragment() {
            return this.oneKeyUniversalOnboardingContextualScreenFragment;
        }

        /* renamed from: b, reason: from getter */
        public final OneKeyUniversalOnboardingWelcomeScreen getOneKeyUniversalOnboardingWelcomeScreen() {
            return this.oneKeyUniversalOnboardingWelcomeScreen;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Screen)) {
                return false;
            }
            Screen screen = (Screen) other;
            return Intrinsics.m123810e(this.__typename, screen.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingWelcomeScreen, screen.oneKeyUniversalOnboardingWelcomeScreen) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingContextualScreenFragment, screen.oneKeyUniversalOnboardingContextualScreenFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen = this.oneKeyUniversalOnboardingWelcomeScreen;
            int iHashCode2 = (iHashCode + (oneKeyUniversalOnboardingWelcomeScreen == null ? 0 : oneKeyUniversalOnboardingWelcomeScreen.hashCode())) * 31;
            OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment = this.oneKeyUniversalOnboardingContextualScreenFragment;
            return iHashCode2 + (oneKeyUniversalOnboardingContextualScreenFragment != null ? oneKeyUniversalOnboardingContextualScreenFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Screen(__typename=" + this.__typename + ", oneKeyUniversalOnboardingWelcomeScreen=" + this.oneKeyUniversalOnboardingWelcomeScreen + ", oneKeyUniversalOnboardingContextualScreenFragment=" + this.oneKeyUniversalOnboardingContextualScreenFragment + ")";
        }
    }

    public OneKeyUniversalOnboardingQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82104ja.f339307a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248926a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OneKeyUniversalOnboardingQuery) && Intrinsics.m123810e(this.context, ((OneKeyUniversalOnboardingQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b4a277d1b65a474664851fd381483eeff995a91033bb53e7950ed84727778726";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "OneKeyUniversalOnboarding";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79544p0.f328145a.m250720a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82164ma.f339475a.m259882a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "OneKeyUniversalOnboardingQuery(context=" + this.context + ")";
    }
}
