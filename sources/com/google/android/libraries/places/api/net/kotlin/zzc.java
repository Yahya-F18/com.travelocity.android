package com.google.android.libraries.places.api.net.kotlin;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.google.android.libraries.places.api.net.kotlin.PlacesClientKt", m123675f = "PlacesClient.kt", m123676l = {110}, m123677m = "awaitFetchPlace")
/* loaded from: classes10.dex */
final class zzc extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;

    public zzc(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        return PlacesClientKt.awaitFetchPlace(null, null, null, null, this);
    }
}
