package com.google.android.libraries.places.internal;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaqj extends zzaoa implements RandomAccess, zzapw, zzarc {
    private static final long[] zza;
    private static final zzaqj zzb;
    private long[] zzc;
    private int zzd;

    static {
        long[] jArr = new long[0];
        zza = jArr;
        zzb = new zzaqj(jArr, 0, false);
    }

    public zzaqj() {
        this(zza, 0, true);
    }

    public static zzaqj zzd() {
        return zzb;
    }

    private static int zzh(int i14) {
        return Math.max(((i14 * 3) / 2) + 1, 10);
    }

    private final void zzi(int i14) {
        if (i14 < 0 || i14 >= this.zzd) {
            throw new IndexOutOfBoundsException(zzj(i14));
        }
    }

    private final String zzj(int i14) {
        return zzaod.zzb(this.zzd, i14, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i14, Object obj) {
        int i15;
        long jLongValue = ((Long) obj).longValue();
        zzbx();
        if (i14 < 0 || i14 > (i15 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzj(i14));
        }
        int i16 = i14 + 1;
        long[] jArr = this.zzc;
        int length = jArr.length;
        if (i15 < length) {
            System.arraycopy(jArr, i14, jArr, i16, i15 - i14);
        } else {
            long[] jArr2 = new long[zzh(length)];
            System.arraycopy(this.zzc, 0, jArr2, 0, i14);
            System.arraycopy(this.zzc, i14, jArr2, i16, this.zzd - i14);
            this.zzc = jArr2;
        }
        this.zzc[i14] = jLongValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzbx();
        byte[] bArr = zzapy.zzb;
        collection.getClass();
        if (!(collection instanceof zzaqj)) {
            return super.addAll(collection);
        }
        zzaqj zzaqjVar = (zzaqj) collection;
        int i14 = zzaqjVar.zzd;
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
        System.arraycopy(zzaqjVar.zzc, 0, this.zzc, this.zzd, zzaqjVar.zzd);
        this.zzd = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaqj)) {
            return super.equals(obj);
        }
        zzaqj zzaqjVar = (zzaqj) obj;
        if (this.zzd != zzaqjVar.zzd) {
            return false;
        }
        long[] jArr = zzaqjVar.zzc;
        for (int i14 = 0; i14 < this.zzd; i14++) {
            if (this.zzc[i14] != jArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i14) {
        zzi(i14);
        return Long.valueOf(this.zzc[i14]);
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i14 = 1;
        for (int i15 = 0; i15 < this.zzd; i15++) {
            long j14 = this.zzc[i15];
            byte[] bArr = zzapy.zzb;
            i14 = (i14 * 31) + ((int) (j14 ^ (j14 >>> 32)));
        }
        return i14;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i14 = this.zzd;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.zzc[i15] == jLongValue) {
                return i15;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i14) {
        zzbx();
        zzi(i14);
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
        zzbx();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.zzc;
        System.arraycopy(jArr, i15, jArr, i14, this.zzd - i15);
        this.zzd -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i14, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        zzbx();
        zzi(i14);
        long[] jArr = this.zzc;
        long j14 = jArr[i14];
        jArr[i14] = jLongValue;
        return Long.valueOf(j14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzapx, com.google.android.libraries.places.internal.zzapq
    /* renamed from: zzc */
    public final zzapw zzg(int i14) {
        if (i14 >= this.zzd) {
            return new zzaqj(i14 == 0 ? zza : Arrays.copyOf(this.zzc, i14), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    public final long zze(int i14) {
        zzi(i14);
        return this.zzc[i14];
    }

    public final void zzf(long j14) {
        zzbx();
        int i14 = this.zzd;
        int length = this.zzc.length;
        if (i14 == length) {
            long[] jArr = new long[zzh(length)];
            System.arraycopy(this.zzc, 0, jArr, 0, this.zzd);
            this.zzc = jArr;
        }
        long[] jArr2 = this.zzc;
        int i15 = this.zzd;
        this.zzd = i15 + 1;
        jArr2[i15] = j14;
    }

    private zzaqj(long[] jArr, int i14, boolean z14) {
        super(z14);
        this.zzc = jArr;
        this.zzd = i14;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzf(((Long) obj).longValue());
        return true;
    }
}
