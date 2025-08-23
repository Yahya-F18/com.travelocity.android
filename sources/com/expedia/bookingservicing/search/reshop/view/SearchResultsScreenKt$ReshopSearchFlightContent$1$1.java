package com.expedia.bookingservicing.search.reshop.view;

import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingInputs;
import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.navigation.compose.BookingServicingScreen;
import com.expedia.bookingservicing.search.reshop.p103vm.ReshopDetailsAndFaresVm;
import du3.C23268a;
import e52.AbstractC24049c;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsNavigateToDetailsAction;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$ReshopSearchFlightContent$1$1", m123675f = "SearchResultsScreen.kt", m123676l = {352}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt$ReshopSearchFlightContent$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReshopDetailsAndFaresVm $detailsAndFaresVm;
    final /* synthetic */ BookingServicingSearchInputs $input;
    final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultsScreenKt$ReshopSearchFlightContent$1$1(ReshopDetailsAndFaresVm reshopDetailsAndFaresVm, Function1<? super BookingServicingAction, Unit> function1, BookingServicingSearchInputs bookingServicingSearchInputs, Continuation<? super SearchResultsScreenKt$ReshopSearchFlightContent$1$1> continuation) {
        super(2, continuation);
        this.$detailsAndFaresVm = reshopDetailsAndFaresVm;
        this.$onAction = function1;
        this.$input = bookingServicingSearchInputs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultsScreenKt$ReshopSearchFlightContent$1$1(this.$detailsAndFaresVm, this.$onAction, this.$input, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5605i0<AbstractC24049c> actionFlow = this.$detailsAndFaresVm.getActionFlow();
            final Function1<BookingServicingAction, Unit> function1 = this.$onAction;
            final BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
            InterfaceC5606j<? super AbstractC24049c> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$ReshopSearchFlightContent$1$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AbstractC24049c) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(AbstractC24049c abstractC24049c, Continuation<? super Unit> continuation) {
                    String obid;
                    BookingServicingSearchInputs bookingServicingSearchInputsCopy$default = null;
                    BookingServicingSearchInputs bookingServicingSearchInputsCopy$default2 = null;
                    if (abstractC24049c instanceof AbstractC24049c.FlightsNavigateToDetails) {
                        Function1<BookingServicingAction, Unit> function12 = function1;
                        String route = BookingServicingScreen.SharedReview.INSTANCE.getRoute();
                        BookingServicingSearchInputs bookingServicingSearchInputs2 = bookingServicingSearchInputs;
                        if (bookingServicingSearchInputs2 != null) {
                            AbstractC24049c.FlightsNavigateToDetails flightsNavigateToDetails = (AbstractC24049c.FlightsNavigateToDetails) abstractC24049c;
                            FlightsNavigateToDetailsAction flightsNavigateToDetails2 = flightsNavigateToDetails.getFlightsNavigateToDetails();
                            if (flightsNavigateToDetails2 == null || (obid = flightsNavigateToDetails2.getObid()) == null) {
                                obid = bookingServicingSearchInputs.getObid();
                            }
                            String str = obid;
                            FlightsNavigateToDetailsAction flightsNavigateToDetails3 = flightsNavigateToDetails.getFlightsNavigateToDetails();
                            bookingServicingSearchInputsCopy$default2 = BookingServicingSearchInputs.copy$default(bookingServicingSearchInputs2, 0, str, flightsNavigateToDetails3 != null ? flightsNavigateToDetails3.getJcid() : null, null, null, null, null, 121, null);
                        }
                        function12.invoke(new BookingServicingAction.NavigateAction(route, new BookingServicingInputs(null, bookingServicingSearchInputsCopy$default2, null, 5, null), null, null, 4, null));
                    } else if (abstractC24049c instanceof AbstractC24049c.FlightsBoundNavigation) {
                        Function1<BookingServicingAction, Unit> function13 = function1;
                        String route2 = BookingServicingScreen.SearchResultsScreen.INSTANCE.getRoute();
                        BookingServicingSearchInputs bookingServicingSearchInputs3 = bookingServicingSearchInputs;
                        if (bookingServicingSearchInputs3 != null) {
                            int legNumber = bookingServicingSearchInputs3.getLegNumber() + 1;
                            FlightsBoundNavigationAction flightsBoundNavigation = ((AbstractC24049c.FlightsBoundNavigation) abstractC24049c).getFlightsBoundNavigation();
                            bookingServicingSearchInputsCopy$default = BookingServicingSearchInputs.copy$default(bookingServicingSearchInputs3, legNumber, null, flightsBoundNavigation != null ? flightsBoundNavigation.getFlightsBoundNavigationJcid() : null, null, null, null, null, 122, null);
                        }
                        function13.invoke(new BookingServicingAction.NavigateAction(route2, new BookingServicingInputs(null, bookingServicingSearchInputsCopy$default, null, 5, null), null, null, 4, null));
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (actionFlow.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SearchResultsScreenKt$ReshopSearchFlightContent$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
