package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzlb extends zzis<Long> implements zzkn, zzly, RandomAccess {
    private static final long[] zza;
    private static final zzlb zzb;
    private long[] zzc;
    private int zzd;

    static {
        long[] jArr = new long[0];
        zza = jArr;
        zzb = new zzlb(jArr, 0, false);
    }

    public zzlb() {
        this(zza, 0, true);
    }

    public static zzlb zzd() {
        return zzb;
    }

    private static int zze(int i14) {
        return Math.max(((i14 * 3) / 2) + 1, 10);
    }

    private final String zzf(int i14) {
        return "Index:" + i14 + ", Size:" + this.zzd;
    }

    private final void zzg(int i14) {
        if (i14 < 0 || i14 >= this.zzd) {
            throw new IndexOutOfBoundsException(zzf(i14));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i14, Object obj) {
        int i15;
        long jLongValue = ((Long) obj).longValue();
        zza();
        if (i14 < 0 || i14 > (i15 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzf(i14));
        }
        long[] jArr = this.zzc;
        if (i15 < jArr.length) {
            System.arraycopy(jArr, i14, jArr, i14 + 1, i15 - i14);
        } else {
            long[] jArr2 = new long[zze(jArr.length)];
            System.arraycopy(this.zzc, 0, jArr2, 0, i14);
            System.arraycopy(this.zzc, i14, jArr2, i14 + 1, this.zzd - i14);
            this.zzc = jArr2;
        }
        this.zzc[i14] = jLongValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        zza();
        zzkj.zza(collection);
        if (!(collection instanceof zzlb)) {
            return super.addAll(collection);
        }
        zzlb zzlbVar = (zzlb) collection;
        int i14 = zzlbVar.zzd;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.zzd;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        long[] jArr = this.zzc;
        if (i16 > jArr.length) {
            this.zzc = Arrays.copyOf(jArr, i16);
        }
        System.arraycopy(zzlbVar.zzc, 0, this.zzc, this.zzd, zzlbVar.zzd);
        this.zzd = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzlb)) {
            return super.equals(obj);
        }
        zzlb zzlbVar = (zzlb) obj;
        if (this.zzd != zzlbVar.zzd) {
            return false;
        }
        long[] jArr = zzlbVar.zzc;
        for (int i14 = 0; i14 < this.zzd; i14++) {
            if (this.zzc[i14] != jArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i14) {
        return Long.valueOf(zzb(i14));
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZza = 1;
        for (int i14 = 0; i14 < this.zzd; i14++) {
            iZza = (iZza * 31) + zzkj.zza(this.zzc[i14]);
        }
        return iZza;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.zzc[i14] == jLongValue) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i14) {
        zza();
        zzg(i14);
        long[] jArr = this.zzc;
        long j14 = jArr[i14];
        if (i14 < this.zzd - 1) {
            System.arraycopy(jArr, i14 + 1, jArr, i14, (r3 - i14) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j14);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i14, int i15) {
        zza();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.zzc;
        System.arraycopy(jArr, i15, jArr, i14, this.zzd - i15);
        this.zzd -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i14, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        zza();
        zzg(i14);
        long[] jArr = this.zzc;
        long j14 = jArr[i14];
        jArr[i14] = jLongValue;
        return Long.valueOf(j14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    public final long zzb(int i14) {
        zzg(i14);
        return this.zzc[i14];
    }

    @Override // com.google.android.gms.internal.measurement.zzkm
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzkn zza(int i14) {
        if (i14 >= this.zzd) {
            return new zzlb(i14 == 0 ? zza : Arrays.copyOf(this.zzc, i14), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    private zzlb(long[] jArr, int i14, boolean z14) {
        super(z14);
        this.zzc = jArr;
        this.zzd = i14;
    }

    public final void zza(long j14) {
        zza();
        int i14 = this.zzd;
        long[] jArr = this.zzc;
        if (i14 == jArr.length) {
            long[] jArr2 = new long[zze(jArr.length)];
            System.arraycopy(this.zzc, 0, jArr2, 0, this.zzd);
            this.zzc = jArr2;
        }
        long[] jArr3 = this.zzc;
        int i15 = this.zzd;
        this.zzd = i15 + 1;
        jArr3[i15] = j14;
    }

    public final void zzd(int i14) {
        long[] jArr = this.zzc;
        if (i14 <= jArr.length) {
            return;
        }
        if (jArr.length == 0) {
            this.zzc = new long[Math.max(i14, 10)];
            return;
        }
        int length = jArr.length;
        while (length < i14) {
            length = zze(length);
        }
        this.zzc = Arrays.copyOf(this.zzc, length);
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zza(((Long) obj).longValue());
        return true;
    }
}
