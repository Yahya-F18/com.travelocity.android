package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import io.ably.lib.transport.Defaults;
import ke.ClientSideAnalytics;
import ko2.C41022c;
import ko2.C41024e;
import ko2.C41027h;
import ko2.EnumC41023d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p307i2.C33519j;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import re.EGDSOverlayButtonFragment;
import re.LoyaltyAnonymousOnboardingScreenFragment;
import re.LoyaltyInitialOnboardingButtonActionFragment;
import re.UIPrimaryButtonFragment;
import re.UITertiaryButtonFragment;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;

/* compiled from: LoyaltyAnonymousOnboardingPreSignInScreen.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a;\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a;\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u000b\u001a1\u0010\u0012\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lre/kz;", "data", "Lkotlin/Function0;", "", "onPrimaryButtonClicked", "onDismissIconClicked", "x", "(Lre/kz;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "B", "(Lre/kz;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "D", Defaults.ABLY_VERSION_PARAM, "(Lre/kz;Landroidx/compose/runtime/a;I)V", "F", "n", "Landroidx/compose/foundation/layout/k;", "r", "(Landroidx/compose/foundation/layout/k;Lre/kz;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jo2.n */
/* loaded from: classes2.dex */
public final class C37683n {

    /* compiled from: LoyaltyAnonymousOnboardingPreSignInScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jo2.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC41023d f144548d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyAnonymousOnboardingScreenFragment f144549e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f144550f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f144551g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f144552h;

        public a(EnumC41023d enumC41023d, LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function0<Unit> function02) {
            this.f144548d = enumC41023d;
            this.f144549e = loyaltyAnonymousOnboardingScreenFragment;
            this.f144550f = interfaceC74590v;
            this.f144551g = function0;
            this.f144552h = function02;
        }

        /* renamed from: a */
        public final void m112739a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(670406534, i14, -1, "com.eg.shareduicomponents.rowonboarding.LoyaltyAnonymousOnboardingPreSignInScreen.<anonymous> (LoyaltyAnonymousOnboardingPreSignInScreen.kt:61)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), null, 2, null), "PreSignInParentView");
            EnumC41023d enumC41023d = this.f144548d;
            LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment = this.f144549e;
            InterfaceC74590v interfaceC74590v = this.f144550f;
            Function0<Unit> function0 = this.f144551g;
            Function0<Unit> function02 = this.f144552h;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (enumC41023d == EnumC41023d.f159817f) {
                interfaceC3048a.mo12271u(676465573);
                interfaceC3048a2 = interfaceC3048a;
                C37683n.m112706D(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12271u(676575685);
                C37683n.m112704B(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            }
            C37683n.m112730r(c2024l, loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function02, interfaceC3048a2, 6);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m112739a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyAnonymousOnboardingPreSignInScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.n$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f144553a;

        static {
            int[] iArr = new int[EnumC41023d.values().length];
            try {
                iArr[EnumC41023d.f159816e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC41023d.f159817f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f144553a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m112703A(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m112736x(loyaltyAnonymousOnboardingScreenFragment, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m112704B(final LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        int i16;
        int i17;
        Modifier modifierM6667f;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1340332004);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 32 : 16;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 384) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 256 : 128;
        } else {
            function03 = function0;
        }
        if ((i14 & 3072) == 0) {
            function04 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 2048 : 1024;
        } else {
            function04 = function02;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1340332004, i15, -1, "com.eg.shareduicomponents.rowonboarding.ShowOnePane (LoyaltyAnonymousOnboardingPreSignInScreen.kt:90)");
            }
            EnumC41023d enumC41023dM122892a = C41024e.m122892a(interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i18 = i15 & 14;
            m112734v(loyaltyAnonymousOnboardingScreenFragment, interfaceC3048aMo12172C, i18);
            if (enumC41023dM122892a == EnumC41023d.f159815d) {
                interfaceC3048aMo12172C.mo12271u(-1930374168);
                i16 = i18;
                Modifier modifierM6667f2 = ScrollKt.m6667f(companion, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
                interfaceC3048aMo12172C.mo12262r();
                modifierM6667f = modifierM6667f2;
                i17 = 0;
            } else {
                i16 = i18;
                interfaceC3048aMo12172C.mo12271u(-1930266908);
                Modifier modifierMo7548c = c2044s.mo7548c(C2043r1.m7559C(companion, 0.0f, C42759h.m134762p(600), 1, null), companion2.m12804g());
                i17 = 0;
                modifierM6667f = ScrollKt.m6667f(modifierMo7548c, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
                interfaceC3048aMo12172C.mo12262r();
            }
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, i17);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            m112708F(loyaltyAnonymousOnboardingScreenFragment, interfaceC3048aMo12172C, i16);
            m112726n(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v2, function03, function04, interfaceC3048aMo12172C, i15 & 8190);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37683n.m112705C(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m112705C(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112704B(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m112706D(final LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1210564162);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 32 : 16;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 384) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 256 : 128;
        } else {
            function03 = function0;
        }
        if ((i14 & 3072) == 0) {
            function04 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 2048 : 1024;
        } else {
            function04 = function02;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1210564162, i15, -1, "com.eg.shareduicomponents.rowonboarding.ShowTwoPane (LoyaltyAnonymousOnboardingPreSignInScreen.kt:119)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = i15 & 14;
            m112734v(loyaltyAnonymousOnboardingScreenFragment, interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierMo7513c = c2038p1.mo7513c(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), companion2.m12806i());
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            Modifier modifierM6667f = ScrollKt.m6667f(c2044s.mo7548c(C2043r1.m7559C(companion, 0.0f, C42759h.m134762p(600), 1, null), companion2.m12804g()), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            m112708F(loyaltyAnonymousOnboardingScreenFragment, interfaceC3048aMo12172C, i16);
            m112726n(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v2, function03, function04, interfaceC3048aMo12172C, i15 & 8190);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37683n.m112707E(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m112707E(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112706D(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m112708F(final LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48152F5;
        float fM48128C5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1355602560);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1355602560, i15, -1, "com.eg.shareduicomponents.rowonboarding.TextSection (LoyaltyAnonymousOnboardingPreSignInScreen.kt:171)");
            }
            EnumC41023d enumC41023dM122892a = C41024e.m122892a(interfaceC3048aMo12172C, 0);
            EnumC41023d enumC41023d = EnumC41023d.f159815d;
            if (enumC41023dM122892a == enumC41023d) {
                interfaceC3048aMo12172C.mo12271u(1484219711);
                fM48152F5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1484261375);
                fM48152F5 = C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            float f14 = fM48152F5;
            String title = loyaltyAnonymousOnboardingScreenFragment.getTitle();
            AbstractC52073a fVar = enumC41023dM122892a == enumC41023d ? new AbstractC52073a.f(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99528d(), null, 10, null) : new AbstractC52073a.g(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99528d(), null, 10, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(title, fVar, C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion, f14, c18518c.m48152F5(interfaceC3048aMo12172C, i16), f14, 0.0f, 8, null), 0.0f, 1, null), "PreSignInTitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            String str = (String) CollectionsKt.m123361v0(loyaltyAnonymousOnboardingScreenFragment.m201351e());
            AbstractC52073a.d dVar = new AbstractC52073a.d(null, null, C33519j.INSTANCE.m99528d(), null, 11, null);
            if (enumC41023dM122892a == enumC41023d) {
                interfaceC3048aMo12172C.mo12271u(-90636312);
                fM48128C5 = c18518c.m48112A5(interfaceC3048aMo12172C, i16);
            } else {
                interfaceC3048aMo12172C.mo12271u(-90635480);
                fM48128C5 = c18518c.m48128C5(interfaceC3048aMo12172C, i16);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, dVar, C3519q2.m15206a(C1998d1.m7352o(companion, f14, fM48128C5, f14, 0.0f, 8, null), "PreSignInSubtitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37683n.m112709G(loyaltyAnonymousOnboardingScreenFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m112709G(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112708F(loyaltyAnonymousOnboardingScreenFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m112726n(final LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LoyaltyAnonymousOnboardingScreenFragment.Button1 button;
        UITertiaryButtonFragment uITertiaryButtonFragment;
        String accessibility;
        LoyaltyAnonymousOnboardingScreenFragment.Button1 button2;
        UITertiaryButtonFragment uITertiaryButtonFragment2;
        String primary;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2131232638);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2131232638, i16, -1, "com.eg.shareduicomponents.rowonboarding.ButtonSection (LoyaltyAnonymousOnboardingPreSignInScreen.kt:212)");
            }
            UIPrimaryButtonFragment uIPrimaryButtonFragment = loyaltyAnonymousOnboardingScreenFragment.getPrimaryButton().getButton().getUIPrimaryButtonFragment();
            String primary2 = uIPrimaryButtonFragment != null ? uIPrimaryButtonFragment.getPrimary() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48152F5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48152F5(interfaceC3048aMo12172C, i17)), "PreSignInPrimaryButton");
            interfaceC3048aMo12172C.mo12271u(219699079);
            boolean zMo12203Q = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jo2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C37683n.m112727o(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C41027h.m122895c(modifierM15206a, primary2, false, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 4);
            LoyaltyAnonymousOnboardingScreenFragment.DismissTertiaryButton dismissTertiaryButton = loyaltyAnonymousOnboardingScreenFragment.getDismissTertiaryButton();
            String str = (dismissTertiaryButton == null || (button2 = dismissTertiaryButton.getButton()) == null || (uITertiaryButtonFragment2 = button2.getUITertiaryButtonFragment()) == null || (primary = uITertiaryButtonFragment2.getPrimary()) == null) ? "" : primary;
            LoyaltyAnonymousOnboardingScreenFragment.DismissTertiaryButton dismissTertiaryButton2 = loyaltyAnonymousOnboardingScreenFragment.getDismissTertiaryButton();
            String str2 = (dismissTertiaryButton2 == null || (button = dismissTertiaryButton2.getButton()) == null || (uITertiaryButtonFragment = button.getUITertiaryButtonFragment()) == null || (accessibility = uITertiaryButtonFragment.getAccessibility()) == null) ? "" : accessibility;
            if (str.length() > 0) {
                AbstractC72106j.c cVar = new AbstractC72106j.c(str, EnumC72105i.f289077h, false, false, 0.0f, 0, str2, 60, null);
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 10, null), "PreSignInDismissLink");
                interfaceC3048aMo12172C.mo12271u(219729995);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i16 & 7168) == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: jo2.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C37683n.m112728p(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function02);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a2, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37683n.m112729q(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m112727o(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0) {
        String referrerId;
        String linkName;
        LoyaltyInitialOnboardingButtonActionFragment loyaltyInitialOnboardingButtonActionFragment;
        LoyaltyInitialOnboardingButtonActionFragment.OnUILinkAction onUILinkAction;
        LoyaltyAnonymousOnboardingScreenFragment.Action action = loyaltyAnonymousOnboardingScreenFragment.getPrimaryButton().getAction();
        LoyaltyInitialOnboardingButtonActionFragment.Analytics1 analytics = (action == null || (loyaltyInitialOnboardingButtonActionFragment = action.getLoyaltyInitialOnboardingButtonActionFragment()) == null || (onUILinkAction = loyaltyInitialOnboardingButtonActionFragment.getOnUILinkAction()) == null) ? null : onUILinkAction.getAnalytics();
        String str = "";
        if (analytics == null || (referrerId = analytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (analytics != null && (linkName = analytics.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m112728p(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0) {
        String referrerId;
        String linkName;
        LoyaltyAnonymousOnboardingScreenFragment.Action1 action;
        LoyaltyInitialOnboardingButtonActionFragment loyaltyInitialOnboardingButtonActionFragment;
        LoyaltyInitialOnboardingButtonActionFragment.OnEGDSDismissAction onEGDSDismissAction;
        LoyaltyAnonymousOnboardingScreenFragment.DismissTertiaryButton dismissTertiaryButton = loyaltyAnonymousOnboardingScreenFragment.getDismissTertiaryButton();
        LoyaltyInitialOnboardingButtonActionFragment.Analytics analytics = (dismissTertiaryButton == null || (action = dismissTertiaryButton.getAction()) == null || (loyaltyInitialOnboardingButtonActionFragment = action.getLoyaltyInitialOnboardingButtonActionFragment()) == null || (onEGDSDismissAction = loyaltyInitialOnboardingButtonActionFragment.getOnEGDSDismissAction()) == null) ? null : onEGDSDismissAction.getAnalytics();
        String str = "";
        if (analytics == null || (referrerId = analytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (analytics != null && (linkName = analytics.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m112729q(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112726n(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m112730r(final InterfaceC2021k interfaceC2021k, final LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LoyaltyAnonymousOnboardingScreenFragment.Button2 button;
        EGDSOverlayButtonFragment eGDSOverlayButtonFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-321915889);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-321915889, i15, -1, "com.eg.shareduicomponents.rowonboarding.CloseSection (LoyaltyAnonymousOnboardingPreSignInScreen.kt:276)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48476u4(interfaceC3048aMo12172C, i16) + c18518c.m48247R4(interfaceC3048aMo12172C, i16));
            LoyaltyAnonymousOnboardingScreenFragment.DismissButton dismissButton = loyaltyAnonymousOnboardingScreenFragment.getDismissButton();
            EGDSOverlayButtonFragment.Icon icon = (dismissButton == null || (button = dismissButton.getButton()) == null || (eGDSOverlayButtonFragment = button.getEGDSOverlayButtonFragment()) == null) ? null : eGDSOverlayButtonFragment.getIcon();
            if (icon != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                Modifier modifierM7352o = C1998d1.m7352o(interfaceC2021k.mo7508d(companion, companion2.m12812o()), c18518c.m48112A5(interfaceC3048aMo12172C, i16), fM134762p, 0.0f, 0.0f, 12, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "PreSignInDismissIcon");
                interfaceC3048aMo12172C.mo12271u(-1162252797);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion4.m12453a()) {
                    objMo12199O = new Function1() { // from class: jo2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C37683n.m112731s((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                interfaceC3048aMo12172C.mo12271u(-1162249931);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 7168) == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: jo2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C37683n.m112732t(loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C41022c.m122885c(modifierM241498f, (Function0) objMo12199O2, icon.getDescription(), interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37683n.m112733u(interfaceC2021k, loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m112731s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m112732t(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0) {
        String referrerId;
        String linkName;
        LoyaltyInitialOnboardingButtonActionFragment loyaltyInitialOnboardingButtonActionFragment;
        LoyaltyInitialOnboardingButtonActionFragment.OnEGDSDismissAction onEGDSDismissAction;
        LoyaltyAnonymousOnboardingScreenFragment.Action2 action = loyaltyAnonymousOnboardingScreenFragment.getDismissButton().getAction();
        LoyaltyInitialOnboardingButtonActionFragment.Analytics analytics = (action == null || (loyaltyInitialOnboardingButtonActionFragment = action.getLoyaltyInitialOnboardingButtonActionFragment()) == null || (onEGDSDismissAction = loyaltyInitialOnboardingButtonActionFragment.getOnEGDSDismissAction()) == null) ? null : onEGDSDismissAction.getAnalytics();
        String str = "";
        if (analytics == null || (referrerId = analytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (analytics != null && (linkName = analytics.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m112733u(InterfaceC2021k interfaceC2021k, LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112730r(interfaceC2021k, loyaltyAnonymousOnboardingScreenFragment, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m112734v(final LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2068258130);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyAnonymousOnboardingScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2068258130, i15, -1, "com.eg.shareduicomponents.rowonboarding.ImageSection (LoyaltyAnonymousOnboardingPreSignInScreen.kt:143)");
            }
            int i16 = b.f144553a[C41024e.m122892a(interfaceC3048aMo12172C, 0).ordinal()];
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(loyaltyAnonymousOnboardingScreenFragment.getHeroImage().getEGDSImageFragment().getUrl(), false, null, false, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "PreSignInImage"), loyaltyAnonymousOnboardingScreenFragment.getHeroImage().getEGDSImageFragment().getDescription(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), i16 != 1 ? i16 != 2 ? EnumC62199a.f247573j : EnumC62199a.f247576m : EnumC62199a.f247575l, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1572912, 0, 8096);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37683n.m112735w(loyaltyAnonymousOnboardingScreenFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m112735w(LoyaltyAnonymousOnboardingScreenFragment loyaltyAnonymousOnboardingScreenFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112734v(loyaltyAnonymousOnboardingScreenFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m112736x(@org.jetbrains.annotations.NotNull final re.LoyaltyAnonymousOnboardingScreenFragment r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C37683n.m112736x(re.kz, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m112737y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m112738z() {
        return Unit.f159932a;
    }
}
