package sl2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;

/* compiled from: SeeAllLink.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aM\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "linkText", "Lqr1/d;", "linkIcon", "", "useFallbackIcon", "Lkotlin/Function0;", "", "onLinkClicked", "h", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lqr1/d;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ltc3/i;", "linkSize", "onLinkClick", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ltc3/i;Lqr1/d;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "", "fallbackTrailingIcon", "Ltc3/j;", "k", "(Ljava/lang/String;Ltc3/i;Lqr1/d;ZILandroidx/compose/runtime/a;II)Ltc3/j;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sl2.x */
/* loaded from: classes2.dex */
public final class C69295x {
    /* JADX WARN: Removed duplicated region for block: B:104:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216502e(androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, tc3.EnumC72105i r16, final qr1.C62959d r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, boolean r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69295x.m216502e(androidx.compose.ui.Modifier, java.lang.String, tc3.i, qr1.d, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m216503f(Modifier modifier, String str, EnumC72105i enumC72105i, C62959d c62959d, Function0 function0, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216502e(modifier, str, enumC72105i, c62959d, function0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m216504g(Modifier modifier, String str, EnumC72105i enumC72105i, C62959d c62959d, Function0 function0, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216502e(modifier, str, enumC72105i, c62959d, function0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216505h(androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, qr1.C62959d r16, boolean r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl2.C69295x.m216505h(androidx.compose.ui.Modifier, java.lang.String, qr1.d, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m216506i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m216507j(Modifier modifier, String str, C62959d c62959d, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216505h(modifier, str, c62959d, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC72106j m216508k(@NotNull String linkText, @NotNull EnumC72105i linkSize, C62959d c62959d, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        AbstractC72106j dVar;
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(linkSize, "linkSize");
        interfaceC3048a.mo12271u(1397715824);
        int i17 = (i16 & 16) != 0 ? C18515R.drawable.icon__chevron_right : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1397715824, i15, -1, "com.eg.shareduicomponents.product.common.getLinkStyle (SeeAllLink.kt:72)");
        }
        if (z14 || c62959d != null) {
            dVar = new AbstractC72106j.d(linkText, linkSize, false, false, C62963h.m195970k(c62959d != null ? c62959d.getToken() : null, null, i17, interfaceC3048a, (i15 >> 6) & 896, 1), null, EnumC72099c.f289051e, 44, null);
        } else {
            dVar = new AbstractC72106j.c(linkText, linkSize, false, false, 0.0f, 0, null, EnumC72099c.f289051e, 124, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return dVar;
    }
}
