package com.expedia.flights.searchresults.utils;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.flights.searchresults.domain.FlightSearchResultsScreenStates;
import com.expedia.flights.searchresults.domain.action.FlightSearchResultsAction;
import com.expedia.flights.searchresults.utils.ComponentFactory;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0011\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH%¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H$¢\u0006\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/searchresults/utils/ComponentFactory;", "", "<init>", "()V", "", "isSticky", "()Z", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;", "states", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lkotlin/Function1;", "Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;", "", "onAction", "CreateComponent", "(Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;Lcom/expedia/bookings/data/template/TemplateComponent;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "RenderComponent", "isEnabled", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class ComponentFactory {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateComponent$lambda$0(ComponentFactory componentFactory, FlightSearchResultsScreenStates flightSearchResultsScreenStates, TemplateComponent templateComponent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        componentFactory.CreateComponent(flightSearchResultsScreenStates, templateComponent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateComponent$lambda$1(ComponentFactory componentFactory, FlightSearchResultsScreenStates flightSearchResultsScreenStates, TemplateComponent templateComponent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        componentFactory.CreateComponent(flightSearchResultsScreenStates, templateComponent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void CreateComponent(@NotNull final FlightSearchResultsScreenStates states, @NotNull final TemplateComponent component, @NotNull final Function1<? super FlightSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1665333606);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(states) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(component) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i16 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1665333606, i15, -1, "com.expedia.flights.searchresults.utils.ComponentFactory.CreateComponent (ComponentFactory.kt:38)");
            }
            if (!isEnabled()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: p73.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ComponentFactory.CreateComponent$lambda$0(this.f237158d, states, component, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i16 = i14;
            RenderComponent(states, component, onAction, interfaceC3048aMo12172C, i15 & 8190);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final int i17 = i16;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: p73.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentFactory.CreateComponent$lambda$1(this.f237163d, states, component, onAction, i17, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public abstract void RenderComponent(@NotNull FlightSearchResultsScreenStates flightSearchResultsScreenStates, @NotNull TemplateComponent templateComponent, @NotNull Function1<? super FlightSearchResultsAction, Unit> function1, InterfaceC3048a interfaceC3048a, int i14);

    public abstract boolean isEnabled();

    public abstract boolean isSticky();
}
