package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzaod {
    public static /* synthetic */ String zzb(int i14, int i15, byte b14, String str, String str2) {
        StringBuilder sb4 = new StringBuilder(String.valueOf(i15).length() + b14 + String.valueOf(i14).length());
        sb4.append(str);
        sb4.append(i15);
        sb4.append(str2);
        sb4.append(i14);
        return sb4.toString();
    }

    public abstract void zza(byte[] bArr, int i14, int i15) throws IOException;
}
