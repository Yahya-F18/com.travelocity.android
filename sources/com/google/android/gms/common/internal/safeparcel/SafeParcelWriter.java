package com.google.android.gms.common.internal.safeparcel;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.NonNull;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int beginObjectHeader(@NonNull Parcel parcel) {
        return zza(parcel, 20293);
    }

    public static void finishObjectHeader(@NonNull Parcel parcel, int i14) {
        zzb(parcel, i14);
    }

    public static void writeBigDecimal(@NonNull Parcel parcel, int i14, @NonNull BigDecimal bigDecimal, boolean z14) {
        if (bigDecimal == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            zzb(parcel, iZza);
        }
    }

    public static void writeBigDecimalArray(@NonNull Parcel parcel, int i14, @NonNull BigDecimal[] bigDecimalArr, boolean z14) {
        if (bigDecimalArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int length = bigDecimalArr.length;
        parcel.writeInt(length);
        for (int i15 = 0; i15 < length; i15++) {
            parcel.writeByteArray(bigDecimalArr[i15].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i15].scale());
        }
        zzb(parcel, iZza);
    }

    public static void writeBigInteger(@NonNull Parcel parcel, int i14, @NonNull BigInteger bigInteger, boolean z14) {
        if (bigInteger == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeByteArray(bigInteger.toByteArray());
            zzb(parcel, iZza);
        }
    }

    public static void writeBigIntegerArray(@NonNull Parcel parcel, int i14, @NonNull BigInteger[] bigIntegerArr, boolean z14) {
        if (bigIntegerArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        parcel.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            parcel.writeByteArray(bigInteger.toByteArray());
        }
        zzb(parcel, iZza);
    }

    public static void writeBoolean(@NonNull Parcel parcel, int i14, boolean z14) {
        zzc(parcel, i14, 4);
        parcel.writeInt(z14 ? 1 : 0);
    }

    public static void writeBooleanArray(@NonNull Parcel parcel, int i14, @NonNull boolean[] zArr, boolean z14) {
        if (zArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeBooleanArray(zArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeBooleanList(@NonNull Parcel parcel, int i14, @NonNull List<Boolean> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = list.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(list.get(i15).booleanValue() ? 1 : 0);
        }
        zzb(parcel, iZza);
    }

    public static void writeBooleanObject(@NonNull Parcel parcel, int i14, @NonNull Boolean bool, boolean z14) {
        if (bool != null) {
            zzc(parcel, i14, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z14) {
            zzc(parcel, i14, 0);
        }
    }

    public static void writeBundle(@NonNull Parcel parcel, int i14, @NonNull Bundle bundle, boolean z14) {
        if (bundle == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeBundle(bundle);
            zzb(parcel, iZza);
        }
    }

    public static void writeByte(@NonNull Parcel parcel, int i14, byte b14) {
        zzc(parcel, i14, 4);
        parcel.writeInt(b14);
    }

    public static void writeByteArray(@NonNull Parcel parcel, int i14, @NonNull byte[] bArr, boolean z14) {
        if (bArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeByteArray(bArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeByteArrayArray(@NonNull Parcel parcel, int i14, @NonNull byte[][] bArr, boolean z14) {
        if (bArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        zzb(parcel, iZza);
    }

    public static void writeByteArraySparseArray(@NonNull Parcel parcel, int i14, @NonNull SparseArray<byte[]> sparseArray, boolean z14) {
        if (sparseArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseArray.keyAt(i15));
            parcel.writeByteArray(sparseArray.valueAt(i15));
        }
        zzb(parcel, iZza);
    }

    public static void writeChar(@NonNull Parcel parcel, int i14, char c14) {
        zzc(parcel, i14, 4);
        parcel.writeInt(c14);
    }

    public static void writeCharArray(@NonNull Parcel parcel, int i14, @NonNull char[] cArr, boolean z14) {
        if (cArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeCharArray(cArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeDouble(@NonNull Parcel parcel, int i14, double d14) {
        zzc(parcel, i14, 8);
        parcel.writeDouble(d14);
    }

    public static void writeDoubleArray(@NonNull Parcel parcel, int i14, @NonNull double[] dArr, boolean z14) {
        if (dArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeDoubleArray(dArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeDoubleList(@NonNull Parcel parcel, int i14, @NonNull List<Double> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = list.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeDouble(list.get(i15).doubleValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeDoubleObject(@NonNull Parcel parcel, int i14, @NonNull Double d14, boolean z14) {
        if (d14 != null) {
            zzc(parcel, i14, 8);
            parcel.writeDouble(d14.doubleValue());
        } else if (z14) {
            zzc(parcel, i14, 0);
        }
    }

    public static void writeDoubleSparseArray(@NonNull Parcel parcel, int i14, @NonNull SparseArray<Double> sparseArray, boolean z14) {
        if (sparseArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseArray.keyAt(i15));
            parcel.writeDouble(sparseArray.valueAt(i15).doubleValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeFloat(@NonNull Parcel parcel, int i14, float f14) {
        zzc(parcel, i14, 4);
        parcel.writeFloat(f14);
    }

    public static void writeFloatArray(@NonNull Parcel parcel, int i14, @NonNull float[] fArr, boolean z14) {
        if (fArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeFloatArray(fArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeFloatList(@NonNull Parcel parcel, int i14, @NonNull List<Float> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = list.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeFloat(list.get(i15).floatValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeFloatObject(@NonNull Parcel parcel, int i14, @NonNull Float f14, boolean z14) {
        if (f14 != null) {
            zzc(parcel, i14, 4);
            parcel.writeFloat(f14.floatValue());
        } else if (z14) {
            zzc(parcel, i14, 0);
        }
    }

    public static void writeFloatSparseArray(@NonNull Parcel parcel, int i14, @NonNull SparseArray<Float> sparseArray, boolean z14) {
        if (sparseArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseArray.keyAt(i15));
            parcel.writeFloat(sparseArray.valueAt(i15).floatValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeIBinder(@NonNull Parcel parcel, int i14, @NonNull IBinder iBinder, boolean z14) {
        if (iBinder == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeStrongBinder(iBinder);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderArray(@NonNull Parcel parcel, int i14, @NonNull IBinder[] iBinderArr, boolean z14) {
        if (iBinderArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeBinderArray(iBinderArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderList(@NonNull Parcel parcel, int i14, @NonNull List<IBinder> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeBinderList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderSparseArray(@NonNull Parcel parcel, int i14, @NonNull SparseArray<IBinder> sparseArray, boolean z14) {
        if (sparseArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseArray.keyAt(i15));
            parcel.writeStrongBinder(sparseArray.valueAt(i15));
        }
        zzb(parcel, iZza);
    }

    public static void writeInt(@NonNull Parcel parcel, int i14, int i15) {
        zzc(parcel, i14, 4);
        parcel.writeInt(i15);
    }

    public static void writeIntArray(@NonNull Parcel parcel, int i14, @NonNull int[] iArr, boolean z14) {
        if (iArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeIntArray(iArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeIntegerList(@NonNull Parcel parcel, int i14, @NonNull List<Integer> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = list.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(list.get(i15).intValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeIntegerObject(@NonNull Parcel parcel, int i14, @NonNull Integer num, boolean z14) {
        if (num != null) {
            zzc(parcel, i14, 4);
            parcel.writeInt(num.intValue());
        } else if (z14) {
            zzc(parcel, i14, 0);
        }
    }

    public static void writeList(@NonNull Parcel parcel, int i14, @NonNull List list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeLong(@NonNull Parcel parcel, int i14, long j14) {
        zzc(parcel, i14, 8);
        parcel.writeLong(j14);
    }

    public static void writeLongArray(@NonNull Parcel parcel, int i14, @NonNull long[] jArr, boolean z14) {
        if (jArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeLongArray(jArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeLongList(@NonNull Parcel parcel, int i14, @NonNull List<Long> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = list.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeLong(list.get(i15).longValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeLongObject(@NonNull Parcel parcel, int i14, @NonNull Long l14, boolean z14) {
        if (l14 != null) {
            zzc(parcel, i14, 8);
            parcel.writeLong(l14.longValue());
        } else if (z14) {
            zzc(parcel, i14, 0);
        }
    }

    public static void writeParcel(@NonNull Parcel parcel, int i14, @NonNull Parcel parcel2, boolean z14) {
        if (parcel2 == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            zzb(parcel, iZza);
        }
    }

    public static void writeParcelArray(@NonNull Parcel parcel, int i14, @NonNull Parcel[] parcelArr, boolean z14) {
        if (parcelArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        parcel.writeInt(parcelArr.length);
        for (Parcel parcel2 : parcelArr) {
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelList(@NonNull Parcel parcel, int i14, @NonNull List<Parcel> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = list.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            Parcel parcel2 = list.get(i15);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelSparseArray(@NonNull Parcel parcel, int i14, @NonNull SparseArray<Parcel> sparseArray, boolean z14) {
        if (sparseArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseArray.keyAt(i15));
            Parcel parcelValueAt = sparseArray.valueAt(i15);
            if (parcelValueAt != null) {
                parcel.writeInt(parcelValueAt.dataSize());
                parcel.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelable(@NonNull Parcel parcel, int i14, @NonNull Parcelable parcelable, int i15, boolean z14) {
        if (parcelable == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcelable.writeToParcel(parcel, i15);
            zzb(parcel, iZza);
        }
    }

    public static void writePendingIntent(@NonNull Parcel parcel, int i14, @NonNull PendingIntent pendingIntent, boolean z14) {
        if (pendingIntent == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            PendingIntent.writePendingIntentOrNullToParcel(pendingIntent, parcel);
            zzb(parcel, iZza);
        }
    }

    public static void writeShort(@NonNull Parcel parcel, int i14, short s14) {
        zzc(parcel, i14, 4);
        parcel.writeInt(s14);
    }

    public static void writeSparseBooleanArray(@NonNull Parcel parcel, int i14, @NonNull SparseBooleanArray sparseBooleanArray, boolean z14) {
        if (sparseBooleanArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeSparseBooleanArray(sparseBooleanArray);
            zzb(parcel, iZza);
        }
    }

    public static void writeSparseIntArray(@NonNull Parcel parcel, int i14, @NonNull SparseIntArray sparseIntArray, boolean z14) {
        if (sparseIntArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseIntArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseIntArray.keyAt(i15));
            parcel.writeInt(sparseIntArray.valueAt(i15));
        }
        zzb(parcel, iZza);
    }

    public static void writeSparseLongArray(@NonNull Parcel parcel, int i14, @NonNull SparseLongArray sparseLongArray, boolean z14) {
        if (sparseLongArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseLongArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseLongArray.keyAt(i15));
            parcel.writeLong(sparseLongArray.valueAt(i15));
        }
        zzb(parcel, iZza);
    }

    public static void writeString(@NonNull Parcel parcel, int i14, @NonNull String str, boolean z14) {
        if (str == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeString(str);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringArray(@NonNull Parcel parcel, int i14, @NonNull String[] strArr, boolean z14) {
        if (strArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeStringArray(strArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringList(@NonNull Parcel parcel, int i14, @NonNull List<String> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
            }
        } else {
            int iZza = zza(parcel, i14);
            parcel.writeStringList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringSparseArray(@NonNull Parcel parcel, int i14, @NonNull SparseArray<String> sparseArray, boolean z14) {
        if (sparseArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseArray.keyAt(i15));
            parcel.writeString(sparseArray.valueAt(i15));
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedArray(@NonNull Parcel parcel, int i14, @NonNull T[] tArr, int i15, boolean z14) {
        if (tArr == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        parcel.writeInt(tArr.length);
        for (T t14 : tArr) {
            if (t14 == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, t14, i15);
            }
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedList(@NonNull Parcel parcel, int i14, @NonNull List<T> list, boolean z14) {
        if (list == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = list.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            T t14 = list.get(i15);
            if (t14 == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, t14, 0);
            }
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedSparseArray(@NonNull Parcel parcel, int i14, @NonNull SparseArray<T> sparseArray, boolean z14) {
        if (sparseArray == null) {
            if (z14) {
                zzc(parcel, i14, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i14);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeInt(sparseArray.keyAt(i15));
            T tValueAt = sparseArray.valueAt(i15);
            if (tValueAt == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, tValueAt, 0);
            }
        }
        zzb(parcel, iZza);
    }

    private static int zza(Parcel parcel, int i14) {
        parcel.writeInt(i14 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void zzb(Parcel parcel, int i14) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i14 - 4);
        parcel.writeInt(iDataPosition - i14);
        parcel.setDataPosition(iDataPosition);
    }

    private static void zzc(Parcel parcel, int i14, int i15) {
        parcel.writeInt(i14 | (i15 << 16));
    }

    private static void zzd(Parcel parcel, Parcelable parcelable, int i14) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i14);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
