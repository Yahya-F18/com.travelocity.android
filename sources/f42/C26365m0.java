package f42;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import c32.C7471f;
import c42.C7504d;
import du3.C23268a;
import e42.C23943b;
import e52.C24064h;
import f42.AbstractC26351f0;
import h42.FlightsInfoSiteErrorModel;
import i42.C33648h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.mc1;
import oz2.InterfaceC59117a;
import p42.C59471b;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;
import tz2.InterfaceC74575g;
import uz2.InterfaceC76873n;
import x42.AbstractC81561a;
import xv3.InterfaceC84103o0;

/* compiled from: SeatDetailsWrapper.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"", "journeyContinuationId", "selectedOfferToken", "Landroidx/lifecycle/h1;", "viewModelStore", "Landroidx/compose/ui/Modifier;", "modifier", "tripType", "Lkotlin/Function1;", "Lx42/a;", "", "viewState", "h", "(Ljava/lang/String;Ljava/lang/String;Landroidx/lifecycle/h1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lf42/g0;", "j", "(Landroidx/lifecycle/h1;Landroidx/compose/runtime/a;I)Lf42/g0;", "Lh42/c;", "flightsInfoSiteErrorModel", "Le52/h;", "flightsActionHandler", "Landroidx/compose/ui/c;", "contentAlignment", "Lkotlin/Function0;", "clientSideButtonHandler", "e", "(Lh42/c;Le52/h;Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f42.m0 */
/* loaded from: classes19.dex */
public final class C26365m0 {

    /* compiled from: SeatDetailsWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsWrapperKt$SeatDetailsWrapper$1$1", m123675f = "SeatDetailsWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: f42.m0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95887d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC26353g0 f95888e;

        /* renamed from: f */
        public final /* synthetic */ String f95889f;

        /* renamed from: g */
        public final /* synthetic */ String f95890g;

        /* renamed from: h */
        public final /* synthetic */ String f95891h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC26353g0 abstractC26353g0, String str, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f95888e = abstractC26353g0;
            this.f95889f = str;
            this.f95890g = str2;
            this.f95891h = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f95888e, this.f95889f, this.f95890g, this.f95891h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f95887d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f95888e.mo78302o3(this.f95889f, this.f95890g, this.f95891h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.m0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f95892d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC26351f0> f95893e;

        /* renamed from: f */
        public final /* synthetic */ String f95894f;

        /* renamed from: g */
        public final /* synthetic */ String f95895g;

        /* renamed from: h */
        public final /* synthetic */ String f95896h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC26353g0 f95897i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC81561a, Unit> f95898j;

        /* compiled from: SeatDetailsWrapper.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: f42.m0$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<AbstractC26351f0> f95899d;

            /* renamed from: e */
            public final /* synthetic */ String f95900e;

            /* renamed from: f */
            public final /* synthetic */ String f95901f;

            /* renamed from: g */
            public final /* synthetic */ String f95902g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC26353g0 f95903h;

            /* renamed from: i */
            public final /* synthetic */ Function1<AbstractC81561a, Unit> f95904i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53426d3<? extends AbstractC26351f0> interfaceC53426d3, String str, String str2, String str3, AbstractC26353g0 abstractC26353g0, Function1<? super AbstractC81561a, Unit> function1) {
                this.f95899d = interfaceC53426d3;
                this.f95900e = str;
                this.f95901f = str2;
                this.f95902g = str3;
                this.f95903h = abstractC26353g0;
                this.f95904i = function1;
            }

            /* renamed from: a */
            public final void m78359a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(949522726, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsWrapper.<anonymous>.<anonymous> (SeatDetailsWrapper.kt:50)");
                }
                AbstractC26351f0 value = this.f95899d.getValue();
                if (value instanceof AbstractC26351f0.b) {
                    interfaceC3048a.mo12271u(1218691185);
                    interfaceC3048a.mo12262r();
                } else if (value instanceof AbstractC26351f0.c) {
                    interfaceC3048a.mo12271u(1218776435);
                    C59471b.m186010b(null, interfaceC3048a, 0, 1);
                    interfaceC3048a.mo12262r();
                } else if (value instanceof AbstractC26351f0.Success) {
                    interfaceC3048a.mo12271u(1218903597);
                    C26385x.m78411W(this.f95900e, this.f95901f, ((AbstractC26351f0.Success) value).getSeatDetailsResult(), this.f95902g, this.f95903h, this.f95904i, interfaceC3048a, 0);
                    this.f95903h.mo78306s3();
                    interfaceC3048a.mo12262r();
                } else {
                    if (!(value instanceof AbstractC26351f0.Error)) {
                        interfaceC3048a.mo12271u(-1900351602);
                        interfaceC3048a.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a.mo12271u(1219426226);
                    Throwable throwable = ((AbstractC26351f0.Error) value).getThrowable();
                    Resources resources = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    C33648h.m99825a(throwable, resources, mc1.f195659j);
                    interfaceC3048a.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m78359a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, InterfaceC53426d3<? extends AbstractC26351f0> interfaceC53426d3, String str, String str2, String str3, AbstractC26353g0 abstractC26353g0, Function1<? super AbstractC81561a, Unit> function1) {
            this.f95892d = modifier;
            this.f95893e = interfaceC53426d3;
            this.f95894f = str;
            this.f95895g = str2;
            this.f95896h = str3;
            this.f95897i = abstractC26353g0;
            this.f95898j = function1;
        }

        /* renamed from: a */
        public final void m78358a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-645602590, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsWrapper.<anonymous> (SeatDetailsWrapper.kt:49)");
            }
            C2774l3.m10993a(this.f95892d, null, 0L, 0L, null, 0.0f, C76975c.m241308e(949522726, true, new a(this.f95893e, this.f95894f, this.f95895g, this.f95896h, this.f95897i, this.f95898j), interfaceC3048a, 54), interfaceC3048a, 1572864, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m78358a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78351e(@org.jetbrains.annotations.NotNull final h42.FlightsInfoSiteErrorModel r16, final e52.C24064h r17, androidx.compose.p019ui.InterfaceC3070c r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f42.C26365m0.m78351e(h42.c, e52.h, androidx.compose.ui.c, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m78352f(FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, C24064h c24064h, InterfaceC3070c interfaceC3070c, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m78351e(flightsInfoSiteErrorModel, c24064h, interfaceC3070c, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m78353g() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0187  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78354h(@org.jetbrains.annotations.NotNull final java.lang.String r20, final java.lang.String r21, @org.jetbrains.annotations.NotNull final androidx.view.C4098h1 r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super x42.AbstractC81561a, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f42.C26365m0.m78354h(java.lang.String, java.lang.String, androidx.lifecycle.h1, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m78355i(String str, String str2, C4098h1 c4098h1, Modifier modifier, String str3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m78354h(str, str2, c4098h1, modifier, str3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final AbstractC26353g0 m78356j(C4098h1 c4098h1, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC26353g0 abstractC26353g0;
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(-2011505460);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2011505460, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.initializeSeatDetailsViewModel (SeatDetailsWrapper.kt:85)");
        }
        Set<String> setM18705c = c4098h1.m18705c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setM18705c.iterator();
        while (true) {
            abstractC26353g0 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String name = AbstractC26353g0.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.m130301U((String) next, name, false, 2, null)) {
                arrayList.add(next);
            }
        }
        String str = (String) CollectionsKt.firstOrNull(arrayList);
        if (str != null) {
            AbstractC4086d1 abstractC4086d1M18704b = c4098h1.m18704b(str);
            Intrinsics.m123813h(abstractC4086d1M18704b, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsViewModel");
            abstractC26353g0 = (AbstractC26353g0) abstractC4086d1M18704b;
        }
        if (abstractC26353g0 == null) {
            final InterfaceC76873n interfaceC76873nMo184982c = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create().mo184982c();
            final InterfaceC74575g interfaceC74575gContextInputProvider = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create().contextInputProvider();
            interfaceC3048a.mo12271u(35425015);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC76873nMo184982c) | interfaceC3048a.mo12203Q(interfaceC74575gContextInputProvider);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: f42.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C26365m0.m78357k(interfaceC76873nMo184982c, interfaceC74575gContextInputProvider);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C7471f c7471f = new C7471f(C26355h0.class, (Function0) objMo12199O);
            String name2 = AbstractC26353g0.class.getName();
            interfaceC3048a.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            interfaceC3048a2 = interfaceC3048a;
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C26355h0.class), interfaceC4101i1M258235a, name2, c7471f, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a2, 0, 0);
            interfaceC3048a2.mo12221Z();
            abstractC26353g0 = (C26355h0) abstractC4086d1M258242e;
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return abstractC26353g0;
    }

    /* renamed from: k */
    public static final C26355h0 m78357k(InterfaceC76873n interfaceC76873n, InterfaceC74575g interfaceC74575g) {
        return new C26355h0(new C23943b(new C7504d(interfaceC76873n, interfaceC74575g)));
    }
}
