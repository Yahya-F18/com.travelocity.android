package com.expedia.productsearchresults.presentation.components;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import br2.InterfaceC6925j;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.bookings.androidcommon.socialshare.data.ShareDataKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.data.UniversalFilterParamsKt;
import com.expedia.data.UniversalLocalProviderKt;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import le2.AbstractC43726o;
import le2.C43724m;
import le2.SearchResultsQuickFiltersConfig;
import md0.ContextInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import td2.LodgingPropertiesInputState;

/* compiled from: QuickFiltersBar.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ltd2/b;", "resultsInputState", "", "isFromMap", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ProductSearchResultsQuickFiltersBar", "(Ltd2/b;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "SEARCH_RESULTS_QUICK_FILTERS_BAR_TEST_TAG", "Ljava/lang/String;", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class QuickFiltersBarKt {

    @NotNull
    public static final String SEARCH_RESULTS_QUICK_FILTERS_BAR_TEST_TAG = "ResultsQuickFilters_TestTag";

    public static final void ProductSearchResultsQuickFiltersBar(@NotNull final LodgingPropertiesInputState resultsInputState, final boolean z14, @NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(resultsInputState, "resultsInputState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-104511256);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(resultsInputState) : interfaceC3048aMo12172C.mo12203Q(resultsInputState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-104511256, i15, -1, "com.expedia.productsearchresults.presentation.components.ProductSearchResultsQuickFiltersBar (QuickFiltersBar.kt:68)");
            }
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1326776654);
            boolean z15 = (i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(resultsInputState));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = CommonComponentsKt.getFooterProvider(resultsInputState, contextInputM209675E);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC6925j interfaceC6925j = (InterfaceC6925j) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            LineOfBusiness lineOfBusiness = (LineOfBusiness) interfaceC3048aMo12172C.mo12231e(UniversalLocalProviderKt.getLocalLobProvider());
            interfaceC3048aMo12172C.mo12271u(-1326768760);
            int i16 = i15 & 896;
            boolean z16 = i16 == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuickFiltersBarKt.ProductSearchResultsQuickFiltersBar$lambda$3$lambda$2(onAction, (AbstractC43726o.QuickFiltersApplied) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, SEARCH_RESULTS_QUICK_FILTERS_BAR_TEST_TAG);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2024l c2024l = C2024l.f10204a;
            SearchResultsQuickFiltersConfig searchResultsQuickFiltersConfig = new SearchResultsQuickFiltersConfig(ShareDataKt.toLineOfBusinessDomain(lineOfBusiness), z14, false, 4, null);
            PropertySearchCriteriaInput propertySearchCriteria = resultsInputState.getPropertySearchCriteria();
            ProductShoppingCriteriaInput productShoppingCriteriaInput = resultsInputState.getProductShoppingCriteriaInput();
            interfaceC3048aMo12172C.mo12271u(-292647243);
            boolean zMo12268t = (i16 == 256) | interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuickFiltersBarKt.ProductSearchResultsQuickFiltersBar$lambda$6$lambda$5$lambda$4(onAction, function1, (AbstractC43726o) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C43724m.m137231A(searchResultsQuickFiltersConfig, propertySearchCriteria, productShoppingCriteriaInput, null, interfaceC6925j, (Function1) objMo12199O3, interfaceC3048aMo12172C, SearchResultsQuickFiltersConfig.f175071d, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.components.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickFiltersBarKt.ProductSearchResultsQuickFiltersBar$lambda$7(resultsInputState, z14, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsQuickFiltersBar$lambda$3$lambda$2(Function1 function1, AbstractC43726o.QuickFiltersApplied event) {
        EGLatLng eGLatLngM122970e;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.m137265a() == null) {
            function1.invoke(new ProductSearchResultsAction.UpdateFilterParameters(UniversalFilterParamsKt.toUniversalFilterParams(event.getNewSearchCriteriaInput())));
        } else {
            Pair<EGLatLng, Bounds> pairM137265a = event.m137265a();
            if (pairM137265a != null && (eGLatLngM122970e = pairM137265a.m122970e()) != null) {
                Pair<EGLatLng, Bounds> pairM137265a2 = event.m137265a();
                function1.invoke(new ProductSearchResultsAction.SearchWithAreaBounds(eGLatLngM122970e, pairM137265a2 != null ? pairM137265a2.m122971f() : null, event.getNewSearchCriteriaInput()));
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsQuickFiltersBar$lambda$6$lambda$5$lambda$4(Function1 function1, Function1 function12, AbstractC43726o event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC43726o.FilterCriteriaUpdated) {
            function1.invoke(new ProductSearchResultsAction.ServerUpdatedFilterCriteria(((AbstractC43726o.FilterCriteriaUpdated) event).getServerFilterCriteria()));
        } else if (event instanceof AbstractC43726o.QuickFiltersApplied) {
            function12.invoke(event);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsQuickFiltersBar$lambda$7(LodgingPropertiesInputState lodgingPropertiesInputState, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProductSearchResultsQuickFiltersBar(lodgingPropertiesInputState, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
