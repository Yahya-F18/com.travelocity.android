package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzfm extends zzdr implements RandomAccess, zzez, zzge {
    private static final zzfm zza = new zzfm(new long[0], 0, false);
    private long[] zzb;
    private int zzc;

    public zzfm() {
        this(new long[10], 0, true);
    }

    private final String zzf(int i14) {
        return "Index:" + i14 + ", Size:" + this.zzc;
    }

    private final void zzg(int i14) {
        if (i14 < 0 || i14 >= this.zzc) {
            throw new IndexOutOfBoundsException(zzf(i14));
        }
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i14, Object obj) {
        int i15;
        long jLongValue = ((Long) obj).longValue();
        zza();
        if (i14 < 0 || i14 > (i15 = this.zzc)) {
            throw new IndexOutOfBoundsException(zzf(i14));
        }
        long[] jArr = this.zzb;
        if (i15 < jArr.length) {
            System.arraycopy(jArr, i14, jArr, i14 + 1, i15 - i14);
        } else {
            long[] jArr2 = new long[((i15 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i14);
            System.arraycopy(this.zzb, i14, jArr2, i14 + 1, this.zzc - i14);
            this.zzb = jArr2;
        }
        this.zzb[i14] = jLongValue;
        this.zzc++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        byte[] bArr = zzfa.zzd;
        collection.getClass();
        if (!(collection instanceof zzfm)) {
            return super.addAll(collection);
        }
        zzfm zzfmVar = (zzfm) collection;
        int i14 = zzfmVar.zzc;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.zzc;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        long[] jArr = this.zzb;
        if (i16 > jArr.length) {
            this.zzb = Arrays.copyOf(jArr, i16);
        }
        System.arraycopy(zzfmVar.zzb, 0, this.zzb, this.zzc, zzfmVar.zzc);
        this.zzc = i16;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfm)) {
            return super.equals(obj);
        }
        zzfm zzfmVar = (zzfm) obj;
        if (this.zzc != zzfmVar.zzc) {
            return false;
        }
        long[] jArr = zzfmVar.zzb;
        for (int i14 = 0; i14 < this.zzc; i14++) {
            if (this.zzb[i14] != jArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i14) {
        zzg(i14);
        return Long.valueOf(this.zzb[i14]);
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i14 = 1;
        for (int i15 = 0; i15 < this.zzc; i15++) {
            long j14 = this.zzb[i15];
            byte[] bArr = zzfa.zzd;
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
        int i14 = this.zzc;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.zzb[i15] == jLongValue) {
                return i15;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i14) {
        zza();
        zzg(i14);
        long[] jArr = this.zzb;
        long j14 = jArr[i14];
        if (i14 < this.zzc - 1) {
            System.arraycopy(jArr, i14 + 1, jArr, i14, (r3 - i14) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j14);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i14, int i15) {
        zza();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.zzb;
        System.arraycopy(jArr, i15, jArr, i14, this.zzc - i15);
        this.zzc -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i14, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        zza();
        zzg(i14);
        long[] jArr = this.zzb;
        long j14 = jArr[i14];
        jArr[i14] = jLongValue;
        return Long.valueOf(j14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzez
    public final /* bridge */ /* synthetic */ zzez zzd(int i14) {
        if (i14 >= this.zzc) {
            return new zzfm(Arrays.copyOf(this.zzb, i14), this.zzc, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zze(long j14) {
        zza();
        int i14 = this.zzc;
        long[] jArr = this.zzb;
        if (i14 == jArr.length) {
            long[] jArr2 = new long[((i14 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i14);
            this.zzb = jArr2;
        }
        long[] jArr3 = this.zzb;
        int i15 = this.zzc;
        this.zzc = i15 + 1;
        jArr3[i15] = j14;
    }

    private zzfm(long[] jArr, int i14, boolean z14) {
        super(z14);
        this.zzb = jArr;
        this.zzc = i14;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zze(((Long) obj).longValue());
        return true;
    }
}
