package com.expedia.cars.components;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.mockData.MockTitleSubInfo;
import com.expedia.cars.data.details.TitleSubInfo;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: TitleSubInfoCard.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/data/details/TitleSubInfo;", "skipCounterInfo", "Landroidx/compose/ui/Modifier;", "modifier", "", "TitleSubInfoCard", "(Lcom/expedia/cars/data/details/TitleSubInfo;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "TitleSubInfoCardContent", "TitleSubInfoCardPreview", "(Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TitleSubInfoCardKt {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TitleSubInfoCard(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.TitleSubInfo r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            r0 = r21
            r1 = r24
            r2 = r25
            java.lang.String r3 = "skipCounterInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r3 = -144132947(0xfffffffff768b4ad, float:-4.7198336E33)
            r4 = r23
            androidx.compose.runtime.a r7 = r4.mo12172C(r3)
            r4 = r2 & 1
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
            r5 = r2 & 2
            if (r5 == 0) goto L35
            r4 = r4 | 48
        L32:
            r6 = r22
            goto L47
        L35:
            r6 = r1 & 48
            if (r6 != 0) goto L32
            r6 = r22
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
            goto Lb4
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
            java.lang.String r6 = "com.expedia.cars.components.TitleSubInfoCard (TitleSubInfoCard.kt:32)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L6b:
            sb3.a r11 = new sb3.a
            sb3.d r12 = new sb3.d
            com.expedia.cars.components.TitleSubInfoCardKt$TitleSubInfoCard$1 r3 = new com.expedia.cars.components.TitleSubInfoCardKt$TitleSubInfoCard$1
            r3.<init>()
            r4 = 54
            r5 = -623106391(0xffffffffdadc26a9, float:-3.09835011E16)
            r6 = 1
            v0.a r15 = p658v0.C76975c.m241308e(r5, r6, r3, r7, r4)
            r16 = 2
            r17 = 0
            r13 = 1
            r14 = 0
            r12.<init>(r13, r14, r15, r16, r17)
            sb3.c r16 = sb3.EnumC68178c.f272728e
            r19 = 110(0x6e, float:1.54E-43)
            r20 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3 = 0
            r4 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.C2043r1.m7573h(r10, r3, r6, r4)
            java.lang.String r4 = "SkipTheCounterCard"
            androidx.compose.ui.Modifier r5 = androidx.compose.p019ui.platform.C3519q2.m15206a(r3, r4)
            int r8 = sb3.EGDSCardAttributes.f272704i
            r9 = 4
            r6 = 0
            r4 = r11
            com.expediagroup.egds.components.core.composables.C18436j.m46018h(r4, r5, r6, r7, r8, r9)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lb3
            androidx.compose.runtime.C3049b.m12471R()
        Lb3:
            r6 = r10
        Lb4:
            n0.i2 r3 = r7.mo12181F()
            if (r3 == 0) goto Lc2
            com.expedia.cars.components.df r4 = new com.expedia.cars.components.df
            r4.<init>()
            r3.mo12535a(r4)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.TitleSubInfoCardKt.TitleSubInfoCard(com.expedia.cars.data.details.TitleSubInfo, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleSubInfoCard$lambda$0(TitleSubInfo titleSubInfo, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        TitleSubInfoCard(titleSubInfo, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0176 A[LOOP:0: B:52:0x0170->B:54:0x0176, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TitleSubInfoCardContent(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.TitleSubInfo r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.TitleSubInfoCardKt.TitleSubInfoCardContent(com.expedia.cars.data.details.TitleSubInfo, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleSubInfoCardContent$lambda$4$lambda$2$lambda$1(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleSubInfoCardContent$lambda$5(TitleSubInfo titleSubInfo, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        TitleSubInfoCardContent(titleSubInfo, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void TitleSubInfoCardPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1850413288);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1850413288, i14, -1, "com.expedia.cars.components.TitleSubInfoCardPreview (TitleSubInfoCard.kt:78)");
            }
            TitleSubInfoCard(MockTitleSubInfo.INSTANCE.titleSubInfo(), null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.gf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TitleSubInfoCardKt.TitleSubInfoCardPreview$lambda$6(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleSubInfoCardPreview$lambda$6(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TitleSubInfoCardPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
