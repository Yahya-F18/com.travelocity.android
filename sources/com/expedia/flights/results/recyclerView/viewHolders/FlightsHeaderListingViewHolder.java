package com.expedia.flights.results.recyclerView.viewHolders;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsHeaderListing;
import p607t1.C71327f;
import p658v0.C76975c;
import y52.C84868g;

/* compiled from: FlightsHeaderListingViewHolder.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsHeaderListingViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "Llq/k7;", "data", "", "FlightsHeaderView", "(Llq/k7;Landroidx/compose/runtime/a;I)V", "", "bind", "(Ljava/lang/Object;)V", "Landroidx/compose/ui/platform/ComposeView;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsHeaderListingViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = ComposeView.f19384f;

    @NotNull
    private final ComposeView composeView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsHeaderListingViewHolder(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlightsHeaderView(final FlightsHeaderListing flightsHeaderListing, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(108662959);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsHeaderListing) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(108662959, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsHeaderListingViewHolder.FlightsHeaderView (FlightsHeaderListingViewHolder.kt:24)");
            }
            Function0.m31514c(C76975c.m241308e(1235588122, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsHeaderListingViewHolder.FlightsHeaderView.1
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
                        C3049b.m12472S(1235588122, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsHeaderListingViewHolder.FlightsHeaderView.<anonymous> (FlightsHeaderListingViewHolder.kt:26)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final FlightsHeaderListing flightsHeaderListing2 = flightsHeaderListing;
                    c33416e.m99020b(C76975c.m241308e(-765841982, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsHeaderListingViewHolder.FlightsHeaderView.1.1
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
                                C3049b.m12472S(-765841982, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsHeaderListingViewHolder.FlightsHeaderView.<anonymous>.<anonymous> (FlightsHeaderListingViewHolder.kt:27)");
                            }
                            float fM223050a = C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048a3, 0);
                            C84868g.m267060g(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, fM223050a, 0.0f, fM223050a, fM223050a, 2, null), "FlightsHeaderListingCardViewHolder"), flightsHeaderListing2, interfaceC3048a3, 0, 0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsHeaderListingViewHolder.FlightsHeaderView$lambda$0(this.f52310d, flightsHeaderListing, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsHeaderView$lambda$0(FlightsHeaderListingViewHolder flightsHeaderListingViewHolder, FlightsHeaderListing flightsHeaderListing, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsHeaderListingViewHolder.FlightsHeaderView(flightsHeaderListing, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull final Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.composeView.setContent(C76975c.m241306c(-50389979, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsHeaderListingViewHolder.bind.1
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
                    C3049b.m12472S(-50389979, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsHeaderListingViewHolder.bind.<anonymous> (FlightsHeaderListingViewHolder.kt:19)");
                }
                Object obj = data;
                FlightsHeaderListing flightsHeaderListing = obj instanceof FlightsHeaderListing ? (FlightsHeaderListing) obj : null;
                if (flightsHeaderListing != null) {
                    this.FlightsHeaderView(flightsHeaderListing, interfaceC3048a, ComposeView.f19384f << 3);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
