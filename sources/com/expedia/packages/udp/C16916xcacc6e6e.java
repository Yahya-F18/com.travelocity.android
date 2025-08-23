package com.expedia.packages.udp;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import ci1.CallBackMessage;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepository;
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
import md0.ActivityNaturalKeyInput;
import md0.CarNaturalKeyInput;
import md0.GroundTransfersNaturalKeyInput;
import p699wb.PackagesRemoveProductMutation;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: BaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V", "com/expedia/packages/common/BaseViewModel$addJob$1"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$$inlined$addJob$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {50}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$$inlined$addJob$1 */
/* loaded from: classes6.dex */
public final class C16916xcacc6e6e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $activities$inlined;
    final /* synthetic */ CallBackMessage $callBackMessage$inlined;
    final /* synthetic */ List $cars$inlined;
    final /* synthetic */ List $groundTransfers$inlined;
    final /* synthetic */ String $sessionId$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "T", "Lxv3/o0;", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "<anonymous>", "(Lxv3/o0;)Law3/i;", "com/expedia/packages/common/BaseViewModel$addJob$1$flow$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$$inlined$addJob$1$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {52}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$$inlined$addJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends PackagesRemoveProductMutation.Data>>>, Object> {
        final /* synthetic */ List $activities$inlined;
        final /* synthetic */ List $cars$inlined;
        final /* synthetic */ List $groundTransfers$inlined;
        final /* synthetic */ String $sessionId$inlined;
        int label;
        final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, String str, List list, List list2, List list3) {
            super(2, continuation);
            this.this$0 = packagesUDPFragmentViewModelImpl;
            this.$sessionId$inlined = str;
            this.$cars$inlined = list;
            this.$activities$inlined = list2;
            this.$groundTransfers$inlined = list3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation, this.this$0, this.$sessionId$inlined, this.$cars$inlined, this.$activities$inlined, this.$groundTransfers$inlined);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PackagesRemoveProductRepository packagesRemoveProductRepository = this.this$0.removeProductRepository;
                String str = this.$sessionId$inlined;
                List<CarNaturalKeyInput> list = this.$cars$inlined;
                List<ActivityNaturalKeyInput> list2 = this.$activities$inlined;
                List<GroundTransfersNaturalKeyInput> list3 = this.$groundTransfers$inlined;
                this.label = 1;
                anonymousClass1 = this;
                obj = packagesRemoveProductRepository.removeProduct(str, list, list2, list3, anonymousClass1);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                anonymousClass1 = this;
            }
            return C5608k.m25669T(C5608k.m25671V((InterfaceC5604i) obj, new PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$1$1(anonymousClass1.this$0, null)), new PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$1$2(anonymousClass1.this$0, null));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends PackagesRemoveProductMutation.Data>>> continuation) {
            return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V", "com/expedia/packages/common/BaseViewModel$addJob$1$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$1", m123675f = "BaseViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$$inlined$addJob$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super NetworkResult<? extends PackagesRemoveProductMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends PackagesRemoveProductMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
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
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$$inlined$addJob$1$3", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT, 72, 79, 81, 88}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$handleRemoveFromPackage$$inlined$addJob$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<NetworkResult<? extends PackagesRemoveProductMutation.Data>, Continuation<? super Unit>, Object> {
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
        public final Object invoke(NetworkResult<? extends PackagesRemoveProductMutation.Data> networkResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
        
            if (com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r2, r1, null, r12, 2, null) == r6) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00af, code lost:
        
            if (com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r2, r1, null, r12, 2, null) == r6) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x011d, code lost:
        
            if (com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r1, r4, null, r12, 2, null) == r6) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x012f, code lost:
        
            if (com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r2, r1, null, r12, 2, null) == r6) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0154, code lost:
        
            if (com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage$default(r0, r2, null, r12, 2, null) == r6) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0156, code lost:
        
            return r6;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 346
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.udp.C16916xcacc6e6e.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16916xcacc6e6e(Continuation continuation, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, String str, List list, List list2, List list3, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl2, CallBackMessage callBackMessage) {
        super(2, continuation);
        this.this$0 = packagesUDPFragmentViewModelImpl;
        this.$sessionId$inlined = str;
        this.$cars$inlined = list;
        this.$activities$inlined = list2;
        this.$groundTransfers$inlined = list3;
        this.$callBackMessage$inlined = callBackMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl = this.this$0;
        C16916xcacc6e6e c16916xcacc6e6e = new C16916xcacc6e6e(continuation, packagesUDPFragmentViewModelImpl, this.$sessionId$inlined, this.$cars$inlined, this.$activities$inlined, this.$groundTransfers$inlined, packagesUDPFragmentViewModelImpl, this.$callBackMessage$inlined);
        c16916xcacc6e6e.L$0 = obj;
        return c16916xcacc6e6e;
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.this$0, this.$sessionId$inlined, this.$cars$inlined, this.$activities$inlined, this.$groundTransfers$inlined);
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
        return ((C16916xcacc6e6e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
