package com.expedia.bookings.launch;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import du3.C23268a;
import java.util.List;
import kotlin.C7166j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s73;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$$inlined$flatMapLatest$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$$inlined$flatMapLatest$1 */
/* loaded from: classes4.dex */
public final class C11665xc6eb8d4b extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends MojoItem>>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11665xc6eb8d4b(Continuation continuation, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super List<? extends MojoItem>> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C11665xc6eb8d4b c11665xc6eb8d4b = new C11665xc6eb8d4b(continuation, this.this$0);
        c11665xc6eb8d4b.L$0 = interfaceC5606j;
        c11665xc6eb8d4b.L$1 = bool;
        return c11665xc6eb8d4b.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC5604i<List<? extends MojoItem>> interfaceC5604iM25661L;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            if (((Boolean) this.L$1).booleanValue()) {
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = this.this$0;
                InterfaceC5625s0 flowForMojo = phoneLaunchFragmentViewModelImpl.getFlowForMojo(phoneLaunchFragmentViewModelImpl.mojoRecentSearchesStaysParams, true, s73.f199654l);
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl2 = this.this$0;
                InterfaceC5625s0 flowForMojo2 = phoneLaunchFragmentViewModelImpl2.getFlowForMojo(phoneLaunchFragmentViewModelImpl2.mojoRecentSearchesFlightsParams, true, s73.f199653k);
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl3 = this.this$0;
                InterfaceC5625s0 flowForMojo3 = phoneLaunchFragmentViewModelImpl3.getFlowForMojo(phoneLaunchFragmentViewModelImpl3.mojoRecentSearchesCarsParams, true, s73.f199650h);
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl4 = this.this$0;
                InterfaceC5625s0 flowForMojo4 = phoneLaunchFragmentViewModelImpl4.getFlowForMojo(phoneLaunchFragmentViewModelImpl4.mojoRecentSearchesActivitiesParams, true, s73.f199649g);
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl5 = this.this$0;
                final InterfaceC5604i[] interfaceC5604iArr = (InterfaceC5604i[]) CollectionsKt.m123352q1(C41063f.m123530q(flowForMojo, flowForMojo2, flowForMojo3, flowForMojo4, phoneLaunchFragmentViewModelImpl5.getFlowForMojo(phoneLaunchFragmentViewModelImpl5.mojoRecentSearchesPackagesParams, true, s73.f199655m))).toArray(new InterfaceC5604i[0]);
                interfaceC5604iM25661L = new InterfaceC5604i<List<? extends MojoItem>>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$lambda$22$$inlined$combineToList$1

                    /* compiled from: Zip.kt */
                    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V", "com/expedia/bookings/utils/FlowExtKt$combineToList$$inlined$combine$1$3"}, m122961k = 3, m122962mv = {2, 0, 0})
                    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$lambda$22$$inlined$combineToList$1$3", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {288}, m123677m = "invokeSuspend")
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$lambda$22$$inlined$combineToList$1$3, reason: invalid class name */
                    public static final class AnonymousClass3 extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends MojoItem>>, MojoItem[], Continuation<? super Unit>, Object> {
                        private /* synthetic */ Object L$0;
                        /* synthetic */ Object L$1;
                        int label;

                        public AnonymousClass3(Continuation continuation) {
                            super(3, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(InterfaceC5606j<? super List<? extends MojoItem>> interfaceC5606j, MojoItem[] mojoItemArr, Continuation<? super Unit> continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                            anonymousClass3.L$0 = interfaceC5606j;
                            anonymousClass3.L$1 = mojoItemArr;
                            return anonymousClass3.invokeSuspend(Unit.f159932a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objM68194g = C23268a.m68194g();
                            int i14 = this.label;
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                                List listM123250c1 = ArraysKt___ArraysKt.m123250c1((Object[]) this.L$1);
                                this.label = 1;
                                if (interfaceC5606j.emit(listM123250c1, this) == objM68194g) {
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

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super List<? extends MojoItem>> interfaceC5606j2, Continuation continuation) {
                        final InterfaceC5604i[] interfaceC5604iArr2 = interfaceC5604iArr;
                        Object objM30397a = C7166j.m30397a(interfaceC5606j2, interfaceC5604iArr2, new Function0<MojoItem[]>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$lambda$22$$inlined$combineToList$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final MojoItem[] invoke() {
                                return new MojoItem[interfaceC5604iArr2.length];
                            }
                        }, new AnonymousClass3(null), continuation);
                        return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
                    }
                };
            } else if (this.this$0.tnLEvaluator.isVariant(TnLMVTValue.MOJO_RECENT_SEARCHES, true)) {
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl6 = this.this$0;
                final InterfaceC5604i[] interfaceC5604iArr2 = (InterfaceC5604i[]) CollectionsKt.m123352q1(C41062e.m123518e(PhoneLaunchFragmentViewModelImpl.getFlowForMojo$default(phoneLaunchFragmentViewModelImpl6, phoneLaunchFragmentViewModelImpl6.mojoRecentSearchesAllLOBsParams, false, null, 6, null))).toArray(new InterfaceC5604i[0]);
                interfaceC5604iM25661L = new InterfaceC5604i<List<? extends MojoItem>>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$lambda$22$$inlined$combineToList$2

                    /* compiled from: Zip.kt */
                    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V", "com/expedia/bookings/utils/FlowExtKt$combineToList$$inlined$combine$1$3"}, m122961k = 3, m122962mv = {2, 0, 0})
                    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$lambda$22$$inlined$combineToList$2$3", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {288}, m123677m = "invokeSuspend")
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$lambda$22$$inlined$combineToList$2$3, reason: invalid class name */
                    public static final class AnonymousClass3 extends SuspendLambda implements Function3<InterfaceC5606j<? super List<? extends MojoItem>>, MojoItem[], Continuation<? super Unit>, Object> {
                        private /* synthetic */ Object L$0;
                        /* synthetic */ Object L$1;
                        int label;

                        public AnonymousClass3(Continuation continuation) {
                            super(3, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(InterfaceC5606j<? super List<? extends MojoItem>> interfaceC5606j, MojoItem[] mojoItemArr, Continuation<? super Unit> continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                            anonymousClass3.L$0 = interfaceC5606j;
                            anonymousClass3.L$1 = mojoItemArr;
                            return anonymousClass3.invokeSuspend(Unit.f159932a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objM68194g = C23268a.m68194g();
                            int i14 = this.label;
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                                List listM123250c1 = ArraysKt___ArraysKt.m123250c1((Object[]) this.L$1);
                                this.label = 1;
                                if (interfaceC5606j.emit(listM123250c1, this) == objM68194g) {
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

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super List<? extends MojoItem>> interfaceC5606j2, Continuation continuation) {
                        final InterfaceC5604i[] interfaceC5604iArr3 = interfaceC5604iArr2;
                        Object objM30397a = C7166j.m30397a(interfaceC5606j2, interfaceC5604iArr3, new Function0<MojoItem[]>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoRecentSearchesData$lambda$22$$inlined$combineToList$2.2
                            @Override // kotlin.jvm.functions.Function0
                            public final MojoItem[] invoke() {
                                return new MojoItem[interfaceC5604iArr3.length];
                            }
                        }, new AnonymousClass3(null), continuation);
                        return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
                    }
                };
            } else {
                interfaceC5604iM25661L = C5608k.m25661L(C41062e.m123518e(new MojoItem(null, this.this$0.mojoRecentSearchesAllLOBsParams.getMojoContext().getPlacementId(), null, null, false, false, null, null, 236, null)));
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
