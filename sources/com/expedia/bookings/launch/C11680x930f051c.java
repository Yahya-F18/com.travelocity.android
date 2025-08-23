package com.expedia.bookings.launch;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionParams;
import d00.TripsReviewCollectionQuery;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$7", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$7 */
/* loaded from: classes4.dex */
public final class C11680x930f051c extends SuspendLambda implements Function3<InterfaceC5606j<? super TripsReviewCollectionQuery.TripsReviewCollection>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11680x930f051c(Continuation continuation, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super TripsReviewCollectionQuery.TripsReviewCollection> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C11680x930f051c c11680x930f051c = new C11680x930f051c(continuation, this.this$0);
        c11680x930f051c.L$0 = interfaceC5606j;
        c11680x930f051c.L$1 = bool;
        return c11680x930f051c.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC5604i<TripsReviewCollectionQuery.TripsReviewCollection> interfaceC5604iM25661L;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            boolean zBooleanValue = ((Boolean) this.L$1).booleanValue();
            final TripReviewCollectionParams tripReviewCollectionParams = new TripReviewCollectionParams(true, true, null, 4, null);
            if (zBooleanValue) {
                final InterfaceC5604i<EGResult<R>> interfaceC5604iLoad = this.this$0.tripReviewCollectionRepo.load(tripReviewCollectionParams);
                final PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = this.this$0;
                interfaceC5604iM25661L = new InterfaceC5604i<TripsReviewCollectionQuery.TripsReviewCollection>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$tripsReviewCollectionStateFlow$lambda$30$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$tripsReviewCollectionStateFlow$lambda$30$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ TripReviewCollectionParams $params$inlined;
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                        final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$tripsReviewCollectionStateFlow$lambda$30$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$tripsReviewCollectionStateFlow$lambda$30$$inlined$map$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(InterfaceC5606j interfaceC5606j, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, TripReviewCollectionParams tripReviewCollectionParams) {
                            this.$this_unsafeFlow = interfaceC5606j;
                            this.this$0 = phoneLaunchFragmentViewModelImpl;
                            this.$params$inlined = tripReviewCollectionParams;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                            /*
                                r6 = this;
                                boolean r0 = r8 instanceof com.expedia.bookings.launch.C11689x3a9d974e.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r8
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$tripsReviewCollectionStateFlow$lambda$30$$inlined$map$1$2$1 r0 = (com.expedia.bookings.launch.C11689x3a9d974e.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$tripsReviewCollectionStateFlow$lambda$30$$inlined$map$1$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$tripsReviewCollectionStateFlow$lambda$30$$inlined$map$1$2$1
                                r0.<init>(r8)
                            L18:
                                java.lang.Object r8 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L32
                                if (r2 != r3) goto L2a
                                kotlin.ResultKt.m122984b(r8)
                                goto Lbd
                            L2a:
                                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                                r6.<init>(r7)
                                throw r6
                            L32:
                                kotlin.ResultKt.m122984b(r8)
                                aw3.j r8 = r6.$this_unsafeFlow
                                com.expedia.bookings.platformfeatures.result.EGResult r7 = (com.expedia.bookings.platformfeatures.result.EGResult) r7
                                boolean r2 = r7 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                                if (r2 == 0) goto L66
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r2 = r6.this$0
                                com.expedia.bookings.tracking.ReviewCollectionTracking r2 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTripReviewCollectionTracking$p(r2)
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r4 = r6.this$0
                                com.expedia.account.user.IUserStateManager r4 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUserStateManager$p(r4)
                                com.expedia.bookings.platformfeatures.user.IUserSource r4 = r4.getUserSource()
                                java.lang.Long r4 = r4.getTuid()
                                r5 = r7
                                com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = (com.expedia.bookings.platformfeatures.result.EGResult.Error) r5
                                java.lang.Throwable r5 = r5.getThrowable()
                                com.expedia.bookings.services.reviewcollection.TripReviewCollectionParams r6 = r6.$params$inlined
                                md0.d63 r6 = r6.getCtaLocation()
                                java.lang.String r6 = r6.name()
                                r2.logReviewCollectionFailed(r4, r5, r6)
                                goto Lb0
                            L66:
                                boolean r2 = r7 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                                if (r2 == 0) goto Lb0
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r2 = r6.this$0
                                com.expedia.bookings.tracking.ReviewCollectionTracking r2 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTripReviewCollectionTracking$p(r2)
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r4 = r6.this$0
                                com.expedia.account.user.IUserStateManager r4 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUserStateManager$p(r4)
                                com.expedia.bookings.platformfeatures.user.IUserSource r4 = r4.getUserSource()
                                java.lang.Long r4 = r4.getTuid()
                                r5 = r7
                                com.expedia.bookings.platformfeatures.result.EGResult$Success r5 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r5
                                java.lang.Object r5 = r5.getData()
                                d00.e$h r5 = (d00.TripsReviewCollectionQuery.TripsReviewCollection) r5
                                d00.e$f r5 = r5.getReviewsCarousel()
                                if (r5 == 0) goto La2
                                d00.e$a r5 = r5.getCarousel()
                                if (r5 == 0) goto La2
                                java.util.List r5 = r5.m61718a()
                                if (r5 == 0) goto La2
                                int r5 = r5.size()
                                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r5)
                                goto La3
                            La2:
                                r5 = 0
                            La3:
                                com.expedia.bookings.services.reviewcollection.TripReviewCollectionParams r6 = r6.$params$inlined
                                md0.d63 r6 = r6.getCtaLocation()
                                java.lang.String r6 = r6.name()
                                r2.logReviewCollectionLoaded(r4, r5, r6)
                            Lb0:
                                java.lang.Object r6 = r7.getData()
                                r0.label = r3
                                java.lang.Object r6 = r8.emit(r6, r0)
                                if (r6 != r1) goto Lbd
                                return r1
                            Lbd:
                                kotlin.Unit r6 = kotlin.Unit.f159932a
                                return r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11689x3a9d974e.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super TripsReviewCollectionQuery.TripsReviewCollection> interfaceC5606j2, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j2, phoneLaunchFragmentViewModelImpl, tripReviewCollectionParams), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
            } else {
                interfaceC5604iM25661L = C5608k.m25661L(null);
            }
            this.label = 1;
            if (C5608k.m25712y(interfaceC5606j, interfaceC5604iM25661L, this) == objM68194g) {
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
}
