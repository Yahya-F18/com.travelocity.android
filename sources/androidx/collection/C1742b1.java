package androidx.collection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p626u.C74594a;

/* compiled from: SparseArrayCompat.jvm.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J!\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010\u0013J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0016\u0010-\u001a\u00020+8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u001e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0.8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b!\u00100R\u0016\u00103\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\n\u00102¨\u00064"}, m122960d2 = {"Landroidx/collection/b1;", "E", "", "", "initialCapacity", "<init>", "(I)V", "d", "()Landroidx/collection/b1;", Element.JSON_PROPERTY_KEY, "g", "(I)Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "m", "value", "n", "(ILjava/lang/Object;)Ljava/lang/Object;", "l", "(ILjava/lang/Object;)V", "o", "()I", "", "j", "()Z", "k", "(I)I", "p", "h", "i", "(Ljava/lang/Object;)I", "e", "(I)Z", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "toString", "()Ljava/lang/String;", "Z", "garbage", "", "[I", C20312i.a.f69511n, "", "", "[Ljava/lang/Object;", "values", "I", "size", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.b1 */
/* loaded from: classes.dex */
public class C1742b1<E> implements Cloneable {

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public /* synthetic */ boolean garbage;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public /* synthetic */ int[] keys;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    public /* synthetic */ Object[] values;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    public /* synthetic */ int size;

    @JvmOverloads
    public C1742b1() {
        this(0, 1, null);
    }

    /* renamed from: a */
    public void m5989a(int key, E value) {
        int i14 = this.size;
        if (i14 != 0 && key <= this.keys[i14 - 1]) {
            m5999l(key, value);
            return;
        }
        if (this.garbage && i14 >= this.keys.length) {
            C1745c1.m6018d(this);
        }
        int i15 = this.size;
        if (i15 >= this.keys.length) {
            int iM234678e = C74594a.m234678e(i15 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iM234678e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM234678e);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i15] = key;
        this.values[i15] = value;
        this.size = i15 + 1;
    }

    /* renamed from: c */
    public void m5990c() {
        int i14 = this.size;
        Object[] objArr = this.values;
        for (int i15 = 0; i15 < i14; i15++) {
            objArr[i15] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C1742b1<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.m123813h(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C1742b1<E> c1742b1 = (C1742b1) objClone;
        c1742b1.keys = (int[]) this.keys.clone();
        c1742b1.values = (Object[]) this.values.clone();
        return c1742b1;
    }

    /* renamed from: e */
    public boolean m5992e(int key) {
        return m5995h(key) >= 0;
    }

    /* renamed from: f */
    public boolean m5993f(E value) {
        if (this.garbage) {
            C1745c1.m6018d(this);
        }
        int i14 = this.size;
        int i15 = 0;
        while (true) {
            if (i15 >= i14) {
                i15 = -1;
                break;
            }
            if (this.values[i15] == value) {
                break;
            }
            i15++;
        }
        return i15 >= 0;
    }

    /* renamed from: g */
    public E m5994g(int key) {
        return (E) C1745c1.m6017c(this, key);
    }

    /* renamed from: h */
    public int m5995h(int key) {
        if (this.garbage) {
            C1745c1.m6018d(this);
        }
        return C74594a.m234674a(this.keys, this.size, key);
    }

    /* renamed from: i */
    public int m5996i(E value) {
        if (this.garbage) {
            C1745c1.m6018d(this);
        }
        int i14 = this.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.values[i15] == value) {
                return i15;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public boolean m5997j() {
        return m6002o() == 0;
    }

    /* renamed from: k */
    public int m5998k(int index) {
        if (this.garbage) {
            C1745c1.m6018d(this);
        }
        return this.keys[index];
    }

    /* renamed from: l */
    public void m5999l(int key, E value) {
        int iM234674a = C74594a.m234674a(this.keys, this.size, key);
        if (iM234674a >= 0) {
            this.values[iM234674a] = value;
            return;
        }
        int i14 = ~iM234674a;
        if (i14 < this.size && this.values[i14] == C1745c1.f8514a) {
            this.keys[i14] = key;
            this.values[i14] = value;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            C1745c1.m6018d(this);
            i14 = ~C74594a.m234674a(this.keys, this.size, key);
        }
        int i15 = this.size;
        if (i15 >= this.keys.length) {
            int iM234678e = C74594a.m234678e(i15 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iM234678e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM234678e);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i16 = this.size;
        if (i16 - i14 != 0) {
            int[] iArr = this.keys;
            int i17 = i14 + 1;
            ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, i17, i14, i16);
            Object[] objArr = this.values;
            ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, i17, i14, this.size);
        }
        this.keys[i14] = key;
        this.values[i14] = value;
        this.size++;
    }

    /* renamed from: m */
    public void m6000m(int index) {
        if (this.values[index] != C1745c1.f8514a) {
            this.values[index] = C1745c1.f8514a;
            this.garbage = true;
        }
    }

    /* renamed from: n */
    public E m6001n(int key, E value) {
        int iM5995h = m5995h(key);
        if (iM5995h < 0) {
            return null;
        }
        Object[] objArr = this.values;
        E e14 = (E) objArr[iM5995h];
        objArr[iM5995h] = value;
        return e14;
    }

    /* renamed from: o */
    public int m6002o() {
        if (this.garbage) {
            C1745c1.m6018d(this);
        }
        return this.size;
    }

    /* renamed from: p */
    public E m6003p(int index) {
        if (this.garbage) {
            C1745c1.m6018d(this);
        }
        return (E) this.values[index];
    }

    @NotNull
    public String toString() {
        if (m6002o() <= 0) {
            return "{}";
        }
        StringBuilder sb4 = new StringBuilder(this.size * 28);
        sb4.append('{');
        int i14 = this.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (i15 > 0) {
                sb4.append(", ");
            }
            sb4.append(m5998k(i15));
            sb4.append('=');
            E eM6003p = m6003p(i15);
            if (eM6003p != this) {
                sb4.append(eM6003p);
            } else {
                sb4.append("(this Map)");
            }
        }
        sb4.append('}');
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    @JvmOverloads
    public C1742b1(int i14) {
        if (i14 == 0) {
            this.keys = C74594a.f301646a;
            this.values = C74594a.f301648c;
        } else {
            int iM234678e = C74594a.m234678e(i14);
            this.keys = new int[iM234678e];
            this.values = new Object[iM234678e];
        }
    }

    public /* synthetic */ C1742b1(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 10 : i14);
    }
}
