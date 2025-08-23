package com.expedia.packages.psr.search.p132vm.results;

import android.os.Handler;
import android.os.Looper;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.packages.C16389R;
import com.expedia.packages.psr.common.extension.ThrowableExtKt;
import com.expedia.packages.psr.common.tracking.telemetry.PackagesSearchCardClickAPIError;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEffect;
import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PackageSearchCardAction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p699wb.AndroidPackageSearchSelectPackagesMutation;
import uz2.AbstractC76863d;
import uz2.EGError;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: BaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V", "com/expedia/packages/common/BaseViewModel$addJob$1"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$$inlined$addJob$1", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {50}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$$inlined$addJob$1 */
/* loaded from: classes6.dex */
public final class C16793x5d6098fd extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ PackageSearchCardAction $data$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PackagesSearchResultsFragmentViewModelImpl this$0;

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "T", "Lxv3/o0;", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "<anonymous>", "(Lxv3/o0;)Law3/i;", "com/expedia/packages/common/BaseViewModel$addJob$1$flow$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$$inlined$addJob$1$1", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {52}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$$inlined$addJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data>>>, Object> {
        final /* synthetic */ PackageSearchCardAction $data$inlined;
        int label;
        final /* synthetic */ PackagesSearchResultsFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, PackageSearchCardAction packageSearchCardAction) {
            super(2, continuation);
            this.this$0 = packagesSearchResultsFragmentViewModelImpl;
            this.$data$inlined = packageSearchCardAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation, this.this$0, this.$data$inlined);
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
            PSRSelectPackagesRepository pSRSelectPackagesRepository = this.this$0.psrSelectPackagesRepository;
            PackageSearchCardAction packageSearchCardAction = this.$data$inlined;
            this.label = 1;
            Object objSelectPackages = pSRSelectPackagesRepository.selectPackages(packageSearchCardAction, this);
            return objSelectPackages == objM68194g ? objM68194g : objSelectPackages;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
            return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V", "com/expedia/packages/common/BaseViewModel$addJob$1$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$1", m123675f = "BaseViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$$inlined$addJob$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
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
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$$inlined$addJob$1$3", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$$inlined$addJob$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PackagesSearchResultsFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl) {
            super(2, continuation);
            this.this$0 = packagesSearchResultsFragmentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.this$0);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data> networkResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AndroidPackageSearchSelectPackagesMutation.MultiItemShopping multiItemShopping;
            AndroidPackageSearchSelectPackagesMutation.SelectPackage selectPackage;
            AndroidPackageSearchSelectPackagesMutation.OnMultiItemSearchContextErrorResponse onMultiItemSearchContextErrorResponse;
            String message;
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            NetworkResult networkResult = (NetworkResult) this.L$0;
            AbstractC76863d data = networkResult.getData();
            if (data instanceof AbstractC76863d.Success) {
                AndroidPackageSearchSelectPackagesMutation.SelectPackage selectPackage2 = ((AndroidPackageSearchSelectPackagesMutation.Data) ((AbstractC76863d.Success) networkResult.getData()).mo240752a()).getMultiItemShopping().getSelectPackage();
                if (selectPackage2.getOnMultiItemSearchContextCreatedResponse() != null) {
                    AndroidPackageSearchSelectPackagesMutation.OnMultiItemSearchContextCreatedResponse onMultiItemSearchContextCreatedResponse = selectPackage2.getOnMultiItemSearchContextCreatedResponse();
                    message = onMultiItemSearchContextCreatedResponse != null ? onMultiItemSearchContextCreatedResponse.getRedirectUrl() : null;
                    if (message != null) {
                        this.this$0.showEffect(new PackagesSearchResultsEffect.GoToWebView(message, this.this$0.stringSource.fetch(C16389R.string.nav_package_details)));
                    }
                } else if (selectPackage2.getOnMultiItemSearchContextErrorResponse() != null) {
                    AndroidPackageSearchSelectPackagesMutation.OnMultiItemSearchContextErrorResponse onMultiItemSearchContextErrorResponse2 = selectPackage2.getOnMultiItemSearchContextErrorResponse();
                    message = onMultiItemSearchContextErrorResponse2 != null ? onMultiItemSearchContextErrorResponse2.getMessage() : null;
                    this.this$0.showEffect(new PackagesSearchResultsEffect.ErrorToast(message != null ? message : ""));
                }
                Handler handler = new Handler(Looper.getMainLooper());
                final PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl = this.this$0;
                handler.postDelayed(new Runnable() { // from class: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$2$2$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        packagesSearchResultsFragmentViewModelImpl.handleLoadingSpinnerState(false);
                    }
                }, 100L);
            } else if (data instanceof AbstractC76863d.Error) {
                AndroidPackageSearchSelectPackagesMutation.Data data2 = (AndroidPackageSearchSelectPackagesMutation.Data) ((AbstractC76863d.Error) networkResult.getData()).mo240752a();
                String message2 = (data2 == null || (multiItemShopping = data2.getMultiItemShopping()) == null || (selectPackage = multiItemShopping.getSelectPackage()) == null || (onMultiItemSearchContextErrorResponse = selectPackage.getOnMultiItemSearchContextErrorResponse()) == null) ? null : onMultiItemSearchContextErrorResponse.getMessage();
                String strFetch = message2 != null ? message2 : "";
                if (strFetch.length() == 0 && ThrowableExtKt.ifNoConnectivity(((AbstractC76863d.Error) networkResult.getData()).getThrowable())) {
                    strFetch = this.this$0.stringSource.fetch(C10001R.string.st_error_state_title_call_failure);
                }
                this.this$0.showEffect(new PackagesSearchResultsEffect.ErrorToast(strFetch));
                PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl2 = this.this$0;
                PackagesSearchCardClickAPIError packagesSearchCardClickAPIError = new PackagesSearchCardClickAPIError();
                Throwable throwable = ((AbstractC76863d.Error) networkResult.getData()).getThrowable();
                List<EGError> listM240754c = ((AbstractC76863d.Error) networkResult.getData()).m240754c();
                packagesSearchResultsFragmentViewModelImpl2.logPSRFailedAPICalls(packagesSearchCardClickAPIError, throwable, listM240754c != null ? CollectionsKt.m123302E0(listM240754c, ",", null, null, 0, null, new Function1<EGError, CharSequence>() { // from class: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleCardClickEvent$2$3
                    @Override // kotlin.jvm.functions.Function1
                    public final CharSequence invoke(EGError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        return error.getMessage();
                    }
                }, 30, null) : null);
                this.this$0.handleLoadingSpinnerState(false);
            } else if (!(data instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16793x5d6098fd(Continuation continuation, PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, PackageSearchCardAction packageSearchCardAction, PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl2) {
        super(2, continuation);
        this.this$0 = packagesSearchResultsFragmentViewModelImpl;
        this.$data$inlined = packageSearchCardAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl = this.this$0;
        C16793x5d6098fd c16793x5d6098fd = new C16793x5d6098fd(continuation, packagesSearchResultsFragmentViewModelImpl, this.$data$inlined, packagesSearchResultsFragmentViewModelImpl);
        c16793x5d6098fd.L$0 = obj;
        return c16793x5d6098fd;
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.this$0, this.$data$inlined);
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
        C5608k.m25664O(C5608k.m25669T(C5608k.m25688g(C5608k.m25686f((InterfaceC5604i) obj), new AnonymousClass2(null)), new AnonymousClass3(null, this.this$0)), interfaceC84103o0);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C16793x5d6098fd) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
