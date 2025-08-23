package com.expedia.packages.udp;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepo;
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
import p699wb.PackagesMergeMultiItemAnalyticsMutation;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: BaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V", "com/expedia/packages/common/BaseViewModel$addJob$1"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {50}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $it$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "T", "Lxv3/o0;", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "<anonymous>", "(Lxv3/o0;)Law3/i;", "com/expedia/packages/common/BaseViewModel$addJob$1$flow$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {52}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1$1 */
    public static final class C169121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends PackagesMergeMultiItemAnalyticsMutation.Data>>>, Object> {
        final /* synthetic */ List $it$inlined;
        int label;
        final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C169121(Continuation continuation, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, List list) {
            super(2, continuation);
            this.this$0 = packagesUDPFragmentViewModelImpl;
            this.$it$inlined = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C169121(continuation, this.this$0, this.$it$inlined);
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
            MergeMultiItemAnalyticsRepo mergeMultiItemAnalyticsRepo = this.this$0.mergeMultiItemAnalyticsRepo;
            List<String> list = this.$it$inlined;
            this.label = 1;
            Object objTrack = mergeMultiItemAnalyticsRepo.track("allMultiItemProducts", list, this);
            return objTrack == objM68194g ? objM68194g : objTrack;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends PackagesMergeMultiItemAnalyticsMutation.Data>>> continuation) {
            return ((C169121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V", "com/expedia/packages/common/BaseViewModel$addJob$1$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$1", m123675f = "BaseViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1$2 */
    public static final class C169132 extends SuspendLambda implements Function3<InterfaceC5606j<? super NetworkResult<? extends PackagesMergeMultiItemAnalyticsMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C169132(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends PackagesMergeMultiItemAnalyticsMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C169132 c169132 = new C169132(continuation);
            c169132.L$0 = th4;
            return c169132.invokeSuspend(Unit.f159932a);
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
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1$3", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1$3 */
    public static final class C169143 extends SuspendLambda implements Function2<NetworkResult<? extends PackagesMergeMultiItemAnalyticsMutation.Data>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C169143(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C169143 c169143 = new C169143(continuation);
            c169143.L$0 = obj;
            return c169143;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NetworkResult<? extends PackagesMergeMultiItemAnalyticsMutation.Data> networkResult, Continuation<? super Unit> continuation) {
            return ((C169143) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1(Continuation continuation, PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, List list) {
        super(2, continuation);
        this.this$0 = packagesUDPFragmentViewModelImpl;
        this.$it$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1 packagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1 = new PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1(continuation, this.this$0, this.$it$inlined);
        packagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1.L$0 = obj;
        return packagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1;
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
            C169121 c169121 = new C169121(null, this.this$0, this.$it$inlined);
            this.L$0 = interfaceC84103o02;
            this.label = 1;
            Object objM264606g = C84078i.m264606g(abstractC84087k0M264495b, c169121, this);
            if (objM264606g == objM68194g) {
                return objM68194g;
            }
            obj = objM264606g;
            interfaceC84103o0 = interfaceC84103o02;
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            ResultKt.m122984b(obj);
        }
        C5608k.m25664O(C5608k.m25669T(C5608k.m25688g(C5608k.m25686f((InterfaceC5604i) obj), new C169132(null)), new C169143(null)), interfaceC84103o0);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
