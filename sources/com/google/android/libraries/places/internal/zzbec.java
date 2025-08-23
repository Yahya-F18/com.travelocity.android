package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;
import up3.C76131a;
import up3.EnumC76132b;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbec {
    private static final Logger zza = Logger.getLogger(zzbec.class.getName());

    private zzbec() {
    }

    public static Object zza(String str) throws IOException {
        C76131a c76131a = new C76131a(new StringReader(str));
        try {
            Object objZzb = zzb(c76131a);
            try {
                c76131a.close();
                return objZzb;
            } catch (IOException e14) {
                zza.logp(Level.WARNING, "io.grpc.internal.JsonParser", "parse", "Failed to close", (Throwable) e14);
                return objZzb;
            }
        } finally {
        }
    }

    private static Object zzb(C76131a c76131a) throws IOException {
        C52609q.m165303x(c76131a.hasNext(), "unexpected end of JSON");
        switch (zzbeb.zza[c76131a.mo189855I().ordinal()]) {
            case 1:
                c76131a.mo189856a();
                ArrayList arrayList = new ArrayList();
                while (c76131a.hasNext()) {
                    arrayList.add(zzb(c76131a));
                }
                C52609q.m165303x(c76131a.mo189855I() == EnumC76132b.END_ARRAY, "Bad token: ".concat(String.valueOf(c76131a.getPath())));
                c76131a.mo189858f();
                return Collections.unmodifiableList(arrayList);
            case 2:
                c76131a.mo189857b();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (c76131a.hasNext()) {
                    String strNextName = c76131a.nextName();
                    C52609q.m165291l(!linkedHashMap.containsKey(strNextName), "Duplicate key found: %s", strNextName);
                    linkedHashMap.put(strNextName, zzb(c76131a));
                }
                C52609q.m165303x(c76131a.mo189855I() == EnumC76132b.END_OBJECT, "Bad token: ".concat(String.valueOf(c76131a.getPath())));
                c76131a.mo189859g();
                return Collections.unmodifiableMap(linkedHashMap);
            case 3:
                return c76131a.nextString();
            case 4:
                return Double.valueOf(c76131a.nextDouble());
            case 5:
                return Boolean.valueOf(c76131a.nextBoolean());
            case 6:
                c76131a.mo189867y();
                return null;
            default:
                throw new IllegalStateException("Bad token: ".concat(String.valueOf(c76131a.getPath())));
        }
    }
}
