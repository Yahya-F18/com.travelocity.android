package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52075c;
import p226f1.InterfaceC26241c;
import p396l2.C42773v;
import p724x1.TextStyle;

/* compiled from: AutoSizeText.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0015²\u0006\u000e\u0010\u0011\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "Lcq1/t;", "extendedEGDSTextStyle", "Lx1/v0;", "style", "", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcq1/t;Lx1/v0;Landroidx/compose/runtime/a;II)V", "Lmd3/c;", "egdsTextTheme", "Landroidx/compose/ui/graphics/Color;", "n", "(Lmd3/c;Landroidx/compose/runtime/a;I)J", "Ll2/v;", "shrunkFontSize", "", "textFits", "readyToDraw", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cq1.d */
/* loaded from: classes18.dex */
public final class C20457d {

    /* compiled from: AutoSizeText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cq1.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70298a;

        static {
            int[] iArr = new int[EnumC52075c.values().length];
            try {
                iArr[EnumC52075c.f208134e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC52075c.f208135f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC52075c.f208136g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC52075c.f208137h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC52075c.f208138i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC52075c.f208139j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC52075c.f208140k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC52075c.f208141l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC52075c.f208142m.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC52075c.f208143n.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f70298a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a3  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m59668d(@org.jetbrains.annotations.NotNull final java.lang.String r32, androidx.compose.p019ui.Modifier r33, kotlin.ExtendedEGDSTextStyle r34, p724x1.TextStyle r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C20457d.m59668d(java.lang.String, androidx.compose.ui.Modifier, cq1.t, x1.v0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final long m59669e(InterfaceC53449i1<C42773v> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: f */
    public static final Unit m59670f(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC26241c drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        if (m59676l(interfaceC53449i1) && m59674j(interfaceC53449i12)) {
            drawWithContent.mo77875z0();
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m59671g(kotlin.ExtendedEGDSTextStyle r6, long r7, kotlin.InterfaceC53449i1 r9, kotlin.InterfaceC53449i1 r10, kotlin.InterfaceC53449i1 r11, p724x1.TextLayoutResult r12) {
        /*
            java.lang.String r0 = "textLayoutResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r0 = r12.m257695f()
            r1 = 1
            if (r0 != 0) goto L15
            boolean r12 = r12.m257696g()
            if (r12 == 0) goto L13
            goto L15
        L13:
            r12 = 0
            goto L16
        L15:
            r12 = r1
        L16:
            if (r12 == 0) goto L30
            long r2 = m59669e(r9)
            p396l2.C42774w.m134872b(r2)
            long r4 = p396l2.C42773v.m134864f(r2)
            float r0 = p396l2.C42773v.m134866h(r2)
            r2 = 1063675494(0x3f666666, float:0.9)
            float r0 = r0 * r2
            long r2 = p396l2.C42774w.m134879i(r4, r0)
            goto L34
        L30:
            long r2 = m59669e(r9)
        L34:
            r0 = r12 ^ 1
            m59675k(r10, r0)
            boolean r10 = m59674j(r10)
            if (r10 == 0) goto L42
            m59677m(r11, r1)
        L42:
            if (r12 != 0) goto L6f
            long r10 = r6.getMaxFontSize()
            l2.v r6 = p396l2.C42773v.m134860b(r10)
            long r10 = r6.getPackedValue()
            boolean r10 = p396l2.C42774w.m134877g(r10)
            if (r10 != 0) goto L57
            goto L58
        L57:
            r6 = 0
        L58:
            if (r6 == 0) goto L5e
            long r7 = r6.getPackedValue()
        L5e:
            p396l2.C42774w.m134873c(r2, r7)
            float r6 = p396l2.C42773v.m134866h(r2)
            float r7 = p396l2.C42773v.m134866h(r7)
            int r6 = java.lang.Float.compare(r6, r7)
            if (r6 <= 0) goto L72
        L6f:
            m59673i(r9, r2)
        L72:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C20457d.m59671g(cq1.t, long, n0.i1, n0.i1, n0.i1, x1.o0):kotlin.Unit");
    }

    /* renamed from: h */
    public static final Unit m59672h(String str, Modifier modifier, ExtendedEGDSTextStyle extendedEGDSTextStyle, TextStyle textStyle, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m59668d(str, modifier, extendedEGDSTextStyle, textStyle, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m59673i(InterfaceC53449i1<C42773v> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C42773v.m134860b(j14));
    }

    /* renamed from: j */
    public static final boolean m59674j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m59675k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final boolean m59676l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final void m59677m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final long m59678n(EnumC52075c enumC52075c, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46993Jo;
        interfaceC3048a.mo12271u(1974885760);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1974885760, i14, -1, "com.eg.shareduicomponents.common.composable.getColor (AutoSizeText.kt:102)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        switch (a.f70298a[enumC52075c.ordinal()]) {
            case 1:
                interfaceC3048a.mo12271u(-1112096628);
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
                jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46993Jo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 2:
                interfaceC3048a.mo12271u(-1112033140);
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
                jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46993Jo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 3:
                interfaceC3048a.mo12271u(-1111969683);
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPositive()) : null;
                jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46967Io(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 4:
                interfaceC3048a.mo12271u(-1111907187);
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
                jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46941Ho(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 5:
                interfaceC3048a.mo12271u(-1282791649);
                jM46993Jo = C18516a.f60310a.m46889Fo(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
                break;
            case 6:
                interfaceC3048a.mo12271u(-1282789787);
                jM46993Jo = C18516a.f60310a.m46811Co(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
                break;
            case 7:
                interfaceC3048a.mo12271u(-1111731386);
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
                jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46837Do(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 8:
                interfaceC3048a.mo12271u(-1111658257);
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnOverlay()) : null;
                jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46863Eo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 9:
                interfaceC3048a.mo12271u(-1111597652);
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
                jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46993Jo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            case 10:
                interfaceC3048a.mo12271u(-1111533048);
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
                jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46915Go(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
                break;
            default:
                interfaceC3048a.mo12271u(-1282800798);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46993Jo;
    }
}
