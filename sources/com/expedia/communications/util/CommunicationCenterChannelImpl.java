package com.expedia.communications.util;

import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: CommunicationCenterChannel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/communications/util/CommunicationCenterChannelImpl;", "Lcom/expedia/communications/util/CommunicationCenterChannel;", "<init>", "()V", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "value", "", "sendDeepLink", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzv3/g;", "deepLink", "Lzv3/g;", "getDeepLink", "()Lzv3/g;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterChannelImpl implements CommunicationCenterChannel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<CommunicationCenterDeepLink> deepLink = C88751j.m278926b(0, null, null, 7, null);

    @Override // com.expedia.communications.util.CommunicationCenterChannel
    @NotNull
    public InterfaceC88748g<CommunicationCenterDeepLink> getDeepLink() {
        return this.deepLink;
    }

    @Override // com.expedia.communications.util.CommunicationCenterChannel
    public Object sendDeepLink(@NotNull CommunicationCenterDeepLink communicationCenterDeepLink, @NotNull Continuation<? super Unit> continuation) {
        Object objMo136340t = getDeepLink().mo136340t(communicationCenterDeepLink, continuation);
        return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
    }
}
