package j82;

import bw.IdentitySendOTPSubmitMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentityOpenSheetAction;
import p191dw.IdentityPrimaryButton;
import p191dw.IdentitySendEmailOTPAction;
import p191dw.IdentitySendOTPAuthenticationFailureResponse;
import p191dw.IdentitySendOTPAuthenticationResponse;
import p191dw.IdentitySendOTPAuthenticationSuccessResponse;
import p191dw.IdentityUserAuthenticatorsListSuccessResponse;
import p251fw.IdentityErrorSummaryBannerFragment;
import p251fw.IdentityOtherOptionsButton;
import p251fw.IdentitySecondaryButton;
import p251fw.IdentitySendSMSOTPAction;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginUIPrimaryButton;
import p251fw.LoginUITertiaryButton;
import uz2.AbstractC76863d;

/* compiled from: ConfirmNumberExtensions.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b*\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\u0001*\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\b*\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\b*\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001b\u001a\u0011\u0010\u001e\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u0003\u001a\u0013\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010#\u001a\u0004\u0018\u00010\"*\u00020\u0000¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u0004\u0018\u00010\"*\u00020\u0000¢\u0006\u0004\b%\u0010$\u001a\u0013\u0010&\u001a\u0004\u0018\u00010\"*\u00020\u0000¢\u0006\u0004\b&\u0010$¨\u0006'"}, m122960d2 = {"Ldw/w4;", "", "h", "(Ldw/w4;)Ljava/lang/String;", "n", "Lfw/m4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldw/w4;)Lfw/m4;", "", "Ldw/t2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfw/m4;)Ljava/util/List;", "d", "(Ldw/t2$a;)Ljava/lang/String;", "Luz2/d;", "Lbw/k$b;", "Ldw/a4;", "m", "(Luz2/d;)Ldw/a4;", "Ldw/t3;", "e", "(Luz2/d;)Ldw/t3;", "Lke/h3;", PhoneLaunchActivity.TAG, "(Luz2/d;)Lke/h3;", "Lfw/w5$a;", "k", "(Ldw/w4;)Ljava/util/List;", "Ldw/p3$a;", "j", "l", "Lfw/t7;", "g", "(Ldw/w4;)Lfw/t7;", "Lfw/v7;", "i", "(Ldw/w4;)Lfw/v7;", "b", "o", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j82.a */
/* loaded from: classes19.dex */
public final class C36241a {
    /* renamed from: a */
    public static final List<IdentityButtonsSheet.Button> m108391a(@NotNull IdentityOtherOptionsButton identityOtherOptionsButton) {
        IdentityOpenSheetAction identityOpenSheetAction;
        IdentityOpenSheetAction.Sheet sheet;
        IdentityButtonsSheet identityButtonsSheet;
        Intrinsics.checkNotNullParameter(identityOtherOptionsButton, "<this>");
        IdentityOtherOptionsButton.ClickAction clickAction = identityOtherOptionsButton.getClickAction();
        if (clickAction == null || (identityOpenSheetAction = clickAction.getIdentityOpenSheetAction()) == null || (sheet = identityOpenSheetAction.getSheet()) == null || (identityButtonsSheet = sheet.getIdentityButtonsSheet()) == null) {
            return null;
        }
        return identityButtonsSheet.m69061a();
    }

    /* renamed from: b */
    public static final LoginAnalyticsInteractionEvent m108392b(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityOtherOptionsButton identityOtherOptionsButton;
        IdentityOtherOptionsButton.ClickAction clickAction;
        IdentityOpenSheetAction identityOpenSheetAction;
        List<IdentityOpenSheetAction.Analytic> listM69260a;
        IdentityOpenSheetAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.OtherOptionsButton otherOptionsButton = identityUserAuthenticatorsListSuccessResponse.getOtherOptionsButton();
        if (otherOptionsButton == null || (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) == null || (clickAction = identityOtherOptionsButton.getClickAction()) == null || (identityOpenSheetAction = clickAction.getIdentityOpenSheetAction()) == null || (listM69260a = identityOpenSheetAction.m69260a()) == null || (analytic = (IdentityOpenSheetAction.Analytic) CollectionsKt.m123365x0(listM69260a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: c */
    public static final IdentityOtherOptionsButton m108393c(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.OtherOptionsButton otherOptionsButton = identityUserAuthenticatorsListSuccessResponse.getOtherOptionsButton();
        if (otherOptionsButton != null) {
            return otherOptionsButton.getIdentityOtherOptionsButton();
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public static final String m108394d(@NotNull IdentityButtonsSheet.Button button) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        String primary = button.getIdentitySecondaryButton().getButton().getLoginUISecondaryButton().getPrimary();
        return primary == null ? "" : primary;
    }

    /* renamed from: e */
    public static final IdentitySendOTPAuthenticationFailureResponse m108395e(@NotNull AbstractC76863d<IdentitySendOTPSubmitMutation.Data> abstractC76863d) {
        IdentitySendOTPSubmitMutation.IdentitySendOTPAuthenticateSubmit identitySendOTPAuthenticateSubmit;
        IdentitySendOTPAuthenticationResponse identitySendOTPAuthenticationResponse;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentitySendOTPSubmitMutation.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identitySendOTPAuthenticateSubmit = dataMo240752a.getIdentitySendOTPAuthenticateSubmit()) == null || (identitySendOTPAuthenticationResponse = identitySendOTPAuthenticateSubmit.getIdentitySendOTPAuthenticationResponse()) == null) {
            return null;
        }
        return identitySendOTPAuthenticationResponse.getIdentitySendOTPAuthenticationFailureResponse();
    }

    /* renamed from: f */
    public static final UiBanner m108396f(@NotNull AbstractC76863d<IdentitySendOTPSubmitMutation.Data> abstractC76863d) {
        IdentitySendOTPSubmitMutation.IdentitySendOTPAuthenticateSubmit identitySendOTPAuthenticateSubmit;
        IdentitySendOTPAuthenticationResponse identitySendOTPAuthenticationResponse;
        IdentitySendOTPAuthenticationFailureResponse identitySendOTPAuthenticationFailureResponse;
        IdentitySendOTPAuthenticationFailureResponse.Banner banner;
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentitySendOTPSubmitMutation.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identitySendOTPAuthenticateSubmit = dataMo240752a.getIdentitySendOTPAuthenticateSubmit()) == null || (identitySendOTPAuthenticationResponse = identitySendOTPAuthenticateSubmit.getIdentitySendOTPAuthenticationResponse()) == null || (identitySendOTPAuthenticationFailureResponse = identitySendOTPAuthenticationResponse.getIdentitySendOTPAuthenticationFailureResponse()) == null || (banner = identitySendOTPAuthenticationFailureResponse.getBanner()) == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) {
            return null;
        }
        return summary.getUiBanner();
    }

    /* renamed from: g */
    public static final LoginAnalyticsImpressionEvent m108397g(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityUserAuthenticatorsListSuccessResponse.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        List<IdentityUserAuthenticatorsListSuccessResponse.Analytic> listM69194a = identityUserAuthenticatorsListSuccessResponse.m69194a();
        if (listM69194a == null || (analytic = (IdentityUserAuthenticatorsListSuccessResponse.Analytic) CollectionsKt.m123365x0(listM69194a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsImpressionEvent();
    }

    @NotNull
    /* renamed from: h */
    public static final String m108398h(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityPrimaryButton identityPrimaryButton;
        IdentityPrimaryButton.Button button;
        LoginUIPrimaryButton loginUIPrimaryButton;
        String primary;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.SendCodeButton sendCodeButton = identityUserAuthenticatorsListSuccessResponse.getSendCodeButton();
        return (sendCodeButton == null || (identityPrimaryButton = sendCodeButton.getIdentityPrimaryButton()) == null || (button = identityPrimaryButton.getButton()) == null || (loginUIPrimaryButton = button.getLoginUIPrimaryButton()) == null || (primary = loginUIPrimaryButton.getPrimary()) == null) ? "" : primary;
    }

    /* renamed from: i */
    public static final LoginAnalyticsInteractionEvent m108399i(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityPrimaryButton identityPrimaryButton;
        IdentityPrimaryButton.Action action;
        IdentitySendSMSOTPAction identitySendSMSOTPAction;
        List<IdentitySendSMSOTPAction.Analytic> listM84459b;
        IdentitySendSMSOTPAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.SendCodeButton sendCodeButton = identityUserAuthenticatorsListSuccessResponse.getSendCodeButton();
        if (sendCodeButton == null || (identityPrimaryButton = sendCodeButton.getIdentityPrimaryButton()) == null || (action = identityPrimaryButton.getAction()) == null || (identitySendSMSOTPAction = action.getIdentitySendSMSOTPAction()) == null || (listM84459b = identitySendSMSOTPAction.m84459b()) == null || (analytic = (IdentitySendSMSOTPAction.Analytic) CollectionsKt.m123365x0(listM84459b, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: j */
    public static final List<IdentitySendEmailOTPAction.AccountTakeOverWidget> m108400j(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityOtherOptionsButton identityOtherOptionsButton;
        List<IdentityButtonsSheet.Button> listM108391a;
        IdentitySecondaryButton identitySecondaryButton;
        IdentitySecondaryButton.Action action;
        IdentitySendEmailOTPAction identitySendEmailOTPAction;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.OtherOptionsButton otherOptionsButton = identityUserAuthenticatorsListSuccessResponse.getOtherOptionsButton();
        if (otherOptionsButton != null && (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) != null && (listM108391a = m108391a(identityOtherOptionsButton)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM108391a) {
                IdentitySendEmailOTPAction identitySendEmailOTPAction2 = ((IdentityButtonsSheet.Button) obj).getIdentitySecondaryButton().getAction().getIdentitySendEmailOTPAction();
                if ((identitySendEmailOTPAction2 != null ? identitySendEmailOTPAction2.m68898a() : null) != null) {
                    arrayList.add(obj);
                }
            }
            IdentityButtonsSheet.Button button = (IdentityButtonsSheet.Button) CollectionsKt.m123365x0(arrayList, 0);
            if (button != null && (identitySecondaryButton = button.getIdentitySecondaryButton()) != null && (action = identitySecondaryButton.getAction()) != null && (identitySendEmailOTPAction = action.getIdentitySendEmailOTPAction()) != null) {
                return identitySendEmailOTPAction.m68898a();
            }
        }
        return null;
    }

    /* renamed from: k */
    public static final List<IdentitySendSMSOTPAction.AccountTakeOverWidget> m108401k(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityPrimaryButton identityPrimaryButton;
        IdentityPrimaryButton.Action action;
        IdentitySendSMSOTPAction identitySendSMSOTPAction;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.SendCodeButton sendCodeButton = identityUserAuthenticatorsListSuccessResponse.getSendCodeButton();
        if (sendCodeButton == null || (identityPrimaryButton = sendCodeButton.getIdentityPrimaryButton()) == null || (action = identityPrimaryButton.getAction()) == null || (identitySendSMSOTPAction = action.getIdentitySendSMSOTPAction()) == null) {
            return null;
        }
        return identitySendSMSOTPAction.m84458a();
    }

    @NotNull
    /* renamed from: l */
    public static final String m108402l(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityPrimaryButton identityPrimaryButton;
        IdentityPrimaryButton.Action action;
        IdentitySendSMSOTPAction identitySendSMSOTPAction;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.SendCodeButton sendCodeButton = identityUserAuthenticatorsListSuccessResponse.getSendCodeButton();
        String sendSMSOTPContext = (sendCodeButton == null || (identityPrimaryButton = sendCodeButton.getIdentityPrimaryButton()) == null || (action = identityPrimaryButton.getAction()) == null || (identitySendSMSOTPAction = action.getIdentitySendSMSOTPAction()) == null) ? null : identitySendSMSOTPAction.getSendSMSOTPContext();
        return sendSMSOTPContext == null ? "" : sendSMSOTPContext;
    }

    /* renamed from: m */
    public static final IdentitySendOTPAuthenticationSuccessResponse m108403m(@NotNull AbstractC76863d<IdentitySendOTPSubmitMutation.Data> abstractC76863d) {
        IdentitySendOTPSubmitMutation.IdentitySendOTPAuthenticateSubmit identitySendOTPAuthenticateSubmit;
        IdentitySendOTPAuthenticationResponse identitySendOTPAuthenticationResponse;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentitySendOTPSubmitMutation.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identitySendOTPAuthenticateSubmit = dataMo240752a.getIdentitySendOTPAuthenticateSubmit()) == null || (identitySendOTPAuthenticationResponse = identitySendOTPAuthenticateSubmit.getIdentitySendOTPAuthenticationResponse()) == null) {
            return null;
        }
        return identitySendOTPAuthenticationResponse.getIdentitySendOTPAuthenticationSuccessResponse();
    }

    @NotNull
    /* renamed from: n */
    public static final String m108404n(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityOtherOptionsButton identityOtherOptionsButton;
        IdentityOtherOptionsButton.Button button;
        LoginUITertiaryButton loginUITertiaryButton;
        String primary;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.OtherOptionsButton otherOptionsButton = identityUserAuthenticatorsListSuccessResponse.getOtherOptionsButton();
        return (otherOptionsButton == null || (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) == null || (button = identityOtherOptionsButton.getButton()) == null || (loginUITertiaryButton = button.getLoginUITertiaryButton()) == null || (primary = loginUITertiaryButton.getPrimary()) == null) ? "" : primary;
    }

    /* renamed from: o */
    public static final LoginAnalyticsInteractionEvent m108405o(@NotNull IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse) {
        IdentityToolbar identityToolbar;
        List<IdentityToolbar.Analytic> listM84535a;
        IdentityToolbar.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityUserAuthenticatorsListSuccessResponse, "<this>");
        IdentityUserAuthenticatorsListSuccessResponse.Toolbar toolbar = identityUserAuthenticatorsListSuccessResponse.getToolbar();
        if (toolbar == null || (identityToolbar = toolbar.getIdentityToolbar()) == null || (listM84535a = identityToolbar.m84535a()) == null || (analytic = (IdentityToolbar.Analytic) CollectionsKt.m123365x0(listM84535a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }
}
