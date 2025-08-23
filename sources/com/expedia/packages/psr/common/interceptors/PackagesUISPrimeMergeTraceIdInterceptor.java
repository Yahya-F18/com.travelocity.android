package com.expedia.packages.psr.common.interceptors;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.bookings.Apollo4MigrationInterceptorHelperKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Extensions;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;

/* compiled from: PackagesUISPrimeMergeTraceIdInterceptor.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R#\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "uisPrimeProvider", "<init>", "(Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;)V", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "", "resetPropertyTraceId", "()V", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "Law3/e0;", "", "", "_traceIdFlow", "Law3/e0;", "Law3/s0;", "traceIdFlow", "Law3/s0;", "getTraceIdFlow", "()Law3/s0;", "Companion", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUISPrimeMergeTraceIdInterceptor implements UISPrimeMergeInterceptor {

    @NotNull
    private final InterfaceC5597e0<List<String>> _traceIdFlow;

    @NotNull
    private final InterfaceC5625s0<List<String>> traceIdFlow;

    @NotNull
    private final LegacyUISPrimeProvider uisPrimeProvider;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Map<String, String> packagesTraceIdMap = C41077t.m123595o(TuplesKt.m122991a("packageDetails", null), TuplesKt.m122991a("LodgingProductCard", null), TuplesKt.m122991a("FlightsProductCard", null), TuplesKt.m122991a("androidPackagesShoppingPathPrimers", null));

    /* compiled from: PackagesUISPrimeMergeTraceIdInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0003R\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor$Companion;", "", "<init>", "()V", "", Element.JSON_PROPERTY_KEY, ReqResponseLog.KEY_TRACE_ID, "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "uisPrimeProvider", "Law3/e0;", "", "traceIdFlow", "", "mergeTraceId", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;Law3/e0;)V", "", "isReadyToTriggerDetailsPageMergeCall", "()Z", "resetMergedPropertyTraceId", "", "packagesTraceIdMap", "Ljava/util/Map;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean isReadyToTriggerDetailsPageMergeCall() {
            Collection collectionValues = PackagesUISPrimeMergeTraceIdInterceptor.packagesTraceIdMap.values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                return true;
            }
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((String) it.next()) == null) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized void mergeTraceId(String key, String traceId, LegacyUISPrimeProvider uisPrimeProvider, InterfaceC5597e0<List<String>> traceIdFlow) {
            List<String> value;
            PackagesUISPrimeMergeTraceIdInterceptor.packagesTraceIdMap.put(key, traceId);
            if (isReadyToTriggerDetailsPageMergeCall()) {
                List<String> listQ1 = CollectionsKt.m123352q1(CollectionsKt.m123355s0(PackagesUISPrimeMergeTraceIdInterceptor.packagesTraceIdMap.values()));
                do {
                    value = traceIdFlow.getValue();
                    List<String> list = value;
                } while (!traceIdFlow.compareAndSet(value, listQ1));
                uisPrimeProvider.mergeTraceId(listQ1, traceId);
                resetMergedPropertyTraceId();
            }
        }

        public final synchronized void resetMergedPropertyTraceId() {
            Iterator it = PackagesUISPrimeMergeTraceIdInterceptor.packagesTraceIdMap.entrySet().iterator();
            while (it.hasNext()) {
                ((Map.Entry) it.next()).setValue(null);
            }
        }

        private Companion() {
        }
    }

    public PackagesUISPrimeMergeTraceIdInterceptor(@NotNull LegacyUISPrimeProvider uisPrimeProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeProvider, "uisPrimeProvider");
        this.uisPrimeProvider = uisPrimeProvider;
        InterfaceC5597e0<List<String>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._traceIdFlow = interfaceC5597e0M25784a;
        this.traceIdFlow = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @NotNull
    public final InterfaceC5625s0<List<String>> getTraceIdFlow() {
        return this.traceIdFlow;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Object next;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        String str = responseProceed.headers().get(Extensions.KEY_TRACE_ID);
        if (str != null) {
            String operationNameOrThrow = Apollo4MigrationInterceptorHelperKt.getOperationNameOrThrow(responseProceed.request());
            Iterator<T> it = packagesTraceIdMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((Map.Entry) next).getKey(), operationNameOrThrow)) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new PackagesUISPrimeMergeTraceIdInterceptor$intercept$1$2$1(entry, str, this, null), 3, null);
            }
        }
        return responseProceed;
    }

    @Override // com.expedia.analytics.legacy.UISPrimeMergeInterceptor
    public void resetPropertyTraceId() {
        INSTANCE.resetMergedPropertyTraceId();
    }
}
