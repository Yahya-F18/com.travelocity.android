package qx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.Event;
import com.vacsdk.vacwebsocket.model.Message;
import com.vacsdk.vacwebsocket.model.MessageReceived;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import px2.C61540c;

/* compiled from: MessageReceivedEventHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lpx2/c;", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpx2/c;Lcom/vacsdk/vacwebsocket/model/CPCEEvent;)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qx2.d */
/* loaded from: classes2.dex */
public final class C63362d {
    /* renamed from: a */
    public static final void m197047a(@NotNull C61540c c61540c, @NotNull CPCEEvent event) {
        MessageReceived messageReceived;
        Intrinsics.checkNotNullParameter(c61540c, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Event event2 = event.getEvent();
        if (event2 == null || (messageReceived = event2.getMessageReceived()) == null) {
            return;
        }
        Message message = messageReceived.getMessage();
        String referenceMessageId = messageReceived.getMessage().getReferenceMessageId();
        if (referenceMessageId == null) {
            referenceMessageId = message.getMessageId();
        }
        if (!c61540c.m192220w3().contains(referenceMessageId)) {
            c61540c.m192205C3(referenceMessageId, message, messageReceived.getConversationId());
        }
        c61540c.m192215M3(messageReceived.getConversationId(), referenceMessageId, message.getMeta().getReceivedDateTime());
    }
}
