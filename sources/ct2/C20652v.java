package ct2;

import a40.TravelContentTextQuery;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52077e;
import qq1.C62931l;

/* compiled from: TravelContentTextHeaders.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u001aU\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"La40/a$h;", "header", "La40/a$n;", "subHeader", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/um0;", "headerStyle", "Lmd3/e;", "subHeaderStyle", "Li2/j;", "textAlign", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "", "g", "(La40/a$h;La40/a$n;Landroidx/compose/ui/Modifier;Lmd0/um0;Lmd3/e;ILandroidx/compose/ui/c$b;Landroidx/compose/runtime/a;II)V", "data", "style", PhoneLaunchActivity.TAG, "(La40/a$h;Lmd0/um0;ILandroidx/compose/runtime/a;I)V", "k", "(La40/a$n;Lmd3/e;Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/a;II)V", "travel-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ct2.v */
/* loaded from: classes2.dex */
public final class C20652v {
    /* renamed from: f */
    public static final void m60544f(final TravelContentTextQuery.Header header, final um0 um0Var, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        final um0 um0Var2;
        final int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-434161045);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(header) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(um0Var) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            um0Var2 = um0Var;
            i17 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-434161045, i16, -1, "com.eg.shareduicomponents.travelcontent.editorial.text.components.TravelContentTextHeader (TravelContentTextHeaders.kt:45)");
            }
            if (header == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ct2.t
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C20652v.m60547i(header, um0Var, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            um0Var2 = um0Var;
            i17 = i14;
            C62931l.m195906b(null, header.getEgdsHeading(), null, um0Var2, i17, interfaceC3048aMo12172C, (i16 << 6) & 64512, 5);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ct2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20652v.m60548j(header, um0Var2, i17, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60545g(final a40.TravelContentTextQuery.Header r18, final a40.TravelContentTextQuery.SubHeader r19, androidx.compose.p019ui.Modifier r20, md0.um0 r21, md3.AbstractC52077e r22, int r23, androidx.compose.p019ui.InterfaceC3070c.b r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ct2.C20652v.m60545g(a40.a$h, a40.a$n, androidx.compose.ui.Modifier, md0.um0, md3.e, int, androidx.compose.ui.c$b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m60546h(TravelContentTextQuery.Header header, TravelContentTextQuery.SubHeader subHeader, Modifier modifier, um0 um0Var, AbstractC52077e abstractC52077e, int i14, InterfaceC3070c.b bVar, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m60545g(header, subHeader, modifier, um0Var, abstractC52077e, i14, bVar, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m60547i(TravelContentTextQuery.Header header, um0 um0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60544f(header, um0Var, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m60548j(TravelContentTextQuery.Header header, um0 um0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60544f(header, um0Var, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dc  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60549k(final a40.TravelContentTextQuery.SubHeader r12, @org.jetbrains.annotations.NotNull final md3.AbstractC52077e r13, androidx.compose.p019ui.Modifier r14, int r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ct2.C20652v.m60549k(a40.a$n, md3.e, androidx.compose.ui.Modifier, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m60550l(TravelContentTextQuery.SubHeader subHeader, AbstractC52077e abstractC52077e, Modifier modifier, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m60549k(subHeader, abstractC52077e, modifier, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m60551m(TravelContentTextQuery.SubHeader subHeader, AbstractC52077e abstractC52077e, Modifier modifier, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m60549k(subHeader, abstractC52077e, modifier, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
