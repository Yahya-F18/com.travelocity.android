package qw1;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bv1.C7050p;
import com.appsflyer.AdRevenueScheme;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import ke.HttpURI;
import ke.UiBanner;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76888c1;
import kotlin.C88643b;
import kotlin.C88682o;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l60;
import org.jetbrains.annotations.NotNull;
import p222ey.ProfileCompletenessButton;
import p222ey.UniversalProfileCompletenessModulePrompt;
import p658v0.C76975c;
import p699wb.CreditCardAccountPlacementQuery;
import qw1.AbstractC63277x;
import qw1.C63271r;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import yv1.AbstractC86171a;
import yv1.AbstractC86175e;
import zs1.EnumC88500b;

/* compiled from: ProfileCompleteness.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00032\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u001c\u001a\u00020\u0007*\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Lqw1/t;", "profileCompletenessState", "Lwb/o$d;", "creditCardAccountPlacement", "Lkotlin/Function1;", "Lyv1/e;", "", "eventCallback", "p", "(Landroidx/compose/foundation/lazy/x;Lqw1/t;Lwb/o$d;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lqw1/x$b;", "prompt", "k", "(Landroidx/compose/ui/Modifier;Lqw1/x$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", AdRevenueScheme.PLACEMENT, "", "onLinkClick", "h", "(Landroidx/compose/ui/Modifier;Lwb/o$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/c;", "Lv/c1;", "", "visibleState", "Lkotlin/Function0;", "content", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/lazy/c;Lv/c1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qw1.r */
/* loaded from: classes18.dex */
public final class C63271r {

    /* compiled from: ProfileCompleteness.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qw1.r$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f252326d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f252326d = function2;
        }

        /* renamed from: a */
        public final void m196732a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1738677379, i14, -1, "com.eg.shareduicomponents.customerprofile.profilecompleteness.AnimatedItem.<anonymous> (ProfileCompleteness.kt:154)");
            }
            this.f252326d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m196732a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProfileCompleteness.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qw1.r$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProfileCompletenessErrorBanner f252327d;

        /* compiled from: ProfileCompleteness.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qw1.r$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ProfileCompletenessErrorBanner f252328d;

            public a(ProfileCompletenessErrorBanner profileCompletenessErrorBanner) {
                this.f252328d = profileCompletenessErrorBanner;
            }

            /* renamed from: a */
            public final void m196734a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1969285183, i14, -1, "com.eg.shareduicomponents.customerprofile.profilecompleteness.profileCompletenessItems.<anonymous>.<anonymous>.<anonymous> (ProfileCompleteness.kt:41)");
                }
                UiBanner banner = this.f252328d.getBanner();
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C88682o.m278623b(banner, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 8, null), "PROFILE_COMPLETENESS_ERROR_BANNER"), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m196734a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(ProfileCompletenessErrorBanner profileCompletenessErrorBanner) {
            this.f252327d = profileCompletenessErrorBanner;
        }

        /* renamed from: a */
        public final void m196733a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(547167331, i14, -1, "com.eg.shareduicomponents.customerprofile.profilecompleteness.profileCompletenessItems.<anonymous>.<anonymous> (ProfileCompleteness.kt:40)");
            }
            C63271r.m196721f(item, this.f252327d.m196715d(), C76975c.m241308e(1969285183, true, new a(this.f252327d), interfaceC3048a, 54), interfaceC3048a, (i14 & 14) | 384 | (C76888c1.f312130d << 3));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196733a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProfileCompleteness.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qw1.r$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63277x f252329d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardAccountPlacementQuery.CreditCardAccountPlacement f252330e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f252331f;

        /* compiled from: ProfileCompleteness.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qw1.r$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC63277x f252332d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC86175e, Unit> f252333e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC63277x abstractC63277x, Function1<? super AbstractC86175e, Unit> function1) {
                this.f252332d = abstractC63277x;
                this.f252333e = function1;
            }

            /* renamed from: a */
            public final void m196738a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-871021516, i14, -1, "com.eg.shareduicomponents.customerprofile.profilecompleteness.profileCompletenessItems.<anonymous>.<anonymous>.<anonymous> (ProfileCompleteness.kt:60)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C63271r.m196726k(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 8, null), (AbstractC63277x.ProfileCompletenessPrompt) this.f252332d, this.f252333e, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m196738a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC63277x abstractC63277x, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, Function1<? super AbstractC86175e, Unit> function1) {
            this.f252329d = abstractC63277x;
            this.f252330e = creditCardAccountPlacement;
            this.f252331f = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m196736h(Function1 function1, String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            function1.invoke(new AbstractC86175e.Action(new AbstractC86171a.Deeplink(link), null, 2, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m196737g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-906355944, i14, -1, "com.eg.shareduicomponents.customerprofile.profilecompleteness.profileCompletenessItems.<anonymous>.<anonymous> (ProfileCompleteness.kt:57)");
            }
            AbstractC63277x abstractC63277x = this.f252329d;
            if (abstractC63277x instanceof AbstractC63277x.ProfileCompletenessPrompt) {
                interfaceC3048a.mo12271u(-1088853454);
                C63271r.m196721f(item, ((AbstractC63277x.ProfileCompletenessPrompt) this.f252329d).m196770d(), C76975c.m241308e(-871021516, true, new a(this.f252329d, this.f252331f), interfaceC3048a, 54), interfaceC3048a, (i14 & 14) | 384 | (C76888c1.f312130d << 3));
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC63277x instanceof AbstractC63277x.a)) {
                    interfaceC3048a.mo12271u(1073252826);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1088229455);
                CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement = this.f252330e;
                if (creditCardAccountPlacement != null) {
                    interfaceC3048a.mo12271u(1073281111);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f252331f);
                    final Function1<AbstractC86175e, Unit> function1 = this.f252331f;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: qw1.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C63271r.c.m196736h(function1, (String) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                    C63271r.m196723h(null, creditCardAccountPlacement, (Function1) objMo12199O, interfaceC3048a2, CreditCardAccountPlacementQuery.CreditCardAccountPlacement.f325249j << 3, 1);
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m196737g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m196721f(final InterfaceC2082c interfaceC2082c, final C76888c1<Boolean> c76888c1, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1980442533);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2082c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c76888c1) : interfaceC3048aMo12172C.mo12203Q(c76888c1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1980442533, i15, -1, "com.eg.shareduicomponents.customerprofile.profilecompleteness.AnimatedItem (ProfileCompleteness.kt:147)");
            }
            AbstractC1840u abstractC1840uM6522o = C1836s.m6522o(null, 0.0f, 3, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C1811f.m6366f(c76888c1, InterfaceC2082c.m7748g(interfaceC2082c, Modifier.INSTANCE, null, 1, null), abstractC1840uM6522o.m6605c(C1836s.m6520m(null, companion.m12809l(), false, null, 13, null)), C1836s.m6524q(null, 0.0f, 3, null).m6615c(C1836s.m6487A(null, companion.m12809l(), false, null, 13, null)), null, C76975c.m241308e(1738677379, true, new a(function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 200064 | C76888c1.f312130d, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63271r.m196722g(interfaceC2082c, c76888c1, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m196722g(InterfaceC2082c interfaceC2082c, C76888c1 c76888c1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196721f(interfaceC2082c, c76888c1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m196723h(Modifier modifier, final CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(272053053);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(creditCardAccountPlacement) : interfaceC3048aMo12172C.mo12203Q(creditCardAccountPlacement) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(272053053, i16, -1, "com.eg.shareduicomponents.customerprofile.profilecompleteness.CreditCardPrompt (ProfileCompleteness.kt:121)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier4, c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            l60 l60Var = l60.f194843h;
            EnumC88500b enumC88500b = EnumC88500b.f366363g;
            interfaceC3048aMo12172C.mo12271u(669132841);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qw1.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63271r.m196724i(function1, (UiLinkAction) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C7050p.m30089g(null, null, enumC88500b, creditCardAccountPlacement, l60Var, (Function1) objMo12199O, interfaceC3048aMo12172C, (CreditCardAccountPlacementQuery.CreditCardAccountPlacement.f325249j << 9) | 24960 | ((i16 << 6) & 7168), 3);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63271r.m196725j(modifier3, creditCardAccountPlacement, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m196724i(Function1 function1, UiLinkAction it) {
        String value;
        Intrinsics.checkNotNullParameter(it, "it");
        HttpURI httpURI = it.getResource().getUri().getHttpURI();
        if (httpURI != null && (value = httpURI.getValue()) != null) {
            function1.invoke(value);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m196725j(Modifier modifier, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196723h(modifier, creditCardAccountPlacement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m196726k(Modifier modifier, @NotNull final AbstractC63277x.ProfileCompletenessPrompt prompt, @NotNull final Function1<? super AbstractC86175e, Unit> eventCallback, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        List<UniversalProfileCompletenessModulePrompt.Analytic> listM77323a;
        UniversalProfileCompletenessModulePrompt.Analytic analytic;
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-696683131);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(prompt) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(eventCallback) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-696683131, i16, -1, "com.eg.shareduicomponents.customerprofile.profilecompleteness.ProfileCompletenessPrompt (ProfileCompleteness.kt:92)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (!prompt.m196770d().mo240897a().booleanValue() && prompt.m196770d().mo240898b().booleanValue()) {
                UniversalProfileCompletenessModulePrompt.Action action = prompt.getContent().getAction();
                C88643b.m278528d((action == null || (listM77323a = action.m77323a()) == null || (analytic = (UniversalProfileCompletenessModulePrompt.Analytic) CollectionsKt.firstOrNull(listM77323a)) == null) ? null : analytic.getUniversalProfileImpressionAnalyticEvent(), tracking);
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, prompt.getContent().getType().getRawValue());
            interfaceC3048aMo12172C.mo12271u(1953583641);
            boolean zMo12203Q = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(prompt);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qw1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63271r.m196727l(eventCallback, prompt, (ProfileCompletenessButton.Action) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C63264k.m196700p(prompt, modifierM15206a, (Function1) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63271r.m196728m(modifier2, prompt, eventCallback, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m196727l(Function1 function1, AbstractC63277x.ProfileCompletenessPrompt profileCompletenessPrompt, ProfileCompletenessButton.Action it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC86175e.ProfileCompletenessAction(it, profileCompletenessPrompt.getContent().getType()));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m196728m(Modifier modifier, AbstractC63277x.ProfileCompletenessPrompt profileCompletenessPrompt, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196726k(modifier, profileCompletenessPrompt, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m196731p(@NotNull InterfaceC2252x interfaceC2252x, @NotNull ProfileCompletenessState profileCompletenessState, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, @NotNull Function1<? super AbstractC86175e, Unit> eventCallback) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(profileCompletenessState, "profileCompletenessState");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        ProfileCompletenessErrorBanner errorBanner = profileCompletenessState.getErrorBanner();
        if (errorBanner != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, "PROFILE_COMPLETENESS_ERROR_BANNER_ITEM", null, C76975c.m241306c(547167331, true, new b(errorBanner)), 2, null);
        }
        AbstractC63277x prompt = profileCompletenessState.getPrompt();
        if (prompt != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, "PROFILE_COMPLETENESS_CARD_ITEM_", null, C76975c.m241306c(-906355944, true, new c(prompt, creditCardAccountPlacement, eventCallback)), 2, null);
        }
    }
}
