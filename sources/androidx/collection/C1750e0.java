package androidx.collection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p626u.C74597d;

/* compiled from: IntObjectMap.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u001a\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010\u0006R\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Landroidx/collection/e0;", "V", "Landroidx/collection/o;", "", "initialCapacity", "<init>", "(I)V", Element.JSON_PROPERTY_KEY, "value", "", "t", "(ILjava/lang/Object;)V", "p", "(ILjava/lang/Object;)Ljava/lang/Object;", "q", "(I)Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "r", "i", "()V", "o", "capacity", "n", "m", "k", "(I)I", "hash1", "l", "h", "j", "newCapacity", "s", PhoneLaunchActivity.TAG, "I", "growthLimit", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.e0 */
/* loaded from: classes.dex */
public final class C1750e0<V> extends AbstractC1769o<V> {

    /* renamed from: f, reason: from kotlin metadata */
    public int growthLimit;

    public /* synthetic */ C1750e0(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 6 : i14);
    }

    /* renamed from: h */
    public final void m6038h() {
        if (this._capacity <= 8 || Long.compareUnsigned(ULong.m123039b(ULong.m123039b(this._size) * 32), ULong.m123039b(ULong.m123039b(this._capacity) * 25)) > 0) {
            m6049s(C1788x0.m6278e(this._capacity));
        } else {
            m6040j();
        }
    }

    /* renamed from: i */
    public final void m6039i() {
        this._size = 0;
        long[] jArr = this.metadata;
        if (jArr != C1788x0.f8623a) {
            ArraysKt___ArraysJvmKt.m123167y(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.metadata;
            int i14 = this._capacity;
            int i15 = i14 >> 3;
            long j14 = 255 << ((i14 & 7) << 3);
            jArr2[i15] = (jArr2[i15] & (~j14)) | j14;
        }
        ArraysKt___ArraysJvmKt.m123164v(this.values, null, 0, this._capacity);
        m6043m();
    }

    /* renamed from: j */
    public final void m6040j() {
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        int[] iArr = this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        Object[] objArr = this.values;
        C1788x0.m6274a(jArr, i14);
        int i15 = 0;
        int iM6275b = -1;
        while (i15 != i14) {
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j14 = (jArr[i16] >> i17) & 255;
            if (j14 == 128) {
                iM6275b = i15;
                i15++;
            } else {
                if (j14 == 254) {
                    int iHashCode = Integer.hashCode(iArr[i15]) * (-862048943);
                    int i18 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                    int iM6042l = m6042l(i18);
                    int i19 = i18 & i14;
                    if (((iM6042l - i19) & i14) / 8 == ((i15 - i19) & i14) / 8) {
                        jArr[i16] = ((r10 & 127) << i17) | ((~(255 << i17)) & jArr[i16]);
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i24 = iM6042l >> 3;
                        long j15 = jArr[i24];
                        int i25 = (iM6042l & 7) << 3;
                        if (((j15 >> i25) & 255) == 128) {
                            jArr[i24] = (j15 & (~(255 << i25))) | ((r10 & 127) << i25);
                            jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                            iArr[iM6042l] = iArr[i15];
                            iArr[i15] = 0;
                            objArr[iM6042l] = objArr[i15];
                            objArr[i15] = null;
                            iM6275b = i15;
                        } else {
                            jArr[i24] = ((r10 & 127) << i25) | (j15 & (~(255 << i25)));
                            if (iM6275b == -1) {
                                iM6275b = C1788x0.m6275b(jArr, i15 + 1, i14);
                            }
                            iArr[iM6275b] = iArr[iM6042l];
                            iArr[iM6042l] = iArr[i15];
                            iArr[i15] = iArr[iM6275b];
                            objArr[iM6275b] = objArr[iM6042l];
                            objArr[iM6042l] = objArr[i15];
                            objArr[i15] = objArr[iM6275b];
                            i15--;
                        }
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i15++;
            }
        }
        m6043m();
    }

    /* renamed from: k */
    public final int m6041k(int key) {
        int iHashCode = Integer.hashCode(key) * (-862048943);
        int i14 = iHashCode ^ (iHashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this._capacity;
        int i18 = i15 & i17;
        int i19 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i24 = i18 >> 3;
            int i25 = (i18 & 7) << 3;
            int i26 = 1;
            long j14 = ((jArr[i24 + 1] << (64 - i25)) & ((-i25) >> 63)) | (jArr[i24] >>> i25);
            long j15 = i16;
            int i27 = i19;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            long j17 = (~j16) & (j16 - 72340172838076673L) & (-9187201950435737472L);
            while (j17 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j17) >> 3) + i18) & i17;
                int i28 = i26;
                if (this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[iNumberOfTrailingZeros] == key) {
                    return iNumberOfTrailingZeros;
                }
                j17 &= j17 - 1;
                i26 = i28;
            }
            int i29 = i26;
            if ((((~j14) << 6) & j14 & (-9187201950435737472L)) != 0) {
                int iM6042l = m6042l(i15);
                if (this.growthLimit == 0 && ((this.metadata[iM6042l >> 3] >> ((iM6042l & 7) << 3)) & 255) != 254) {
                    m6038h();
                    iM6042l = m6042l(i15);
                }
                this._size++;
                int i34 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i35 = iM6042l >> 3;
                long j18 = jArr2[i35];
                int i36 = (iM6042l & 7) << 3;
                this.growthLimit = i34 - (((j18 >> i36) & 255) == 128 ? i29 : 0);
                int i37 = this._capacity;
                long j19 = ((~(255 << i36)) & j18) | (j15 << i36);
                jArr2[i35] = j19;
                jArr2[(((iM6042l - 7) & i37) + (i37 & 7)) >> 3] = j19;
                return iM6042l;
            }
            i19 = i27 + 8;
            i18 = (i18 + i19) & i17;
        }
    }

    /* renamed from: l */
    public final int m6042l(int hash1) {
        int i14 = this._capacity;
        int i15 = hash1 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j14 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j15 = j14 & ((~j14) << 7) & (-9187201950435737472L);
            if (j15 != 0) {
                return (i15 + (Long.numberOfTrailingZeros(j15) >> 3)) & i14;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
        }
    }

    /* renamed from: m */
    public final void m6043m() {
        this.growthLimit = C1788x0.m6276c(get_capacity()) - this._size;
    }

    /* renamed from: n */
    public final void m6044n(int capacity) {
        long[] jArr;
        if (capacity == 0) {
            jArr = C1788x0.f8623a;
        } else {
            long[] jArr2 = new long[((capacity + 15) & (-8)) >> 3];
            ArraysKt___ArraysJvmKt.m123167y(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.metadata = jArr;
        int i14 = capacity >> 3;
        long j14 = 255 << ((capacity & 7) << 3);
        jArr[i14] = (jArr[i14] & (~j14)) | j14;
        m6043m();
    }

    /* renamed from: o */
    public final void m6045o(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, C1788x0.m6279f(initialCapacity)) : 0;
        this._capacity = iMax;
        m6044n(iMax);
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String = new int[iMax];
        this.values = new Object[iMax];
    }

    /* renamed from: p */
    public final V m6046p(int key, V value) {
        int iM6041k = m6041k(key);
        Object[] objArr = this.values;
        V v14 = (V) objArr[iM6041k];
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[iM6041k] = key;
        objArr[iM6041k] = value;
        return v14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0062, code lost:
    
        r10 = -1;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V m6047q(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13._capacity
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.metadata
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r4 = r4[r5]
            int r9 = 64 - r6
            long r4 = r4 << r9
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3e:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L59
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String
            r11 = r11[r10]
            if (r11 != r14) goto L53
            goto L63
        L53:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3e
        L59:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6c
            r10 = -1
        L63:
            if (r10 < 0) goto L6a
            java.lang.Object r13 = r13.m6048r(r10)
            return r13
        L6a:
            r13 = 0
            return r13
        L6c:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.C1750e0.m6047q(int):java.lang.Object");
    }

    @PublishedApi
    /* renamed from: r */
    public final V m6048r(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        int i15 = index >> 3;
        int i16 = (index & 7) << 3;
        long j14 = (jArr[i15] & (~(255 << i16))) | (254 << i16);
        jArr[i15] = j14;
        jArr[(((index - 7) & i14) + (i14 & 7)) >> 3] = j14;
        Object[] objArr = this.values;
        V v14 = (V) objArr[index];
        objArr[index] = null;
        return v14;
    }

    /* renamed from: s */
    public final void m6049s(int newCapacity) {
        long[] jArr;
        C1750e0<V> c1750e0 = this;
        long[] jArr2 = c1750e0.metadata;
        int[] iArr = c1750e0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        Object[] objArr = c1750e0.values;
        int i14 = c1750e0._capacity;
        m6045o(newCapacity);
        long[] jArr3 = c1750e0.metadata;
        int[] iArr2 = c1750e0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        Object[] objArr2 = c1750e0.values;
        int i15 = c1750e0._capacity;
        int i16 = 0;
        while (i16 < i14) {
            if (((jArr2[i16 >> 3] >> ((i16 & 7) << 3)) & 255) < 128) {
                int i17 = iArr[i16];
                int iHashCode = Integer.hashCode(i17) * (-862048943);
                int i18 = iHashCode ^ (iHashCode << 16);
                int iM6042l = c1750e0.m6042l(i18 >>> 7);
                long j14 = i18 & 127;
                int i19 = iM6042l >> 3;
                int i24 = (iM6042l & 7) << 3;
                jArr = jArr2;
                long j15 = (jArr3[i19] & (~(255 << i24))) | (j14 << i24);
                jArr3[i19] = j15;
                jArr3[(((iM6042l - 7) & i15) + (i15 & 7)) >> 3] = j15;
                iArr2[iM6042l] = i17;
                objArr2[iM6042l] = objArr[i16];
            } else {
                jArr = jArr2;
            }
            i16++;
            c1750e0 = this;
            jArr2 = jArr;
        }
    }

    /* renamed from: t */
    public final void m6050t(int key, V value) {
        int iM6041k = m6041k(key);
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[iM6041k] = key;
        this.values[iM6041k] = value;
    }

    public C1750e0(int i14) {
        super(null);
        if (!(i14 >= 0)) {
            C74597d.m234685a("Capacity must be a positive value.");
        }
        m6045o(C1788x0.m6280g(i14));
    }
}
