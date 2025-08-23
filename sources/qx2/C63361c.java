package qx2;

import aw3.InterfaceC5597e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.Message;
import com.vacsdk.vacwebsocket.model.MessageData;
import com.vacsdk.vacwebsocket.model.TypingIndicator;
import fz2.C28644x;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundMessageFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import px2.C61540c;
import vx2.AbstractC78544y;
import vx2.ActivityIndicatorEvent;
import vx2.EnumC78545z;
import vx2.ParticipantData;
import vx2.TypingIndicatorEvent;

/* compiled from: IndicatorEventHandler.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000e\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0015\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lpx2/c;", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "event", "", "currentAuthor", "activeConversationId", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpx2/c;Lcom/vacsdk/vacwebsocket/model/CPCEEvent;Ljava/lang/String;Ljava/lang/String;)V", "b", "(Lpx2/c;Lcom/vacsdk/vacwebsocket/model/CPCEEvent;)V", "E", "", "participantId", PhoneLaunchActivity.TAG, "(Ljava/util/List;Ljava/lang/String;)V", "", "e", "(Lpx2/c;)Z", "Lvx2/z;", "indicatorType", "d", "(Lpx2/c;Lcom/vacsdk/vacwebsocket/model/CPCEEvent;Ljava/lang/String;Lvx2/z;)Z", "Lte/n8;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/vacsdk/vacwebsocket/model/CPCEEvent;)Lte/n8;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qx2.c */
/* loaded from: classes2.dex */
public final class C63361c {
    /* renamed from: a */
    public static final VirtualAgentControlInboundTextMessageFragment m197041a(@NotNull CPCEEvent event) {
        MessageData data;
        String text;
        VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragmentM85352l;
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = event.getMessage();
        if (message == null || (data = message.getData()) == null || (text = data.getText()) == null || (virtualAgentControlInboundMessageFragmentM85352l = new C28644x().m85352l(text)) == null) {
            return null;
        }
        return virtualAgentControlInboundMessageFragmentM85352l.getVirtualAgentControlInboundTextMessageFragment();
    }

    /* renamed from: b */
    public static final void m197042b(@NotNull C61540c c61540c, @NotNull CPCEEvent event) {
        MessageData data;
        String text;
        VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;
        VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata2;
        VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata3;
        Intrinsics.checkNotNullParameter(c61540c, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = event.getMessage();
        if (message == null || (data = message.getData()) == null || (text = data.getText()) == null) {
            return;
        }
        VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragmentM85352l = new C28644x().m85352l(text);
        String messageAuthor = null;
        VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = virtualAgentControlInboundMessageFragmentM85352l != null ? virtualAgentControlInboundMessageFragmentM85352l.getVirtualAgentControlInboundTextMessageFragment() : null;
        VirtualAgentControlInboundTextMessageFragment.Metadata metadata = virtualAgentControlInboundTextMessageFragment != null ? virtualAgentControlInboundTextMessageFragment.getMetadata() : null;
        Boolean isActivityIndicatorMessage = (metadata == null || (onVirtualAgentControlMessageMetadata3 = metadata.getOnVirtualAgentControlMessageMetadata()) == null) ? null : onVirtualAgentControlMessageMetadata3.getIsActivityIndicatorMessage();
        if (m197044d(c61540c, event, c61540c.getActiveConversationId(), EnumC78545z.f321814g)) {
            if (m197045e(c61540c)) {
                String messageId = ((metadata == null || (onVirtualAgentControlMessageMetadata2 = metadata.getOnVirtualAgentControlMessageMetadata()) == null) ? null : onVirtualAgentControlMessageMetadata2.getMessageId()) != null ? metadata.getOnVirtualAgentControlMessageMetadata().getMessageId() : "";
                InterfaceC5597e0<AbstractC78544y> interfaceC5597e0Mo192175e1 = c61540c.mo192175e1();
                if (metadata != null && (onVirtualAgentControlMessageMetadata = metadata.getOnVirtualAgentControlMessageMetadata()) != null) {
                    messageAuthor = onVirtualAgentControlMessageMetadata.getMessageAuthor();
                }
                interfaceC5597e0Mo192175e1.setValue(new TypingIndicatorEvent(true, messageId, messageAuthor, null, 8, null));
                c61540c.m192218u3().add(c61540c.mo192175e1().getValue());
                return;
            }
            if (isActivityIndicatorMessage != null && Intrinsics.m123810e(isActivityIndicatorMessage, Boolean.FALSE)) {
                c61540c.mo192175e1().setValue(new ActivityIndicatorEvent(isActivityIndicatorMessage.booleanValue(), metadata.getOnVirtualAgentControlMessageMetadata().getMessageAuthor(), metadata.getOnVirtualAgentControlMessageMetadata().getMessageId(), null, null, null, 56, null));
                m197046f(c61540c.m192218u3(), metadata.getOnVirtualAgentControlMessageMetadata().getMessageAuthor());
            } else if (Intrinsics.m123810e(isActivityIndicatorMessage, Boolean.TRUE)) {
                ActivityIndicatorEvent activityIndicatorEvent = new ActivityIndicatorEvent(true, metadata.getOnVirtualAgentControlMessageMetadata().getMessageAuthor(), metadata.getOnVirtualAgentControlMessageMetadata().getMessageId(), virtualAgentControlInboundTextMessageFragment.getPrimary(), virtualAgentControlInboundTextMessageFragment.getAvatar(), null, 32, null);
                c61540c.mo192175e1().setValue(activityIndicatorEvent);
                c61540c.m192218u3().add(activityIndicatorEvent);
            }
        }
    }

    /* renamed from: c */
    public static final void m197043c(@NotNull C61540c c61540c, @NotNull CPCEEvent event, String str, String str2) {
        Intrinsics.checkNotNullParameter(c61540c, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        TypingIndicator typingIndicator = event.getTypingIndicator();
        if (typingIndicator != null) {
            boolean zM197044d = m197044d(c61540c, event, str2, EnumC78545z.f321813f);
            if (!typingIndicator.getStart() || Intrinsics.m123810e(typingIndicator.getAuthor(), str) || !zM197044d || str2 == null) {
                return;
            }
            TypingIndicatorEvent typingIndicatorEvent = new TypingIndicatorEvent(true, typingIndicator.getEventId(), typingIndicator.getAuthor(), null, 8, null);
            c61540c.mo192175e1().setValue(typingIndicatorEvent);
            c61540c.m192218u3().add(typingIndicatorEvent);
        }
    }

    /* renamed from: d */
    public static final boolean m197044d(@NotNull C61540c c61540c, @NotNull CPCEEvent event, String str, @NotNull EnumC78545z indicatorType) {
        List<ParticipantData> value;
        List<ParticipantData> value2;
        VirtualAgentControlInboundTextMessageFragment.Metadata metadata;
        VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;
        Intrinsics.checkNotNullParameter(c61540c, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(indicatorType, "indicatorType");
        if (Intrinsics.m123810e(event.getConversationId(), str)) {
            Object obj = null;
            if (indicatorType == EnumC78545z.f321814g) {
                VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragmentM197041a = m197041a(event);
                String messageAuthor = (virtualAgentControlInboundTextMessageFragmentM197041a == null || (metadata = virtualAgentControlInboundTextMessageFragmentM197041a.getMetadata()) == null || (onVirtualAgentControlMessageMetadata = metadata.getOnVirtualAgentControlMessageMetadata()) == null) ? null : onVirtualAgentControlMessageMetadata.getMessageAuthor();
                InterfaceC5597e0<List<ParticipantData>> interfaceC5597e0 = c61540c.m192222y3().get(str);
                if (interfaceC5597e0 != null && (value2 = interfaceC5597e0.getValue()) != null) {
                    Iterator<T> it = value2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.m123810e(((ParticipantData) next).getParticipantId(), messageAuthor)) {
                            obj = next;
                            break;
                        }
                    }
                    obj = (ParticipantData) obj;
                }
                return obj != null;
            }
            TypingIndicator typingIndicator = event.getTypingIndicator();
            if (typingIndicator != null) {
                String author = typingIndicator.getAuthor();
                InterfaceC5597e0<List<ParticipantData>> interfaceC5597e02 = c61540c.m192222y3().get(str);
                if (interfaceC5597e02 != null && (value = interfaceC5597e02.getValue()) != null) {
                    Iterator<T> it4 = value.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next2 = it4.next();
                        if (Intrinsics.m123810e(((ParticipantData) next2).getParticipantId(), author)) {
                            obj = next2;
                            break;
                        }
                    }
                    obj = (ParticipantData) obj;
                }
                if (obj != null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public static final boolean m197045e(@NotNull C61540c c61540c) {
        Intrinsics.checkNotNullParameter(c61540c, "<this>");
        return c61540c.m192222y3().size() > 2 && c61540c.m192218u3().size() > 1;
    }

    /* renamed from: f */
    public static final <E> void m197046f(List<E> list, String str) {
        Iterator<E> it = list.iterator();
        while (it.hasNext()) {
            E next = it.next();
            if (next instanceof AbstractC78544y) {
                AbstractC78544y abstractC78544y = (AbstractC78544y) next;
                if (Intrinsics.m123810e(abstractC78544y.getParticipantId(), str)) {
                    it.remove();
                } else if (Intrinsics.m123810e(abstractC78544y.getParticipantId(), "multi")) {
                    it.remove();
                }
            }
        }
    }
}
