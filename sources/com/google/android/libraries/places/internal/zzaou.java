package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaou implements zzash {
    private final zzaot zza;

    private zzaou(zzaot zzaotVar) {
        byte[] bArr = zzapy.zzb;
        this.zza = zzaotVar;
        zzaotVar.zze = this;
    }

    public static zzaou zza(zzaot zzaotVar) {
        zzaou zzaouVar = zzaotVar.zze;
        return zzaouVar != null ? zzaouVar : new zzaou(zzaotVar);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzA(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaqj)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzi(i14, ((Long) list.get(i15)).longValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                ((Long) list.get(i17)).getClass();
                i16 += 8;
            }
            this.zza.zzr(i16);
            while (i15 < list.size()) {
                this.zza.zzu(((Long) list.get(i15)).longValue());
                i15++;
            }
            return;
        }
        zzaqj zzaqjVar = (zzaqj) list;
        if (!z14) {
            while (i15 < zzaqjVar.size()) {
                this.zza.zzi(i14, zzaqjVar.zze(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < zzaqjVar.size(); i19++) {
            zzaqjVar.zze(i19);
            i18 += 8;
        }
        this.zza.zzr(i18);
        while (i15 < zzaqjVar.size()) {
            this.zza.zzu(zzaqjVar.zze(i15));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzB(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaph)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzM(i14, Float.floatToRawIntBits(((Float) list.get(i15)).floatValue()));
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                ((Float) list.get(i17)).getClass();
                i16 += 4;
            }
            this.zza.zzr(i16);
            while (i15 < list.size()) {
                this.zza.zzs(Float.floatToRawIntBits(((Float) list.get(i15)).floatValue()));
                i15++;
            }
            return;
        }
        zzaph zzaphVar = (zzaph) list;
        if (!z14) {
            while (i15 < zzaphVar.size()) {
                this.zza.zzM(i14, Float.floatToRawIntBits(zzaphVar.zze(i15)));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < zzaphVar.size(); i19++) {
            zzaphVar.zze(i19);
            i18 += 4;
        }
        this.zza.zzr(i18);
        while (i15 < zzaphVar.size()) {
            this.zza.zzs(Float.floatToRawIntBits(zzaphVar.zze(i15)));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzC(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaov)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzi(i14, Double.doubleToRawLongBits(((Double) list.get(i15)).doubleValue()));
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                ((Double) list.get(i17)).getClass();
                i16 += 8;
            }
            this.zza.zzr(i16);
            while (i15 < list.size()) {
                this.zza.zzu(Double.doubleToRawLongBits(((Double) list.get(i15)).doubleValue()));
                i15++;
            }
            return;
        }
        zzaov zzaovVar = (zzaov) list;
        if (!z14) {
            while (i15 < zzaovVar.size()) {
                this.zza.zzi(i14, Double.doubleToRawLongBits(zzaovVar.zze(i15)));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < zzaovVar.size(); i19++) {
            zzaovVar.zze(i19);
            i18 += 8;
        }
        this.zza.zzr(i18);
        while (i15 < zzaovVar.size()) {
            this.zza.zzu(Double.doubleToRawLongBits(zzaovVar.zze(i15)));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzD(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzapp)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzK(i14, ((Integer) list.get(i15)).intValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int iZzA = 0;
            for (int i16 = 0; i16 < list.size(); i16++) {
                iZzA += zzaot.zzA(((Integer) list.get(i16)).intValue());
            }
            this.zza.zzr(iZzA);
            while (i15 < list.size()) {
                this.zza.zzq(((Integer) list.get(i15)).intValue());
                i15++;
            }
            return;
        }
        zzapp zzappVar = (zzapp) list;
        if (!z14) {
            while (i15 < zzappVar.size()) {
                this.zza.zzK(i14, zzappVar.zzf(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int iZzA2 = 0;
        for (int i17 = 0; i17 < zzappVar.size(); i17++) {
            iZzA2 += zzaot.zzA(zzappVar.zzf(i17));
        }
        this.zza.zzr(iZzA2);
        while (i15 < zzappVar.size()) {
            this.zza.zzq(zzappVar.zzf(i15));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzE(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaoc)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzj(i14, ((Boolean) list.get(i15)).booleanValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                ((Boolean) list.get(i17)).getClass();
                i16++;
            }
            this.zza.zzr(i16);
            while (i15 < list.size()) {
                this.zza.zzp(((Boolean) list.get(i15)).booleanValue() ? (byte) 1 : (byte) 0);
                i15++;
            }
            return;
        }
        zzaoc zzaocVar = (zzaoc) list;
        if (!z14) {
            while (i15 < zzaocVar.size()) {
                this.zza.zzj(i14, zzaocVar.zze(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < zzaocVar.size(); i19++) {
            zzaocVar.zze(i19);
            i18++;
        }
        this.zza.zzr(i18);
        while (i15 < zzaocVar.size()) {
            this.zza.zzp(zzaocVar.zze(i15) ? (byte) 1 : (byte) 0);
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzF(int i14, List list) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaqg)) {
            while (i15 < list.size()) {
                this.zza.zzk(i14, (String) list.get(i15));
                i15++;
            }
            return;
        }
        zzaqg zzaqgVar = (zzaqg) list;
        while (i15 < list.size()) {
            Object objZzc = zzaqgVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzk(i14, (String) objZzc);
            } else {
                this.zza.zzl(i14, (zzaok) objZzc);
            }
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzG(int i14, List list) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            this.zza.zzl(i14, (zzaok) list.get(i15));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzH(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzapp)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzL(i14, ((Integer) list.get(i15)).intValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int iZzz = 0;
            for (int i16 = 0; i16 < list.size(); i16++) {
                iZzz += zzaot.zzz(((Integer) list.get(i16)).intValue());
            }
            this.zza.zzr(iZzz);
            while (i15 < list.size()) {
                this.zza.zzr(((Integer) list.get(i15)).intValue());
                i15++;
            }
            return;
        }
        zzapp zzappVar = (zzapp) list;
        if (!z14) {
            while (i15 < zzappVar.size()) {
                this.zza.zzL(i14, zzappVar.zzf(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int iZzz2 = 0;
        for (int i17 = 0; i17 < zzappVar.size(); i17++) {
            iZzz2 += zzaot.zzz(zzappVar.zzf(i17));
        }
        this.zza.zzr(iZzz2);
        while (i15 < zzappVar.size()) {
            this.zza.zzr(zzappVar.zzf(i15));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzI(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzapp)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzM(i14, ((Integer) list.get(i15)).intValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                ((Integer) list.get(i17)).getClass();
                i16 += 4;
            }
            this.zza.zzr(i16);
            while (i15 < list.size()) {
                this.zza.zzs(((Integer) list.get(i15)).intValue());
                i15++;
            }
            return;
        }
        zzapp zzappVar = (zzapp) list;
        if (!z14) {
            while (i15 < zzappVar.size()) {
                this.zza.zzM(i14, zzappVar.zzf(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < zzappVar.size(); i19++) {
            zzappVar.zzf(i19);
            i18 += 4;
        }
        this.zza.zzr(i18);
        while (i15 < zzappVar.size()) {
            this.zza.zzs(zzappVar.zzf(i15));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzJ(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaqj)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzi(i14, ((Long) list.get(i15)).longValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                ((Long) list.get(i17)).getClass();
                i16 += 8;
            }
            this.zza.zzr(i16);
            while (i15 < list.size()) {
                this.zza.zzu(((Long) list.get(i15)).longValue());
                i15++;
            }
            return;
        }
        zzaqj zzaqjVar = (zzaqj) list;
        if (!z14) {
            while (i15 < zzaqjVar.size()) {
                this.zza.zzi(i14, zzaqjVar.zze(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < zzaqjVar.size(); i19++) {
            zzaqjVar.zze(i19);
            i18 += 8;
        }
        this.zza.zzr(i18);
        while (i15 < zzaqjVar.size()) {
            this.zza.zzu(zzaqjVar.zze(i15));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzK(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzapp)) {
            if (!z14) {
                while (i15 < list.size()) {
                    zzaot zzaotVar = this.zza;
                    int iIntValue = ((Integer) list.get(i15)).intValue();
                    zzaotVar.zzL(i14, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int iZzz = 0;
            for (int i16 = 0; i16 < list.size(); i16++) {
                int iIntValue2 = ((Integer) list.get(i16)).intValue();
                iZzz += zzaot.zzz((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.zza.zzr(iZzz);
            while (i15 < list.size()) {
                zzaot zzaotVar2 = this.zza;
                int iIntValue3 = ((Integer) list.get(i15)).intValue();
                zzaotVar2.zzr((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i15++;
            }
            return;
        }
        zzapp zzappVar = (zzapp) list;
        if (!z14) {
            while (i15 < zzappVar.size()) {
                zzaot zzaotVar3 = this.zza;
                int iZzf = zzappVar.zzf(i15);
                zzaotVar3.zzL(i14, (iZzf >> 31) ^ (iZzf + iZzf));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int iZzz2 = 0;
        for (int i17 = 0; i17 < zzappVar.size(); i17++) {
            int iZzf2 = zzappVar.zzf(i17);
            iZzz2 += zzaot.zzz((iZzf2 >> 31) ^ (iZzf2 + iZzf2));
        }
        this.zza.zzr(iZzz2);
        while (i15 < zzappVar.size()) {
            zzaot zzaotVar4 = this.zza;
            int iZzf3 = zzappVar.zzf(i15);
            zzaotVar4.zzr((iZzf3 >> 31) ^ (iZzf3 + iZzf3));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzL(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaqj)) {
            if (!z14) {
                while (i15 < list.size()) {
                    zzaot zzaotVar = this.zza;
                    long jLongValue = ((Long) list.get(i15)).longValue();
                    zzaotVar.zzN(i14, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int iZzA = 0;
            for (int i16 = 0; i16 < list.size(); i16++) {
                long jLongValue2 = ((Long) list.get(i16)).longValue();
                iZzA += zzaot.zzA((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.zza.zzr(iZzA);
            while (i15 < list.size()) {
                zzaot zzaotVar2 = this.zza;
                long jLongValue3 = ((Long) list.get(i15)).longValue();
                zzaotVar2.zzt((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i15++;
            }
            return;
        }
        zzaqj zzaqjVar = (zzaqj) list;
        if (!z14) {
            while (i15 < zzaqjVar.size()) {
                zzaot zzaotVar3 = this.zza;
                long jZze = zzaqjVar.zze(i15);
                zzaotVar3.zzN(i14, (jZze >> 63) ^ (jZze + jZze));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int iZzA2 = 0;
        for (int i17 = 0; i17 < zzaqjVar.size(); i17++) {
            long jZze2 = zzaqjVar.zze(i17);
            iZzA2 += zzaot.zzA((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        this.zza.zzr(iZzA2);
        while (i15 < zzaqjVar.size()) {
            zzaot zzaotVar4 = this.zza;
            long jZze3 = zzaqjVar.zze(i15);
            zzaotVar4.zzt((jZze3 >> 63) ^ (jZze3 + jZze3));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzb(int i14, int i15) throws IOException {
        this.zza.zzM(i14, i15);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzc(int i14, long j14) throws IOException {
        this.zza.zzN(i14, j14);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzd(int i14, long j14) throws IOException {
        this.zza.zzi(i14, j14);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zze(int i14, float f14) throws IOException {
        this.zza.zzM(i14, Float.floatToRawIntBits(f14));
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzf(int i14, double d14) throws IOException {
        this.zza.zzi(i14, Double.doubleToRawLongBits(d14));
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzg(int i14, int i15) throws IOException {
        this.zza.zzK(i14, i15);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzh(int i14, long j14) throws IOException {
        this.zza.zzN(i14, j14);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzi(int i14, int i15) throws IOException {
        this.zza.zzK(i14, i15);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzj(int i14, long j14) throws IOException {
        this.zza.zzi(i14, j14);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzk(int i14, int i15) throws IOException {
        this.zza.zzM(i14, i15);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzl(int i14, boolean z14) throws IOException {
        this.zza.zzj(i14, z14);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzm(int i14, String str) throws IOException {
        this.zza.zzk(i14, str);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzn(int i14, zzaok zzaokVar) throws IOException {
        this.zza.zzl(i14, zzaokVar);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzo(int i14, int i15) throws IOException {
        this.zza.zzL(i14, i15);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzp(int i14, int i15) throws IOException {
        zzaot zzaotVar = this.zza;
        zzaotVar.zzL(i14, (i15 >> 31) ^ (i15 + i15));
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzq(int i14, long j14) throws IOException {
        zzaot zzaotVar = this.zza;
        zzaotVar.zzN(i14, (j14 >> 63) ^ (j14 + j14));
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzr(int i14, Object obj, zzarh zzarhVar) throws IOException {
        this.zza.zzm(i14, (zzaqu) obj, zzarhVar);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzs(int i14, Object obj, zzarh zzarhVar) throws IOException {
        zzaot zzaotVar = this.zza;
        zzaotVar.zzJ(i14, 3);
        zzarhVar.zzf((zzaqu) obj, zzaotVar.zze);
        zzaotVar.zzJ(i14, 4);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    @Deprecated
    public final void zzt(int i14) throws IOException {
        this.zza.zzJ(i14, 3);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    @Deprecated
    public final void zzu(int i14) throws IOException {
        this.zza.zzJ(i14, 4);
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzv(int i14, Object obj) throws IOException {
        boolean z14 = obj instanceof zzaok;
        zzaot zzaotVar = this.zza;
        if (z14) {
            zzaotVar.zzo(i14, (zzaok) obj);
        } else {
            zzaotVar.zzn(i14, (zzaqu) obj);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzw(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzapp)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzK(i14, ((Integer) list.get(i15)).intValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int iZzA = 0;
            for (int i16 = 0; i16 < list.size(); i16++) {
                iZzA += zzaot.zzA(((Integer) list.get(i16)).intValue());
            }
            this.zza.zzr(iZzA);
            while (i15 < list.size()) {
                this.zza.zzq(((Integer) list.get(i15)).intValue());
                i15++;
            }
            return;
        }
        zzapp zzappVar = (zzapp) list;
        if (!z14) {
            while (i15 < zzappVar.size()) {
                this.zza.zzK(i14, zzappVar.zzf(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int iZzA2 = 0;
        for (int i17 = 0; i17 < zzappVar.size(); i17++) {
            iZzA2 += zzaot.zzA(zzappVar.zzf(i17));
        }
        this.zza.zzr(iZzA2);
        while (i15 < zzappVar.size()) {
            this.zza.zzq(zzappVar.zzf(i15));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzx(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzapp)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzM(i14, ((Integer) list.get(i15)).intValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                ((Integer) list.get(i17)).getClass();
                i16 += 4;
            }
            this.zza.zzr(i16);
            while (i15 < list.size()) {
                this.zza.zzs(((Integer) list.get(i15)).intValue());
                i15++;
            }
            return;
        }
        zzapp zzappVar = (zzapp) list;
        if (!z14) {
            while (i15 < zzappVar.size()) {
                this.zza.zzM(i14, zzappVar.zzf(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int i18 = 0;
        for (int i19 = 0; i19 < zzappVar.size(); i19++) {
            zzappVar.zzf(i19);
            i18 += 4;
        }
        this.zza.zzr(i18);
        while (i15 < zzappVar.size()) {
            this.zza.zzs(zzappVar.zzf(i15));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzy(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaqj)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzN(i14, ((Long) list.get(i15)).longValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int iZzA = 0;
            for (int i16 = 0; i16 < list.size(); i16++) {
                iZzA += zzaot.zzA(((Long) list.get(i16)).longValue());
            }
            this.zza.zzr(iZzA);
            while (i15 < list.size()) {
                this.zza.zzt(((Long) list.get(i15)).longValue());
                i15++;
            }
            return;
        }
        zzaqj zzaqjVar = (zzaqj) list;
        if (!z14) {
            while (i15 < zzaqjVar.size()) {
                this.zza.zzN(i14, zzaqjVar.zze(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int iZzA2 = 0;
        for (int i17 = 0; i17 < zzaqjVar.size(); i17++) {
            iZzA2 += zzaot.zzA(zzaqjVar.zze(i17));
        }
        this.zza.zzr(iZzA2);
        while (i15 < zzaqjVar.size()) {
            this.zza.zzt(zzaqjVar.zze(i15));
            i15++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzash
    public final void zzz(int i14, List list, boolean z14) throws IOException {
        int i15 = 0;
        if (!(list instanceof zzaqj)) {
            if (!z14) {
                while (i15 < list.size()) {
                    this.zza.zzN(i14, ((Long) list.get(i15)).longValue());
                    i15++;
                }
                return;
            }
            this.zza.zzJ(i14, 2);
            int iZzA = 0;
            for (int i16 = 0; i16 < list.size(); i16++) {
                iZzA += zzaot.zzA(((Long) list.get(i16)).longValue());
            }
            this.zza.zzr(iZzA);
            while (i15 < list.size()) {
                this.zza.zzt(((Long) list.get(i15)).longValue());
                i15++;
            }
            return;
        }
        zzaqj zzaqjVar = (zzaqj) list;
        if (!z14) {
            while (i15 < zzaqjVar.size()) {
                this.zza.zzN(i14, zzaqjVar.zze(i15));
                i15++;
            }
            return;
        }
        this.zza.zzJ(i14, 2);
        int iZzA2 = 0;
        for (int i17 = 0; i17 < zzaqjVar.size(); i17++) {
            iZzA2 += zzaot.zzA(zzaqjVar.zze(i17));
        }
        this.zza.zzr(iZzA2);
        while (i15 < zzaqjVar.size()) {
            this.zza.zzt(zzaqjVar.zze(i15));
            i15++;
        }
    }
}
