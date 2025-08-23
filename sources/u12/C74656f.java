package u12;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import f12.TriviaQuestion;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m12.C45945w;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: TriviaScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lu12/g;", "viewModel", "Lkotlin/Function0;", "", "onClose", "e", "(Lu12/g;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u12.f */
/* loaded from: classes19.dex */
public final class C74656f {
    /* renamed from: e */
    public static final void m234812e(@NotNull final AbstractC74657g viewModel, @NotNull final Function0<Unit> onClose, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1859663792);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1859663792, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.trivia.TriviaScreen (TriviaScreen.kt:11)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.getState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1647220540);
            int i16 = i15 & 14;
            boolean zMo12203Q = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: u12.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74656f.m234813f(viewModel, tracking, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1647216164);
            boolean zMo12203Q2 = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: u12.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74656f.m234814g(viewModel, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1647212087);
            boolean zMo12203Q3 = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: u12.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74656f.m234815h(viewModel, tracking, onClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C45945w.m144680g((TriviaQuestion) interfaceC53426d3M242495c.getValue(), function1, function0, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u12.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74656f.m234816i(viewModel, onClose, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m234813f(AbstractC74657g abstractC74657g, InterfaceC74590v interfaceC74590v, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractC74657g.mo234821s3(it, interfaceC74590v);
        abstractC74657g.mo234818p3(it);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m234814g(AbstractC74657g abstractC74657g, InterfaceC74590v interfaceC74590v) {
        abstractC74657g.mo234819q3(interfaceC74590v);
        abstractC74657g.mo234817o3();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m234815h(AbstractC74657g abstractC74657g, InterfaceC74590v interfaceC74590v, Function0 function0) {
        abstractC74657g.mo234820r3(interfaceC74590v);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m234816i(AbstractC74657g abstractC74657g, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234812e(abstractC74657g, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
