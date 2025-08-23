package com.expedia.bookings.launch;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem;
import com.expedia.bookings.platformfeatures.result.EGResult;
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
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$11", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$11 */
/* loaded from: classes4.dex */
public final class C11674xced19ddb extends SuspendLambda implements Function3<InterfaceC5606j<? super OneKeyLoyaltyBannerItem>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11674xced19ddb(Continuation continuation, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super OneKeyLoyaltyBannerItem> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C11674xced19ddb c11674xced19ddb = new C11674xced19ddb(continuation, this.this$0);
        c11674xced19ddb.L$0 = interfaceC5606j;
        c11674xced19ddb.L$1 = bool;
        return c11674xced19ddb.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC5604i interfaceC5604iM25661L;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            ((Boolean) this.L$1).getClass();
            if (this.this$0.isOneKeyEnabledSource.isOneKeyEnabled()) {
                final InterfaceC5604i<EGResult<R>> interfaceC5604iLoad = this.this$0.oneKeyLoyaltyBannerRepo.load(this.this$0.oneKeyLoyaltyBannerQueryParams);
                interfaceC5604iM25661L = C5608k.m25683d0(new InterfaceC5604i<OneKeyLoyaltyBannerItem>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$oneKeyBanner$lambda$48$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$oneKeyBanner$lambda$48$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$oneKeyBanner$lambda$48$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$oneKeyBanner$lambda$48$$inlined$map$1$2$1, reason: invalid class name */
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
                        /* JADX WARN: Type inference failed for: r13v4, types: [com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem] */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                            /*
                                r11 = this;
                                boolean r0 = r13 instanceof com.expedia.bookings.launch.C11668x1671733d.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r13
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$oneKeyBanner$lambda$48$$inlined$map$1$2$1 r0 = (com.expedia.bookings.launch.C11668x1671733d.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$oneKeyBanner$lambda$48$$inlined$map$1$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$oneKeyBanner$lambda$48$$inlined$map$1$2$1
                                r0.<init>(r13)
                            L18:
                                java.lang.Object r13 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r13)
                                goto L64
                            L29:
                                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                                r11.<init>(r12)
                                throw r11
                            L31:
                                kotlin.ResultKt.m122984b(r13)
                                aw3.j r11 = r11.$this_unsafeFlow
                                com.expedia.bookings.platformfeatures.result.EGResult r12 = (com.expedia.bookings.platformfeatures.result.EGResult) r12
                                java.lang.Object r12 = r12.getData()
                                r5 = r12
                                sw.a$b r5 = (p604sw.AndroidOneKeyLoyaltyBannerQuery.Data) r5
                                r12 = 0
                                if (r5 == 0) goto L47
                                sw.a$h r13 = r5.getOneKeyLoyaltyBanner()
                                goto L48
                            L47:
                                r13 = r12
                            L48:
                                if (r13 == 0) goto L5b
                                com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem r13 = new com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem
                                uz2.d$c r4 = new uz2.d$c
                                r9 = 14
                                r10 = 0
                                r6 = 0
                                r7 = 0
                                r8 = 0
                                r4.<init>(r5, r6, r7, r8, r9, r10)
                                r13.<init>(r12, r4, r3, r12)
                                r12 = r13
                            L5b:
                                r0.label = r3
                                java.lang.Object r11 = r11.emit(r12, r0)
                                if (r11 != r1) goto L64
                                return r1
                            L64:
                                kotlin.Unit r11 = kotlin.Unit.f159932a
                                return r11
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11668x1671733d.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super OneKeyLoyaltyBannerItem> interfaceC5606j2, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j2), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                }, C4089e1.m18680a(this.this$0), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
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
