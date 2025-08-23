package com.google.android.gms.internal.maps;

import com.expedia.profile.settings.SettingsBaseActionHandlerImpl;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
/* loaded from: classes10.dex */
public abstract class zzba extends zzaw implements Set {
    private transient zzaz zza;

    public static int zzf(int i14) {
        int iMax = Math.max(i14, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (iHighestOneBit * 0.7d < iMax);
        return iHighestOneBit;
    }

    @SafeVarargs
    public static zzba zzi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        Object[] objArr2 = {"ADMINISTRATIVE_AREA_LEVEL_1", "ADMINISTRATIVE_AREA_LEVEL_2", SettingsBaseActionHandlerImpl.COUNTRY, "LOCALITY", "POSTAL_CODE", "SCHOOL_DISTRICT"};
        System.arraycopy(objArr, 0, objArr2, 6, 0);
        return zzk(6, objArr2);
    }

    private static zzba zzk(int i14, Object... objArr) {
        if (i14 == 0) {
            return zzbd.zza;
        }
        if (i14 == 1) {
            Object obj = objArr[0];
            obj.getClass();
            return new zzbe(obj);
        }
        int iZzf = zzf(i14);
        Object[] objArr2 = new Object[iZzf];
        int i15 = iZzf - 1;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < i14; i18++) {
            Object obj2 = objArr[i18];
            if (obj2 == null) {
                throw new NullPointerException("at index " + i18);
            }
            int iHashCode = obj2.hashCode();
            int iZza = zzav.zza(iHashCode);
            while (true) {
                int i19 = iZza & i15;
                Object obj3 = objArr2[i19];
                if (obj3 == null) {
                    objArr[i17] = obj2;
                    objArr2[i19] = obj2;
                    i16 += iHashCode;
                    i17++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    iZza++;
                }
            }
        }
        Arrays.fill(objArr, i17, i14, (Object) null);
        if (i17 == 1) {
            Object obj4 = objArr[0];
            obj4.getClass();
            return new zzbe(obj4);
        }
        if (zzf(i17) < iZzf / 2) {
            return zzk(i17, objArr);
        }
        if (i17 < 4) {
            objArr = Arrays.copyOf(objArr, i17);
        }
        return new zzbd(objArr, i16, objArr2, i15, i17);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzba) && zzj() && ((zzba) obj).zzj() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.maps.zzaw, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: zzd */
    public abstract zzbf iterator();

    public final zzaz zzg() {
        zzaz zzazVar = this.zza;
        if (zzazVar != null) {
            return zzazVar;
        }
        zzaz zzazVarZzh = zzh();
        this.zza = zzazVarZzh;
        return zzazVarZzh;
    }

    public zzaz zzh() {
        Object[] array = toArray();
        int i14 = zzaz.zzd;
        return zzaz.zzg(array, array.length);
    }

    public boolean zzj() {
        return false;
    }
}
