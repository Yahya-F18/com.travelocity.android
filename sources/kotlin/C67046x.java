package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.C90417c;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.TriviaStartRequestInput;
import org.jetbrains.annotations.NotNull;
import r12.C63562e;

/* compiled from: TravelTriviaHowToPlayNavHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aC\u0010\u0007\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/fq4;", "triviaStartRequestInput", "Lkotlin/Function0;", "", "onTriviaStart", "onClose", "retryAction", "d", "(Lmd0/fq4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s12.x */
/* loaded from: classes19.dex */
public final class C67046x {
    /* renamed from: d */
    public static final void m210197d(final TriviaStartRequestInput triviaStartRequestInput, @NotNull final Function0<Unit> onTriviaStart, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> retryAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onTriviaStart, "onTriviaStart");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(retryAction, "retryAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1405511128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(triviaStartRequestInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTriviaStart) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retryAction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1405511128, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.TravelTriviaHowToPlayNavHandler (TravelTriviaHowToPlayNavHandler.kt:13)");
            }
            if (triviaStartRequestInput != null) {
                interfaceC3048aMo12172C.mo12271u(1422825133);
                interfaceC3048aMo12172C.mo12271u(184450574);
                boolean z14 = ((i15 & 7168) == 2048) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: s12.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C67046x.m210198e(onClose, retryAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C63562e.m197914b(null, triviaStartRequestInput, null, null, null, false, null, null, null, onTriviaStart, onClose, (Function0) objMo12199O, interfaceC3048aMo12172C, ((i15 << 3) & 112) | ((i15 << 24) & 1879048192), (i15 >> 6) & 14, 509);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1423096476);
                interfaceC3048aMo12172C.mo12271u(184456878);
                boolean z15 = ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: s12.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C67046x.m210199f(onClose, retryAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90417c.m115474b(onClose, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 >> 6) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s12.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C67046x.m210200g(triviaStartRequestInput, onTriviaStart, onClose, retryAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m210198e(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m210199f(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m210200g(TriviaStartRequestInput triviaStartRequestInput, Function0 function0, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m210197d(triviaStartRequestInput, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
