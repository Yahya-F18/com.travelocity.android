package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C38613e;
import kotlin.C38614f;
import kotlin.C53512x1;
import kotlin.C90417c;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.TriviaAnswerSubmitInput;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaStartMutation;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import u12.C74651a;
import u12.C74656f;
import u12.C74658h;
import uz2.AbstractC76863d;

/* compiled from: TravelTriviaStartNavHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aY\u0010\f\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a[\u0010\u000f\u001a\u00020\u00072\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u00002\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\u000f\u0010\r\u001a%\u0010\u0010\u001a\u00020\u00072\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljl/i$g;", "state", "Lkotlin/Function1;", "", "Lmd0/aq4;", "", "onTriviaGameplayCompletion", "Lkotlin/Function0;", "onClose", "reloadTriviaStart", "d", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "onErrorRetry", PhoneLaunchActivity.TAG, "h", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s12.b0 */
/* loaded from: classes19.dex */
public final class C67024b0 {
    /* renamed from: d */
    public static final void m210121d(@NotNull InterfaceC53426d3<? extends AbstractC76863d<TriviaStartMutation.Data>> state, @NotNull Function1<? super List<TriviaAnswerSubmitInput>, Unit> onTriviaGameplayCompletion, @NotNull Function0<Unit> onClose, @NotNull Function0<Unit> reloadTriviaStart, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53426d3<? extends AbstractC76863d<TriviaStartMutation.Data>> interfaceC53426d3;
        final Function1<? super List<TriviaAnswerSubmitInput>, Unit> function1;
        final Function0<Unit> function0;
        final Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onTriviaGameplayCompletion, "onTriviaGameplayCompletion");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(reloadTriviaStart, "reloadTriviaStart");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(535036298);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTriviaGameplayCompletion) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reloadTriviaStart) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = reloadTriviaStart;
            function0 = onClose;
            function1 = onTriviaGameplayCompletion;
            interfaceC53426d3 = state;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(535036298, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.TravelTriviaStartNavHandler (TravelTriviaStartNavHandler.kt:21)");
            }
            m210123f(state, onTriviaGameplayCompletion, onClose, reloadTriviaStart, interfaceC3048aMo12172C, i15 & 8190);
            interfaceC53426d3 = state;
            function1 = onTriviaGameplayCompletion;
            function0 = onClose;
            function02 = reloadTriviaStart;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s12.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C67024b0.m210122e(interfaceC53426d3, function1, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m210122e(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m210121d(interfaceC53426d3, function1, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m210123f(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<TriviaStartMutation.Data>> state, @NotNull final Function1<? super List<TriviaAnswerSubmitInput>, Unit> onTriviaGameplayCompletion, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> onErrorRetry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TriviaStartMutation.TriviaStart triviaStart;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onTriviaGameplayCompletion, "onTriviaGameplayCompletion");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onErrorRetry, "onErrorRetry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(813567272);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTriviaGameplayCompletion) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onErrorRetry) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(813567272, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.TriviaScreenStateHolder (TravelTriviaStartNavHandler.kt:36)");
            }
            AbstractC76863d<TriviaStartMutation.Data> value = state.getValue();
            Unit unit = null;
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(966705217);
                m210125h(state, interfaceC3048aMo12172C, i15 & 14);
                TriviaStartMutation.Data dataMo240752a = state.getValue().mo240752a();
                List<TriviaStartMutation.Question> listM110823c = (dataMo240752a == null || (triviaStart = dataMo240752a.getTriviaStart()) == null) ? null : triviaStart.m110823c();
                interfaceC3048aMo12172C.mo12271u(1970849864);
                if (listM110823c != null) {
                    C74656f.m234812e(new C74658h(C74651a.m234807i(listM110823c), onTriviaGameplayCompletion), onClose, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                if (unit == null) {
                    C90417c.m115474b(onClose, onErrorRetry, interfaceC3048aMo12172C, (i15 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1970866253);
                C38613e.m115479b(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(1970845294);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1970868352);
                C90417c.m115474b(onClose, onErrorRetry, interfaceC3048aMo12172C, (i15 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s12.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C67024b0.m210124g(state, onTriviaGameplayCompletion, onClose, onErrorRetry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m210124g(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m210123f(interfaceC53426d3, function1, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m210125h(final InterfaceC53426d3<? extends AbstractC76863d<TriviaStartMutation.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TriviaStartMutation.TriviaStart triviaStart;
        TriviaStartMutation.ClientSideAnalytics clientSideAnalytics;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-616100366);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-616100366, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.trackTriviaQuestionScreenOpened (TravelTriviaStartNavHandler.kt:62)");
            }
            TriviaStartMutation.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
            ClientSideAnalytics clientSideAnalytics2 = (dataMo240752a == null || (triviaStart = dataMo240752a.getTriviaStart()) == null || (clientSideAnalytics = triviaStart.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getClientSideAnalytics();
            if (clientSideAnalytics2 != null) {
                C38614f.m115481a(clientSideAnalytics2, ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking());
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s12.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C67024b0.m210126i(interfaceC53426d3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m210126i(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m210125h(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
