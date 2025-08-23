package com.google.android.libraries.places.internal;

import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.EnumC19425c;
import com.google.gson.JsonSyntaxException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zziw {
    private final C19427e zza = new C19428f().m53939g(EnumC19425c.f64232h).m53935c();

    public final Object zza(String str, Class cls) throws zzew {
        try {
            return this.zza.m53906l(str, cls);
        } catch (JsonSyntaxException unused) {
            String name = cls.getName();
            StringBuilder sb4 = new StringBuilder(name.length() + 55);
            sb4.append("Could not convert JSON string to ");
            sb4.append(name);
            sb4.append(" due to syntax errors.");
            throw new zzew(sb4.toString());
        }
    }
}
