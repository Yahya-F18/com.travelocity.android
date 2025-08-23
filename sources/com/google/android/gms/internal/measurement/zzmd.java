package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzmd<E> extends zzis<E> implements RandomAccess {
    private static final Object[] zza;
    private static final zzmd<Object> zzb;
    private E[] zzc;
    private int zzd;

    static {
        Object[] objArr = new Object[0];
        zza = objArr;
        zzb = new zzmd<>(objArr, 0, false);
    }

    public zzmd() {
        this(zza, 0, true);
    }

    private static int zzc(int i14) {
        return Math.max(((i14 * 3) / 2) + 1, 10);
    }

    public static <E> zzmd<E> zzd() {
        return (zzmd<E>) zzb;
    }

    private final void zze(int i14) {
        if (i14 < 0 || i14 >= this.zzd) {
            throw new IndexOutOfBoundsException(zzd(i14));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final void add(int i14, E e14) {
        int i15;
        zza();
        if (i14 < 0 || i14 > (i15 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzd(i14));
        }
        E[] eArr = this.zzc;
        if (i15 < eArr.length) {
            System.arraycopy(eArr, i14, eArr, i14 + 1, i15 - i14);
        } else {
            E[] eArr2 = (E[]) new Object[zzc(eArr.length)];
            System.arraycopy(this.zzc, 0, eArr2, 0, i14);
            System.arraycopy(this.zzc, i14, eArr2, i14 + 1, this.zzd - i14);
            this.zzc = eArr2;
        }
        this.zzc[i14] = e14;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i14) {
        zze(i14);
        return this.zzc[i14];
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final E remove(int i14) {
        zza();
        zze(i14);
        E[] eArr = this.zzc;
        E e14 = eArr[i14];
        if (i14 < this.zzd - 1) {
            System.arraycopy(eArr, i14 + 1, eArr, i14, (r2 - i14) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return e14;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final E set(int i14, E e14) {
        zza();
        zze(i14);
        E[] eArr = this.zzc;
        E e15 = eArr[i14];
        eArr[i14] = e14;
        ((AbstractList) this).modCount++;
        return e15;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzkm
    public final /* synthetic */ zzkm zza(int i14) {
        if (i14 >= this.zzd) {
            return new zzmd(i14 == 0 ? zza : Arrays.copyOf(this.zzc, i14), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zzb(int i14) {
        E[] eArr = this.zzc;
        if (i14 <= eArr.length) {
            return;
        }
        if (eArr.length == 0) {
            this.zzc = (E[]) new Object[Math.max(i14, 10)];
            return;
        }
        int length = eArr.length;
        while (length < i14) {
            length = zzc(length);
        }
        this.zzc = (E[]) Arrays.copyOf(this.zzc, length);
    }

    private zzmd(E[] eArr, int i14, boolean z14) {
        super(z14);
        this.zzc = eArr;
        this.zzd = i14;
    }

    private final String zzd(int i14) {
        return "Index:" + i14 + ", Size:" + this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e14) {
        zza();
        int i14 = this.zzd;
        E[] eArr = this.zzc;
        if (i14 == eArr.length) {
            this.zzc = (E[]) Arrays.copyOf(this.zzc, zzc(eArr.length));
        }
        E[] eArr2 = this.zzc;
        int i15 = this.zzd;
        this.zzd = i15 + 1;
        eArr2[i15] = e14;
        ((AbstractList) this).modCount++;
        return true;
    }
}
