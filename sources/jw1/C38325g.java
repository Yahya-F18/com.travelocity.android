package jw1;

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
import iw1.BasicInfoProfileFormValue;
import iw1.C35686j;
import iw1.InterfaceC35679c;
import iw1.InterfaceC35680d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jw1.C38325g;
import ke.UiPrimaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88693r1;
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
import lw1.AbstractC45496f0;
import lw1.AbstractC45507q;
import ma.AbstractC46506w0;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.UniversalProfileBasicInformationDateOfBirthInput;
import md0.UniversalProfileBasicInformationNameInput;
import md0.UniversalProfileBasicInformationRequestInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.ot4;
import md0.pw4;
import org.jetbrains.annotations.NotNull;
import p580rm.EditBasicInfoMutation;
import p658v0.C76975c;
import p662v4.C77246a;
import rz2.C66892f0;
import sb3.AbstractC68185j;
import tm.UniversalProfileBasicInformationSaveAction;
import tm.UniversalProfileBasicInformationSaveButton;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileHeading;
import tm.UniversalProfileInformationBasicForm;
import tm.UniversalProfileSuccessResponse;
import tz2.InterfaceC74590v;

/* compiled from: UniversalProfileBasicInfoForm.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00062²\u0006\u000e\u0010.\u001a\u00020-8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020-8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u0004\u0018\u0001008\nX\u008a\u0084\u0002"}, m122960d2 = {"Ljw1/g;", "Liw1/h;", "Liw1/a;", "Lrm/a$b;", "Ltm/q8;", "form", "Lmd0/qu4;", "universalProfileContext", "Ljw1/a;", "sectionFactory", "La03/j;", "sharedUIMutationsViewModel", "Liw1/d;", "formActionHandler", "Ltz2/v;", "tracking", "<init>", "(Ltm/q8;Lmd0/qu4;Ljw1/a;La03/j;Liw1/d;Ltz2/v;)V", "N", "()Liw1/a;", "", "x", "(Landroidx/compose/runtime/a;I)V", "value", "Lmd0/u40;", "context", "Lma/q0;", "M", "(Liw1/a;Lmd0/u40;)Lma/q0;", "i", "Ltm/q8;", "j", "Lmd0/qu4;", "getUniversalProfileContext", "()Lmd0/qu4;", "k", "Ljw1/a;", "l", "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "m", "Liw1/d;", "n", "Ltz2/v;", "", "unhandable", "isLoading", "", TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw1.g */
/* loaded from: classes18.dex */
public final class C38325g extends AbstractC35684h<BasicInfoProfileFormValue, EditBasicInfoMutation.Data> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileInformationBasicForm form;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C38319a sectionFactory;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35680d formActionHandler;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* compiled from: UniversalProfileBasicInfoForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jw1.g$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f148068e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f148069f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f148070g;

        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, ContextInput contextInput, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f148068e = interfaceC53449i1;
            this.f148069f = contextInput;
            this.f148070g = interfaceC53449i12;
        }

        /* renamed from: h */
        public static final Unit m114693h(UniversalProfileBasicInformationSaveButton universalProfileBasicInformationSaveButton, C38325g c38325g, ContextInput contextInput, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            C38331m.m114709o(universalProfileBasicInformationSaveButton, c38325g.tracking);
            C38325g.m114676F(c38325g, contextInput, interfaceC53449i1, interfaceC53449i12);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m114694g(InterfaceC2039q UniversalProfileFormContainer, InterfaceC3048a interfaceC3048a, int i14) {
            UniversalProfileBasicInformationSaveButton.Button button;
            Intrinsics.checkNotNullParameter(UniversalProfileFormContainer, "$this$UniversalProfileFormContainer");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1494799101, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.basicInfoForm.UniversalProfileBasicInfoForm.Content.<anonymous>.<anonymous> (UniversalProfileBasicInfoForm.kt:171)");
            }
            interfaceC3048a.mo12271u(728779146);
            Iterator<AbstractC45507q<? extends AbstractC45496f0>> it = C38325g.this.m106742h().iterator();
            while (it.hasNext()) {
                it.next().mo143318b(!C38325g.m114674D(this.f148068e), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            UniversalProfileInformationBasicForm.SaveButton saveButton = C38325g.this.form.getSaveButton();
            UiPrimaryButton uiPrimaryButton = null;
            final UniversalProfileBasicInformationSaveButton universalProfileBasicInformationSaveButton = saveButton != null ? saveButton.getUniversalProfileBasicInformationSaveButton() : null;
            if (universalProfileBasicInformationSaveButton != null && (button = universalProfileBasicInformationSaveButton.getButton()) != null) {
                uiPrimaryButton = button.getUiPrimaryButton();
            }
            if (uiPrimaryButton != null) {
                final C38325g c38325g = C38325g.this;
                final ContextInput contextInput = this.f148069f;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f148068e;
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f148070g;
                boolean z14 = !C38325g.m114674D(interfaceC53449i1);
                interfaceC3048a.mo12271u(279850809);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(universalProfileBasicInformationSaveButton) | interfaceC3048a.mo12203Q(c38325g) | interfaceC3048a.mo12203Q(contextInput);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jw1.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38325g.a.m114693h(universalProfileBasicInformationSaveButton, c38325g, contextInput, interfaceC53449i1, interfaceC53449i12);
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
            m114694g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C38325g(@NotNull UniversalProfileInformationBasicForm form, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull C38319a sectionFactory, @NotNull C0083j sharedUIMutationsViewModel, @NotNull InterfaceC35680d formActionHandler, @NotNull InterfaceC74590v tracking) {
        UniversalProfileBasicInformationSaveButton universalProfileBasicInformationSaveButton;
        UniversalProfileBasicInformationSaveButton.Action action;
        UniversalProfileBasicInformationSaveAction universalProfileBasicInformationSaveAction;
        List<UniversalProfileBasicInformationSaveAction.AccountTakeOverWidget> listM231592a;
        UniversalProfileBasicInformationSaveAction.AccountTakeOverWidget accountTakeOverWidget;
        Intrinsics.checkNotNullParameter(form, "form");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(sectionFactory, "sectionFactory");
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        Intrinsics.checkNotNullParameter(formActionHandler, "formActionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        List<UniversalProfileInformationBasicForm.Content> listM231731c = form.m231731c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM231731c.iterator();
        while (it.hasNext()) {
            AbstractC45507q<? extends AbstractC45496f0> abstractC45507qM114670a = sectionFactory.m114670a(((UniversalProfileInformationBasicForm.Content) it.next()).getUniversalProfileBasicInformationFormContent());
            if (abstractC45507qM114670a != null) {
                arrayList.add(abstractC45507qM114670a);
            }
        }
        super(universalProfileContext, sharedUIMutationsViewModel, arrayList);
        this.form = form;
        this.universalProfileContext = universalProfileContext;
        this.sectionFactory = sectionFactory;
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.formActionHandler = formActionHandler;
        this.tracking = tracking;
        UniversalProfileInformationBasicForm.SaveButton saveButton = form.getSaveButton();
        m106739e((saveButton == null || (universalProfileBasicInformationSaveButton = saveButton.getUniversalProfileBasicInformationSaveButton()) == null || (action = universalProfileBasicInformationSaveButton.getAction()) == null || (universalProfileBasicInformationSaveAction = action.getUniversalProfileBasicInformationSaveAction()) == null || (listM231592a = universalProfileBasicInformationSaveAction.m231592a()) == null || (accountTakeOverWidget = (UniversalProfileBasicInformationSaveAction.AccountTakeOverWidget) CollectionsKt.firstOrNull(listM231592a)) == null) ? null : accountTakeOverWidget.getUniversalProfileAccountTakeOverWidget());
    }

    /* renamed from: A */
    public static final Unit m114671A(C38325g c38325g) {
        c38325g.formActionHandler.handle(InterfaceC35679c.a.f136622a);
        C38331m.m114710p(c38325g.form, c38325g.tracking);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final boolean m114672B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final void m114673C(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    public static final boolean m114674D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final void m114675E(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F */
    public static final void m114676F(final C38325g c38325g, ContextInput contextInput, final InterfaceC53449i1<Boolean> interfaceC53449i1, final InterfaceC53449i1<Boolean> interfaceC53449i12) {
        m114675E(interfaceC53449i1, true);
        c38325g.m106740f().setValue("");
        c38325g.m106748p(contextInput, new Function1() { // from class: jw1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38325g.m114677G(this.f148052d, interfaceC53449i1, (EditBasicInfoMutation.Data) obj);
            }
        }, new Function3() { // from class: jw1.e
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C38325g.m114678H(interfaceC53449i1, interfaceC53449i12, (EditBasicInfoMutation.Data) obj, (List) obj2, (Throwable) obj3);
            }
        });
    }

    /* renamed from: G */
    public static final Unit m114677G(C38325g c38325g, InterfaceC53449i1 interfaceC53449i1, EditBasicInfoMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        m114675E(interfaceC53449i1, false);
        if (data.getEditUniversalProfile().getEditBasicInformation().getUniversalProfileSuccessResponse() != null) {
            UniversalProfileSuccessResponse universalProfileSuccessResponse = data.getEditUniversalProfile().getEditBasicInformation().getUniversalProfileSuccessResponse();
            C88643b.m278533i(universalProfileSuccessResponse, c38325g.tracking);
            c38325g.m106747n(universalProfileSuccessResponse, c38325g.formActionHandler);
        } else if (data.getEditUniversalProfile().getEditBasicInformation().getUniversalProfileErrorResponse() != null) {
            UniversalProfileErrorResponse universalProfileErrorResponse = data.getEditUniversalProfile().getEditBasicInformation().getUniversalProfileErrorResponse();
            C88643b.m278532h(universalProfileErrorResponse, c38325g.tracking);
            c38325g.m106746m(universalProfileErrorResponse);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m114678H(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, EditBasicInfoMutation.Data data, List list, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        m114675E(interfaceC53449i1, false);
        if (!(throwable instanceof InternalValidationException)) {
            m114673C(interfaceC53449i12, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m114687y(C38325g c38325g, ContextInput contextInput, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m114676F(c38325g, contextInput, interfaceC53449i1, interfaceC53449i12);
        m114673C(interfaceC53449i12, false);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final String m114688z(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    @Override // iw1.AbstractC35684h
    @NotNull
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public InterfaceC46494q0<EditBasicInfoMutation.Data> mo106738d(@NotNull BasicInfoProfileFormValue value, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        UniversalProfileContextInput universalProfileContextInputM106743i = m106743i(pw4.f198010n);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(new UniversalProfileClientInfoInput(null, ot4.f197256g, 1, null));
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(value.getAccessibilityNeeds().getAccessibilityNeeds());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(value.getGender().getGender());
        return new EditBasicInfoMutation(context, new UniversalProfileBasicInformationRequestInput(abstractC46506w0M146519c2, companion.m146519c(value.getAboutYou().getAboutYou()), new UniversalProfileBasicInformationDateOfBirthInput(companion.m146519c(value.getDateOfBirth().getDay()), companion.m146519c(value.getDateOfBirth().getMonth()), companion.m146519c(value.getDateOfBirth().getYear())), abstractC46506w0M146519c3, new UniversalProfileBasicInformationNameInput(value.getName().getFirstName(), value.getName().getLastName(), companion.m146519c(value.getName().getMiddleName()))), universalProfileContextInputM106743i, abstractC46506w0M146519c);
    }

    @Override // iw1.AbstractC35684h
    @NotNull
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public BasicInfoProfileFormValue mo106744j() {
        List<AbstractC45507q<? extends AbstractC45496f0>> listM106742h = m106742h();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM106742h, 10));
        Iterator<T> it = listM106742h.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC45507q) it.next()).mo143319i());
        }
        return C35686j.m106751a(arrayList);
    }

    /* renamed from: x */
    public void m114691x(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-478389837);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-478389837, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.basicInfoForm.UniversalProfileBasicInfoForm.Content (UniversalProfileBasicInfoForm.kt:111)");
        }
        final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(650181907);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(650184467);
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
        if (m114672B(interfaceC53449i1)) {
            interfaceC3048a.mo12271u(1148570094);
            InterfaceC74590v interfaceC74590v = this.tracking;
            interfaceC3048a.mo12271u(-101494249);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(contextInputM209675E);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: jw1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C38325g.m114687y(this.f148047d, contextInputM209675E, interfaceC53449i12, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C88693r1.m278635g("User Account", interfaceC74590v, (Function0) objMo12199O3, interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1148808174);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(m106740f(), null, null, null, interfaceC3048a, 0, 7);
            String title = this.form.getTitle();
            UniversalProfileHeading universalProfileHeading = this.form.getHeading().getUniversalProfileHeading();
            interfaceC3048a.mo12271u(-101481486);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: jw1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C38325g.m114671A(this.f148051d);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C88701u0.m278661b(title, universalProfileHeading, (Function0) objMo12199O4, m114688z(interfaceC53426d3M242495c), C76975c.m241308e(1494799101, true, new a(interfaceC53449i12, contextInputM209675E, interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, 24576, 0);
            C18422e0.m45865a(C3519q2.m15206a(c2024l.mo7508d(companion2, companion3.m12799b()), "UniversalProfileLoadingSpinner"), AbstractC68185j.b.f272771i, m114674D(interfaceC53449i12), null, interfaceC3048a, AbstractC68185j.b.f272776n << 3, 8);
            interfaceC3048a.mo12262r();
        }
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
