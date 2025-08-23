package com.expedia.flights.network.codeShare.domain;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.data.codeShare.CodeShareFlightsOfferData;
import com.expedia.flights.network.codeShare.CodeShareRepository;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import to.AndroidFlightsSearchCodeShareResultsQuery;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: CodeShareFlightsSearchUseCase.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r0\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/flights/network/codeShare/domain/CodeShareFlightsSearchUseCase;", "", "Lxv3/k0;", "ioCoroutineDispatcher", "Lcom/expedia/flights/network/codeShare/CodeShareRepository;", "codeShareRepository", "<init>", "(Lxv3/k0;Lcom/expedia/flights/network/codeShare/CodeShareRepository;)V", "Lkotlin/Pair;", "Lto/a;", "", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Luz2/d;", "", "Lcom/expedia/flights/data/codeShare/CodeShareFlightsOfferData;", "doWork", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/k0;", "Lcom/expedia/flights/network/codeShare/CodeShareRepository;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CodeShareFlightsSearchUseCase {
    public static final int $stable = 8;

    @NotNull
    private final CodeShareRepository codeShareRepository;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    /* compiled from: CodeShareFlightsSearchUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lxv3/o0;", "Law3/i;", "Luz2/d;", "", "Lcom/expedia/flights/data/codeShare/CodeShareFlightsOfferData;", "<anonymous>", "(Lxv3/o0;)Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2", m123675f = "CodeShareFlightsSearchUseCase.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2 */
    public static final class C145752 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends List<? extends CodeShareFlightsOfferData>>>>, Object> {
        final /* synthetic */ Pair<AndroidFlightsSearchCodeShareResultsQuery, String> $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145752(Pair<AndroidFlightsSearchCodeShareResultsQuery, String> pair, Continuation<? super C145752> continuation) {
            super(2, continuation);
            this.$params = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CodeShareFlightsSearchUseCase.this.new C145752(this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends List<? extends CodeShareFlightsOfferData>>>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends List<CodeShareFlightsOfferData>>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            final InterfaceC5604i<AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data>> codeShareFlightsData = CodeShareFlightsSearchUseCase.this.codeShareRepository.getCodeShareFlightsData(this.$params.m122970e(), this.$params.m122971f());
            return new InterfaceC5604i<AbstractC76863d<? extends List<? extends CodeShareFlightsOfferData>>>() { // from class: com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2$invokeSuspend$$inlined$map$1

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements InterfaceC5606j {
                    final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2$invokeSuspend$$inlined$map$1$2", m123675f = "CodeShareFlightsSearchUseCase.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.expedia.flights.network.codeShare.domain.C14574x53c49d00.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.expedia.flights.network.codeShare.domain.C14574x53c49d00.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase$doWork$2$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L4b
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r4 = r4.$this_unsafeFlow
                            uz2.d r5 = (uz2.AbstractC76863d) r5
                            java.lang.Object r5 = r5.mo240752a()
                            to.a$b r5 = (to.AndroidFlightsSearchCodeShareResultsQuery.Data) r5
                            uz2.d r5 = com.expedia.flights.data.codeShare.CodeShareFlightsOfferDataKt.transformToFlightsOfferData(r5)
                            r0.label = r3
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L4b
                            return r1
                        L4b:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.network.codeShare.domain.C14574x53c49d00.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends List<? extends CodeShareFlightsOfferData>>> interfaceC5606j, Continuation continuation) {
                    Object objCollect = codeShareFlightsData.collect(new AnonymousClass2(interfaceC5606j), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            };
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends List<CodeShareFlightsOfferData>>>> continuation) {
            return ((C145752) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CodeShareFlightsSearchUseCase(@BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 ioCoroutineDispatcher, @NotNull CodeShareRepository codeShareRepository) {
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(codeShareRepository, "codeShareRepository");
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.codeShareRepository = codeShareRepository;
    }

    public final Object doWork(@NotNull Pair<AndroidFlightsSearchCodeShareResultsQuery, String> pair, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends List<CodeShareFlightsOfferData>>>> continuation) {
        return C84078i.m264606g(this.ioCoroutineDispatcher, new C145752(pair, null), continuation);
    }
}
