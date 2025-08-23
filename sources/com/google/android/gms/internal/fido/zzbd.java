package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
public final class zzbd {
    private final String zza = ",\n  ";

    private zzbd(String str) {
    }

    public static zzbd zza(String str) {
        return new zzbd(",\n  ");
    }

    public static final CharSequence zzd(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final StringBuilder zzc(StringBuilder sb4, Iterator it) throws IOException {
        try {
            if (it.hasNext()) {
                sb4.append(zzd(it.next()));
                while (it.hasNext()) {
                    sb4.append((CharSequence) this.zza);
                    sb4.append(zzd(it.next()));
                }
            }
            return sb4;
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }
}
