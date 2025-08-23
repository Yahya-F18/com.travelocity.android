package com.expedia.bookings.launch;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import com.expedia.bookings.platformfeatures.result.EGResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import uz2.AbstractC76863d;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$5", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$5 */
/* loaded from: classes4.dex */
public final class C11678x930f051a extends SuspendLambda implements Function3<InterfaceC5606j<? super RecentlyViewedPropertiesV2Item>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11678x930f051a(Continuation continuation, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super RecentlyViewedPropertiesV2Item> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C11678x930f051a c11678x930f051a = new C11678x930f051a(continuation, this.this$0);
        c11678x930f051a.L$0 = interfaceC5606j;
        c11678x930f051a.L$1 = bool;
        return c11678x930f051a.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC5604i interfaceC5604iM25661L;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            if (this.this$0.shouldLoadRecentlyViewedV2(((Boolean) this.L$1).booleanValue())) {
                final InterfaceC5604i<EGResult<R>> interfaceC5604iLoad = this.this$0.recentlyViewedV2Repo.load(this.this$0.recentlyViewedV2Params);
                interfaceC5604iM25661L = C5608k.m25683d0(new InterfaceC5604i<RecentlyViewedPropertiesV2Item>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$recentlyViewedV2$lambda$26$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$recentlyViewedV2$lambda$26$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$recentlyViewedV2$lambda$26$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$recentlyViewedV2$lambda$26$$inlined$map$1$2$1, reason: invalid class name */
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

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
                            /*
                                r17 = this;
                                r0 = r17
                                r1 = r19
                                boolean r2 = r1 instanceof com.expedia.bookings.launch.C11670xae40571a.AnonymousClass2.AnonymousClass1
                                if (r2 == 0) goto L17
                                r2 = r1
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$recentlyViewedV2$lambda$26$$inlined$map$1$2$1 r2 = (com.expedia.bookings.launch.C11670xae40571a.AnonymousClass2.AnonymousClass1) r2
                                int r3 = r2.label
                                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                                r5 = r3 & r4
                                if (r5 == 0) goto L17
                                int r3 = r3 - r4
                                r2.label = r3
                                goto L1c
                            L17:
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$recentlyViewedV2$lambda$26$$inlined$map$1$2$1 r2 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$recentlyViewedV2$lambda$26$$inlined$map$1$2$1
                                r2.<init>(r1)
                            L1c:
                                java.lang.Object r1 = r2.result
                                java.lang.Object r3 = du3.C23268a.m68194g()
                                int r4 = r2.label
                                r5 = 1
                                if (r4 == 0) goto L35
                                if (r4 != r5) goto L2d
                                kotlin.ResultKt.m122984b(r1)
                                goto L99
                            L2d:
                                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                                r0.<init>(r1)
                                throw r0
                            L35:
                                kotlin.ResultKt.m122984b(r1)
                                aw3.j r0 = r0.$this_unsafeFlow
                                r1 = r18
                                com.expedia.bookings.platformfeatures.result.EGResult r1 = (com.expedia.bookings.platformfeatures.result.EGResult) r1
                                boolean r9 = r1 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Loading
                                if (r9 == 0) goto L51
                                uz2.d$b r4 = new uz2.d$b
                                com.expedia.bookings.platformfeatures.result.EGResult$Loading r1 = (com.expedia.bookings.platformfeatures.result.EGResult.Loading) r1
                                java.lang.Object r1 = r1.getData()
                                r6 = 2
                                r7 = 0
                                r4.<init>(r1, r7, r6, r7)
                                r11 = r4
                                goto L83
                            L51:
                                boolean r4 = r1 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                                if (r4 == 0) goto L69
                                uz2.d$c r10 = new uz2.d$c
                                com.expedia.bookings.platformfeatures.result.EGResult$Success r1 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r1
                                java.lang.Object r11 = r1.getData()
                                r15 = 14
                                r16 = 0
                                r12 = 0
                                r13 = 0
                                r14 = 0
                                r10.<init>(r11, r12, r13, r14, r15, r16)
                            L67:
                                r11 = r10
                                goto L83
                            L69:
                                boolean r4 = r1 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                                if (r4 == 0) goto L9c
                                uz2.d$a r10 = new uz2.d$a
                                com.expedia.bookings.platformfeatures.result.EGResult$Error r1 = (com.expedia.bookings.platformfeatures.result.EGResult.Error) r1
                                java.lang.Object r11 = r1.getData()
                                java.lang.Throwable r12 = r1.getThrowable()
                                r15 = 12
                                r16 = 0
                                r13 = 0
                                r14 = 0
                                r10.<init>(r11, r12, r13, r14, r15, r16)
                                goto L67
                            L83:
                                com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item r6 = new com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item
                                r14 = 107(0x6b, float:1.5E-43)
                                r15 = 0
                                r7 = 0
                                r8 = 0
                                r10 = 0
                                r12 = 0
                                r13 = 0
                                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
                                r2.label = r5
                                java.lang.Object r0 = r0.emit(r6, r2)
                                if (r0 != r3) goto L99
                                return r3
                            L99:
                                kotlin.Unit r0 = kotlin.Unit.f159932a
                                return r0
                            L9c:
                                kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                                r0.<init>()
                                throw r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11670xae40571a.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super RecentlyViewedPropertiesV2Item> interfaceC5606j2, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j2), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                }, C4089e1.m18680a(this.this$0), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new RecentlyViewedPropertiesV2Item(null, null, true, null, new AbstractC76863d.Loading(null, null, 2, null), null, false, 107, null));
            } else {
                interfaceC5604iM25661L = C5608k.m25661L(new RecentlyViewedPropertiesV2Item(null, null, false, null, new AbstractC76863d.Success(null, false, null, null, C41077t.m123590j(), 14, null), null, false, 107, null));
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
