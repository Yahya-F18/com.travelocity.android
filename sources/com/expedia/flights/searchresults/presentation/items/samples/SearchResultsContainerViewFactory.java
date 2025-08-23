package com.expedia.flights.searchresults.presentation.items.samples;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.flights.searchresults.domain.FlightSearchResultsScreenStates;
import com.expedia.flights.searchresults.domain.action.FlightSearchResultsAction;
import com.expedia.flights.searchresults.domain.mapper.InputMappers;
import com.expedia.flights.searchresults.presentation.FlightResultComponentFactoryProviderKt;
import com.expedia.flights.searchresults.utils.ComponentFactory;
import com.expedia.flights.searchresults.utils.ComposableItemViewRegistry;
import com.expediagroup.egds.tokens.C18518c;
import e62.AbstractC24247a;
import i32.FlightsSearchQueryInputs;
import j32.C36104i;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SearchResultsContainerViewFactory.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\f\u0010\rJG\u0010\u0013\u001a\u00020\n*\u00020\u000e2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0015¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/flights/searchresults/presentation/items/samples/SearchResultsContainerViewFactory;", "Lcom/expedia/flights/searchresults/utils/ComponentFactory;", "<init>", "()V", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;", "states", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lkotlin/Function1;", "Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;", "", "onAction", "SearchResultsContainerView", "(Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;Lcom/expedia/bookings/data/template/TemplateComponent;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/lazy/x;", "", "children", "Lcom/expedia/flights/searchresults/utils/ComposableItemViewRegistry;", "localRegistry", "constructResultListLeadingItems", "(Landroidx/compose/foundation/lazy/x;Ljava/util/List;Lcom/expedia/flights/searchresults/utils/ComposableItemViewRegistry;Lcom/expedia/flights/searchresults/domain/FlightSearchResultsScreenStates;Lkotlin/jvm/functions/Function1;)V", "", "isSticky", "()Z", "RenderComponent", "isEnabled", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsContainerViewFactory extends ComponentFactory {
    public static final int $stable = 0;

    private final void SearchResultsContainerView(final FlightSearchResultsScreenStates flightSearchResultsScreenStates, final TemplateComponent templateComponent, Function1<? super FlightSearchResultsAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        FlightSearchResultsScreenStates flightSearchResultsScreenStates2;
        int i15;
        SearchResultsContainerViewFactory searchResultsContainerViewFactory;
        final Function1<? super FlightSearchResultsAction, Unit> function12 = function1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2081270141);
        if ((i14 & 6) == 0) {
            flightSearchResultsScreenStates2 = flightSearchResultsScreenStates;
            i15 = (interfaceC3048aMo12172C.mo12268t(flightSearchResultsScreenStates2) ? 4 : 2) | i14;
        } else {
            flightSearchResultsScreenStates2 = flightSearchResultsScreenStates;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(templateComponent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            searchResultsContainerViewFactory = this;
            i15 |= interfaceC3048aMo12172C.mo12268t(searchResultsContainerViewFactory) ? 2048 : 1024;
        } else {
            searchResultsContainerViewFactory = this;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2081270141, i15, -1, "com.expedia.flights.searchresults.presentation.items.samples.SearchResultsContainerViewFactory.SearchResultsContainerView (SearchResultsContainerViewFactory.kt:35)");
            }
            final ComposableItemViewRegistry composableItemViewRegistry = (ComposableItemViewRegistry) interfaceC3048aMo12172C.mo12231e(FlightResultComponentFactoryProviderKt.getLocalComponentRegistry());
            FlightsSearchQueryInputs searchCriteriaInput = InputMappers.INSTANCE.toSearchCriteriaInput(flightSearchResultsScreenStates2.getInputState().getValue());
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(-789240035);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(templateComponent) | interfaceC3048aMo12172C.mo12203Q(composableItemViewRegistry) | ((i15 & 14) == 4);
            int i16 = i15 & 896;
            boolean z14 = zMo12203Q | (i16 == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final FlightSearchResultsScreenStates flightSearchResultsScreenStates3 = flightSearchResultsScreenStates2;
                final SearchResultsContainerViewFactory searchResultsContainerViewFactory2 = searchResultsContainerViewFactory;
                Function1 function13 = new Function1() { // from class: com.expedia.flights.searchresults.presentation.items.samples.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsContainerViewFactory.SearchResultsContainerView$lambda$1$lambda$0(this.f52410d, templateComponent, composableItemViewRegistry, flightSearchResultsScreenStates3, function12, (InterfaceC2252x) obj);
                    }
                };
                function12 = function12;
                interfaceC3048aMo12172C.mo12187I(function13);
                objMo12199O = function13;
            }
            Function1 function14 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-789230113);
            boolean z15 = i16 == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.flights.searchresults.presentation.items.samples.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsContainerViewFactory.SearchResultsContainerView$lambda$3$lambda$2(function12, (AbstractC24247a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C36104i.m108046h(searchCriteriaInput, modifierM7350m, null, function14, null, (Function1) objMo12199O2, null, interfaceC3048aMo12172C, 0, 84);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.searchresults.presentation.items.samples.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsContainerViewFactory.SearchResultsContainerView$lambda$4(this.f52416d, flightSearchResultsScreenStates, templateComponent, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsContainerView$lambda$1$lambda$0(SearchResultsContainerViewFactory searchResultsContainerViewFactory, TemplateComponent templateComponent, ComposableItemViewRegistry composableItemViewRegistry, FlightSearchResultsScreenStates flightSearchResultsScreenStates, Function1 function1, InterfaceC2252x FlightsSearchResultsList) {
        Intrinsics.checkNotNullParameter(FlightsSearchResultsList, "$this$FlightsSearchResultsList");
        searchResultsContainerViewFactory.constructResultListLeadingItems(FlightsSearchResultsList, templateComponent.getChildren(), composableItemViewRegistry, flightSearchResultsScreenStates, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsContainerView$lambda$3$lambda$2(Function1 function1, AbstractC24247a listingAction) {
        Intrinsics.checkNotNullParameter(listingAction, "listingAction");
        if (listingAction instanceof AbstractC24247a.ToggleLoadingIndicator) {
            function1.invoke(new FlightSearchResultsAction.ToggleLoadingIndicator(((AbstractC24247a.ToggleLoadingIndicator) listingAction).getIsLoading()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsContainerView$lambda$4(SearchResultsContainerViewFactory searchResultsContainerViewFactory, FlightSearchResultsScreenStates flightSearchResultsScreenStates, TemplateComponent templateComponent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchResultsContainerViewFactory.SearchResultsContainerView(flightSearchResultsScreenStates, templateComponent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void constructResultListLeadingItems(InterfaceC2252x interfaceC2252x, List<TemplateComponent> list, ComposableItemViewRegistry composableItemViewRegistry, final FlightSearchResultsScreenStates flightSearchResultsScreenStates, final Function1<? super FlightSearchResultsAction, Unit> function1) {
        if (list != null) {
            List<TemplateComponent> list2 = list;
            ArrayList<Pair> arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            for (TemplateComponent templateComponent : list2) {
                arrayList.add(TuplesKt.m122991a(composableItemViewRegistry.findComponentFactory(templateComponent), templateComponent));
            }
            for (Pair pair : arrayList) {
                final ComponentFactory componentFactory = (ComponentFactory) pair.m122967a();
                final TemplateComponent templateComponent2 = (TemplateComponent) pair.m122968b();
                if (componentFactory.isSticky()) {
                    InterfaceC2252x.m8445d(interfaceC2252x, null, null, C76975c.m241306c(204070519, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.items.samples.SearchResultsContainerViewFactory$constructResultListLeadingItems$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC2082c stickyHeader, InterfaceC3048a interfaceC3048a, int i14) {
                            Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
                            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(204070519, i14, -1, "com.expedia.flights.searchresults.presentation.items.samples.SearchResultsContainerViewFactory.constructResultListLeadingItems.<anonymous>.<anonymous> (SearchResultsContainerViewFactory.kt:77)");
                            }
                            componentFactory.CreateComponent(flightSearchResultsScreenStates, templateComponent2, function1, interfaceC3048a, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }), 3, null);
                } else {
                    InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1029762191, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.items.samples.SearchResultsContainerViewFactory$constructResultListLeadingItems$2$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                            Intrinsics.checkNotNullParameter(item, "$this$item");
                            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1029762191, i14, -1, "com.expedia.flights.searchresults.presentation.items.samples.SearchResultsContainerViewFactory.constructResultListLeadingItems.<anonymous>.<anonymous> (SearchResultsContainerViewFactory.kt:81)");
                            }
                            componentFactory.CreateComponent(flightSearchResultsScreenStates, templateComponent2, function1, interfaceC3048a, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }), 3, null);
                }
            }
        }
    }

    @Override // com.expedia.flights.searchresults.utils.ComponentFactory
    public void RenderComponent(@NotNull FlightSearchResultsScreenStates states, @NotNull TemplateComponent component, @NotNull Function1<? super FlightSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(380476726);
        if (C3049b.m12463J()) {
            C3049b.m12472S(380476726, i14, -1, "com.expedia.flights.searchresults.presentation.items.samples.SearchResultsContainerViewFactory.RenderComponent (SearchResultsContainerViewFactory.kt:24)");
        }
        SearchResultsContainerView(states, component, onAction, interfaceC3048a, i14 & 8190);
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
