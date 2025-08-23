package com.expedia.packages.hotels.results;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.packages.network.changeSelectedProduct.ChangeSelectedProductExtKt;
import com.expedia.packages.search.PackagesSearchHandler;
import com.expedia.packages.utils.NetworkResult;
import com.p063eg.shareduicomponents.lodging.dynamicOffer.data.PropertyNaturalKey;
import com.p063eg.shareduicomponents.lodging.dynamicOffer.data.PropertyNaturalKeyKt;
import du3.C23268a;
import gc2.ProductActionParamFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertyNaturalKeyInput;
import md0.rd2;
import p43.EnumC59477f;
import p699wb.AndroidMishopSharedUIChangeSelectedProductMutation;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: BaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V", "com/expedia/packages/common/BaseViewModel$addJob$1"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl$defaultChangeFlightAction$lambda$9$lambda$8$lambda$7$$inlined$addJob$1", m123675f = "PackagesHotelResultsFragmentViewModelImpl.kt", m123676l = {50}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl$defaultChangeFlightAction$lambda$9$lambda$8$lambda$7$$inlined$addJob$1 */
/* loaded from: classes6.dex */
public final class C16536x83aaa7c9 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProductActionParamFragment $data$inlined;
    final /* synthetic */ boolean $isInBoundFlight$inlined;
    final /* synthetic */ rd2 $multiItemShoppingActionType$inlined;
    final /* synthetic */ String $priceToken$inlined;
    final /* synthetic */ String $priceToken$inlined$1;
    final /* synthetic */ String $sessionId$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PackagesHotelResultsFragmentViewModelImpl this$0;

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "T", "Lxv3/o0;", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "<anonymous>", "(Lxv3/o0;)Law3/i;", "com/expedia/packages/common/BaseViewModel$addJob$1$flow$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl$defaultChangeFlightAction$lambda$9$lambda$8$lambda$7$$inlined$addJob$1$1", m123675f = "PackagesHotelResultsFragmentViewModelImpl.kt", m123676l = {52}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl$defaultChangeFlightAction$lambda$9$lambda$8$lambda$7$$inlined$addJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends AndroidMishopSharedUIChangeSelectedProductMutation.Data>>>, Object> {
        final /* synthetic */ ProductActionParamFragment $data$inlined;
        final /* synthetic */ rd2 $multiItemShoppingActionType$inlined;
        final /* synthetic */ String $priceToken$inlined;
        final /* synthetic */ String $sessionId$inlined;
        int label;
        final /* synthetic */ PackagesHotelResultsFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, PackagesHotelResultsFragmentViewModelImpl packagesHotelResultsFragmentViewModelImpl, ProductActionParamFragment productActionParamFragment, String str, String str2, rd2 rd2Var) {
            super(2, continuation);
            this.this$0 = packagesHotelResultsFragmentViewModelImpl;
            this.$data$inlined = productActionParamFragment;
            this.$sessionId$inlined = str;
            this.$priceToken$inlined = str2;
            this.$multiItemShoppingActionType$inlined = rd2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation, this.this$0, this.$data$inlined, this.$sessionId$inlined, this.$priceToken$inlined, this.$multiItemShoppingActionType$inlined);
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
            PackagesSearchHandler searchHandler = this.this$0.pkgSharedViewModel.getSearchHandler();
            PropertyNaturalKey propertyNaturalKey = this.$data$inlined.getPropertyNaturalKey();
            List<PropertyNaturalKeyInput> listM123518e = propertyNaturalKey != null ? C41062e.m123518e(PropertyNaturalKeyKt.toPropertyNaturalKeyInput(propertyNaturalKey)) : null;
            String str = this.$sessionId$inlined;
            String str2 = this.$priceToken$inlined;
            rd2 rd2Var = this.$multiItemShoppingActionType$inlined;
            this.label = 1;
            Object objChangeSelectedProduct = searchHandler.changeSelectedProduct(str, str2, listM123518e, null, null, rd2Var, this);
            return objChangeSelectedProduct == objM68194g ? objM68194g : objChangeSelectedProduct;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends AndroidMishopSharedUIChangeSelectedProductMutation.Data>>> continuation) {
            return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BaseViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V", "com/expedia/packages/common/BaseViewModel$addJob$1$1"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$1", m123675f = "BaseViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl$defaultChangeFlightAction$lambda$9$lambda$8$lambda$7$$inlined$addJob$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super NetworkResult<? extends AndroidMishopSharedUIChangeSelectedProductMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends AndroidMishopSharedUIChangeSelectedProductMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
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
    @DebugMetadata(m123674c = "com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl$defaultChangeFlightAction$lambda$9$lambda$8$lambda$7$$inlined$addJob$1$3", m123675f = "PackagesHotelResultsFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl$defaultChangeFlightAction$lambda$9$lambda$8$lambda$7$$inlined$addJob$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<NetworkResult<? extends AndroidMishopSharedUIChangeSelectedProductMutation.Data>, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isInBoundFlight$inlined;
        final /* synthetic */ String $priceToken$inlined;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PackagesHotelResultsFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, PackagesHotelResultsFragmentViewModelImpl packagesHotelResultsFragmentViewModelImpl, boolean z14, String str) {
            super(2, continuation);
            this.this$0 = packagesHotelResultsFragmentViewModelImpl;
            this.$isInBoundFlight$inlined = z14;
            this.$priceToken$inlined = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.this$0, this.$isInBoundFlight$inlined, this.$priceToken$inlined);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NetworkResult<? extends AndroidMishopSharedUIChangeSelectedProductMutation.Data> networkResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AndroidMishopSharedUIChangeSelectedProductMutation.Data data = (AndroidMishopSharedUIChangeSelectedProductMutation.Data) ((NetworkResult) this.L$0).getData().mo240752a();
            if (data != null && data.getMultiItemShopping().getChangeSelectedProduct().getMultiItemSearchContextResult().getMultiItemSearchContextErrorResponse() == null) {
                this.this$0.pkgSharedViewModel.setNavigateFromFlightsToHotels(true);
                Pair<String, String> pairExtractSessionIDAndPriceToken = ChangeSelectedProductExtKt.extractSessionIDAndPriceToken(data.getMultiItemShopping().getChangeSelectedProduct());
                this.this$0.getPackagesNavSource().handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(!this.$isInBoundFlight$inlined ? 1 : 0, null, pairExtractSessionIDAndPriceToken != null ? pairExtractSessionIDAndPriceToken.m122970e() : null, this.$priceToken$inlined, EnumC59477f.f236303e, C41081x.m123629e()));
            }
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16536x83aaa7c9(Continuation continuation, PackagesHotelResultsFragmentViewModelImpl packagesHotelResultsFragmentViewModelImpl, ProductActionParamFragment productActionParamFragment, String str, String str2, rd2 rd2Var, PackagesHotelResultsFragmentViewModelImpl packagesHotelResultsFragmentViewModelImpl2, boolean z14, String str3) {
        super(2, continuation);
        this.this$0 = packagesHotelResultsFragmentViewModelImpl;
        this.$data$inlined = productActionParamFragment;
        this.$sessionId$inlined = str;
        this.$priceToken$inlined = str2;
        this.$multiItemShoppingActionType$inlined = rd2Var;
        this.$isInBoundFlight$inlined = z14;
        this.$priceToken$inlined$1 = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PackagesHotelResultsFragmentViewModelImpl packagesHotelResultsFragmentViewModelImpl = this.this$0;
        C16536x83aaa7c9 c16536x83aaa7c9 = new C16536x83aaa7c9(continuation, packagesHotelResultsFragmentViewModelImpl, this.$data$inlined, this.$sessionId$inlined, this.$priceToken$inlined, this.$multiItemShoppingActionType$inlined, packagesHotelResultsFragmentViewModelImpl, this.$isInBoundFlight$inlined, this.$priceToken$inlined$1);
        c16536x83aaa7c9.L$0 = obj;
        return c16536x83aaa7c9;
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.this$0, this.$data$inlined, this.$sessionId$inlined, this.$priceToken$inlined, this.$multiItemShoppingActionType$inlined);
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
        C5608k.m25664O(C5608k.m25669T(C5608k.m25688g(C5608k.m25686f((InterfaceC5604i) obj), new AnonymousClass2(null)), new AnonymousClass3(null, this.this$0, this.$isInBoundFlight$inlined, this.$priceToken$inlined$1)), interfaceC84103o0);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C16536x83aaa7c9) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
