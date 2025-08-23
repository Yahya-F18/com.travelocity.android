package ex1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ax1.DealsTrackingToggleContainerData;
import by1.EnumC7207d;
import cy1.C20964l;
import cy1.C20966n;
import dx1.AbstractC23620d;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTrackingToggleContainer.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lax1/u;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ldx1/d;", "", "onToggleRedirection", "e", "(Lax1/u;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ex1.j1 */
/* loaded from: classes18.dex */
public final class C25909j1 {

    /* compiled from: DealsTrackingToggleContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ex1.j1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f93814a;

        static {
            int[] iArr = new int[EnumC7207d.values().length];
            try {
                iArr[EnumC7207d.f37507i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7207d.f37508j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f93814a = iArr;
        }
    }

    /* renamed from: e */
    public static final void m76728e(@NotNull final DealsTrackingToggleContainerData data, @NotNull Modifier modifier, @NotNull final Function1<? super AbstractC23620d, Unit> onToggleRedirection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onToggleRedirection, "onToggleRedirection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1311282227);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onToggleRedirection) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1311282227, i15, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.composbles.DealsTrackingToggleContainer (DealsTrackingToggleContainer.kt:15)");
            }
            C20966n uiModel = data.getUiModel();
            interfaceC3048aMo12172C.mo12271u(-1795847813);
            int i16 = i15 & 896;
            boolean z14 = i16 == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ex1.f1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25909j1.m76729f(onToggleRedirection, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1795843093);
            boolean z15 = i16 == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ex1.g1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25909j1.m76730g(onToggleRedirection, (EnumC7207d) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1795827141);
            boolean z16 = i16 == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ex1.h1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25909j1.m76731h(onToggleRedirection);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            modifier2 = modifier;
            C20964l.m61377l(uiModel, modifier2, function1, function12, (Function0) objMo12199O3, interfaceC3048aMo12172C, i15 & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ex1.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25909j1.m76732i(data, modifier2, onToggleRedirection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m76729f(Function1 function1, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        function1.invoke(new AbstractC23620d.DisplayToast(message));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m76730g(Function1 function1, EnumC7207d action) {
        Intrinsics.checkNotNullParameter(action, "action");
        int i14 = a.f93814a[action.ordinal()];
        if (i14 == 1) {
            function1.invoke(AbstractC23620d.h.f82736a);
        } else if (i14 == 2) {
            function1.invoke(AbstractC23620d.b.f82730a);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m76731h(Function1 function1) {
        function1.invoke(AbstractC23620d.i.f82737a);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m76732i(DealsTrackingToggleContainerData dealsTrackingToggleContainerData, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76728e(dealsTrackingToggleContainerData, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
