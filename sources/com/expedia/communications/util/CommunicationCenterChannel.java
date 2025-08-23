package com.expedia.communications.util;

import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import zv3.InterfaceC88748g;

/* compiled from: CommunicationCenterChannel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/communications/util/CommunicationCenterChannel;", "", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "value", "", "sendDeepLink", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzv3/g;", "getDeepLink", "()Lzv3/g;", "deepLink", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterChannel {
    @NotNull
    InterfaceC88748g<CommunicationCenterDeepLink> getDeepLink();

    Object sendDeepLink(@NotNull CommunicationCenterDeepLink communicationCenterDeepLink, @NotNull Continuation<? super Unit> continuation);
}
