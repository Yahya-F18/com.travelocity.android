package com.expedia.bookings.services.repo;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCacheDataSource.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00002\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000b2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0001H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/services/repo/EGCacheDataSource;", "K", "V", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "<init>", "()V", Element.JSON_PROPERTY_KEY, "data", "", "addIfNotExists", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Law3/i;", "load", "(Ljava/lang/Object;)Law3/i;", "save", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Law3/e0;", "map", "Ljava/util/Map;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class EGCacheDataSource<K, V> implements EGOfflineDataSource<K, V> {

    @NotNull
    private final Map<K, InterfaceC5597e0<V>> map = new LinkedHashMap();

    private final void addIfNotExists(K key, V data) {
        if (this.map.containsKey(key)) {
            return;
        }
        this.map.put(key, C5629u0.m25784a(data));
    }

    @Override // com.expedia.bookings.services.repo.EGOfflineDataSource
    public Object clearAll(@NotNull Continuation<? super Unit> continuation) {
        Iterator<Map.Entry<K, InterfaceC5597e0<V>>> it = this.map.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().setValue(null);
        }
        this.map.clear();
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.repo.EGOfflineDataSource
    public Object delete(K k14, @NotNull Continuation<? super Unit> continuation) {
        InterfaceC5597e0<V> interfaceC5597e0 = this.map.get(k14);
        if (interfaceC5597e0 != null) {
            interfaceC5597e0.setValue(null);
        }
        this.map.remove(k14);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.repo.EGOfflineDataSource
    @NotNull
    public InterfaceC5604i<V> load(K key) {
        addIfNotExists(key, null);
        return (InterfaceC5604i) C41077t.m123591k(this.map, key);
    }

    @Override // com.expedia.bookings.services.repo.EGOfflineDataSource
    public Object save(K k14, V v14, @NotNull Continuation<? super Unit> continuation) {
        addIfNotExists(k14, v14);
        ((InterfaceC5597e0) C41077t.m123591k(this.map, k14)).setValue(v14);
        return Unit.f159932a;
    }
}
