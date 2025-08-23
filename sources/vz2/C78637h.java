package vz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import xv3.AbstractC84087k0;

/* compiled from: KeyBatchingInterceptor.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aK\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lla/c$a;", "Lvz2/f;", "batchingConfig", "Lvz2/a;", "batchRequestParser", "Lvz2/c;", "batchedResponseHandler", "Lxv3/k0;", "dispatcher", "Ltz2/u;", "logger", "Ltz2/o;", "experimentation", "", "inDebugMode", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lla/c$a;Lvz2/f;Lvz2/a;Lvz2/c;Lxv3/k0;Ltz2/u;Ltz2/o;Z)Lla/c$a;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vz2.h */
/* loaded from: classes2.dex */
public final class C78637h {
    @NotNull
    /* renamed from: a */
    public static final C43325c.a m246963a(@NotNull C43325c.a aVar, @NotNull BatchingConfig batchingConfig, @NotNull C78630a batchRequestParser, @NotNull C78632c batchedResponseHandler, @NotNull AbstractC84087k0 dispatcher, @NotNull InterfaceC74589u logger, @NotNull AbstractC74583o experimentation, boolean z14) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(batchingConfig, "batchingConfig");
        Intrinsics.checkNotNullParameter(batchRequestParser, "batchRequestParser");
        Intrinsics.checkNotNullParameter(batchedResponseHandler, "batchedResponseHandler");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(experimentation, "experimentation");
        return !batchingConfig.getIsEnabled() ? aVar : aVar.m136691d(new C78636g(batchRequestParser, batchedResponseHandler, batchingConfig.getIntervalMillis(), batchingConfig.getMaxBatchSize(), dispatcher, logger, experimentation, z14));
    }
}
