package com.google.android.libraries.places.internal;

import java.io.OutputStream;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgk extends OutputStream {
    final /* synthetic */ zzbgm zza;

    @Override // java.io.OutputStream
    public final void write(int i14) {
        this.zza.zzg(new byte[]{(byte) i14}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i14, int i15) {
        this.zza.zzg(bArr, i14, i15);
    }
}
