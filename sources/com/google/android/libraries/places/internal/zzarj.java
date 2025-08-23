package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzarj {
    public static final /* synthetic */ int zza = 0;
    private static final zzaru zzb;

    static {
        int i14 = zzard.zza;
        zzb = new zzarw();
    }

    public static zzaru zzA() {
        return zzb;
    }

    public static boolean zzB(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzC(zzapb zzapbVar, Object obj, Object obj2) {
        if (((zzapl) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzD(zzaru zzaruVar, Object obj, Object obj2) {
        zzapo zzapoVar = (zzapo) obj;
        zzarv zzarvVarZzc = zzapoVar.zzc;
        zzarv zzarvVar = ((zzapo) obj2).zzc;
        if (!zzarv.zza().equals(zzarvVar)) {
            if (zzarv.zza().equals(zzarvVarZzc)) {
                zzarvVarZzc = zzarv.zzc(zzarvVarZzc, zzarvVar);
            } else {
                zzarvVarZzc.zzl(zzarvVar);
            }
        }
        zzapoVar.zzc = zzarvVarZzc;
    }

    public static Object zzE(Object obj, int i14, List list, zzapt zzaptVar, Object obj2, zzaru zzaruVar) {
        if (zzaptVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzaptVar.zza(iIntValue)) {
                    obj2 = zzF(obj, i14, iIntValue, obj2, zzaruVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            Integer num = (Integer) list.get(i16);
            int iIntValue2 = num.intValue();
            if (zzaptVar.zza(iIntValue2)) {
                if (i16 != i15) {
                    list.set(i15, num);
                }
                i15++;
            } else {
                obj2 = zzF(obj, i14, iIntValue2, obj2, zzaruVar);
            }
        }
        if (i15 != size) {
            list.subList(i15, size).clear();
        }
        return obj2;
    }

    public static Object zzF(Object obj, int i14, int i15, Object obj2, zzaru zzaruVar) {
        if (obj2 == null) {
            obj2 = zzaruVar.zzh(obj);
        }
        zzaruVar.zza(obj2, i14, i15);
        return obj2;
    }

    public static void zza(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzC(i14, list, z14);
    }

    public static void zzb(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzB(i14, list, z14);
    }

    public static void zzc(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzy(i14, list, z14);
    }

    public static void zzd(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzz(i14, list, z14);
    }

    public static void zze(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzL(i14, list, z14);
    }

    public static void zzf(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzA(i14, list, z14);
    }

    public static void zzg(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzJ(i14, list, z14);
    }

    public static void zzh(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzw(i14, list, z14);
    }

    public static void zzi(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzH(i14, list, z14);
    }

    public static void zzj(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzK(i14, list, z14);
    }

    public static void zzk(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzx(i14, list, z14);
    }

    public static void zzl(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzI(i14, list, z14);
    }

    public static void zzm(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzD(i14, list, z14);
    }

    public static void zzn(int i14, List list, zzash zzashVar, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzashVar.zzE(i14, list, z14);
    }

    public static int zzo(List list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzaqj)) {
            int iZzA = 0;
            while (i14 < size) {
                iZzA += zzaot.zzA(((Long) list.get(i14)).longValue());
                i14++;
            }
            return iZzA;
        }
        zzaqj zzaqjVar = (zzaqj) list;
        int iZzA2 = 0;
        while (i14 < size) {
            iZzA2 += zzaot.zzA(zzaqjVar.zze(i14));
            i14++;
        }
        return iZzA2;
    }

    public static int zzp(List list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzaqj)) {
            int iZzA = 0;
            while (i14 < size) {
                iZzA += zzaot.zzA(((Long) list.get(i14)).longValue());
                i14++;
            }
            return iZzA;
        }
        zzaqj zzaqjVar = (zzaqj) list;
        int iZzA2 = 0;
        while (i14 < size) {
            iZzA2 += zzaot.zzA(zzaqjVar.zze(i14));
            i14++;
        }
        return iZzA2;
    }

    public static int zzq(List list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzaqj)) {
            int iZzA = 0;
            while (i14 < size) {
                long jLongValue = ((Long) list.get(i14)).longValue();
                iZzA += zzaot.zzA((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i14++;
            }
            return iZzA;
        }
        zzaqj zzaqjVar = (zzaqj) list;
        int iZzA2 = 0;
        while (i14 < size) {
            long jZze = zzaqjVar.zze(i14);
            iZzA2 += zzaot.zzA((jZze >> 63) ^ (jZze + jZze));
            i14++;
        }
        return iZzA2;
    }

    public static int zzr(List list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzapp)) {
            int iZzA = 0;
            while (i14 < size) {
                iZzA += zzaot.zzA(((Integer) list.get(i14)).intValue());
                i14++;
            }
            return iZzA;
        }
        zzapp zzappVar = (zzapp) list;
        int iZzA2 = 0;
        while (i14 < size) {
            iZzA2 += zzaot.zzA(zzappVar.zzf(i14));
            i14++;
        }
        return iZzA2;
    }

    public static int zzs(List list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzapp)) {
            int iZzA = 0;
            while (i14 < size) {
                iZzA += zzaot.zzA(((Integer) list.get(i14)).intValue());
                i14++;
            }
            return iZzA;
        }
        zzapp zzappVar = (zzapp) list;
        int iZzA2 = 0;
        while (i14 < size) {
            iZzA2 += zzaot.zzA(zzappVar.zzf(i14));
            i14++;
        }
        return iZzA2;
    }

    public static int zzt(List list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzapp)) {
            int iZzz = 0;
            while (i14 < size) {
                iZzz += zzaot.zzz(((Integer) list.get(i14)).intValue());
                i14++;
            }
            return iZzz;
        }
        zzapp zzappVar = (zzapp) list;
        int iZzz2 = 0;
        while (i14 < size) {
            iZzz2 += zzaot.zzz(zzappVar.zzf(i14));
            i14++;
        }
        return iZzz2;
    }

    public static int zzu(List list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzapp)) {
            int iZzz = 0;
            while (i14 < size) {
                int iIntValue = ((Integer) list.get(i14)).intValue();
                iZzz += zzaot.zzz((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i14++;
            }
            return iZzz;
        }
        zzapp zzappVar = (zzapp) list;
        int iZzz2 = 0;
        while (i14 < size) {
            int iZzf = zzappVar.zzf(i14);
            iZzz2 += zzaot.zzz((iZzf >> 31) ^ (iZzf + iZzf));
            i14++;
        }
        return iZzz2;
    }

    public static int zzv(List list) {
        return list.size() * 4;
    }

    public static int zzw(int i14, List list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzaot.zzz(i14 << 3) + 4);
    }

    public static int zzx(List list) {
        return list.size() * 8;
    }

    public static int zzy(int i14, List list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzaot.zzz(i14 << 3) + 8);
    }

    public static int zzz(int i14, Object obj, zzarh zzarhVar) {
        int i15 = i14 << 3;
        if (!(obj instanceof zzaqf)) {
            return zzaot.zzz(i15) + zzaot.zzC((zzaqu) obj, zzarhVar);
        }
        int iZzz = zzaot.zzz(i15);
        int iZzb = ((zzaqf) obj).zzb();
        return iZzz + zzaot.zzz(iZzb) + iZzb;
    }
}
