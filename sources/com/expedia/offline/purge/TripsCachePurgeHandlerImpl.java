package com.expedia.offline.purge;

import android.content.SharedPreferences;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import iv2.C35659b;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Cache;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: TripsCachePurgeHelper.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/offline/purge/TripsCachePurgeHandlerImpl;", "Lcom/expedia/offline/purge/TripsCachePurgeHandler;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lxv3/k0;", "coroutineDispatcher", "Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;", "offlineDataSource", "Lokhttp3/Cache;", "okHttpCache", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Landroid/content/SharedPreferences;Lxv3/k0;Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;Lokhttp3/Cache;)V", "", "cacheVersion", "", "purgeDataAndApolloCache", "(Ljava/lang/String;)V", "purgeOfflineHttpCache", "()V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Landroid/content/SharedPreferences;", "Lxv3/k0;", "Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;", "Lokhttp3/Cache;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsCachePurgeHandlerImpl implements TripsCachePurgeHandler {

    @NotNull
    public static final String TRIPS_TEMPLATE_CACHE_KEY_MATCHER = "template?templateId=trips-template-redirect";

    @NotNull
    private final AbstractC84087k0 coroutineDispatcher;

    @NotNull
    private final TripsViewOfflineDataSource offlineDataSource;

    @NotNull
    private final Cache okHttpCache;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    public static final int $stable = 8;

    /* compiled from: TripsCachePurgeHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.offline.purge.TripsCachePurgeHandlerImpl$purgeDataAndApolloCache$1", m123675f = "TripsCachePurgeHelper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.offline.purge.TripsCachePurgeHandlerImpl$purgeDataAndApolloCache$1 */
    public static final class C163831 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C163831(Continuation<? super C163831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsCachePurgeHandlerImpl.this.new C163831(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TripsCachePurgeHandlerImpl.this.offlineDataSource.clear();
            C35659b.m106706a();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C163831) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsCachePurgeHandlerImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull SharedPreferences sharedPreferences, @NotNull AbstractC84087k0 coroutineDispatcher, @NotNull TripsViewOfflineDataSource offlineDataSource, @NotNull Cache okHttpCache) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(okHttpCache, "okHttpCache");
        this.tnLEvaluator = tnLEvaluator;
        this.sharedPreferences = sharedPreferences;
        this.coroutineDispatcher = coroutineDispatcher;
        this.offlineDataSource = offlineDataSource;
        this.okHttpCache = okHttpCache;
    }

    @Override // com.expedia.offline.purge.TripsCachePurgeHandler
    public void purgeDataAndApolloCache(@NotNull String cacheVersion) {
        Intrinsics.checkNotNullParameter(cacheVersion, "cacheVersion");
        if (TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.TRIPS_CACHE_PURGING, false, 2, null)) {
            return;
        }
        String string = this.sharedPreferences.getString(Constants.TRIPS_CACHE_VERSION, null);
        this.sharedPreferences.edit().putString(Constants.TRIPS_CACHE_VERSION, cacheVersion).apply();
        if (string == null || cacheVersion.length() <= 0 || Intrinsics.m123810e(cacheVersion, string)) {
            return;
        }
        C84086k.m264625d(C84107p0.m264714a(this.coroutineDispatcher), null, null, new C163831(null), 3, null);
    }

    @Override // com.expedia.offline.purge.TripsCachePurgeHandler
    public void purgeOfflineHttpCache() throws IOException {
        Iterator<String> itUrls = this.okHttpCache.urls();
        while (itUrls.hasNext()) {
            if (StringsKt.m130301U(itUrls.next(), TRIPS_TEMPLATE_CACHE_KEY_MATCHER, false, 2, null)) {
                itUrls.remove();
            }
        }
    }

    public /* synthetic */ TripsCachePurgeHandlerImpl(TnLEvaluator tnLEvaluator, SharedPreferences sharedPreferences, AbstractC84087k0 abstractC84087k0, TripsViewOfflineDataSource tripsViewOfflineDataSource, Cache cache, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(tnLEvaluator, sharedPreferences, (i14 & 4) != 0 ? C84060e1.m264495b() : abstractC84087k0, tripsViewOfflineDataSource, cache);
    }
}
