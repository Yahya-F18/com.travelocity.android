package com.expedia.communications.factory;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationDetailUrlFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, m122960d2 = {"Lcom/expedia/communications/factory/ConversationDetailUrlFactory;", "", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "getEndpointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "generateConversationUrl", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "isFromFragment", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ConversationDetailUrlFactory {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    public ConversationDetailUrlFactory(@NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.endpointProvider = endpointProvider;
    }

    public static /* synthetic */ String generateConversationUrl$default(ConversationDetailUrlFactory conversationDetailUrlFactory, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return conversationDetailUrlFactory.generateConversationUrl(str, z14);
    }

    @NotNull
    public final String generateConversationUrl(@NotNull String conversationId, boolean isFromFragment) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.endpointProvider.getVrboBaseUrl() + "inbox/messages/" + conversationId + "?isFromApp=" + isFromFragment;
    }

    @NotNull
    public final EndpointProviderInterface getEndpointProvider() {
        return this.endpointProvider;
    }
}
