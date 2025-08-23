package com.expedia.flights.results.recyclerView.viewHolders;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import ul1.C75956s;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: FlightsBookingServicingCardViewHolder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsBookingServicingCardViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "root", "", CancelUrlParams.obid, "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flightsNavigationSource", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Ljava/lang/String;Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "", "data", "", "bind", "(Ljava/lang/Object;)V", UrlParamsAndKeys.obidParam, "BookingServicingCardView", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/platform/ComposeView;", "Ljava/lang/String;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsBookingServicingCardViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = ComposeView.f19384f;

    @NotNull
    private final FlightsNavigationSource flightsNavigationSource;

    @NotNull
    private final FlightsResultsTracking flightsResultsTracking;
    private final String obid;

    @NotNull
    private final ComposeView root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsBookingServicingCardViewHolder(@NotNull ComposeView root, String str, @NotNull FlightsNavigationSource flightsNavigationSource, @NotNull FlightsResultsTracking flightsResultsTracking) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(flightsNavigationSource, "flightsNavigationSource");
        Intrinsics.checkNotNullParameter(flightsResultsTracking, "flightsResultsTracking");
        this.root = root;
        this.obid = str;
        this.flightsNavigationSource = flightsNavigationSource;
        this.flightsResultsTracking = flightsResultsTracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingServicingCardView$lambda$0(FlightsBookingServicingCardViewHolder flightsBookingServicingCardViewHolder, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsBookingServicingCardViewHolder.BookingServicingCardView(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void BookingServicingCardView(@NotNull final String originalBookingId, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1092855173);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(originalBookingId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(this) : interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1092855173, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.BookingServicingCardView (FlightsBookingServicingCardViewHolder.kt:40)");
            }
            Function0.m31514c(C76975c.m241308e(-861109318, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.BookingServicingCardView.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-861109318, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.BookingServicingCardView.<anonymous> (FlightsBookingServicingCardViewHolder.kt:42)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final FlightsBookingServicingCardViewHolder flightsBookingServicingCardViewHolder = FlightsBookingServicingCardViewHolder.this;
                    final String str = originalBookingId;
                    c33416e.m99020b(C76975c.m241308e(-1861272302, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.BookingServicingCardView.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1861272302, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.BookingServicingCardView.<anonymous>.<anonymous> (FlightsBookingServicingCardViewHolder.kt:43)");
                            }
                            FlightsResultsTracking flightsResultsTracking = flightsBookingServicingCardViewHolder.flightsResultsTracking;
                            final String str2 = str;
                            final FlightsBookingServicingCardViewHolder flightsBookingServicingCardViewHolder2 = flightsBookingServicingCardViewHolder;
                            C66903q.m209707F(flightsResultsTracking, C76975c.m241308e(963933438, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.BookingServicingCardView.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a4, int i18) {
                                    if ((i18 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(963933438, i18, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.BookingServicingCardView.<anonymous>.<anonymous>.<anonymous> (FlightsBookingServicingCardViewHolder.kt:44)");
                                    }
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    C18518c c18518c = C18518c.f60317a;
                                    int i19 = C18518c.f60318b;
                                    Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048a4, i19), 0.0f, 2, null), "FlightsBookingServicingCardViewHolder");
                                    C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048a4, i19));
                                    String str3 = str2;
                                    final FlightsBookingServicingCardViewHolder flightsBookingServicingCardViewHolder3 = flightsBookingServicingCardViewHolder2;
                                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a4, 0);
                                    int iM167445a = C53447i.m167445a(interfaceC3048a4, 0);
                                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a4.mo12239i();
                                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a4, modifierM15206a);
                                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                                    kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                                    if (interfaceC3048a4.mo12178E() == null) {
                                        C53447i.m167447c();
                                    }
                                    interfaceC3048a4.mo12250n();
                                    if (interfaceC3048a4.getInserting()) {
                                        interfaceC3048a4.mo12213V(function0M14357a);
                                    } else {
                                        interfaceC3048a4.mo12241j();
                                    }
                                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a4);
                                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                                    }
                                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                                    C2044s c2044s = C2044s.f10280a;
                                    C75956s.m237967b(null, true, str3, EnumC81214a.f335355e, EnumC76865f.f311914f, null, false, C76975c.m241308e(-1122860512, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder$BookingServicingCardView$1$1$1$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a5, Integer num) {
                                            invoke(th4, interfaceC3048a5, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a5, int i24) {
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(-1122860512, i24, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.BookingServicingCardView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsBookingServicingCardViewHolder.kt:57)");
                                            }
                                            flightsBookingServicingCardViewHolder3.flightsNavigationSource.navigateFromResultsToError();
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a4, 54), null, null, C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048a4, 12610608, 6, 865);
                                    C18452r.m46347a(C2043r1.m7573h(C1998d1.m7350m(companion, 0.0f, c18518c.m48112A5(interfaceC3048a4, i19), 1, null), 0.0f, 1, null), interfaceC3048a4, 0);
                                    interfaceC3048a4.mo12244l();
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a3, 54), interfaceC3048a3, 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsBookingServicingCardViewHolder.BookingServicingCardView$lambda$0(this.f52281d, originalBookingId, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = this.obid;
        if (str == null || str.length() == 0) {
            return;
        }
        this.root.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        this.root.setContent(C76975c.m241306c(954269368, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.bind.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(954269368, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder.bind.<anonymous> (FlightsBookingServicingCardViewHolder.kt:33)");
                }
                FlightsBookingServicingCardViewHolder flightsBookingServicingCardViewHolder = FlightsBookingServicingCardViewHolder.this;
                flightsBookingServicingCardViewHolder.BookingServicingCardView(flightsBookingServicingCardViewHolder.obid, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
