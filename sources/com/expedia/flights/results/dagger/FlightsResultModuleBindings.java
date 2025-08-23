package com.expedia.flights.results.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.flights.network.codeShare.CodeShareRepository;
import com.expedia.flights.network.codeShare.CodeShareRepositoryImpl;
import com.expedia.flights.network.codeShare.dataSource.CodeShareNetworkDataSource;
import com.expedia.flights.network.codeShare.dataSource.CodeShareNetworkDataSourceImpl;
import com.expedia.flights.network.search.builder.CodeShareFlightsSearchQueryBuilder;
import com.expedia.flights.network.search.builder.FlightsSearchParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilderType;
import com.expedia.flights.results.FlightsResultsFragmentViewModel;
import com.expedia.flights.results.FlightsResultsFragmentViewModelImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsResultModule.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/results/dagger/FlightsResultModuleBindings;", "", "<init>", "()V", "Lcom/expedia/flights/results/FlightsResultsFragmentViewModelImpl;", "flightsResultsFragmentViewModelImpl", "Landroidx/lifecycle/d1;", "bindsFlightsResultsFragmentViewModel", "(Lcom/expedia/flights/results/FlightsResultsFragmentViewModelImpl;)Landroidx/lifecycle/d1;", "viewModelImpl", "Lcom/expedia/flights/results/FlightsResultsFragmentViewModel;", "bindsFlightsResultsFragmentViewModelImpl", "(Lcom/expedia/flights/results/FlightsResultsFragmentViewModelImpl;)Lcom/expedia/flights/results/FlightsResultsFragmentViewModel;", "Lcom/expedia/flights/network/codeShare/CodeShareRepositoryImpl;", "codeShareRepositoryImpl", "Lcom/expedia/flights/network/codeShare/CodeShareRepository;", "bindsCodeShareRepositoryImpl", "(Lcom/expedia/flights/network/codeShare/CodeShareRepositoryImpl;)Lcom/expedia/flights/network/codeShare/CodeShareRepository;", "Lcom/expedia/flights/network/codeShare/dataSource/CodeShareNetworkDataSourceImpl;", "codeShareNetworkDataSourceImpl", "Lcom/expedia/flights/network/codeShare/dataSource/CodeShareNetworkDataSource;", "bindsCodeShareNetworkDataSourceImp", "(Lcom/expedia/flights/network/codeShare/dataSource/CodeShareNetworkDataSourceImpl;)Lcom/expedia/flights/network/codeShare/dataSource/CodeShareNetworkDataSource;", "Lcom/expedia/flights/network/search/builder/CodeShareFlightsSearchQueryBuilder;", "impl", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "provideCodeShareFlightsSearchQueryBuilder", "(Lcom/expedia/flights/network/search/builder/CodeShareFlightsSearchQueryBuilder;)Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsResultModuleBindings {
    public static final int $stable = 0;

    @FlightsResultScope
    @NotNull
    public abstract CodeShareNetworkDataSource bindsCodeShareNetworkDataSourceImp(@NotNull CodeShareNetworkDataSourceImpl codeShareNetworkDataSourceImpl);

    @FlightsResultScope
    @NotNull
    public abstract CodeShareRepository bindsCodeShareRepositoryImpl(@NotNull CodeShareRepositoryImpl codeShareRepositoryImpl);

    @ViewModelKey(FlightsResultsFragmentViewModel.class)
    @FlightsResultScope
    @NotNull
    public abstract AbstractC4086d1 bindsFlightsResultsFragmentViewModel(@NotNull FlightsResultsFragmentViewModelImpl flightsResultsFragmentViewModelImpl);

    @FlightsResultScope
    @NotNull
    public abstract FlightsResultsFragmentViewModel bindsFlightsResultsFragmentViewModelImpl(@NotNull FlightsResultsFragmentViewModelImpl viewModelImpl);

    @FlightsSearchParamsBuilder(searchQueryParamsBuilder = SearchQueryParamsBuilderType.CodeShare)
    @FlightsResultScope
    @NotNull
    public abstract SearchQueryParamsBuilder provideCodeShareFlightsSearchQueryBuilder(@NotNull CodeShareFlightsSearchQueryBuilder impl);
}
