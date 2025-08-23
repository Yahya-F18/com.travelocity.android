package com.expedia.flights.searchresults.presentation.items.samples;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.flights.searchresults.domain.FlightSearchResultsScreenStates;
import com.expedia.flights.searchresults.domain.action.FlightSearchResultsAction;
import com.expedia.flights.searchresults.utils.ComponentFactory;
import com.expediagroup.egds.components.core.composables.C18436j;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;

/* compiled from: SortFilterViewFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\t¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/flights/searchresults/presentation/items/samples/SortFilterViewFactory;", "Lcom/expedia/flights/searchresults/utils/ComponentFactory;", "<init>", "()V", "", "SortAndFilter", "(Landroidx/compose/runtime/a;I)V", "", "isSticky", "()Z", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;", "states", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lkotlin/Function1;", "Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;", "onAction", "RenderComponent", "(Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;Lcom/expedia/bookings/data/template/TemplateComponent;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "isEnabled", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SortFilterViewFactory extends ComponentFactory {
    public static final int $stable = 0;

    private final void SortAndFilter(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1217381696);
        if ((i14 & 1) == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1217381696, i14, -1, "com.expedia.flights.searchresults.presentation.items.samples.SortFilterViewFactory.SortAndFilter (SortFilterViewFactory.kt:36)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, ComposableSingletons$SortFilterViewFactoryKt.INSTANCE.m279988getLambda1$search_results_release(), 2, null), null, null, null, EnumC68178c.f272728e, false, false, true, 110, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.searchresults.presentation.items.samples.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortFilterViewFactory.SortAndFilter$lambda$0(this.f52421d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilter$lambda$0(SortFilterViewFactory sortFilterViewFactory, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        sortFilterViewFactory.SortAndFilter(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @Override // com.expedia.flights.searchresults.utils.ComponentFactory
    public void RenderComponent(@NotNull FlightSearchResultsScreenStates states, @NotNull TemplateComponent component, @NotNull Function1<? super FlightSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1151092028);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1151092028, i14, -1, "com.expedia.flights.searchresults.presentation.items.samples.SortFilterViewFactory.RenderComponent (SortFilterViewFactory.kt:27)");
        }
        SortAndFilter(interfaceC3048a, (i14 >> 9) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.flights.searchresults.utils.ComponentFactory
    public boolean isEnabled() {
        return true;
    }

    @Override // com.expedia.flights.searchresults.utils.ComponentFactory
    public boolean isSticky() {
        return false;
    }
}
