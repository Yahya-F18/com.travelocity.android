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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p626u.C74597d;

/* compiled from: ScatterMap.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001c\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0007J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\rJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Landroidx/collection/n0;", "K", "V", "Landroidx/collection/w0;", "", "initialCapacity", "<init>", "(I)V", "", "o", "capacity", "n", "m", "()V", "hash1", "k", "(I)I", "h", "j", "newCapacity", "r", Element.JSON_PROPERTY_KEY, "value", "s", "(Ljava/lang/Object;Ljava/lang/Object;)V", "p", "(Ljava/lang/Object;)Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "q", "(I)Ljava/lang/Object;", "i", "l", "(Ljava/lang/Object;)I", PhoneLaunchActivity.TAG, "I", "growthLimit", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.n0 */
/* loaded from: classes.dex */
public final class C1768n0<K, V> extends AbstractC1786w0<K, V> {

    /* renamed from: f, reason: from kotlin metadata */
    public int growthLimit;

    public C1768n0() {
        this(0, 1, null);
    }

    /* renamed from: h */
    public final void m6166h() {
        if (this._capacity <= 8 || Long.compareUnsigned(ULong.m123039b(ULong.m123039b(this._size) * 32), ULong.m123039b(ULong.m123039b(this._capacity) * 25)) > 0) {
            m6176r(C1788x0.m6278e(this._capacity));
        } else {
            m6168j();
        }
    }

    /* renamed from: i */
    public final void m6167i() {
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
        ArraysKt___ArraysJvmKt.m123164v(this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String, null, 0, this._capacity);
        m6171m();
    }

    /* renamed from: j */
    public final void m6168j() {
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        Object[] objArr = this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        Object[] objArr2 = this.values;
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
                    Object obj = objArr[i15];
                    int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                    int i18 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                    int iM6169k = m6169k(i18);
                    int i19 = i18 & i14;
                    if (((iM6169k - i19) & i14) / 8 == ((i15 - i19) & i14) / 8) {
                        jArr[i16] = ((r10 & 127) << i17) | ((~(255 << i17)) & jArr[i16]);
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = jArr[0];
                    } else {
                        int i24 = iM6169k >> 3;
                        long j15 = jArr[i24];
                        int i25 = (iM6169k & 7) << 3;
                        if (((j15 >> i25) & 255) == 128) {
                            jArr[i24] = (j15 & (~(255 << i25))) | ((r10 & 127) << i25);
                            jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                            objArr[iM6169k] = objArr[i15];
                            objArr[i15] = null;
                            objArr2[iM6169k] = objArr2[i15];
                            objArr2[i15] = null;
                            iM6275b = i15;
                        } else {
                            jArr[i24] = ((r10 & 127) << i25) | (j15 & (~(255 << i25)));
                            if (iM6275b == -1) {
                                iM6275b = C1788x0.m6275b(jArr, i15 + 1, i14);
                            }
                            objArr[iM6275b] = objArr[iM6169k];
                            objArr[iM6169k] = objArr[i15];
                            objArr[i15] = objArr[iM6275b];
                            objArr2[iM6275b] = objArr2[iM6169k];
                            objArr2[iM6169k] = objArr2[i15];
                            objArr2[i15] = objArr2[iM6275b];
                            i15--;
                        }
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = jArr[0];
                    }
                }
                i15++;
            }
        }
        m6171m();
    }

    /* renamed from: k */
    public final int m6169k(int hash1) {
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

    @PublishedApi
    /* renamed from: l */
    public final int m6170l(K key) {
        int iHashCode = (key != null ? key.hashCode() : 0) * (-862048943);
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
            long j14 = ((jArr[i24 + 1] << (64 - i25)) & ((-i25) >> 63)) | (jArr[i24] >>> i25);
            long j15 = i16;
            int i26 = i16;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            for (long j17 = (~j16) & (j16 - 72340172838076673L) & (-9187201950435737472L); j17 != 0; j17 &= j17 - 1) {
                int iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j17) >> 3)) & i17;
                if (Intrinsics.m123810e(this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[iNumberOfTrailingZeros], key)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j14) << 6) & j14 & (-9187201950435737472L)) != 0) {
                int iM6169k = m6169k(i15);
                if (this.growthLimit == 0 && ((this.metadata[iM6169k >> 3] >> ((iM6169k & 7) << 3)) & 255) != 254) {
                    m6166h();
                    iM6169k = m6169k(i15);
                }
                this._size++;
                int i27 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i28 = iM6169k >> 3;
                long j18 = jArr2[i28];
                int i29 = (iM6169k & 7) << 3;
                this.growthLimit = i27 - (((j18 >> i29) & 255) == 128 ? 1 : 0);
                int i34 = this._capacity;
                long j19 = ((~(255 << i29)) & j18) | (j15 << i29);
                jArr2[i28] = j19;
                jArr2[(((iM6169k - 7) & i34) + (i34 & 7)) >> 3] = j19;
                return ~iM6169k;
            }
            i19 += 8;
            i18 = (i18 + i19) & i17;
            i16 = i26;
        }
    }

    /* renamed from: m */
    public final void m6171m() {
        this.growthLimit = C1788x0.m6276c(get_capacity()) - this._size;
    }

    /* renamed from: n */
    public final void m6172n(int capacity) {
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
        m6171m();
    }

    /* renamed from: o */
    public final void m6173o(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, C1788x0.m6279f(initialCapacity)) : 0;
        this._capacity = iMax;
        m6172n(iMax);
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String = new Object[iMax];
        this.values = new Object[iMax];
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        r10 = -1;
     */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V m6174p(K r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13._capacity
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.metadata
            int r5 = r1 >> 3
            r6 = r1 & 7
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
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L42:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L61
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String
            r11 = r11[r10]
            boolean r11 = kotlin.jvm.internal.Intrinsics.m123810e(r11, r14)
            if (r11 == 0) goto L5b
            goto L6b
        L5b:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L42
        L61:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L74
            r10 = -1
        L6b:
            if (r10 < 0) goto L72
            java.lang.Object r13 = r13.m6175q(r10)
            return r13
        L72:
            r13 = 0
            return r13
        L74:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.C1768n0.m6174p(java.lang.Object):java.lang.Object");
    }

    @PublishedApi
    /* renamed from: q */
    public final V m6175q(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        int i15 = index >> 3;
        int i16 = (index & 7) << 3;
        long j14 = (jArr[i15] & (~(255 << i16))) | (254 << i16);
        jArr[i15] = j14;
        jArr[(((index - 7) & i14) + (i14 & 7)) >> 3] = j14;
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[index] = null;
        Object[] objArr = this.values;
        V v14 = (V) objArr[index];
        objArr[index] = null;
        return v14;
    }

    /* renamed from: r */
    public final void m6176r(int newCapacity) {
        int i14;
        long[] jArr = this.metadata;
        Object[] objArr = this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        Object[] objArr2 = this.values;
        int i15 = this._capacity;
        m6173o(newCapacity);
        long[] jArr2 = this.metadata;
        Object[] objArr3 = this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        Object[] objArr4 = this.values;
        int i16 = this._capacity;
        int i17 = 0;
        while (i17 < i15) {
            if (((jArr[i17 >> 3] >> ((i17 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i17];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i18 = iHashCode ^ (iHashCode << 16);
                int iM6169k = m6169k(i18 >>> 7);
                i14 = i17;
                long j14 = i18 & 127;
                int i19 = iM6169k >> 3;
                int i24 = (iM6169k & 7) << 3;
                long j15 = (j14 << i24) | (jArr2[i19] & (~(255 << i24)));
                jArr2[i19] = j15;
                jArr2[(((iM6169k - 7) & i16) + (i16 & 7)) >> 3] = j15;
                objArr3[iM6169k] = obj;
                objArr4[iM6169k] = objArr2[i14];
            } else {
                i14 = i17;
            }
            i17 = i14 + 1;
        }
    }

    /* renamed from: s */
    public final void m6177s(K key, V value) {
        int iM6170l = m6170l(key);
        if (iM6170l < 0) {
            iM6170l = ~iM6170l;
        }
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[iM6170l] = key;
        this.values[iM6170l] = value;
    }

    public /* synthetic */ C1768n0(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 6 : i14);
    }

    public C1768n0(int i14) {
        super(null);
        if (!(i14 >= 0)) {
            C74597d.m234685a("Capacity must be a positive value.");
        }
        m6173o(C1788x0.m6280g(i14));
    }
}
