package l82;

import bw.IdentityAuthenticateByPasswordFormQuery;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByPasswordFormResponse;
import p191dw.IdentityOpenSheetAction;
import p251fw.EGDSEmailInputField;
import p251fw.IdentityInlineLink;
import p251fw.IdentityInlineLinkAction;
import p251fw.IdentityOtherOptionsButton;
import p251fw.IdentityPasswordInputField;
import p251fw.IdentitySpannableText;
import p251fw.IdentityToolbar;
import p251fw.IdentityVerifyPasswordAction;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginPrimaryButton;
import p251fw.LoginTertiaryButton;
import p251fw.LoginUIPrimaryButton;
import p251fw.LoginUITertiaryButton;
import p251fw.PasswordInput;
import uz2.AbstractC76863d;

/* compiled from: ConfirmPasswordExtension.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0005*\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005*\u00020\u0002¢\u0006\u0004\b\t\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\u0005*\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0007\u001a\u0013\u0010\u000b\u001a\u00020\u0005*\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\u0007\u001a\u0013\u0010\f\u001a\u00020\u0005*\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\u0007\u001a\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0014*\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0014*\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0014*\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0016\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0014*\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Luz2/d;", "Lbw/i$b;", "Ldw/d2;", "b", "(Luz2/d;)Ldw/d2;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldw/d2;)Ljava/lang/String;", "j", "e", "d", "m", "n", "", "Lfw/u9$a;", "l", "(Ldw/d2;)Ljava/util/List;", "Lfw/t7;", "h", "(Ldw/d2;)Lfw/t7;", "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldw/d2;)Lfw/v7;", "g", "i", PhoneLaunchActivity.TAG, "k", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l82.a */
/* loaded from: classes19.dex */
public final class C43251a {
    /* renamed from: a */
    public static final LoginAnalyticsInteractionEvent m136494a(@NotNull IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityToolbar identityToolbar;
        List<IdentityToolbar.Analytic> listM84535a;
        IdentityToolbar.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAuthenticateByPasswordFormResponse, "<this>");
        IdentityAuthenticateByPasswordFormResponse.Toolbar toolbar = identityAuthenticateByPasswordFormResponse.getToolbar();
        if (toolbar == null || (identityToolbar = toolbar.getIdentityToolbar()) == null || (listM84535a = identityToolbar.m84535a()) == null || (analytic = (IdentityToolbar.Analytic) CollectionsKt.m123365x0(listM84535a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: b */
    public static final IdentityAuthenticateByPasswordFormResponse m136495b(@NotNull AbstractC76863d<IdentityAuthenticateByPasswordFormQuery.Data> abstractC76863d) {
        IdentityAuthenticateByPasswordFormQuery.IdentityAuthenticateByPasswordForm identityAuthenticateByPasswordForm;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        IdentityAuthenticateByPasswordFormQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (identityAuthenticateByPasswordForm = dataMo240752a.getIdentityAuthenticateByPasswordForm()) == null) {
            return null;
        }
        return identityAuthenticateByPasswordForm.getIdentityAuthenticateByPasswordFormResponse();
    }

    @NotNull
    /* renamed from: c */
    public static final String m136496c(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityAuthenticateByPasswordFormResponse.EmailValue emailValue;
        EGDSEmailInputField eGDSEmailInputField;
        String value = (identityAuthenticateByPasswordFormResponse == null || (emailValue = identityAuthenticateByPasswordFormResponse.getEmailValue()) == null || (eGDSEmailInputField = emailValue.getEGDSEmailInputField()) == null) ? null : eGDSEmailInputField.getValue();
        return value == null ? "" : value;
    }

    @NotNull
    /* renamed from: d */
    public static final String m136497d(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityAuthenticateByPasswordFormResponse.ForgotPasswordLink forgotPasswordLink;
        IdentitySpannableText identitySpannableText;
        List<IdentitySpannableText.InlineContent> listM83763a;
        IdentitySpannableText.InlineContent inlineContent;
        IdentityInlineLink identityInlineLink;
        String text = (identityAuthenticateByPasswordFormResponse == null || (forgotPasswordLink = identityAuthenticateByPasswordFormResponse.getForgotPasswordLink()) == null || (identitySpannableText = forgotPasswordLink.getIdentitySpannableText()) == null || (listM83763a = identitySpannableText.m83763a()) == null || (inlineContent = (IdentitySpannableText.InlineContent) CollectionsKt.m123365x0(listM83763a, 0)) == null || (identityInlineLink = inlineContent.getIdentityInlineLink()) == null) ? null : identityInlineLink.getText();
        return text == null ? "" : text;
    }

    /* renamed from: e */
    public static final String m136498e(@NotNull IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentitySpannableText identitySpannableText;
        List<IdentitySpannableText.InlineContent> listM83763a;
        IdentitySpannableText.InlineContent inlineContent;
        IdentityInlineLink identityInlineLink;
        IdentityInlineLink.Action action;
        IdentityInlineLinkAction identityInlineLinkAction;
        Intrinsics.checkNotNullParameter(identityAuthenticateByPasswordFormResponse, "<this>");
        IdentityAuthenticateByPasswordFormResponse.ForgotPasswordLink forgotPasswordLink = identityAuthenticateByPasswordFormResponse.getForgotPasswordLink();
        if (forgotPasswordLink == null || (identitySpannableText = forgotPasswordLink.getIdentitySpannableText()) == null || (listM83763a = identitySpannableText.m83763a()) == null || (inlineContent = (IdentitySpannableText.InlineContent) CollectionsKt.m123365x0(listM83763a, 0)) == null || (identityInlineLink = inlineContent.getIdentityInlineLink()) == null || (action = identityInlineLink.getAction()) == null || (identityInlineLinkAction = action.getIdentityInlineLinkAction()) == null) {
            return null;
        }
        return identityInlineLinkAction.getUrl();
    }

    /* renamed from: f */
    public static final LoginAnalyticsInteractionEvent m136499f(@NotNull IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentitySpannableText identitySpannableText;
        List<IdentitySpannableText.InlineContent> listM83763a;
        IdentitySpannableText.InlineContent inlineContent;
        IdentityInlineLink identityInlineLink;
        IdentityInlineLink.Action action;
        IdentityInlineLinkAction identityInlineLinkAction;
        List<IdentityInlineLinkAction.Analytic> listM83861a;
        IdentityInlineLinkAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAuthenticateByPasswordFormResponse, "<this>");
        IdentityAuthenticateByPasswordFormResponse.ForgotPasswordLink forgotPasswordLink = identityAuthenticateByPasswordFormResponse.getForgotPasswordLink();
        if (forgotPasswordLink == null || (identitySpannableText = forgotPasswordLink.getIdentitySpannableText()) == null || (listM83763a = identitySpannableText.m83763a()) == null || (inlineContent = (IdentitySpannableText.InlineContent) CollectionsKt.m123365x0(listM83763a, 0)) == null || (identityInlineLink = inlineContent.getIdentityInlineLink()) == null || (action = identityInlineLink.getAction()) == null || (identityInlineLinkAction = action.getIdentityInlineLinkAction()) == null || (listM83861a = identityInlineLinkAction.m83861a()) == null || (analytic = (IdentityInlineLinkAction.Analytic) CollectionsKt.m123365x0(listM83861a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: g */
    public static final LoginAnalyticsInteractionEvent m136500g(@NotNull IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityPasswordInputField identityPasswordInputField;
        List<IdentityPasswordInputField.Analytic> listM84250a;
        Intrinsics.checkNotNullParameter(identityAuthenticateByPasswordFormResponse, "<this>");
        IdentityAuthenticateByPasswordFormResponse.PasswordInputField passwordInputField = identityAuthenticateByPasswordFormResponse.getPasswordInputField();
        if (passwordInputField != null && (identityPasswordInputField = passwordInputField.getIdentityPasswordInputField()) != null && (listM84250a = identityPasswordInputField.m84250a()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM84250a) {
                LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = ((IdentityPasswordInputField.Analytic) obj).getLoginAnalyticsInteractionEvent();
                if (Intrinsics.m123810e(loginAnalyticsInteractionEvent != null ? loginAnalyticsInteractionEvent.getEventName() : null, "form_field.inputted")) {
                    arrayList.add(obj);
                }
            }
            IdentityPasswordInputField.Analytic analytic = (IdentityPasswordInputField.Analytic) arrayList.get(0);
            if (analytic != null) {
                return analytic.getLoginAnalyticsInteractionEvent();
            }
        }
        return null;
    }

    /* renamed from: h */
    public static final LoginAnalyticsImpressionEvent m136501h(@NotNull IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityAuthenticateByPasswordFormResponse.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAuthenticateByPasswordFormResponse, "<this>");
        List<IdentityAuthenticateByPasswordFormResponse.Analytic> listM68384a = identityAuthenticateByPasswordFormResponse.m68384a();
        if (listM68384a == null || (analytic = (IdentityAuthenticateByPasswordFormResponse.Analytic) CollectionsKt.m123365x0(listM68384a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsImpressionEvent();
    }

    /* renamed from: i */
    public static final LoginAnalyticsInteractionEvent m136502i(@NotNull IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Action action;
        IdentityVerifyPasswordAction identityVerifyPasswordAction;
        List<IdentityVerifyPasswordAction.Analytic> listM84075b;
        IdentityVerifyPasswordAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAuthenticateByPasswordFormResponse, "<this>");
        IdentityAuthenticateByPasswordFormResponse.SignInButton signInButton = identityAuthenticateByPasswordFormResponse.getSignInButton();
        if (signInButton == null || (loginPrimaryButton = signInButton.getLoginPrimaryButton()) == null || (action = loginPrimaryButton.getAction()) == null || (identityVerifyPasswordAction = action.getIdentityVerifyPasswordAction()) == null || (listM84075b = identityVerifyPasswordAction.m84075b()) == null || (analytic = (IdentityVerifyPasswordAction.Analytic) CollectionsKt.m123365x0(listM84075b, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    @NotNull
    /* renamed from: j */
    public static final String m136503j(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityAuthenticateByPasswordFormResponse.PasswordInputField passwordInputField;
        IdentityPasswordInputField identityPasswordInputField;
        IdentityPasswordInputField.PasswordInput passwordInput;
        PasswordInput passwordInput2;
        String stringLabel = (identityAuthenticateByPasswordFormResponse == null || (passwordInputField = identityAuthenticateByPasswordFormResponse.getPasswordInputField()) == null || (identityPasswordInputField = passwordInputField.getIdentityPasswordInputField()) == null || (passwordInput = identityPasswordInputField.getPasswordInput()) == null || (passwordInput2 = passwordInput.getPasswordInput()) == null) ? null : passwordInput2.getStringLabel();
        return stringLabel == null ? "" : stringLabel;
    }

    /* renamed from: k */
    public static final LoginAnalyticsInteractionEvent m136504k(@NotNull IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityOtherOptionsButton identityOtherOptionsButton;
        IdentityOtherOptionsButton.ClickAction clickAction;
        IdentityOpenSheetAction identityOpenSheetAction;
        List<IdentityOpenSheetAction.Analytic> listM69260a;
        IdentityOpenSheetAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAuthenticateByPasswordFormResponse, "<this>");
        IdentityAuthenticateByPasswordFormResponse.OtherOptionsButton otherOptionsButton = identityAuthenticateByPasswordFormResponse.getOtherOptionsButton();
        if (otherOptionsButton == null || (identityOtherOptionsButton = otherOptionsButton.getIdentityOtherOptionsButton()) == null || (clickAction = identityOtherOptionsButton.getClickAction()) == null || (identityOpenSheetAction = clickAction.getIdentityOpenSheetAction()) == null || (listM69260a = identityOpenSheetAction.m69260a()) == null || (analytic = (IdentityOpenSheetAction.Analytic) CollectionsKt.m123365x0(listM69260a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: l */
    public static final List<PasswordInput.Validation> m136505l(@NotNull IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityPasswordInputField identityPasswordInputField;
        IdentityPasswordInputField.PasswordInput passwordInput;
        PasswordInput passwordInput2;
        Intrinsics.checkNotNullParameter(identityAuthenticateByPasswordFormResponse, "<this>");
        IdentityAuthenticateByPasswordFormResponse.PasswordInputField passwordInputField = identityAuthenticateByPasswordFormResponse.getPasswordInputField();
        if (passwordInputField == null || (identityPasswordInputField = passwordInputField.getIdentityPasswordInputField()) == null || (passwordInput = identityPasswordInputField.getPasswordInput()) == null || (passwordInput2 = passwordInput.getPasswordInput()) == null) {
            return null;
        }
        return passwordInput2.m84405g();
    }

    @NotNull
    /* renamed from: m */
    public static final String m136506m(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityAuthenticateByPasswordFormResponse.SignInButton signInButton;
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Button button;
        LoginUIPrimaryButton loginUIPrimaryButton;
        String primary = (identityAuthenticateByPasswordFormResponse == null || (signInButton = identityAuthenticateByPasswordFormResponse.getSignInButton()) == null || (loginPrimaryButton = signInButton.getLoginPrimaryButton()) == null || (button = loginPrimaryButton.getButton()) == null || (loginUIPrimaryButton = button.getLoginUIPrimaryButton()) == null) ? null : loginUIPrimaryButton.getPrimary();
        return primary == null ? "" : primary;
    }

    @NotNull
    /* renamed from: n */
    public static final String m136507n(IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse) {
        IdentityAuthenticateByPasswordFormResponse.EmailAuthButton emailAuthButton;
        LoginTertiaryButton loginTertiaryButton;
        LoginTertiaryButton.Button button;
        LoginUITertiaryButton loginUITertiaryButton;
        IdentityAuthenticateByPasswordFormResponse.OtherOptionsButton otherOptionsButton;
        if (identityAuthenticateByPasswordFormResponse == null || (otherOptionsButton = identityAuthenticateByPasswordFormResponse.getOtherOptionsButton()) == null) {
            String primary = (identityAuthenticateByPasswordFormResponse == null || (emailAuthButton = identityAuthenticateByPasswordFormResponse.getEmailAuthButton()) == null || (loginTertiaryButton = emailAuthButton.getLoginTertiaryButton()) == null || (button = loginTertiaryButton.getButton()) == null || (loginUITertiaryButton = button.getLoginUITertiaryButton()) == null) ? null : loginUITertiaryButton.getPrimary();
            return primary == null ? "" : primary;
        }
        String primary2 = otherOptionsButton.getIdentityOtherOptionsButton().getButton().getLoginUITertiaryButton().getPrimary();
        return primary2 == null ? "" : primary2;
    }
}
