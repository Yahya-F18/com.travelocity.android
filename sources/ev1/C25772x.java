package ev1;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import cu1.InterfaceC20688b;
import it1.C35546c;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lt1.C45273f;
import nv1.C56279h;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p692w4.AbstractC78835a;
import p699wb.CreditCardApplicationConfirmIdentityScreenQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import qt1.C63073f;
import qv1.C63242b;
import rz2.C66903q;
import su1.C69778o0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import wr3.C80813a;

/* compiled from: CreditCardConfirmIdentityScreen.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aI\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "acquisitionId", "Ln0/d3;", "Luz2/d;", "Lwb/q$d;", "state", "Lkotlin/Function1;", "Lcu1/b;", "", "onNavigationEvent", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ev1.x */
/* loaded from: classes18.dex */
public final class C25772x {
    /* renamed from: f */
    public static final void m76506f(Modifier modifier, @NotNull final String acquisitionId, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<CreditCardApplicationConfirmIdentityScreenQuery.Data>> state, @NotNull final Function1<? super InterfaceC20688b, Unit> onNavigationEvent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onNavigationEvent, "onNavigationEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(832541841);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(acquisitionId) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNavigationEvent) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(832541841, i18, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.confirmidentity.CreditCardConfirmIdentityScreen (CreditCardConfirmIdentityScreen.kt:26)");
            }
            AbstractC76863d<CreditCardApplicationConfirmIdentityScreenQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1138754899);
                final CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen = ((CreditCardApplicationConfirmIdentityScreenQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getCreditCardApplicationConfirmIdentityScreen();
                if (creditCardApplicationConfirmIdentityScreen == null) {
                    modifier2 = modifier3;
                } else {
                    final C63073f c63073f = new C63073f((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
                    final C35546c c35546c = new C35546c(((InterfaceC59117a.a) interfaceC3048aMo12172C.mo12231e(C66903q.m209711J())).create());
                    final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                    interfaceC3048aMo12172C.mo12271u(-1732034568);
                    boolean zMo12203Q = ((i18 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(creditCardApplicationConfirmIdentityScreen) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c35546c);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ev1.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C25772x.m76507g(creditCardApplicationConfirmIdentityScreen, tracking, acquisitionId, c35546c, (C63242b.c) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1968695051);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, C81550a.f337112c);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C4095g1.c cVarM175399b = C56279h.m175399b(interfaceC4101i1M258235a, interfaceC3048aMo12172C, 0);
                    AbstractC78835a abstractC78835aM255718b = interfaceC4101i1M258235a instanceof InterfaceC4121o ? C80813a.m255718b(((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras(), function1) : C80813a.m255718b(AbstractC78835a.a.f323498b, function1);
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C63242b.class), interfaceC4101i1M258235a, null, cVarM175399b, abstractC78835aM255718b, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    interfaceC3048aMo12172C.mo12262r();
                    C63242b c63242b = (C63242b) abstractC4086d1M258242e;
                    InterfaceC5605i0<InterfaceC20688b> navigationEvent = c63242b.getNavigationEvent();
                    interfaceC3048aMo12172C.mo12271u(-1732020786);
                    int i19 = i18 & 7168;
                    boolean z14 = i19 == 2048;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: ev1.t
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C25772x.m76508h(onNavigationEvent, (InterfaceC20688b) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C45273f.m142988b(navigationEvent, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12271u(-1732013760);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c63073f) | (i19 == 2048);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: ev1.u
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C25772x.m76509i(c63073f, onNavigationEvent, (UiLinkAction) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    modifier2 = modifier3;
                    C25763o.m76485e(modifier2, creditCardApplicationConfirmIdentityScreen, (Function1) objMo12199O3, c63242b, interfaceC3048aMo12172C, i18 & 14, 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier3;
                if (value instanceof AbstractC76863d.Error) {
                    interfaceC3048aMo12172C.mo12271u(1140473198);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Loading)) {
                        interfaceC3048aMo12172C.mo12271u(-2041477849);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1140508383);
                    C69778o0.m217859b(null, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier4 = modifier2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ev1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25772x.m76511k(modifier4, acquisitionId, state, onNavigationEvent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final C63242b m76507g(CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen, InterfaceC74590v interfaceC74590v, String str, C35546c c35546c, C63242b.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return factory.create(creditCardApplicationConfirmIdentityScreen, interfaceC74590v, str, c35546c);
    }

    /* renamed from: h */
    public static final Unit m76508h(Function1 function1, InterfaceC20688b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m76509i(C63073f c63073f, final Function1 function1, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        c63073f.m196315b(uiLinkAction, new Function1() { // from class: ev1.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25772x.m76510j(function1, (UiLinkAction) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m76510j(Function1 function1, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new InterfaceC20688b.NavigateToWebView(it));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m76511k(Modifier modifier, String str, InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76506f(modifier, str, interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
