package p760y0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53412b;
import kotlin.C53461k3;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotWeakSet.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR0\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f0\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Ly0/a0;", "", "T", "<init>", "()V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "", "hash", "b", "(Ljava/lang/Object;I)I", "midIndex", "valueHash", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILjava/lang/Object;I)I", "I", "e", "()I", "g", "(I)V", "size", "", "[I", "d", "()[I", "setHashes$runtime_release", "([I)V", "hashes", "", "Ln0/k3;", "[Ln0/k3;", PhoneLaunchActivity.TAG, "()[Ln0/k3;", "setValues$runtime_release", "([Ln0/k3;)V", "values", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.a0 */
/* loaded from: classes.dex */
public final class C84435a0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public int size;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[] hashes = new int[16];

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C53461k3<T>[] values = new C53461k3[16];

    /* renamed from: a */
    public final boolean m265686a(@NotNull T value) {
        int iM265687b;
        int i14 = this.size;
        int iM167370c = C53412b.m167370c(value);
        if (i14 > 0) {
            iM265687b = m265687b(value, iM167370c);
            if (iM265687b >= 0) {
                return false;
            }
        } else {
            iM265687b = -1;
        }
        int i15 = -(iM265687b + 1);
        C53461k3<T>[] c53461k3Arr = this.values;
        int length = c53461k3Arr.length;
        if (i14 == length) {
            int i16 = length * 2;
            C53461k3<T>[] c53461k3Arr2 = new C53461k3[i16];
            int[] iArr = new int[i16];
            int i17 = i15 + 1;
            ArraysKt___ArraysJvmKt.m123154l(c53461k3Arr, c53461k3Arr2, i17, i15, i14);
            ArraysKt___ArraysJvmKt.m123158p(this.values, c53461k3Arr2, 0, 0, i15, 6, null);
            ArraysKt___ArraysJvmKt.m123152j(this.hashes, iArr, i17, i15, i14);
            ArraysKt___ArraysJvmKt.m123157o(this.hashes, iArr, 0, 0, i15, 6, null);
            this.values = c53461k3Arr2;
            this.hashes = iArr;
        } else {
            int i18 = i15 + 1;
            ArraysKt___ArraysJvmKt.m123154l(c53461k3Arr, c53461k3Arr, i18, i15, i14);
            int[] iArr2 = this.hashes;
            ArraysKt___ArraysJvmKt.m123152j(iArr2, iArr2, i18, i15, i14);
        }
        this.values[i15] = new C53461k3<>(value);
        this.hashes[i15] = iM167370c;
        this.size++;
        return true;
    }

    /* renamed from: b */
    public final int m265687b(T value, int hash) {
        int i14 = this.size - 1;
        int i15 = 0;
        while (i15 <= i14) {
            int i16 = (i15 + i14) >>> 1;
            int i17 = this.hashes[i16];
            if (i17 < hash) {
                i15 = i16 + 1;
            } else {
                if (i17 <= hash) {
                    C53461k3<T> c53461k3 = this.values[i16];
                    return value == (c53461k3 != null ? c53461k3.get() : null) ? i16 : m265688c(i16, value, hash);
                }
                i14 = i16 - 1;
            }
        }
        return -(i15 + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001d, code lost:
    
        r4 = r4 + 1;
        r0 = r3.size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
    
        if (r4 >= r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        if (r3.hashes[r4] == r6) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        return -(r4 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        r2 = r3.values[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
    
        if (r2 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        r2 = r2.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        if (r2 != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003c, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0044, code lost:
    
        return -(r3.size + 1);
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m265688c(int r4, T r5, int r6) {
        /*
            r3 = this;
            int r0 = r4 + (-1)
        L2:
            r1 = 0
            r2 = -1
            if (r2 >= r0) goto L1d
            int[] r2 = r3.hashes
            r2 = r2[r0]
            if (r2 == r6) goto Ld
            goto L1d
        Ld:
            n0.k3<T>[] r2 = r3.values
            r2 = r2[r0]
            if (r2 == 0) goto L17
            java.lang.Object r1 = r2.get()
        L17:
            if (r1 != r5) goto L1a
            return r0
        L1a:
            int r0 = r0 + (-1)
            goto L2
        L1d:
            int r4 = r4 + 1
            int r0 = r3.size
        L21:
            if (r4 >= r0) goto L3f
            int[] r2 = r3.hashes
            r2 = r2[r4]
            if (r2 == r6) goto L2d
            int r4 = r4 + 1
            int r3 = -r4
            return r3
        L2d:
            n0.k3<T>[] r2 = r3.values
            r2 = r2[r4]
            if (r2 == 0) goto L38
            java.lang.Object r2 = r2.get()
            goto L39
        L38:
            r2 = r1
        L39:
            if (r2 != r5) goto L3c
            return r4
        L3c:
            int r4 = r4 + 1
            goto L21
        L3f:
            int r3 = r3.size
            int r3 = r3 + 1
            int r3 = -r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p760y0.C84435a0.m265688c(int, java.lang.Object, int):int");
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final int[] getHashes() {
        return this.hashes;
    }

    /* renamed from: e, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: f */
    public final C53461k3<T>[] m265691f() {
        return this.values;
    }

    /* renamed from: g */
    public final void m265692g(int i14) {
        this.size = i14;
    }
}
