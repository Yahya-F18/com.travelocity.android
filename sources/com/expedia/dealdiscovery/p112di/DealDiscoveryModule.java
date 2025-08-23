package com.expedia.dealdiscovery.p112di;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import gx1.C31004b;
import gx1.InterfaceC31003a;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74575g;
import ux1.C76776b;
import ux1.InterfaceC76775a;
import uz2.C76871l;
import uz2.C76874o;
import uz2.InterfaceC76870k;
import uz2.InterfaceC76873n;
import ww1.C80999b;
import ww1.InterfaceC80998a;
import yx1.C86333b;
import yx1.InterfaceC86332a;

/* compiled from: DealDiscoveryModule.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u0015H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u0019H'¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/dealdiscovery/di/DealDiscoveryModule;", "", "Luz2/o;", "repo", "Luz2/n;", "provideSharedUIRepo", "(Luz2/o;)Luz2/n;", "Luz2/l;", "dataSource", "Luz2/k;", "provideSharedUIRemoteDataSource", "(Luz2/l;)Luz2/k;", "Lgx1/b;", "impl", "Lgx1/a;", "providesDealSearchFormRepository", "(Lgx1/b;)Lgx1/a;", "Lww1/b;", "Lww1/a;", "providesDealsListingRepository", "(Lww1/b;)Lww1/a;", "Lyx1/b;", "Lyx1/a;", "provideDealsToggleRepository", "(Lyx1/b;)Lyx1/a;", "Lux1/b;", "Lux1/a;", "providesDealsTrackingRepository", "(Lux1/b;)Lux1/a;", "Companion", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DealDiscoveryModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: DealDiscoveryModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/dealdiscovery/di/DealDiscoveryModule$Companion;", "", "<init>", "()V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Ltz2/g;", "provideContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Ltz2/g;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final InterfaceC74575g provideContextInputProvider(@NotNull final BexApiContextInputProvider contextInputProvider) {
            Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
            return new InterfaceC74575g() { // from class: com.expedia.dealdiscovery.di.DealDiscoveryModule$Companion$provideContextInputProvider$1
                @Override // tz2.InterfaceC74575g
                public ContextInput contextInput() {
                    return contextInputProvider.createContextInput(C41063f.m123527n());
                }
            };
        }
    }

    @NotNull
    InterfaceC86332a provideDealsToggleRepository(@NotNull C86333b impl);

    @NotNull
    InterfaceC76870k provideSharedUIRemoteDataSource(@NotNull C76871l dataSource);

    @NotNull
    InterfaceC76873n provideSharedUIRepo(@NotNull C76874o repo);

    @NotNull
    InterfaceC31003a providesDealSearchFormRepository(@NotNull C31004b impl);

    @NotNull
    InterfaceC80998a providesDealsListingRepository(@NotNull C80999b impl);

    @NotNull
    InterfaceC76775a providesDealsTrackingRepository(@NotNull C76776b impl);
}
