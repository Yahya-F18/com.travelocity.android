package com.google.android.libraries.places.internal;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzapp extends zzaoa implements RandomAccess, zzapv, zzarc {
    private static final int[] zza;
    private static final zzapp zzb;
    private int[] zzc;
    private int zzd;

    static {
        int[] iArr = new int[0];
        zza = iArr;
        zzb = new zzapp(iArr, 0, false);
    }

    public zzapp() {
        this(zza, 0, true);
    }

    public static zzapp zzd() {
        return zzb;
    }

    private static int zzi(int i14) {
        return Math.max(((i14 * 3) / 2) + 1, 10);
    }

    private final void zzj(int i14) {
        if (i14 < 0 || i14 >= this.zzd) {
            throw new IndexOutOfBoundsException(zzk(i14));
        }
    }

    private final String zzk(int i14) {
        return zzaod.zzb(this.zzd, i14, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i14, Object obj) {
        int i15;
        int iIntValue = ((Integer) obj).intValue();
        zzbx();
        if (i14 < 0 || i14 > (i15 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzk(i14));
        }
        int i16 = i14 + 1;
        int[] iArr = this.zzc;
        int length = iArr.length;
        if (i15 < length) {
            System.arraycopy(iArr, i14, iArr, i16, i15 - i14);
        } else {
            int[] iArr2 = new int[zzi(length)];
            System.arraycopy(this.zzc, 0, iArr2, 0, i14);
            System.arraycopy(this.zzc, i14, iArr2, i16, this.zzd - i14);
            this.zzc = iArr2;
        }
        this.zzc[i14] = iIntValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzbx();
        byte[] bArr = zzapy.zzb;
        collection.getClass();
        if (!(collection instanceof zzapp)) {
            return super.addAll(collection);
        }
        zzapp zzappVar = (zzapp) collection;
        int i14 = zzappVar.zzd;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.zzd;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        int[] iArr = this.zzc;
        if (i16 > iArr.length) {
            this.zzc = Arrays.copyOf(iArr, i16);
        }
        System.arraycopy(zzappVar.zzc, 0, this.zzc, this.zzd, zzappVar.zzd);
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
        if (!(obj instanceof zzapp)) {
            return super.equals(obj);
        }
        zzapp zzappVar = (zzapp) obj;
        if (this.zzd != zzappVar.zzd) {
            return false;
        }
        int[] iArr = zzappVar.zzc;
        for (int i14 = 0; i14 < this.zzd; i14++) {
            if (this.zzc[i14] != iArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i14) {
        zzj(i14);
        return Integer.valueOf(this.zzc[i14]);
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i14 = 1;
        for (int i15 = 0; i15 < this.zzd; i15++) {
            i14 = (i14 * 31) + this.zzc[i15];
        }
        return i14;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i14 = this.zzd;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.zzc[i15] == iIntValue) {
                return i15;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i14) {
        zzbx();
        zzj(i14);
        int[] iArr = this.zzc;
        int i15 = iArr[i14];
        if (i14 < this.zzd - 1) {
            System.arraycopy(iArr, i14 + 1, iArr, i14, (r2 - i14) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i15);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i14, int i15) {
        zzbx();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.zzc;
        System.arraycopy(iArr, i15, iArr, i14, this.zzd - i15);
        this.zzd -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i14, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        zzbx();
        zzj(i14);
        int[] iArr = this.zzc;
        int i15 = iArr[i14];
        iArr[i14] = iIntValue;
        return Integer.valueOf(i15);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzapx, com.google.android.libraries.places.internal.zzapq
    /* renamed from: zze */
    public final zzapv zzg(int i14) {
        if (i14 >= this.zzd) {
            return new zzapp(i14 == 0 ? zza : Arrays.copyOf(this.zzc, i14), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    public final int zzf(int i14) {
        zzj(i14);
        return this.zzc[i14];
    }

    @Override // com.google.android.libraries.places.internal.zzapv
    public final void zzh(int i14) {
        zzbx();
        int i15 = this.zzd;
        int length = this.zzc.length;
        if (i15 == length) {
            int[] iArr = new int[zzi(length)];
            System.arraycopy(this.zzc, 0, iArr, 0, this.zzd);
            this.zzc = iArr;
        }
        int[] iArr2 = this.zzc;
        int i16 = this.zzd;
        this.zzd = i16 + 1;
        iArr2[i16] = i14;
    }

    private zzapp(int[] iArr, int i14, boolean z14) {
        super(z14);
        this.zzc = iArr;
        this.zzd = i14;
    }

    @Override // com.google.android.libraries.places.internal.zzaoa, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzh(((Integer) obj).intValue());
        return true;
    }
}
