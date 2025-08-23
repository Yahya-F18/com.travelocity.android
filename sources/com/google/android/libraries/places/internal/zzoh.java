package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzoh {
    private final String zza;

    static {
        new zzoh("");
        new zzoh("<br>");
        new zzoh("<!DOCTYPE html>");
    }

    public zzoh(String str) {
        str.getClass();
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzoh) {
            return this.zza.equals(((zzoh) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 867184553;
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb4 = new StringBuilder(str.length() + 10);
        sb4.append("SafeHtml{");
        sb4.append(str);
        sb4.append("}");
        return sb4.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
