package m12;

import android.content.Context;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;

/* compiled from: SweepstakesCheckbox.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0005\u001aW\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010 \u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", PillElement.JSON_PROPERTY_LABEL, "Ln0/i1;", "", "state", "error", "Lkotlin/Function0;", "", "checkedTracking", "uncheckedTracking", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ln0/i1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ll2/v;", "labelLineHeight", "Ll2/h;", "checkboxSize", "Ll2/d;", "density", "i", "(Landroidx/compose/ui/Modifier;JFLl2/d;)Landroidx/compose/ui/Modifier;", "k", "(JLl2/d;)F", "checked", "isErrorVisible", "focused", "d", "(FZZLandroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;I)V", "", "l", "(Landroidx/compose/runtime/a;I)F", "j", "(ZZZLandroidx/compose/runtime/a;I)F", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m12.d0 */
/* loaded from: classes19.dex */
public final class C45926d0 {

    /* compiled from: SweepstakesCheckbox.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m12.d0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f184449d;

        public a(boolean z14) {
            this.f184449d = z14;
        }

        /* renamed from: a */
        public final void m144633a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(611354581, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.CheckboxSelector.<anonymous> (SweepstakesCheckbox.kt:152)");
            }
            if (this.f184449d) {
                C2801r1.m11139a(C18522g.f60324a.m48565m(interfaceC3048a, C18522g.f60325b), null, null, C45948z.f184515a.m144696d(interfaceC3048a, 6), interfaceC3048a, 48, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144633a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NoTestCoverageGenerated
    /* renamed from: d */
    public static final void m144624d(final float f14, final boolean z14, final boolean z15, final Modifier modifier, final boolean z16, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(73406361);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(73406361, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.CheckboxSelector (SweepstakesCheckbox.kt:142)");
            }
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48259T0(interfaceC3048aMo12172C, C18518c.f60318b));
            C45948z c45948z = C45948z.f184515a;
            int i16 = i15 >> 3;
            int i17 = i16 & 14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2774l3.m10993a(C2043r1.m7587v(modifier, f14), roundedCornerShapeM8720d, c45948z.m144693a(z14, interfaceC3048aMo12172C, i17 | 48), 0L, C1962k.m7183a(m144630j(z14, z15, z16, interfaceC3048aMo12172C, ((i15 >> 6) & 896) | (i16 & WebSocketProtocol.PAYLOAD_SHORT)), c45948z.m144694b(z14, z15, interfaceC3048aMo12172C, i17 | 384 | (i16 & 112))), 0.0f, C76975c.m241308e(611354581, true, new a(z14), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572864, 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m12.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45926d0.m144625e(f14, z14, z15, modifier, z16, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m144625e(float f14, boolean z14, boolean z15, Modifier modifier, boolean z16, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144624d(f14, z14, z15, modifier, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0178  */
    @com.eg.sharedui.NoTestCoverageGenerated
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144626f(androidx.compose.p019ui.Modifier r74, @org.jetbrains.annotations.NotNull final java.lang.String r75, kotlin.InterfaceC53449i1<java.lang.Boolean> r76, java.lang.String r77, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r78, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r79, androidx.compose.runtime.InterfaceC3048a r80, final int r81, final int r82) {
        /*
            Method dump skipped, instructions count: 1091
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m12.C45926d0.m144626f(androidx.compose.ui.Modifier, java.lang.String, n0.i1, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m144627g(InterfaceC53449i1 interfaceC53449i1, Function0 function0, Function0 function02) {
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            function0.invoke();
        } else {
            function02.invoke();
        }
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m144628h(Modifier modifier, String str, InterfaceC53449i1 interfaceC53449i1, String str2, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144626f(modifier, str, interfaceC53449i1, str2, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: i */
    public static final Modifier m144629i(Modifier modifier, long j14, float f14, InterfaceC42755d interfaceC42755d) {
        return C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(m144631k(j14, interfaceC42755d) - C42759h.m134762p(f14 / 2.0f)), 1, null);
    }

    @NoTestCoverageGenerated
    /* renamed from: j */
    public static final float m144630j(boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48305Z0;
        interfaceC3048a.mo12271u(793137091);
        if (C3049b.m12463J()) {
            C3049b.m12472S(793137091, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.checkboxBorderWidth (SweepstakesCheckbox.kt:182)");
        }
        if (z16 && z14) {
            interfaceC3048a.mo12271u(-1287348970);
            fM48305Z0 = C18518c.f60317a.m48251S0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(-1253056511);
            if (z15) {
                interfaceC3048a.mo12271u(-1253026720);
                fM48305Z0 = C18518c.f60317a.m48291X0(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1252946306);
                fM48305Z0 = C18518c.f60317a.m48283W0(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else if (z16) {
            interfaceC3048a.mo12271u(-1287339879);
            fM48305Z0 = C18518c.f60317a.m48313a1(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1252778844);
            fM48305Z0 = C18518c.f60317a.m48305Z0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48305Z0;
    }

    @NoTestCoverageGenerated
    /* renamed from: k */
    public static final float m144631k(long j14, InterfaceC42755d interfaceC42755d) {
        return interfaceC42755d.mo6766x(interfaceC42755d.mo6758X0(j14) / 2.0f);
    }

    @NoTestCoverageGenerated
    /* renamed from: l */
    public static final float m144632l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-164486522);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-164486522, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.getSystemFontScale (SweepstakesCheckbox.kt:164)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }
}
