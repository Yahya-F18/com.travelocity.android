package xn2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import j30.AnsweringTravellerQuestionsQuery;
import j30.TravellerSearchQuery;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import sn2.AbstractC69419a;
import vn2.AbstractC78111b;
import wn2.InterfaceC80090a;

/* compiled from: TravelerQAView.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aB\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0013²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwn2/a;", "viewModel", "Lkotlin/Function1;", "Lsn2/a;", "Lkotlin/ParameterName;", "name", "event", "", "onEvent", "b", "(Landroidx/compose/ui/Modifier;Lwn2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lvn2/b;", "travelerQAState", "Lj30/b$d;", "overlayData", "Lj30/a$c;", "formData", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn2.t1 */
/* loaded from: classes2.dex */
public final class C83526t1 {
    /* renamed from: b */
    public static final void m263233b(@NotNull Modifier modifier, @NotNull final InterfaceC80090a viewModel, @NotNull Function1<? super AbstractC69419a, Unit> onEvent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super AbstractC69419a, Unit> function1;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1517897635);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEvent) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function1 = onEvent;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1517897635, i15, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAView (TravelerQAView.kt:14)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.mo252953i3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(viewModel.mo252950C2(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c3 = C77246a.m242495c(viewModel.mo252952h1(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            if (m263234c(interfaceC53426d3M242495c).getIsOverlay()) {
                interfaceC3048aMo12172C.mo12271u(-1735415027);
                C83502l1.m263140C(m263234c(interfaceC53426d3M242495c), m263236e(interfaceC53426d3M242495c3), m263235d(interfaceC53426d3M242495c2), null, onEvent, interfaceC3048aMo12172C, (i15 << 6) & 57344, 8);
                function1 = onEvent;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
            } else {
                function1 = onEvent;
                AnsweringTravellerQuestionsQuery.Data dataM263236e = m263236e(interfaceC53426d3M242495c3);
                if ((dataM263236e != null ? dataM263236e.getAnsweringTravellerQuestions() : null) != null) {
                    interfaceC3048aMo12172C.mo12271u(-1735167306);
                    modifier2 = modifier;
                    C83486g0.m263103n(modifier2, m263234c(interfaceC53426d3M242495c), m263236e(interfaceC53426d3M242495c3), function1, interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 3) & 7168));
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    modifier2 = modifier;
                    interfaceC3048aMo12172C.mo12271u(-1734990482);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83526t1.m263237f(modifier2, viewModel, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final AbstractC78111b m263234c(InterfaceC53426d3<? extends AbstractC78111b> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: d */
    public static final TravellerSearchQuery.Data m263235d(InterfaceC53426d3<TravellerSearchQuery.Data> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: e */
    public static final AnsweringTravellerQuestionsQuery.Data m263236e(InterfaceC53426d3<AnsweringTravellerQuestionsQuery.Data> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: f */
    public static final Unit m263237f(Modifier modifier, InterfaceC80090a interfaceC80090a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263233b(modifier, interfaceC80090a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
