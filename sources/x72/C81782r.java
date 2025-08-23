package x72;

import b82.C6188e;
import b82.C6203l0;
import b82.C6221u0;
import b82.C6224w;
import b82.InterfaceC6184c;
import b82.InterfaceC6219t0;
import b82.InterfaceC6226x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import p191dw.InitialAuthFormSuccessResponse;
import p251fw.IdentityAuthenticateAction;
import p251fw.IdentityAuthenticateButton;
import p251fw.IdentityLegalConsentPopup;
import p251fw.IdentityNestedCheckBox;
import p251fw.IdentitySpannableTextField;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginUIPrimaryButton;

/* compiled from: InitialAuthLegalPopupSource.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\nB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0005R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0011\u0010\u000fR$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R$\u0010'\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010#\u001a\u0004\b\u0014\u0010$\"\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lx72/r;", "", "Ldw/k7$e;", "legalPopupData", "<init>", "(Ldw/k7$e;)V", "data", "", PhoneLaunchActivity.TAG, "Lb82/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lb82/c;", "b", "()Lb82/c;", "setLegalPopupContinueButtonProvider", "(Lb82/c;)V", "legalPopupContinueButtonProvider", "setLegalPopupCancelButtonProvider", "legalPopupCancelButtonProvider", "Lb82/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb82/t0;", "e", "()Lb82/t0;", "setTermsConditionSpannableTextProvider", "(Lb82/t0;)V", "termsConditionSpannableTextProvider", "", "Lb82/x;", "d", "Ljava/util/List;", "()Ljava/util/List;", "setSubCheckBoxListProvider", "(Ljava/util/List;)V", "subCheckBoxListProvider", "Lb82/x;", "()Lb82/x;", "setRootCheckBoxProvider", "(Lb82/x;)V", "rootCheckBoxProvider", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x72.r */
/* loaded from: classes19.dex */
public final class C81782r {

    /* renamed from: g */
    public static final int f338192g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC6184c legalPopupContinueButtonProvider;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC6184c legalPopupCancelButtonProvider;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC6219t0 termsConditionSpannableTextProvider;

    /* renamed from: d, reason: from kotlin metadata */
    public List<InterfaceC6226x> subCheckBoxListProvider = new ArrayList();

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC6226x rootCheckBoxProvider;

    /* compiled from: InitialAuthLegalPopupSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"x72/r$b", "Lb82/l0;", "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfw/v7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x72.r$b */
    public static final class b extends C6203l0 {

        /* renamed from: e */
        public final /* synthetic */ IdentityAuthenticateButton f338198e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(IdentityAuthenticateButton identityAuthenticateButton, LoginUIPrimaryButton loginUIPrimaryButton) {
            super("LEGAL_POPUP_ACCEPT", loginUIPrimaryButton);
            this.f338198e = identityAuthenticateButton;
        }

        @Override // b82.InterfaceC6184c
        /* renamed from: a */
        public LoginAnalyticsInteractionEvent mo27345a() {
            IdentityAuthenticateAction identityAuthenticateAction;
            List<IdentityAuthenticateAction.InteractionAnalytic> listM84601b;
            IdentityAuthenticateAction.InteractionAnalytic interactionAnalytic;
            IdentityAuthenticateButton.Action action = this.f338198e.getAction();
            if (action == null || (identityAuthenticateAction = action.getIdentityAuthenticateAction()) == null || (listM84601b = identityAuthenticateAction.m84601b()) == null || (interactionAnalytic = (IdentityAuthenticateAction.InteractionAnalytic) CollectionsKt.m123365x0(listM84601b, 0)) == null) {
                return null;
            }
            return interactionAnalytic.getLoginAnalyticsInteractionEvent();
        }
    }

    public C81782r(InitialAuthFormSuccessResponse.LegalConsentPopup legalConsentPopup) {
        m259039f(legalConsentPopup);
    }

    /* renamed from: a, reason: from getter */
    public final InterfaceC6184c getLegalPopupCancelButtonProvider() {
        return this.legalPopupCancelButtonProvider;
    }

    /* renamed from: b, reason: from getter */
    public final InterfaceC6184c getLegalPopupContinueButtonProvider() {
        return this.legalPopupContinueButtonProvider;
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC6226x getRootCheckBoxProvider() {
        return this.rootCheckBoxProvider;
    }

    /* renamed from: d */
    public final List<InterfaceC6226x> m259037d() {
        return this.subCheckBoxListProvider;
    }

    /* renamed from: e, reason: from getter */
    public final InterfaceC6219t0 getTermsConditionSpannableTextProvider() {
        return this.termsConditionSpannableTextProvider;
    }

    /* renamed from: f */
    public final void m259039f(InitialAuthFormSuccessResponse.LegalConsentPopup data) {
        IdentityLegalConsentPopup identityLegalConsentPopup;
        IdentityLegalConsentPopup.TermsAndConditionsText termsAndConditionsText;
        IdentitySpannableTextField identitySpannableTextField;
        IdentityLegalConsentPopup identityLegalConsentPopup2;
        IdentityLegalConsentPopup.CancelButton cancelButton;
        IdentityLegalConsentPopup identityLegalConsentPopup3;
        IdentityLegalConsentPopup.ContinueButton continueButton;
        IdentityAuthenticateButton identityAuthenticateButton;
        IdentityAuthenticateButton.Button button;
        IdentityLegalConsentPopup identityLegalConsentPopup4;
        IdentityLegalConsentPopup.ConsentCheckBox consentCheckBox;
        IdentityNestedCheckBox identityNestedCheckBox;
        List<IdentityNestedCheckBox.SubCheckboxList> listM83960b;
        IdentityLegalConsentPopup identityLegalConsentPopup5;
        IdentityLegalConsentPopup.ConsentCheckBox consentCheckBox2;
        IdentityNestedCheckBox identityNestedCheckBox2;
        IdentityNestedCheckBox.MainCheckBox mainCheckBox;
        if (data != null && (identityLegalConsentPopup5 = data.getIdentityLegalConsentPopup()) != null && (consentCheckBox2 = identityLegalConsentPopup5.getConsentCheckBox()) != null && (identityNestedCheckBox2 = consentCheckBox2.getIdentityNestedCheckBox()) != null && (mainCheckBox = identityNestedCheckBox2.getMainCheckBox()) != null) {
            this.rootCheckBoxProvider = new C6224w("InitialAuthRootCheckBox", mainCheckBox.getIdentityBasicCheckBox(), 0, 4, null);
        }
        if (data != null && (identityLegalConsentPopup4 = data.getIdentityLegalConsentPopup()) != null && (consentCheckBox = identityLegalConsentPopup4.getConsentCheckBox()) != null && (identityNestedCheckBox = consentCheckBox.getIdentityNestedCheckBox()) != null && (listM83960b = identityNestedCheckBox.m83960b()) != null) {
            int i14 = 0;
            for (Object obj : listM83960b) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                C6224w c6224w = new C6224w("InitialAuthSubCheckBox", ((IdentityNestedCheckBox.SubCheckboxList) obj).getIdentityBasicCheckBox(), i14);
                List<InterfaceC6226x> list = this.subCheckBoxListProvider;
                if (list != null) {
                    list.add(c6224w);
                }
                i14 = i15;
            }
        }
        if (data != null && (identityLegalConsentPopup3 = data.getIdentityLegalConsentPopup()) != null && (continueButton = identityLegalConsentPopup3.getContinueButton()) != null && (identityAuthenticateButton = continueButton.getIdentityAuthenticateButton()) != null && (button = identityAuthenticateButton.getButton()) != null) {
            this.legalPopupContinueButtonProvider = new b(identityAuthenticateButton, button.getLoginUIPrimaryButton());
        }
        if (data != null && (identityLegalConsentPopup2 = data.getIdentityLegalConsentPopup()) != null && (cancelButton = identityLegalConsentPopup2.getCancelButton()) != null) {
            this.legalPopupCancelButtonProvider = new C6188e("LEGAL_POPUP_CANCEL", cancelButton.getIdentityCancelButton());
        }
        if (data == null || (identityLegalConsentPopup = data.getIdentityLegalConsentPopup()) == null || (termsAndConditionsText = identityLegalConsentPopup.getTermsAndConditionsText()) == null || (identitySpannableTextField = termsAndConditionsText.getIdentitySpannableTextField()) == null) {
            return;
        }
        this.termsConditionSpannableTextProvider = new C6221u0(identitySpannableTextField, identitySpannableTextField.m83803b());
    }
}
