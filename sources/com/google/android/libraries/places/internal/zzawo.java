package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzawo extends zzawm {
    private final zzawp zzb;

    public /* synthetic */ zzawo(String str, boolean z14, zzawp zzawpVar, byte[] bArr) {
        super(str, z14, zzawpVar, null);
        C52609q.m165292m(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.zzb = (zzawp) C52609q.m165297r(zzawpVar, "marshaller");
    }

    @Override // com.google.android.libraries.places.internal.zzawm
    public final byte[] zza(Object obj) {
        return (byte[]) C52609q.m165297r(this.zzb.zza(obj), "null marshaller.toAsciiString()");
    }

    @Override // com.google.android.libraries.places.internal.zzawm
    public final Object zzb(byte[] bArr) {
        return this.zzb.zzb(bArr);
    }
}
