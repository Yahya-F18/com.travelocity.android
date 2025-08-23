package com.expedia.flights.results.quickFilters.presentation.viewmodel;

import androidx.view.AbstractC4086d1;
import com.expedia.flights.results.quickFilters.presentation.viewmodel.FlightsQuickFilterViewModelImpl;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import java.util.List;
import kotlin.AbstractC32855r0;
import kotlin.AbstractC32877w0;
import kotlin.Metadata;
import kotlin.QuickAccessFilterPillData;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.ShoppingSortAndFilters;

/* compiled from: FlightsQuickFilterViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0018\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/flights/results/quickFilters/presentation/viewmodel/FlightsQuickFilterViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/flights/results/quickFilters/presentation/viewmodel/FlightsQuickFilterViewModel;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "searchHandler", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navSource", "<init>", "(Lcom/expedia/flights/search/FlightsSearchHandler;ILcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "Lmd0/ge3;", "input", "replaceNullFiltersWithEmptyList", "(Lmd0/ge3;)Lmd0/ge3;", "Lhr2/s0;", "getQuickAccessFilters", "()Lhr2/s0;", "getShoppingSearchCriteriaInput", "()Lmd0/ge3;", "Lkotlin/Function1;", "Lhr2/w0;", "", "getQuickAccessFilterInteractionHandler", "()Lkotlin/jvm/functions/Function1;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "I", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsQuickFilterViewModelImpl extends AbstractC4086d1 implements FlightsQuickFilterViewModel {
    public static final int $stable = 8;
    private final int legNumber;

    @NotNull
    private final FlightsNavigationSource navSource;

    @NotNull
    private final FlightsSearchHandler searchHandler;

    public FlightsQuickFilterViewModelImpl(@NotNull FlightsSearchHandler searchHandler, int i14, @NotNull FlightsNavigationSource navSource) {
        Intrinsics.checkNotNullParameter(searchHandler, "searchHandler");
        Intrinsics.checkNotNullParameter(navSource, "navSource");
        this.searchHandler = searchHandler;
        this.legNumber = i14;
        this.navSource = navSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getQuickAccessFilterInteractionHandler$lambda$1(FlightsQuickFilterViewModelImpl flightsQuickFilterViewModelImpl, AbstractC32877w0 it) throws Throwable {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC32877w0.a) {
            flightsQuickFilterViewModelImpl.navSource.navigateFromResultsToSortAndFilter();
        } else if ((it instanceof AbstractC32877w0.b) && (shoppingSearchCriteriaInputM146515a = ((AbstractC32877w0.b) it).m97593a().m146515a()) != null) {
            FlightsSearchHandler.doFlightSearchWithFilters$default(flightsQuickFilterViewModelImpl.searchHandler, flightsQuickFilterViewModelImpl.legNumber, null, null, flightsQuickFilterViewModelImpl.replaceNullFiltersWithEmptyList(shoppingSearchCriteriaInputM146515a), null, null, 54, null);
            flightsQuickFilterViewModelImpl.navSource.navigateFromQuickFilterToResultsFiltersApplied();
        }
        return Unit.f159932a;
    }

    private final ShoppingSearchCriteriaInput replaceNullFiltersWithEmptyList(ShoppingSearchCriteriaInput input) {
        if (input == null || input.m150482g().m146515a() != null || input.m150481f().m146515a() != null) {
            return input;
        }
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c = input.m150478c();
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d = input.m150479d();
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e = input.m150480e();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ShoppingSearchCriteriaInput(abstractC46506w0M150478c, abstractC46506w0M150479d, abstractC46506w0M150480e, companion.m146519c(C41063f.m123527n()), companion.m146519c(C41063f.m123527n()));
    }

    @Override // com.expedia.flights.results.quickFilters.presentation.viewmodel.FlightsQuickFilterViewModel
    @NotNull
    public Function1<AbstractC32877w0, Unit> getQuickAccessFilterInteractionHandler() {
        return new Function1() { // from class: m73.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsQuickFilterViewModelImpl.getQuickAccessFilterInteractionHandler$lambda$1(this.f186094d, (AbstractC32877w0) obj);
            }
        };
    }

    @Override // com.expedia.flights.results.quickFilters.presentation.viewmodel.FlightsQuickFilterViewModel
    @NotNull
    public QuickAccessFilterPillData getQuickAccessFilters() {
        List<AbstractC32855r0> listM123527n;
        QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters;
        ShoppingSortAndFilters universalSortAndFilterData = this.searchHandler.getUniversalSortAndFilterData(this.legNumber);
        if (universalSortAndFilterData == null || (quickAccessFiltersOnShoppingSortAndFilters = universalSortAndFilterData.getQuickAccessFiltersOnShoppingSortAndFilters()) == null || (listM123527n = FlightsQuickFilterViewModelImplKt.toQuickAccessData(quickAccessFiltersOnShoppingSortAndFilters)) == null) {
            listM123527n = C41063f.m123527n();
        }
        return new QuickAccessFilterPillData(listM123527n);
    }

    @Override // com.expedia.flights.results.quickFilters.presentation.viewmodel.FlightsQuickFilterViewModel
    @NotNull
    public ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        ShoppingSearchCriteriaInput sortAndFilterSearchCriteria = this.searchHandler.getSortAndFilterSearchCriteria(this.legNumber);
        return sortAndFilterSearchCriteria == null ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : sortAndFilterSearchCriteria;
    }
}
