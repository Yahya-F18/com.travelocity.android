package w82;

import aw3.InterfaceC5625s0;
import b82.C6181a0;
import b82.C6192g;
import b82.C6201k0;
import b82.C6203l0;
import b82.C6216s;
import b82.C6225w0;
import b82.CheckboxState;
import b82.InputState;
import b82.InterfaceC6190f;
import b82.InterfaceC6199j0;
import b82.InterfaceC6214r;
import b82.InterfaceC6223v0;
import b82.InterfaceC6230z;
import bw.IdentityUserDetailsFormQuery;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityUserDetailsFormSuccessResponse;
import p191dw.IdentityUserDetailsNameField;
import p191dw.IdentityUserDetailsSubmitAction;
import p191dw.IdentityUserDetailsSubmitButton;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.IdentityBasicCheckBoxFragment;
import p251fw.IdentityTextInputField;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginUIPrimaryButton;
import p251fw.UserCommunicationConsentSectionResponse;

/* compiled from: UserDetailsWidgetsSource.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0012\u0010\u001f\"\u0004\b \u0010!R$\u0010)\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00107\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00103\u001a\u0004\b+\u00104\"\u0004\b5\u00106R$\u0010=\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00109\u001a\u0004\b\u001d\u0010:\"\u0004\b;\u0010<¨\u0006>"}, m122960d2 = {"Lw82/q;", "", "<init>", "()V", "Lbw/n$b;", "data", "", "m", "(Lbw/n$b;)V", "Ldw/f5;", "identityUserDetailsFormSuccessResponse", "l", "(Ldw/f5;)V", "j", "i", "h", "k", "Lb82/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lb82/z;", "b", "()Lb82/z;", "setFirstNameProvider", "(Lb82/z;)V", "firstNameProvider", "d", "setLastNameProvider", "lastNameProvider", "Lb82/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb82/l0;", "()Lb82/l0;", "setContinueButtonProvider", "(Lb82/l0;)V", "continueButtonProvider", "Lb82/v0;", "Lb82/v0;", PhoneLaunchActivity.TAG, "()Lb82/v0;", "setToolBarProvider", "(Lb82/v0;)V", "toolBarProvider", "Lb82/f;", "e", "Lb82/f;", "g", "()Lb82/f;", "setUserCommunicationConsentSectionProvider", "(Lb82/f;)V", "userCommunicationConsentSectionProvider", "Lb82/j0;", "Lb82/j0;", "()Lb82/j0;", "setPartialErrorProvider", "(Lb82/j0;)V", "partialErrorProvider", "Lb82/r;", "Lb82/r;", "()Lb82/r;", "setGenericErrorProvider", "(Lb82/r;)V", "genericErrorProvider", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w82.q */
/* loaded from: classes19.dex */
public final class C79006q {

    /* renamed from: i */
    public static final int f324242i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC6230z firstNameProvider;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC6230z lastNameProvider;

    /* renamed from: c, reason: from kotlin metadata */
    public C6203l0 continueButtonProvider;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC6223v0 toolBarProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC6190f userCommunicationConsentSectionProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC6199j0 partialErrorProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC6214r genericErrorProvider = new C6216s();

    /* compiled from: UserDetailsWidgetsSource.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"w82/q$b", "Lb82/l0;", "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfw/v7;", "", "Lfw/s0;", "h", "()Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w82.q$b */
    public static final class b extends C6203l0 {

        /* renamed from: e */
        public final /* synthetic */ IdentityUserDetailsSubmitAction f324250e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(IdentityUserDetailsSubmitAction identityUserDetailsSubmitAction, LoginUIPrimaryButton loginUIPrimaryButton) {
            super(CarsTestingTags.CONTINUE_BUTTON, loginUIPrimaryButton);
            this.f324250e = identityUserDetailsSubmitAction;
        }

        @Override // b82.InterfaceC6184c
        /* renamed from: a */
        public LoginAnalyticsInteractionEvent mo27345a() {
            List<IdentityUserDetailsSubmitAction.InteractionAnalytic> listM68910b;
            IdentityUserDetailsSubmitAction.InteractionAnalytic interactionAnalytic;
            IdentityUserDetailsSubmitAction identityUserDetailsSubmitAction = this.f324250e;
            if (identityUserDetailsSubmitAction == null || (listM68910b = identityUserDetailsSubmitAction.m68910b()) == null || (interactionAnalytic = (IdentityUserDetailsSubmitAction.InteractionAnalytic) CollectionsKt.m123361v0(listM68910b)) == null) {
                return null;
            }
            return interactionAnalytic.getLoginAnalyticsInteractionEvent();
        }

        @Override // b82.C6203l0, b82.InterfaceC6184c
        /* renamed from: h */
        public List<IdentityAccountTakeOverWidgetAction> mo27351h() {
            List<IdentityUserDetailsSubmitAction.AccountTakeOverWidget> listM68909a;
            IdentityUserDetailsSubmitAction identityUserDetailsSubmitAction = this.f324250e;
            if (identityUserDetailsSubmitAction == null || (listM68909a = identityUserDetailsSubmitAction.m68909a()) == null) {
                return null;
            }
            List<IdentityUserDetailsSubmitAction.AccountTakeOverWidget> list = listM68909a;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((IdentityUserDetailsSubmitAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction());
            }
            return arrayList;
        }
    }

    /* renamed from: a, reason: from getter */
    public final C6203l0 getContinueButtonProvider() {
        return this.continueButtonProvider;
    }

    /* renamed from: b, reason: from getter */
    public final InterfaceC6230z getFirstNameProvider() {
        return this.firstNameProvider;
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC6214r getGenericErrorProvider() {
        return this.genericErrorProvider;
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC6230z getLastNameProvider() {
        return this.lastNameProvider;
    }

    /* renamed from: e, reason: from getter */
    public final InterfaceC6199j0 getPartialErrorProvider() {
        return this.partialErrorProvider;
    }

    /* renamed from: f, reason: from getter */
    public final InterfaceC6223v0 getToolBarProvider() {
        return this.toolBarProvider;
    }

    /* renamed from: g, reason: from getter */
    public final InterfaceC6190f getUserCommunicationConsentSectionProvider() {
        return this.userCommunicationConsentSectionProvider;
    }

    /* renamed from: h */
    public final void m247996h(IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse) {
        IdentityUserDetailsFormSuccessResponse.ContinueButton continueButton;
        IdentityUserDetailsSubmitButton identityUserDetailsSubmitButton;
        if (identityUserDetailsFormSuccessResponse == null || (continueButton = identityUserDetailsFormSuccessResponse.getContinueButton()) == null || (identityUserDetailsSubmitButton = continueButton.getIdentityUserDetailsSubmitButton()) == null) {
            return;
        }
        IdentityUserDetailsSubmitButton.SubmitAction submitAction = identityUserDetailsSubmitButton.getSubmitAction();
        IdentityUserDetailsSubmitAction identityUserDetailsSubmitAction = submitAction != null ? submitAction.getIdentityUserDetailsSubmitAction() : null;
        IdentityUserDetailsSubmitButton.Button button = identityUserDetailsSubmitButton.getButton();
        if (button != null) {
            this.continueButtonProvider = new b(identityUserDetailsSubmitAction, button.getLoginUIPrimaryButton());
        }
    }

    /* renamed from: i */
    public final void m247997i(IdentityUserDetailsFormQuery.Data data) {
        UserCommunicationConsentSectionResponse userCommunicationConsentSectionResponse;
        UserCommunicationConsentSectionResponse.MarketingConsent marketingConsent;
        IdentityBasicCheckBoxFragment identityBasicCheckBoxFragment;
        InterfaceC5625s0<CheckboxState> interfaceC5625s0Mo27365e;
        InterfaceC6190f interfaceC6190f = this.userCommunicationConsentSectionProvider;
        C6192g c6192g = null;
        CheckboxState value = (interfaceC6190f == null || (interfaceC5625s0Mo27365e = interfaceC6190f.mo27365e()) == null) ? null : interfaceC5625s0Mo27365e.getValue();
        IdentityUserDetailsFormQuery.UserCommunicationConsentSection userCommunicationConsentSection = data.getUserCommunicationConsentSection();
        if (userCommunicationConsentSection != null && (userCommunicationConsentSectionResponse = userCommunicationConsentSection.getUserCommunicationConsentSectionResponse()) != null && (marketingConsent = userCommunicationConsentSectionResponse.getMarketingConsent()) != null && (identityBasicCheckBoxFragment = marketingConsent.getIdentityBasicCheckBoxFragment()) != null) {
            c6192g = new C6192g("UserCommunicationConsent", identityBasicCheckBoxFragment);
        }
        this.userCommunicationConsentSectionProvider = c6192g;
        if (value == null || c6192g == null) {
            return;
        }
        c6192g.mo27364c(CheckboxState.m27371b(value, null, null, null, true, 0, 23, null));
    }

    /* renamed from: j */
    public final void m247998j(IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse) {
        InterfaceC6230z interfaceC6230z;
        InterfaceC6230z interfaceC6230z2;
        IdentityUserDetailsFormSuccessResponse.NameField nameField;
        IdentityUserDetailsNameField identityUserDetailsNameField;
        IdentityUserDetailsNameField.LastName lastName;
        IdentityTextInputField identityTextInputField;
        IdentityUserDetailsFormSuccessResponse.NameField nameField2;
        IdentityUserDetailsNameField identityUserDetailsNameField2;
        IdentityUserDetailsNameField.FirstName firstName;
        IdentityTextInputField identityTextInputField2;
        InterfaceC5625s0<InputState> interfaceC5625s0Mo27333a;
        InterfaceC5625s0<InputState> interfaceC5625s0Mo27333a2;
        InterfaceC6230z interfaceC6230z3 = this.firstNameProvider;
        InputState value = null;
        InputState value2 = (interfaceC6230z3 == null || (interfaceC5625s0Mo27333a2 = interfaceC6230z3.mo27333a()) == null) ? null : interfaceC5625s0Mo27333a2.getValue();
        InterfaceC6230z interfaceC6230z4 = this.lastNameProvider;
        if (interfaceC6230z4 != null && (interfaceC5625s0Mo27333a = interfaceC6230z4.mo27333a()) != null) {
            value = interfaceC5625s0Mo27333a.getValue();
        }
        if (identityUserDetailsFormSuccessResponse != null && (nameField2 = identityUserDetailsFormSuccessResponse.getNameField()) != null && (identityUserDetailsNameField2 = nameField2.getIdentityUserDetailsNameField()) != null && (firstName = identityUserDetailsNameField2.getFirstName()) != null && (identityTextInputField2 = firstName.getIdentityTextInputField()) != null) {
            this.firstNameProvider = new C6181a0("FirstName", identityTextInputField2, null, 4, null);
        }
        if (identityUserDetailsFormSuccessResponse != null && (nameField = identityUserDetailsFormSuccessResponse.getNameField()) != null && (identityUserDetailsNameField = nameField.getIdentityUserDetailsNameField()) != null && (lastName = identityUserDetailsNameField.getLastName()) != null && (identityTextInputField = lastName.getIdentityTextInputField()) != null) {
            this.lastNameProvider = new C6181a0("LastName", identityTextInputField, null, 4, null);
        }
        if (value2 != null && (interfaceC6230z2 = this.firstNameProvider) != null) {
            interfaceC6230z2.mo27336d(InputState.m27444b(value2, null, Boolean.TRUE, null, null, 13, null));
        }
        if (value == null || (interfaceC6230z = this.lastNameProvider) == null) {
            return;
        }
        interfaceC6230z.mo27336d(InputState.m27444b(value, null, Boolean.TRUE, null, null, 13, null));
    }

    /* renamed from: k */
    public final void m247999k() {
        this.partialErrorProvider = new C6201k0();
    }

    /* renamed from: l */
    public final void m248000l(IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse) {
        IdentityUserDetailsFormSuccessResponse.Toolbar toolbar;
        IdentityToolbar identityToolbar;
        this.toolBarProvider = (identityUserDetailsFormSuccessResponse == null || (toolbar = identityUserDetailsFormSuccessResponse.getToolbar()) == null || (identityToolbar = toolbar.getIdentityToolbar()) == null) ? null : new C6225w0(identityToolbar);
    }

    /* renamed from: m */
    public final void m248001m(@NotNull IdentityUserDetailsFormQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse = data.getIdentityUserDetailsForm().getIdentityUserDetailsFormSuccessResponse();
        m247998j(identityUserDetailsFormSuccessResponse);
        m247996h(identityUserDetailsFormSuccessResponse);
        m248000l(identityUserDetailsFormSuccessResponse);
        m247997i(data);
        m247999k();
    }
}
