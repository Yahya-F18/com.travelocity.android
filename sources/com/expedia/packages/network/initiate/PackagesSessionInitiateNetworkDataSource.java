package com.expedia.packages.network.initiate;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import eg.MultiItemShoppingMutation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import md0.ContextInput;
import md0.MultiItemSearchContextInput;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: PackagesSessionInitiateNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0019\u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00170\u00150\u00140\u00132\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/packages/network/initiate/PackagesSessionInitiateNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lmd0/u40;", "contextInput", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/Rx3ApolloSource;Lmd0/u40;)V", "Lmd0/nd2;", "searchContextInput", "Leg/c;", "createMutationQuery", "(Lmd0/u40;Lmd0/nd2;)Leg/c;", "multiItemSearchContextInput", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lkotlin/Pair;", "Leg/c$d;", "", "", "initiateSession", "(Lmd0/nd2;)Lws3/q;", "Lla/c;", "Lws3/y;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lmd0/u40;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSessionInitiateNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final ContextInput contextInput;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public PackagesSessionInitiateNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.rx3ApolloSource = rx3ApolloSource;
        this.contextInput = contextInput;
    }

    private final MultiItemShoppingMutation createMutationQuery(ContextInput contextInput, MultiItemSearchContextInput searchContextInput) {
        return new MultiItemShoppingMutation(contextInput, searchContextInput);
    }

    @NotNull
    public final AbstractC80849q<EGResult<Pair<MultiItemShoppingMutation.Data, Map<String, Object>>>> initiateSession(@NotNull MultiItemSearchContextInput multiItemSearchContextInput) {
        Intrinsics.checkNotNullParameter(multiItemSearchContextInput, "multiItemSearchContextInput");
        AbstractC80849q<EGResult<Pair<MultiItemShoppingMutation.Data, Map<String, Object>>>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from(this.apolloClient.m136656v(createMutationQuery(this.contextInput, multiItemSearchContextInput))).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateNetworkDataSource.initiateSession.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<Pair<MultiItemShoppingMutation.Data, Map<String, Object>>> apply(C46469e<MultiItemShoppingMutation.Data> responseData) {
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                D d14 = responseData.data;
                return d14 != 0 ? new EGResult.Success(new Pair(d14, responseData.extensions)) : new EGResult.Error(null, new Throwable("No data received"));
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateNetworkDataSource.initiateSession.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<Pair<MultiItemShoppingMutation.Data, Map<String, Object>>> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}
