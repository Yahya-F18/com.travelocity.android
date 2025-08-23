package androidx.collection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p626u.C74597d;

/* compiled from: ObjectFloatMap.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u0006R\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/collection/j0;", "K", "Landroidx/collection/p0;", "", "initialCapacity", "<init>", "(I)V", Element.JSON_PROPERTY_KEY, "", "value", "", "r", "(Ljava/lang/Object;F)V", UrlParamsAndKeys.originKey, "p", "(Landroidx/collection/p0;)V", "i", "()V", "o", "capacity", "n", "m", "l", "(Ljava/lang/Object;)I", "hash1", "k", "(I)I", "h", "j", "newCapacity", "q", PhoneLaunchActivity.TAG, "I", "growthLimit", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.j0 */
/* loaded from: classes.dex */
public final class C1760j0<K> extends AbstractC1772p0<K> {

    /* renamed from: f, reason: from kotlin metadata */
    public int growthLimit;

    public /* synthetic */ C1760j0(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 6 : i14);
    }

    /* renamed from: h */
    public final void m6106h() {
        if (this._capacity <= 8 || Long.compareUnsigned(ULong.m123039b(ULong.m123039b(this._size) * 32), ULong.m123039b(ULong.m123039b(this._capacity) * 25)) > 0) {
            m6115q(C1788x0.m6278e(this._capacity));
        } else {
            m6108j();
        }
    }

    /* renamed from: i */
    public final void m6107i() {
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
        ArraysKt___ArraysJvmKt.m123164v(this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String, null, 0, this._capacity);
        m6111m();
    }

    /* renamed from: j */
    public final void m6108j() {
        long[] jArr = this.metadata;
        int i14 = this._capacity;
        Object[] objArr = this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        float[] fArr = this.values;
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
                    int iM6109k = m6109k(i18);
                    int i19 = i18 & i14;
                    if (((iM6109k - i19) & i14) / 8 == ((i15 - i19) & i14) / 8) {
                        jArr[i16] = ((r10 & 127) << i17) | ((~(255 << i17)) & jArr[i16]);
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i24 = iM6109k >> 3;
                        long j15 = jArr[i24];
                        int i25 = (iM6109k & 7) << 3;
                        if (((j15 >> i25) & 255) == 128) {
                            jArr[i24] = (j15 & (~(255 << i25))) | ((r10 & 127) << i25);
                            jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                            objArr[iM6109k] = objArr[i15];
                            objArr[i15] = null;
                            fArr[iM6109k] = fArr[i15];
                            fArr[i15] = 0.0f;
                            iM6275b = i15;
                        } else {
                            jArr[i24] = ((r10 & 127) << i25) | (j15 & (~(255 << i25)));
                            if (iM6275b == -1) {
                                iM6275b = C1788x0.m6275b(jArr, i15 + 1, i14);
                            }
                            objArr[iM6275b] = objArr[iM6109k];
                            objArr[iM6109k] = objArr[i15];
                            objArr[i15] = objArr[iM6275b];
                            fArr[iM6275b] = fArr[iM6109k];
                            fArr[iM6109k] = fArr[i15];
                            fArr[i15] = fArr[iM6275b];
                            i15--;
                        }
                        jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i15++;
            }
        }
        m6111m();
    }

    /* renamed from: k */
    public final int m6109k(int hash1) {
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
    public final int m6110l(K key) {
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
                int iM6109k = m6109k(i15);
                if (this.growthLimit == 0 && ((this.metadata[iM6109k >> 3] >> ((iM6109k & 7) << 3)) & 255) != 254) {
                    m6106h();
                    iM6109k = m6109k(i15);
                }
                this._size++;
                int i27 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i28 = iM6109k >> 3;
                long j18 = jArr2[i28];
                int i29 = (iM6109k & 7) << 3;
                this.growthLimit = i27 - (((j18 >> i29) & 255) == 128 ? 1 : 0);
                int i34 = this._capacity;
                long j19 = ((~(255 << i29)) & j18) | (j15 << i29);
                jArr2[i28] = j19;
                jArr2[(((iM6109k - 7) & i34) + (i34 & 7)) >> 3] = j19;
                return ~iM6109k;
            }
            i19 += 8;
            i18 = (i18 + i19) & i17;
            i16 = i26;
        }
    }

    /* renamed from: m */
    public final void m6111m() {
        this.growthLimit = C1788x0.m6276c(get_capacity()) - this._size;
    }

    /* renamed from: n */
    public final void m6112n(int capacity) {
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
        m6111m();
    }

    /* renamed from: o */
    public final void m6113o(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, C1788x0.m6279f(initialCapacity)) : 0;
        this._capacity = iMax;
        m6112n(iMax);
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String = new Object[iMax];
        this.values = new float[iMax];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public final void m6114p(@NotNull AbstractC1772p0<K> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Object[] objArr = from.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        float[] fArr = from.values;
        long[] jArr = from.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        int i17 = (i14 << 3) + i16;
                        m6116r(objArr[i17], fArr[i17]);
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: q */
    public final void m6115q(int newCapacity) {
        int i14;
        long[] jArr = this.metadata;
        Object[] objArr = this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        float[] fArr = this.values;
        int i15 = this._capacity;
        m6113o(newCapacity);
        long[] jArr2 = this.metadata;
        Object[] objArr2 = this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        float[] fArr2 = this.values;
        int i16 = this._capacity;
        int i17 = 0;
        while (i17 < i15) {
            if (((jArr[i17 >> 3] >> ((i17 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i17];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i18 = iHashCode ^ (iHashCode << 16);
                int iM6109k = m6109k(i18 >>> 7);
                i14 = i17;
                long j14 = i18 & 127;
                int i19 = iM6109k >> 3;
                int i24 = (iM6109k & 7) << 3;
                long j15 = (j14 << i24) | (jArr2[i19] & (~(255 << i24)));
                jArr2[i19] = j15;
                jArr2[(((iM6109k - 7) & i16) + (i16 & 7)) >> 3] = j15;
                objArr2[iM6109k] = obj;
                fArr2[iM6109k] = fArr[i14];
            } else {
                i14 = i17;
            }
            i17 = i14 + 1;
        }
    }

    /* renamed from: r */
    public final void m6116r(K key, float value) {
        int iM6110l = m6110l(key);
        if (iM6110l < 0) {
            iM6110l = ~iM6110l;
        }
        this.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[iM6110l] = key;
        this.values[iM6110l] = value;
    }

    public C1760j0(int i14) {
        super(null);
        if (!(i14 >= 0)) {
            C74597d.m234685a("Capacity must be a positive value.");
        }
        m6113o(C1788x0.m6280g(i14));
    }
}
