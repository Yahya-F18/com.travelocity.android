package com.expedia.flights.searchresults.presentation.items.samples;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.flights.searchresults.domain.FlightSearchResultsScreenStates;
import com.expedia.flights.searchresults.domain.action.FlightSearchResultsAction;
import com.expedia.flights.searchresults.presentation.FlightResultComponentFactoryProviderKt;
import com.expedia.flights.searchresults.utils.ComponentFactory;
import com.expedia.flights.searchresults.utils.ComposableItemViewRegistry;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortFilterContainerViewFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0015¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/searchresults/presentation/items/samples/SortFilterContainerViewFactory;", "Lcom/expedia/flights/searchresults/utils/ComponentFactory;", "<init>", "()V", "", "isSticky", "()Z", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;", "states", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lkotlin/Function1;", "Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;", "", "onAction", "RenderComponent", "(Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;Lcom/expedia/bookings/data/template/TemplateComponent;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "isEnabled", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SortFilterContainerViewFactory extends ComponentFactory {
    public static final int $stable = 0;

    @Override // com.expedia.flights.searchresults.utils.ComponentFactory
    public void RenderComponent(@NotNull FlightSearchResultsScreenStates states, @NotNull TemplateComponent component, @NotNull Function1<? super FlightSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-135459612);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-135459612, i14, -1, "com.expedia.flights.searchresults.presentation.items.samples.SortFilterContainerViewFactory.RenderComponent (SortFilterContainerViewFactory.kt:20)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048a.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a.mo12250n();
        if (interfaceC3048a.getInserting()) {
            interfaceC3048a.mo12213V(function0M14357a);
        } else {
            interfaceC3048a.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        List<TemplateComponent> children = component.getChildren();
        interfaceC3048a.mo12271u(-496263126);
        if (children != null) {
            List<TemplateComponent> list = children;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TemplateComponent templateComponent : list) {
                FlightSearchResultsScreenStates flightSearchResultsScreenStates = states;
                ((ComposableItemViewRegistry) interfaceC3048a.mo12231e(FlightResultComponentFactoryProviderKt.getLocalComponentRegistry())).findComponentFactory(templateComponent).CreateComponent(flightSearchResultsScreenStates, templateComponent, onAction, interfaceC3048a, i14 & 910);
                arrayList.add(Unit.f159932a);
                states = flightSearchResultsScreenStates;
            }
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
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
