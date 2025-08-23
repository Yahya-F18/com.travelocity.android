package com.google.android.libraries.places.internal;

import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010 ¨\u0006#"}, m122960d2 = {"Lokio/Segment;", "", "<init>", "()V", "", "data", "", "pos", "limit", "", "shared", "owner", "([BIIZZ)V", "sharedCopy", "()Lokio/Segment;", "unsharedCopy", "pop", "segment", "push", "(Lokio/Segment;)Lokio/Segment;", "byteCount", "split", "(I)Lokio/Segment;", "", "compact", "sink", "writeTo", "(Lokio/Segment;I)V", "[B", "I", "Z", "next", "Lokio/Segment;", "prev", "Companion", "third_party.java_src.okio_okio-jvm"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public final class zzbpg {

    @JvmField
    @NotNull
    public final byte[] zza;

    @JvmField
    public int zzb;

    @JvmField
    public int zzc;

    @JvmField
    public boolean zzd;

    @JvmField
    public final boolean zze;

    @JvmField
    public zzbpg zzf;

    @JvmField
    public zzbpg zzg;

    public zzbpg() {
        this.zza = new byte[Segment.SIZE];
        this.zze = true;
        this.zzd = false;
    }

    @NotNull
    public final zzbpg zza() {
        this.zzd = true;
        return new zzbpg(this.zza, this.zzb, this.zzc, true, false);
    }

    public final zzbpg zzb() {
        zzbpg zzbpgVar = this.zzf;
        if (zzbpgVar == this) {
            zzbpgVar = null;
        }
        zzbpg zzbpgVar2 = this.zzg;
        Intrinsics.m123812g(zzbpgVar2);
        zzbpgVar2.zzf = this.zzf;
        zzbpg zzbpgVar3 = this.zzf;
        Intrinsics.m123812g(zzbpgVar3);
        zzbpgVar3.zzg = this.zzg;
        this.zzf = null;
        this.zzg = null;
        return zzbpgVar;
    }

    @NotNull
    public final zzbpg zzc(@NotNull zzbpg segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.zzg = this;
        segment.zzf = this.zzf;
        zzbpg zzbpgVar = this.zzf;
        Intrinsics.m123812g(zzbpgVar);
        zzbpgVar.zzg = segment;
        this.zzf = segment;
        return segment;
    }

    @NotNull
    public final zzbpg zzd(int i14) {
        zzbpg zzbpgVarZza;
        if (i14 > this.zzc - this.zzb) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i14 >= 1024) {
            zzbpgVarZza = zza();
        } else {
            byte[] bArr = this.zza;
            zzbpgVarZza = zzbph.zza();
            byte[] bArr2 = zzbpgVarZza.zza;
            int i15 = this.zzb;
            ArraysKt___ArraysJvmKt.m123155m(bArr, bArr2, 0, i15, i15 + i14, 2, null);
        }
        zzbpgVarZza.zzc = zzbpgVarZza.zzb + i14;
        this.zzb += i14;
        zzbpg zzbpgVar = this.zzg;
        Intrinsics.m123812g(zzbpgVar);
        zzbpgVar.zzc(zzbpgVarZza);
        return zzbpgVarZza;
    }

    public final void zze(@NotNull zzbpg sink, int i14) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.zze) {
            throw new IllegalStateException("only owner can write");
        }
        int i15 = sink.zzc;
        int i16 = i15 + i14;
        if (i16 > 8192) {
            if (sink.zzd) {
                throw new IllegalArgumentException();
            }
            int i17 = sink.zzb;
            if (i16 - i17 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.zza;
            ArraysKt___ArraysJvmKt.m123155m(bArr, bArr, 0, i17, i15, 2, null);
            i15 = sink.zzc - sink.zzb;
            sink.zzc = i15;
            sink.zzb = 0;
        }
        byte[] bArr2 = this.zza;
        byte[] bArr3 = sink.zza;
        int i18 = this.zzb;
        ArraysKt___ArraysJvmKt.m123149g(bArr2, bArr3, i15, i18, i18 + i14);
        sink.zzc += i14;
        this.zzb += i14;
    }

    public zzbpg(@NotNull byte[] data, int i14, int i15, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.zza = data;
        this.zzb = i14;
        this.zzc = i15;
        this.zzd = z14;
        this.zze = false;
    }
}
