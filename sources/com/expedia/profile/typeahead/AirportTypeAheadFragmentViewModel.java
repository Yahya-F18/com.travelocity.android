package com.expedia.profile.typeahead;

import aw3.InterfaceC5595d0;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.CompositeDisposableProvider;
import com.expedia.profile.utils.TypeaheadFlowProvider;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: AirportTypeAheadFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/profile/typeahead/AirportTypeAheadFragmentViewModel;", "Lcom/expedia/bookings/androidcommon/typeahead/TypeAheadFragmentViewModel;", "Lcom/expedia/profile/typeahead/FlightPreferenceSuggestionAdapter;", "adapter", "Lcom/expedia/profile/utils/TypeaheadFlowProvider;", "flowProvider", "Lxv3/k0;", "ioCoroutineDispatcher", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lcom/expedia/bookings/utils/CompositeDisposableProvider;", "compositeProvider", "<init>", "(Lcom/expedia/profile/typeahead/FlightPreferenceSuggestionAdapter;Lcom/expedia/profile/utils/TypeaheadFlowProvider;Lxv3/k0;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lcom/expedia/bookings/utils/CompositeDisposableProvider;)V", "", "airportCode", "", "submit", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "completion", "setSubmitCompletion", "(Lkotlin/jvm/functions/Function0;)V", "onDestroy", "()V", "Lcom/expedia/profile/typeahead/FlightPreferenceSuggestionAdapter;", "getAdapter", "()Lcom/expedia/profile/typeahead/FlightPreferenceSuggestionAdapter;", "Lxv3/k0;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lxv3/b2;", "currentJob", "Lxv3/b2;", "Law3/d0;", "resultFlow", "Law3/d0;", "finishFragmentCompletion", "Lkotlin/jvm/functions/Function0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AirportTypeAheadFragmentViewModel implements TypeAheadFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final FlightPreferenceSuggestionAdapter adapter;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final CoroutineHelper coroutineHelper;
    private InterfaceC84046b2 currentJob;
    private Function0<Unit> finishFragmentCompletion;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final InterfaceC5595d0<String> resultFlow;

    /* compiled from: AirportTypeAheadFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.typeahead.AirportTypeAheadFragmentViewModel$submit$1", m123675f = "AirportTypeAheadFragmentViewModel.kt", m123676l = {RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.typeahead.AirportTypeAheadFragmentViewModel$submit$1 */
    public static final class C178191 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $airportCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C178191(String str, Continuation<? super C178191> continuation) {
            super(2, continuation);
            this.$airportCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AirportTypeAheadFragmentViewModel.this.new C178191(this.$airportCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AirportTypeAheadFragmentViewModel.this.resultFlow;
                String str = this.$airportCode;
                this.label = 1;
                if (interfaceC5595d0.emit(str, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C178191) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AirportTypeAheadFragmentViewModel(@NotNull FlightPreferenceSuggestionAdapter adapter, @NotNull TypeaheadFlowProvider flowProvider, @NotNull AbstractC84087k0 ioCoroutineDispatcher, @NotNull CoroutineHelper coroutineHelper, @NotNull CompositeDisposableProvider compositeProvider) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(flowProvider, "flowProvider");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(compositeProvider, "compositeProvider");
        this.adapter = adapter;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.coroutineHelper = coroutineHelper;
        C83961b c83961bProvide = compositeProvider.provide();
        this.compositeDisposable = c83961bProvide;
        this.resultFlow = flowProvider.getFlow();
        InterfaceC83962c interfaceC83962cSubscribe = getAdapter().getViewModel().getSuggestionSelectedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.profile.typeahead.AirportTypeAheadFragmentViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(SearchSuggestion searchSuggestion) {
                SuggestionV4.Airport airport;
                SuggestionV4.HierarchyInfo hierarchyInfo = searchSuggestion.getSuggestionV4().hierarchyInfo;
                AirportTypeAheadFragmentViewModel.this.submit((hierarchyInfo == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961bProvide);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submit(String airportCode) {
        if (airportCode != null) {
            Function0<Unit> function0 = null;
            this.currentJob = C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new C178191(airportCode, null), 3, null);
            Function0<Unit> function02 = this.finishFragmentCompletion;
            if (function02 == null) {
                Intrinsics.m123828w("finishFragmentCompletion");
            } else {
                function0 = function02;
            }
            function0.invoke();
        }
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel
    public void onDestroy() {
        InterfaceC84046b2 interfaceC84046b2 = this.currentJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.compositeDisposable.dispose();
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel
    public void setSubmitCompletion(@NotNull Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.finishFragmentCompletion = completion;
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel
    @NotNull
    public FlightPreferenceSuggestionAdapter getAdapter() {
        return this.adapter;
    }
}
