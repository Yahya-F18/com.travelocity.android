package s82;

import bw.IdentityAddIdentifierByOTPFormQuery;
import bw.IdentityAddPhoneResendOTPSubmitMutation;
import bw.IdentityAddPhoneVerifyOTPSubmitMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddIdentifierByOTPFormSuccessResponse;
import p191dw.IdentityAddPhoneResendOTPSubmitFailureResponse;
import p191dw.IdentityAddPhoneResendOTPSubmitSuccessResponse;
import p191dw.IdentityAddPhoneVerifyOTPSubmitFailureResponse;
import p191dw.IdentityAddPhoneVerifyOTPSubmitSuccessResponse;
import p251fw.IdentityErrorSummaryBannerFragment;
import p251fw.IdentityResendCodeButton;
import p251fw.IdentityResendOTPAction;
import p251fw.IdentityToolbar;
import p251fw.IdentityVerifyOTPAction;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginEGDSNumberInputField;
import p251fw.LoginNumberInputField;
import p251fw.LoginPrimaryButton;
import p251fw.LoginUIPrimaryButton;
import p251fw.LoginUITertiaryButton;
import re.UiToolbarFragment;
import uz2.AbstractC76863d;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013*\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u001c¢\u0006\u0004\b \u0010!\u001a\u001b\u0010$\u001a\u0004\u0018\u00010#*\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0017¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010'\u001a\u0004\u0018\u00010&*\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0017¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010)\u001a\u0004\u0018\u00010\u001f*\u00020&¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010,\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020+0\u0017¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010/\u001a\u0004\u0018\u00010.*\u00020\u0004¢\u0006\u0004\b/\u00100\u001a\u0013\u00101\u001a\u0004\u0018\u00010.*\u00020\u0004¢\u0006\u0004\b1\u00100\u001a\u0013\u00102\u001a\u0004\u0018\u00010.*\u00020\u0004¢\u0006\u0004\b2\u00100\u001a\u0013\u00103\u001a\u0004\u0018\u00010.*\u00020\u0004¢\u0006\u0004\b3\u00100\u001a\u0013\u00105\u001a\u0004\u0018\u000104*\u00020#¢\u0006\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lfw/y4;", "Lfw/q9;", "p", "(Lfw/y4;)Lfw/q9;", "Ldw/s;", "k", "(Ldw/s;)Lfw/y4;", "Lfw/k9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldw/s;)Lfw/k9;", "Lre/hf0;", "r", "(Ldw/s;)Lre/hf0;", "Lfw/q8;", "h", "(Ldw/s;)Lfw/q8;", "Lfw/c8;", "i", "(Ldw/s;)Lfw/c8;", "", "Lfw/q8$d;", "j", "(Ldw/s;)Ljava/util/List;", "Luz2/d;", "Lbw/g$b;", "Ldw/p1;", "o", "(Luz2/d;)Ldw/p1;", "Ldw/k1;", "e", "(Luz2/d;)Ldw/k1;", "Lke/h3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldw/k1;)Lke/h3;", "Lbw/e$b;", "Ldw/v0;", "n", "(Luz2/d;)Ldw/v0;", "Ldw/q0;", "d", "(Luz2/d;)Ldw/q0;", "b", "(Ldw/q0;)Lke/h3;", "Lbw/d$b;", "m", "(Luz2/d;)Ldw/s;", "Lfw/v7;", "s", "(Ldw/s;)Lfw/v7;", PhoneLaunchActivity.TAG, "g", "l", "", "q", "(Ldw/v0;)Ljava/lang/String;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s82.b */
/* loaded from: classes19.dex */
public final class C68054b {
    /* renamed from: a */
    public static final LoginUIPrimaryButton m213569a(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Button button;
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        IdentityAddIdentifierByOTPFormSuccessResponse.ContinueButton continueButton = identityAddIdentifierByOTPFormSuccessResponse.getContinueButton();
        if (continueButton == null || (loginPrimaryButton = continueButton.getLoginPrimaryButton()) == null || (button = loginPrimaryButton.getButton()) == null) {
            return null;
        }
        return button.getLoginUIPrimaryButton();
    }

    /* renamed from: b */
    public static final UiBanner m213570b(@NotNull IdentityAddPhoneResendOTPSubmitFailureResponse identityAddPhoneResendOTPSubmitFailureResponse) {
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        Intrinsics.checkNotNullParameter(identityAddPhoneResendOTPSubmitFailureResponse, "<this>");
        IdentityAddPhoneResendOTPSubmitFailureResponse.Banner banner = identityAddPhoneResendOTPSubmitFailureResponse.getBanner();
        if (banner == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) {
            return null;
        }
        return summary.getUiBanner();
    }

    /* renamed from: c */
    public static final UiBanner m213571c(@NotNull IdentityAddPhoneVerifyOTPSubmitFailureResponse identityAddPhoneVerifyOTPSubmitFailureResponse) {
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        Intrinsics.checkNotNullParameter(identityAddPhoneVerifyOTPSubmitFailureResponse, "<this>");
        IdentityAddPhoneVerifyOTPSubmitFailureResponse.Banner banner = identityAddPhoneVerifyOTPSubmitFailureResponse.getBanner();
        if (banner == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) {
            return null;
        }
        return summary.getUiBanner();
    }

    /* renamed from: d */
    public static final IdentityAddPhoneResendOTPSubmitFailureResponse m213572d(@NotNull AbstractC76863d<IdentityAddPhoneResendOTPSubmitMutation.Data> abstractC76863d) {
        IdentityAddPhoneResendOTPSubmitMutation.IdentityAddPhoneResendOTPSubmit identityAddPhoneResendOTPSubmit;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentityAddPhoneResendOTPSubmitMutation.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identityAddPhoneResendOTPSubmit = dataMo240752a.getIdentityAddPhoneResendOTPSubmit()) == null) {
            return null;
        }
        return identityAddPhoneResendOTPSubmit.getIdentityAddPhoneResendOTPSubmitFailureResponse();
    }

    /* renamed from: e */
    public static final IdentityAddPhoneVerifyOTPSubmitFailureResponse m213573e(@NotNull AbstractC76863d<IdentityAddPhoneVerifyOTPSubmitMutation.Data> abstractC76863d) {
        IdentityAddPhoneVerifyOTPSubmitMutation.IdentityAddPhoneVerifyOTPSubmit identityAddPhoneVerifyOTPSubmit;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentityAddPhoneVerifyOTPSubmitMutation.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identityAddPhoneVerifyOTPSubmit = dataMo240752a.getIdentityAddPhoneVerifyOTPSubmit()) == null) {
            return null;
        }
        return identityAddPhoneVerifyOTPSubmit.getIdentityAddPhoneVerifyOTPSubmitFailureResponse();
    }

    /* renamed from: f */
    public static final LoginAnalyticsInteractionEvent m213574f(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        List<LoginNumberInputField.Analytic> listM84264a;
        Object next;
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        LoginNumberInputField loginNumberInputFieldM213576h = m213576h(identityAddIdentifierByOTPFormSuccessResponse);
        if (loginNumberInputFieldM213576h != null && (listM84264a = loginNumberInputFieldM213576h.m84264a()) != null) {
            Iterator<T> it = listM84264a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = ((LoginNumberInputField.Analytic) next).getLoginAnalyticsInteractionEvent();
                if (Intrinsics.m123810e(loginAnalyticsInteractionEvent != null ? loginAnalyticsInteractionEvent.getEventName() : null, "form_field.inputted")) {
                    break;
                }
            }
            LoginNumberInputField.Analytic analytic = (LoginNumberInputField.Analytic) next;
            if (analytic != null) {
                return analytic.getLoginAnalyticsInteractionEvent();
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final LoginAnalyticsInteractionEvent m213575g(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Action action;
        IdentityVerifyOTPAction identityVerifyOTPAction;
        List<IdentityVerifyOTPAction.Analytic> listM83920b;
        IdentityVerifyOTPAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        IdentityAddIdentifierByOTPFormSuccessResponse.ContinueButton continueButton = identityAddIdentifierByOTPFormSuccessResponse.getContinueButton();
        if (continueButton == null || (loginPrimaryButton = continueButton.getLoginPrimaryButton()) == null || (action = loginPrimaryButton.getAction()) == null || (identityVerifyOTPAction = action.getIdentityVerifyOTPAction()) == null || (listM83920b = identityVerifyOTPAction.m83920b()) == null || (analytic = (IdentityVerifyOTPAction.Analytic) CollectionsKt.m123365x0(listM83920b, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: h */
    public static final LoginNumberInputField m213576h(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        IdentityAddIdentifierByOTPFormSuccessResponse.OneTimePasscodeField oneTimePasscodeField = identityAddIdentifierByOTPFormSuccessResponse.getOneTimePasscodeField();
        if (oneTimePasscodeField != null) {
            return oneTimePasscodeField.getLoginNumberInputField();
        }
        return null;
    }

    /* renamed from: i */
    public static final LoginEGDSNumberInputField m213577i(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        LoginNumberInputField.Input input;
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        LoginNumberInputField loginNumberInputFieldM213576h = m213576h(identityAddIdentifierByOTPFormSuccessResponse);
        if (loginNumberInputFieldM213576h == null || (input = loginNumberInputFieldM213576h.getInput()) == null) {
            return null;
        }
        return input.getLoginEGDSNumberInputField();
    }

    /* renamed from: j */
    public static final List<LoginNumberInputField.Validation> m213578j(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        LoginNumberInputField loginNumberInputFieldM213576h = m213576h(identityAddIdentifierByOTPFormSuccessResponse);
        if (loginNumberInputFieldM213576h != null) {
            return loginNumberInputFieldM213576h.m84267d();
        }
        return null;
    }

    /* renamed from: k */
    public static final IdentityResendCodeButton m213579k(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        IdentityAddIdentifierByOTPFormSuccessResponse.ResendCodeButton resendCodeButton = identityAddIdentifierByOTPFormSuccessResponse.getResendCodeButton();
        if (resendCodeButton != null) {
            return resendCodeButton.getIdentityResendCodeButton();
        }
        return null;
    }

    /* renamed from: l */
    public static final LoginAnalyticsInteractionEvent m213580l(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        IdentityResendCodeButton identityResendCodeButton;
        IdentityResendCodeButton.Action action;
        IdentityResendOTPAction identityResendOTPAction;
        List<IdentityResendOTPAction.Analytic> listM83871b;
        IdentityResendOTPAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        IdentityAddIdentifierByOTPFormSuccessResponse.ResendCodeButton resendCodeButton = identityAddIdentifierByOTPFormSuccessResponse.getResendCodeButton();
        if (resendCodeButton == null || (identityResendCodeButton = resendCodeButton.getIdentityResendCodeButton()) == null || (action = identityResendCodeButton.getAction()) == null || (identityResendOTPAction = action.getIdentityResendOTPAction()) == null || (listM83871b = identityResendOTPAction.m83871b()) == null || (analytic = (IdentityResendOTPAction.Analytic) CollectionsKt.m123365x0(listM83871b, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: m */
    public static final IdentityAddIdentifierByOTPFormSuccessResponse m213581m(@NotNull AbstractC76863d<IdentityAddIdentifierByOTPFormQuery.Data> abstractC76863d) {
        IdentityAddIdentifierByOTPFormQuery.IdentityAddIdentifierByOTPForm identityAddIdentifierByOTPForm;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentityAddIdentifierByOTPFormQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identityAddIdentifierByOTPForm = dataMo240752a.getIdentityAddIdentifierByOTPForm()) == null) {
            return null;
        }
        return identityAddIdentifierByOTPForm.getIdentityAddIdentifierByOTPFormSuccessResponse();
    }

    /* renamed from: n */
    public static final IdentityAddPhoneResendOTPSubmitSuccessResponse m213582n(@NotNull AbstractC76863d<IdentityAddPhoneResendOTPSubmitMutation.Data> abstractC76863d) {
        IdentityAddPhoneResendOTPSubmitMutation.IdentityAddPhoneResendOTPSubmit identityAddPhoneResendOTPSubmit;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentityAddPhoneResendOTPSubmitMutation.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identityAddPhoneResendOTPSubmit = dataMo240752a.getIdentityAddPhoneResendOTPSubmit()) == null) {
            return null;
        }
        return identityAddPhoneResendOTPSubmit.getIdentityAddPhoneResendOTPSubmitSuccessResponse();
    }

    /* renamed from: o */
    public static final IdentityAddPhoneVerifyOTPSubmitSuccessResponse m213583o(@NotNull AbstractC76863d<IdentityAddPhoneVerifyOTPSubmitMutation.Data> abstractC76863d) {
        IdentityAddPhoneVerifyOTPSubmitMutation.IdentityAddPhoneVerifyOTPSubmit identityAddPhoneVerifyOTPSubmit;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentityAddPhoneVerifyOTPSubmitMutation.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identityAddPhoneVerifyOTPSubmit = dataMo240752a.getIdentityAddPhoneVerifyOTPSubmit()) == null) {
            return null;
        }
        return identityAddPhoneVerifyOTPSubmit.getIdentityAddPhoneVerifyOTPSubmitSuccessResponse();
    }

    @NotNull
    /* renamed from: p */
    public static final LoginUITertiaryButton m213584p(@NotNull IdentityResendCodeButton identityResendCodeButton) {
        Intrinsics.checkNotNullParameter(identityResendCodeButton, "<this>");
        return identityResendCodeButton.getButton().getLoginUITertiaryButton();
    }

    /* renamed from: q */
    public static final String m213585q(@NotNull IdentityAddPhoneResendOTPSubmitSuccessResponse identityAddPhoneResendOTPSubmitSuccessResponse) {
        Intrinsics.checkNotNullParameter(identityAddPhoneResendOTPSubmitSuccessResponse, "<this>");
        return null;
    }

    /* renamed from: r */
    public static final UiToolbarFragment m213586r(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        IdentityToolbar identityToolbar;
        IdentityToolbar.Toolbar toolbar;
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        IdentityAddIdentifierByOTPFormSuccessResponse.Toolbar toolbar2 = identityAddIdentifierByOTPFormSuccessResponse.getToolbar();
        if (toolbar2 == null || (identityToolbar = toolbar2.getIdentityToolbar()) == null || (toolbar = identityToolbar.getToolbar()) == null) {
            return null;
        }
        return toolbar.getUiToolbarFragment();
    }

    /* renamed from: s */
    public static final LoginAnalyticsInteractionEvent m213587s(@NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse) {
        IdentityToolbar identityToolbar;
        List<IdentityToolbar.Analytic> listM84535a;
        IdentityToolbar.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "<this>");
        IdentityAddIdentifierByOTPFormSuccessResponse.Toolbar toolbar = identityAddIdentifierByOTPFormSuccessResponse.getToolbar();
        if (toolbar == null || (identityToolbar = toolbar.getIdentityToolbar()) == null || (listM84535a = identityToolbar.m84535a()) == null || (analytic = (IdentityToolbar.Analytic) CollectionsKt.firstOrNull(listM84535a)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }
}
