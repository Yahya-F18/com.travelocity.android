package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import java.util.Arrays;
import java.util.Locale;
import mm3.C52609q;
import nm3.C55505k1;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class LocalDate implements Parcelable, Comparable<LocalDate> {
    @RecentlyNonNull
    public static LocalDate newInstance(int i14, int i15, int i16) {
        zzaa zzaaVar = new zzaa();
        zzaaVar.zza(i14);
        zzaaVar.zzb(i15);
        zzaaVar.zzc(i16);
        LocalDate localDateZzd = zzaaVar.zzd();
        int month = localDateZzd.getMonth();
        C55505k1 c55505k1M172875d = C55505k1.m172875d(1, 12);
        Integer numValueOf = Integer.valueOf(month);
        C52609q.m165287h(c55505k1M172875d.m172882g(numValueOf), "Month must not be out of range of 1 to 12, but was: %s.", month);
        int day = localDateZzd.getDay();
        C55505k1 c55505k1M172875d2 = C55505k1.m172875d(1, 31);
        Integer numValueOf2 = Integer.valueOf(day);
        C52609q.m165287h(c55505k1M172875d2.m172882g(numValueOf2), "Day must not be out of range of 1 to 31, but was: %s.", day);
        if (Arrays.asList(4, 6, 9, 11).contains(numValueOf)) {
            C52609q.m165288i(C55505k1.m172875d(1, 30).m172882g(numValueOf2), "%s is not a valid day for month %s.", day, month);
        }
        if (month == 2) {
            int year = localDateZzd.getYear();
            C52609q.m165293n(C55505k1.m172875d(1, Integer.valueOf(year % 4 == 0 ? 29 : 28)).m172882g(numValueOf2), "%s is not a valid day for month %s in year %s.", numValueOf2, 2, Integer.valueOf(year));
        }
        return localDateZzd;
    }

    @Override // java.lang.Comparable
    public int compareTo(@RecentlyNonNull LocalDate localDate) {
        int day;
        int day2;
        C52609q.m165297r(localDate, "dateToCompare must not be null.");
        if (this == localDate) {
            return 0;
        }
        if (getYear() != localDate.getYear()) {
            day = getYear();
            day2 = localDate.getYear();
        } else if (getMonth() != localDate.getMonth()) {
            day = getMonth();
            day2 = localDate.getMonth();
        } else {
            day = getDay();
            day2 = localDate.getDay();
        }
        return day - day2;
    }

    public abstract int getDay();

    public abstract int getMonth();

    public abstract int getYear();

    @RecentlyNonNull
    public final String toString() {
        return String.format(Locale.getDefault(), "%s-%s-%s", Integer.valueOf(getYear()), String.format(Locale.getDefault(), "%02d", Integer.valueOf(getMonth())), String.format(Locale.getDefault(), "%02d", Integer.valueOf(getDay())));
    }
}
