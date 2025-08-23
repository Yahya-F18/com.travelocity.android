package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzapf {
    private static final zzapf zzd = new zzapf(true);
    final zzaro zza = new zzark();
    private boolean zzb;
    private boolean zzc;

    private zzapf() {
    }

    public static zzapf zza() {
        return zzd;
    }

    public static int zzg(zzasf zzasfVar, int i14, Object obj) {
        zzaot.zzz(i14 << 3);
        if (zzasf.zzj == null) {
            byte[] bArr = zzapy.zzb;
            if (((zzaqu) obj) instanceof zzany) {
                throw null;
            }
        }
        zzasg zzasgVar = zzasg.INT;
        throw null;
    }

    public static int zzh(zzape zzapeVar, Object obj) {
        zzasf zzasfVarZzb = zzapeVar.zzb();
        int iZza = zzapeVar.zza();
        if (!zzapeVar.zzd()) {
            return zzg(zzasfVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        if (!zzapeVar.zze()) {
            int iZzg = 0;
            for (int i14 = 0; i14 < size; i14++) {
                iZzg += zzg(zzasfVarZzb, iZza, list.get(i14));
            }
            return iZzg;
        }
        if (list.isEmpty()) {
            return 0;
        }
        if (size <= 0) {
            return zzaot.zzz(iZza << 3) + zzaot.zzz(0);
        }
        list.get(0);
        zzasf zzasfVar = zzasf.zza;
        zzasg zzasgVar = zzasg.INT;
        throw null;
    }

    private static boolean zzi(Map.Entry entry) {
        zzape zzapeVar = (zzape) entry.getKey();
        if (zzapeVar.zzc() != zzasg.MESSAGE) {
            return true;
        }
        if (!zzapeVar.zzd()) {
            return zzj(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (!zzj(list.get(i14))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzj(Object obj) {
        if (obj instanceof zzaqv) {
            return ((zzaqv) obj).zzbv();
        }
        if (obj instanceof zzaqe) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzk(Map.Entry entry) {
        int i14;
        int iZzz;
        int iZzz2;
        int iZzbi;
        int iZzz3;
        zzape zzapeVar = (zzape) entry.getKey();
        Object value = entry.getValue();
        if (zzapeVar.zzc() != zzasg.MESSAGE || zzapeVar.zzd() || zzapeVar.zze()) {
            return zzh(zzapeVar, value);
        }
        if (value instanceof zzaqe) {
            int iZza = ((zzape) entry.getKey()).zza();
            int iZzz4 = zzaot.zzz(8);
            i14 = iZzz4 + iZzz4;
            iZzz = zzaot.zzz(16) + zzaot.zzz(iZza);
            iZzz2 = zzaot.zzz(24);
            iZzbi = ((zzaqe) value).zzb();
            iZzz3 = zzaot.zzz(iZzbi);
        } else {
            int iZza2 = ((zzape) entry.getKey()).zza();
            int iZzz5 = zzaot.zzz(8);
            i14 = iZzz5 + iZzz5;
            iZzz = zzaot.zzz(16) + zzaot.zzz(iZza2);
            iZzz2 = zzaot.zzz(24);
            iZzbi = ((zzaqu) value).zzbi();
            iZzz3 = zzaot.zzz(iZzbi);
        }
        return i14 + iZzz + iZzz2 + iZzz3 + iZzbi;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void zzl(com.google.android.libraries.places.internal.zzape r2, java.lang.Object r3) {
        /*
            com.google.android.libraries.places.internal.zzasf r0 = r2.zzb()
            byte[] r1 = com.google.android.libraries.places.internal.zzapy.zzb
            r3.getClass()
            com.google.android.libraries.places.internal.zzasf r1 = com.google.android.libraries.places.internal.zzasf.zza
            com.google.android.libraries.places.internal.zzasg r1 = com.google.android.libraries.places.internal.zzasg.INT
            com.google.android.libraries.places.internal.zzasg r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L43;
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L2b;
                case 7: goto L22;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L48
        L19:
            boolean r0 = r3 instanceof com.google.android.libraries.places.internal.zzaqu
            if (r0 != 0) goto L21
            boolean r0 = r3 instanceof com.google.android.libraries.places.internal.zzaqe
            if (r0 == 0) goto L48
        L21:
            return
        L22:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L2a
            boolean r0 = r3 instanceof com.google.android.libraries.places.internal.zzaps
            if (r0 == 0) goto L48
        L2a:
            return
        L2b:
            boolean r0 = r3 instanceof com.google.android.libraries.places.internal.zzaok
            if (r0 != 0) goto L33
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L48
        L33:
            return
        L34:
            boolean r0 = r3 instanceof java.lang.String
            goto L45
        L37:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L45
        L3a:
            boolean r0 = r3 instanceof java.lang.Double
            goto L45
        L3d:
            boolean r0 = r3 instanceof java.lang.Float
            goto L45
        L40:
            boolean r0 = r3 instanceof java.lang.Long
            goto L45
        L43:
            boolean r0 = r3 instanceof java.lang.Integer
        L45:
            if (r0 == 0) goto L48
            return
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r2.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.libraries.places.internal.zzasf r2 = r2.zzb()
            com.google.android.libraries.places.internal.zzasg r2 = r2.zza()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzapf.zzl(com.google.android.libraries.places.internal.zzape, java.lang.Object):void");
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzapf zzapfVar = new zzapf();
        int iZzc = this.zza.zzc();
        for (int i14 = 0; i14 < iZzc; i14++) {
            Map.Entry entryZzd = this.zza.zzd(i14);
            zzapfVar.zzd((zzape) ((zzarl) entryZzd).zza(), entryZzd.getValue());
        }
        for (Map.Entry entry : this.zza.zze()) {
            zzapfVar.zzd((zzape) entry.getKey(), entry.getValue());
        }
        zzapfVar.zzc = this.zzc;
        return zzapfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzapf) {
            return this.zza.equals(((zzapf) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        int iZzc = this.zza.zzc();
        for (int i14 = 0; i14 < iZzc; i14++) {
            Object value = this.zza.zzd(i14).getValue();
            if (value instanceof zzapo) {
                ((zzapo) value).zzbf();
            }
        }
        Iterator it = this.zza.zze().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzapo) {
                ((zzapo) value2).zzbf();
            }
        }
        this.zza.zza();
        this.zzb = true;
    }

    public final Iterator zzc() {
        return this.zza.isEmpty() ? Collections.emptyIterator() : this.zzc ? new zzaqd(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzd(zzape zzapeVar, Object obj) {
        if (!zzapeVar.zzd()) {
            zzl(zzapeVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i14 = 0; i14 < size; i14++) {
                Object obj2 = list.get(i14);
                zzl(zzapeVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzaqe) {
            this.zzc = true;
        }
        this.zza.put(zzapeVar, obj);
    }

    public final boolean zze() {
        int iZzc = this.zza.zzc();
        for (int i14 = 0; i14 < iZzc; i14++) {
            if (!zzi(this.zza.zzd(i14))) {
                return false;
            }
        }
        Iterator it = this.zza.zze().iterator();
        while (it.hasNext()) {
            if (!zzi((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int zzf() {
        int iZzc = this.zza.zzc();
        int iZzk = 0;
        for (int i14 = 0; i14 < iZzc; i14++) {
            iZzk += zzk(this.zza.zzd(i14));
        }
        Iterator it = this.zza.zze().iterator();
        while (it.hasNext()) {
            iZzk += zzk((Map.Entry) it.next());
        }
        return iZzk;
    }

    private zzapf(boolean z14) {
        zzb();
        zzb();
    }
}
