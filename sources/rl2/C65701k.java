package rl2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import p182dl.ProductAmenitiesQuery;
import sl2.AbstractC69301z;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: ProductAmenities.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aM\u0010\u0011\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aM\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ldl/a$c;", "state", "", "n", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "result", "Lrl2/l;", "productAmenitiesViewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/jx2;", "productIdentifier", "Lkotlin/Function1;", "Lrl2/d;", "productAmenitiesInteraction", "h", "(Luz2/d;Lrl2/l;Landroidx/compose/ui/Modifier;Lmd0/jx2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ldl/a$a;", "data", "productIdentifierInput", "g", "(Landroidx/compose/ui/Modifier;Ldl/a$a;Lmd0/jx2;Lrl2/l;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rl2.k */
/* loaded from: classes2.dex */
public final class C65701k {
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0171  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205892g(androidx.compose.p019ui.Modifier r17, final p182dl.ProductAmenitiesQuery.Amenities r18, md0.ProductIdentifierInput r19, @org.jetbrains.annotations.NotNull final rl2.C65702l r20, kotlin.jvm.functions.Function1<? super rl2.AbstractC65694d, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rl2.C65701k.m205892g(androidx.compose.ui.Modifier, dl.a$a, md0.jx2, rl2.l, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205893h(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p182dl.ProductAmenitiesQuery.Data> r14, @org.jetbrains.annotations.NotNull final rl2.C65702l r15, androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r17, kotlin.jvm.functions.Function1<? super rl2.AbstractC65694d, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rl2.C65701k.m205893h(uz2.d, rl2.l, androidx.compose.ui.Modifier, md0.jx2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m205894i(AbstractC65694d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m205895j(AbstractC76863d abstractC76863d, C65702l c65702l, Modifier modifier, ProductIdentifierInput productIdentifierInput, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205893h(abstractC76863d, c65702l, modifier, productIdentifierInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m205896k(AbstractC65694d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m205897l(C65702l c65702l, InterfaceC74590v interfaceC74590v, Function1 function1, AbstractC69301z interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        c65702l.m205902p3(interaction, interfaceC74590v, function1);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m205898m(Modifier modifier, ProductAmenitiesQuery.Amenities amenities, ProductIdentifierInput productIdentifierInput, C65702l c65702l, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205892g(modifier, amenities, productIdentifierInput, c65702l, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m205899n(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ProductAmenitiesQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1442854859);
        if ((i14 & 1) == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1442854859, i14, -1, "com.eg.shareduicomponents.product.amenities.ProductAmenitiesPageView (ProductAmenities.kt:41)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rl2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65701k.m205900o(state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m205900o(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205899n(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
