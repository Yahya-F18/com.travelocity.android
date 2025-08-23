package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbmf {
    private final List zza = new ArrayList(20);

    public final zzbmf zza(String str, String str2) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            char cCharAt = str.charAt(i15);
            if (cCharAt <= 31 || cCharAt >= 127) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i15), str));
            }
        }
        if (str2 == null) {
            throw new IllegalArgumentException("value == null");
        }
        for (int i16 = 0; i16 < str2.length(); i16++) {
            char cCharAt2 = str2.charAt(i16);
            if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i16), str2));
            }
        }
        while (i14 < this.zza.size()) {
            if (str.equalsIgnoreCase((String) this.zza.get(i14))) {
                this.zza.remove(i14);
                this.zza.remove(i14);
                i14 -= 2;
            }
            i14 += 2;
        }
        this.zza.add(str);
        this.zza.add(str2.trim());
        return this;
    }

    public final zzbmg zzb() {
        return new zzbmg(this, null);
    }

    public final /* synthetic */ List zzc() {
        return this.zza;
    }
}
