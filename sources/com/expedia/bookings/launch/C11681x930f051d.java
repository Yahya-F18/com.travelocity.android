package com.expedia.bookings.launch;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.GuestsPickerUtils;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p708wl.ChatbotConfigQuery;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$8", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$8 */
/* loaded from: classes4.dex */
public final class C11681x930f051d extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends ChatbotConfigQuery.ChatbotConfig>>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11681x930f051d(Continuation continuation, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super EGResult<? extends ChatbotConfigQuery.ChatbotConfig>> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C11681x930f051d c11681x930f051d = new C11681x930f051d(continuation, this.this$0);
        c11681x930f051d.L$0 = interfaceC5606j;
        c11681x930f051d.L$1 = bool;
        return c11681x930f051d.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC5604i<EGResult<? extends ChatbotConfigQuery.ChatbotConfig>> interfaceC5604iM25661L;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            if (((Boolean) this.L$1).booleanValue()) {
                final InterfaceC5604i<EGResult<R>> interfaceC5604iLoad = this.this$0.chatBotRepo.load(C41063f.m123527n());
                final PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = this.this$0;
                interfaceC5604iM25661L = new InterfaceC5604i<EGResult<? extends ChatbotConfigQuery.ChatbotConfig>>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$chatBotConfig$lambda$32$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$chatBotConfig$lambda$32$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                        final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$chatBotConfig$lambda$32$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {53, GuestsPickerUtils.MAX_RAIL_SENIORS_AGE, 64, 50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$chatBotConfig$lambda$32$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            Object L$2;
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

                        public AnonymousClass2(InterfaceC5606j interfaceC5606j, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                            this.$this_unsafeFlow = interfaceC5606j;
                            this.this$0 = phoneLaunchFragmentViewModelImpl;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:22:0x008d, code lost:
                        
                            if (r2.emit(r5, r0) == r1) goto L48;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:40:0x00e1, code lost:
                        
                            if (r5.emit(r7, r0) == r1) goto L48;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:43:0x0111, code lost:
                        
                            if (r6.emit(r7, r0) == r1) goto L48;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:47:0x012d, code lost:
                        
                            if (r14.emit(r13, r0) == r1) goto L48;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                            /*
                                Method dump skipped, instructions count: 307
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11649x8b8149f8.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super EGResult<? extends ChatbotConfigQuery.ChatbotConfig>> interfaceC5606j2, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j2, phoneLaunchFragmentViewModelImpl), continuation);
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
