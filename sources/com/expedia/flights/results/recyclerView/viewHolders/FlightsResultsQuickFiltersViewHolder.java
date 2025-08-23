package com.expedia.flights.results.recyclerView.viewHolders;

import android.view.ViewTreeObserver;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.results.quickFilters.presentation.viewmodel.FlightsQuickFilterViewModel;
import hz2.C33416e;
import kotlin.C32853q3;
import kotlin.EnumC32850q0;
import kotlin.Metadata;
import kotlin.QuickAccessFilterPillData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: FlightsResultsQuickFiltersViewHolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsQuickFiltersViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "root", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "onQuickFilterLoaded", "Lkotlin/Function0;", "", "getOnQuickFilterLoaded", "()Lkotlin/jvm/functions/Function0;", "setOnQuickFilterLoaded", "(Lkotlin/jvm/functions/Function0;)V", "bind", "data", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultsQuickFiltersViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;
    private Function0<Unit> onQuickFilterLoaded;

    @NotNull
    private final ComposeView root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsQuickFiltersViewHolder(@NotNull ComposeView root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2$lambda$1(final FlightsResultsQuickFiltersViewHolder flightsResultsQuickFiltersViewHolder) {
        flightsResultsQuickFiltersViewHolder.root.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsQuickFiltersViewHolder$bind$2$2$1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                this.this$0.root.getViewTreeObserver().removeOnPreDrawListener(this);
                Function0<Unit> onQuickFilterLoaded = this.this$0.getOnQuickFilterLoaded();
                if (onQuickFilterLoaded == null) {
                    return true;
                }
                onQuickFilterLoaded.invoke();
                return true;
            }
        });
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FlightsQuickFilterViewModel flightsQuickFilterViewModel = data instanceof FlightsQuickFilterViewModel ? (FlightsQuickFilterViewModel) data : null;
        if (flightsQuickFilterViewModel != null) {
            final FlightsQuickFilterViewModel flightsQuickFilterViewModel2 = flightsQuickFilterViewModel.getQuickAccessFilters().m97514a().isEmpty() ? null : flightsQuickFilterViewModel;
            if (flightsQuickFilterViewModel2 != null) {
                this.root.setContent(C76975c.m241306c(1673587408, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsQuickFiltersViewHolder$bind$2$1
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
                            C3049b.m12472S(1673587408, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsQuickFiltersViewHolder.bind.<anonymous>.<anonymous> (FlightsResultsQuickFiltersViewHolder.kt:23)");
                        }
                        final FlightsQuickFilterViewModel flightsQuickFilterViewModel3 = flightsQuickFilterViewModel2;
                        kotlin.Function0.m31514c(C76975c.m241308e(1330613509, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsQuickFiltersViewHolder$bind$2$1.1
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
                                    C3049b.m12472S(1330613509, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsQuickFiltersViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (FlightsResultsQuickFiltersViewHolder.kt:24)");
                                }
                                C33416e c33416e = C33416e.f126056a;
                                final FlightsQuickFilterViewModel flightsQuickFilterViewModel4 = flightsQuickFilterViewModel3;
                                c33416e.m99020b(C76975c.m241308e(-952097187, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsQuickFiltersViewHolder.bind.2.1.1.1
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
                                            C3049b.m12472S(-952097187, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsQuickFiltersViewHolder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsResultsQuickFiltersViewHolder.kt:25)");
                                        }
                                        float f14 = 0;
                                        float f15 = 8;
                                        C32853q3.m97437T(flightsQuickFilterViewModel4.getQuickAccessFilters(), flightsQuickFilterViewModel4.getShoppingSearchCriteriaInput(), C1998d1.m7341d(C42759h.m134762p(f14), C42759h.m134762p(f15), C42759h.m134762p(f14), C42759h.m134762p(f15)), null, null, null, EnumC32850q0.f123734e, false, false, null, null, null, flightsQuickFilterViewModel4.getQuickAccessFilterInteractionHandler(), interfaceC3048a3, QuickAccessFilterPillData.f123822b | 1572864, 0, 4024);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
                this.root.post(new Runnable() { // from class: com.expedia.flights.results.recyclerView.viewHolders.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FlightsResultsQuickFiltersViewHolder.bind$lambda$2$lambda$1(this.f52346d);
                    }
                });
            }
        }
    }

    public final Function0<Unit> getOnQuickFilterLoaded() {
        return this.onQuickFilterLoaded;
    }

    public final void setOnQuickFilterLoaded(Function0<Unit> function0) {
        this.onQuickFilterLoaded = function0;
    }
}
