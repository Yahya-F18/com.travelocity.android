package wo1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import du3.C23268a;
import jm1.C37262p;
import jm1.CheckoutPlatformUpdateData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import p163d.C21020d;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import p735xc.CheckoutDetailsBookButtonQuery;
import rz2.C66903q;
import sb3.AbstractC68185j;
import vj0.InterfaceC77835d;
import wo1.C80104d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import za3.C87005e;

/* compiled from: CheckoutBookingDialog.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013²\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lwo1/g;", "checkoutDialogViewModel", "Lxc/a$d;", "checkoutBookingDialogData", "", "showCheckoutBookingDialog", "", "d", "(Lwo1/g;Lxc/a$d;ZLandroidx/compose/runtime/a;II)V", "Lvj0/d;", "signalProvider", "Lkotlin/Function1;", "", "updateDialogContent", "Lxv3/o0;", "scope", "j", "(Lvj0/d;Lkotlin/jvm/functions/Function1;Lxv3/o0;)V", "dialogContent", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wo1.d */
/* loaded from: classes18.dex */
public final class C80104d {

    /* compiled from: CheckoutBookingDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.checkoutDialog.CheckoutBookingDialogKt$CheckoutBookingDialog$1$1", m123675f = "CheckoutBookingDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wo1.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f330933d;

        /* renamed from: e */
        public final /* synthetic */ C80107g f330934e;

        /* renamed from: f */
        public final /* synthetic */ CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup f330935f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C80107g c80107g, CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f330934e = c80107g;
            this.f330935f = checkoutBookingDialogGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f330934e, this.f330935f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f330933d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f330934e.m252998r3(this.f330935f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutBookingDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.checkoutDialog.CheckoutBookingDialogKt$CheckoutBookingDialog$2$1", m123675f = "CheckoutBookingDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wo1.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f330936d;

        /* renamed from: e */
        public /* synthetic */ Object f330937e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f330938f;

        /* renamed from: g */
        public final /* synthetic */ C80107g f330939g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, C80107g c80107g, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f330938f = interfaceC77835d;
            this.f330939g = c80107g;
        }

        /* renamed from: n */
        public static final Unit m252992n(C80107g c80107g, String str) {
            c80107g.m252997q3().invoke(str);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f330938f, this.f330939g, continuation);
            bVar.f330937e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f330936d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f330937e;
            InterfaceC77835d interfaceC77835d = this.f330938f;
            final C80107g c80107g = this.f330939g;
            C80104d.m252989j(interfaceC77835d, new Function1() { // from class: wo1.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C80104d.b.m252992n(c80107g, (String) obj2);
                }
            }, interfaceC84103o0);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutBookingDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wo1.d$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<String> f330940d;

        public c(InterfaceC53426d3<String> interfaceC53426d3) {
            this.f330940d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m252993a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(691688672, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.checkoutDialog.CheckoutBookingDialog.<anonymous> (CheckoutBookingDialog.kt:65)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b));
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            InterfaceC53426d3<String> interfaceC53426d3 = this.f330940d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(companion, "CheckoutLoaderSpinner"), null, interfaceC3048a, AbstractC68185j.c.f272778j | 48, 4);
            String strM252984e = C80104d.m252984e(interfaceC53426d3);
            interfaceC3048a.mo12271u(1754319939);
            if (strM252984e == null) {
                strM252984e = C71330i.m223057b(C9031R.string.checkout_loader_paragraph_text, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C18400a1.m45686b(strM252984e, AbstractC52077e.s.f208330b, C3519q2.m15206a(companion, "CheckoutLoaderParagraph"), null, true, null, null, C33519j.INSTANCE.m99525a(), interfaceC3048a, (AbstractC52077e.s.f208339k << 3) | 24960, 104);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m252993a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m252983d(C80107g c80107g, CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final C80107g c80107g2;
        int i16;
        CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup2;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1962159962);
        if ((i14 & 6) == 0) {
            if ((i15 & 1) == 0) {
                c80107g2 = c80107g;
                int i18 = interfaceC3048aMo12172C.mo12203Q(c80107g2) ? 4 : 2;
                i16 = i18 | i14;
            } else {
                c80107g2 = c80107g;
            }
            i16 = i18 | i14;
        } else {
            c80107g2 = c80107g;
            i16 = i14;
        }
        int i19 = i15 & 2;
        if (i19 != 0) {
            i16 |= 48;
            checkoutBookingDialogGroup2 = checkoutBookingDialogGroup;
        } else {
            checkoutBookingDialogGroup2 = checkoutBookingDialogGroup;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(checkoutBookingDialogGroup2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if ((i15 & 1) != 0) {
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C80107g.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    i16 &= -15;
                    i17 = 6;
                    c80107g2 = (C80107g) abstractC4086d1M258242e;
                } else {
                    i17 = 6;
                }
                if (i19 != 0) {
                    checkoutBookingDialogGroup2 = null;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 1) != 0) {
                    i16 &= -15;
                }
                i17 = 6;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(1962159962, i16, -1, "com.eg.shareduicomponents.checkout.platformModules.checkoutDialog.CheckoutBookingDialog (CheckoutBookingDialog.kt:38)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-929968965);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c80107g2) | interfaceC3048aMo12172C.mo12203Q(checkoutBookingDialogGroup2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c80107g2, checkoutBookingDialogGroup2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(checkoutBookingDialogGroup2, (Function2) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c80107g2.m252996p3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-929961720);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(c80107g2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(interfaceC77835d, c80107g2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, i17);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-929951440);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: wo1.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C80104d.m252985f();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C21020d.m61607a(false, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48, 1);
                C87005e.m273033a(new AbstractC7990d.c(false, C76975c.m241308e(691688672, true, new c(interfaceC53426d3M242495c), interfaceC3048aMo12172C, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "CheckoutLoader"), false, EnumC7989c.f41016f, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3504, 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup3 = checkoutBookingDialogGroup2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wo1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80104d.m252986g(c80107g2, checkoutBookingDialogGroup3, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final String m252984e(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: f */
    public static final Unit m252985f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m252986g(C80107g c80107g, CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m252983d(c80107g, checkoutBookingDialogGroup, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m252989j(InterfaceC77835d interfaceC77835d, final Function1<? super String, Unit> function1, InterfaceC84103o0 interfaceC84103o0) {
        Function1 function12 = new Function1() { // from class: wo1.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C80104d.m252990k(function1, (C37262p) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37262p.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
    }

    /* renamed from: k */
    public static final Unit m252990k(Function1 function1, C37262p signal) {
        CheckoutPlatformUpdateData payload;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if ((Intrinsics.m123810e(signal.getModuleName(), "payment") || Intrinsics.m123810e(signal.getModuleName(), "payment_collapsible")) && (payload = signal.getPayload()) != null && payload.getUpdateDialogContent()) {
            function1.invoke(signal.getPayload().getPayload());
        }
        return Unit.f159932a;
    }
}
