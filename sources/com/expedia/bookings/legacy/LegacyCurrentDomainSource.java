package com.expedia.bookings.legacy;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.CurrentDomainSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyCurrentDomainSource.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/legacy/LegacyCurrentDomainSource;", "Lcom/expedia/bookings/utils/CurrentDomainSource;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "currentDomain", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LegacyCurrentDomainSource implements CurrentDomainSource {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    public LegacyCurrentDomainSource(@NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.endpointProvider = endpointProvider;
    }

    @Override // com.expedia.bookings.utils.CurrentDomainSource
    @NotNull
    public String currentDomain() {
        return this.endpointProvider.getE3EndpointUrl();
    }
}
