package p033b2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleArrayMap.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0017\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\rJ\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u001e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\"\u0010-\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u0007¨\u0006."}, m122960d2 = {"Lb2/c;", "K", "V", "", "", "capacity", "<init>", "(I)V", Element.JSON_PROPERTY_KEY, "hash", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;I)I", "e", "()I", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "d", "(Ljava/lang/Object;)I", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "g", "(I)Ljava/lang/Object;", "i", PhoneLaunchActivity.TAG, "()Z", "value", "h", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "other", "equals", "hashCode", "", "toString", "()Ljava/lang/String;", "", "[I", "hashes", "", "[Ljava/lang/Object;", "keyValues", "I", "get_size", "set_size", "_size", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: b2.c */
/* loaded from: classes.dex */
public final class C5870c<K, V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public int[] hashes;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Object[] keyValues;

    /* renamed from: c, reason: from kotlin metadata */
    public int _size;

    @JvmOverloads
    public C5870c() {
        this(0, 1, null);
    }

    /* renamed from: a */
    public final boolean m26512a(K key) {
        return m26515d(key) >= 0;
    }

    /* renamed from: b */
    public final V m26513b(K key) {
        int iM26515d = m26515d(key);
        if (iM26515d >= 0) {
            return (V) this.keyValues[(iM26515d << 1) + 1];
        }
        return null;
    }

    /* renamed from: c */
    public final int m26514c(@NotNull Object key, int hash) {
        int i14 = this._size;
        if (i14 == 0) {
            return -1;
        }
        int iM26501a = C5868a.m26501a(this.hashes, i14, hash);
        if (iM26501a < 0 || Intrinsics.m123810e(key, this.keyValues[iM26501a << 1])) {
            return iM26501a;
        }
        int i15 = iM26501a + 1;
        while (i15 < i14 && this.hashes[i15] == hash) {
            if (Intrinsics.m123810e(key, this.keyValues[i15 << 1])) {
                return i15;
            }
            i15++;
        }
        for (int i16 = iM26501a - 1; i16 >= 0 && this.hashes[i16] == hash; i16--) {
            if (Intrinsics.m123810e(key, this.keyValues[i16 << 1])) {
                return i16;
            }
        }
        return ~i15;
    }

    /* renamed from: d */
    public final int m26515d(Object key) {
        return key == null ? m26516e() : m26514c(key, key.hashCode());
    }

    /* renamed from: e */
    public final int m26516e() {
        int i14 = this._size;
        if (i14 == 0) {
            return -1;
        }
        int iM26501a = C5868a.m26501a(this.hashes, i14, 0);
        if (iM26501a < 0 || this.keyValues[iM26501a << 1] == null) {
            return iM26501a;
        }
        int i15 = iM26501a + 1;
        while (i15 < i14 && this.hashes[i15] == 0) {
            if (this.keyValues[i15 << 1] == null) {
                return i15;
            }
            i15++;
        }
        for (int i16 = iM26501a - 1; i16 >= 0 && this.hashes[i16] == 0; i16--) {
            if (this.keyValues[i16 << 1] == null) {
                return i16;
            }
        }
        return ~i15;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        try {
            if (other instanceof C5870c) {
                C5870c c5870c = (C5870c) other;
                int i14 = this._size;
                if (i14 != c5870c._size) {
                    return false;
                }
                for (int i15 = 0; i15 < i14; i15++) {
                    K kM26518g = m26518g(i15);
                    V vM26520i = m26520i(i15);
                    Object objM26513b = c5870c.m26513b(kM26518g);
                    if (vM26520i == null) {
                        if (objM26513b != null || !c5870c.m26512a(kM26518g)) {
                            return false;
                        }
                    } else if (!Intrinsics.m123810e(vM26520i, objM26513b)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(other instanceof Map) || this._size != ((Map) other).size()) {
                return false;
            }
            int i16 = this._size;
            for (int i17 = 0; i17 < i16; i17++) {
                K kM26518g2 = m26518g(i17);
                V vM26520i2 = m26520i(i17);
                Object obj = ((Map) other).get(kM26518g2);
                if (vM26520i2 == null) {
                    if (obj != null || !((Map) other).containsKey(kM26518g2)) {
                        return false;
                    }
                } else if (!Intrinsics.m123810e(vM26520i2, obj)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m26517f() {
        return this._size <= 0;
    }

    /* renamed from: g */
    public final K m26518g(int index) {
        return (K) this.keyValues[index << 1];
    }

    /* renamed from: h */
    public final V m26519h(K key, V value) {
        int iHashCode;
        int iM26514c;
        int i14 = this._size;
        if (key == null) {
            iM26514c = m26516e();
            iHashCode = 0;
        } else {
            iHashCode = key.hashCode();
            iM26514c = m26514c(key, iHashCode);
        }
        if (iM26514c >= 0) {
            int i15 = (iM26514c << 1) + 1;
            Object[] objArr = this.keyValues;
            V v14 = (V) objArr[i15];
            objArr[i15] = value;
            return v14;
        }
        int i16 = ~iM26514c;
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
            Object[] objArrCopyOf = Arrays.copyOf(this.keyValues, i17 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.keyValues = objArrCopyOf;
            if (i14 != this._size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i16 < i14) {
            int[] iArr2 = this.hashes;
            int i18 = i16 + 1;
            ArraysKt___ArraysJvmKt.m123152j(iArr2, iArr2, i18, i16, i14);
            Object[] objArr2 = this.keyValues;
            ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr2, i18 << 1, i16 << 1, this._size << 1);
        }
        int i19 = this._size;
        if (i14 == i19) {
            int[] iArr3 = this.hashes;
            if (i16 < iArr3.length) {
                iArr3[i16] = iHashCode;
                Object[] objArr3 = this.keyValues;
                int i24 = i16 << 1;
                objArr3[i24] = key;
                objArr3[i24 + 1] = value;
                this._size = i19 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.keyValues;
        int i14 = this._size;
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

    /* renamed from: i */
    public final V m26520i(int index) {
        return (V) this.keyValues[(index << 1) + 1];
    }

    @NotNull
    public String toString() {
        if (m26517f()) {
            return "{}";
        }
        StringBuilder sb4 = new StringBuilder(this._size * 28);
        sb4.append('{');
        int i14 = this._size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (i15 > 0) {
                sb4.append(", ");
            }
            K kM26518g = m26518g(i15);
            if (kM26518g != this) {
                sb4.append(kM26518g);
            } else {
                sb4.append("(this Map)");
            }
            sb4.append('=');
            V vM26520i = m26520i(i15);
            if (vM26520i != this) {
                sb4.append(vM26520i);
            } else {
                sb4.append("(this Map)");
            }
        }
        sb4.append('}');
        return sb4.toString();
    }

    @JvmOverloads
    public C5870c(int i14) {
        if (i14 == 0) {
            this.hashes = C5868a.f30972a;
            this.keyValues = C5868a.f30973b;
        } else {
            this.hashes = new int[i14];
            this.keyValues = new Object[i14 << 1];
        }
        this._size = 0;
    }

    public /* synthetic */ C5870c(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14);
    }
}
