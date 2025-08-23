package dx1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import dx1.AbstractC23619c0;
import ex1.C25928q;
import ex1.C25933r1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;

/* compiled from: DealsDestination.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aC\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ldx1/b;", "uiModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ldx1/d;", "", "onAction", "Lkotlin/Function0;", "onError", "j", "(Ldx1/b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dx1.l0 */
/* loaded from: classes18.dex */
public final class C23637l0 {
    /* renamed from: g */
    public static final void m69490g(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(776462521);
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
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(776462521, i16, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationLoading (DealsDestination.kt:67)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "DealDestinationLoading");
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            interfaceC3048aMo12172C.mo12271u(-1109477654);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dx1.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23637l0.m69491h((InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15206a, null, interfaceC2006f1M7342e, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 100663296, Constants.SWIPE_THRESHOLD_VELOCITY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dx1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23637l0.m69492i(modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m69491h(InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        C23614a c23614a = C23614a.f82645a;
        InterfaceC2252x.m8447f(LazyColumn, null, null, c23614a.m69423a(), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, c23614a.m69424b(), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, c23614a.m69425c(), 3, null);
        for (int i14 = 0; i14 < 5; i14++) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C23614a.f82645a.m69426d(), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m69492i(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69490g(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m69493j(@NotNull final C23616b uiModel, Modifier modifier, @NotNull final Function1<? super AbstractC23620d, Unit> onAction, @NotNull final Function0<Unit> onError, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onError, "onError");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1425152856);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uiModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onError) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            modifier2 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1425152856, i16, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealsDestination (DealsDestination.kt:25)");
            }
            AbstractC23619c0 abstractC23619c0 = (AbstractC23619c0) C77246a.m242495c(uiModel.mo69442c(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            if (abstractC23619c0 instanceof AbstractC23619c0.b) {
                interfaceC3048aMo12172C.mo12271u(-1156232651);
                m69490g(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC23619c0 instanceof AbstractC23619c0.Success) {
                interfaceC3048aMo12172C.mo12271u(-1156102978);
                DealDiscoveryResult listingResult = ((AbstractC23619c0.Success) abstractC23619c0).getListingResult();
                Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(modifier2, "DealDiscoveryListing"), 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(516899441);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(uiModel) | ((i16 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: dx1.f0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23637l0.m69494k(uiModel, onAction, (AbstractC23620d) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C23644s.m69524o(listingResult, modifierM7571f, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 4);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC23619c0 instanceof AbstractC23619c0.NoDealResult) {
                interfaceC3048aMo12172C.mo12271u(-1155705961);
                AbstractC23619c0.NoDealResult noDealResult = (AbstractC23619c0.NoDealResult) abstractC23619c0;
                interfaceC3048aMo12172C.mo12271u(516911177);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(uiModel) | ((i16 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dx1.g0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23637l0.m69495l(uiModel, onAction, (AbstractC23620d) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C25933r1.m76817e(noDealResult, modifier2, (Function1) objMo12199O2, interfaceC3048aMo12172C, i16 & 112, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC23619c0 instanceof AbstractC23619c0.Error)) {
                    interfaceC3048aMo12172C.mo12271u(516889898);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1155489705);
                Modifier modifierM7571f2 = C2043r1.m7571f(modifier2, 0.0f, 1, null);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                Modifier modifierMo7508d = C2024l.f10204a.mo7508d(Modifier.INSTANCE, companion.m12802e());
                interfaceC3048aMo12172C.mo12271u(-58428040);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(uiModel);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: dx1.h0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C23637l0.m69496m(uiModel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C25928q.m76776d(modifierMo7508d, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12244l();
                onError.invoke();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dx1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23637l0.m69497n(uiModel, modifier2, onAction, onError, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m69494k(C23616b c23616b, Function1 function1, AbstractC23620d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C23644s.m69507J(it, c23616b, function1);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m69495l(C23616b c23616b, Function1 function1, AbstractC23620d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C23644s.m69507J(it, c23616b, function1);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m69496m(C23616b c23616b) {
        c23616b.mo69443d();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m69497n(C23616b c23616b, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69493j(c23616b, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
