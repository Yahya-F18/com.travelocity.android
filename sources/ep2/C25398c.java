package ep2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18432h;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wb3.EnumC79141d;

/* compiled from: ErrorSummaryField.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aQ\u0010\u000e\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/i1;", "", "showErrorMessage", "", "header", "Landroidx/compose/ui/focus/y;", "accessibilityFocusRequester", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Lkotlin/Function0;", "", "onShowError", "d", "(Ln0/i1;Ljava/lang/String;Landroidx/compose/ui/focus/y;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ep2.c */
/* loaded from: classes2.dex */
public final class C25398c {
    /* renamed from: c */
    public static final void m75321c(@NotNull final String header, Modifier modifier, C3143y c3143y, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        C3143y c3143y2;
        final Modifier modifier2;
        final C3143y c3143y3;
        Intrinsics.checkNotNullParameter(header, "header");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2119018068);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(header) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c3143y) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            c3143y3 = c3143y;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(148862965);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C3143y();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                c3143y2 = (C3143y) objMo12199O;
            } else {
                c3143y2 = c3143y;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2119018068, i16, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.error.ErrorSummaryField (ErrorSummaryField.kt:68)");
            }
            if (header.length() > 0) {
                C18432h.m45947j(C3519q2.m15206a(FocusableKt.m6657c(C3144z.m13102a(C2043r1.m7573h(modifier3, 0.0f, 1, null), c3143y2), false, null, 3, null), "ErrorSummary"), null, header, null, null, null, EnumC79141d.f325973f, interfaceC3048aMo12172C, ((i16 << 6) & 896) | 1572864, 58);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            c3143y3 = c3143y2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ep2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25398c.m75324f(header, modifier2, c3143y3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    @android.annotation.SuppressLint({"ServiceCast"})
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75322d(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r16, final java.lang.String r17, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.focus.C3143y r18, androidx.compose.p019ui.Modifier r19, androidx.compose.foundation.layout.InterfaceC2006f1 r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ep2.C25398c.m75322d(n0.i1, java.lang.String, androidx.compose.ui.focus.y, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m75323e(InterfaceC53449i1 interfaceC53449i1, String str, C3143y c3143y, Modifier modifier, InterfaceC2006f1 interfaceC2006f1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75322d(interfaceC53449i1, str, c3143y, modifier, interfaceC2006f1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m75324f(String str, Modifier modifier, C3143y c3143y, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75321c(str, modifier, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
