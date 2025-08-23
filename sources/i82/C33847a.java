package i82;

import bw.IdentityAuthenticateByOTPFormQuery;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByOTPFormResponse;
import p191dw.IdentityOpenSheetAction;
import p251fw.IdentityOtherOptionsButton;
import p251fw.IdentityResendCodeButton;
import p251fw.IdentityResendEmailOTPAction;
import p251fw.IdentityResendSMSOTPAction;
import p251fw.IdentityToolbar;
import p251fw.IdentityVerifyEmailOTPAction;
import p251fw.IdentityVerifySMSOTPAction;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginEGDSNumberInputField;
import p251fw.LoginNumberInputField;
import p251fw.LoginPrimaryButton;
import p251fw.LoginTertiaryButton;
import p251fw.LoginUIPrimaryButton;
import p251fw.LoginUITertiaryButton;
import uz2.AbstractC76863d;

/* compiled from: ConfirmEmailExtension.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0005*\u00020\u0002¢\u0006\u0004\b\t\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\u0005*\u00020\u0002¢\u0006\u0004\b\n\u0010\u0007\u001a\u0011\u0010\u000b\u001a\u00020\u0005*\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0007\u001a\u0011\u0010\f\u001a\u00020\u0005*\u00020\u0002¢\u0006\u0004\b\f\u0010\u0007\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0013*\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0015\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0013*\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0015\u001a\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0013*\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u0015\u001a\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0013*\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u0015¨\u0006\u001d"}, m122960d2 = {"Luz2/d;", "Lbw/h$b;", "Ldw/t1;", "d", "(Luz2/d;)Ldw/t1;", "", "b", "(Ldw/t1;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", "n", "o", "Lfw/m4;", "g", "(Ldw/t1;)Lfw/m4;", "Lfw/y4;", "j", "(Ldw/t1;)Lfw/y4;", "Lfw/v7;", "m", "(Ldw/t1;)Lfw/v7;", "Lfw/t7;", "i", "(Ldw/t1;)Lfw/t7;", PhoneLaunchActivity.TAG, "e", "k", "l", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i82.a */
/* loaded from: classes19.dex */
public final class C33847a {
    @NotNull
    /* renamed from: a */
    public static final String m100592a(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Button button;
        LoginUIPrimaryButton loginUIPrimaryButton;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.ContinueButton continueButton = identityAuthenticateByOTPFormResponse.getContinueButton();
        String primary = (continueButton == null || (loginPrimaryButton = continueButton.getLoginPrimaryButton()) == null || (button = loginPrimaryButton.getButton()) == null || (loginUIPrimaryButton = button.getLoginUIPrimaryButton()) == null) ? null : loginUIPrimaryButton.getPrimary();
        return primary == null ? "" : primary;
    }

    @NotNull
    /* renamed from: b */
    public static final String m100593b(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        LoginNumberInputField loginNumberInputField;
        LoginNumberInputField.Input input;
        LoginEGDSNumberInputField loginEGDSNumberInputField;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.OneTimePasscodeField oneTimePasscodeField = identityAuthenticateByOTPFormResponse.getOneTimePasscodeField();
        String label = (oneTimePasscodeField == null || (loginNumberInputField = oneTimePasscodeField.getLoginNumberInputField()) == null || (input = loginNumberInputField.getInput()) == null || (loginEGDSNumberInputField = input.getLoginEGDSNumberInputField()) == null) ? null : loginEGDSNumberInputField.getLabel();
        return label == null ? "" : label;
    }

    @NotNull
    /* renamed from: c */
    public static final String m100594c(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        LoginNumberInputField loginNumberInputField;
        LoginNumberInputField.Input input;
        LoginEGDSNumberInputField loginEGDSNumberInputField;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.OneTimePasscodeField oneTimePasscodeField = identityAuthenticateByOTPFormResponse.getOneTimePasscodeField();
        String placeholder = (oneTimePasscodeField == null || (loginNumberInputField = oneTimePasscodeField.getLoginNumberInputField()) == null || (input = loginNumberInputField.getInput()) == null || (loginEGDSNumberInputField = input.getLoginEGDSNumberInputField()) == null) ? null : loginEGDSNumberInputField.getPlaceholder();
        return placeholder == null ? "" : placeholder;
    }

    /* renamed from: d */
    public static final IdentityAuthenticateByOTPFormResponse m100595d(@NotNull AbstractC76863d<IdentityAuthenticateByOTPFormQuery.Data> abstractC76863d) {
        IdentityAuthenticateByOTPFormQuery.IdentityAuthenticateByOTPForm identityAuthenticateByOTPForm;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentityAuthenticateByOTPFormQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identityAuthenticateByOTPForm = dataMo240752a.getIdentityAuthenticateByOTPForm()) == null) {
            return null;
        }
        return identityAuthenticateByOTPForm.getIdentityAuthenticateByOTPFormResponse();
    }

    /* renamed from: e */
    public static final LoginAnalyticsInteractionEvent m100596e(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Action action;
        IdentityVerifyEmailOTPAction identityVerifyEmailOTPAction;
        List<IdentityVerifyEmailOTPAction.Analytic> listM83768b;
        IdentityVerifyEmailOTPAction.Analytic analytic;
        LoginPrimaryButton loginPrimaryButton2;
        LoginPrimaryButton.Action action2;
        IdentityVerifySMSOTPAction identityVerifySMSOTPAction;
        List<IdentityVerifySMSOTPAction.Analytic> listM84224b;
        IdentityVerifySMSOTPAction.Analytic analytic2;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.ContinueButton continueButton = identityAuthenticateByOTPFormResponse.getContinueButton();
        if (continueButton != null && (loginPrimaryButton2 = continueButton.getLoginPrimaryButton()) != null && (action2 = loginPrimaryButton2.getAction()) != null && (identityVerifySMSOTPAction = action2.getIdentityVerifySMSOTPAction()) != null && (listM84224b = identityVerifySMSOTPAction.m84224b()) != null && (analytic2 = (IdentityVerifySMSOTPAction.Analytic) CollectionsKt.m123365x0(listM84224b, 0)) != null && (loginAnalyticsInteractionEvent = analytic2.getLoginAnalyticsInteractionEvent()) != null) {
            return loginAnalyticsInteractionEvent;
        }
        IdentityAuthenticateByOTPFormResponse.ContinueButton continueButton2 = identityAuthenticateByOTPFormResponse.getContinueButton();
        if (continueButton2 == null || (loginPrimaryButton = continueButton2.getLoginPrimaryButton()) == null || (action = loginPrimaryButton.getAction()) == null || (identityVerifyEmailOTPAction = action.getIdentityVerifyEmailOTPAction()) == null || (listM83768b = identityVerifyEmailOTPAction.m83768b()) == null || (analytic = (IdentityVerifyEmailOTPAction.Analytic) CollectionsKt.m123365x0(listM83768b, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: f */
    public static final LoginAnalyticsInteractionEvent m100597f(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        LoginNumberInputField loginNumberInputField;
        List<LoginNumberInputField.Analytic> listM84264a;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.OneTimePasscodeField oneTimePasscodeField = identityAuthenticateByOTPFormResponse.getOneTimePasscodeField();
        if (oneTimePasscodeField != null && (loginNumberInputField = oneTimePasscodeField.getLoginNumberInputField()) != null && (listM84264a = loginNumberInputField.m84264a()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM84264a) {
                LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = ((LoginNumberInputField.Analytic) obj).getLoginAnalyticsInteractionEvent();
                if (Intrinsics.m123810e(loginAnalyticsInteractionEvent != null ? loginAnalyticsInteractionEvent.getEventName() : null, "form_field.inputted")) {
                    arrayList.add(obj);
                }
            }
            LoginNumberInputField.Analytic analytic = (LoginNumberInputField.Analytic) arrayList.get(0);
            if (analytic != null) {
                return analytic.getLoginAnalyticsInteractionEvent();
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final IdentityOtherOptionsButton m100598g(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.OtherOptionsButton otherOptionsButton = identityAuthenticateByOTPFormResponse.getOtherOptionsButton();
        if (otherOptionsButton != null) {
            return otherOptionsButton.getIdentityOtherOptionsButton();
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public static final String m100599h(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        IdentityOtherOptionsButton identityOtherOptionsButton;
        IdentityOtherOptionsButton.Button button;
        LoginUITertiaryButton loginUITertiaryButton;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.OtherOptionsButton otherOptionsButton = identityAuthenticateByOTPFormResponse.getOtherOptionsButton();
        String primary = (otherOptionsButton == null || (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) == null || (button = identityOtherOptionsButton.getButton()) == null || (loginUITertiaryButton = button.getLoginUITertiaryButton()) == null) ? null : loginUITertiaryButton.getPrimary();
        return primary == null ? "" : primary;
    }

    /* renamed from: i */
    public static final LoginAnalyticsImpressionEvent m100600i(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        IdentityAuthenticateByOTPFormResponse.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        List<IdentityAuthenticateByOTPFormResponse.Analytic> listM69033a = identityAuthenticateByOTPFormResponse.m69033a();
        if (listM69033a == null || (analytic = listM69033a.get(0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsImpressionEvent();
    }

    /* renamed from: j */
    public static final IdentityResendCodeButton m100601j(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton = identityAuthenticateByOTPFormResponse.getResendCodeButton();
        if (resendCodeButton != null) {
            return resendCodeButton.getIdentityResendCodeButton();
        }
        return null;
    }

    /* renamed from: k */
    public static final LoginAnalyticsInteractionEvent m100602k(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        IdentityResendCodeButton identityResendCodeButton;
        IdentityResendCodeButton.Action action;
        IdentityResendEmailOTPAction identityResendEmailOTPAction;
        List<IdentityResendEmailOTPAction.Analytic> listM83726b;
        IdentityResendEmailOTPAction.Analytic analytic;
        IdentityResendCodeButton identityResendCodeButton2;
        IdentityResendCodeButton.Action action2;
        IdentityResendSMSOTPAction identityResendSMSOTPAction;
        List<IdentityResendSMSOTPAction.Analytic> listM84019b;
        IdentityResendSMSOTPAction.Analytic analytic2;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton = identityAuthenticateByOTPFormResponse.getResendCodeButton();
        if (resendCodeButton != null && (identityResendCodeButton2 = resendCodeButton.getIdentityResendCodeButton()) != null && (action2 = identityResendCodeButton2.getAction()) != null && (identityResendSMSOTPAction = action2.getIdentityResendSMSOTPAction()) != null && (listM84019b = identityResendSMSOTPAction.m84019b()) != null && (analytic2 = (IdentityResendSMSOTPAction.Analytic) CollectionsKt.m123365x0(listM84019b, 0)) != null && (loginAnalyticsInteractionEvent = analytic2.getLoginAnalyticsInteractionEvent()) != null) {
            return loginAnalyticsInteractionEvent;
        }
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton2 = identityAuthenticateByOTPFormResponse.getResendCodeButton();
        if (resendCodeButton2 == null || (identityResendCodeButton = resendCodeButton2.getIdentityResendCodeButton()) == null || (action = identityResendCodeButton.getAction()) == null || (identityResendEmailOTPAction = action.getIdentityResendEmailOTPAction()) == null || (listM83726b = identityResendEmailOTPAction.m83726b()) == null || (analytic = (IdentityResendEmailOTPAction.Analytic) CollectionsKt.m123365x0(listM83726b, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: l */
    public static final LoginAnalyticsInteractionEvent m100603l(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        IdentityOtherOptionsButton identityOtherOptionsButton;
        IdentityOtherOptionsButton.ClickAction clickAction;
        IdentityOpenSheetAction identityOpenSheetAction;
        List<IdentityOpenSheetAction.Analytic> listM69260a;
        IdentityOpenSheetAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.OtherOptionsButton otherOptionsButton = identityAuthenticateByOTPFormResponse.getOtherOptionsButton();
        if (otherOptionsButton == null || (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) == null || (clickAction = identityOtherOptionsButton.getClickAction()) == null || (identityOpenSheetAction = clickAction.getIdentityOpenSheetAction()) == null || (listM69260a = identityOpenSheetAction.m69260a()) == null || (analytic = (IdentityOpenSheetAction.Analytic) CollectionsKt.m123365x0(listM69260a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: m */
    public static final LoginAnalyticsInteractionEvent m100604m(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        IdentityToolbar identityToolbar;
        List<IdentityToolbar.Analytic> listM84535a;
        IdentityToolbar.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.Toolbar toolbar = identityAuthenticateByOTPFormResponse.getToolbar();
        if (toolbar == null || (identityToolbar = toolbar.getIdentityToolbar()) == null || (listM84535a = identityToolbar.m84535a()) == null || (analytic = (IdentityToolbar.Analytic) CollectionsKt.m123365x0(listM84535a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    @NotNull
    /* renamed from: n */
    public static final String m100605n(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        LoginTertiaryButton loginTertiaryButton;
        LoginTertiaryButton.Button button;
        LoginUITertiaryButton loginUITertiaryButton;
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityAuthenticateByOTPFormResponse.UsePasswordButton usePasswordButton = identityAuthenticateByOTPFormResponse.getUsePasswordButton();
        String primary = (usePasswordButton == null || (loginTertiaryButton = usePasswordButton.getLoginTertiaryButton()) == null || (button = loginTertiaryButton.getButton()) == null || (loginUITertiaryButton = button.getLoginUITertiaryButton()) == null) ? null : loginUITertiaryButton.getPrimary();
        return primary == null ? "" : primary;
    }

    @NotNull
    /* renamed from: o */
    public static final String m100606o(@NotNull IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse) {
        Intrinsics.checkNotNullParameter(identityAuthenticateByOTPFormResponse, "<this>");
        IdentityResendCodeButton identityResendCodeButtonM100601j = m100601j(identityAuthenticateByOTPFormResponse);
        String description = identityResendCodeButtonM100601j != null ? identityResendCodeButtonM100601j.getDescription() : null;
        IdentityResendCodeButton identityResendCodeButtonM100601j2 = m100601j(identityAuthenticateByOTPFormResponse);
        return description + "\n" + (identityResendCodeButtonM100601j2 != null ? identityResendCodeButtonM100601j2.getTimerText() : null);
    }
}
