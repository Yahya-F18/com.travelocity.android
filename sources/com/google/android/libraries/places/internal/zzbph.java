package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\tH\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0007J\u0010\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\r0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0016"}, m122960d2 = {"Lokio/SegmentPool;", "", "<init>", "()V", "MAX_SIZE", "", "getMAX_SIZE", "()I", "LOCK", "Lokio/Segment;", "HASH_BUCKET_COUNT", "hashBuckets", "", "Ljava/util/concurrent/atomic/AtomicReference;", "[Ljava/util/concurrent/atomic/AtomicReference;", "byteCount", "getByteCount", "take", "recycle", "", "segment", "firstRef", "third_party.java_src.okio_okio-jvm"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class zzbph {

    @NotNull
    private static final zzbpg zza = new zzbpg(new byte[0], 0, 0, false, false);
    private static final int zzb;

    @NotNull
    private static final AtomicReference[] zzc;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iHighestOneBit = Integer.highestOneBit((iAvailableProcessors + iAvailableProcessors) - 1);
        zzb = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i14 = 0; i14 < iHighestOneBit; i14++) {
            atomicReferenceArr[i14] = new AtomicReference();
        }
        zzc = atomicReferenceArr;
    }

    @JvmStatic
    @NotNull
    public static final zzbpg zza() {
        AtomicReference atomicReferenceZzc = zzc();
        zzbpg zzbpgVar = zza;
        zzbpg zzbpgVar2 = (zzbpg) atomicReferenceZzc.getAndSet(zzbpgVar);
        if (zzbpgVar2 == zzbpgVar) {
            return new zzbpg();
        }
        if (zzbpgVar2 == null) {
            atomicReferenceZzc.set(null);
            return new zzbpg();
        }
        atomicReferenceZzc.set(zzbpgVar2.zzf);
        zzbpgVar2.zzf = null;
        zzbpgVar2.zzc = 0;
        return zzbpgVar2;
    }

    @JvmStatic
    public static final void zzb(@NotNull zzbpg segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.zzf != null || segment.zzg != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.zzd) {
            return;
        }
        AtomicReference atomicReferenceZzc = zzc();
        zzbpg zzbpgVar = zza;
        zzbpg zzbpgVar2 = (zzbpg) atomicReferenceZzc.getAndSet(zzbpgVar);
        if (zzbpgVar2 != zzbpgVar) {
            int i14 = zzbpgVar2 != null ? zzbpgVar2.zzc : 0;
            if (i14 >= 65536) {
                atomicReferenceZzc.set(zzbpgVar2);
                return;
            }
            segment.zzf = zzbpgVar2;
            segment.zzb = 0;
            segment.zzc = i14 + Segment.SIZE;
            atomicReferenceZzc.set(segment);
        }
    }

    private static final AtomicReference zzc() {
        return zzc[(int) (Thread.currentThread().getId() & (zzb - 1))];
    }
}
