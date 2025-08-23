package androidx.collection;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p626u.C74594a;
import p626u.C74597d;

/* compiled from: SimpleArrayMap.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\tJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0012\u001a\u00028\u0002\"\n\b\u0002\u0010\u0010*\u0004\u0018\u00018\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00028\u0002H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0007J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00028\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\u001bJ\u001a\u0010\"\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00028\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010&\u001a\u00028\u00002\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00028\u00012\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010'J\u001f\u0010)\u001a\u00028\u00012\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0019H\u0016¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b-\u0010\u0013J'\u0010.\u001a\u00020\u00142\u0016\u0010\b\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b.\u0010\tJ!\u0010/\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b/\u0010\u0013J\u0019\u00100\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b0\u0010#J\u001f\u00100\u001a\u00020\u00192\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00028\u00012\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010'J!\u00103\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b3\u0010\u0013J'\u00103\u001a\u00020\u00192\u0006\u0010\n\u001a\u00028\u00002\u0006\u00104\u001a\u00028\u00012\u0006\u00105\u001a\u00028\u0001H\u0016¢\u0006\u0004\b3\u00106J\u000f\u00107\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010\u000fJ\u001a\u00109\u001a\u00020\u00192\b\u00108\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b9\u0010\u001bJ\u000f\u0010:\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010\u000fJ\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010D¨\u0006E"}, m122960d2 = {"Landroidx/collection/a1;", "K", "V", "", "", "capacity", "<init>", "(I)V", "map", "(Landroidx/collection/a1;)V", Element.JSON_PROPERTY_KEY, "hash", "indexOf", "(Ljava/lang/Object;I)I", "indexOfNull", "()I", "T", "defaultValue", "getOrDefaultInternal", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "clear", "()V", "minimumCapacity", "ensureCapacity", "", "containsKey", "(Ljava/lang/Object;)Z", "indexOfKey", "(Ljava/lang/Object;)I", "value", "__restricted$indexOfValue", "indexOfValue", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefault", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "keyAt", "(I)Ljava/lang/Object;", "valueAt", "setValueAt", "(ILjava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "put", "putAll", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "removeAt", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "size", "other", "equals", "hashCode", "", "toString", "()Ljava/lang/String;", "", "hashes", "[I", "", "array", "[Ljava/lang/Object;", "I", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.a1 */
/* loaded from: classes.dex */
public class C1739a1<K, V> {

    @NotNull
    private Object[] array;

    @NotNull
    private int[] hashes;
    private int size;

    @JvmOverloads
    public C1739a1() {
        this(0, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends V> T getOrDefaultInternal(Object key, T defaultValue) {
        int iIndexOfKey = indexOfKey(key);
        return iIndexOfKey >= 0 ? (T) this.array[(iIndexOfKey << 1) + 1] : defaultValue;
    }

    private final int indexOf(K key, int hash) {
        int i14 = this.size;
        if (i14 == 0) {
            return -1;
        }
        int iM234674a = C74594a.m234674a(this.hashes, i14, hash);
        if (iM234674a < 0 || Intrinsics.m123810e(key, this.array[iM234674a << 1])) {
            return iM234674a;
        }
        int i15 = iM234674a + 1;
        while (i15 < i14 && this.hashes[i15] == hash) {
            if (Intrinsics.m123810e(key, this.array[i15 << 1])) {
                return i15;
            }
            i15++;
        }
        for (int i16 = iM234674a - 1; i16 >= 0 && this.hashes[i16] == hash; i16--) {
            if (Intrinsics.m123810e(key, this.array[i16 << 1])) {
                return i16;
            }
        }
        return ~i15;
    }

    private final int indexOfNull() {
        int i14 = this.size;
        if (i14 == 0) {
            return -1;
        }
        int iM234674a = C74594a.m234674a(this.hashes, i14, 0);
        if (iM234674a < 0 || this.array[iM234674a << 1] == null) {
            return iM234674a;
        }
        int i15 = iM234674a + 1;
        while (i15 < i14 && this.hashes[i15] == 0) {
            if (this.array[i15 << 1] == null) {
                return i15;
            }
            i15++;
        }
        for (int i16 = iM234674a - 1; i16 >= 0 && this.hashes[i16] == 0; i16--) {
            if (this.array[i16 << 1] == null) {
                return i16;
            }
        }
        return ~i15;
    }

    @JvmName
    public final int __restricted$indexOfValue(V value) {
        int i14 = this.size * 2;
        Object[] objArr = this.array;
        if (value == null) {
            for (int i15 = 1; i15 < i14; i15 += 2) {
                if (objArr[i15] == null) {
                    return i15 >> 1;
                }
            }
            return -1;
        }
        for (int i16 = 1; i16 < i14; i16 += 2) {
            if (Intrinsics.m123810e(value, objArr[i16])) {
                return i16 >> 1;
            }
        }
        return -1;
    }

    public void clear() {
        if (this.size > 0) {
            this.hashes = C74594a.f301646a;
            this.array = C74594a.f301648c;
            this.size = 0;
        }
        if (this.size > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(K key) {
        return indexOfKey(key) >= 0;
    }

    public boolean containsValue(V value) {
        return __restricted$indexOfValue(value) >= 0;
    }

    public void ensureCapacity(int minimumCapacity) {
        int i14 = this.size;
        int[] iArr = this.hashes;
        if (iArr.length < minimumCapacity) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, minimumCapacity);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, minimumCapacity * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
        }
        if (this.size != i14) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        try {
            if (other instanceof C1739a1) {
                if (getSize() != ((C1739a1) other).getSize()) {
                    return false;
                }
                C1739a1 c1739a1 = (C1739a1) other;
                int i14 = this.size;
                for (int i15 = 0; i15 < i14; i15++) {
                    K kKeyAt = keyAt(i15);
                    V vValueAt = valueAt(i15);
                    Object obj = c1739a1.get(kKeyAt);
                    if (vValueAt == null) {
                        if (obj != null || !c1739a1.containsKey(kKeyAt)) {
                            return false;
                        }
                    } else if (!Intrinsics.m123810e(vValueAt, obj)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(other instanceof Map) || getSize() != ((Map) other).size()) {
                return false;
            }
            int i16 = this.size;
            for (int i17 = 0; i17 < i16; i17++) {
                K kKeyAt2 = keyAt(i17);
                V vValueAt2 = valueAt(i17);
                Object obj2 = ((Map) other).get(kKeyAt2);
                if (vValueAt2 == null) {
                    if (obj2 != null || !((Map) other).containsKey(kKeyAt2)) {
                        return false;
                    }
                } else if (!Intrinsics.m123810e(vValueAt2, obj2)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public V get(K key) {
        int iIndexOfKey = indexOfKey(key);
        if (iIndexOfKey >= 0) {
            return (V) this.array[(iIndexOfKey << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(Object key, V defaultValue) {
        int iIndexOfKey = indexOfKey(key);
        return iIndexOfKey >= 0 ? (V) this.array[(iIndexOfKey << 1) + 1] : defaultValue;
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.array;
        int i14 = this.size;
        int i15 = 1;
        int i16 = 0;
        int iHashCode = 0;
        while (i16 < i14) {
            Object obj = objArr[i15];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i16];
            i16++;
            i15 += 2;
        }
        return iHashCode;
    }

    public int indexOfKey(K key) {
        return key == null ? indexOfNull() : indexOf(key, key.hashCode());
    }

    public boolean isEmpty() {
        return this.size <= 0;
    }

    public K keyAt(int index) {
        boolean z14 = false;
        if (index >= 0 && index < this.size) {
            z14 = true;
        }
        if (!z14) {
            C74597d.m234685a("Expected index to be within 0..size()-1, but was " + index);
        }
        return (K) this.array[index << 1];
    }

    public V put(K key, V value) {
        int i14 = this.size;
        int iHashCode = key != null ? key.hashCode() : 0;
        int iIndexOf = key != null ? indexOf(key, iHashCode) : indexOfNull();
        if (iIndexOf >= 0) {
            int i15 = (iIndexOf << 1) + 1;
            Object[] objArr = this.array;
            V v14 = (V) objArr[i15];
            objArr[i15] = value;
            return v14;
        }
        int i16 = ~iIndexOf;
        int[] iArr = this.hashes;
        if (i14 >= iArr.length) {
            int i17 = 8;
            if (i14 >= 8) {
                i17 = (i14 >> 1) + i14;
            } else if (i14 < 4) {
                i17 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i17);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i17 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
            if (i14 != this.size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i16 < i14) {
            int[] iArr2 = this.hashes;
            int i18 = i16 + 1;
            ArraysKt___ArraysJvmKt.m123152j(iArr2, iArr2, i18, i16, i14);
            Object[] objArr2 = this.array;
            ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr2, i18 << 1, i16 << 1, this.size << 1);
        }
        int i19 = this.size;
        if (i14 == i19) {
            int[] iArr3 = this.hashes;
            if (i16 < iArr3.length) {
                iArr3[i16] = iHashCode;
                Object[] objArr3 = this.array;
                int i24 = i16 << 1;
                objArr3[i24] = key;
                objArr3[i24 + 1] = value;
                this.size = i19 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public void putAll(@NotNull C1739a1<? extends K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        int i14 = map.size;
        ensureCapacity(this.size + i14);
        if (this.size != 0) {
            for (int i15 = 0; i15 < i14; i15++) {
                put(map.keyAt(i15), map.valueAt(i15));
            }
        } else if (i14 > 0) {
            ArraysKt___ArraysJvmKt.m123152j(map.hashes, this.hashes, 0, 0, i14);
            ArraysKt___ArraysJvmKt.m123154l(map.array, this.array, 0, 0, i14 << 1);
            this.size = i14;
        }
    }

    public V putIfAbsent(K key, V value) {
        V v14 = get(key);
        return v14 == null ? put(key, value) : v14;
    }

    public V remove(K key) {
        int iIndexOfKey = indexOfKey(key);
        if (iIndexOfKey >= 0) {
            return removeAt(iIndexOfKey);
        }
        return null;
    }

    public V removeAt(int index) {
        if (!(index >= 0 && index < this.size)) {
            C74597d.m234685a("Expected index to be within 0..size()-1, but was " + index);
        }
        Object[] objArr = this.array;
        int i14 = index << 1;
        V v14 = (V) objArr[i14 + 1];
        int i15 = this.size;
        if (i15 <= 1) {
            clear();
            return v14;
        }
        int i16 = i15 - 1;
        int[] iArr = this.hashes;
        if (iArr.length <= 8 || i15 >= iArr.length / 3) {
            if (index < i16) {
                int i17 = index + 1;
                ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, index, i17, i15);
                Object[] objArr2 = this.array;
                ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr2, i14, i17 << 1, i15 << 1);
            }
            Object[] objArr3 = this.array;
            int i18 = i16 << 1;
            objArr3[i18] = null;
            objArr3[i18 + 1] = null;
        } else {
            int i19 = i15 > 8 ? i15 + (i15 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i19);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i19 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
            if (i15 != this.size) {
                throw new ConcurrentModificationException();
            }
            if (index > 0) {
                ArraysKt___ArraysJvmKt.m123152j(iArr, this.hashes, 0, 0, index);
                ArraysKt___ArraysJvmKt.m123154l(objArr, this.array, 0, 0, i14);
            }
            if (index < i16) {
                int i24 = index + 1;
                ArraysKt___ArraysJvmKt.m123152j(iArr, this.hashes, index, i24, i15);
                ArraysKt___ArraysJvmKt.m123154l(objArr, this.array, i14, i24 << 1, i15 << 1);
            }
        }
        if (i15 != this.size) {
            throw new ConcurrentModificationException();
        }
        this.size = i16;
        return v14;
    }

    public V replace(K key, V value) {
        int iIndexOfKey = indexOfKey(key);
        if (iIndexOfKey >= 0) {
            return setValueAt(iIndexOfKey, value);
        }
        return null;
    }

    public V setValueAt(int index, V value) {
        boolean z14 = false;
        if (index >= 0 && index < this.size) {
            z14 = true;
        }
        if (!z14) {
            C74597d.m234685a("Expected index to be within 0..size()-1, but was " + index);
        }
        int i14 = (index << 1) + 1;
        Object[] objArr = this.array;
        V v14 = (V) objArr[i14];
        objArr[i14] = value;
        return v14;
    }

    /* renamed from: size, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @NotNull
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb4 = new StringBuilder(this.size * 28);
        sb4.append('{');
        int i14 = this.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (i15 > 0) {
                sb4.append(", ");
            }
            K kKeyAt = keyAt(i15);
            if (kKeyAt != sb4) {
                sb4.append(kKeyAt);
            } else {
                sb4.append("(this Map)");
            }
            sb4.append('=');
            V vValueAt = valueAt(i15);
            if (vValueAt != sb4) {
                sb4.append(vValueAt);
            } else {
                sb4.append("(this Map)");
            }
        }
        sb4.append('}');
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public V valueAt(int index) {
        boolean z14 = false;
        if (index >= 0 && index < this.size) {
            z14 = true;
        }
        if (!z14) {
            C74597d.m234685a("Expected index to be within 0..size()-1, but was " + index);
        }
        return (V) this.array[(index << 1) + 1];
    }

    @JvmOverloads
    public C1739a1(int i14) {
        this.hashes = i14 == 0 ? C74594a.f301646a : new int[i14];
        this.array = i14 == 0 ? C74594a.f301648c : new Object[i14 << 1];
    }

    public boolean remove(K key, V value) {
        int iIndexOfKey = indexOfKey(key);
        if (iIndexOfKey < 0 || !Intrinsics.m123810e(value, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public boolean replace(K key, V oldValue, V newValue) {
        int iIndexOfKey = indexOfKey(key);
        if (iIndexOfKey < 0 || !Intrinsics.m123810e(oldValue, valueAt(iIndexOfKey))) {
            return false;
        }
        setValueAt(iIndexOfKey, newValue);
        return true;
    }

    public /* synthetic */ C1739a1(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14);
    }

    public C1739a1(C1739a1<? extends K, ? extends V> c1739a1) {
        this(0, 1, null);
        if (c1739a1 != null) {
            putAll(c1739a1);
        }
    }
}
