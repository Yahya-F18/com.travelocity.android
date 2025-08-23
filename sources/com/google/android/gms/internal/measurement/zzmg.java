package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzmg {
    private static final zzmu<?, ?> zza = new zzmw();

    public static int zza(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjn.zza(i14, true);
    }

    public static int zzb(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzjn.zzf(i14));
    }

    public static int zzc(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjn.zzb(i14, 0);
    }

    public static int zzd(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjn.zza(i14, 0L);
    }

    public static int zze(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzjn.zzf(i14));
    }

    public static int zzf(int i14, List<Long> list, boolean z14) {
        if (list.size() == 0) {
            return 0;
        }
        return zzf(list) + (list.size() * zzjn.zzf(i14));
    }

    public static int zzg(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzjn.zzf(i14));
    }

    public static int zzh(int i14, List<Long> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzjn.zzf(i14));
    }

    public static int zzi(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzi(list) + (size * zzjn.zzf(i14));
    }

    public static int zzj(int i14, List<Long> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzjn.zzf(i14));
    }

    public static void zzk(int i14, List<Integer> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzk(i14, list, z14);
    }

    public static void zzl(int i14, List<Long> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzl(i14, list, z14);
    }

    public static void zzm(int i14, List<Integer> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzm(i14, list, z14);
    }

    public static void zzn(int i14, List<Long> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzn(i14, list, z14);
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static int zza(int i14, List<zziy> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzf = size * zzjn.zzf(i14);
        for (int i15 = 0; i15 < list.size(); i15++) {
            iZzf += zzjn.zza(list.get(i15));
        }
        return iZzf;
    }

    public static int zzb(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzkh)) {
            int iZza = 0;
            while (i14 < size) {
                iZza += zzjn.zza(list.get(i14).intValue());
                i14++;
            }
            return iZza;
        }
        zzkh zzkhVar = (zzkh) list;
        int iZza2 = 0;
        while (i14 < size) {
            iZza2 += zzjn.zza(zzkhVar.zzb(i14));
            i14++;
        }
        return iZza2;
    }

    public static void zzc(int i14, List<Integer> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzc(i14, list, z14);
    }

    public static void zzd(int i14, List<Integer> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzd(i14, list, z14);
    }

    public static int zze(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzkh)) {
            int iZzc = 0;
            while (i14 < size) {
                iZzc += zzjn.zzc(list.get(i14).intValue());
                i14++;
            }
            return iZzc;
        }
        zzkh zzkhVar = (zzkh) list;
        int iZzc2 = 0;
        while (i14 < size) {
            iZzc2 += zzjn.zzc(zzkhVar.zzb(i14));
            i14++;
        }
        return iZzc2;
    }

    public static int zzf(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlb)) {
            int iZzb = 0;
            while (i14 < size) {
                iZzb += zzjn.zzb(list.get(i14).longValue());
                i14++;
            }
            return iZzb;
        }
        zzlb zzlbVar = (zzlb) list;
        int iZzb2 = 0;
        while (i14 < size) {
            iZzb2 += zzjn.zzb(zzlbVar.zzb(i14));
            i14++;
        }
        return iZzb2;
    }

    public static int zzg(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzkh)) {
            int iZze = 0;
            while (i14 < size) {
                iZze += zzjn.zze(list.get(i14).intValue());
                i14++;
            }
            return iZze;
        }
        zzkh zzkhVar = (zzkh) list;
        int iZze2 = 0;
        while (i14 < size) {
            iZze2 += zzjn.zze(zzkhVar.zzb(i14));
            i14++;
        }
        return iZze2;
    }

    public static int zzh(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlb)) {
            int iZzd = 0;
            while (i14 < size) {
                iZzd += zzjn.zzd(list.get(i14).longValue());
                i14++;
            }
            return iZzd;
        }
        zzlb zzlbVar = (zzlb) list;
        int iZzd2 = 0;
        while (i14 < size) {
            iZzd2 += zzjn.zzd(zzlbVar.zzb(i14));
            i14++;
        }
        return iZzd2;
    }

    public static int zzi(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzkh)) {
            int iZzg = 0;
            while (i14 < size) {
                iZzg += zzjn.zzg(list.get(i14).intValue());
                i14++;
            }
            return iZzg;
        }
        zzkh zzkhVar = (zzkh) list;
        int iZzg2 = 0;
        while (i14 < size) {
            iZzg2 += zzjn.zzg(zzkhVar.zzb(i14));
            i14++;
        }
        return iZzg2;
    }

    public static int zzj(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzlb)) {
            int iZze = 0;
            while (i14 < size) {
                iZze += zzjn.zze(list.get(i14).longValue());
                i14++;
            }
            return iZze;
        }
        zzlb zzlbVar = (zzlb) list;
        int iZze2 = 0;
        while (i14 < size) {
            iZze2 += zzjn.zze(zzlbVar.zzb(i14));
            i14++;
        }
        return iZze2;
    }

    public static int zza(int i14, List<zzlm> list, zzme<?> zzmeVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZza = 0;
        for (int i15 = 0; i15 < size; i15++) {
            iZza += zzjn.zza(i14, list.get(i15), zzmeVar);
        }
        return iZza;
    }

    public static int zzb(int i14, List<?> list, zzme<?> zzmeVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzf = zzjn.zzf(i14) * size;
        for (int i15 = 0; i15 < size; i15++) {
            Object obj = list.get(i15);
            if (obj instanceof zzku) {
                iZza = zzjn.zza((zzku) obj);
            } else {
                iZza = zzjn.zza((zzlm) obj, zzmeVar);
            }
            iZzf += iZza;
        }
        return iZzf;
    }

    public static void zze(int i14, List<Long> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zze(i14, list, z14);
    }

    public static void zzf(int i14, List<Float> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzf(i14, list, z14);
    }

    public static void zzg(int i14, List<Integer> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzg(i14, list, z14);
    }

    public static void zzh(int i14, List<Long> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzh(i14, list, z14);
    }

    public static void zzi(int i14, List<Integer> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzi(i14, list, z14);
    }

    public static void zzj(int i14, List<Long> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzj(i14, list, z14);
    }

    public static int zza(int i14, Object obj, zzme<?> zzmeVar) {
        if (obj instanceof zzku) {
            return zzjn.zzb(i14, (zzku) obj);
        }
        return zzjn.zzb(i14, (zzlm) obj, zzmeVar);
    }

    public static zzmu<?, ?> zza() {
        return zza;
    }

    public static <UT, UB> UB zza(Object obj, int i14, List<Integer> list, zzkl zzklVar, UB ub4, zzmu<UT, UB> zzmuVar) {
        if (zzklVar == null) {
            return ub4;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i15 = 0;
            for (int i16 = 0; i16 < size; i16++) {
                Integer num = list.get(i16);
                int iIntValue = num.intValue();
                if (zzklVar.zza(iIntValue)) {
                    if (i16 != i15) {
                        list.set(i15, num);
                    }
                    i15++;
                } else {
                    ub4 = (UB) zza(obj, i14, iIntValue, ub4, zzmuVar);
                }
            }
            if (i15 != size) {
                list.subList(i15, size).clear();
            }
            return ub4;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (!zzklVar.zza(iIntValue2)) {
                ub4 = (UB) zza(obj, i14, iIntValue2, ub4, zzmuVar);
                it.remove();
            }
        }
        return ub4;
    }

    public static int zzb(int i14, List<?> list) {
        int iZza;
        int iZza2;
        int size = list.size();
        int i15 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzf = zzjn.zzf(i14) * size;
        if (!(list instanceof zzkx)) {
            while (i15 < size) {
                Object obj = list.get(i15);
                if (obj instanceof zziy) {
                    iZza = zzjn.zza((zziy) obj);
                } else {
                    iZza = zzjn.zza((String) obj);
                }
                iZzf += iZza;
                i15++;
            }
            return iZzf;
        }
        zzkx zzkxVar = (zzkx) list;
        while (i15 < size) {
            Object objZza = zzkxVar.zza(i15);
            if (objZza instanceof zziy) {
                iZza2 = zzjn.zza((zziy) objZza);
            } else {
                iZza2 = zzjn.zza((String) objZza);
            }
            iZzf += iZza2;
            i15++;
        }
        return iZzf;
    }

    public static <UT, UB> UB zza(Object obj, int i14, int i15, UB ub4, zzmu<UT, UB> zzmuVar) {
        if (ub4 == null) {
            ub4 = zzmuVar.zzc(obj);
        }
        zzmuVar.zzb(ub4, i14, i15);
        return ub4;
    }

    public static void zzb(int i14, List<Double> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i14, list, z14);
    }

    public static <T, FT extends zzjy<FT>> void zza(zzjv<FT> zzjvVar, T t14, T t15) {
        zzjw<T> zzjwVarZza = zzjvVar.zza(t15);
        if (zzjwVarZza.zza.isEmpty()) {
            return;
        }
        zzjvVar.zzb(t14).zza((zzjw) zzjwVarZza);
    }

    public static void zzb(int i14, List<?> list, zznl zznlVar, zzme<?> zzmeVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i14, list, (zzme) zzmeVar);
    }

    public static void zzb(int i14, List<String> list, zznl zznlVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zzb(i14, list);
    }

    public static <T> void zza(zzlj zzljVar, T t14, T t15, long j14) {
        zzmz.zza(t14, j14, zzljVar.zza(zzmz.zze(t14, j14), zzmz.zze(t15, j14)));
    }

    public static <T, UT, UB> void zza(zzmu<UT, UB> zzmuVar, T t14, T t15) {
        zzmuVar.zzc(t14, zzmuVar.zza(zzmuVar.zzd(t14), zzmuVar.zzd(t15)));
    }

    public static void zza(Class<?> cls) {
        zzkg.class.isAssignableFrom(cls);
    }

    public static void zza(int i14, List<Boolean> list, zznl zznlVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i14, list, z14);
    }

    public static void zza(int i14, List<zziy> list, zznl zznlVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i14, list);
    }

    public static void zza(int i14, List<?> list, zznl zznlVar, zzme<?> zzmeVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznlVar.zza(i14, list, (zzme) zzmeVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
