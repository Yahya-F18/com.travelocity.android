package ax2;

import androidx.compose.runtime.InterfaceC3048a;
import bx2.EnumC7191a;
import cc0.SharedUIAndroid_TripsPageToolbarQuery;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.z04;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import tv2.AbstractC74249l0;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;

/* compiled from: TripsUIPageToolbarView.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ac\u0010\u000e\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aG\u0010\u001b\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e²\u0006\f\u0010\u001d\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcc0/b$b;", "state", "Liz2/c;", "forceRefresh", "Lbx2/a;", "toolbarMode", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "", "onError", "d", "(Ln0/d3;Liz2/c;Lbx2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "", "tripId", "tripItemId", "Lmd0/z04;", "tripsScreen", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "i", "(Ljava/lang/String;Ljava/lang/String;Lmd0/z04;Lwz2/a;Luz2/f;Lvz2/e;)V", "currentOnRefresh", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ax2.a0 */
/* loaded from: classes2.dex */
public final class C5675a0 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25894d(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<cc0.SharedUIAndroid_TripsPageToolbarQuery.Data>> r18, iz2.InterfaceC35841c r19, bx2.EnumC7191a r20, kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r21, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ax2.C5675a0.m25894d(n0.d3, iz2.c, bx2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m25895e(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final InterfaceC35841c m25896f(InterfaceC53426d3<? extends InterfaceC35841c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final Unit m25897g(InterfaceC53426d3 interfaceC53426d3, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m25896f(interfaceC53426d3).invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m25898h(InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, EnumC7191a enumC7191a, Function1 function1, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25894d(interfaceC53426d3, interfaceC35841c, enumC7191a, function1, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m25899i(String str, String str2, @NotNull z04 tripsScreen, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        ContextInput contextInput = C66892f0.m209689n().contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripsPageToolbarQuery(contextInput, companion.m146519c(str), companion.m146519c(str2), tripsScreen), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: j */
    public static /* synthetic */ void m25900j(String str, String str2, z04 z04Var, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        EnumC81214a enumC81214a2 = enumC81214a;
        if ((i14 & 16) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        EnumC76865f enumC76865f2 = enumC76865f;
        if ((i14 & 32) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m25899i(str, str2, z04Var, enumC81214a2, enumC76865f2, abstractC78634e);
    }
}
