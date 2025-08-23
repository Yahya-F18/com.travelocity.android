package qx2;

import aw3.InterfaceC5597e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.Participant;
import com.vacsdk.vacwebsocket.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.f50;
import md0.im2;
import org.jetbrains.annotations.NotNull;
import p699wb.ActiveConversationQuery;
import px2.C61540c;
import vx2.C78532p0;
import vx2.ParticipantData;

/* compiled from: ParticipantEventHandler.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpx2/c;", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "event", "", "h", "(Lpx2/c;Lcom/vacsdk/vacwebsocket/model/CPCEEvent;)V", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "", "Lwb/b$e;", "participants", "i", "(Lpx2/c;Ljava/lang/String;Ljava/util/List;)V", "Lcom/vacsdk/vacwebsocket/model/Participant;", "participant", "Lvx2/c0;", "o", "(Lcom/vacsdk/vacwebsocket/model/Participant;)Lvx2/c0;", "p", "(Ljava/lang/String;Lwb/b$e;)Lvx2/c0;", "g", "(Lcom/vacsdk/vacwebsocket/model/Participant;)Ljava/lang/String;", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qx2.j */
/* loaded from: classes2.dex */
public final class C63368j {
    /* renamed from: f */
    public static final String m197053f(Participant participant) {
        String participantType = participant.getParticipantType();
        return Intrinsics.m123810e(participantType, "HumanAgent") ? "Live Agent" : Intrinsics.m123810e(participantType, "Supplier") ? "" : "Anonymous User";
    }

    /* renamed from: g */
    public static final String m197054g(Participant participant) {
        Map<String, String> attributes;
        String str;
        Map<String, String> attributes2;
        String str2;
        Map<String, String> attributes3;
        String str3;
        String participantType = participant.getParticipantType();
        if (Intrinsics.m123810e(participantType, "HumanAgent")) {
            User user = participant.getUser();
            if (user != null && (attributes3 = user.getAttributes()) != null && (str3 = attributes3.get("displayNameOverride")) != null) {
                return str3;
            }
            User user2 = participant.getUser();
            String firstName = user2 != null ? user2.getFirstName() : null;
            if (firstName == null) {
                User user3 = participant.getUser();
                firstName = user3 != null ? user3.getPreferredName() : null;
                if (firstName == null) {
                    User user4 = participant.getUser();
                    if (user4 != null) {
                        return user4.getUserName();
                    }
                    return null;
                }
            }
            return firstName;
        }
        if (Intrinsics.m123810e(participantType, "Supplier")) {
            User user5 = participant.getUser();
            if (user5 != null && (attributes2 = user5.getAttributes()) != null && (str2 = attributes2.get("displayNameOverride")) != null) {
                return str2;
            }
            User user6 = participant.getUser();
            if (user6 != null) {
                return user6.getPreferredName();
            }
            return null;
        }
        User user7 = participant.getUser();
        if (user7 != null && (attributes = user7.getAttributes()) != null && (str = attributes.get("displayNameOverride")) != null) {
            return str;
        }
        User user8 = participant.getUser();
        String firstName2 = user8 != null ? user8.getFirstName() : null;
        if (firstName2 == null) {
            User user9 = participant.getUser();
            firstName2 = user9 != null ? user9.getPreferredName() : null;
            if (firstName2 == null) {
                User user10 = participant.getUser();
                if (user10 != null) {
                    return user10.getUserName();
                }
                return null;
            }
        }
        return firstName2;
    }

    /* renamed from: h */
    public static final void m197055h(@NotNull C61540c c61540c, @NotNull final CPCEEvent event) {
        final String strM197054g;
        Object value;
        String conversationId;
        Object value2;
        Object value3;
        Intrinsics.checkNotNullParameter(c61540c, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        final Function1 function1 = new Function1() { // from class: qx2.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C63368j.m197057j(event, (ParticipantData) obj));
            }
        };
        final Participant participant = event.getParticipant();
        if (participant != null) {
            if (participant.getJoinContent() != null) {
                final ParticipantData participantDataM197062o = m197062o(participant);
                Function1 function12 = new Function1() { // from class: qx2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63368j.m197058k(participantDataM197062o, function1, (List) obj);
                    }
                };
                String preferredName = participantDataM197062o.getPreferredName();
                if (preferredName == null) {
                    preferredName = "Anonymous User";
                }
                String strM246580e = C78532p0.f321752a.m246580e(preferredName);
                InterfaceC5597e0 interfaceC5597e0 = c61540c.m192222y3().get(event.getConversationId());
                if (interfaceC5597e0 != null) {
                    do {
                        value3 = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value3, function12.invoke(value3)));
                }
                String conversationId2 = participantDataM197062o.getConversationId();
                String str = preferredName;
                String participantId = participantDataM197062o.getParticipantId();
                String participantId2 = participantDataM197062o.getParticipantId();
                if (participantId2 == null) {
                    participantId2 = strM246580e;
                }
                String triggerTime = event.getTriggerTime();
                List<String> listM123518e = C41062e.m123518e(str);
                Participant participant2 = event.getParticipant();
                c61540c.m192213K3(conversationId2, participantId, participantId2, triggerTime, listM123518e, participant2 != null ? participant2.getParticipantType() : null);
                return;
            }
            if (participant.getLeaveContent() == null) {
                if (participant.getUpdateContent() == null || (strM197054g = m197054g(participant)) == null) {
                    return;
                }
                Function1 function13 = new Function1() { // from class: qx2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63368j.m197061n(participant, strM197054g, (List) obj);
                    }
                };
                InterfaceC5597e0 interfaceC5597e02 = c61540c.m192222y3().get(event.getConversationId());
                if (interfaceC5597e02 != null) {
                    do {
                        value = interfaceC5597e02.getValue();
                    } while (!interfaceC5597e02.compareAndSet(value, function13.invoke(value)));
                    return;
                }
                return;
            }
            String str2 = (String) new Function1() { // from class: qx2.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C63368j.m197059l(function1, event, (List) obj);
                }
            }.invoke(c61540c.mo192194x2(event.getConversationId()).getValue());
            Function1 function14 = new Function1() { // from class: qx2.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C63368j.m197060m(participant, (List) obj);
                }
            };
            InterfaceC5597e0 interfaceC5597e03 = c61540c.m192222y3().get(event.getConversationId());
            if (interfaceC5597e03 != null) {
                do {
                    value2 = interfaceC5597e03.getValue();
                } while (!interfaceC5597e03.compareAndSet(value2, function14.invoke(value2)));
            }
            String strM246581f = C78532p0.f321752a.m246581f(str2);
            Participant participant3 = event.getParticipant();
            if (participant3 == null || (conversationId = participant3.getConversationId()) == null) {
                return;
            }
            Participant participant4 = event.getParticipant();
            String participantId3 = participant4 != null ? participant4.getParticipantId() : null;
            String triggerTime2 = event.getTriggerTime();
            List<String> listM123518e2 = C41062e.m123518e(str2);
            Participant participant5 = event.getParticipant();
            c61540c.m192213K3(conversationId, participantId3, strM246581f, triggerTime2, listM123518e2, participant5 != null ? participant5.getParticipantType() : null);
        }
    }

    /* renamed from: i */
    public static final void m197056i(@NotNull C61540c c61540c, @NotNull String conversationId, List<ActiveConversationQuery.Participant> list) {
        InterfaceC5597e0<List<ParticipantData>> interfaceC5597e0;
        List<ParticipantData> value;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(c61540c, "<this>");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (list == null || (interfaceC5597e0 = c61540c.m192222y3().get(conversationId)) == null) {
            return;
        }
        do {
            value = interfaceC5597e0.getValue();
            List<ActiveConversationQuery.Participant> list2 = list;
            arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m197063p(conversationId, (ActiveConversationQuery.Participant) it.next()));
            }
        } while (!interfaceC5597e0.compareAndSet(value, arrayList));
    }

    /* renamed from: j */
    public static final boolean m197057j(CPCEEvent cPCEEvent, ParticipantData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String participantId = it.getParticipantId();
        Participant participant = cPCEEvent.getParticipant();
        return C41405k.m130399B(participantId, participant != null ? participant.getParticipantId() : null, false, 2, null);
    }

    /* renamed from: k */
    public static final List m197058k(ParticipantData participantData, Function1 function1, List currentList) {
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        ArrayList arrayList = new ArrayList();
        boolean z14 = false;
        for (Object obj : currentList) {
            if (((Boolean) function1.invoke((ParticipantData) obj)).booleanValue()) {
                arrayList.add(participantData);
                z14 = true;
            } else {
                arrayList.add(obj);
            }
        }
        if (!z14) {
            arrayList.add(participantData);
        }
        return arrayList;
    }

    /* renamed from: l */
    public static final String m197059l(Function1 function1, CPCEEvent cPCEEvent, List currentList) {
        Object next;
        String preferredName;
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        Iterator it = currentList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Boolean) function1.invoke(next)).booleanValue()) {
                break;
            }
        }
        ParticipantData participantData = (ParticipantData) next;
        if (participantData != null && (preferredName = participantData.getPreferredName()) != null) {
            return preferredName;
        }
        Participant participant = cPCEEvent.getParticipant();
        String strM197054g = participant != null ? m197054g(participant) : null;
        return strM197054g == null ? "Anonymous User" : strM197054g;
    }

    /* renamed from: m */
    public static final List m197060m(Participant participant, List currentList) {
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        List<ParticipantData> list = currentList;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ParticipantData participantDataM246457b : list) {
            if (Intrinsics.m123810e(participantDataM246457b.getParticipantId(), participant.getParticipantId())) {
                participantDataM246457b = ParticipantData.m246457b(participantDataM246457b, null, null, null, null, null, im2.f193056j, 31, null);
            }
            arrayList.add(participantDataM246457b);
        }
        return arrayList;
    }

    /* renamed from: n */
    public static final List m197061n(Participant participant, String str, List currentList) {
        String str2;
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        List<ParticipantData> list = currentList;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ParticipantData participantDataM246457b : list) {
            if (Intrinsics.m123810e(participantDataM246457b.getParticipantId(), participant.getParticipantId())) {
                str2 = str;
                participantDataM246457b = ParticipantData.m246457b(participantDataM246457b, null, null, null, str2, null, null, 55, null);
            } else {
                str2 = str;
            }
            arrayList.add(participantDataM246457b);
            str = str2;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: o */
    public static final ParticipantData m197062o(@NotNull Participant participant) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        String conversationId = participant.getConversationId();
        String participantId = participant.getParticipantId();
        User user = participant.getUser();
        String avatarUrl = user != null ? user.getAvatarUrl() : null;
        String strM197054g = m197054g(participant);
        if (strM197054g == null) {
            strM197054g = m197053f(participant);
        }
        String str = strM197054g;
        f50.Companion companion = f50.INSTANCE;
        String participantType = participant.getParticipantType();
        if (participantType == null) {
            participantType = "unknown";
        }
        return new ParticipantData(conversationId, participantId, avatarUrl, str, companion.m149793b(participantType), im2.f193055i);
    }

    @NotNull
    /* renamed from: p */
    public static final ParticipantData m197063p(@NotNull String conversationId, @NotNull ActiveConversationQuery.Participant participant) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(participant, "participant");
        String id4 = participant.getId();
        ActiveConversationQuery.User user = participant.getUser();
        String avatarUrl = user != null ? user.getAvatarUrl() : null;
        ActiveConversationQuery.User user2 = participant.getUser();
        return new ParticipantData(conversationId, id4, avatarUrl, user2 != null ? user2.getPreferredName() : null, f50.INSTANCE.m149793b(participant.getParticipantType().getRawValue()), participant.getParticipantState());
    }
}
