package com.expedia.flights.results.recyclerView.viewHolders;

import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b32.C5963h;
import b32.C5964i;
import b32.CarryOverFilterData;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p658v0.C76975c;
import p714wr.FlightsCarryOverFiltersCard;
import rz2.C66903q;

/* compiled from: FlightsCarryOverFilterViewHolder.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0018\u0010\n\u001a\u00060\bj\u0002`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsCarryOverFilterViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "root", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Lcom/expedia/flights/search/FlightsSearchHandler;Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;ILcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "", "clearFilterAndSearch", "()V", "", "data", "bind", "(Ljava/lang/Object;)V", "ShowCarryOverFilter$flights_release", "(Ljava/lang/Object;Landroidx/compose/runtime/a;I)V", "ShowCarryOverFilter", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "I", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsCarryOverFilterViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final FlightsResultsTracking flightsResultsTracking;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;
    private final int legNumber;

    @NotNull
    private final FlightsNavigationSource navigationSource;

    @NotNull
    private final ComposeView root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsCarryOverFilterViewHolder(@NotNull ComposeView root, @NotNull FlightsSearchHandler flightsSearchHandler, @NotNull FlightsNavigationSource navigationSource, int i14, @NotNull FlightsResultsTracking flightsResultsTracking) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(flightsResultsTracking, "flightsResultsTracking");
        this.root = root;
        this.flightsSearchHandler = flightsSearchHandler;
        this.navigationSource = navigationSource;
        this.legNumber = i14;
        this.flightsResultsTracking = flightsResultsTracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowCarryOverFilter$lambda$1$lambda$0(FlightsCarryOverFilterViewHolder flightsCarryOverFilterViewHolder, ClientActionFragment it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        flightsCarryOverFilterViewHolder.clearFilterAndSearch();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowCarryOverFilter$lambda$2(FlightsCarryOverFilterViewHolder flightsCarryOverFilterViewHolder, Object obj, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsCarryOverFilterViewHolder.ShowCarryOverFilter$flights_release(obj, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void clearFilterAndSearch() throws Throwable {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        FlightsSearchHandler.doFlightSearchWithFilters$default(this.flightsSearchHandler, this.legNumber, null, null, new ShoppingSearchCriteriaInput(null, null, null, companion.m146519c(C41063f.m123527n()), companion.m146519c(C41063f.m123527n()), 7, null), null, null, 54, null);
        this.navigationSource.navigateFromResultsToResults();
    }

    public final void ShowCarryOverFilter$flights_release(@NotNull final Object data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1959342650);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1959342650, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.ShowCarryOverFilter (FlightsCarryOverFilterViewHolder.kt:40)");
            }
            if (data instanceof FlightsCarryOverFiltersCard) {
                CarryOverFilterData carryOverFilterDataM26711a = C5964i.m26711a((FlightsCarryOverFiltersCard) data);
                interfaceC3048aMo12172C.mo12271u(-1121258189);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FlightsCarryOverFilterViewHolder.ShowCarryOverFilter$lambda$1$lambda$0(this.f52288d, (ClientActionFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C5963h.m26696m(carryOverFilterDataM26711a, null, (Function1) objMo12199O, interfaceC3048aMo12172C, CarryOverFilterData.f31230e, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsCarryOverFilterViewHolder.ShowCarryOverFilter$lambda$2(this.f52295d, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull final Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.root.setContent(C76975c.m241306c(1729239269, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.bind.1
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
                    C3049b.m12472S(1729239269, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.bind.<anonymous> (FlightsCarryOverFilterViewHolder.kt:28)");
                }
                final FlightsCarryOverFilterViewHolder flightsCarryOverFilterViewHolder = FlightsCarryOverFilterViewHolder.this;
                final Object obj = data;
                AppThemeKt.AppTheme(C76975c.m241308e(2075768720, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.bind.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(2075768720, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.bind.<anonymous>.<anonymous> (FlightsCarryOverFilterViewHolder.kt:29)");
                        }
                        FlightsResultsTracking flightsResultsTracking = flightsCarryOverFilterViewHolder.flightsResultsTracking;
                        final FlightsCarryOverFilterViewHolder flightsCarryOverFilterViewHolder2 = flightsCarryOverFilterViewHolder;
                        final Object obj2 = obj;
                        C66903q.m209707F(flightsResultsTracking, C76975c.m241308e(575490340, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.bind.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(575490340, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (FlightsCarryOverFilterViewHolder.kt:30)");
                                }
                                C33416e c33416e = C33416e.f126056a;
                                final FlightsCarryOverFilterViewHolder flightsCarryOverFilterViewHolder3 = flightsCarryOverFilterViewHolder2;
                                final Object obj3 = obj2;
                                c33416e.m99020b(C76975c.m241308e(1897639548, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.bind.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                        invoke(interfaceC3048a4, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                        if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                            interfaceC3048a4.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(1897639548, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsCarryOverFilterViewHolder.kt:31)");
                                        }
                                        flightsCarryOverFilterViewHolder3.ShowCarryOverFilter$flights_release(obj3, interfaceC3048a4, 0);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
