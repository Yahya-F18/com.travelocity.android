package com.expedia.bookings.graphql;

import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.androidcommon.utils.DeviceTypeSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.BexApiExposureInputs;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.DebugContextInput;
import md0.DeviceInput;
import md0.EnumC49272mm;
import md0.ExposureInput;
import md0.IdentityInput;
import md0.mw2;
import md0.yf0;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: BexApiContextInputProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020$2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001eH\u0002¢\u0006\u0004\b1\u0010 J\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u0002052\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010=R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010>R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010@R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010G\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, m122960d2 = {"Lcom/expedia/bookings/graphql/BexApiContextInputProviderImpl;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "cookieManager", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;", "deviceTypeSource", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "Lcom/expedia/bookings/utils/BexApiExposureInputs;", "appExposureInputs", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "privacyTrackingConfig", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "cookieManagementFeatureController", "<init>", "(Lcom/expedia/bookings/utils/PersistentCookieManager;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/utils/BexApiExposureInputs;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;)V", "", "observePrivacyTrackingState", "()V", "Lmd0/z00;", "createClientInfo", "()Lmd0/z00;", "", "getCurrency", "()Ljava/lang/String;", "", "Lmd0/lw0;", "abtests", "Lmd0/xd0;", "createDebugContext", "(Ljava/util/List;)Lmd0/xd0;", "Lmd0/yf0;", "getDeviceType", "()Lmd0/yf0;", "", "getEapid", "()Ljava/lang/Integer;", "Lma/w0;", "Lmd0/ck1;", "createIdentity", "()Lma/w0;", "getDuaid", "Lmd0/mm;", "getAuthenticationState", "()Lmd0/mm;", "Lmd0/u40;", "createContextInput", "(Ljava/util/List;)Lmd0/u40;", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "Lcom/expedia/bookings/utils/BexApiExposureInputs;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "Lmd0/mw2;", "privacyTrackingState", "Lmd0/mw2;", "getContextInput", "()Lmd0/u40;", "contextInput", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class BexApiContextInputProviderImpl implements BexApiContextInputProvider {
    public static final int $stable = 8;

    @NotNull
    private final BexApiExposureInputs appExposureInputs;

    @NotNull
    private final CookieManagementRefactorFeatureController cookieManagementFeatureController;

    @NotNull
    private final PersistentCookieManager cookieManager;

    @NotNull
    private final CurrencyCodeProvider currencyCodeProvider;

    @NotNull
    private final DeviceTypeSource deviceTypeSource;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final CoroutineContext dispatcher;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final PrivacyTrackingConfig privacyTrackingConfig;
    private mw2 privacyTrackingState;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: BexApiContextInputProviderImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.graphql.BexApiContextInputProviderImpl$observePrivacyTrackingState$1", m123675f = "BexApiContextInputProviderImpl.kt", m123676l = {56}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.graphql.BexApiContextInputProviderImpl$observePrivacyTrackingState$1 */
    public static final class C112841 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C112841(Continuation<? super C112841> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BexApiContextInputProviderImpl.this.new C112841(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<mw2> privacyTrackingStateFlow = BexApiContextInputProviderImpl.this.privacyTrackingConfig.getPrivacyTrackingStateFlow();
                final BexApiContextInputProviderImpl bexApiContextInputProviderImpl = BexApiContextInputProviderImpl.this;
                InterfaceC5606j<? super mw2> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.graphql.BexApiContextInputProviderImpl.observePrivacyTrackingState.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((mw2) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(mw2 mw2Var, Continuation<? super Unit> continuation) {
                        BexApiContextInputProviderImpl bexApiContextInputProviderImpl2 = bexApiContextInputProviderImpl;
                        if (mw2Var == null) {
                            mw2Var = null;
                        }
                        bexApiContextInputProviderImpl2.privacyTrackingState = mw2Var;
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (privacyTrackingStateFlow.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C112841) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public BexApiContextInputProviderImpl(@NotNull PersistentCookieManager cookieManager, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull DeviceTypeSource deviceTypeSource, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull IUserStateManager userStateManager, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull BexApiExposureInputs appExposureInputs, @NotNull PrivacyTrackingConfig privacyTrackingConfig, @BexDispatcher(BexDispatchers.f48983IO) @NotNull CoroutineContext dispatcher, @NotNull CookieManagementRefactorFeatureController cookieManagementFeatureController) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(deviceTypeSource, "deviceTypeSource");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(appExposureInputs, "appExposureInputs");
        Intrinsics.checkNotNullParameter(privacyTrackingConfig, "privacyTrackingConfig");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(cookieManagementFeatureController, "cookieManagementFeatureController");
        this.cookieManager = cookieManager;
        this.pointOfSaleSource = pointOfSaleSource;
        this.deviceTypeSource = deviceTypeSource;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.userStateManager = userStateManager;
        this.currencyCodeProvider = currencyCodeProvider;
        this.appExposureInputs = appExposureInputs;
        this.privacyTrackingConfig = privacyTrackingConfig;
        this.dispatcher = dispatcher;
        this.cookieManagementFeatureController = cookieManagementFeatureController;
        observePrivacyTrackingState();
    }

    private final ClientInfoInput createClientInfo() {
        return new ClientInfoInput("android.com.travelocity.android", AbstractC46506w0.INSTANCE.m146519c(BuildConfig.VERSION_NAME));
    }

    private final DebugContextInput createDebugContext(List<ExposureInput> abtests) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.appExposureInputs.getExposureInputs());
        if (abtests != null) {
            arrayList.addAll(abtests);
        }
        return new DebugContextInput(arrayList, null, 2, null);
    }

    private final AbstractC46506w0<IdentityInput> createIdentity() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String duaid = getDuaid();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(this.userStateManager.getExpediaUserId());
        String tuidString = this.userStateManager.getTuidString();
        if (tuidString == null) {
            tuidString = "-1";
        }
        return companion.m146519c(new IdentityInput(companion.m146519c(getAuthenticationState()), duaid, abstractC46506w0M146519c, companion.m146519c(tuidString)));
    }

    private final EnumC49272mm getAuthenticationState() {
        return this.userStateManager.isUserAuthenticated() ? EnumC49272mm.f195810h : EnumC49272mm.f195809g;
    }

    private final String getCurrency() {
        return this.currencyCodeProvider.currencyForLocale(this.pointOfSaleSource.getPointOfSale().getThreeLetterCountryCode());
    }

    private final yf0 getDeviceType() {
        return this.deviceTypeSource.isTablet() ? yf0.f206729h : yf0.f206728g;
    }

    private final String getDuaid() {
        if (this.cookieManagementFeatureController.isRefactoredEnabledForBexApiContextInput()) {
            return this.deviceUserAgentIdProvider.getDuaid();
        }
        String haDeviceId = this.cookieManager.getHaDeviceId();
        return haDeviceId == null ? this.deviceUserAgentIdProvider.getDuaid() : haDeviceId;
    }

    private final Integer getEapid() {
        int eapid = this.pointOfSaleSource.getPointOfSale().getEAPID();
        if (this.pointOfSaleSource.getPointOfSale().shouldLogEAPId(eapid)) {
            return Integer.valueOf(eapid);
        }
        return null;
    }

    private final void observePrivacyTrackingState() {
        C84086k.m264625d(C84107p0.m264714a(this.dispatcher), null, null, new C112841(null), 3, null);
    }

    @Override // com.expedia.bookings.services.graphql.BexApiContextInputProvider
    @NotNull
    public ContextInput createContextInput(List<ExposureInput> abtests) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(createClientInfo());
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(getCurrency());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(createDebugContext(abtests));
        DeviceInput deviceInput = new DeviceInput(getDeviceType());
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(getEapid());
        AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(Integer.valueOf(this.pointOfSaleSource.getPointOfSale().getTpid()));
        AbstractC46506w0<IdentityInput> abstractC46506w0CreateIdentity = createIdentity();
        String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        return new ContextInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, deviceInput, abstractC46506w0M146519c4, abstractC46506w0CreateIdentity, localeIdentifier, companion.m146519c(this.privacyTrackingState), this.pointOfSaleSource.getPointOfSale().getSiteId(), abstractC46506w0M146519c5);
    }

    @Override // com.expedia.bookings.services.graphql.BexApiContextInputProvider
    @NotNull
    public ContextInput getContextInput() {
        return createContextInput(null);
    }
}
