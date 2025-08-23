package com.expedia.packages.udpContainer.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandlerImpl;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udp.data.FlightCardInput;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import com.expediagroup.egds.tokens.C18518c;
import e52.InterfaceC24057e1;
import hk2.AbstractC32327f;
import hk2.C32335n;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import md0.i91;
import oj2.PackagesError;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj2.C77860b;
import vt3.C78332b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PackageFlightCardView.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/udp/data/FlightCardInput;", "flightCardInput", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "primerData", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "viewModel", "", "PackageFlightCardView", "(Lcom/expedia/packages/udp/data/FlightCardInput;Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "getFlightCardInteractionHandler", "()Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageFlightCardViewKt {
    public static final void PackageFlightCardView(@NotNull final FlightCardInput flightCardInput, @NotNull final ShoppingPathPrimers primerData, @NotNull final PackageUDPContainerViewModel viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC46506w0.Present present;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(flightCardInput, "flightCardInput");
        Intrinsics.checkNotNullParameter(primerData, "primerData");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(203975854);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightCardInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(primerData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(203975854, i15, -1, "com.expedia.packages.udpContainer.view.PackageFlightCardView (PackageFlightCardView.kt:47)");
            }
            interfaceC3048aMo12172C.mo12271u(1101354104);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1101356744);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            FlightsDetailComponentsCriteriaInput flightsDetailCriteriaInput = flightCardInput.getFlightsDetailCriteriaInput();
            ShoppingContextInput shoppingContext = flightCardInput.getShoppingContext();
            InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
            interfaceC3048a4 = interfaceC3048aMo12172C;
            if (flightsDetailCriteriaInput != null && shoppingContext != null) {
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
                Modifier.Companion companion2 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
                boolean z14 = true;
                if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                    interfaceC3048aMo12172C.mo12271u(-15609383);
                    ShoppingPathPrimers.FlightPrimers flightPrimers = primerData.getFlightPrimers();
                    final PackagesError moduleFallbackError = flightPrimers != null ? flightPrimers.getModuleFallbackError() : null;
                    if (moduleFallbackError != null) {
                        interfaceC3048aMo12172C.mo12271u(10606993);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(moduleFallbackError) | interfaceC3048aMo12172C.mo12203Q(tracking);
                        if ((i15 & 896) != 256 && ((i15 & 512) == 0 || !interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                            z14 = false;
                        }
                        boolean z15 = zMo12203Q | z14;
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (z15 || objMo12199O3 == companion.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: com.expedia.packages.udpContainer.view.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PackageFlightCardViewKt.m44671x44db2990(coroutineScope, moduleFallbackError, tracking, viewModel);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C77860b.m244798b(moduleFallbackError, null, (Function0) objMo12199O3, interfaceC3048aMo12172C, PackagesError.f229931f, 2);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048aMo12172C.mo12271u(-14373227);
                    interfaceC53449i1.setValue(Boolean.FALSE);
                    Modifier modifierM6778d = C1882e.m6778d(companion2, Color.INSTANCE.m13137g(), null, 2, null);
                    AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0 abstractC46506w0M146519c = companion4.m146519c(i91.f192828g);
                    AbstractC46506w0 abstractC46506w0M146519c2 = companion4.m146519c(shoppingContext);
                    AbstractC46506w0.Present present2 = new AbstractC46506w0.Present(flightsDetailCriteriaInput);
                    AbstractC46506w0.Present presentM146518b = companion4.m146518b(Boolean.valueOf(viewModel.isUDPFlightDetailsLinkTnlEnabled()));
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1372447530, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udpContainer.view.PackageFlightCardViewKt$PackageFlightCardView$1$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a5, Integer num) {
                            invoke(th4, interfaceC3048a5, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a5, int i16) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1372447530, i16, -1, "com.expedia.packages.udpContainer.view.PackageFlightCardView.<anonymous>.<anonymous>.<anonymous> (PackageFlightCardView.kt:100)");
                            }
                            interfaceC53449i1.setValue(Boolean.TRUE);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048aMo12172C, 54);
                    interfaceC3048aMo12172C.mo12271u(1662119368);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
                    if ((i15 & 896) != 256 && ((i15 & 512) == 0 || !interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                        z14 = false;
                    }
                    boolean z16 = z14 | zMo12203Q2;
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O4 == companion.m12453a()) {
                        present = present2;
                        objMo12199O4 = new Function1() { // from class: com.expedia.packages.udpContainer.view.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackageFlightCardViewKt.PackageFlightCardView$lambda$9$lambda$8$lambda$7$lambda$6(context, tracking, c20520z, coroutineScope, viewModel, (AbstractC32327f) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    } else {
                        present = present2;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C32335n.m95727b(null, abstractC46506w0M146519c, null, present, null, abstractC46506w0M146519c2, false, null, presentM146518b, null, null, null, false, interfaceC76973aM241308e, null, null, modifierM6778d, (Function1) objMo12199O4, interfaceC3048aMo12172C, 1572864, 1575936, 56981);
                    InterfaceC3048a interfaceC3048a5 = interfaceC3048aMo12172C;
                    interfaceC3048a5.mo12262r();
                    Unit unit2 = Unit.f159932a;
                    interfaceC3048a2 = interfaceC3048a5;
                }
                interfaceC3048a2.mo12244l();
                interfaceC3048a4 = interfaceC3048a2;
            }
            interfaceC3048a3 = interfaceC3048a4;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                interfaceC3048a3 = interfaceC3048a4;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udpContainer.view.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageFlightCardViewKt.PackageFlightCardView$lambda$10(flightCardInput, primerData, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageFlightCardView$lambda$10(FlightCardInput flightCardInput, ShoppingPathPrimers shoppingPathPrimers, PackageUDPContainerViewModel packageUDPContainerViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackageFlightCardView(flightCardInput, shoppingPathPrimers, packageUDPContainerViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PackageFlightCardView$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2 */
    public static final Unit m44671x44db2990(InterfaceC84103o0 interfaceC84103o0, PackagesError packagesError, InterfaceC74590v interfaceC74590v, PackageUDPContainerViewModel packageUDPContainerViewModel) {
        C84086k.m264625d(interfaceC84103o0, null, null, new PackageFlightCardViewKt$PackageFlightCardView$1$1$1$1$1$1(packagesError, interfaceC74590v, packageUDPContainerViewModel, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageFlightCardView$lambda$9$lambda$8$lambda$7$lambda$6(Context context, InterfaceC74590v interfaceC74590v, C20520z c20520z, final InterfaceC84103o0 interfaceC84103o0, final PackageUDPContainerViewModel packageUDPContainerViewModel, AbstractC32327f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        getFlightCardInteractionHandler().handleFlightCardInteraction(it, context, interfaceC74590v, c20520z, new Function1() { // from class: com.expedia.packages.udpContainer.view.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageFlightCardViewKt.m44672x8ab6a233(interfaceC84103o0, packageUDPContainerViewModel, (FlightCardCallbackEvents) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PackageFlightCardView$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 */
    public static final Unit m44672x8ab6a233(InterfaceC84103o0 interfaceC84103o0, PackageUDPContainerViewModel packageUDPContainerViewModel, FlightCardCallbackEvents event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C84086k.m264625d(interfaceC84103o0, null, null, new PackageFlightCardViewKt$PackageFlightCardView$1$1$3$1$1$1(packageUDPContainerViewModel, event, null), 3, null);
        return Unit.f159932a;
    }

    private static final FlightCardInterInteractionHandler getFlightCardInteractionHandler() {
        ChangeFlightInteractionHandlerImpl changeFlightInteractionHandlerImpl = new ChangeFlightInteractionHandlerImpl();
        InterfaceC24057e1 interfaceC24057e1 = new InterfaceC24057e1() { // from class: com.expedia.packages.udpContainer.view.PackageFlightCardViewKt.getFlightCardInteractionHandler.1
            @Override // e52.InterfaceC24057e1
            public void launchUrl(Context context, String url, boolean openExternally, boolean openLaunchScreenOnBack) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                C0149a.startActivity(context, new Intent("android.intent.action.VIEW", Uri.parse(url)), null);
            }
        };
        C78332b c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return new FlightCardInterInteractionHandlerImpl(changeFlightInteractionHandlerImpl, new ChangeFareInteractionHandlerImpl(interfaceC24057e1, c78332bM246056c), new FlightDetailInteractionHandlerImpl());
    }
}
