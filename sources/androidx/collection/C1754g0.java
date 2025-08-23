package androidx.collection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p626u.C74597d;

/* compiled from: LongIntMap.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u0005R\u0016\u0010\u001b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Landroidx/collection/g0;", "Landroidx/collection/s;", "", "initialCapacity", "<init>", "(I)V", "", Element.JSON_PROPERTY_KEY, "value", "", "n", "(JI)V", "l", "capacity", "k", "j", "()V", "i", "(J)I", "hash1", "h", "(I)I", PhoneLaunchActivity.TAG, "g", "newCapacity", "m", "I", "growthLimit", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.g0 */
/* loaded from: classes.dex */
public final class C1754g0 extends AbstractC1777s {

    /* renamed from: f, reason: from kotlin metadata */
    public int growthLimit;

    public /* synthetic */ C1754g0(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 6 : i14);
    }

    /* renamed from: f */
    public final void m6068f() {
        if (this._capacity <= 8 || Long.compareUnsigned(ULong.m123039b(ULong.m123039b(this._size) * 32), ULong.m123039b(ULong.m123039b(this._capacity) * 25)) > 0) {
            m6075m(C1788x0.m6278e(this._capacity));
        } else {
            m6069g();
        }
    }

    /* renamed from: g */
    public final void m6069g() {
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        long[] jArr2 = this.keys;
        int[] iArr = this.values;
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
                    int iHashCode = Long.hashCode(jArr2[i15]) * (-862048943);
                    int i18 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                    int iM6070h = m6070h(i18);
                    int i19 = i18 & i14;
                    if (((iM6070h - i19) & i14) / 8 == ((i15 - i19) & i14) / 8) {
                        jArr[i16] = ((r10 & 127) << i17) | ((~(255 << i17)) & jArr[i16]);
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i24 = iM6070h >> 3;
                        long j15 = jArr[i24];
                        int i25 = (iM6070h & 7) << 3;
                        if (((j15 >> i25) & 255) == 128) {
                            jArr[i24] = (j15 & (~(255 << i25))) | ((r10 & 127) << i25);
                            jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                            jArr2[iM6070h] = jArr2[i15];
                            jArr2[i15] = 0;
                            iArr[iM6070h] = iArr[i15];
                            iArr[i15] = 0;
                            iM6275b = i15;
                        } else {
                            jArr[i24] = ((r10 & 127) << i25) | (j15 & (~(255 << i25)));
                            if (iM6275b == -1) {
                                iM6275b = C1788x0.m6275b(jArr, i15 + 1, i14);
                            }
                            jArr2[iM6275b] = jArr2[iM6070h];
                            jArr2[iM6070h] = jArr2[i15];
                            jArr2[i15] = jArr2[iM6275b];
                            iArr[iM6275b] = iArr[iM6070h];
                            iArr[iM6070h] = iArr[i15];
                            iArr[i15] = iArr[iM6275b];
                            i15--;
                        }
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i15++;
            }
        }
        m6072j();
    }

    /* renamed from: h */
    public final int m6070h(int hash1) {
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

    /* renamed from: i */
    public final int m6071i(long key) {
        int iHashCode = Long.hashCode(key) * (-862048943);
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
            int i26 = i19;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            for (long j17 = (~j16) & (j16 - 72340172838076673L) & (-9187201950435737472L); j17 != 0; j17 &= j17 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j17) >> 3) + i18) & i17;
                if (this.keys[iNumberOfTrailingZeros] == key) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j14) << 6) & j14 & (-9187201950435737472L)) != 0) {
                int iM6070h = m6070h(i15);
                if (this.growthLimit == 0 && ((this.metadata[iM6070h >> 3] >> ((iM6070h & 7) << 3)) & 255) != 254) {
                    m6068f();
                    iM6070h = m6070h(i15);
                }
                this._size++;
                int i27 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i28 = iM6070h >> 3;
                long j18 = jArr2[i28];
                int i29 = (iM6070h & 7) << 3;
                this.growthLimit = i27 - (((j18 >> i29) & 255) == 128 ? 1 : 0);
                int i34 = this._capacity;
                long j19 = ((~(255 << i29)) & j18) | (j15 << i29);
                jArr2[i28] = j19;
                jArr2[(((iM6070h - 7) & i34) + (i34 & 7)) >> 3] = j19;
                return ~iM6070h;
            }
            i19 = i26 + 8;
            i18 = (i18 + i19) & i17;
        }
    }

    /* renamed from: j */
    public final void m6072j() {
        this.growthLimit = C1788x0.m6276c(get_capacity()) - this._size;
    }

    /* renamed from: k */
    public final void m6073k(int capacity) {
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
        m6072j();
    }

    /* renamed from: l */
    public final void m6074l(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, C1788x0.m6279f(initialCapacity)) : 0;
        this._capacity = iMax;
        m6073k(iMax);
        this.keys = new long[iMax];
        this.values = new int[iMax];
    }

    /* renamed from: m */
    public final void m6075m(int newCapacity) {
        long[] jArr;
        C1754g0 c1754g0 = this;
        long[] jArr2 = c1754g0.metadata;
        long[] jArr3 = c1754g0.keys;
        int[] iArr = c1754g0.values;
        int i14 = c1754g0._capacity;
        m6074l(newCapacity);
        long[] jArr4 = c1754g0.metadata;
        long[] jArr5 = c1754g0.keys;
        int[] iArr2 = c1754g0.values;
        int i15 = c1754g0._capacity;
        int i16 = 0;
        while (i16 < i14) {
            if (((jArr2[i16 >> 3] >> ((i16 & 7) << 3)) & 255) < 128) {
                long j14 = jArr3[i16];
                int iHashCode = Long.hashCode(j14) * (-862048943);
                int i17 = iHashCode ^ (iHashCode << 16);
                int iM6070h = c1754g0.m6070h(i17 >>> 7);
                long j15 = i17 & 127;
                int i18 = iM6070h >> 3;
                int i19 = (iM6070h & 7) << 3;
                jArr = jArr2;
                long j16 = (jArr4[i18] & (~(255 << i19))) | (j15 << i19);
                jArr4[i18] = j16;
                jArr4[(((iM6070h - 7) & i15) + (i15 & 7)) >> 3] = j16;
                jArr5[iM6070h] = j14;
                iArr2[iM6070h] = iArr[i16];
            } else {
                jArr = jArr2;
            }
            i16++;
            c1754g0 = this;
            jArr2 = jArr;
        }
    }

    /* renamed from: n */
    public final void m6076n(long key, int value) {
        int iM6071i = m6071i(key);
        if (iM6071i < 0) {
            iM6071i = ~iM6071i;
        }
        this.keys[iM6071i] = key;
        this.values[iM6071i] = value;
    }

    public C1754g0(int i14) {
        super(null);
        if (!(i14 >= 0)) {
            C74597d.m234685a("Capacity must be a positive value.");
        }
        m6074l(C1788x0.m6280g(i14));
    }
}
