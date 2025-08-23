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
import p626u.C74597d;

/* compiled from: LongSparseArray.jvm.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b \u0010'R\u0016\u0010+\u001a\u00020)8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u001e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0,8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0016\u00101\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0018\u00100¨\u00062"}, m122960d2 = {"Landroidx/collection/y;", "E", "", "", "initialCapacity", "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/collection/y;", "", Element.JSON_PROPERTY_KEY, "e", "(J)Ljava/lang/Object;", "", "j", "(J)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "k", "value", "i", "(JLjava/lang/Object;)V", "l", "()I", "", "g", "()Z", "h", "(I)J", "m", "(I)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "(J)I", "d", "(J)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "", "toString", "()Ljava/lang/String;", "Z", "garbage", "", "[J", C20312i.a.f69511n, "", "", "[Ljava/lang/Object;", "values", "I", "size", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.y */
/* loaded from: classes.dex */
public class C1789y<E> implements Cloneable {

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public /* synthetic */ boolean garbage;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public /* synthetic */ long[] keys;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    public /* synthetic */ Object[] values;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    public /* synthetic */ int size;

    @JvmOverloads
    public C1789y() {
        this(0, 1, null);
    }

    /* renamed from: a */
    public void m6281a() {
        int i14 = this.size;
        Object[] objArr = this.values;
        for (int i15 = 0; i15 < i14; i15++) {
            objArr[i15] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C1789y<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.m123813h(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C1789y<E> c1789y = (C1789y) objClone;
        c1789y.keys = (long[]) this.keys.clone();
        c1789y.values = (Object[]) this.values.clone();
        return c1789y;
    }

    /* renamed from: d */
    public boolean m6283d(long key) {
        return m6285f(key) >= 0;
    }

    /* renamed from: e */
    public E m6284e(long key) {
        int iM234675b = C74594a.m234675b(this.keys, this.size, key);
        if (iM234675b < 0 || this.values[iM234675b] == C1791z.f8635a) {
            return null;
        }
        return (E) this.values[iM234675b];
    }

    /* renamed from: f */
    public int m6285f(long key) {
        if (this.garbage) {
            int i14 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                Object obj = objArr[i16];
                if (obj != C1791z.f8635a) {
                    if (i16 != i15) {
                        jArr[i15] = jArr[i16];
                        objArr[i15] = obj;
                        objArr[i16] = null;
                    }
                    i15++;
                }
            }
            this.garbage = false;
            this.size = i15;
        }
        return C74594a.m234675b(this.keys, this.size, key);
    }

    /* renamed from: g */
    public boolean m6286g() {
        return m6291l() == 0;
    }

    /* renamed from: h */
    public long m6287h(int index) {
        if (!(index >= 0 && index < this.size)) {
            C74597d.m234685a("Expected index to be within 0..size()-1, but was " + index);
        }
        if (this.garbage) {
            int i14 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                Object obj = objArr[i16];
                if (obj != C1791z.f8635a) {
                    if (i16 != i15) {
                        jArr[i15] = jArr[i16];
                        objArr[i15] = obj;
                        objArr[i16] = null;
                    }
                    i15++;
                }
            }
            this.garbage = false;
            this.size = i15;
        }
        return this.keys[index];
    }

    /* renamed from: i */
    public void m6288i(long key, E value) {
        int iM234675b = C74594a.m234675b(this.keys, this.size, key);
        if (iM234675b >= 0) {
            this.values[iM234675b] = value;
            return;
        }
        int i14 = ~iM234675b;
        if (i14 < this.size && this.values[i14] == C1791z.f8635a) {
            this.keys[i14] = key;
            this.values[i14] = value;
            return;
        }
        if (this.garbage) {
            int i15 = this.size;
            long[] jArr = this.keys;
            if (i15 >= jArr.length) {
                Object[] objArr = this.values;
                int i16 = 0;
                for (int i17 = 0; i17 < i15; i17++) {
                    Object obj = objArr[i17];
                    if (obj != C1791z.f8635a) {
                        if (i17 != i16) {
                            jArr[i16] = jArr[i17];
                            objArr[i16] = obj;
                            objArr[i17] = null;
                        }
                        i16++;
                    }
                }
                this.garbage = false;
                this.size = i16;
                i14 = ~C74594a.m234675b(this.keys, i16, key);
            }
        }
        int i18 = this.size;
        if (i18 >= this.keys.length) {
            int iM234679f = C74594a.m234679f(i18 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.keys, iM234679f);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM234679f);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i19 = this.size;
        if (i19 - i14 != 0) {
            long[] jArr2 = this.keys;
            int i24 = i14 + 1;
            ArraysKt___ArraysJvmKt.m123153k(jArr2, jArr2, i24, i14, i19);
            Object[] objArr2 = this.values;
            ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr2, i24, i14, this.size);
        }
        this.keys[i14] = key;
        this.values[i14] = value;
        this.size++;
    }

    /* renamed from: j */
    public void m6289j(long key) {
        int iM234675b = C74594a.m234675b(this.keys, this.size, key);
        if (iM234675b < 0 || this.values[iM234675b] == C1791z.f8635a) {
            return;
        }
        this.values[iM234675b] = C1791z.f8635a;
        this.garbage = true;
    }

    /* renamed from: k */
    public void m6290k(int index) {
        if (this.values[index] != C1791z.f8635a) {
            this.values[index] = C1791z.f8635a;
            this.garbage = true;
        }
    }

    /* renamed from: l */
    public int m6291l() {
        if (this.garbage) {
            int i14 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                Object obj = objArr[i16];
                if (obj != C1791z.f8635a) {
                    if (i16 != i15) {
                        jArr[i15] = jArr[i16];
                        objArr[i15] = obj;
                        objArr[i16] = null;
                    }
                    i15++;
                }
            }
            this.garbage = false;
            this.size = i15;
        }
        return this.size;
    }

    /* renamed from: m */
    public E m6292m(int index) {
        if (!(index >= 0 && index < this.size)) {
            C74597d.m234685a("Expected index to be within 0..size()-1, but was " + index);
        }
        if (this.garbage) {
            int i14 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                Object obj = objArr[i16];
                if (obj != C1791z.f8635a) {
                    if (i16 != i15) {
                        jArr[i15] = jArr[i16];
                        objArr[i15] = obj;
                        objArr[i16] = null;
                    }
                    i15++;
                }
            }
            this.garbage = false;
            this.size = i15;
        }
        return (E) this.values[index];
    }

    @NotNull
    public String toString() {
        if (m6291l() <= 0) {
            return "{}";
        }
        StringBuilder sb4 = new StringBuilder(this.size * 28);
        sb4.append('{');
        int i14 = this.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (i15 > 0) {
                sb4.append(", ");
            }
            sb4.append(m6287h(i15));
            sb4.append('=');
            E eM6292m = m6292m(i15);
            if (eM6292m != sb4) {
                sb4.append(eM6292m);
            } else {
                sb4.append("(this Map)");
            }
        }
        sb4.append('}');
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @JvmOverloads
    public C1789y(int i14) {
        if (i14 == 0) {
            this.keys = C74594a.f301647b;
            this.values = C74594a.f301648c;
        } else {
            int iM234679f = C74594a.m234679f(i14);
            this.keys = new long[iM234679f];
            this.values = new Object[iM234679f];
        }
    }

    public /* synthetic */ C1789y(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 10 : i14);
    }
}
