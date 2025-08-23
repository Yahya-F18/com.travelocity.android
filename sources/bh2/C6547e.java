package bh2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import ge.EgdsGraphicText;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;

/* compiled from: HighlightHeading.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lge/c4;", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lge/c4;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bh2.e */
/* loaded from: classes19.dex */
public final class C6547e {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28553b(@org.jetbrains.annotations.NotNull final ge.EgdsGraphicText r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            r0 = r20
            r1 = r23
            r2 = r24
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r3 = 1492035105(0x58eea621, float:2.09917829E15)
            r4 = r22
            androidx.compose.runtime.a r7 = r4.mo12172C(r3)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r2
            if (r4 == 0) goto L1c
            r4 = r1 | 6
            goto L2c
        L1c:
            r4 = r1 & 6
            if (r4 != 0) goto L2b
            boolean r4 = r7.mo12203Q(r0)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r1
            goto L2c
        L2b:
            r4 = r1
        L2c:
            r5 = r2 & 1
            if (r5 == 0) goto L35
            r4 = r4 | 48
        L32:
            r6 = r21
            goto L47
        L35:
            r6 = r1 & 48
            if (r6 != 0) goto L32
            r6 = r21
            boolean r8 = r7.mo12268t(r6)
            if (r8 == 0) goto L44
            r8 = 32
            goto L46
        L44:
            r8 = 16
        L46:
            r4 = r4 | r8
        L47:
            r8 = r4 & 19
            r9 = 18
            if (r8 != r9) goto L58
            boolean r8 = r7.mo12229d()
            if (r8 != 0) goto L54
            goto L58
        L54:
            r7.mo12256p()
            goto La0
        L58:
            if (r5 == 0) goto L5e
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            r10 = r5
            goto L5f
        L5e:
            r10 = r6
        L5f:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L6b
            r5 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.common.component.HighlightHeading (HighlightHeading.kt:14)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L6b:
            java.lang.String r3 = "HighlightHeading"
            androidx.compose.ui.Modifier r4 = androidx.compose.p019ui.platform.C3519q2.m15206a(r10, r3)
            com.expediagroup.egds.components.core.composables.z0 r11 = new com.expediagroup.egds.components.core.composables.z0
            java.lang.String r12 = r0.getText()
            r18 = 58
            r19 = 0
            r13 = 0
            r14 = 1
            r15 = 0
            r16 = 0
            r17 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            md3.e$h r6 = md3.AbstractC52077e.h.f208223b
            int r3 = com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes.f58720g
            int r3 = r3 << 3
            int r5 = md3.AbstractC52077e.h.f208232k
            int r5 = r5 << 6
            r8 = r3 | r5
            r9 = 0
            r5 = r11
            com.expediagroup.egds.components.core.composables.C18400a1.m45685a(r4, r5, r6, r7, r8, r9)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L9f
            androidx.compose.runtime.C3049b.m12471R()
        L9f:
            r6 = r10
        La0:
            n0.i2 r3 = r7.mo12181F()
            if (r3 == 0) goto Lae
            bh2.d r4 = new bh2.d
            r4.<init>()
            r3.mo12535a(r4)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bh2.C6547e.m28553b(ge.c4, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m28554c(EgdsGraphicText egdsGraphicText, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28553b(egdsGraphicText, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
