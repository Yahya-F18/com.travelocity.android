package com.expedia.packages.psr.common.interceptors;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.graphql.GraphQlResponseLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.packages.data.NetworkCallLogger;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesNetworkLoggingInterceptor.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0014\u001a\u00020\u0013\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJC\u0010 \u001a\u00020\u00132\"\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001bj\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016`\u001c2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u0016*\u0004\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u0016*\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&J;\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0)\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R&\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160.028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/packages/psr/common/interceptors/PackagesNetworkLoggingInterceptor;", "Lbb/a;", "Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;", "logger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "isNetworkLoggingEnabled", "()Z", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lma/e;", "it", "", "loadingStart", "", "validateAndLogResponse", "(Lma/d;Lma/e;J)V", "", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "Lkotlin/Pair;", "isValidRequest", "(Ljava/lang/String;)Lkotlin/Pair;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extras", Element.JSON_PROPERTY_KEY, "value", "addExtraData", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V", "defaultValue", "getOrDefault", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getLoadingDurationInSeconds", "(J)Ljava/lang/String;", "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "", "Lna/f;", "headers", "Ljava/util/List;", "", "validRequestTypes", "Ljava/util/Map;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesNetworkLoggingInterceptor implements InterfaceC6282a {
    public static final int $stable = 8;

    @NotNull
    private final List<HttpHeader> headers;

    @NotNull
    private final GraphQlResponseLogger logger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final Map<String, List<String>> validRequestTypes;

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: PackagesNetworkLoggingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/e;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.common.interceptors.PackagesNetworkLoggingInterceptor$intercept$1", m123675f = "PackagesNetworkLoggingInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.common.interceptors.PackagesNetworkLoggingInterceptor$intercept$1 */
    public static final class C165791<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $loadingStart;
        final /* synthetic */ C46467d<D> $request;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C165791(C46467d<D> c46467d, long j14, Continuation<? super C165791> continuation) {
            super(2, continuation);
            this.$request = c46467d;
            this.$loadingStart = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C165791 c165791 = PackagesNetworkLoggingInterceptor.this.new C165791(this.$request, this.$loadingStart, continuation);
            c165791.L$0 = obj;
            return c165791;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C46469e c46469e = (C46469e) this.L$0;
            if (PackagesNetworkLoggingInterceptor.this.isNetworkLoggingEnabled()) {
                PackagesNetworkLoggingInterceptor.this.validateAndLogResponse(this.$request, c46469e, this.$loadingStart);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((C165791) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PackagesNetworkLoggingInterceptor(@NotNull GraphQlResponseLogger logger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.logger = logger;
        this.tnLEvaluator = tnLEvaluator;
        this.headers = C41062e.m123518e(new HttpHeader(Constants.SERVICE_HEADER_NAME, Constants.SERVICE_PACKAGES));
        NetworkCallLogger networkCallLogger = NetworkCallLogger.INSTANCE;
        this.validRequestTypes = C41077t.m123594n(TuplesKt.m122991a("HSR", networkCallLogger.getPackagesDynamicHSRCalls()), TuplesKt.m122991a("CSR", networkCallLogger.getPackagesDynamicCSRCalls()), TuplesKt.m122991a("PDP", networkCallLogger.getPackagesDynamicPDPCalls()), TuplesKt.m122991a("FOS|FIS", networkCallLogger.getPackagesDynamicFlightsCalls()), TuplesKt.m122991a("UDP", networkCallLogger.getPackagesDynamicUDPCalls()), TuplesKt.m122991a("PB_SRP", networkCallLogger.getPackagesPreBundleSRPCalls()), TuplesKt.m122991a("PB_UDP", networkCallLogger.getPackagesPreBundleUDPCalls()), TuplesKt.m122991a("DY_PB_COMMON", networkCallLogger.getDynamicPBCommonCalls()));
    }

    private final void addExtraData(HashMap<String, String> extras, String key, String value) {
        extras.put(key, value);
    }

    private final String getLoadingDurationInSeconds(long j14) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf((System.currentTimeMillis() - j14) / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String getOrDefault(String str, String str2) {
        return str == null ? str2 : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNetworkLoggingEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.PACKAGES_NETWORK_LOGGING, false, 2, null);
    }

    private final Pair<Boolean, String> isValidRequest(String operationName) {
        Map<String, List<String>> map = this.validRequestTypes;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(TuplesKt.m122991a((String) it.next(), key));
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        String str = (String) C41077t.m123602v(arrayList).get(operationName);
        return TuplesKt.m122991a(Boolean.valueOf(str != null), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized <D extends InterfaceC46502u0.a> void validateAndLogResponse(C46467d<D> request, C46469e<D> it, long loadingStart) {
        Pair<Boolean, String> pairIsValidRequest = isValidRequest(request.m146376g().name());
        boolean zBooleanValue = pairIsValidRequest.m122967a().booleanValue();
        String strM122968b = pairIsValidRequest.m122968b();
        if (zBooleanValue) {
            HashMap<String, String> mapM123592l = C41077t.m123592l(TuplesKt.m122991a(PackagesNetworkLoggingInterceptorKt.SCREEN_NAME, getOrDefault(strM122968b, "Unknown")));
            addExtraData(mapM123592l, "loadingDurationInSeconds", getLoadingDurationInSeconds(loadingStart));
            this.logger.logResponseEvent(it, this.headers, mapM123592l);
        }
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        return C5608k.m25669T(chain.mo27580a(request.m146381l().m146385d()), new C165791(request, System.currentTimeMillis(), null));
    }
}
