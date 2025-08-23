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

/* compiled from: IntIntMap.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0005R\u0016\u0010\u001b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Landroidx/collection/c0;", "Landroidx/collection/k;", "", "initialCapacity", "<init>", "(I)V", Element.JSON_PROPERTY_KEY, "value", "", "q", "(II)V", "i", "()V", "o", "capacity", "n", "m", "l", "(I)I", "hash1", "k", "h", "j", "newCapacity", "p", PhoneLaunchActivity.TAG, "I", "growthLimit", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.c0 */
/* loaded from: classes.dex */
public final class C1744c0 extends AbstractC1761k {

    /* renamed from: f, reason: from kotlin metadata */
    public int growthLimit;

    public /* synthetic */ C1744c0(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 6 : i14);
    }

    /* renamed from: h */
    public final void m6005h() {
        if (this._capacity <= 8 || Long.compareUnsigned(ULong.m123039b(ULong.m123039b(this._size) * 32), ULong.m123039b(ULong.m123039b(this._capacity) * 25)) > 0) {
            m6013p(C1788x0.m6278e(this._capacity));
        } else {
            m6007j();
        }
    }

    /* renamed from: i */
    public final void m6006i() {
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
        m6010m();
    }

    /* renamed from: j */
    public final void m6007j() {
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        int[] iArr = this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        int[] iArr2 = this.values;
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
                    int iM6008k = m6008k(i18);
                    int i19 = i18 & i14;
                    if (((iM6008k - i19) & i14) / 8 == ((i15 - i19) & i14) / 8) {
                        jArr[i16] = ((r10 & 127) << i17) | ((~(255 << i17)) & jArr[i16]);
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i24 = iM6008k >> 3;
                        long j15 = jArr[i24];
                        int i25 = (iM6008k & 7) << 3;
                        if (((j15 >> i25) & 255) == 128) {
                            jArr[i24] = (j15 & (~(255 << i25))) | ((r10 & 127) << i25);
                            jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                            iArr[iM6008k] = iArr[i15];
                            iArr[i15] = 0;
                            iArr2[iM6008k] = iArr2[i15];
                            iArr2[i15] = 0;
                            iM6275b = i15;
                        } else {
                            jArr[i24] = ((r10 & 127) << i25) | (j15 & (~(255 << i25)));
                            if (iM6275b == -1) {
                                iM6275b = C1788x0.m6275b(jArr, i15 + 1, i14);
                            }
                            iArr[iM6275b] = iArr[iM6008k];
                            iArr[iM6008k] = iArr[i15];
                            iArr[i15] = iArr[iM6275b];
                            iArr2[iM6275b] = iArr2[iM6008k];
                            iArr2[iM6008k] = iArr2[i15];
                            iArr2[i15] = iArr2[iM6275b];
                            i15--;
                        }
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i15++;
            }
        }
        m6010m();
    }

    /* renamed from: k */
    public final int m6008k(int hash1) {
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

    /* renamed from: l */
    public final int m6009l(int key) {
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
                int iM6008k = m6008k(i15);
                if (this.growthLimit == 0 && ((this.metadata[iM6008k >> 3] >> ((iM6008k & 7) << 3)) & 255) != 254) {
                    m6005h();
                    iM6008k = m6008k(i15);
                }
                this._size++;
                int i34 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i35 = iM6008k >> 3;
                long j18 = jArr2[i35];
                int i36 = (iM6008k & 7) << 3;
                this.growthLimit = i34 - (((j18 >> i36) & 255) == 128 ? i29 : 0);
                int i37 = this._capacity;
                long j19 = ((~(255 << i36)) & j18) | (j15 << i36);
                jArr2[i35] = j19;
                jArr2[(((iM6008k - 7) & i37) + (i37 & 7)) >> 3] = j19;
                return ~iM6008k;
            }
            i19 = i27 + 8;
            i18 = (i18 + i19) & i17;
        }
    }

    /* renamed from: m */
    public final void m6010m() {
        this.growthLimit = C1788x0.m6276c(get_capacity()) - this._size;
    }

    /* renamed from: n */
    public final void m6011n(int capacity) {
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
        m6010m();
    }

    /* renamed from: o */
    public final void m6012o(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, C1788x0.m6279f(initialCapacity)) : 0;
        this._capacity = iMax;
        m6011n(iMax);
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String = new int[iMax];
        this.values = new int[iMax];
    }

    /* renamed from: p */
    public final void m6013p(int newCapacity) {
        long[] jArr;
        C1744c0 c1744c0 = this;
        long[] jArr2 = c1744c0.metadata;
        int[] iArr = c1744c0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        int[] iArr2 = c1744c0.values;
        int i14 = c1744c0._capacity;
        m6012o(newCapacity);
        long[] jArr3 = c1744c0.metadata;
        int[] iArr3 = c1744c0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        int[] iArr4 = c1744c0.values;
        int i15 = c1744c0._capacity;
        int i16 = 0;
        while (i16 < i14) {
            if (((jArr2[i16 >> 3] >> ((i16 & 7) << 3)) & 255) < 128) {
                int i17 = iArr[i16];
                int iHashCode = Integer.hashCode(i17) * (-862048943);
                int i18 = iHashCode ^ (iHashCode << 16);
                int iM6008k = c1744c0.m6008k(i18 >>> 7);
                long j14 = i18 & 127;
                int i19 = iM6008k >> 3;
                int i24 = (iM6008k & 7) << 3;
                jArr = jArr2;
                long j15 = (jArr3[i19] & (~(255 << i24))) | (j14 << i24);
                jArr3[i19] = j15;
                jArr3[(((iM6008k - 7) & i15) + (i15 & 7)) >> 3] = j15;
                iArr3[iM6008k] = i17;
                iArr4[iM6008k] = iArr2[i16];
            } else {
                jArr = jArr2;
            }
            i16++;
            c1744c0 = this;
            jArr2 = jArr;
        }
    }

    /* renamed from: q */
    public final void m6014q(int key, int value) {
        int iM6009l = m6009l(key);
        if (iM6009l < 0) {
            iM6009l = ~iM6009l;
        }
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[iM6009l] = key;
        this.values[iM6009l] = value;
    }

    public C1744c0(int i14) {
        super(null);
        if (!(i14 >= 0)) {
            C74597d.m234685a("Capacity must be a positive value.");
        }
        m6012o(C1788x0.m6280g(i14));
    }
}
