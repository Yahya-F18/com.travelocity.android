package com.expedia.bookings.graphql;

import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.androidcommon.utils.AppExposureInputs;
import com.expedia.bookings.androidcommon.utils.DeviceTypeSource;
import com.expedia.bookings.apollographql.type.AuthenticationState;
import com.expedia.bookings.apollographql.type.ClientInfoInput;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.DebugContextInput;
import com.expedia.bookings.apollographql.type.DeviceInput;
import com.expedia.bookings.apollographql.type.DeviceType;
import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.apollographql.type.IdentityInput;
import com.expedia.bookings.apollographql.type.PrivacyTrackingState;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.services.graphql.IContextInputProvider;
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
import md0.mw2;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ContextInputProvider.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u0004\u0018\u00010 2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u0010\u001cJ\u0011\u00104\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b4\u0010\u001cJ\u000f\u00105\u001a\u00020\u001aH\u0002¢\u0006\u0004\b5\u0010\u001cJ\u000f\u00106\u001a\u00020\u001aH\u0002¢\u0006\u0004\b6\u0010\u001cJ\u000f\u00107\u001a\u00020)H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u0002092\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010BR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010I\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006J"}, m122960d2 = {"Lcom/expedia/bookings/graphql/ContextInputProvider;", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;", "deviceTypeSource", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "Lcom/expedia/bookings/androidcommon/utils/AppExposureInputs;", "appExposureInputs", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "privacyTrackingConfig", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/androidcommon/utils/AppExposureInputs;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;Lkotlin/coroutines/CoroutineContext;)V", "", "observePrivacyTrackingState", "()V", "Lcom/expedia/bookings/apollographql/type/ClientInfoInput;", "createClientInfo", "()Lcom/expedia/bookings/apollographql/type/ClientInfoInput;", "", "getCurrency", "()Ljava/lang/String;", "", "Lcom/expedia/bookings/apollographql/type/ExposureInput;", "abtests", "Lcom/expedia/bookings/apollographql/type/DebugContextInput;", "createDebugContext", "(Ljava/util/List;)Lcom/expedia/bookings/apollographql/type/DebugContextInput;", "Lcom/expedia/bookings/apollographql/type/DeviceInput;", "createDevice", "()Lcom/expedia/bookings/apollographql/type/DeviceInput;", "Lcom/expedia/bookings/apollographql/type/DeviceType;", "getDeviceType", "()Lcom/expedia/bookings/apollographql/type/DeviceType;", "", "getEapid", "()Ljava/lang/Integer;", "Lma/w0;", "Lcom/expedia/bookings/apollographql/type/IdentityInput;", "createIdentity", "()Lma/w0;", "Lcom/expedia/bookings/apollographql/type/AuthenticationState;", "getAuthenticationState", "()Lcom/expedia/bookings/apollographql/type/AuthenticationState;", "getDuaid", "getExpUserId", "getTuid", "getLocale", "getSiteId", "()I", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "createContextInput", "(Ljava/util/List;)Lcom/expedia/bookings/apollographql/type/ContextInput;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "Lcom/expedia/bookings/androidcommon/utils/AppExposureInputs;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "privacyTrackingState", "Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "getContextInput", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "contextInput", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ContextInputProvider implements IContextInputProvider {
    public static final int $stable = 8;

    @NotNull
    private final AppExposureInputs appExposureInputs;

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
    private PrivacyTrackingState privacyTrackingState;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: ContextInputProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.graphql.ContextInputProvider$observePrivacyTrackingState$1", m123675f = "ContextInputProvider.kt", m123676l = {51}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.graphql.ContextInputProvider$observePrivacyTrackingState$1 */
    public static final class C112851 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C112851(Continuation<? super C112851> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContextInputProvider.this.new C112851(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<mw2> privacyTrackingStateFlow = ContextInputProvider.this.privacyTrackingConfig.getPrivacyTrackingStateFlow();
                final ContextInputProvider contextInputProvider = ContextInputProvider.this;
                InterfaceC5606j<? super mw2> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.graphql.ContextInputProvider.observePrivacyTrackingState.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((mw2) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(mw2 mw2Var, Continuation<? super Unit> continuation) {
                        ContextInputProvider contextInputProvider2 = contextInputProvider;
                        contextInputProvider2.privacyTrackingState = mw2Var != null ? contextInputProvider2.privacyTrackingConfig.convertBexToExpediaTrackingState(mw2Var) : null;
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
            return ((C112851) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ContextInputProvider(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull DeviceTypeSource deviceTypeSource, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull IUserStateManager userStateManager, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull AppExposureInputs appExposureInputs, @NotNull PrivacyTrackingConfig privacyTrackingConfig, @BexDispatcher(BexDispatchers.f48983IO) @NotNull CoroutineContext dispatcher) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(deviceTypeSource, "deviceTypeSource");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(appExposureInputs, "appExposureInputs");
        Intrinsics.checkNotNullParameter(privacyTrackingConfig, "privacyTrackingConfig");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.pointOfSaleSource = pointOfSaleSource;
        this.deviceTypeSource = deviceTypeSource;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.userStateManager = userStateManager;
        this.currencyCodeProvider = currencyCodeProvider;
        this.appExposureInputs = appExposureInputs;
        this.privacyTrackingConfig = privacyTrackingConfig;
        this.dispatcher = dispatcher;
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

    private final DeviceInput createDevice() {
        return new DeviceInput(getDeviceType());
    }

    private final AbstractC46506w0<IdentityInput> createIdentity() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146519c(new IdentityInput(companion.m146519c(getAuthenticationState()), getDuaid(), companion.m146519c(getExpUserId()), companion.m146519c(getTuid())));
    }

    private final AuthenticationState getAuthenticationState() {
        return this.userStateManager.isUserAuthenticated() ? AuthenticationState.AUTHENTICATED : AuthenticationState.ANONYMOUS;
    }

    private final String getCurrency() {
        return this.currencyCodeProvider.currencyForLocale(this.pointOfSaleSource.getPointOfSale().getThreeLetterCountryCode());
    }

    private final DeviceType getDeviceType() {
        return this.deviceTypeSource.isTablet() ? DeviceType.APP_TABLET : DeviceType.APP_PHONE;
    }

    private final String getDuaid() {
        return this.deviceUserAgentIdProvider.getDuaid();
    }

    private final Integer getEapid() {
        int eapid = this.pointOfSaleSource.getPointOfSale().getEAPID();
        if (this.pointOfSaleSource.getPointOfSale().shouldLogEAPId(eapid)) {
            return Integer.valueOf(eapid);
        }
        return null;
    }

    private final String getExpUserId() {
        return this.userStateManager.getExpediaUserId();
    }

    private final String getLocale() {
        String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        return localeIdentifier;
    }

    private final int getSiteId() {
        return this.pointOfSaleSource.getPointOfSale().getSiteId();
    }

    private final String getTuid() {
        String tuidString = this.userStateManager.getTuidString();
        return tuidString == null ? "-1" : tuidString;
    }

    private final void observePrivacyTrackingState() {
        C84086k.m264625d(C84107p0.m264714a(this.dispatcher), null, null, new C112851(null), 3, null);
    }

    @Override // com.expedia.bookings.services.graphql.IContextInputProvider
    @NotNull
    public ContextInput createContextInput(List<ExposureInput> abtests) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(createClientInfo());
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(getCurrency());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(createDebugContext(abtests));
        DeviceInput deviceInputCreateDevice = createDevice();
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(getEapid());
        AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(Integer.valueOf(this.pointOfSaleSource.getPointOfSale().getTpid()));
        return new ContextInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, deviceInputCreateDevice, abstractC46506w0M146519c4, createIdentity(), getLocale(), companion.m146519c(this.privacyTrackingState), getSiteId(), abstractC46506w0M146519c5);
    }

    @Override // com.expedia.bookings.services.graphql.IContextInputProvider
    @NotNull
    public ContextInput getContextInput() {
        return createContextInput(null);
    }
}
