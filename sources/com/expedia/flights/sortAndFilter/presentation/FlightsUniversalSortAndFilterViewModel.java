package com.expedia.flights.sortAndFilter.presentation;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.sortAndFilter.domain.GetFlightsUniversalSortAndFilterUseCase;
import du3.C23268a;
import ie.RangeValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.ContextInput;
import md0.DateValueInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.NumberValueInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p813zj.ShoppingMultiSelectionField;
import p813zj.ShoppingMultiSelectionTileField;
import p813zj.ShoppingRangeCharacteristics;
import p813zj.ShoppingRangeField;
import p813zj.ShoppingRangeFilterOption;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingSortAndFilters;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import xv3.InterfaceC84131v0;

/* compiled from: FlightsUniversalSortAndFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011Jw\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0!2\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0012¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&¨\u0006("}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/presentation/FlightsUniversalSortAndFilterViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/flights/sortAndFilter/domain/GetFlightsUniversalSortAndFilterUseCase;", "getFlightsUniversalSortAndFilterUseCase", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "<init>", "(Lcom/expedia/flights/sortAndFilter/domain/GetFlightsUniversalSortAndFilterUseCase;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/flights/search/FlightsSearchHandler;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lzj/cb;", "universalSortAndFilterResult", "", "setSortAndFilterSearchCriteria", "(ILzj/cb;)V", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/u40;", "context", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/ge3;", "shoppingSearchCriteria", "", "pageHeaderValue", "Lmd0/o91;", "flightsSearchContextInput", "Lmd0/qd1;", "travelerDetailsInput", "Lxv3/v0;", "getFlightsUniversalSortAndFilterData", "(ILjava/util/List;Lmd0/u40;Lmd0/db3;Lmd0/ge3;Ljava/lang/String;Lmd0/o91;Ljava/util/List;)Lxv3/v0;", "Lcom/expedia/flights/sortAndFilter/domain/GetFlightsUniversalSortAndFilterUseCase;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsUniversalSortAndFilterViewModel extends AbstractC4086d1 {

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;

    @NotNull
    private final GetFlightsUniversalSortAndFilterUseCase getFlightsUniversalSortAndFilterUseCase;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: FlightsUniversalSortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/presentation/FlightsUniversalSortAndFilterViewModel$Companion;", "", "<init>", "()V", "Llq/q2;", "getDisplayErrorAnalytics", "()Llq/q2;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FlightsAnalytics getDisplayErrorAnalytics() {
            return new FlightsAnalytics("FLT.SR.SortFilter.Navigation.DisplayError", "Sort and filter display error");
        }

        private Companion() {
        }
    }

    /* compiled from: FlightsUniversalSortAndFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.sortAndFilter.presentation.FlightsUniversalSortAndFilterViewModel$getFlightsUniversalSortAndFilterData$1", m123675f = "FlightsUniversalSortAndFilterViewModel.kt", m123676l = {42}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.sortAndFilter.presentation.FlightsUniversalSortAndFilterViewModel$getFlightsUniversalSortAndFilterData$1 */
    public static final class C151781 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ContextInput $context;
        final /* synthetic */ FlightsSearchContextInput $flightsSearchContextInput;
        final /* synthetic */ List<FlightsJourneyCriteriaInput> $journeyCriteria;
        final /* synthetic */ int $legNumber;
        final /* synthetic */ String $pageHeaderValue;
        final /* synthetic */ ShoppingContextInput $shoppingContext;
        final /* synthetic */ ShoppingSearchCriteriaInput $shoppingSearchCriteria;
        final /* synthetic */ List<FlightsTravelerDetailsInput> $travelerDetailsInput;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C151781(ContextInput contextInput, List<FlightsJourneyCriteriaInput> list, ShoppingContextInput shoppingContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, String str, FlightsSearchContextInput flightsSearchContextInput, List<FlightsTravelerDetailsInput> list2, int i14, Continuation<? super C151781> continuation) {
            super(2, continuation);
            this.$context = contextInput;
            this.$journeyCriteria = list;
            this.$shoppingContext = shoppingContextInput;
            this.$shoppingSearchCriteria = shoppingSearchCriteriaInput;
            this.$pageHeaderValue = str;
            this.$flightsSearchContextInput = flightsSearchContextInput;
            this.$travelerDetailsInput = list2;
            this.$legNumber = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsUniversalSortAndFilterViewModel.this.new C151781(this.$context, this.$journeyCriteria, this.$shoppingContext, this.$shoppingSearchCriteria, this.$pageHeaderValue, this.$flightsSearchContextInput, this.$travelerDetailsInput, this.$legNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C151781 c151781;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                GetFlightsUniversalSortAndFilterUseCase getFlightsUniversalSortAndFilterUseCase = FlightsUniversalSortAndFilterViewModel.this.getFlightsUniversalSortAndFilterUseCase;
                ContextInput contextInput = this.$context;
                List<FlightsJourneyCriteriaInput> list = this.$journeyCriteria;
                ShoppingContextInput shoppingContextInput = this.$shoppingContext;
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.$shoppingSearchCriteria;
                String str = this.$pageHeaderValue;
                FlightsSearchContextInput flightsSearchContextInput = this.$flightsSearchContextInput;
                List<FlightsTravelerDetailsInput> list2 = this.$travelerDetailsInput;
                this.label = 1;
                c151781 = this;
                obj = getFlightsUniversalSortAndFilterUseCase.execute(contextInput, list, shoppingContextInput, shoppingSearchCriteriaInput, str, flightsSearchContextInput, list2, c151781);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                c151781 = this;
            }
            ShoppingSortAndFilters shoppingSortAndFilters = (ShoppingSortAndFilters) obj;
            FlightsUniversalSortAndFilterViewModel.this.flightsSearchHandler.getLegSearchParams().setSortAndFilterResult(c151781.$legNumber, shoppingSortAndFilters);
            if (shoppingSortAndFilters != null) {
                FlightsUniversalSortAndFilterViewModel.this.setSortAndFilterSearchCriteria(c151781.$legNumber, shoppingSortAndFilters);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C151781) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsUniversalSortAndFilterViewModel(@NotNull GetFlightsUniversalSortAndFilterUseCase getFlightsUniversalSortAndFilterUseCase, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull FlightsSearchHandler flightsSearchHandler) {
        Intrinsics.checkNotNullParameter(getFlightsUniversalSortAndFilterUseCase, "getFlightsUniversalSortAndFilterUseCase");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        this.getFlightsUniversalSortAndFilterUseCase = getFlightsUniversalSortAndFilterUseCase;
        this.contextInputProvider = contextInputProvider;
        this.flightsSearchHandler = flightsSearchHandler;
    }

    public static /* synthetic */ InterfaceC84131v0 getFlightsUniversalSortAndFilterData$default(FlightsUniversalSortAndFilterViewModel flightsUniversalSortAndFilterViewModel, int i14, List list, ContextInput contextInput, ShoppingContextInput shoppingContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, String str, FlightsSearchContextInput flightsSearchContextInput, List list2, int i15, Object obj) {
        List travelerDetails;
        if ((i15 & 4) != 0) {
            contextInput = flightsUniversalSortAndFilterViewModel.contextInputProvider.createContextInput(C41063f.m123527n());
        }
        ContextInput contextInput2 = contextInput;
        if ((i15 & 8) != 0) {
            shoppingContextInput = flightsUniversalSortAndFilterViewModel.flightsSearchHandler.getShoppingContextInput(i14);
        }
        ShoppingContextInput shoppingContextInput2 = shoppingContextInput;
        if ((i15 & 16) != 0) {
            shoppingSearchCriteriaInput = flightsUniversalSortAndFilterViewModel.flightsSearchHandler.getLegSearchParams().getSortAndFilterSearchCriteria(i14);
        }
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
        if ((i15 & 32) != 0) {
            FlightsSearchHandler flightsSearchHandler = flightsUniversalSortAndFilterViewModel.flightsSearchHandler;
            FlightSearchParams searchParams = flightsSearchHandler.getSearchParams();
            FlightSearchParams.TripType tripType = searchParams != null ? searchParams.getTripType() : null;
            Intrinsics.m123812g(tripType);
            str = flightsSearchHandler.getPageHeaderValueForSearch(i14, tripType);
        }
        String str2 = str;
        FlightsSearchContextInput flightSearchContextInput = (i15 & 64) != 0 ? flightsUniversalSortAndFilterViewModel.flightsSearchHandler.getFlightSearchContextInput(i14) : flightsSearchContextInput;
        if ((i15 & 128) != 0) {
            FlightSearchParams searchParams2 = flightsUniversalSortAndFilterViewModel.flightsSearchHandler.getSearchParams();
            travelerDetails = searchParams2 != null ? searchParams2.getTravelerDetails() : null;
        } else {
            travelerDetails = list2;
        }
        return flightsUniversalSortAndFilterViewModel.getFlightsUniversalSortAndFilterData(i14, list, contextInput2, shoppingContextInput2, shoppingSearchCriteriaInput2, str2, flightSearchContextInput, travelerDetails);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSortAndFilterSearchCriteria(int legNumber, ShoppingSortAndFilters universalSortAndFilterResult) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c2;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e2;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d2;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M150481f;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        ShoppingRangeFilterOption shoppingRangeFilterOption;
        ShoppingRangeFilterOption.Characteristics characteristics;
        ShoppingRangeFilterOption shoppingRangeFilterOption2;
        ShoppingRangeFilterOption.Selected selected;
        List<ShoppingMultiSelectionField.MultiSelectionOption> listM275005d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<ShoppingSortAndFilters.FilterSection> listM275028e = universalSortAndFilterResult.m275028e();
        List<BooleanValueInput> listM146515a = null;
        if (listM275028e != null) {
            Iterator<T> it = listM275028e.iterator();
            while (it.hasNext()) {
                for (ShoppingSortAndFilterSection.Field field : ((ShoppingSortAndFilters.FilterSection) it.next()).getShoppingSortAndFilterSection().m275883c()) {
                    ShoppingMultiSelectionField shoppingMultiSelectionField = field.getShoppingSortAndFilterField().getShoppingMultiSelectionField();
                    if (shoppingMultiSelectionField != null && (listM275005d = shoppingMultiSelectionField.m275005d()) != null) {
                        for (ShoppingMultiSelectionField.MultiSelectionOption multiSelectionOption : listM275005d) {
                            if (multiSelectionOption.getShoppingSelectableFilterOption().getSelected()) {
                                arrayList.add(new SelectedValueInput(multiSelectionOption.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getId(), multiSelectionOption.getShoppingSelectableFilterOption().getValue()));
                            }
                        }
                    }
                    ShoppingMultiSelectionTileField shoppingMultiSelectionTileField = field.getShoppingSortAndFilterField().getShoppingMultiSelectionTileField();
                    if (shoppingMultiSelectionTileField != null) {
                        for (ShoppingMultiSelectionTileField.TileMultiSelectionOption tileMultiSelectionOption : shoppingMultiSelectionTileField.m275563e()) {
                            if (tileMultiSelectionOption.getShoppingSelectableFilterOption().getSelected()) {
                                arrayList.add(new SelectedValueInput(tileMultiSelectionOption.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getId(), tileMultiSelectionOption.getShoppingSelectableFilterOption().getValue()));
                            }
                        }
                    }
                    ShoppingRangeField shoppingRangeField = field.getShoppingSortAndFilterField().getShoppingRangeField();
                    if (shoppingRangeField != null) {
                        ShoppingRangeField.Range range = shoppingRangeField.getRange();
                        RangeValue rangeValue = (range == null || (shoppingRangeFilterOption2 = range.getShoppingRangeFilterOption()) == null || (selected = shoppingRangeFilterOption2.getSelected()) == null) ? null : selected.getRangeValue();
                        ShoppingRangeField.Range range2 = shoppingRangeField.getRange();
                        ShoppingRangeCharacteristics shoppingRangeCharacteristics = (range2 == null || (shoppingRangeFilterOption = range2.getShoppingRangeFilterOption()) == null || (characteristics = shoppingRangeFilterOption.getCharacteristics()) == null) ? null : characteristics.getShoppingRangeCharacteristics();
                        if (!Intrinsics.m123810e(rangeValue != null ? Integer.valueOf(rangeValue.m101695g()) : null, shoppingRangeCharacteristics != null ? Integer.valueOf(shoppingRangeCharacteristics.m276383e()) : null)) {
                            if (!Intrinsics.m123810e(rangeValue != null ? Integer.valueOf(rangeValue.m101694f()) : null, shoppingRangeCharacteristics != null ? Integer.valueOf(shoppingRangeCharacteristics.m276382d()) : null) && rangeValue != null) {
                                arrayList2.add(new RangeValueInput(rangeValue.getId(), rangeValue.m101694f(), rangeValue.m101695g()));
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            shoppingSearchCriteriaInput = null;
        } else {
            ShoppingSearchCriteriaInput sortAndFilterSearchCriteria = this.flightsSearchHandler.getSortAndFilterSearchCriteria(legNumber);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            shoppingSearchCriteriaInput = new ShoppingSearchCriteriaInput(companion.m146519c((sortAndFilterSearchCriteria == null || (abstractC46506w0M150478c = sortAndFilterSearchCriteria.m150478c()) == null) ? null : abstractC46506w0M150478c.m146515a()), companion.m146519c((sortAndFilterSearchCriteria == null || (abstractC46506w0M150479d = sortAndFilterSearchCriteria.m150479d()) == null) ? null : abstractC46506w0M150479d.m146515a()), companion.m146519c((sortAndFilterSearchCriteria == null || (abstractC46506w0M150480e = sortAndFilterSearchCriteria.m150480e()) == null) ? null : abstractC46506w0M150480e.m146515a()), companion.m146519c(arrayList2), companion.m146519c(arrayList));
        }
        ShoppingSearchCriteriaInput sortAndFilterSearchCriteria2 = this.flightsSearchHandler.getSortAndFilterSearchCriteria(legNumber);
        if (((sortAndFilterSearchCriteria2 == null || (abstractC46506w0M150482g = sortAndFilterSearchCriteria2.m150482g()) == null) ? null : abstractC46506w0M150482g.m146515a()) == null) {
            ShoppingSearchCriteriaInput sortAndFilterSearchCriteria3 = this.flightsSearchHandler.getSortAndFilterSearchCriteria(legNumber);
            if (((sortAndFilterSearchCriteria3 == null || (abstractC46506w0M150481f = sortAndFilterSearchCriteria3.m150481f()) == null) ? null : abstractC46506w0M150481f.m146515a()) == null) {
                ShoppingSearchCriteriaInput sortAndFilterSearchCriteria4 = this.flightsSearchHandler.getSortAndFilterSearchCriteria(legNumber);
                if (((sortAndFilterSearchCriteria4 == null || (abstractC46506w0M150479d2 = sortAndFilterSearchCriteria4.m150479d()) == null) ? null : abstractC46506w0M150479d2.m146515a()) == null) {
                    ShoppingSearchCriteriaInput sortAndFilterSearchCriteria5 = this.flightsSearchHandler.getSortAndFilterSearchCriteria(legNumber);
                    if (((sortAndFilterSearchCriteria5 == null || (abstractC46506w0M150480e2 = sortAndFilterSearchCriteria5.m150480e()) == null) ? null : abstractC46506w0M150480e2.m146515a()) == null) {
                        ShoppingSearchCriteriaInput sortAndFilterSearchCriteria6 = this.flightsSearchHandler.getSortAndFilterSearchCriteria(legNumber);
                        if (sortAndFilterSearchCriteria6 != null && (abstractC46506w0M150478c2 = sortAndFilterSearchCriteria6.m150478c()) != null) {
                            listM146515a = abstractC46506w0M150478c2.m146515a();
                        }
                        if (listM146515a != null || shoppingSearchCriteriaInput == null) {
                            return;
                        }
                        this.flightsSearchHandler.setSortAndFilterSearchCriteria(legNumber, shoppingSearchCriteriaInput);
                    }
                }
            }
        }
    }

    @NotNull
    public final InterfaceC84131v0<Unit> getFlightsUniversalSortAndFilterData(int legNumber, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull ContextInput context, ShoppingContextInput shoppingContext, ShoppingSearchCriteriaInput shoppingSearchCriteria, @NotNull String pageHeaderValue, FlightsSearchContextInput flightsSearchContextInput, List<FlightsTravelerDetailsInput> travelerDetailsInput) {
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        return C84086k.m264623b(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C151781(context, journeyCriteria, shoppingContext, shoppingSearchCriteria, pageHeaderValue, flightsSearchContextInput, travelerDetailsInput, legNumber, null), 2, null);
    }
}
