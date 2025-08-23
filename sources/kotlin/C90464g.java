package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: ProductSelectorWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lkotlin/Function1;", "Lzp2/e;", "", "content", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "b", "(Lkotlin/jvm/functions/Function3;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zp2.g, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90464g {
    /* renamed from: b */
    public static final void m277437b(@NotNull final Function3<? super AbstractC88164e, ? super InterfaceC3048a, ? super Integer, Unit> content, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final EnumC76865f enumC76865f2;
        final EnumC81214a enumC81214a2;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-596504785);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC81214a) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC76865f) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            enumC81214a2 = enumC81214a;
            enumC76865f2 = enumC76865f;
        } else {
            EnumC81214a enumC81214a3 = i17 != 0 ? EnumC81214a.f335355e : enumC81214a;
            EnumC76865f enumC76865f3 = i18 != 0 ? EnumC76865f.f311914f : enumC76865f;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-596504785, i16, -1, "com.eg.shareduicomponents.searchtools.forms.lob.ProductSelectorWrapper (ProductSelectorWrapper.kt:27)");
            }
            int i19 = (i16 & 1008) | ((i16 << 24) & 234881024);
            EnumC81214a enumC81214a4 = enumC81214a3;
            EnumC76865f enumC76865f4 = enumC76865f3;
            C88168i.m277440b(null, enumC81214a4, enumC76865f4, null, false, null, null, null, content, interfaceC3048aMo12172C, i19, 249);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            enumC76865f2 = enumC76865f4;
            enumC81214a2 = enumC81214a4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zp2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90464g.m277438c(content, enumC81214a2, enumC76865f2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m277438c(Function3 function3, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277437b(function3, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
