package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbab extends zzayk {
    private static final zzazz zze = new zzazu();
    private static final zzazz zzf = new zzazv();
    private static final zzazz zzg = new zzazw();
    private static final zzazz zzh = new zzazx();
    private static final zzbaa zzi = new zzazy();
    private final Deque zza;
    private Deque zzb;
    private int zzc;
    private boolean zzd;

    public zzbab() {
        new ArrayDeque(2);
        this.zza = new ArrayDeque();
    }

    private final int zzm(zzbaa zzbaaVar, int i14, Object obj, int i15) throws IOException {
        zzd(i14);
        if (!this.zza.isEmpty()) {
            zzo();
        }
        while (i14 > 0 && !this.zza.isEmpty()) {
            zzbhm zzbhmVar = (zzbhm) this.zza.peek();
            int iMin = Math.min(i14, zzbhmVar.zzf());
            i15 = zzbaaVar.zza(zzbhmVar, iMin, obj, i15);
            i14 -= iMin;
            this.zzc -= iMin;
            zzo();
        }
        if (i14 <= 0) {
            return i15;
        }
        throw new AssertionError("Failed executing read operation");
    }

    private final int zzn(zzazz zzazzVar, int i14, Object obj, int i15) {
        try {
            return zzm(zzazzVar, i14, obj, i15);
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }

    private final void zzo() {
        if (((zzbhm) this.zza.peek()).zzf() == 0) {
            zzp();
        }
    }

    private final void zzp() {
        if (!this.zzd) {
            ((zzbhm) this.zza.remove()).close();
            return;
        }
        this.zzb.add((zzbhm) this.zza.remove());
        zzbhm zzbhmVar = (zzbhm) this.zza.peek();
        if (zzbhmVar != null) {
            zzbhmVar.zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzayk, com.google.android.libraries.places.internal.zzbhm, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        while (!this.zza.isEmpty()) {
            ((zzbhm) this.zza.remove()).close();
        }
        if (this.zzb != null) {
            while (!this.zzb.isEmpty()) {
                ((zzbhm) this.zzb.remove()).close();
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzayk, com.google.android.libraries.places.internal.zzbhm
    public final boolean zza() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            if (!((zzbhm) it.next()).zza()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzayk, com.google.android.libraries.places.internal.zzbhm
    public final void zzb() {
        if (this.zzb == null) {
            this.zzb = new ArrayDeque(Math.min(this.zza.size(), 16));
        }
        while (!this.zzb.isEmpty()) {
            ((zzbhm) this.zzb.remove()).close();
        }
        this.zzd = true;
        zzbhm zzbhmVar = (zzbhm) this.zza.peek();
        if (zzbhmVar != null) {
            zzbhmVar.zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzayk, com.google.android.libraries.places.internal.zzbhm
    public final void zzc() {
        if (!this.zzd) {
            throw new InvalidMarkException();
        }
        zzbhm zzbhmVar = (zzbhm) this.zza.peek();
        if (zzbhmVar != null) {
            int iZzf = zzbhmVar.zzf();
            zzbhmVar.zzc();
            this.zzc += zzbhmVar.zzf() - iZzf;
        }
        while (true) {
            zzbhm zzbhmVar2 = (zzbhm) this.zzb.pollLast();
            if (zzbhmVar2 == null) {
                return;
            }
            zzbhmVar2.zzc();
            this.zza.addFirst(zzbhmVar2);
            this.zzc += zzbhmVar2.zzf();
        }
    }

    public final void zze(zzbhm zzbhmVar) {
        boolean z14 = this.zzd && this.zza.isEmpty();
        if (zzbhmVar instanceof zzbab) {
            zzbab zzbabVar = (zzbab) zzbhmVar;
            while (!zzbabVar.zza.isEmpty()) {
                this.zza.add((zzbhm) zzbabVar.zza.remove());
            }
            this.zzc += zzbabVar.zzc;
            zzbabVar.zzc = 0;
            zzbabVar.close();
        } else {
            this.zza.add(zzbhmVar);
            this.zzc += zzbhmVar.zzf();
        }
        if (z14) {
            ((zzbhm) this.zza.peek()).zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final int zzf() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final int zzg() {
        return zzn(zze, 1, null, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzh(int i14) {
        zzn(zzf, i14, null, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzi(byte[] bArr, int i14, int i15) {
        zzn(zzg, i15, bArr, i14);
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzj(ByteBuffer byteBuffer) {
        zzn(zzh, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzk(OutputStream outputStream, int i14) throws IOException {
        zzm(zzi, i14, outputStream, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final zzbhm zzl(int i14) {
        zzbhm zzbhmVarZzl;
        int i15;
        zzbhm zzbhmVarZzl2;
        if (i14 <= 0) {
            return zzbhp.zza();
        }
        zzd(i14);
        this.zzc -= i14;
        zzbhm zzbhmVar = null;
        zzbab zzbabVar = null;
        while (true) {
            zzbhm zzbhmVar2 = (zzbhm) this.zza.peek();
            int iZzf = zzbhmVar2.zzf();
            if (iZzf > i14) {
                zzbhmVarZzl2 = zzbhmVar2.zzl(i14);
                i15 = 0;
            } else {
                if (this.zzd) {
                    zzbhmVarZzl = zzbhmVar2.zzl(iZzf);
                    zzp();
                } else {
                    zzbhmVarZzl = (zzbhm) this.zza.poll();
                }
                zzbhm zzbhmVar3 = zzbhmVarZzl;
                i15 = i14 - iZzf;
                zzbhmVarZzl2 = zzbhmVar3;
            }
            if (zzbhmVar == null) {
                zzbhmVar = zzbhmVarZzl2;
            } else {
                if (zzbabVar == null) {
                    zzbabVar = new zzbab(i15 != 0 ? Math.min(this.zza.size() + 2, 16) : 2);
                    zzbabVar.zze(zzbhmVar);
                    zzbhmVar = zzbabVar;
                }
                zzbabVar.zze(zzbhmVarZzl2);
            }
            if (i15 <= 0) {
                return zzbhmVar;
            }
            i14 = i15;
        }
    }

    public zzbab(int i14) {
        new ArrayDeque(2);
        this.zza = new ArrayDeque(i14);
    }
}
