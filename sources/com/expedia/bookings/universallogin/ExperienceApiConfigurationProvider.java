package com.expedia.bookings.universallogin;

import com.expedia.bookings.server.EndpointProviderInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC77008n;

/* compiled from: ExperienceApiConfigurationSource.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/ExperienceApiConfigurationProvider;", "Lcom/expedia/bookings/universallogin/ExperienceApiConfigurationSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Lv03/n;", "get", "()Lv03/n;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ExperienceApiConfigurationProvider implements ExperienceApiConfigurationSource {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;

    public ExperienceApiConfigurationProvider(@NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        this.endpointProviderInterface = endpointProviderInterface;
    }

    @Override // com.expedia.bookings.universallogin.ExperienceApiConfigurationSource
    @NotNull
    public InterfaceC77008n get() {
        return new InterfaceC77008n(this) { // from class: com.expedia.bookings.universallogin.ExperienceApiConfigurationProvider.get.1
            private final boolean batchingEnabled;
            private final String url;
            private final long batchingIntervalInMs = 50;
            private final long inMemoryCacheMaxSizeBytes = 10000000;
            private final String diskCacheFileName = "eg-ul.db";

            {
                this.url = this.endpointProviderInterface.getGraphQLEndpointUrl();
            }

            public boolean getBatchingEnabled() {
                return this.batchingEnabled;
            }

            public long getBatchingIntervalInMs() {
                return this.batchingIntervalInMs;
            }

            @Override // v03.InterfaceC77008n
            public String getDiskCacheFileName() {
                return this.diskCacheFileName;
            }

            @Override // v03.InterfaceC77008n
            public long getInMemoryCacheMaxSizeBytes() {
                return this.inMemoryCacheMaxSizeBytes;
            }

            @Override // v03.InterfaceC77008n
            public String getUrl() {
                return this.url;
            }
        };
    }
}
