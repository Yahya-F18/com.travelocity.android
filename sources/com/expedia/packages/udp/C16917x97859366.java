package com.expedia.packages.udp;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import ci1.CallBackMessage;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ActivityUpdateInput;
import md0.FlightNaturalKeyInput;
import p699wb.AndroidMishopSharedUIUpdateProductMutation;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: BaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V", "com/expedia/packages/common/BaseViewModel$addJob$1"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$makeProductUpdateCall$$inlined$addJob$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {50}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$makeProductUpdateCall$$inlined$addJob$1 */
/* loaded from: classes6.dex */
public final class C16917x97859366 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActivityUpdateInput $activityInput$inlined;
    final /* synthetic */ CallBackMessage $callBackMessage$inlined;
    final /* synthetic */ List $flightsInput$inlined;
    final /* synthetic */ String $priceToken$inlined;
    final /* synthetic */ String $sessionID$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "T", "Lxv3/o0;", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "<anonymous>", "(Lxv3/o0;)Law3/i;", "com/expedia/packages/common/BaseViewModel$addJob$1$flow$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$makeProductUpdateCall$$inlined$addJob$1$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {52}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$makeProductUpdateCall$$inlined$addJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends AndroidMishopSharedUIUpdateProductMutation.Data>>>, Object> {
        final /* synthetic */ ActivityUpdateInput $activityInput$inlined;
        final /* synthetic */ List $flightsInput$inlined;
        final /* synthetic */ String $priceToken$inlined;
        final /* synthetic */ String $sessionID$inlined;
        int label;
        final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, String str, String str2, List list, ActivityUpdateInput activityUpdateInput) {
            super(2, continuation);
            this.this$0 = packagesUDPFragmentViewModelImpl;
            this.$sessionID$inlined = str;
            this.$priceToken$inlined = str2;
            this.$flightsInput$inlined = list;
            this.$activityInput$inlined = activityUpdateInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation, this.this$0, this.$sessionID$inlined, this.$priceToken$inlined, this.$flightsInput$inlined, this.$activityInput$inlined);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            PSRMishopUIUpdateProductRepository pSRMishopUIUpdateProductRepository = this.this$0.updateProductRepository;
            String str = this.$sessionID$inlined;
            String str2 = this.$priceToken$inlined;
            List<FlightNaturalKeyInput> list = this.$flightsInput$inlined;
            ActivityUpdateInput activityUpdateInput = this.$activityInput$inlined;
            this.label = 1;
            Object objUpdateProduct = pSRMishopUIUpdateProductRepository.updateProduct(str, str2, list, activityUpdateInput, this);
            return objUpdateProduct == objM68194g ? objM68194g : objUpdateProduct;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends AndroidMishopSharedUIUpdateProductMutation.Data>>> continuation) {
            return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V", "com/expedia/packages/common/BaseViewModel$addJob$1$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$1", m123675f = "BaseViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$makeProductUpdateCall$$inlined$addJob$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super NetworkResult<? extends AndroidMishopSharedUIUpdateProductMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends AndroidMishopSharedUIUpdateProductMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = th4;
            return anonymousClass2.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((Throwable) this.L$0).printStackTrace();
            return Unit.f159932a;
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\n¨\u0006\u0006"}, m122960d2 = {"<anonymous>", "", "T", "", "it", "Lcom/expedia/packages/utils/NetworkResult;", "com/expedia/packages/common/BaseViewModel$addJob$1$2"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$makeProductUpdateCall$$inlined$addJob$1$3", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {69, 74}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$makeProductUpdateCall$$inlined$addJob$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<NetworkResult<? extends AndroidMishopSharedUIUpdateProductMutation.Data>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CallBackMessage $callBackMessage$inlined;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, CallBackMessage callBackMessage) {
            super(2, continuation);
            this.this$0 = packagesUDPFragmentViewModelImpl;
            this.$callBackMessage$inlined = callBackMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.this$0, this.$callBackMessage$inlined);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NetworkResult<? extends AndroidMishopSharedUIUpdateProductMutation.Data> networkResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
        
            if (com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r4, r5, null, r10, 2, null) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
        
            if (com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r1, r10, null, r10, 2, null) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L17:
                kotlin.ResultKt.m122984b(r11)
                goto L8d
            L1c:
                kotlin.ResultKt.m122984b(r11)
                java.lang.Object r11 = r10.L$0
                com.expedia.packages.utils.NetworkResult r11 = (com.expedia.packages.utils.NetworkResult) r11
                uz2.d r11 = r11.getData()
                java.lang.Object r11 = r11.mo240752a()
                wb.d$b r11 = (p699wb.AndroidMishopSharedUIUpdateProductMutation.Data) r11
                if (r11 == 0) goto L8d
                com.expedia.packages.network.extensions.PackagesUdpExtensions r1 = com.expedia.packages.network.extensions.PackagesUdpExtensions.INSTANCE
                cd.g r4 = r1.errorNode(r11)
                if (r4 != 0) goto L73
                kotlin.Pair r11 = r1.extractSessionWithToken(r11)
                java.lang.Object r11 = r11.m122967a()
                java.lang.String r11 = (java.lang.String) r11
                if (r11 == 0) goto L5a
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r1 = r10.this$0
                com.expedia.bookings.data.packages.MultiItemSessionInfo r2 = new com.expedia.bookings.data.packages.MultiItemSessionInfo
                java.lang.String r4 = "FLIGHT_HOTEL"
                r2.<init>(r11, r4)
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.access$setUdpSessionCache(r1, r2)
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r1 = r10.this$0
                com.expedia.packages.shared.PackagesSharedViewModel r1 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.access$getPackagesSharedViewModel$p(r1)
                java.lang.String r2 = ""
                r1.primers(r11, r2)
            L5a:
                ci1.d r11 = r10.$callBackMessage$inlined
                if (r11 == 0) goto L8d
                java.lang.String r5 = r11.getSuccess()
                if (r5 == 0) goto L8d
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r4 = r10.this$0
                r10.label = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r10 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L8d
                goto L8c
            L73:
                r4 = r10
                ci1.d r10 = r4.$callBackMessage$inlined
                if (r10 == 0) goto L8d
                java.lang.String r10 = r10.getFailure()
                if (r10 == 0) goto L8d
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r1 = r4.this$0
                r4.label = r2
                r3 = 0
                r5 = 2
                r6 = 0
                r2 = r10
                java.lang.Object r10 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r1, r2, r3, r4, r5, r6)
                if (r10 != r0) goto L8d
            L8c:
                return r0
            L8d:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.udp.C16917x97859366.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16917x97859366(Continuation continuation, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, String str, String str2, List list, ActivityUpdateInput activityUpdateInput, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl2, CallBackMessage callBackMessage) {
        super(2, continuation);
        this.this$0 = packagesUDPFragmentViewModelImpl;
        this.$sessionID$inlined = str;
        this.$priceToken$inlined = str2;
        this.$flightsInput$inlined = list;
        this.$activityInput$inlined = activityUpdateInput;
        this.$callBackMessage$inlined = callBackMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl = this.this$0;
        C16917x97859366 c16917x97859366 = new C16917x97859366(continuation, packagesUDPFragmentViewModelImpl, this.$sessionID$inlined, this.$priceToken$inlined, this.$flightsInput$inlined, this.$activityInput$inlined, packagesUDPFragmentViewModelImpl, this.$callBackMessage$inlined);
        c16917x97859366.L$0 = obj;
        return c16917x97859366;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC84103o0 interfaceC84103o0;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o02 = (InterfaceC84103o0) this.L$0;
            AbstractC84087k0 abstractC84087k0M264495b = C84060e1.m264495b();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.this$0, this.$sessionID$inlined, this.$priceToken$inlined, this.$flightsInput$inlined, this.$activityInput$inlined);
            this.L$0 = interfaceC84103o02;
            this.label = 1;
            Object objM264606g = C84078i.m264606g(abstractC84087k0M264495b, anonymousClass1, this);
            if (objM264606g == objM68194g) {
                return objM68194g;
            }
            interfaceC84103o0 = interfaceC84103o02;
            obj = objM264606g;
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            ResultKt.m122984b(obj);
        }
        C5608k.m25664O(C5608k.m25669T(C5608k.m25688g(C5608k.m25686f((InterfaceC5604i) obj), new AnonymousClass2(null)), new AnonymousClass3(null, this.this$0, this.$callBackMessage$inlined)), interfaceC84103o0);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C16917x97859366) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
