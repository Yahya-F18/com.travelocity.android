package com.expedia.legacy.search.recentSearch.p122vm;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.data.AbstractFlightSearchParams;
import com.expedia.bookings.data.flights.RecentSearch;
import com.expedia.cars.utils.Navigation;
import com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78332b;
import ws3.AbstractC80857y;
import xs3.InterfaceC83962c;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: RecentSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\fH¦@¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00150\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\"\u001a\n !*\u0004\u0018\u00010 0 8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020 8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R1\u0010)\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\f !*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00150\u00150(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R%\u0010-\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u00060\u00060(8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R%\u0010/\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u001c0\u001c0(8\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R%\u00101\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u000e0\u000e0(8\u0006¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,R%\u00103\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\f0\f0(8\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b4\u0010,R=\u00106\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 !*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u000105050(8\u0006¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b7\u0010,R\u0016\u00108\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, m122960d2 = {"Lcom/expedia/legacy/search/recentSearch/vm/RecentSearchViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "size", "", "trackRecentSearchCardDisplayed", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "trackRecentSearchCardClicked", "(II)V", "Lcom/expedia/bookings/data/flights/RecentSearch;", "recentSearchParams", "", "shouldRetain", "(Lcom/expedia/bookings/data/flights/RecentSearch;)Z", Navigation.NAV_RECENT_SEARCH_KEY, "deletePastSearch", "(Lcom/expedia/bookings/data/flights/RecentSearch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzs3/g;", "", "consumer", "fetchAllRecentSearches", "(Lzs3/g;)V", "Lxs3/c;", "insertRecentSearch", "(Lcom/expedia/bookings/data/flights/RecentSearch;)Lxs3/c;", "Lcom/expedia/bookings/data/AbstractFlightSearchParams;", "searchParams", "convertSearchParams", "(Lcom/expedia/bookings/data/AbstractFlightSearchParams;)Lcom/expedia/bookings/data/flights/RecentSearch;", "Lws3/y;", "kotlin.jvm.PlatformType", "observeOn", "Lws3/y;", "getObserveOn", "()Lws3/y;", "subscribeOn", "getSubscribeOn", "Lvt3/b;", "recentSearchesObservable", "Lvt3/b;", "getRecentSearchesObservable", "()Lvt3/b;", "fetchRecentSearchesObservable", "getFetchRecentSearchesObservable", "saveRecentSearchObservable", "getSaveRecentSearchObservable", "recentSearchVisibilityObservable", "getRecentSearchVisibilityObservable", "selectedRecentSearch", "getSelectedRecentSearch", "Lkotlin/Pair;", "trackRecentSearchClickObservable", "getTrackRecentSearchClickObservable", "shouldTriggerOmniture", "Z", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "getCoroutineErrorHandler", "()Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "coroutineErrorHandler", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class RecentSearchViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> fetchRecentSearchesObservable;
    private final AbstractC80857y observeOn = C78305b.m245982b();

    @NotNull
    private final C78332b<Boolean> recentSearchVisibilityObservable;

    @NotNull
    private final C78332b<List<RecentSearch>> recentSearchesObservable;

    @NotNull
    private final C78332b<AbstractFlightSearchParams> saveRecentSearchObservable;

    @NotNull
    private final C78332b<RecentSearch> selectedRecentSearch;
    private boolean shouldTriggerOmniture;

    @NotNull
    private final AbstractC80857y subscribeOn;

    @NotNull
    private final C78332b<Pair<Integer, Integer>> trackRecentSearchClickObservable;

    /* compiled from: RecentSearchViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.legacy.search.recentSearch.vm.RecentSearchViewModel$1 */
    public static final class C159171<T> implements InterfaceC88517g {
        public C159171() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$1(RecentSearchViewModel recentSearchViewModel, List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            for (T t14 : it) {
                if (recentSearchViewModel.shouldRetain((RecentSearch) t14)) {
                    arrayList.add(t14);
                }
            }
            if (arrayList.isEmpty()) {
                recentSearchViewModel.getRecentSearchVisibilityObservable().onNext(Boolean.FALSE);
            } else {
                recentSearchViewModel.getRecentSearchVisibilityObservable().onNext(Boolean.TRUE);
                recentSearchViewModel.getRecentSearchesObservable().onNext(arrayList);
                if (recentSearchViewModel.shouldTriggerOmniture) {
                    recentSearchViewModel.trackRecentSearchCardDisplayed(arrayList.size());
                }
            }
            recentSearchViewModel.shouldTriggerOmniture = false;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Unit unit) {
            final RecentSearchViewModel recentSearchViewModel = RecentSearchViewModel.this;
            recentSearchViewModel.fetchAllRecentSearches(new InterfaceC88517g() { // from class: com.expedia.legacy.search.recentSearch.vm.a
                @Override // zs3.InterfaceC88517g
                public final void accept(Object obj) {
                    RecentSearchViewModel.C159171.accept$lambda$1(recentSearchViewModel, (List) obj);
                }
            });
        }
    }

    /* compiled from: RecentSearchViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.legacy.search.recentSearch.vm.RecentSearchViewModel$shouldRetain$1", m123675f = "RecentSearchViewModel.kt", m123676l = {76}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.legacy.search.recentSearch.vm.RecentSearchViewModel$shouldRetain$1 */
    public static final class C159211 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecentSearch $recentSearchParams;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159211(RecentSearch recentSearch, Continuation<? super C159211> continuation) {
            super(2, continuation);
            this.$recentSearchParams = recentSearch;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecentSearchViewModel.this.new C159211(this.$recentSearchParams, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                RecentSearchViewModel recentSearchViewModel = RecentSearchViewModel.this;
                RecentSearch recentSearch = this.$recentSearchParams;
                this.label = 1;
                if (recentSearchViewModel.deletePastSearch(recentSearch, this) == objM68194g) {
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
            return ((C159211) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public RecentSearchViewModel() {
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        this.subscribeOn = abstractC80857yM239500d;
        C78332b<List<RecentSearch>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.recentSearchesObservable = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.fetchRecentSearchesObservable = c78332bM246056c2;
        C78332b<AbstractFlightSearchParams> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.saveRecentSearchObservable = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.recentSearchVisibilityObservable = c78332bM246056c4;
        C78332b<RecentSearch> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.selectedRecentSearch = c78332bM246056c5;
        C78332b<Pair<Integer, Integer>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.trackRecentSearchClickObservable = c78332bM246056c6;
        this.shouldTriggerOmniture = true;
        c78332bM246056c2.subscribe(new C159171());
        c78332bM246056c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.recentSearch.vm.RecentSearchViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(AbstractFlightSearchParams abstractFlightSearchParams) {
                RecentSearchViewModel recentSearchViewModel = RecentSearchViewModel.this;
                Intrinsics.m123812g(abstractFlightSearchParams);
                recentSearchViewModel.insertRecentSearch(recentSearchViewModel.convertSearchParams(abstractFlightSearchParams));
            }
        }, new InterfaceC88517g() { // from class: com.expedia.legacy.search.recentSearch.vm.RecentSearchViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        c78332bM246056c6.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.recentSearch.vm.RecentSearchViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, Integer> pair) {
                RecentSearchViewModel.this.trackRecentSearchCardClicked(pair.m122970e().intValue(), pair.m122971f().intValue());
            }
        });
    }

    public abstract RecentSearch convertSearchParams(@NotNull AbstractFlightSearchParams searchParams);

    public abstract Object deletePastSearch(@NotNull RecentSearch recentSearch, @NotNull Continuation<? super Unit> continuation);

    public abstract void fetchAllRecentSearches(@NotNull InterfaceC88517g<List<RecentSearch>> consumer);

    @NotNull
    public abstract CoroutineNetworkErrorHandler getCoroutineErrorHandler();

    @NotNull
    public final C78332b<Unit> getFetchRecentSearchesObservable() {
        return this.fetchRecentSearchesObservable;
    }

    public AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    @NotNull
    public final C78332b<Boolean> getRecentSearchVisibilityObservable() {
        return this.recentSearchVisibilityObservable;
    }

    @NotNull
    public final C78332b<List<RecentSearch>> getRecentSearchesObservable() {
        return this.recentSearchesObservable;
    }

    @NotNull
    public final C78332b<AbstractFlightSearchParams> getSaveRecentSearchObservable() {
        return this.saveRecentSearchObservable;
    }

    @NotNull
    public final C78332b<RecentSearch> getSelectedRecentSearch() {
        return this.selectedRecentSearch;
    }

    @NotNull
    public AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    @NotNull
    public final C78332b<Pair<Integer, Integer>> getTrackRecentSearchClickObservable() {
        return this.trackRecentSearchClickObservable;
    }

    @NotNull
    public abstract InterfaceC83962c insertRecentSearch(RecentSearch recentSearch);

    public final boolean shouldRetain(@NotNull RecentSearch recentSearchParams) {
        Intrinsics.checkNotNullParameter(recentSearchParams, "recentSearchParams");
        LocalDate localDateNow = LocalDate.now();
        boolean z14 = new LocalDate(recentSearchParams.getStartDate()).isBefore(localDateNow) || (recentSearchParams.getIsRoundTrip() ? new LocalDate(recentSearchParams.getEndDate()).isBefore(localDateNow) : false);
        if (z14) {
            C84086k.m264625d(C4089e1.m18680a(this), getCoroutineErrorHandler().plus(C84060e1.m264495b()), null, new C159211(recentSearchParams, null), 2, null);
        }
        return !z14;
    }

    public abstract void trackRecentSearchCardClicked(int index, int size);

    public abstract void trackRecentSearchCardDisplayed(int size);
}
