package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzanw;
import com.google.android.libraries.places.internal.zzanx;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzanx<MessageType extends zzanx<MessageType, BuilderType>, BuilderType extends zzanw<MessageType, BuilderType>> implements zzaqu {
    protected int zza = 0;

    public static void zzaZ(Iterable iterable, List list) {
        zzanw.zzr(iterable, list);
    }

    @Override // com.google.android.libraries.places.internal.zzaqu
    public final zzaok zzaV() {
        try {
            int iZzbi = zzbi();
            zzaok zzaokVar = zzaok.zzb;
            byte[] bArr = new byte[iZzbi];
            int i14 = zzaot.zzf;
            zzaoq zzaoqVar = new zzaoq(bArr, 0, iZzbi);
            zzbt(zzaoqVar);
            zzaoqVar.zzD();
            return new zzaoj(bArr);
        } catch (IOException e14) {
            String name = getClass().getName();
            StringBuilder sb4 = new StringBuilder(name.length() + 72);
            sb4.append("Serializing ");
            sb4.append(name);
            sb4.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb4.toString(), e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaqu
    public final byte[] zzaW() {
        try {
            int iZzbi = zzbi();
            byte[] bArr = new byte[iZzbi];
            int i14 = zzaot.zzf;
            zzaoq zzaoqVar = new zzaoq(bArr, 0, iZzbi);
            zzbt(zzaoqVar);
            zzaoqVar.zzD();
            return bArr;
        } catch (IOException e14) {
            String name = getClass().getName();
            StringBuilder sb4 = new StringBuilder(name.length() + 72);
            sb4.append("Serializing ");
            sb4.append(name);
            sb4.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb4.toString(), e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaqu
    public final void zzaX(OutputStream outputStream) throws IOException {
        int iZzbi = zzbi();
        int i14 = zzaot.zzf;
        if (iZzbi > 4096) {
            iZzbi = 4096;
        }
        zzaos zzaosVar = new zzaos(outputStream, iZzbi);
        zzbt(zzaosVar);
        zzaosVar.zzx();
    }

    public int zzaY(zzarh zzarhVar) {
        throw null;
    }
}
