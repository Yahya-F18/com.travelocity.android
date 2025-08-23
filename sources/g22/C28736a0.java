package g22;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import gq1.C30572q;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import y12.ImagesList;

/* compiled from: ImagesCarousel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Ly12/c0;", "items", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.a0 */
/* loaded from: classes19.dex */
public final class C28736a0 {

    /* compiled from: ImagesCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g22.a0$a */
    public static final class a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f106658d;

        /* renamed from: e */
        public final /* synthetic */ List<ImagesList> f106659e;

        public a(Modifier modifier, List<ImagesList> list) {
            this.f106658d = modifier;
            this.f106659e = list;
        }

        /* renamed from: a */
        public final void m85677a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            InterfaceC3048a interfaceC3048a2;
            int i16;
            if ((i15 & 6) == 0) {
                interfaceC3048a2 = interfaceC3048a;
                i16 = i15 | (interfaceC3048a2.mo12283y(i14) ? 4 : 2);
            } else {
                interfaceC3048a2 = interfaceC3048a;
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1262547949, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ImagesCarousel.<anonymous> (ImagesCarousel.kt:27)");
            }
            C18399a0.m45666b(new AbstractC62206h.Remote(this.f106659e.get(i14).getUrl(), false, null, false, 14, null), C2043r1.m7563G(this.f106658d, null, false, 3, null), this.f106659e.get(i14).getDescription(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), null, new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1769472, 0, 8080);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m85677a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    @Deprecated
    /* renamed from: c */
    public static final void m85674c(Modifier modifier, @NotNull final List<ImagesList> items, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1932267146);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(items) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1932267146, i18, -1, "com.eg.shareduicomponents.fastTrack.ui.views.ImagesCarousel (ImagesCarousel.kt:22)");
            }
            interfaceC3048aMo12172C.mo12271u(1277126433);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(items);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: g22.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C28736a0.m85675d(items));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier2 = modifier3;
            C30572q.m91250d(C2275a0.m8532k(0, 0.0f, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 3), modifier2, null, false, false, false, false, null, null, null, null, C76975c.m241308e(1262547949, true, new a(modifier3, items), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i18 << 3) & 112, 48, 2044);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28736a0.m85676e(modifier2, items, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final int m85675d(List list) {
        return list.size();
    }

    /* renamed from: e */
    public static final Unit m85676e(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85674c(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
