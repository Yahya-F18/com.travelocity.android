package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzkh extends zzis<Integer> implements zzkk, zzly, RandomAccess {
    private static final int[] zza;
    private static final zzkh zzb;
    private int[] zzc;
    private int zzd;

    static {
        int[] iArr = new int[0];
        zza = iArr;
        zzb = new zzkh(iArr, 0, false);
    }

    public zzkh() {
        this(zza, 0, true);
    }

    public static zzkh zzd() {
        return zzb;
    }

    private static int zzf(int i14) {
        return Math.max(((i14 * 3) / 2) + 1, 10);
    }

    private final String zzg(int i14) {
        return "Index:" + i14 + ", Size:" + this.zzd;
    }

    private final void zzh(int i14) {
        if (i14 < 0 || i14 >= this.zzd) {
            throw new IndexOutOfBoundsException(zzg(i14));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i14, Object obj) {
        int i15;
        int iIntValue = ((Integer) obj).intValue();
        zza();
        if (i14 < 0 || i14 > (i15 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzg(i14));
        }
        int[] iArr = this.zzc;
        if (i15 < iArr.length) {
            System.arraycopy(iArr, i14, iArr, i14 + 1, i15 - i14);
        } else {
            int[] iArr2 = new int[zzf(iArr.length)];
            System.arraycopy(this.zzc, 0, iArr2, 0, i14);
            System.arraycopy(this.zzc, i14, iArr2, i14 + 1, this.zzd - i14);
            this.zzc = iArr2;
        }
        this.zzc[i14] = iIntValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        zza();
        zzkj.zza(collection);
        if (!(collection instanceof zzkh)) {
            return super.addAll(collection);
        }
        zzkh zzkhVar = (zzkh) collection;
        int i14 = zzkhVar.zzd;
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
        System.arraycopy(zzkhVar.zzc, 0, this.zzc, this.zzd, zzkhVar.zzd);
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
        if (!(obj instanceof zzkh)) {
            return super.equals(obj);
        }
        zzkh zzkhVar = (zzkh) obj;
        if (this.zzd != zzkhVar.zzd) {
            return false;
        }
        int[] iArr = zzkhVar.zzc;
        for (int i14 = 0; i14 < this.zzd; i14++) {
            if (this.zzc[i14] != iArr[i14]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i14) {
        return Integer.valueOf(zzb(i14));
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.Collection, java.util.List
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
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.zzc[i14] == iIntValue) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i14) {
        zza();
        zzh(i14);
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
        zza();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.zzc;
        System.arraycopy(iArr, i15, iArr, i14, this.zzd - i15);
        this.zzd -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i14, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        zza();
        zzh(i14);
        int[] iArr = this.zzc;
        int i15 = iArr[i14];
        iArr[i14] = iIntValue;
        return Integer.valueOf(i15);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    public final int zzb(int i14) {
        zzh(i14);
        return this.zzc[i14];
    }

    @Override // com.google.android.gms.internal.measurement.zzkm
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzkk zza(int i14) {
        if (i14 >= this.zzd) {
            return new zzkh(i14 == 0 ? zza : Arrays.copyOf(this.zzc, i14), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zze(int i14) {
        int[] iArr = this.zzc;
        if (i14 <= iArr.length) {
            return;
        }
        if (iArr.length == 0) {
            this.zzc = new int[Math.max(i14, 10)];
            return;
        }
        int length = iArr.length;
        while (length < i14) {
            length = zzf(length);
        }
        this.zzc = Arrays.copyOf(this.zzc, length);
    }

    private zzkh(int[] iArr, int i14, boolean z14) {
        super(z14);
        this.zzc = iArr;
        this.zzd = i14;
    }

    public final void zzd(int i14) {
        zza();
        int i15 = this.zzd;
        int[] iArr = this.zzc;
        if (i15 == iArr.length) {
            int[] iArr2 = new int[zzf(iArr.length)];
            System.arraycopy(this.zzc, 0, iArr2, 0, this.zzd);
            this.zzc = iArr2;
        }
        int[] iArr3 = this.zzc;
        int i16 = this.zzd;
        this.zzd = i16 + 1;
        iArr3[i16] = i14;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zzd(((Integer) obj).intValue());
        return true;
    }
}
