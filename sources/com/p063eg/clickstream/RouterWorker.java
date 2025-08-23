package com.p063eg.clickstream;

import android.content.Context;
import androidx.work.AbstractC4956u;
import androidx.work.C4904h;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RouterWorker.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/eg/clickstream/RouterWorker;", "Landroidx/work/u;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "param", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/o;", "Landroidx/work/u$a;", "startWork", "()Lcom/google/common/util/concurrent/o;", "", "onStopped", "()V", "", "workerFactoryName", "Ljava/lang/String;", "getWorkerFactoryName", "()Ljava/lang/String;", "Landroidx/work/h;", "delegateWorkerFactory", "Landroidx/work/h;", "delegateWorker", "Landroidx/work/u;", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class RouterWorker extends AbstractC4956u {
    private final AbstractC4956u delegateWorker;
    private final C4904h delegateWorkerFactory;

    @NotNull
    private final String workerFactoryName;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String WORKER_FACTORY_NAME = "WORKER_FACTORY_NAME";

    @NotNull
    private static final String OFFLINE_CACHE_EVENT_WORKER_NAME = "clickstream_cache_event_worker_name";

    @NotNull
    private static final AbstractMutableMap<String, C4904h> workerFactories = new AbstractMutableMap<String, C4904h>() { // from class: com.eg.clickstream.RouterWorker$Companion$workerFactories$1

        @NotNull
        private final Map<String, C4904h> backingWorkerMap = new LinkedHashMap();

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof String) {
                return containsKey((String) obj);
            }
            return false;
        }

        public /* bridge */ boolean containsValue(C4904h c4904h) {
            return super.containsValue((Object) c4904h);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ C4904h get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // kotlin.collections.AbstractMutableMap
        @NotNull
        public Set<Map.Entry<String, C4904h>> getEntries() {
            return this.backingWorkerMap.entrySet();
        }

        public final /* bridge */ C4904h getOrDefault(Object obj, C4904h c4904h) {
            return !(obj instanceof String) ? c4904h : getOrDefault((String) obj, c4904h);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ C4904h remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof C4904h) {
                return containsValue((C4904h) obj);
            }
            return false;
        }

        public /* bridge */ C4904h get(String str) {
            return (C4904h) super.get((Object) str);
        }

        public /* bridge */ C4904h getOrDefault(String str, C4904h c4904h) {
            return (C4904h) super.getOrDefault((Object) str, (String) c4904h);
        }

        @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
        public C4904h put(@NotNull String key, @NotNull C4904h value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return this.backingWorkerMap.put(key, value);
        }

        public /* bridge */ C4904h remove(String str) {
            return (C4904h) super.remove((Object) str);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (C4904h) obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof String) && (obj2 instanceof C4904h)) {
                return remove((String) obj, (C4904h) obj2);
            }
            return false;
        }

        public /* bridge */ boolean remove(String str, C4904h c4904h) {
            return super.remove((Object) str, (Object) c4904h);
        }
    };

    /* compiled from: RouterWorker.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/eg/clickstream/RouterWorker$Companion;", "", "<init>", "()V", "", "WORKER_FACTORY_NAME", "Ljava/lang/String;", "getWORKER_FACTORY_NAME", "()Ljava/lang/String;", "OFFLINE_CACHE_EVENT_WORKER_NAME", "getOFFLINE_CACHE_EVENT_WORKER_NAME", "Lkotlin/collections/AbstractMutableMap;", "Landroidx/work/h;", "workerFactories", "Lkotlin/collections/AbstractMutableMap;", "getWorkerFactories", "()Lkotlin/collections/AbstractMutableMap;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOFFLINE_CACHE_EVENT_WORKER_NAME() {
            return RouterWorker.OFFLINE_CACHE_EVENT_WORKER_NAME;
        }

        @NotNull
        public final String getWORKER_FACTORY_NAME() {
            return RouterWorker.WORKER_FACTORY_NAME;
        }

        @NotNull
        public final AbstractMutableMap<String, C4904h> getWorkerFactories() {
            return RouterWorker.workerFactories;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouterWorker(@NotNull Context appContext, @NotNull WorkerParameters param) {
        super(appContext, param);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(param, "param");
        String strM23394j = param.m23317d().m23394j(WORKER_FACTORY_NAME);
        strM23394j = strM23394j == null ? "" : strM23394j;
        this.workerFactoryName = strM23394j;
        C4904h c4904h = workerFactories.get(strM23394j);
        this.delegateWorkerFactory = c4904h;
        this.delegateWorker = c4904h != null ? c4904h.createWorker(appContext, CachedEventWorker.class.getName(), param) : null;
    }

    @NotNull
    public final String getWorkerFactoryName() {
        return this.workerFactoryName;
    }

    @Override // androidx.work.AbstractC4956u
    public void onStopped() {
        super.onStopped();
        AbstractC4956u abstractC4956u = this.delegateWorker;
        if (abstractC4956u != null) {
            abstractC4956u.onStopped();
        }
    }

    @Override // androidx.work.AbstractC4956u
    @NotNull
    public InterfaceFutureC19207o<AbstractC4956u.a> startWork() {
        AbstractC4956u abstractC4956u = this.delegateWorker;
        if (abstractC4956u == null) {
            throw new IllegalArgumentException("No delegateWorker available");
        }
        InterfaceFutureC19207o<AbstractC4956u.a> interfaceFutureC19207oStartWork = abstractC4956u.startWork();
        Intrinsics.m123812g(interfaceFutureC19207oStartWork);
        return interfaceFutureC19207oStartWork;
    }
}
