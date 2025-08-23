package com.google.android.libraries.places.api.net.kotlin;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.google.android.libraries.places.api.net.kotlin.PlacesClientKt", m123675f = "PlacesClient.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "awaitSearchNearby")
/* loaded from: classes10.dex */
final class zzp extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;

    public zzp(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        return PlacesClientKt.awaitSearchNearby(null, null, null, null, this);
    }
}
