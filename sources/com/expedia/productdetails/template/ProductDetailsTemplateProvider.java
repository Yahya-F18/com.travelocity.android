package com.expedia.productdetails.template;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.productdetails.C17195R;
import com.expedia.productdetails.template.repository.PageLayoutResponse;
import com.expedia.productdetails.template.repository.ProductDetailsTemplateRepository;
import com.expedia.template.ShoppingScreenTemplateState;
import com.expedia.template.ShoppingTemplateProvider;
import com.p063eg.android.core.template.models.TemplateComponent;
import com.p063eg.android.core.template.models.TemplateRequestInput;
import com.p063eg.android.core.template.models.TemplateResponse;
import com.p063eg.android.core.template.models.TemplateState;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import xj0.C83040c;
import xj0.InterfaceC83041d;

/* compiled from: ProductDetailsTemplateProvider.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/productdetails/template/ProductDetailsTemplateProvider;", "Lcom/expedia/template/ShoppingTemplateProvider;", "Lcom/expedia/template/ShoppingScreenTemplateState$ProductDetailsTemplateState;", "Lxj0/d;", "templateDataProvider", "Lxj0/c;", "staticTemplateDataSource", "Lcom/expedia/productdetails/template/repository/ProductDetailsTemplateRepository;", "repository", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "config", "<init>", "(Lxj0/d;Lxj0/c;Lcom/expedia/productdetails/template/repository/ProductDetailsTemplateRepository;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "", "templateId", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "getLodgingTemplateRequest", "(Ljava/lang/String;)Lcom/eg/android/core/template/models/TemplateRequestInput;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/jx2;", "productIdentifier", "Law3/i;", "Lcom/eg/android/core/template/models/TemplateState;", "getOfflineTemplateState", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lmd0/jx2;Ljava/lang/String;)Law3/i;", "getTemplateInputRequest", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Ljava/lang/String;)Lcom/eg/android/core/template/models/TemplateRequestInput;", "getLodgingFallbackTemplateRequest", "()Lcom/eg/android/core/template/models/TemplateRequestInput;", "Lcom/eg/android/core/template/models/TemplateResponse;", ReqResponseLog.KEY_RESPONSE, "getScreenTemplateState", "(Lcom/eg/android/core/template/models/TemplateResponse;)Lcom/expedia/template/ShoppingScreenTemplateState$ProductDetailsTemplateState;", "productIdentifierInput", "fetchPageLayoutDetails", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lmd0/jx2;)Law3/i;", "Lxj0/d;", "getTemplateDataProvider", "()Lxj0/d;", "Lxj0/c;", "getStaticTemplateDataSource", "()Lxj0/c;", "Lcom/expedia/productdetails/template/repository/ProductDetailsTemplateRepository;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductDetailsTemplateProvider implements ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState> {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig config;

    @NotNull
    private final ProductDetailsTemplateRepository repository;

    @NotNull
    private final C83040c staticTemplateDataSource;

    @NotNull
    private final InterfaceC83041d templateDataProvider;

    /* compiled from: ProductDetailsTemplateProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: ProductDetailsTemplateProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateState;", "it", "Law3/i;", "<anonymous>", "(Lcom/eg/android/core/template/models/TemplateState;)Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.productdetails.template.ProductDetailsTemplateProvider$fetchPageLayoutDetails$1", m123675f = "ProductDetailsTemplateProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.productdetails.template.ProductDetailsTemplateProvider$fetchPageLayoutDetails$1 */
    public static final class C173961 extends SuspendLambda implements Function2<TemplateState, Continuation<? super InterfaceC5604i<? extends TemplateState>>, Object> {
        final /* synthetic */ LineOfBusiness $lineOfBusiness;
        final /* synthetic */ ProductIdentifierInput $productIdentifierInput;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C173961(LineOfBusiness lineOfBusiness, ProductIdentifierInput productIdentifierInput, Continuation<? super C173961> continuation) {
            super(2, continuation);
            this.$lineOfBusiness = lineOfBusiness;
            this.$productIdentifierInput = productIdentifierInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C173961 c173961 = ProductDetailsTemplateProvider.this.new C173961(this.$lineOfBusiness, this.$productIdentifierInput, continuation);
            c173961.L$0 = obj;
            return c173961;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TemplateState templateState, Continuation<? super InterfaceC5604i<? extends TemplateState>> continuation) {
            return ((C173961) create(templateState, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TemplateState templateState = (TemplateState) this.L$0;
            return templateState instanceof TemplateState.Error ? ShoppingTemplateProvider.DefaultImpls.getOfflineTemplateState(ProductDetailsTemplateProvider.this, this.$lineOfBusiness, this.$productIdentifierInput, "") : C5608k.m25661L(templateState);
        }
    }

    /* compiled from: ProductDetailsTemplateProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lcom/expedia/productdetails/template/repository/PageLayoutResponse;", "it", "Law3/i;", "Lcom/eg/android/core/template/models/TemplateState;", "<anonymous>", "(Lcom/expedia/productdetails/template/repository/PageLayoutResponse;)Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.productdetails.template.ProductDetailsTemplateProvider$getOfflineTemplateState$2", m123675f = "ProductDetailsTemplateProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.productdetails.template.ProductDetailsTemplateProvider$getOfflineTemplateState$2 */
    public static final class C173972 extends SuspendLambda implements Function2<PageLayoutResponse, Continuation<? super InterfaceC5604i<? extends TemplateState>>, Object> {
        final /* synthetic */ LineOfBusiness $lineOfBusiness;
        final /* synthetic */ ProductIdentifierInput $productIdentifier;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C173972(LineOfBusiness lineOfBusiness, ProductIdentifierInput productIdentifierInput, Continuation<? super C173972> continuation) {
            super(2, continuation);
            this.$lineOfBusiness = lineOfBusiness;
            this.$productIdentifier = productIdentifierInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C173972 c173972 = ProductDetailsTemplateProvider.this.new C173972(this.$lineOfBusiness, this.$productIdentifier, continuation);
            c173972.L$0 = obj;
            return c173972;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PageLayoutResponse pageLayoutResponse, Continuation<? super InterfaceC5604i<? extends TemplateState>> continuation) {
            return ((C173972) create(pageLayoutResponse, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PageLayoutResponse pageLayoutResponse = (PageLayoutResponse) this.L$0;
            if (pageLayoutResponse instanceof PageLayoutResponse.Success) {
                return ShoppingTemplateProvider.DefaultImpls.getOfflineTemplateState(ProductDetailsTemplateProvider.this, this.$lineOfBusiness, this.$productIdentifier, ((PageLayoutResponse.Success) pageLayoutResponse).getTemplateId());
            }
            if (Intrinsics.m123810e(pageLayoutResponse, PageLayoutResponse.Error.INSTANCE)) {
                return ShoppingTemplateProvider.DefaultImpls.getOfflineTemplateState(ProductDetailsTemplateProvider.this, this.$lineOfBusiness, this.$productIdentifier, null);
            }
            if (Intrinsics.m123810e(pageLayoutResponse, PageLayoutResponse.Loading.INSTANCE)) {
                return C5608k.m25661L(TemplateState.Loading.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public ProductDetailsTemplateProvider(@NotNull InterfaceC83041d templateDataProvider, @NotNull C83040c staticTemplateDataSource, @NotNull ProductDetailsTemplateRepository repository, @NotNull ProductFlavourFeatureConfig config) {
        Intrinsics.checkNotNullParameter(templateDataProvider, "templateDataProvider");
        Intrinsics.checkNotNullParameter(staticTemplateDataSource, "staticTemplateDataSource");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(config, "config");
        this.templateDataProvider = templateDataProvider;
        this.staticTemplateDataSource = staticTemplateDataSource;
        this.repository = repository;
        this.config = config;
    }

    private final TemplateRequestInput getLodgingTemplateRequest(String templateId) {
        return Intrinsics.m123810e(templateId, "SINGLE_UNIT_VR") ? new TemplateRequestInput(templateId, null, Integer.valueOf(C17195R.raw.lodging_details_suvr), 2, null) : getLodgingFallbackTemplateRequest();
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public InterfaceC5604i<TemplateState> fetchPageLayoutDetails(@NotNull LineOfBusiness lineOfBusiness, @NotNull ProductIdentifierInput productIdentifierInput) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        return lineOfBusiness == LineOfBusiness.HOTELS ? C5608k.m25657H(this.repository.getRemoteTemplateState(productIdentifierInput), new C173961(lineOfBusiness, productIdentifierInput, null)) : ShoppingTemplateProvider.DefaultImpls.fetchPageLayoutDetails(this, lineOfBusiness, productIdentifierInput);
    }

    @NotNull
    public final TemplateRequestInput getLodgingFallbackTemplateRequest() {
        return this.config.isVrBrand() ? new TemplateRequestInput("DEFAULT_VR_BRAND", null, Integer.valueOf(C17195R.raw.lodging_details_default_vr_brand), 2, null) : new TemplateRequestInput(OneKeyLoyaltyFragment.DEFAULT, null, Integer.valueOf(C17195R.raw.lodging_details_default), 2, null);
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public InterfaceC5604i<TemplateState> getOfflineTemplateState(@NotNull LineOfBusiness lineOfBusiness, @NotNull ProductIdentifierInput productIdentifier, String templateId) {
        InterfaceC5604i<TemplateState> offlineTemplateState;
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        return (templateId == null || (offlineTemplateState = ShoppingTemplateProvider.DefaultImpls.getOfflineTemplateState(this, lineOfBusiness, productIdentifier, templateId)) == null) ? C5608k.m25657H(this.repository.getLocalStaticTemplateId(productIdentifier), new C173972(lineOfBusiness, productIdentifier, null)) : offlineTemplateState;
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public InterfaceC5604i<TemplateState> getRemoteTemplateState(@NotNull LineOfBusiness lineOfBusiness) {
        return ShoppingTemplateProvider.DefaultImpls.getRemoteTemplateState(this, lineOfBusiness);
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public C83040c getStaticTemplateDataSource() {
        return this.staticTemplateDataSource;
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public List<TemplateComponent> getTemplateComponents(@NotNull String str, @NotNull TemplateResponse templateResponse) {
        return ShoppingTemplateProvider.DefaultImpls.getTemplateComponents(this, str, templateResponse);
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public InterfaceC83041d getTemplateDataProvider() {
        return this.templateDataProvider;
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    public TemplateRequestInput getTemplateInputRequest(@NotNull LineOfBusiness lineOfBusiness, @NotNull String templateId) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        if (WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()] == 1) {
            return getLodgingTemplateRequest(templateId);
        }
        return null;
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public ShoppingScreenTemplateState.ProductDetailsTemplateState getScreenTemplateState(@NotNull TemplateResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return new ShoppingScreenTemplateState.ProductDetailsTemplateState(getTemplateComponents(ProductDetailLayoutSection.MAIN_LAYOUT_SECTION.getIdentifier(), response), getTemplateComponents(ProductDetailLayoutSection.TOOLBAR_LAYOUT_SECTION.getIdentifier(), response), getTemplateComponents(ProductDetailLayoutSection.OVERLAY_LAYOUT_SECTION.getIdentifier(), response));
    }
}
