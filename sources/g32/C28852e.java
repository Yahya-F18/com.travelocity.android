package g32;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cx0;
import p415lq.FlightsSwitchToggle;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightsSwitchToggle.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aE\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/cx0;", "fareState", "Llq/of;", "data", "Lkotlin/Function2;", "", "Llq/j;", "", "onCheckStatusChanged", "e", "(Landroidx/compose/ui/Modifier;Lmd0/cx0;Llq/of;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "checked", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g32.e */
/* loaded from: classes19.dex */
public final class C28852e {

    /* compiled from: FlightsSwitchToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g32.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f107018a;

        static {
            int[] iArr = new int[cx0.values().length];
            try {
                iArr[cx0.f189455i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cx0.f189457k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f107018a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bf  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85919e(androidx.compose.p019ui.Modifier r17, md0.cx0 r18, @org.jetbrains.annotations.NotNull final p415lq.FlightsSwitchToggle r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.C28852e.m85919e(androidx.compose.ui.Modifier, md0.cx0, lq.of, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final InterfaceC53449i1 m85920f(FlightsSwitchToggle flightsSwitchToggle, cx0 cx0Var) {
        boolean checked;
        if (flightsSwitchToggle.getClientAction().getClientActionFragment().getInsuranceCriteriaFragment() != null) {
            int i14 = a.f107018a[cx0Var.ordinal()];
            checked = true;
            if (i14 != 1 && i14 != 2) {
                checked = false;
            }
        } else {
            checked = flightsSwitchToggle.getChecked();
        }
        return C53513x2.m167685f(Boolean.valueOf(checked), null, 2, null);
    }

    /* renamed from: g */
    public static final boolean m85921g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final void m85922h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public static final Unit m85923i(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m85924j(FlightsSwitchToggle flightsSwitchToggle, InterfaceC74590v interfaceC74590v, Function2 function2, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        ClientSideAnalytics clientSideAnalytics = null;
        if (z14) {
            FlightsSwitchToggle.CheckedAnalytics checkedAnalytics = flightsSwitchToggle.getCheckedAnalytics();
            if (checkedAnalytics != null) {
                clientSideAnalytics = checkedAnalytics.getClientSideAnalytics();
            }
        } else {
            FlightsSwitchToggle.UncheckedAnalytics uncheckedAnalytics = flightsSwitchToggle.getUncheckedAnalytics();
            if (uncheckedAnalytics != null) {
                clientSideAnalytics = uncheckedAnalytics.getClientSideAnalytics();
            }
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        m85922h(interfaceC53449i1, z14);
        function2.invoke(Boolean.valueOf(z14), flightsSwitchToggle.getClientAction().getClientActionFragment());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m85925k(Modifier modifier, cx0 cx0Var, FlightsSwitchToggle flightsSwitchToggle, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85919e(modifier, cx0Var, flightsSwitchToggle, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
