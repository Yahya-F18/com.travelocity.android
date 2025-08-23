package com.expedia.search.p140ui.startsearch;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.services.trips.RecentSearchRepo;
import com.expedia.search.lobselector.LobSelectorBlockFactory;
import com.expedia.search.p140ui.searchhub.SearchFormBlockFactory;
import com.expedia.search.p141vo.LobSelectorBlock;
import com.expedia.search.p141vo.SearchFormBlock;
import com.expedia.search.p141vo.StartSearchState;
import com.expedia.search.performance.SearchKeyComponents;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.DealsEntryPointQuery;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: StartSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BZ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R%\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u0016\u0010(\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u000101008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001c\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0012008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00103R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:09008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00103R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0019008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00103R \u0010>\u001a\b\u0012\u0004\u0012\u00020=048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lcom/expedia/search/ui/startsearch/StartSearchViewModelImpl;", "Lcom/expedia/search/ui/startsearch/StartSearchViewModel;", "Lcom/expedia/search/lobselector/LobSelectorBlockFactory;", "lobSelectorBlockFactory", "Lcom/expedia/search/ui/searchhub/SearchFormBlockFactory;", "searchFormBlockFactory", "Lcom/expedia/bookings/services/trips/RecentSearchRepo;", "recentSearchRepo", "Lcom/expedia/search/ui/startsearch/StartSearchPresenter;", "presenter", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/search/performance/SearchKeyComponents;", "searchKeyComponents", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "", "Lme/a$b;", "Lkotlin/jvm/JvmSuppressWildcards;", "dealsEntryPointRepo", "<init>", "(Lcom/expedia/search/lobselector/LobSelectorBlockFactory;Lcom/expedia/search/ui/searchhub/SearchFormBlockFactory;Lcom/expedia/bookings/services/trips/RecentSearchRepo;Lcom/expedia/search/ui/startsearch/StartSearchPresenter;Lcom/expedia/bookings/platformfeatures/user/UserState;Ltj0/c0;Lcom/expedia/search/performance/SearchKeyComponents;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;)V", "fetchDealDiscoveryData", "()V", "", "forceRefresh", "fromPullRefresh", "refresh", "(ZZ)V", "Lcom/expedia/search/performance/SearchKeyComponents$SearchScreen;", "searchScreen", "startSearchPerformanceTracker", "(Lcom/expedia/search/performance/SearchKeyComponents$SearchScreen;)V", "Lcom/expedia/bookings/services/trips/RecentSearchRepo;", "Lcom/expedia/search/ui/startsearch/StartSearchPresenter;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Ltj0/c0;", "Lcom/expedia/search/performance/SearchKeyComponents;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "isDealDiscoveryDataLoaded", "Z", "Lcom/expedia/search/vo/LobSelectorBlock;", "lobSelectorBlock", "Lcom/expedia/search/vo/LobSelectorBlock;", "Lcom/expedia/search/vo/SearchFormBlock;", "searchFormBlock", "Lcom/expedia/search/vo/SearchFormBlock;", "Law3/e0;", "", "expId", "Law3/e0;", "Law3/i;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "recentSearches", "Law3/i;", "_dealDiscoveryData", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "recentSearchLoadStatus", "pullRefreshing", "Lcom/expedia/search/vo/StartSearchState;", "state", "getState", "()Law3/i;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class StartSearchViewModelImpl extends StartSearchViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<DealsEntryPointQuery.Data> _dealDiscoveryData;

    @NotNull
    private final RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data> dealsEntryPointRepo;

    @NotNull
    private final InterfaceC5597e0<String> expId;
    private boolean isDealDiscoveryDataLoaded;

    @NotNull
    private final LobSelectorBlock lobSelectorBlock;

    @NotNull
    private final StartSearchPresenter presenter;

    @NotNull
    private final InterfaceC5597e0<Boolean> pullRefreshing;

    @NotNull
    private final InterfaceC5597e0<EGResult<SDUITripsRecentSearches>> recentSearchLoadStatus;

    @NotNull
    private final RecentSearchRepo recentSearchRepo;

    @NotNull
    private final InterfaceC5604i<SDUITripsRecentSearchesSuccess> recentSearches;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final SearchFormBlock searchFormBlock;

    @NotNull
    private final SearchKeyComponents searchKeyComponents;

    @NotNull
    private final InterfaceC5604i<StartSearchState> state;

    @NotNull
    private final UserState userState;

    /* compiled from: StartSearchViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1", m123675f = "StartSearchViewModel.kt", m123676l = {128}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1 */
    public static final class C178691 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C178691(Continuation<? super C178691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StartSearchViewModelImpl.this.new C178691(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC5604i<EGResult<R>> interfaceC5604iLoad = StartSearchViewModelImpl.this.dealsEntryPointRepo.load(Unit.f159932a);
                InterfaceC5625s0 interfaceC5625s0M25683d0 = C5608k.m25683d0(new InterfaceC5604i<DealsEntryPointQuery.Data>() { // from class: com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1$invokeSuspend$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1$invokeSuspend$$inlined$map$1$2", m123675f = "StartSearchViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
                            this.$this_unsafeFlow = interfaceC5606j;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.expedia.search.p140ui.startsearch.C17868xa83acfe5.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.expedia.search.p140ui.startsearch.C17868xa83acfe5.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.expedia.search.ui.startsearch.StartSearchViewModelImpl$fetchDealDiscoveryData$1$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L45
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r4 = r4.$this_unsafeFlow
                                com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                                java.lang.Object r5 = r5.getData()
                                r0.label = r3
                                java.lang.Object r4 = r4.emit(r5, r0)
                                if (r4 != r1) goto L45
                                return r1
                            L45:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.search.p140ui.startsearch.C17868xa83acfe5.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super DealsEntryPointQuery.Data> interfaceC5606j, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                }, C4089e1.m18680a(StartSearchViewModelImpl.this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
                final StartSearchViewModelImpl startSearchViewModelImpl = StartSearchViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.search.ui.startsearch.StartSearchViewModelImpl.fetchDealDiscoveryData.1.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((DealsEntryPointQuery.Data) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(DealsEntryPointQuery.Data data, Continuation<? super Unit> continuation) {
                        startSearchViewModelImpl.isDealDiscoveryDataLoaded = true;
                        startSearchViewModelImpl._dealDiscoveryData.setValue(data);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0M25683d0.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C178691) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: StartSearchViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.search.ui.startsearch.StartSearchViewModelImpl$refresh$1", m123675f = "StartSearchViewModel.kt", m123676l = {93}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.search.ui.startsearch.StartSearchViewModelImpl$refresh$1 */
    public static final class C178701 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $fromPullRefresh;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C178701(boolean z14, String str, Continuation<? super C178701> continuation) {
            super(2, continuation);
            this.$fromPullRefresh = z14;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StartSearchViewModelImpl.this.new C178701(this.$fromPullRefresh, this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo279917fetchRecentSearchesgIAlus;
            EGResult success;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                StartSearchViewModelImpl.this.pullRefreshing.setValue(Boxing.m123669a(this.$fromPullRefresh));
                StartSearchViewModelImpl.this.recentSearchLoadStatus.setValue(new EGResult.Loading(null));
                RecentSearchRepo recentSearchRepo = StartSearchViewModelImpl.this.recentSearchRepo;
                String str = this.$userId;
                this.label = 1;
                objMo279917fetchRecentSearchesgIAlus = recentSearchRepo.mo279917fetchRecentSearchesgIAlus(str, this);
                if (objMo279917fetchRecentSearchesgIAlus == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                objMo279917fetchRecentSearchesgIAlus = ((Result) obj).getValue();
            }
            InterfaceC5597e0 interfaceC5597e0 = StartSearchViewModelImpl.this.recentSearchLoadStatus;
            if (Result.m122979g(objMo279917fetchRecentSearchesgIAlus)) {
                Throwable thM122977e = Result.m122977e(objMo279917fetchRecentSearchesgIAlus);
                Intrinsics.m123812g(thM122977e);
                success = new EGResult.Error(null, thM122977e);
            } else {
                ResultKt.m122984b(objMo279917fetchRecentSearchesgIAlus);
                success = new EGResult.Success(objMo279917fetchRecentSearchesgIAlus);
            }
            interfaceC5597e0.setValue(success);
            StartSearchViewModelImpl.this.pullRefreshing.setValue(Boxing.m123669a(false));
            if (!StartSearchViewModelImpl.this.isDealDiscoveryDataLoaded) {
                StartSearchViewModelImpl.this.fetchDealDiscoveryData();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C178701) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public StartSearchViewModelImpl(@NotNull LobSelectorBlockFactory lobSelectorBlockFactory, @NotNull SearchFormBlockFactory searchFormBlockFactory, @NotNull RecentSearchRepo recentSearchRepo, @NotNull StartSearchPresenter presenter, @NotNull UserState userState, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull SearchKeyComponents searchKeyComponents, @NotNull RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data> dealsEntryPointRepo) {
        Intrinsics.checkNotNullParameter(lobSelectorBlockFactory, "lobSelectorBlockFactory");
        Intrinsics.checkNotNullParameter(searchFormBlockFactory, "searchFormBlockFactory");
        Intrinsics.checkNotNullParameter(recentSearchRepo, "recentSearchRepo");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(searchKeyComponents, "searchKeyComponents");
        Intrinsics.checkNotNullParameter(dealsEntryPointRepo, "dealsEntryPointRepo");
        this.recentSearchRepo = recentSearchRepo;
        this.presenter = presenter;
        this.userState = userState;
        this.rumTrackerProvider = rumTrackerProvider;
        this.searchKeyComponents = searchKeyComponents;
        this.dealsEntryPointRepo = dealsEntryPointRepo;
        this.lobSelectorBlock = lobSelectorBlockFactory.createLobSelectorBlock();
        this.searchFormBlock = searchFormBlockFactory.createSearchFormBlock();
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a(userState.getExpediaUserId());
        this.expId = interfaceC5597e0M25784a;
        InterfaceC5604i<SDUITripsRecentSearchesSuccess> interfaceC5604iM25671V = C5608k.m25671V(C5608k.m25697k0(interfaceC5597e0M25784a, new StartSearchViewModelImpl$special$$inlined$flatMapLatest$1(null, recentSearchRepo)), new StartSearchViewModelImpl$recentSearches$2(null));
        this.recentSearches = interfaceC5604iM25671V;
        InterfaceC5597e0<DealsEntryPointQuery.Data> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._dealDiscoveryData = interfaceC5597e0M25784a2;
        InterfaceC5597e0<EGResult<SDUITripsRecentSearches>> interfaceC5597e0M25784a3 = C5629u0.m25784a(new EGResult.Loading(null));
        this.recentSearchLoadStatus = interfaceC5597e0M25784a3;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a4 = C5629u0.m25784a(Boolean.FALSE);
        this.pullRefreshing = interfaceC5597e0M25784a4;
        this.state = C5608k.m25700m(interfaceC5604iM25671V, interfaceC5597e0M25784a3, interfaceC5597e0M25784a4, interfaceC5597e0M25784a2, new StartSearchViewModelImpl$state$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchDealDiscoveryData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C178691(null), 3, null);
    }

    @Override // com.expedia.search.p140ui.startsearch.StartSearchViewModel
    @NotNull
    public InterfaceC5604i<StartSearchState> getState() {
        return this.state;
    }

    @Override // com.expedia.search.p140ui.startsearch.StartSearchViewModel
    public void refresh(boolean forceRefresh, boolean fromPullRefresh) {
        String expediaUserId = this.userState.getExpediaUserId();
        this.expId.setValue(expediaUserId);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C178701(fromPullRefresh, expediaUserId, null), 3, null);
    }

    @Override // com.expedia.search.p140ui.startsearch.StartSearchViewModel
    public void startSearchPerformanceTracker(@NotNull SearchKeyComponents.SearchScreen searchScreen) {
        Intrinsics.checkNotNullParameter(searchScreen, "searchScreen");
        this.rumTrackerProvider.trackEvent(new ViewInit(searchScreen.mapToScreenId().getId(), searchScreen.mapToScreenId().getId(), this.searchKeyComponents.getKeyComponentsIds(searchScreen), null, 8, null));
    }
}
