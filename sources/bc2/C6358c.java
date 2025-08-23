package bc2;

import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import kk3.C40681c;
import kk3.InterfaceC40680b;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingStatusBar.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lbc2/d;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lbc2/d;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bc2.c */
/* loaded from: classes19.dex */
public final class C6358c {
    /* renamed from: c */
    public static final void m27715c(@NotNull final LodgingStatusBarUiState state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-954876454);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-954876454, i15, -1, "com.eg.shareduicomponents.lodging.common.statusbar.LodgingStatusBar (LodgingStatusBar.kt:12)");
            }
            final boolean z14 = false;
            final InterfaceC40680b interfaceC40680bM122225e = C40681c.m122225e(null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-279263337);
            final long jM13137g = state.getIsBarTransparent() ? Color.INSTANCE.m13137g() : C18516a.f60310a.m47149Po(interfaceC3048aMo12172C, C18516a.f60311b);
            interfaceC3048aMo12172C.mo12262r();
            if (!C2654u.m10476a(interfaceC3048aMo12172C, 0) && !state.getIsBarTransparent()) {
                z14 = true;
            }
            interfaceC3048aMo12172C.mo12271u(-279255957);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC40680bM122225e) | interfaceC3048aMo12172C.mo12286z(jM13137g) | interfaceC3048aMo12172C.mo12274v(z14);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: bc2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6358c.m27716d(interfaceC40680bM122225e, jM13137g, z14, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167422b(interfaceC40680bM122225e, state, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 << 3) & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bc2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6358c.m27717e(state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final InterfaceC53418c0 m27716d(InterfaceC40680b interfaceC40680b, long j14, boolean z14, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC40680b.m122219d(interfaceC40680b, j14, false, null, 6, null);
        interfaceC40680b.mo122215f(z14);
        return new a();
    }

    /* renamed from: e */
    public static final Unit m27717e(LodgingStatusBarUiState lodgingStatusBarUiState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m27715c(lodgingStatusBarUiState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"bc2/c$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bc2.c$a */
    public static final class a implements InterfaceC53418c0 {
        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
        }
    }
}
