package z72;

import a82.InterfaceC0339a;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6422c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.tokens.C18516a;
import java.util.Arrays;
import java.util.List;
import kotlin.C20488n0;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityCancelAction;
import p251fw.IdentityDeleteAction;
import p251fw.IdentityDeleteDialog;
import p251fw.LoginUIPrimaryButton;
import p251fw.LoginUITertiaryButton;
import p658v0.C76975c;
import p662v4.C77246a;
import xa3.C81911b;

/* compiled from: DeletePhoneNumberDialog.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001aQ\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00070\u00022\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016²\u0006\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002"}, m122960d2 = {"La82/a;", "viewModel", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "toast", "", "onSuccessDelete", PhoneLaunchActivity.TAG, "(La82/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lfw/i2;", "dialog", "Lfw/e2;", "onDeleteButtonClicked", "Lfw/n1;", "onCancelButtonClicked", "Lkotlin/Function0;", "onDismissDialog", "g", "(Lfw/i2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "deleteMobileNumberDialog", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z72.f */
/* loaded from: classes19.dex */
public final class C86918f {

    /* compiled from: DeletePhoneNumberDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z72.f$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<IdentityCancelAction, Unit> {
        public a(Object obj) {
            super(1, obj, InterfaceC0339a.class, "onCancelDeletePhoneNumberDialog", "onCancelDeletePhoneNumberDialog(Lcom/bex/graphqlmodels/spinner/login/loginCommonFragment/fragment/IdentityCancelAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IdentityCancelAction identityCancelAction) {
            m272738r(identityCancelAction);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m272738r(IdentityCancelAction identityCancelAction) {
            ((InterfaceC0339a) this.receiver).mo938I(identityCancelAction);
        }
    }

    /* compiled from: DeletePhoneNumberDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z72.f$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(Object obj) {
            super(0, obj, InterfaceC0339a.class, "onDismissDeletePhoneNumberDialog", "onDismissDeletePhoneNumberDialog()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC0339a) this.receiver).mo936B();
        }
    }

    /* compiled from: DeletePhoneNumberDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z72.f$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityDeleteDialog f358889d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSDialogButtonAttributes> f358890e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f358891f;

        public c(IdentityDeleteDialog identityDeleteDialog, List<EGDSDialogButtonAttributes> list, Function0<Unit> function0) {
            this.f358889d = identityDeleteDialog;
            this.f358890e = list;
            this.f358891f = function0;
        }

        /* renamed from: a */
        public final void m272739a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-143052953, i14, -1, "com.eg.shareduicomponents.identity.mobilenumberverification.DeletePhoneNumberDialog.<anonymous> (DeletePhoneNumberDialog.kt:81)");
            }
            String heading = this.f358889d.getHeading();
            String str = heading == null ? "" : heading;
            String description = this.f358889d.getDescription();
            String str2 = description == null ? "" : description;
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) this.f358890e.toArray(new EGDSDialogButtonAttributes[0]);
            C18450q.m46267d(str, str2, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), this.f358891f, interfaceC3048a, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272739a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m272730f(@NotNull final InterfaceC0339a viewModel, @NotNull final Function1<? super String, Unit> onSuccessDelete, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onSuccessDelete, "onSuccessDelete");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1290347609);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSuccessDelete) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1290347609, i16, -1, "com.eg.shareduicomponents.identity.mobilenumberverification.DeletePhoneNumberDialog (DeletePhoneNumberDialog.kt:24)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.mo940T1(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(-405778539);
            boolean z14 = true;
            if (viewModel.mo939O0().getValue().booleanValue()) {
                C20488n0.m59765b(C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            IdentityDeleteDialog identityDeleteDialogM272732h = m272732h(interfaceC53426d3M242495c);
            if (identityDeleteDialogM272732h != null) {
                interfaceC3048aMo12172C.mo12271u(452763874);
                int i17 = i16 & 14;
                boolean z15 = (i17 == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel))) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: z72.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86918f.m272735k(viewModel, onSuccessDelete, (IdentityDeleteAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(452770309);
                boolean z16 = i17 == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel));
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new a(viewModel);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Function1 function12 = (Function1) ((KFunction) objMo12199O2);
                interfaceC3048aMo12172C.mo12271u(452772678);
                if (i17 != 4 && ((i16 & 8) == 0 || !interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                    z14 = false;
                }
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new b(viewModel);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                m272731g(identityDeleteDialogM272732h, function1, function12, (Function0) ((KFunction) objMo12199O3), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z72.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86918f.m272736l(viewModel, onSuccessDelete, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final void m272731g(final IdentityDeleteDialog identityDeleteDialog, final Function1<? super IdentityDeleteAction, Unit> function1, final Function1<? super IdentityCancelAction, Unit> function12, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes;
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes2;
        IdentityDeleteDialog.Button1 button;
        LoginUIPrimaryButton loginUIPrimaryButton;
        IdentityDeleteDialog.Button button2;
        LoginUITertiaryButton loginUITertiaryButton;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-747616993);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityDeleteDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-747616993, i15, -1, "com.eg.shareduicomponents.identity.mobilenumberverification.DeletePhoneNumberDialog (DeletePhoneNumberDialog.kt:56)");
            }
            IdentityDeleteDialog.CancelButton cancelButton = identityDeleteDialog.getCancelButton();
            String primary = (cancelButton == null || (button2 = cancelButton.getButton()) == null || (loginUITertiaryButton = button2.getLoginUITertiaryButton()) == null) ? null : loginUITertiaryButton.getPrimary();
            interfaceC3048aMo12172C.mo12271u(-405745707);
            if (primary == null) {
                eGDSDialogButtonAttributes = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(452790665);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(identityDeleteDialog);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: z72.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C86918f.m272737m(function12, identityDeleteDialog);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary, false, (Function0) objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            IdentityDeleteDialog.DeleteButton deleteButton = identityDeleteDialog.getDeleteButton();
            String primary2 = (deleteButton == null || (button = deleteButton.getButton()) == null || (loginUIPrimaryButton = button.getLoginUIPrimaryButton()) == null) ? null : loginUIPrimaryButton.getPrimary();
            interfaceC3048aMo12172C.mo12271u(-405734476);
            if (primary2 == null) {
                eGDSDialogButtonAttributes2 = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(452801865);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(identityDeleteDialog) | ((i15 & 112) == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: z72.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C86918f.m272733i(function1, identityDeleteDialog);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                eGDSDialogButtonAttributes2 = new EGDSDialogButtonAttributes(primary2, true, (Function0) objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C81911b.m259384a(AbstractC6422c.c.f33429a, C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C76975c.m241308e(-143052953, true, new c(identityDeleteDialog, C41063f.m123532s(eGDSDialogButtonAttributes, eGDSDialogButtonAttributes2), function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.c.f33430b | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z72.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86918f.m272734j(identityDeleteDialog, function1, function12, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final IdentityDeleteDialog m272732h(InterfaceC53426d3<IdentityDeleteDialog> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final Unit m272733i(Function1 function1, IdentityDeleteDialog identityDeleteDialog) {
        function1.invoke(identityDeleteDialog.getDeleteButton().getAction().getIdentityDeleteAction());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m272734j(IdentityDeleteDialog identityDeleteDialog, Function1 function1, Function1 function12, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272731g(identityDeleteDialog, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m272735k(InterfaceC0339a interfaceC0339a, Function1 function1, IdentityDeleteAction identityDeleteAction) {
        interfaceC0339a.mo937D1(identityDeleteAction, function1);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m272736l(InterfaceC0339a interfaceC0339a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272730f(interfaceC0339a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m272737m(Function1 function1, IdentityDeleteDialog identityDeleteDialog) {
        function1.invoke(identityDeleteDialog.getCancelButton().getAction().getIdentityCancelAction());
        return Unit.f159932a;
    }
}
