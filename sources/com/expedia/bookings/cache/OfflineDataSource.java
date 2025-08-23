package com.expedia.bookings.cache;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;

/* compiled from: OfflineDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0001H&¢\u0006\u0002\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u0005H&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/cache/OfflineDataSource;", "K", "V", "", "save", "", Element.JSON_PROPERTY_KEY, "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "delete", "(Ljava/lang/Object;)V", "clearAll", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface OfflineDataSource<K, V> {
    void clearAll();

    void delete(K key);

    V get(K key);

    void save(K key, V value);
}
