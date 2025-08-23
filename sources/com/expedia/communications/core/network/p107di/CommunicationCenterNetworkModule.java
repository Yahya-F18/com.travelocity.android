package com.expedia.communications.core.network.p107di;

import com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient;
import com.expedia.communications.core.network.apollo.CommunicationCenterApolloClientDefaultImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterNetworkModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\ba\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/communications/core/network/di/CommunicationCenterNetworkModule;", "", "provideCommunicationCenterApolloClient", "Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;", "defaultImpl", "Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClientDefaultImpl;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterNetworkModule {
    @NotNull
    CommunicationCenterApolloClient provideCommunicationCenterApolloClient(@NotNull CommunicationCenterApolloClientDefaultImpl defaultImpl);
}
