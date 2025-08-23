package com.google.android.libraries.places.internal;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import mm3.C52602j;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaum {
    static final C52602j zza = C52602j.m165239g(',');
    private static final zzaum zzb = new zzaum(zzatv.zza, false, new zzaum(new zzatu(), true, new zzaum()));
    private final Map zzc;
    private final byte[] zzd;

    private zzaum() {
        this.zzc = new LinkedHashMap(0);
        this.zzd = new byte[0];
    }

    public static zzaum zza() {
        return zzb;
    }

    public final byte[] zzb() {
        return this.zzd;
    }

    public final zzauk zzc(String str) {
        zzaul zzaulVar = (zzaul) this.zzc.get(str);
        if (zzaulVar != null) {
            return zzaulVar.zza;
        }
        return null;
    }

    private zzaum(zzauk zzaukVar, boolean z14, zzaum zzaumVar) {
        String strZza = zzaukVar.zza();
        C52609q.m165284e(!strZza.contains(","), "Comma is currently not allowed in message encoding");
        int size = zzaumVar.zzc.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(zzaumVar.zzc.containsKey(zzaukVar.zza()) ? size : size + 1);
        for (zzaul zzaulVar : zzaumVar.zzc.values()) {
            String strZza2 = zzaulVar.zza.zza();
            if (!strZza2.equals(strZza)) {
                linkedHashMap.put(strZza2, new zzaul(zzaulVar.zza, zzaulVar.zzb));
            }
        }
        linkedHashMap.put(strZza, new zzaul(zzaukVar, z14));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.zzc = mapUnmodifiableMap;
        C52602j c52602j = zza;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((zzaul) entry.getValue()).zzb) {
                hashSet.add((String) entry.getKey());
            }
        }
        this.zzd = c52602j.m165244e(Collections.unmodifiableSet(hashSet)).getBytes(Charset.forName("US-ASCII"));
    }
}
