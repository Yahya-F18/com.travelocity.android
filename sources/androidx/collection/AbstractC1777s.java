package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LongIntMap.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0018\u001a\u00020\u00158\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u0012\u0004\b\u0017\u0010\u0003R\u001c\u0010\u001a\u001a\u00020\u00158\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\n\u0010\u0016\u0012\u0004\b\u0019\u0010\u0003R\u001c\u0010\u001f\u001a\u00020\u001b8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001e\u0010\u0003R\u001c\u0010#\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b \u0010!\u0012\u0004\b\"\u0010\u0003R\u001c\u0010%\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0005\u0010!\u0012\u0004\b$\u0010\u0003R\u0011\u0010&\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\rR\u0011\u0010'\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b \u0010\r\u0082\u0001\u0001(¨\u0006)"}, m122960d2 = {"Landroidx/collection/s;", "", "<init>", "()V", "", "e", "()Z", "", Element.JSON_PROPERTY_KEY, "", "b", "(J)I", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "[J", "getMetadata$annotations", Key.METADATA, "getKeys$annotations", C20312i.a.f69511n, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[I", "getValues$annotations", "values", "d", "I", "get_capacity$collection$annotations", "_capacity", "get_size$collection$annotations", "_size", "capacity", "size", "Landroidx/collection/g0;", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.s */
/* loaded from: classes.dex */
public abstract class AbstractC1777s {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public long[] metadata;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public long[] keys;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public int[] values;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public int _capacity;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public int _size;

    public /* synthetic */ AbstractC1777s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @PublishedApi
    /* renamed from: a */
    public final int m6232a(long key) {
        int iHashCode = Long.hashCode(key) * (-862048943);
        int i14 = iHashCode ^ (iHashCode << 16);
        int i15 = i14 & 127;
        int i16 = this._capacity;
        int i17 = (i14 >>> 7) & i16;
        int i18 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i19 = i17 >> 3;
            int i24 = (i17 & 7) << 3;
            long j14 = ((jArr[i19 + 1] << (64 - i24)) & ((-i24) >> 63)) | (jArr[i19] >>> i24);
            long j15 = (i15 * 72340172838076673L) ^ j14;
            for (long j16 = (~j15) & (j15 - 72340172838076673L) & (-9187201950435737472L); j16 != 0; j16 &= j16 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j16) >> 3) + i17) & i16;
                if (this.keys[iNumberOfTrailingZeros] == key) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j14 & ((~j14) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i18 += 8;
            i17 = (i17 + i18) & i16;
        }
    }

    /* renamed from: b */
    public final int m6233b(long key) {
        int iM6232a = m6232a(key);
        if (iM6232a >= 0) {
            return this.values[iM6232a];
        }
        throw new NoSuchElementException("Cannot find value for key " + key);
    }

    /* renamed from: c, reason: from getter */
    public final int get_capacity() {
        return this._capacity;
    }

    /* renamed from: d, reason: from getter */
    public final int get_size() {
        return this._size;
    }

    /* renamed from: e */
    public final boolean m6236e() {
        return this._size == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof androidx.collection.AbstractC1777s
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            androidx.collection.s r1 = (androidx.collection.AbstractC1777s) r1
            int r3 = r1.get_size()
            int r5 = r0.get_size()
            if (r3 == r5) goto L1b
            return r4
        L1b:
            long[] r3 = r0.keys
            int[] r5 = r0.values
            long[] r0 = r0.metadata
            int r6 = r0.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L65
            r7 = r4
        L27:
            r8 = r0[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L60
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r4
        L41:
            if (r12 >= r10) goto L5e
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L5a
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r5[r13]
            int r14 = r1.m6233b(r14)
            if (r13 == r14) goto L5a
            return r4
        L5a:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L41
        L5e:
            if (r10 != r11) goto L65
        L60:
            if (r7 == r6) goto L65
            int r7 = r7 + 1
            goto L27
        L65:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.AbstractC1777s.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        long[] jArr = this.keys;
        int[] iArr = this.values;
        long[] jArr2 = this.metadata;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i14 = 0;
        int iHashCode = 0;
        while (true) {
            long j14 = jArr2[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        int i17 = (i14 << 3) + i16;
                        long j15 = jArr[i17];
                        iHashCode += Integer.hashCode(iArr[i17]) ^ Long.hashCode(j15);
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return iHashCode;
                }
            }
            if (i14 == length) {
                return iHashCode;
            }
            i14++;
        }
    }

    @NotNull
    public String toString() {
        int i14;
        int i15;
        if (m6236e()) {
            return "{}";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append('{');
        long[] jArr = this.keys;
        int[] iArr = this.values;
        long[] jArr2 = this.metadata;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i16 = 0;
            int i17 = 0;
            while (true) {
                long j14 = jArr2[i16];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i18 = 8 - ((~(i16 - length)) >>> 31);
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((255 & j14) < 128) {
                            int i24 = (i16 << 3) + i19;
                            i15 = i16;
                            long j15 = jArr[i24];
                            int i25 = iArr[i24];
                            sb4.append(j15);
                            sb4.append("=");
                            sb4.append(i25);
                            i17++;
                            if (i17 < this._size) {
                                sb4.append(',');
                                sb4.append(' ');
                            }
                        } else {
                            i15 = i16;
                        }
                        j14 >>= 8;
                        i19++;
                        i16 = i15;
                    }
                    int i26 = i16;
                    if (i18 != 8) {
                        break;
                    }
                    i14 = i26;
                } else {
                    i14 = i16;
                }
                if (i14 == length) {
                    break;
                }
                i16 = i14 + 1;
            }
        }
        sb4.append('}');
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "s.append('}').toString()");
        return string;
    }

    public AbstractC1777s() {
        this.metadata = C1788x0.f8623a;
        this.keys = C1787x.m6273a();
        this.values = C1775r.m6228a();
    }
}
