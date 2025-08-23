package se2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd2.C6419d;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import fd2.AbstractC27003b0;
import kd3.AbstractC40124b;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p723x0.C81225c;
import vq1.C78228k;

/* compiled from: RegionSearchCarousel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aD\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000f²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcd2/n1$j;", "item", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lcd2/n1$j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "lastHeightDp", "maxHeightDp", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: se2.g */
/* loaded from: classes19.dex */
public final class C68618g {
    /* renamed from: f */
    public static final void m214550f(Modifier modifier, @NotNull final AbstractC7937n1.j item, @NotNull final Function1<? super AbstractC7918j1, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-941699799);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(item) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-941699799, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.regionsearch.RegionSearchCarousel (RegionSearchCarousel.kt:24)");
            }
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            boolean z14 = false;
            Object[] objArr = new Object[0];
            String strValueOf = String.valueOf(item.hashCode());
            interfaceC3048aMo12172C.mo12271u(-135703883);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: se2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68618g.m214551g();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) C81225c.m256795d(objArr, null, strValueOf, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 2);
            Object[] objArr2 = new Object[0];
            String strValueOf2 = String.valueOf(item.hashCode());
            interfaceC3048aMo12172C.mo12271u(-135700715);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: se2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68618g.m214557m();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) C81225c.m256795d(objArr2, null, strValueOf2, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 2);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-135697353);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC42755d) | interfaceC3048aMo12172C.mo12268t(interfaceC53434f1) | interfaceC3048aMo12172C.mo12268t(interfaceC53434f12);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: se2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68618g.m214552h(interfaceC42755d, interfaceC53434f1, interfaceC53434f12, (C42769r) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(companion2, (Function1) objMo12199O3);
            int iM214558n = m214558n(interfaceC53434f12);
            int iM214555k = m214555k(interfaceC53434f1);
            if (1 <= iM214555k && iM214555k < iM214558n) {
                z14 = true;
            }
            interfaceC3048aMo12172C.mo12271u(-135688779);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53434f1);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: se2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68618g.m214553i(interfaceC53434f1, (Modifier) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierThen = modifier4.then(C78228k.m245701d(modifierM14163a, z14, (Function1) objMo12199O4));
            Modifier modifier5 = modifier4;
            C6419d.m27887c(modifierThen, item, AbstractC40124b.l.f156141f, AbstractC27003b0.c.f99005g, interaction, interfaceC3048aMo12172C, (i16 & 112) | 3072 | (AbstractC40124b.l.f156144i << 6) | ((i16 << 6) & 57344), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: se2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68618g.m214554j(modifier3, item, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final InterfaceC53434f1 m214551g() {
        return C53473n2.m167575a(0);
    }

    /* renamed from: h */
    public static final Unit m214552h(InterfaceC42755d interfaceC42755d, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, C42769r c42769r) {
        m214556l(interfaceC53434f1, (int) interfaceC42755d.mo6764w(C42769r.m134845f(c42769r.getPackedValue())));
        if (m214555k(interfaceC53434f1) > m214558n(interfaceC53434f12)) {
            m214559o(interfaceC53434f12, m214555k(interfaceC53434f1));
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Modifier m214553i(InterfaceC53434f1 interfaceC53434f1, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(m214555k(interfaceC53434f1)));
    }

    /* renamed from: j */
    public static final Unit m214554j(Modifier modifier, AbstractC7937n1.j jVar, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214550f(modifier, jVar, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final int m214555k(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: l */
    public static final void m214556l(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: m */
    public static final InterfaceC53434f1 m214557m() {
        return C53473n2.m167575a(0);
    }

    /* renamed from: n */
    public static final int m214558n(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: o */
    public static final void m214559o(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }
}
