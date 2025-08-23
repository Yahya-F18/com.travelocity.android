package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import n10.EgdsSearchFormLocationField;
import p396l2.C42759h;
import p396l2.C42769r;

/* compiled from: LocationField.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aM\u0010\f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lkotlin/Function0;", "", "onClick", "Ln10/a;", "locationField", "", "errorMessage", "Landroidx/compose/ui/Modifier;", "modifier", "", "usePlaceholder", "switchLabelToPlaceholder", "d", "(Lkotlin/jvm/functions/Function0;Ln10/a;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fp2.h, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90407h {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0155 A[PHI: r7
  0x0155: PHI (r7v12 java.lang.String) = (r7v4 java.lang.String), (r7v14 java.lang.String) binds: [B:105:0x015d, B:100:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82683d(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, final n10.EgdsSearchFormLocationField r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, androidx.compose.p019ui.Modifier r28, boolean r29, boolean r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90407h.m82683d(kotlin.jvm.functions.Function0, n10.a, java.lang.String, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m82684e(InterfaceC53449i1 interfaceC53449i1, EgdsSearchFormLocationField egdsSearchFormLocationField, C42769r c42769r) {
        String value = egdsSearchFormLocationField != null ? egdsSearchFormLocationField.getValue() : null;
        if (value == null) {
            value = "";
        }
        interfaceC53449i1.setValue(value);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m82685f(int i14, EgdsSearchFormLocationField egdsSearchFormLocationField, InterfaceC53449i1 interfaceC53449i1, int i15, C42759h c42759h, C42759h c42759h2) {
        if (i15 == 0) {
            return Unit.f159932a;
        }
        int iM134769v = (int) (c42759h2.m134769v() / C42759h.m134762p(c42759h.m134769v() / i15));
        int iM123969g = C41123b.m123969g(iM134769v - i14, 0);
        String value = egdsSearchFormLocationField != null ? egdsSearchFormLocationField.getValue() : null;
        if (value == null) {
            value = "";
        }
        if (iM134769v < i14 || value.length() <= iM123969g) {
            interfaceC53449i1.setValue(value);
        } else {
            String strSubstring = value.substring(0, iM123969g);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            interfaceC53449i1.setValue(strSubstring + "...");
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m82686g(Function0 function0, EgdsSearchFormLocationField egdsSearchFormLocationField, String str, Modifier modifier, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82683d(function0, egdsSearchFormLocationField, str, modifier, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
