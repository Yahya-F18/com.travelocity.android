package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p226f1.InterfaceC26241c;
import p307i2.C33520k;
import p396l2.C42759h;
import p724x1.TextLayoutResult;

/* compiled from: ResponsiveText.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aU\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0017²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", TextNodeElement.JSON_PROPERTY_TEXT, "Ltp1/d;", "fontSizeRange", "Lc2/d0;", "fontWeight", "Li2/j;", "textAlign", "Li2/k;", "textDecoration", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "maxLines", "", "d", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ltp1/d;Lc2/d0;ILi2/k;IILandroidx/compose/runtime/a;II)V", "", OTUXParamsKeys.OT_UX_FONT_SIZE, "", "readyToDraw", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tp1.b1 */
/* loaded from: classes18.dex */
public final class C73845b1 {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232926d(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, @org.jetbrains.annotations.NotNull final kotlin.FontSizeRange r29, @org.jetbrains.annotations.NotNull final kotlin.FontWeight r30, final int r31, p307i2.C33520k r32, final int r33, int r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C73845b1.m232926d(androidx.compose.ui.Modifier, java.lang.String, tp1.d, c2.d0, int, i2.k, int, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final float m232927e(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: f */
    public static final Unit m232928f(Modifier modifier, String str, FontSizeRange fontSizeRange, FontWeight fontWeight, int i14, C33520k c33520k, int i15, int i16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m232926d(modifier, str, fontSizeRange, fontWeight, i14, c33520k, i15, i16, interfaceC3048a, C53512x1.m167679a(i17 | 1), i18);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m232929g(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: h */
    public static final boolean m232930h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: i */
    public static final void m232931i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final Unit m232932j(InterfaceC53449i1 interfaceC53449i1, InterfaceC26241c drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        if (m232930h(interfaceC53449i1)) {
            drawWithContent.mo77875z0();
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m232933k(boolean z14, FontSizeRange fontSizeRange, InterfaceC53429e1 interfaceC53429e1, InterfaceC53449i1 interfaceC53449i1, TextLayoutResult layoutResult) {
        Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
        if (z14) {
            m232929g(interfaceC53429e1, C42759h.m134762p(fontSizeRange.getMin() + C42759h.m134762p(C42759h.m134762p(fontSizeRange.getMax() - fontSizeRange.getMin()) / 2)));
            m232931i(interfaceC53449i1, true);
        } else if (!m232930h(interfaceC53449i1) && C42759h.m134764r(fontSizeRange.getMin(), fontSizeRange.getMax())) {
            m232929g(interfaceC53429e1, fontSizeRange.getMin());
            m232931i(interfaceC53449i1, true);
        } else if (m232930h(interfaceC53449i1) || !layoutResult.m257695f()) {
            m232931i(interfaceC53449i1, true);
        } else {
            float fM232927e = m232927e(interfaceC53429e1) * 0.9f;
            if (fM232927e <= fontSizeRange.getMin()) {
                m232929g(interfaceC53429e1, fontSizeRange.getMin());
                m232931i(interfaceC53449i1, true);
            } else {
                m232929g(interfaceC53429e1, fM232927e);
            }
        }
        return Unit.f159932a;
    }
}
