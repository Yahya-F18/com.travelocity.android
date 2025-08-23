package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzkc extends zzis<Float> implements zzkm<Float>, zzly, RandomAccess {
    private static final float[] zza;
    private float[] zzb;
    private int zzc;

    static {
        float[] fArr = new float[0];
        zza = fArr;
        new zzkc(fArr, 0, false);
    }

    public zzkc() {
        this(zza, 0, true);
    }

    private static int zzd(int i14) {
        return Math.max(((i14 * 3) / 2) + 1, 10);
    }

    private final String zze(int i14) {
        return "Index:" + i14 + ", Size:" + this.zzc;
    }

    private final void zzf(int i14) {
        if (i14 < 0 || i14 >= this.zzc) {
            throw new IndexOutOfBoundsException(zze(i14));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i14, Object obj) {
        int i15;
        float fFloatValue = ((Float) obj).floatValue();
        zza();
        if (i14 < 0 || i14 > (i15 = this.zzc)) {
            throw new IndexOutOfBoundsException(zze(i14));
        }
        float[] fArr = this.zzb;
        if (i15 < fArr.length) {
            System.arraycopy(fArr, i14, fArr, i14 + 1, i15 - i14);
        } else {
            float[] fArr2 = new float[zzd(fArr.length)];
            System.arraycopy(this.zzb, 0, fArr2, 0, i14);
            System.arraycopy(this.zzb, i14, fArr2, i14 + 1, this.zzc - i14);
            this.zzb = fArr2;
        }
        this.zzb[i14] = fFloatValue;
        this.zzc++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        zza();
        zzkj.zza(collection);
        if (!(collection instanceof zzkc)) {
            return super.addAll(collection);
        }
        zzkc zzkcVar = (zzkc) collection;
        int i14 = zzkcVar.zzc;
        if (i14 == 0) {
            return false;
        }
        int i15 = this.zzc;
        if (Integer.MAX_VALUE - i15 < i14) {
            throw new OutOfMemoryError();
        }
        int i16 = i15 + i14;
        float[] fArr = this.zzb;
        if (i16 > fArr.length) {
            this.zzb = Arrays.copyOf(fArr, i16);
        }
        System.arraycopy(zzkcVar.zzb, 0, this.zzb, this.zzc, zzkcVar.zzc);
        this.zzc = i16;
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
        if (!(obj instanceof zzkc)) {
            return super.equals(obj);
        }
        zzkc zzkcVar = (zzkc) obj;
        if (this.zzc != zzkcVar.zzc) {
            return false;
        }
        float[] fArr = zzkcVar.zzb;
        for (int i14 = 0; i14 < this.zzc; i14++) {
            if (Float.floatToIntBits(this.zzb[i14]) != Float.floatToIntBits(fArr[i14])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i14) {
        return Float.valueOf(zzb(i14));
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i14 = 0; i14 < this.zzc; i14++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.zzb[i14]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.zzb[i14] == fFloatValue) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i14) {
        zza();
        zzf(i14);
        float[] fArr = this.zzb;
        float f14 = fArr[i14];
        if (i14 < this.zzc - 1) {
            System.arraycopy(fArr, i14 + 1, fArr, i14, (r2 - i14) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f14);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i14, int i15) {
        zza();
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.zzb;
        System.arraycopy(fArr, i15, fArr, i14, this.zzc - i15);
        this.zzc -= i15 - i14;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i14, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        zza();
        zzf(i14);
        float[] fArr = this.zzb;
        float f14 = fArr[i14];
        fArr[i14] = fFloatValue;
        return Float.valueOf(f14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkm
    public final /* synthetic */ zzkm<Float> zza(int i14) {
        if (i14 >= this.zzc) {
            return new zzkc(i14 == 0 ? zza : Arrays.copyOf(this.zzb, i14), this.zzc, true);
        }
        throw new IllegalArgumentException();
    }

    public final float zzb(int i14) {
        zzf(i14);
        return this.zzb[i14];
    }

    public final void zzc(int i14) {
        float[] fArr = this.zzb;
        if (i14 <= fArr.length) {
            return;
        }
        if (fArr.length == 0) {
            this.zzb = new float[Math.max(i14, 10)];
            return;
        }
        int length = fArr.length;
        while (length < i14) {
            length = zzd(length);
        }
        this.zzb = Arrays.copyOf(this.zzb, length);
    }

    private zzkc(float[] fArr, int i14, boolean z14) {
        super(z14);
        this.zzb = fArr;
        this.zzc = i14;
    }

    public final void zza(float f14) {
        zza();
        int i14 = this.zzc;
        float[] fArr = this.zzb;
        if (i14 == fArr.length) {
            float[] fArr2 = new float[zzd(fArr.length)];
            System.arraycopy(this.zzb, 0, fArr2, 0, this.zzc);
            this.zzb = fArr2;
        }
        float[] fArr3 = this.zzb;
        int i15 = this.zzc;
        this.zzc = i15 + 1;
        fArr3[i15] = f14;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zza(((Float) obj).floatValue());
        return true;
    }
}
