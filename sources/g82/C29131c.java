package g82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddPhoneFormSuccessResponse;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentityOpenSheetAction;
import p251fw.IdentityOtherOptionsButton;
import p251fw.IdentitySendCodeAction;
import p251fw.IdentitySkipNowAction;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginNumberInputField;
import p251fw.LoginPhoneNumberField;
import p251fw.LoginPrimaryButton;
import p251fw.LoginTertiaryButton;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lfw/m4;", "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfw/m4;)Lfw/v7;", "Lfw/w8;", "b", "(Lfw/w8;)Lfw/v7;", "Ldw/f0;", "Lfw/s5$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldw/f0;)Lfw/s5$b;", "d", "(Ldw/f0;)Lfw/v7;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g82.c */
/* loaded from: classes19.dex */
public final class C29131c {
    /* renamed from: a */
    public static final LoginAnalyticsInteractionEvent m86706a(@NotNull IdentityOtherOptionsButton identityOtherOptionsButton) {
        IdentityOpenSheetAction identityOpenSheetAction;
        IdentityOpenSheetAction.Sheet sheet;
        IdentityButtonsSheet identityButtonsSheet;
        IdentityButtonsSheet.Toolbar toolbar;
        IdentityToolbar identityToolbar;
        List<IdentityToolbar.Analytic> listM84535a;
        IdentityToolbar.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityOtherOptionsButton, "<this>");
        IdentityOtherOptionsButton.ClickAction clickAction = identityOtherOptionsButton.getClickAction();
        if (clickAction == null || (identityOpenSheetAction = clickAction.getIdentityOpenSheetAction()) == null || (sheet = identityOpenSheetAction.getSheet()) == null || (identityButtonsSheet = sheet.getIdentityButtonsSheet()) == null || (toolbar = identityButtonsSheet.getToolbar()) == null || (identityToolbar = toolbar.getIdentityToolbar()) == null || (listM84535a = identityToolbar.m84535a()) == null || (analytic = listM84535a.get(0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    /* renamed from: b */
    public static final LoginAnalyticsInteractionEvent m86707b(@NotNull LoginPhoneNumberField loginPhoneNumberField) {
        Intrinsics.checkNotNullParameter(loginPhoneNumberField, "<this>");
        List<LoginNumberInputField.Analytic> listM84264a = loginPhoneNumberField.getPhoneNumber().getLoginNumberInputField().m84264a();
        if (listM84264a != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM84264a) {
                LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = ((LoginNumberInputField.Analytic) obj).getLoginAnalyticsInteractionEvent();
                if (Intrinsics.m123810e(loginAnalyticsInteractionEvent != null ? loginAnalyticsInteractionEvent.getEventName() : null, "form_field.inputted")) {
                    arrayList.add(obj);
                }
            }
            LoginNumberInputField.Analytic analytic = (LoginNumberInputField.Analytic) CollectionsKt.m123365x0(arrayList, 0);
            if (analytic != null) {
                return analytic.getLoginAnalyticsInteractionEvent();
            }
        }
        return null;
    }

    /* renamed from: c */
    public static final IdentitySendCodeAction.Analytic m86708c(@NotNull IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse) {
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Action action;
        IdentitySendCodeAction identitySendCodeAction;
        List<IdentitySendCodeAction.Analytic> listM84331b;
        Intrinsics.checkNotNullParameter(identityAddPhoneFormSuccessResponse, "<this>");
        IdentityAddPhoneFormSuccessResponse.SendCodeButton sendCodeButton = identityAddPhoneFormSuccessResponse.getSendCodeButton();
        if (sendCodeButton == null || (loginPrimaryButton = sendCodeButton.getLoginPrimaryButton()) == null || (action = loginPrimaryButton.getAction()) == null || (identitySendCodeAction = action.getIdentitySendCodeAction()) == null || (listM84331b = identitySendCodeAction.m84331b()) == null) {
            return null;
        }
        return (IdentitySendCodeAction.Analytic) CollectionsKt.m123365x0(listM84331b, 0);
    }

    /* renamed from: d */
    public static final LoginAnalyticsInteractionEvent m86709d(@NotNull IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse) {
        LoginTertiaryButton loginTertiaryButton;
        LoginTertiaryButton.Action action;
        IdentitySkipNowAction identitySkipNowAction;
        List<IdentitySkipNowAction.Analytic> listM83663a;
        IdentitySkipNowAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(identityAddPhoneFormSuccessResponse, "<this>");
        IdentityAddPhoneFormSuccessResponse.SkipNowButton skipNowButton = identityAddPhoneFormSuccessResponse.getSkipNowButton();
        if (skipNowButton == null || (loginTertiaryButton = skipNowButton.getLoginTertiaryButton()) == null || (action = loginTertiaryButton.getAction()) == null || (identitySkipNowAction = action.getIdentitySkipNowAction()) == null || (listM83663a = identitySkipNowAction.m83663a()) == null || (analytic = (IdentitySkipNowAction.Analytic) CollectionsKt.m123365x0(listM83663a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }
}
