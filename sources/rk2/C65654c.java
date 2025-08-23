package rk2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import ge.EgdsHeading;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import md0.uh1;
import md0.um0;
import md0.vh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import re.IconFragment;
import re.PrebundlePackageDetailsProductHeadersFragment;
import uz2.AbstractC76863d;

/* compiled from: PrebundlePackageDetailHeader.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lwb/z0$b;", "result", "", "b", "(Landroidx/compose/ui/Modifier;Luz2/d;Landroidx/compose/runtime/a;II)V", "Lre/xa0;", "Lge/g4;", "d", "(Lre/xa0;)Lge/g4;", "Lqr1/d;", "e", "(Lre/xa0;)Lqr1/d;", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rk2.c */
/* loaded from: classes2.dex */
public final class C65654c {
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205313b(final androidx.compose.p019ui.Modifier r7, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p699wb.PrebundlePackageDetailsProductHeadersQuery.Data> r8, androidx.compose.runtime.InterfaceC3048a r9, final int r10, final int r11) {
        /*
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = -595264777(0xffffffffdc84faf7, float:-2.99445086E17)
            androidx.compose.runtime.a r4 = r9.mo12172C(r0)
            r9 = r11 & 1
            if (r9 == 0) goto L13
            r1 = r10 | 6
            goto L23
        L13:
            r1 = r10 & 6
            if (r1 != 0) goto L22
            boolean r1 = r4.mo12268t(r7)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r10
            goto L23
        L22:
            r1 = r10
        L23:
            r2 = r11 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L43
        L2a:
            r2 = r10 & 48
            if (r2 != 0) goto L43
            r2 = r10 & 64
            if (r2 != 0) goto L37
            boolean r2 = r4.mo12268t(r8)
            goto L3b
        L37:
            boolean r2 = r4.mo12203Q(r8)
        L3b:
            if (r2 == 0) goto L40
            r2 = 32
            goto L42
        L40:
            r2 = 16
        L42:
            r1 = r1 | r2
        L43:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L54
            boolean r2 = r4.mo12229d()
            if (r2 != 0) goto L50
            goto L54
        L50:
            r4.mo12256p()
            goto La4
        L54:
            if (r9 == 0) goto L58
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.p019ui.Modifier.INSTANCE
        L58:
            boolean r9 = androidx.compose.runtime.C3049b.m12463J()
            if (r9 == 0) goto L64
            r9 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.packages.udp.header.PrebundlePackageDetailHeader (PrebundlePackageDetailHeader.kt:34)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r9, r2)
        L64:
            boolean r9 = r8 instanceof uz2.AbstractC76863d.Success
            if (r9 == 0) goto L83
            r9 = r8
            uz2.d$c r9 = (uz2.AbstractC76863d.Success) r9
            java.lang.Object r9 = r9.mo240752a()
            wb.z0$b r9 = (p699wb.PrebundlePackageDetailsProductHeadersQuery.Data) r9
            wb.z0$c r9 = r9.getPackageDetails()
            wb.z0$d r9 = r9.getProductHeader()
            if (r9 == 0) goto L80
            re.xa0 r9 = r9.getPrebundlePackageDetailsProductHeadersFragment()
            goto L81
        L80:
            r9 = 0
        L81:
            if (r9 != 0) goto L85
        L83:
            r1 = r7
            goto L9a
        L85:
            ge.g4 r2 = m205315d(r9)
            qr1.d r3 = m205316e(r9)
            r9 = r1 & 14
            int r0 = qr1.C62959d.f251130g
            int r0 = r0 << 6
            r5 = r9 | r0
            r6 = 0
            r1 = r7
            rk2.C65656e.m205318b(r1, r2, r3, r4, r5, r6)
        L9a:
            boolean r7 = androidx.compose.runtime.C3049b.m12463J()
            if (r7 == 0) goto La3
            androidx.compose.runtime.C3049b.m12471R()
        La3:
            r7 = r1
        La4:
            n0.i2 r9 = r4.mo12181F()
            if (r9 == 0) goto Lb2
            rk2.b r0 = new rk2.b
            r0.<init>()
            r9.mo12535a(r0)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rk2.C65654c.m205313b(androidx.compose.ui.Modifier, uz2.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m205314c(Modifier modifier, AbstractC76863d abstractC76863d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205313b(modifier, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final EgdsHeading m205315d(@NotNull PrebundlePackageDetailsProductHeadersFragment prebundlePackageDetailsProductHeadersFragment) {
        Intrinsics.checkNotNullParameter(prebundlePackageDetailsProductHeadersFragment, "<this>");
        return new EgdsHeading(prebundlePackageDetailsProductHeadersFragment.getPrimary().getText(), um0.f202303j);
    }

    /* renamed from: e */
    public static final C62959d m205316e(PrebundlePackageDetailsProductHeadersFragment prebundlePackageDetailsProductHeadersFragment) {
        String token;
        String description;
        vh1 vh1Var;
        wh1 theme;
        IconFragment iconFragment;
        IconFragment iconFragment2;
        IconFragment iconFragment3;
        IconFragment iconFragment4;
        PrebundlePackageDetailsProductHeadersFragment.Icon icon = prebundlePackageDetailsProductHeadersFragment.getIcon();
        if (icon == null || (iconFragment4 = icon.getIconFragment()) == null || (token = iconFragment4.getToken()) == null) {
            token = "";
        }
        PrebundlePackageDetailsProductHeadersFragment.Icon icon2 = prebundlePackageDetailsProductHeadersFragment.getIcon();
        if (icon2 == null || (iconFragment3 = icon2.getIconFragment()) == null) {
            description = null;
            vh1Var = null;
        } else {
            description = iconFragment3.getDescription();
            vh1Var = null;
        }
        uh1 uh1Var = uh1.LARGE;
        PrebundlePackageDetailsProductHeadersFragment.Icon icon3 = prebundlePackageDetailsProductHeadersFragment.getIcon();
        if (icon3 == null || (iconFragment2 = icon3.getIconFragment()) == null || (theme = iconFragment2.getTheme()) == null) {
            theme = wh1.UNKNOWN__;
        }
        PrebundlePackageDetailsProductHeadersFragment.Icon icon4 = prebundlePackageDetailsProductHeadersFragment.getIcon();
        return new C62959d(token, description, uh1Var, theme, (icon4 == null || (iconFragment = icon4.getIconFragment()) == null) ? vh1Var : iconFragment.getSpotLight(), null, 32, null);
    }
}
