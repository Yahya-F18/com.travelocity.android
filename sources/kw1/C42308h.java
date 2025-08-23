package kw1;

import a03.C0083j;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18516a;
import com.p063eg.shareduicomponents.customerprofile.forms.sections.InternalValidationException;
import iw1.AbstractC35684h;
import iw1.C35686j;
import iw1.ContactInfoProfileFormValue;
import iw1.InterfaceC35679c;
import iw1.InterfaceC35680d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiPrimaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88693r1;
import kotlin.C88699t1;
import kotlin.C88701u0;
import kotlin.C88709y0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kw1.C42308h;
import lw1.AbstractC45496f0;
import lw1.AbstractC45507q;
import ma.AbstractC46506w0;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.UniversalProfileAddressInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContactInformationRequestInput;
import md0.UniversalProfileContextInput;
import md0.UniversalProfileEmergencyContactInput;
import md0.UniversalProfilePhoneInput;
import md0.pw4;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileEditContactInformationMutation;
import p658v0.C76975c;
import p662v4.C77246a;
import rz2.C66892f0;
import sb3.AbstractC68185j;
import tm.UniversalProfileContactInformationSaveAction;
import tm.UniversalProfileContactInformationSaveButton;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileHeading;
import tm.UniversalProfileInformationContactForm;
import tm.UniversalProfileSuccessResponse;
import tz2.InterfaceC74590v;

/* compiled from: UniversalProfileContactInfoForm.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00062²\u0006\u000e\u0010.\u001a\u00020-8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020-8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u0004\u0018\u0001008\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkw1/h;", "Liw1/h;", "Liw1/b;", "Lrm/f$b;", "Ltm/z8;", "form", "Lmd0/qu4;", "universalProfileContext", "Lkw1/b;", "sectionFactory", "La03/j;", "sharedUIMutationsViewModel", "Liw1/d;", "formActionHandler", "Ltz2/v;", "tracking", "<init>", "(Ltm/z8;Lmd0/qu4;Lkw1/b;La03/j;Liw1/d;Ltz2/v;)V", "N", "()Liw1/b;", "", "x", "(Landroidx/compose/runtime/a;I)V", "value", "Lmd0/u40;", "context", "Lma/q0;", "M", "(Liw1/b;Lmd0/u40;)Lma/q0;", "i", "Ltm/z8;", "j", "Lmd0/qu4;", "getUniversalProfileContext", "()Lmd0/qu4;", "k", "Lkw1/b;", "l", "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "m", "Liw1/d;", "n", "Ltz2/v;", "", "isLoading", "unhandable", "", TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kw1.h */
/* loaded from: classes18.dex */
public final class C42308h extends AbstractC35684h<ContactInfoProfileFormValue, UniversalProfileEditContactInformationMutation.Data> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileInformationContactForm form;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C42302b sectionFactory;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35680d formActionHandler;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* compiled from: UniversalProfileContactInfoForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kw1.h$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f167816e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f167817f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f167818g;

        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, ContextInput contextInput, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f167816e = interfaceC53449i1;
            this.f167817f = contextInput;
            this.f167818g = interfaceC53449i12;
        }

        /* renamed from: h */
        public static final Unit m133277h(UniversalProfileContactInformationSaveButton universalProfileContactInformationSaveButton, C42308h c42308h, ContextInput contextInput, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            C42317q.m133296r(universalProfileContactInformationSaveButton, c42308h.tracking);
            C42308h.m133260F(c42308h, contextInput, interfaceC53449i1, interfaceC53449i12);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m133278g(InterfaceC2039q UniversalProfileFormContainer, InterfaceC3048a interfaceC3048a, int i14) {
            UniversalProfileContactInformationSaveButton.Button button;
            Intrinsics.checkNotNullParameter(UniversalProfileFormContainer, "$this$UniversalProfileFormContainer");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1253696081, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.UniversalProfileContactInfoForm.Content.<anonymous>.<anonymous> (UniversalProfileContactInfoForm.kt:183)");
            }
            interfaceC3048a.mo12271u(-626758268);
            Iterator<AbstractC45507q<? extends AbstractC45496f0>> it = C42308h.this.m106742h().iterator();
            while (it.hasNext()) {
                it.next().mo143318b(!C42308h.m133256B(this.f167816e), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            UniversalProfileInformationContactForm.SaveButton saveButton = C42308h.this.form.getSaveButton();
            UiPrimaryButton uiPrimaryButton = null;
            final UniversalProfileContactInformationSaveButton universalProfileContactInformationSaveButton = saveButton != null ? saveButton.getUniversalProfileContactInformationSaveButton() : null;
            if (universalProfileContactInformationSaveButton != null && (button = universalProfileContactInformationSaveButton.getButton()) != null) {
                uiPrimaryButton = button.getUiPrimaryButton();
            }
            if (uiPrimaryButton != null) {
                final C42308h c42308h = C42308h.this;
                final ContextInput contextInput = this.f167817f;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f167816e;
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f167818g;
                boolean z14 = !C42308h.m133256B(interfaceC53449i1);
                interfaceC3048a.mo12271u(-1343546175);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(universalProfileContactInformationSaveButton) | interfaceC3048a.mo12203Q(c42308h) | interfaceC3048a.mo12203Q(contextInput);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kw1.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C42308h.a.m133277h(universalProfileContactInformationSaveButton, c42308h, contextInput, interfaceC53449i1, interfaceC53449i12);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C88709y0.m278669d(uiPrimaryButton, (Function0) objMo12199O, z14, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m133278g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C42308h(@NotNull UniversalProfileInformationContactForm form, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull C42302b sectionFactory, @NotNull C0083j sharedUIMutationsViewModel, @NotNull InterfaceC35680d formActionHandler, @NotNull InterfaceC74590v tracking) {
        UniversalProfileContactInformationSaveButton universalProfileContactInformationSaveButton;
        UniversalProfileContactInformationSaveButton.Action action;
        UniversalProfileContactInformationSaveAction universalProfileContactInformationSaveAction;
        List<UniversalProfileContactInformationSaveAction.AccountTakeOverWidget> listM231430a;
        UniversalProfileContactInformationSaveAction.AccountTakeOverWidget accountTakeOverWidget;
        Intrinsics.checkNotNullParameter(form, "form");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(sectionFactory, "sectionFactory");
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        Intrinsics.checkNotNullParameter(formActionHandler, "formActionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        List<UniversalProfileInformationContactForm.Content> listM232183c = form.m232183c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM232183c.iterator();
        while (it.hasNext()) {
            AbstractC45507q<? extends AbstractC45496f0> abstractC45507qM133254a = sectionFactory.m133254a(((UniversalProfileInformationContactForm.Content) it.next()).getUniversalProfileContactInformationFormContent());
            if (abstractC45507qM133254a != null) {
                arrayList.add(abstractC45507qM133254a);
            }
        }
        super(universalProfileContext, sharedUIMutationsViewModel, arrayList);
        this.form = form;
        this.universalProfileContext = universalProfileContext;
        this.sectionFactory = sectionFactory;
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.formActionHandler = formActionHandler;
        this.tracking = tracking;
        UniversalProfileInformationContactForm.SaveButton saveButton = form.getSaveButton();
        m106739e((saveButton == null || (universalProfileContactInformationSaveButton = saveButton.getUniversalProfileContactInformationSaveButton()) == null || (action = universalProfileContactInformationSaveButton.getAction()) == null || (universalProfileContactInformationSaveAction = action.getUniversalProfileContactInformationSaveAction()) == null || (listM231430a = universalProfileContactInformationSaveAction.m231430a()) == null || (accountTakeOverWidget = (UniversalProfileContactInformationSaveAction.AccountTakeOverWidget) CollectionsKt.firstOrNull(listM231430a)) == null) ? null : accountTakeOverWidget.getUniversalProfileAccountTakeOverWidget());
    }

    /* renamed from: A */
    public static final Unit m133255A(C42308h c42308h) {
        c42308h.formActionHandler.handle(InterfaceC35679c.a.f136622a);
        C42317q.m133297s(c42308h.form, c42308h.tracking);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public static final boolean m133256B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    private static final void m133257C(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    private static final boolean m133258D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    private static final void m133259E(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F */
    public static final void m133260F(final C42308h c42308h, ContextInput contextInput, final InterfaceC53449i1<Boolean> interfaceC53449i1, final InterfaceC53449i1<Boolean> interfaceC53449i12) {
        m133257C(interfaceC53449i1, true);
        c42308h.m106740f().setValue("");
        c42308h.m106748p(contextInput, new Function1() { // from class: kw1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C42308h.m133261G(this.f167800d, interfaceC53449i1, (UniversalProfileEditContactInformationMutation.Data) obj);
            }
        }, new Function3() { // from class: kw1.f
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C42308h.m133262H(interfaceC53449i1, interfaceC53449i12, (UniversalProfileEditContactInformationMutation.Data) obj, (List) obj2, (Throwable) obj3);
            }
        });
    }

    /* renamed from: G */
    public static final Unit m133261G(C42308h c42308h, InterfaceC53449i1 interfaceC53449i1, UniversalProfileEditContactInformationMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        m133257C(interfaceC53449i1, false);
        if (data.getEditUniversalProfile().getEditContactInformation().getUniversalProfileSuccessResponse() != null) {
            UniversalProfileSuccessResponse universalProfileSuccessResponse = data.getEditUniversalProfile().getEditContactInformation().getUniversalProfileSuccessResponse();
            C88643b.m278533i(universalProfileSuccessResponse, c42308h.tracking);
            c42308h.m106747n(universalProfileSuccessResponse, c42308h.formActionHandler);
        } else if (data.getEditUniversalProfile().getEditContactInformation().getUniversalProfileErrorResponse() != null) {
            UniversalProfileErrorResponse universalProfileErrorResponse = data.getEditUniversalProfile().getEditContactInformation().getUniversalProfileErrorResponse();
            C88643b.m278532h(universalProfileErrorResponse, c42308h.tracking);
            c42308h.m106746m(universalProfileErrorResponse);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m133262H(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, UniversalProfileEditContactInformationMutation.Data data, List list, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        m133257C(interfaceC53449i1, false);
        if (!(throwable instanceof InternalValidationException)) {
            m133259E(interfaceC53449i12, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m133271y(C42308h c42308h, ContextInput contextInput, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m133260F(c42308h, contextInput, interfaceC53449i1, interfaceC53449i12);
        m133259E(interfaceC53449i12, false);
        return Unit.f159932a;
    }

    /* renamed from: z */
    private static final String m133272z(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    @Override // iw1.AbstractC35684h
    @NotNull
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public InterfaceC46494q0<UniversalProfileEditContactInformationMutation.Data> mo106738d(@NotNull ContactInfoProfileFormValue value, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        UniversalProfileContextInput universalProfileContextInputM106743i = m106743i(pw4.f198012p);
        AbstractC46506w0<UniversalProfileClientInfoInput> abstractC46506w0M106741g = m106741g();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new UniversalProfileEditContactInformationMutation(context, new UniversalProfileContactInformationRequestInput(new UniversalProfileAddressInput(companion.m146519c(value.getAddress().getAddressLine1()), companion.m146519c(value.getAddress().getAddressLine2()), companion.m146519c(value.getAddress().getCity()), companion.m146519c(value.getAddress().getCountryCode()), companion.m146519c(value.getAddress().getStateCode()), companion.m146519c(value.getAddress().getZipCode())), new UniversalProfileEmergencyContactInput(companion.m146519c(value.getEmergencyContact().getContactName()), new UniversalProfilePhoneInput(companion.m146519c(value.getEmergencyContact().getPhone().getCountryCode()), companion.m146519c(value.getEmergencyContact().getPhone().getNumber()), companion.m146519c(value.getEmergencyContact().getPhone().getSmsInfo()))), new UniversalProfilePhoneInput(companion.m146519c(value.getMobileNumber().getCountryCode()), companion.m146519c(C88699t1.m278657a(value.getMobileNumber().getNumber())), companion.m146519c(value.getMobileNumber().getSmsInfo()))), universalProfileContextInputM106743i, abstractC46506w0M106741g);
    }

    @Override // iw1.AbstractC35684h
    @NotNull
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public ContactInfoProfileFormValue mo106744j() {
        List<AbstractC45507q<? extends AbstractC45496f0>> listM106742h = m106742h();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM106742h, 10));
        Iterator<T> it = listM106742h.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC45507q) it.next()).mo143319i());
        }
        return C35686j.m106752b(arrayList);
    }

    /* renamed from: x */
    public void m133275x(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-937737243);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-937737243, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.UniversalProfileContactInfoForm.Content (UniversalProfileContactInfoForm.kt:120)");
        }
        final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-1589213609);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1589211017);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        Modifier.Companion companion2 = Modifier.INSTANCE;
        Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(companion2, 0.0f, 1, null), C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), null, 2, null);
        InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
        InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
        if (interfaceC3048a.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a.mo12250n();
        if (interfaceC3048a.getInserting()) {
            interfaceC3048a.mo12213V(function0M14357a);
        } else {
            interfaceC3048a.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
        C2024l c2024l = C2024l.f10204a;
        if (m133258D(interfaceC53449i12)) {
            interfaceC3048a.mo12271u(-30165785);
            InterfaceC74590v interfaceC74590v = this.tracking;
            interfaceC3048a.mo12271u(968862747);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(contextInputM209675E);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: kw1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42308h.m133271y(this.f167795d, contextInputM209675E, interfaceC53449i1, interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C88693r1.m278635g("User Account Profile", interfaceC74590v, (Function0) objMo12199O3, interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-29863318);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(m106740f(), null, null, null, interfaceC3048a, 0, 7);
            String title = this.form.getTitle();
            UniversalProfileHeading universalProfileHeading = this.form.getHeading().getUniversalProfileHeading();
            interfaceC3048a.mo12271u(968875510);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: kw1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42308h.m133255A(this.f167799d);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C88701u0.m278661b(title, universalProfileHeading, (Function0) objMo12199O4, m133272z(interfaceC53426d3M242495c), C76975c.m241308e(-1253696081, true, new a(interfaceC53449i1, contextInputM209675E, interfaceC53449i12), interfaceC3048a, 54), interfaceC3048a, 24576, 0);
            C18422e0.m45865a(C3519q2.m15206a(c2024l.mo7508d(companion2, companion3.m12799b()), "UniversalProfileLoadingSpinner"), AbstractC68185j.b.f272771i, m133256B(interfaceC53449i1), null, interfaceC3048a, AbstractC68185j.b.f272776n << 3, 8);
            interfaceC3048a.mo12262r();
        }
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
