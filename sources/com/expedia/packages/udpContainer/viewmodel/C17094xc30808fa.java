package com.expedia.packages.udpContainer.viewmodel;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import cd.MultiItemSearchContextErrorResponse;
import ci1.CallBackMessage;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.psr.common.extension.ThrowableExtKt;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductRepository;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEffect;
import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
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
import md0.ak2;
import p699wb.PackagesAddProductMutation;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: BaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V", "com/expedia/packages/common/BaseViewModel$addJob$1"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleAddToPackage$$inlined$addJob$1", m123675f = "PackageUDPContainerViewModelImpl.kt", m123676l = {50}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleAddToPackage$$inlined$addJob$1 */
/* loaded from: classes6.dex */
public final class C17094xc30808fa extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $activities$inlined;
    final /* synthetic */ CallBackMessage $callBackMessage$inlined;
    final /* synthetic */ List $cars$inlined;
    final /* synthetic */ List $groundTransfers$inlined;
    final /* synthetic */ String $sessionId$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PackageUDPContainerViewModelImpl this$0;

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "T", "Lxv3/o0;", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "<anonymous>", "(Lxv3/o0;)Law3/i;", "com/expedia/packages/common/BaseViewModel$addJob$1$flow$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleAddToPackage$$inlined$addJob$1$1", m123675f = "PackageUDPContainerViewModelImpl.kt", m123676l = {52}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleAddToPackage$$inlined$addJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends PackagesAddProductMutation.Data>>>, Object> {
        final /* synthetic */ List $activities$inlined;
        final /* synthetic */ List $cars$inlined;
        final /* synthetic */ List $groundTransfers$inlined;
        final /* synthetic */ String $sessionId$inlined;
        int label;
        final /* synthetic */ PackageUDPContainerViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, String str, List list, List list2, List list3) {
            super(2, continuation);
            this.this$0 = packageUDPContainerViewModelImpl;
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
                PackagesAddProductRepository packagesAddProductRepository = this.this$0.addProductRepository;
                String str = this.$sessionId$inlined;
                List<CarNaturalKeyInput> list = this.$cars$inlined;
                List<ActivityNaturalKeyInput> list2 = this.$activities$inlined;
                List<GroundTransfersNaturalKeyInput> list3 = this.$groundTransfers$inlined;
                this.label = 1;
                anonymousClass1 = this;
                obj = packagesAddProductRepository.addProduct(str, list, list2, list3, anonymousClass1);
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
            return C5608k.m25669T(C5608k.m25671V((InterfaceC5604i) obj, new PackageUDPContainerViewModelImpl$handleAddToPackage$1$1(anonymousClass1.this$0, null)), new PackageUDPContainerViewModelImpl$handleAddToPackage$1$2(anonymousClass1.this$0, null));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends PackagesAddProductMutation.Data>>> continuation) {
            return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V", "com/expedia/packages/common/BaseViewModel$addJob$1$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$1", m123675f = "BaseViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleAddToPackage$$inlined$addJob$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super NetworkResult<? extends PackagesAddProductMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends PackagesAddProductMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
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
    @DebugMetadata(m123674c = "com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleAddToPackage$$inlined$addJob$1$3", m123675f = "PackageUDPContainerViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl$handleAddToPackage$$inlined$addJob$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<NetworkResult<? extends PackagesAddProductMutation.Data>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CallBackMessage $callBackMessage$inlined;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PackageUDPContainerViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, CallBackMessage callBackMessage) {
            super(2, continuation);
            this.this$0 = packageUDPContainerViewModelImpl;
            this.$callBackMessage$inlined = callBackMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.this$0, this.$callBackMessage$inlined);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NetworkResult<? extends PackagesAddProductMutation.Data> networkResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String success;
            String strName;
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            NetworkResult networkResult = (NetworkResult) this.L$0;
            PackagesAddProductMutation.Data data = (PackagesAddProductMutation.Data) networkResult.getData().mo240752a();
            if (data != null) {
                PackagesUdpExtensions packagesUdpExtensions = PackagesUdpExtensions.INSTANCE;
                if (packagesUdpExtensions.errorNode(data) == null) {
                    Triple<String, String, ak2> tripleExtractSessionWithToken = packagesUdpExtensions.extractSessionWithToken(data);
                    String strM122985a = tripleExtractSessionWithToken.m122985a();
                    ak2 ak2VarM122987c = tripleExtractSessionWithToken.m122987c();
                    String strExtractToastMessage = packagesUdpExtensions.extractToastMessage(data);
                    if (strM122985a != null) {
                        PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl = this.this$0;
                        if (ak2VarM122987c == null || (strName = ak2VarM122987c.name()) == null) {
                            strName = "FLIGHT_HOTEL";
                        }
                        packageUDPContainerViewModelImpl.setUdpSessionCache(new MultiItemSessionInfo(strM122985a, strName));
                        this.this$0.sharedViewModel.primers(strM122985a, "");
                    }
                    if (strExtractToastMessage == null || strExtractToastMessage.length() == 0) {
                        CallBackMessage callBackMessage = this.$callBackMessage$inlined;
                        if (callBackMessage != null && (success = callBackMessage.getSuccess()) != null) {
                            this.this$0.showEffect(new PackageUDPContainerEffect.Toast(success));
                        }
                    } else {
                        this.this$0.showEffect(new PackageUDPContainerEffect.Toast(strExtractToastMessage));
                    }
                } else {
                    MultiItemSearchContextErrorResponse multiItemSearchContextErrorResponseErrorNode = packagesUdpExtensions.errorNode(data);
                    String message = multiItemSearchContextErrorResponseErrorNode != null ? multiItemSearchContextErrorResponseErrorNode.getMessage() : null;
                    String strFetch = message != null ? message : "";
                    if (strFetch.length() == 0 && (networkResult.getData() instanceof AbstractC76863d.Error) && ThrowableExtKt.ifNoConnectivity(((AbstractC76863d.Error) networkResult.getData()).getThrowable())) {
                        strFetch = this.this$0.stringSource.fetch(C10001R.string.st_error_state_title_call_failure);
                    }
                    CallBackMessage callBackMessage2 = this.$callBackMessage$inlined;
                    String failure = callBackMessage2 != null ? callBackMessage2.getFailure() : null;
                    if (failure == null || failure.length() == 0) {
                        this.this$0.showEffect(new PackageUDPContainerEffect.Toast(strFetch));
                    } else {
                        PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl2 = this.this$0;
                        CallBackMessage callBackMessage3 = this.$callBackMessage$inlined;
                        packageUDPContainerViewModelImpl2.showErrorToast(String.valueOf(callBackMessage3 != null ? callBackMessage3.getFailure() : null));
                    }
                }
            } else {
                PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl3 = this.this$0;
                if (networkResult.getData() instanceof AbstractC76863d.Error) {
                    packageUDPContainerViewModelImpl3.showErrorToast(packageUDPContainerViewModelImpl3.stringSource.fetch(C10001R.string.st_error_state_title_call_failure));
                }
            }
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17094xc30808fa(Continuation continuation, PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl, String str, List list, List list2, List list3, PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl2, CallBackMessage callBackMessage) {
        super(2, continuation);
        this.this$0 = packageUDPContainerViewModelImpl;
        this.$sessionId$inlined = str;
        this.$cars$inlined = list;
        this.$activities$inlined = list2;
        this.$groundTransfers$inlined = list3;
        this.$callBackMessage$inlined = callBackMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PackageUDPContainerViewModelImpl packageUDPContainerViewModelImpl = this.this$0;
        C17094xc30808fa c17094xc30808fa = new C17094xc30808fa(continuation, packageUDPContainerViewModelImpl, this.$sessionId$inlined, this.$cars$inlined, this.$activities$inlined, this.$groundTransfers$inlined, packageUDPContainerViewModelImpl, this.$callBackMessage$inlined);
        c17094xc30808fa.L$0 = obj;
        return c17094xc30808fa;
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
        return ((C17094xc30808fa) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
