package io.ably.lib.util;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class CollectionUtils {
    private CollectionUtils() {
    }

    public static <K, V> Map<K, V> copy(Map<K, V> map) {
        HashMap map2 = new HashMap(map.size());
        map2.putAll(map);
        return map2;
    }
}
