package com.expedia.bookings.cache;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionCacheDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\tH\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/cache/SessionCacheDataSource;", "K", "V", "Lcom/expedia/bookings/cache/OfflineDataSource;", "<init>", "()V", "mutableMap", "", "save", "", Element.JSON_PROPERTY_KEY, "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "delete", "(Ljava/lang/Object;)V", "clearAll", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public class SessionCacheDataSource<K, V> implements OfflineDataSource<K, V> {

    @NotNull
    private final Map<K, V> mutableMap = new LinkedHashMap();

    @Override // com.expedia.bookings.cache.OfflineDataSource
    public void clearAll() {
        this.mutableMap.clear();
    }

    @Override // com.expedia.bookings.cache.OfflineDataSource
    public void delete(K key) {
        this.mutableMap.remove(key);
    }

    @Override // com.expedia.bookings.cache.OfflineDataSource
    public V get(K key) {
        return this.mutableMap.get(key);
    }

    @Override // com.expedia.bookings.cache.OfflineDataSource
    public void save(K key, V value) {
        this.mutableMap.put(key, value);
    }
}
