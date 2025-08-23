package com.expedia.bookings.launch;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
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
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$$inlined$flatMapLatest$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$$inlined$flatMapLatest$1 */
/* loaded from: classes4.dex */
public final class C11659x99476435 extends SuspendLambda implements Function3<InterfaceC5606j<? super WarmStartNameItem>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11659x99476435(Continuation continuation, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super WarmStartNameItem> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C11659x99476435 c11659x99476435 = new C11659x99476435(continuation, this.this$0);
        c11659x99476435.L$0 = interfaceC5606j;
        c11659x99476435.L$1 = bool;
        return c11659x99476435.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC5604i interfaceC5604iM25661L;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            if (((Boolean) this.L$1).booleanValue()) {
                final InterfaceC5604i<EGResult<R>> interfaceC5604iLoad = this.this$0.loyaltyAccountSummaryRepo.load(this.this$0.getWarmStartNameQueryParams());
                final PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = this.this$0;
                interfaceC5604iM25661L = C5608k.m25683d0(new InterfaceC5604i<WarmStartNameItem>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$lambda$43$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$lambda$43$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                        final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$lambda$43$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$lambda$43$$inlined$map$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(InterfaceC5606j interfaceC5606j, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                            this.$this_unsafeFlow = interfaceC5606j;
                            this.this$0 = phoneLaunchFragmentViewModelImpl;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
                            /*
                                r18 = this;
                                r0 = r18
                                r1 = r20
                                boolean r2 = r1 instanceof com.expedia.bookings.launch.C11660xac88b16f.AnonymousClass2.AnonymousClass1
                                if (r2 == 0) goto L17
                                r2 = r1
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$lambda$43$$inlined$map$1$2$1 r2 = (com.expedia.bookings.launch.C11660xac88b16f.AnonymousClass2.AnonymousClass1) r2
                                int r3 = r2.label
                                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                                r5 = r3 & r4
                                if (r5 == 0) goto L17
                                int r3 = r3 - r4
                                r2.label = r3
                                goto L1c
                            L17:
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$lambda$43$$inlined$map$1$2$1 r2 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getUserProfileDetails$lambda$43$$inlined$map$1$2$1
                                r2.<init>(r1)
                            L1c:
                                java.lang.Object r1 = r2.result
                                java.lang.Object r3 = du3.C23268a.m68194g()
                                int r4 = r2.label
                                r5 = 1
                                if (r4 == 0) goto L36
                                if (r4 != r5) goto L2e
                                kotlin.ResultKt.m122984b(r1)
                                goto La3
                            L2e:
                                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                                r0.<init>(r1)
                                throw r0
                            L36:
                                kotlin.ResultKt.m122984b(r1)
                                aw3.j r1 = r0.$this_unsafeFlow
                                r4 = r19
                                com.expedia.bookings.platformfeatures.result.EGResult r4 = (com.expedia.bookings.platformfeatures.result.EGResult) r4
                                java.lang.Object r6 = r4.getData()
                                wb.k0$e r6 = (p699wb.LoyaltyAccountSummaryQuery.LoyaltyAccountSummary) r6
                                if (r6 == 0) goto L59
                                wb.k0$h r6 = r6.getTraveler()
                                if (r6 == 0) goto L59
                                re.dz r6 = r6.getLoyaltyAccountTraveler()
                                if (r6 == 0) goto L59
                                java.lang.String r6 = r6.getTitle()
                                if (r6 != 0) goto L5f
                            L59:
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r6 = r0.this$0
                                java.lang.String r6 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getWarmStartNameString$p(r6)
                            L5f:
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r7 = r0.this$0
                                com.expedia.bookings.tracking.IWarmStartNameTracking r7 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTracking$p(r7)
                                int r8 = r6.length()
                                r9 = 20
                                if (r8 > r9) goto L6f
                                r8 = r6
                                goto L75
                            L6f:
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r8 = r0.this$0
                                java.lang.String r8 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getWarmStartNameString$p(r8)
                            L75:
                                r7.trackWarmStartNameView(r5, r8)
                                com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem r10 = new com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem
                                int r7 = r6.length()
                                if (r7 > r9) goto L82
                            L80:
                                r13 = r6
                                goto L89
                            L82:
                                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r0 = r0.this$0
                                java.lang.String r6 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getWarmStartNameString$p(r0)
                                goto L80
                            L89:
                                java.lang.Object r0 = r4.getData()
                                r14 = r0
                                wb.k0$e r14 = (p699wb.LoyaltyAccountSummaryQuery.LoyaltyAccountSummary) r14
                                r16 = 19
                                r17 = 0
                                r11 = 0
                                r12 = 0
                                r15 = 0
                                r10.<init>(r11, r12, r13, r14, r15, r16, r17)
                                r2.label = r5
                                java.lang.Object r0 = r1.emit(r10, r2)
                                if (r0 != r3) goto La3
                                return r3
                            La3:
                                kotlin.Unit r0 = kotlin.Unit.f159932a
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11660xac88b16f.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super WarmStartNameItem> interfaceC5606j2, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j2, phoneLaunchFragmentViewModelImpl), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                }, C4089e1.m18680a(this.this$0), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
            } else {
                this.this$0.tracking.trackWarmStartNameView(false, this.this$0.warmStartNameString);
                if (this.this$0.tnLEvaluator.isVariant(TnLMVTValue.SIGN_IN_TOP_SECTION_HOMEPAGE, true)) {
                    this.this$0.tracking.trackWarmStartSignInView();
                }
                interfaceC5604iM25661L = C5608k.m25661L(new WarmStartNameItem(null, null, this.this$0.warmStartNameString, null, this.this$0.signInTitle, 3, null));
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
