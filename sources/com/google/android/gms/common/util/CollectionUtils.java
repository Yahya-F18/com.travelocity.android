package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import androidx.collection.C1740b;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@KeepForSdk
/* loaded from: classes10.dex */
public final class CollectionUtils {
    private CollectionUtils() {
    }

    @KeepForSdk
    public static boolean isEmpty(Collection<?> collection) {
        if (collection == null) {
            return true;
        }
        return collection.isEmpty();
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf() {
        return Collections.EMPTY_LIST;
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@NonNull K k14, @NonNull V v14, @NonNull K k15, @NonNull V v15, @NonNull K k16, @NonNull V v16) {
        Map mapZza = zza(3, false);
        mapZza.put(k14, v14);
        mapZza.put(k15, v15);
        mapZza.put(k16, v16);
        return Collections.unmodifiableMap(mapZza);
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOfKeyValueArrays(@NonNull K[] kArr, @NonNull V[] vArr) {
        int length = kArr.length;
        int length2 = vArr.length;
        if (length != length2) {
            throw new IllegalArgumentException("Key and values array lengths not equal: " + length + " != " + length2);
        }
        if (length == 0) {
            return Collections.EMPTY_MAP;
        }
        if (length == 1) {
            return Collections.singletonMap(kArr[0], vArr[0]);
        }
        Map mapZza = zza(length, false);
        for (int i14 = 0; i14 < kArr.length; i14++) {
            mapZza.put(kArr[i14], vArr[i14]);
        }
        return Collections.unmodifiableMap(mapZza);
    }

    @NonNull
    @KeepForSdk
    public static <T> Set<T> mutableSetOfWithSize(int i14) {
        return i14 == 0 ? new C1740b() : zzb(i14, true);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@NonNull T t14, @NonNull T t15, @NonNull T t16) {
        Set setZzb = zzb(3, false);
        setZzb.add(t14);
        setZzb.add(t15);
        setZzb.add(t16);
        return Collections.unmodifiableSet(setZzb);
    }

    private static Map zza(int i14, boolean z14) {
        return i14 <= 256 ? new C1737a(i14) : new HashMap(i14, 1.0f);
    }

    private static Set zzb(int i14, boolean z14) {
        if (i14 <= (true != z14 ? 256 : 128)) {
            return new C1740b(i14);
        }
        return new HashSet(i14, true != z14 ? 1.0f : 0.75f);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@NonNull T t14) {
        return Collections.singletonList(t14);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@NonNull T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.EMPTY_LIST;
        }
        if (length != 1) {
            return Collections.unmodifiableList(Arrays.asList(tArr));
        }
        return Collections.singletonList(tArr[0]);
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@NonNull K k14, @NonNull V v14, @NonNull K k15, @NonNull V v15, @NonNull K k16, @NonNull V v16, @NonNull K k17, @NonNull V v17, @NonNull K k18, @NonNull V v18, @NonNull K k19, @NonNull V v19) {
        Map mapZza = zza(6, false);
        mapZza.put(k14, v14);
        mapZza.put(k15, v15);
        mapZza.put(k16, v16);
        mapZza.put(k17, v17);
        mapZza.put(k18, v18);
        mapZza.put(k19, v19);
        return Collections.unmodifiableMap(mapZza);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@NonNull T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.EMPTY_SET;
        }
        if (length == 1) {
            return Collections.singleton(tArr[0]);
        }
        if (length == 2) {
            T t14 = tArr[0];
            T t15 = tArr[1];
            Set setZzb = zzb(2, false);
            setZzb.add(t14);
            setZzb.add(t15);
            return Collections.unmodifiableSet(setZzb);
        }
        if (length == 3) {
            return setOf(tArr[0], tArr[1], tArr[2]);
        }
        if (length != 4) {
            Set setZzb2 = zzb(length, false);
            Collections.addAll(setZzb2, tArr);
            return Collections.unmodifiableSet(setZzb2);
        }
        T t16 = tArr[0];
        T t17 = tArr[1];
        T t18 = tArr[2];
        T t19 = tArr[3];
        Set setZzb3 = zzb(4, false);
        setZzb3.add(t16);
        setZzb3.add(t17);
        setZzb3.add(t18);
        setZzb3.add(t19);
        return Collections.unmodifiableSet(setZzb3);
    }
}
