package p12;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStandardBadge;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import ke.Uri;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.TriviaStartRequestInput;
import n12.DashboardDetailSection;
import n12.DashboardImageSection;
import n12.DashboardProgressBarData;
import n12.EnumC53584f;
import n12.EnumC53586g;
import n12.SweepstakeButtonType;
import n12.SweepstakesAction;
import n12.SweepstakesDashboardData;
import n12.SweepstakesSponsorAction;
import o12.InlineContent;
import o12.SpannableText;
import org.jetbrains.annotations.NotNull;
import p353jl.SweepstakesDashboardQuery;
import p353jl.SweepstakesUpdateMutation;
import p410ll.AppGrowthButton;
import p410ll.AppGrowthImageFragment;
import p410ll.AppGrowthNavigationFragment;
import p410ll.AppGrowthSummary;
import p410ll.AppGrowthUIAction;
import p410ll.EGDSInlineLink;
import p410ll.EGDSPlainText;
import p410ll.ProgressBarFragment;
import p410ll.SweepstakesCheckBox;
import p410ll.SweepstakesDashboardResponse;
import re.IconFragment;
import t12.SweepstakesSignUpAnalytics;
import t12.SweepstakesSignUpData;
import uz2.AbstractC76863d;

/* compiled from: SweepstakesExtensions.kt */
@Metadata(m122959d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\u0007*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u0001H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u000f*\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u0001H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0015\u0010\"\u001a\u0004\u0018\u00010!*\u00020\u0001H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0015\u0010%\u001a\u0004\u0018\u00010$*\u00020\u0001H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010'\u001a\u0004\u0018\u00010$*\u00020\u0005H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010)\u001a\u00020\u001b*\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010+\u001a\u00020\u001e*\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0015\u0010-\u001a\u0004\u0018\u00010!*\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0013\u0010/\u001a\u00020\u001b*\u00020\fH\u0002¢\u0006\u0004\b/\u00100\u001a\u0017\u00102\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u000101H\u0002¢\u0006\u0004\b2\u00103\u001a\u0017\u00105\u001a\u0004\u0018\u000104*\u0004\u0018\u000101H\u0002¢\u0006\u0004\b5\u00106\u001a\u0013\u00107\u001a\u00020\u001e*\u00020\fH\u0002¢\u0006\u0004\b7\u00108\u001a\u0015\u00109\u001a\u0004\u0018\u00010!*\u00020\fH\u0002¢\u0006\u0004\b9\u0010:\u001a\u0015\u0010<\u001a\u0004\u0018\u00010\u000f*\u00020;H\u0002¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017*\u00020>H\u0002¢\u0006\u0004\b?\u0010@\u001a\u0015\u0010A\u001a\u0004\u0018\u00010$*\u00020\fH\u0002¢\u0006\u0004\bA\u0010B\u001a\u0015\u0010D\u001a\u00020C*\u0004\u0018\u000101H\u0002¢\u0006\u0004\bD\u0010E\u001a\u0015\u0010F\u001a\u00020C*\u0004\u0018\u000101H\u0002¢\u0006\u0004\bF\u0010E\u001a\u0015\u0010G\u001a\u00020C*\u0004\u0018\u000101H\u0002¢\u0006\u0004\bG\u0010E\u001a\u0015\u0010H\u001a\u00020C*\u0004\u0018\u000101H\u0002¢\u0006\u0004\bH\u0010E\u001a\u0015\u0010I\u001a\u00020C*\u0004\u0018\u000101H\u0002¢\u0006\u0004\bI\u0010E\u001a\u0015\u0010J\u001a\u00020C*\u0004\u0018\u000101H\u0002¢\u0006\u0004\bJ\u0010E\u001a\u0015\u0010L\u001a\u00020K*\u0004\u0018\u000101H\u0002¢\u0006\u0004\bL\u0010M\u001a\u001b\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\u0017*\u0004\u0018\u00010NH\u0002¢\u0006\u0004\bP\u0010Q\u001a\u0015\u0010S\u001a\u0004\u0018\u00010O*\u00020RH\u0002¢\u0006\u0004\bS\u0010T\u001a\u0013\u0010U\u001a\u00020C*\u00020RH\u0002¢\u0006\u0004\bU\u0010V\u001a\u0013\u0010X\u001a\u00020W*\u00020RH\u0002¢\u0006\u0004\bX\u0010Y\u001a\u0015\u0010[\u001a\u0004\u0018\u00010Z*\u00020RH\u0002¢\u0006\u0004\b[\u0010\\¨\u0006]"}, m122960d2 = {"Luz2/d;", "Ljl/d$b;", "Ln12/h;", "j", "(Luz2/d;)Luz2/d;", "Ljl/e$b;", "i", "Lke/l;", PhoneLaunchActivity.TAG, "(Ljl/e$b;)Lke/l;", "e", "(Ljl/d$b;)Lke/l;", "Lll/m2;", "g", "(Lll/m2;)Lke/l;", "Lo12/b;", "D", "(Ljl/e$b;)Lo12/b;", "C", "(Ljl/d$b;)Lo12/b;", "E", "(Lll/m2;)Lo12/b;", "Lll/m2$m;", "", "Lo12/a;", "x", "(Lll/m2$m;)Ljava/util/List;", "Ln12/b;", "t", "(Ljl/d$b;)Ln12/b;", "Ln12/a;", "q", "(Ljl/d$b;)Ln12/a;", "Lt12/b;", "z", "(Ljl/d$b;)Lt12/b;", "Lmd0/fq4;", "H", "(Ljl/d$b;)Lmd0/fq4;", "I", "(Ljl/e$b;)Lmd0/fq4;", "u", "(Ljl/e$b;)Ln12/b;", "r", "(Ljl/e$b;)Ln12/a;", "A", "(Ljl/e$b;)Lt12/b;", Defaults.ABLY_VERSION_PARAM, "(Lll/m2;)Ln12/b;", "Lll/m2$o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lll/m2$o;)Lke/l;", "Ln12/h0;", "k", "(Lll/m2$o;)Ln12/h0;", "s", "(Lll/m2;)Ln12/a;", "B", "(Lll/m2;)Lt12/b;", "Lll/m2$a0;", "y", "(Lll/m2$a0;)Lo12/b;", "Lll/m2$l;", "w", "(Lll/m2$l;)Ljava/util/List;", "J", "(Lll/m2;)Lmd0/fq4;", "", "K", "(Lll/m2$o;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "l", "p", "h", "o", "Ln12/c;", "d", "(Lll/m2$o;)Ln12/c;", "Lll/m2$f;", "Ln12/e;", "m", "(Lll/m2$f;)Ljava/util/List;", "Lll/m2$a;", "G", "(Lll/m2$a;)Ln12/e;", "b", "(Lll/m2$a;)Ljava/lang/String;", "Ln12/g;", "n", "(Lll/m2$a;)Ln12/g;", "Ln12/d;", "F", "(Lll/m2$a;)Ln12/d;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p12.a */
/* loaded from: classes19.dex */
public final class C59320a {
    /* renamed from: A */
    public static final SweepstakesSignUpData m185498A(SweepstakesUpdateMutation.Data data) {
        return m185499B(data.getSweepstakesUpdate().getSweepstakesDashboardResponse());
    }

    /* renamed from: B */
    public static final SweepstakesSignUpData m185499B(SweepstakesDashboardResponse sweepstakesDashboardResponse) {
        AppGrowthButton appGrowthButton;
        AppGrowthButton.Analytics analytics;
        SweepstakesCheckBox.UncheckedAnalytics uncheckedAnalytics;
        SweepstakesCheckBox.CheckedAnalytics checkedAnalytics;
        AppGrowthNavigationFragment appGrowthNavigationFragment;
        AppGrowthNavigationFragment.ClientSideAnalytics clientSideAnalytics;
        AppGrowthButton appGrowthButton2;
        SweepstakesCheckBox.Label label;
        AppGrowthImageFragment appGrowthImageFragment;
        AppGrowthImageFragment.Media media;
        AppGrowthImageFragment.OnImage onImage;
        AppGrowthImageFragment appGrowthImageFragment2;
        AppGrowthImageFragment.Media media2;
        AppGrowthImageFragment.OnImage onImage2;
        SweepstakesDashboardResponse.SignupPrompt signupPrompt = sweepstakesDashboardResponse.getSignupPrompt();
        if (signupPrompt == null) {
            return null;
        }
        SweepstakesDashboardResponse.Summary summary = signupPrompt.getSummary();
        AppGrowthSummary appGrowthSummary = summary != null ? summary.getAppGrowthSummary() : null;
        SweepstakesCheckBox sweepstakesCheckBox = signupPrompt.getCheckbox().getSweepstakesCheckBox();
        SweepstakesDashboardResponse.BackgroundImageUrl1 backgroundImageUrl = signupPrompt.getBackgroundImageUrl();
        String url = (backgroundImageUrl == null || (appGrowthImageFragment2 = backgroundImageUrl.getAppGrowthImageFragment()) == null || (media2 = appGrowthImageFragment2.getMedia()) == null || (onImage2 = media2.getOnImage()) == null) ? null : onImage2.getUrl();
        if (url == null) {
            url = "";
        }
        SweepstakesDashboardResponse.IconLogo1 iconLogo = signupPrompt.getIconLogo();
        String url2 = (iconLogo == null || (appGrowthImageFragment = iconLogo.getAppGrowthImageFragment()) == null || (media = appGrowthImageFragment.getMedia()) == null || (onImage = media.getOnImage()) == null) ? null : onImage.getUrl();
        if (url2 == null) {
            url2 = "";
        }
        String heading = appGrowthSummary != null ? appGrowthSummary.getHeading() : null;
        if (heading == null) {
            heading = "";
        }
        String description = appGrowthSummary != null ? appGrowthSummary.getDescription() : null;
        if (description == null) {
            description = "";
        }
        SpannableText spannableTextM185533y = m185533y(signupPrompt);
        String text = (sweepstakesCheckBox == null || (label = sweepstakesCheckBox.getLabel()) == null) ? null : label.getText();
        if (text == null) {
            text = "";
        }
        String errorMessage = sweepstakesCheckBox != null ? sweepstakesCheckBox.getErrorMessage() : null;
        String str = errorMessage == null ? "" : errorMessage;
        SweepstakesDashboardResponse.PrimaryButton primaryButton = signupPrompt.getPrimaryButton();
        String primary = (primaryButton == null || (appGrowthButton2 = primaryButton.getAppGrowthButton()) == null) ? null : appGrowthButton2.getPrimary();
        String str2 = primary == null ? "" : primary;
        ClientSideAnalytics clientSideAnalytics2 = signupPrompt.getClientSideAnalytics().getClientSideAnalytics();
        SweepstakesDashboardResponse.Navigation1 navigation = signupPrompt.getNavigation();
        ClientSideAnalytics clientSideAnalytics3 = (navigation == null || (appGrowthNavigationFragment = navigation.getAppGrowthNavigationFragment()) == null || (clientSideAnalytics = appGrowthNavigationFragment.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getClientSideAnalytics();
        SweepstakesCheckBox sweepstakesCheckBox2 = signupPrompt.getCheckbox().getSweepstakesCheckBox();
        ClientSideAnalytics clientSideAnalytics4 = (sweepstakesCheckBox2 == null || (checkedAnalytics = sweepstakesCheckBox2.getCheckedAnalytics()) == null) ? null : checkedAnalytics.getClientSideAnalytics();
        SweepstakesCheckBox sweepstakesCheckBox3 = signupPrompt.getCheckbox().getSweepstakesCheckBox();
        ClientSideAnalytics clientSideAnalytics5 = (sweepstakesCheckBox3 == null || (uncheckedAnalytics = sweepstakesCheckBox3.getUncheckedAnalytics()) == null) ? null : uncheckedAnalytics.getClientSideAnalytics();
        SweepstakesDashboardResponse.PrimaryButton primaryButton2 = signupPrompt.getPrimaryButton();
        ClientSideAnalytics clientSideAnalytics6 = (primaryButton2 == null || (appGrowthButton = primaryButton2.getAppGrowthButton()) == null || (analytics = appGrowthButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        SweepstakesDashboardResponse.ClientSideAnalyticsLogin clientSideAnalyticsLogin = signupPrompt.getClientSideAnalyticsLogin();
        return new SweepstakesSignUpData(url, url2, heading, description, spannableTextM185533y, text, str, str2, new SweepstakesSignUpAnalytics(clientSideAnalytics2, clientSideAnalytics4, clientSideAnalytics5, clientSideAnalytics3, clientSideAnalytics6, clientSideAnalyticsLogin != null ? clientSideAnalyticsLogin.getClientSideAnalytics() : null));
    }

    /* renamed from: C */
    public static final SpannableText m185500C(SweepstakesDashboardQuery.Data data) {
        return m185502E(data.getSweepstakesDashboard().getSweepstakesDashboardResponse());
    }

    /* renamed from: D */
    public static final SpannableText m185501D(SweepstakesUpdateMutation.Data data) {
        return m185502E(data.getSweepstakesUpdate().getSweepstakesDashboardResponse());
    }

    /* renamed from: E */
    public static final SpannableText m185502E(SweepstakesDashboardResponse sweepstakesDashboardResponse) {
        SweepstakesDashboardResponse.Content content;
        SweepstakesDashboardResponse.FooterSection footerSection = sweepstakesDashboardResponse.getFooterSection();
        if (footerSection == null || (content = footerSection.getContent()) == null) {
            return null;
        }
        return new SpannableText(content.getText(), m185532x(content));
    }

    /* renamed from: F */
    public static final SweepstakeButtonType m185503F(SweepstakesDashboardResponse.Action1 action1) {
        UiSecondaryButton uiSecondaryButton;
        Icon icon;
        UiPrimaryButton uiPrimaryButton;
        Icon icon2;
        SweepstakesDashboardResponse.ActionButtonType actionButtonType = action1.getActionButtonType();
        SweepstakesDashboardResponse.ActionButtonType actionButtonType2 = action1.getActionButtonType();
        if (Intrinsics.m123810e(actionButtonType2 != null ? actionButtonType2.get__typename() : null, ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)) {
            if (actionButtonType == null || (uiPrimaryButton = actionButtonType.getUiPrimaryButton()) == null) {
                return null;
            }
            String primary = uiPrimaryButton.getPrimary();
            UiPrimaryButton.Icon icon3 = uiPrimaryButton.getIcon();
            String token = (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getToken();
            String str = token == null ? "" : token;
            Boolean boolValueOf = Boolean.valueOf(uiPrimaryButton.getDisabled());
            UiPrimaryButton.Analytics1 analytics = uiPrimaryButton.getAnalytics();
            return new SweepstakeButtonType(primary, str, boolValueOf, analytics != null ? analytics.getClientSideAnalytics() : null, Boolean.TRUE);
        }
        if (actionButtonType == null || (uiSecondaryButton = actionButtonType.getUiSecondaryButton()) == null) {
            return null;
        }
        String primary2 = uiSecondaryButton.getPrimary();
        UiSecondaryButton.Icon icon4 = uiSecondaryButton.getIcon();
        String token2 = (icon4 == null || (icon = icon4.getIcon()) == null) ? null : icon.getToken();
        String str2 = token2 == null ? "" : token2;
        Boolean boolValueOf2 = Boolean.valueOf(uiSecondaryButton.getDisabled());
        UiSecondaryButton.Analytics1 analytics2 = uiSecondaryButton.getAnalytics();
        return new SweepstakeButtonType(primary2, str2, boolValueOf2, analytics2 != null ? analytics2.getClientSideAnalytics() : null, Boolean.FALSE);
    }

    /* renamed from: G */
    public static final SweepstakesAction m185504G(SweepstakesDashboardResponse.Action1 action1) {
        String description;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        IconFragment iconFragment;
        String token;
        EgdsStandardBadge egdsStandardBadge;
        AppGrowthUIAction appGrowthUIAction = action1.getUiAction().getAppGrowthUIAction();
        EnumC53584f enumC53584fM167950a = EnumC53584f.INSTANCE.m167950a(action1.getActionType());
        String heading = action1.getHeading();
        String str = null;
        if (heading == null || (description = action1.getDescription()) == null) {
            return null;
        }
        EnumC53586g enumC53586gM185522n = m185522n(action1);
        SweepstakesDashboardResponse.StandardBadge standardBadge = action1.getStandardBadge();
        String text = (standardBadge == null || (egdsStandardBadge = standardBadge.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge.getText();
        if (text == null) {
            text = "";
        }
        String str2 = text;
        String strM185510b = m185510b(action1);
        SweepstakesDashboardResponse.RightNavIcon rightNavIcon = action1.getRightNavIcon();
        boolean z14 = (rightNavIcon == null || (iconFragment = rightNavIcon.getIconFragment()) == null || (token = iconFragment.getToken()) == null) ? false : !StringsKt.m130339n0(token);
        String shareText = action1.getShareText();
        AppGrowthUIAction.Deeplink deeplink = appGrowthUIAction.getDeeplink();
        String value = (deeplink == null || (uiLinkAction = deeplink.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        AppGrowthUIAction.ClientSideAnalytics clientSideAnalytics = appGrowthUIAction.getClientSideAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = clientSideAnalytics != null ? clientSideAnalytics.getClientSideAnalytics() : null;
        SweepstakeButtonType sweepstakeButtonTypeM185503F = m185503F(action1);
        if (shareText != null && value != null) {
            str = shareText + value;
        }
        return new SweepstakesAction(enumC53584fM167950a, heading, description, sweepstakeButtonTypeM185503F, enumC53586gM185522n, str2, strM185510b, z14, str, clientSideAnalytics2);
    }

    /* renamed from: H */
    public static final TriviaStartRequestInput m185505H(@NotNull SweepstakesDashboardQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return m185507J(data.getSweepstakesDashboard().getSweepstakesDashboardResponse());
    }

    /* renamed from: I */
    public static final TriviaStartRequestInput m185506I(@NotNull SweepstakesUpdateMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return m185507J(data.getSweepstakesUpdate().getSweepstakesDashboardResponse());
    }

    /* renamed from: J */
    public static final TriviaStartRequestInput m185507J(SweepstakesDashboardResponse sweepstakesDashboardResponse) {
        List<SweepstakesDashboardResponse.Action1> listM139303a;
        Object next;
        SweepstakesDashboardResponse.BodySection bodySection = sweepstakesDashboardResponse.getBodySection();
        if (bodySection != null && (listM139303a = bodySection.m139303a()) != null) {
            Iterator<T> it = listM139303a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                SweepstakesDashboardResponse.Action1 action1 = (SweepstakesDashboardResponse.Action1) next;
                if (action1.getCampaignId() != null && action1.getTriviaId() != null) {
                    break;
                }
            }
            SweepstakesDashboardResponse.Action1 action12 = (SweepstakesDashboardResponse.Action1) next;
            if (action12 != null && action12.getCampaignId() != null && action12.getTriviaId() != null) {
                return new TriviaStartRequestInput(action12.getCampaignId(), action12.getTriviaId());
            }
        }
        return null;
    }

    /* renamed from: K */
    public static final String m185508K(SweepstakesDashboardResponse.HeaderSection headerSection) {
        SweepstakesDashboardResponse.Navigation navigation;
        AppGrowthNavigationFragment appGrowthNavigationFragment;
        String title = (headerSection == null || (navigation = headerSection.getNavigation()) == null || (appGrowthNavigationFragment = navigation.getAppGrowthNavigationFragment()) == null) ? null : appGrowthNavigationFragment.getTitle();
        return title == null ? "" : title;
    }

    /* renamed from: a */
    public static final String m185509a(SweepstakesDashboardResponse.HeaderSection headerSection) {
        SweepstakesDashboardResponse.BackgroundImageUrl backgroundImageUrl;
        AppGrowthImageFragment appGrowthImageFragment;
        AppGrowthImageFragment.Media media;
        AppGrowthImageFragment.OnImage onImage;
        String url = (headerSection == null || (backgroundImageUrl = headerSection.getBackgroundImageUrl()) == null || (appGrowthImageFragment = backgroundImageUrl.getAppGrowthImageFragment()) == null || (media = appGrowthImageFragment.getMedia()) == null || (onImage = media.getOnImage()) == null) ? null : onImage.getUrl();
        return url == null ? "" : url;
    }

    /* renamed from: b */
    public static final String m185510b(SweepstakesDashboardResponse.Action1 action1) {
        EgdsStandardBadge egdsStandardBadge;
        EgdsStandardBadge.Graphic graphic;
        EgdsStandardBadge.OnIcon onIcon;
        Icon icon;
        SweepstakesDashboardResponse.StandardBadge standardBadge = action1.getStandardBadge();
        String token = (standardBadge == null || (egdsStandardBadge = standardBadge.getEgdsStandardBadge()) == null || (graphic = egdsStandardBadge.getGraphic()) == null || (onIcon = graphic.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken();
        return token == null ? "" : token;
    }

    /* renamed from: c */
    public static final ClientSideAnalytics m185511c(SweepstakesDashboardResponse.HeaderSection headerSection) {
        SweepstakesDashboardResponse.Navigation navigation;
        AppGrowthNavigationFragment appGrowthNavigationFragment;
        AppGrowthNavigationFragment.ClientSideAnalytics clientSideAnalytics;
        if (headerSection == null || (navigation = headerSection.getNavigation()) == null || (appGrowthNavigationFragment = navigation.getAppGrowthNavigationFragment()) == null || (clientSideAnalytics = appGrowthNavigationFragment.getClientSideAnalytics()) == null) {
            return null;
        }
        return clientSideAnalytics.getClientSideAnalytics();
    }

    /* renamed from: d */
    public static final DashboardProgressBarData m185512d(SweepstakesDashboardResponse.HeaderSection headerSection) {
        SweepstakesDashboardResponse.ProgressBar progressBar;
        ProgressBarFragment progressBarFragment = (headerSection == null || (progressBar = headerSection.getProgressBar()) == null) ? null : progressBar.getProgressBarFragment();
        String title = progressBarFragment != null ? progressBarFragment.getTitle() : null;
        if (title == null) {
            title = "";
        }
        String progressDescription = progressBarFragment != null ? progressBarFragment.getProgressDescription() : null;
        return new DashboardProgressBarData(title, progressDescription != null ? progressDescription : "", progressBarFragment != null ? progressBarFragment.getPercent() / 100.0f : 0.0f);
    }

    /* renamed from: e */
    public static final ClientSideAnalytics m185513e(SweepstakesDashboardQuery.Data data) {
        return m185515g(data.getSweepstakesDashboard().getSweepstakesDashboardResponse());
    }

    /* renamed from: f */
    public static final ClientSideAnalytics m185514f(SweepstakesUpdateMutation.Data data) {
        return m185515g(data.getSweepstakesUpdate().getSweepstakesDashboardResponse());
    }

    /* renamed from: g */
    public static final ClientSideAnalytics m185515g(SweepstakesDashboardResponse sweepstakesDashboardResponse) {
        return sweepstakesDashboardResponse.getClientSideAnalytics().getClientSideAnalytics();
    }

    /* renamed from: h */
    public static final String m185516h(SweepstakesDashboardResponse.HeaderSection headerSection) {
        return String.valueOf(headerSection != null ? headerSection.getName() : null);
    }

    @NotNull
    /* renamed from: i */
    public static final AbstractC76863d<SweepstakesDashboardData> m185517i(@NotNull AbstractC76863d<SweepstakesUpdateMutation.Data> abstractC76863d) {
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            SweepstakesUpdateMutation.Data data = (SweepstakesUpdateMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
            return data != null ? new AbstractC76863d.Success(new SweepstakesDashboardData(m185529u(data), m185526r(data), m185501D(data), m185498A(data), m185514f(data)), false, null, null, 14, null) : new AbstractC76863d.Error(null, new Exception(), null, null, 12, null);
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            return new AbstractC76863d.Loading(null, null, 2, null);
        }
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            return new AbstractC76863d.Error(null, ((AbstractC76863d.Error) abstractC76863d).getThrowable(), null, null, 12, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC76863d<SweepstakesDashboardData> m185518j(@NotNull AbstractC76863d<SweepstakesDashboardQuery.Data> abstractC76863d) {
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
            return new AbstractC76863d.Success(new SweepstakesDashboardData(m185528t((SweepstakesDashboardQuery.Data) success.mo240752a()), m185525q((SweepstakesDashboardQuery.Data) success.mo240752a()), m185500C((SweepstakesDashboardQuery.Data) success.mo240752a()), m185534z((SweepstakesDashboardQuery.Data) success.mo240752a()), m185513e((SweepstakesDashboardQuery.Data) success.mo240752a())), false, null, null, 14, null);
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            return new AbstractC76863d.Loading(null, null, 2, null);
        }
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            return new AbstractC76863d.Error(null, ((AbstractC76863d.Error) abstractC76863d).getThrowable(), null, null, 12, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: k */
    public static final SweepstakesSponsorAction m185519k(SweepstakesDashboardResponse.HeaderSection headerSection) {
        SweepstakesDashboardResponse.Link link;
        if (headerSection == null || (link = headerSection.getLink()) == null) {
            return null;
        }
        UiLinkAction uiLinkAction = link.getAction().getUiLinkAction();
        return new SweepstakesSponsorAction(link.getText(), uiLinkAction.getResource().getUri().getValue(), C18515R.drawable.icon__open_in_new, uiLinkAction.getAnalytics().getClientSideAnalytics());
    }

    /* renamed from: l */
    public static final String m185520l(SweepstakesDashboardResponse.HeaderSection headerSection) {
        SweepstakesDashboardResponse.IconLogo iconLogo;
        AppGrowthImageFragment appGrowthImageFragment;
        AppGrowthImageFragment.Media media;
        AppGrowthImageFragment.OnImage onImage;
        String url = (headerSection == null || (iconLogo = headerSection.getIconLogo()) == null || (appGrowthImageFragment = iconLogo.getAppGrowthImageFragment()) == null || (media = appGrowthImageFragment.getMedia()) == null || (onImage = media.getOnImage()) == null) ? null : onImage.getUrl();
        return url == null ? "" : url;
    }

    /* renamed from: m */
    public static final List<SweepstakesAction> m185521m(SweepstakesDashboardResponse.BodySection bodySection) {
        ArrayList arrayList;
        List<SweepstakesDashboardResponse.Action1> listM139303a;
        if (bodySection == null || (listM139303a = bodySection.m139303a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator<T> it = listM139303a.iterator();
            while (it.hasNext()) {
                SweepstakesAction sweepstakesActionM185504G = m185504G((SweepstakesDashboardResponse.Action1) it.next());
                if (sweepstakesActionM185504G != null) {
                    arrayList.add(sweepstakesActionM185504G);
                }
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: n */
    public static final EnumC53586g m185522n(SweepstakesDashboardResponse.Action1 action1) {
        EgdsStandardBadge egdsStandardBadge;
        EnumC53586g.Companion companion = EnumC53586g.INSTANCE;
        SweepstakesDashboardResponse.StandardBadge standardBadge = action1.getStandardBadge();
        return companion.m167952a((standardBadge == null || (egdsStandardBadge = standardBadge.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge.getTheme());
    }

    /* renamed from: o */
    public static final String m185523o(SweepstakesDashboardResponse.HeaderSection headerSection) {
        return String.valueOf(headerSection != null ? headerSection.getDate() : null);
    }

    /* renamed from: p */
    public static final String m185524p(SweepstakesDashboardResponse.HeaderSection headerSection) {
        return String.valueOf(headerSection != null ? headerSection.getHeading() : null);
    }

    /* renamed from: q */
    public static final DashboardDetailSection m185525q(SweepstakesDashboardQuery.Data data) {
        return m185527s(data.getSweepstakesDashboard().getSweepstakesDashboardResponse());
    }

    /* renamed from: r */
    public static final DashboardDetailSection m185526r(SweepstakesUpdateMutation.Data data) {
        return m185527s(data.getSweepstakesUpdate().getSweepstakesDashboardResponse());
    }

    /* renamed from: s */
    public static final DashboardDetailSection m185527s(SweepstakesDashboardResponse sweepstakesDashboardResponse) {
        SweepstakesDashboardResponse.BodySection bodySection = sweepstakesDashboardResponse.getBodySection();
        String description = bodySection != null ? bodySection.getDescription() : null;
        if (description == null) {
            description = "";
        }
        SweepstakesDashboardResponse.BodySection bodySection2 = sweepstakesDashboardResponse.getBodySection();
        String heading = bodySection2 != null ? bodySection2.getHeading() : null;
        return new DashboardDetailSection(description, heading != null ? heading : "", m185521m(sweepstakesDashboardResponse.getBodySection()));
    }

    /* renamed from: t */
    public static final DashboardImageSection m185528t(SweepstakesDashboardQuery.Data data) {
        return m185530v(data.getSweepstakesDashboard().getSweepstakesDashboardResponse());
    }

    /* renamed from: u */
    public static final DashboardImageSection m185529u(SweepstakesUpdateMutation.Data data) {
        return m185530v(data.getSweepstakesUpdate().getSweepstakesDashboardResponse());
    }

    /* renamed from: v */
    public static final DashboardImageSection m185530v(SweepstakesDashboardResponse sweepstakesDashboardResponse) {
        return new DashboardImageSection(m185508K(sweepstakesDashboardResponse.getHeaderSection()), m185509a(sweepstakesDashboardResponse.getHeaderSection()), m185520l(sweepstakesDashboardResponse.getHeaderSection()), m185516h(sweepstakesDashboardResponse.getHeaderSection()), m185519k(sweepstakesDashboardResponse.getHeaderSection()), m185524p(sweepstakesDashboardResponse.getHeaderSection()), m185523o(sweepstakesDashboardResponse.getHeaderSection()), m185512d(sweepstakesDashboardResponse.getHeaderSection()), m185511c(sweepstakesDashboardResponse.getHeaderSection()));
    }

    /* renamed from: w */
    public static final List<InlineContent> m185531w(SweepstakesDashboardResponse.Content1 content1) {
        EgdsInlineLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        EgdsInlineLink.LinkAction linkAction2;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        List<EgdsSpannableText.InlineContent> listM87961d = content1.getEgdsSpannableText().m87961d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM87961d, 10));
        for (EgdsSpannableText.InlineContent inlineContent : listM87961d) {
            EgdsInlineLink egdsInlineLink = inlineContent.getEgdsInlineLink();
            EgdsPlainText egdsPlainText = inlineContent.getEgdsPlainText();
            ClientSideAnalytics clientSideAnalytics = null;
            String text = egdsPlainText != null ? egdsPlainText.getText() : null;
            String value = (egdsInlineLink == null || (linkAction2 = egdsInlineLink.getLinkAction()) == null || (uiLinkAction2 = linkAction2.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
            String text2 = egdsInlineLink != null ? egdsInlineLink.getText() : null;
            if (egdsInlineLink != null && (linkAction = egdsInlineLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null) {
                clientSideAnalytics = analytics.getClientSideAnalytics();
            }
            arrayList.add(new InlineContent(text, value, text2, clientSideAnalytics));
        }
        return arrayList;
    }

    /* renamed from: x */
    public static final List<InlineContent> m185532x(SweepstakesDashboardResponse.Content content) {
        EGDSInlineLink.Action action;
        EGDSInlineLink.Analytics analytics;
        EGDSInlineLink.Action action2;
        EGDSInlineLink.Resource resource;
        List<SweepstakesDashboardResponse.InlineContent> listM139318a = content.m139318a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM139318a, 10));
        for (SweepstakesDashboardResponse.InlineContent inlineContent : listM139318a) {
            EGDSInlineLink eGDSInlineLink = inlineContent.getEGDSInlineLink();
            EGDSPlainText eGDSPlainText = inlineContent.getEGDSPlainText();
            ClientSideAnalytics clientSideAnalytics = null;
            String text = eGDSPlainText != null ? eGDSPlainText.getText() : null;
            String text2 = eGDSInlineLink != null ? eGDSInlineLink.getText() : null;
            String value = (eGDSInlineLink == null || (action2 = eGDSInlineLink.getAction()) == null || (resource = action2.getResource()) == null) ? null : resource.getValue();
            if (eGDSInlineLink != null && (action = eGDSInlineLink.getAction()) != null && (analytics = action.getAnalytics()) != null) {
                clientSideAnalytics = analytics.getClientSideAnalytics();
            }
            arrayList.add(new InlineContent(text, value, text2, clientSideAnalytics));
        }
        return arrayList;
    }

    /* renamed from: y */
    public static final SpannableText m185533y(SweepstakesDashboardResponse.SignupPrompt signupPrompt) {
        SweepstakesDashboardResponse.Content1 content = signupPrompt.getContent();
        if (content != null) {
            return new SpannableText(content.getEgdsSpannableText().getText(), m185531w(content));
        }
        return null;
    }

    /* renamed from: z */
    public static final SweepstakesSignUpData m185534z(SweepstakesDashboardQuery.Data data) {
        return m185499B(data.getSweepstakesDashboard().getSweepstakesDashboardResponse());
    }
}
