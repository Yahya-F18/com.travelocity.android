package yj2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bq1.C6871q;
import bq1.EnumC6872r;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.AbstractC21841u;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.g10;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import sb3.EnumC68177b;
import sb3.EnumC68178c;

/* compiled from: PackageUiClientIllustrationCard.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldh1/u$h;", "data", "", "b", "(Landroidx/compose/ui/Modifier;Ldh1/u$h;Landroidx/compose/runtime/a;II)V", "Lmd0/g10;", "Lbq1/r;", "e", "(Lmd0/g10;)Lbq1/r;", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yj2.b */
/* loaded from: classes2.dex */
public final class C85605b {

    /* compiled from: PackageUiClientIllustrationCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yj2.b$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC21841u.PackageUiClientIllustrationCard f353153d;

        public a(AbstractC21841u.PackageUiClientIllustrationCard packageUiClientIllustrationCard) {
            this.f353153d = packageUiClientIllustrationCard;
        }

        /* renamed from: a */
        public final void m268909a(InterfaceC2006f1 cardPadding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(cardPadding, "cardPadding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(cardPadding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1468648013, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.illustrationCard.PackageUiClientIllustrationCard.<anonymous> (PackageUiClientIllustrationCard.kt:42)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, cardPadding);
            AbstractC21841u.PackageUiClientIllustrationCard packageUiClientIllustrationCard = this.f353153d;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C6871q.m29550d(C1998d1.m7352o(C2044s.f10280a.mo7548c(companion, companion2.m12804g()), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48183J4(interfaceC3048a, C18518c.f60318b), 7, null), C85605b.m268908e(packageUiClientIllustrationCard.getIllustration()), interfaceC3048a, 0, 0);
            String heading = packageUiClientIllustrationCard.getHeading();
            interfaceC3048a.mo12271u(321107843);
            if (heading != null) {
                C18465v0.m46468a(heading, new AbstractC52073a.c(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m268909a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PackageUiClientIllustrationCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yj2.b$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f353154a;

        static {
            int[] iArr = new int[g10.values().length];
            try {
                iArr[g10.f191405g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g10.f191406h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f353154a = iArr;
        }
    }

    /* renamed from: b */
    public static final void m268905b(Modifier modifier, @NotNull final AbstractC21841u.PackageUiClientIllustrationCard data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(555685361);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(555685361, i16, -1, "com.eg.shareduicomponents.packages.packageSearch.illustrationCard.PackageUiClientIllustrationCard (PackageUiClientIllustrationCard.kt:31)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7555a(C2043r1.m7573h(modifier4, 0.0f, 1, null), EnumC2048t0.Min), "PackageUiClientIllustrationCard");
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            modifier3 = modifier4;
            C18436j.m46020j(true, C1998d1.m7352o(modifierM15206a, c18518c.m48215N4(interfaceC3048aMo12172C, i18), c18518c.m48183J4(interfaceC3048aMo12172C, i18), c18518c.m48215N4(interfaceC3048aMo12172C, i18), 0.0f, 8, null), null, EnumC68177b.f272714f, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(-1468648013, true, new a(data), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 27654, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yj2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85605b.m268906c(modifier3, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m268906c(Modifier modifier, AbstractC21841u.PackageUiClientIllustrationCard packageUiClientIllustrationCard, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268905b(modifier, packageUiClientIllustrationCard, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final EnumC6872r m268908e(g10 g10Var) {
        int i14 = b.f353154a[g10Var.ordinal()];
        if (i14 == 1) {
            return EnumC6872r.f35861g;
        }
        if (i14 == 2) {
            return EnumC6872r.f35863i;
        }
        throw new NoWhenBranchMatchedException();
    }
}
