package com.vacsdk.vacwebsocket.model;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002HGBq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012B\u007f\b\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0017J(\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bHÇ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010!J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010!J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010!J\u0080\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010!J\u0010\u00102\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b2\u00103J\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b:\u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010;\u001a\u0004\b<\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b=\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bA\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010B\u001a\u0004\bC\u0010+R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\bD\u0010!R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\bE\u0010!R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\bF\u0010!¨\u0006I"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Participant;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "participantId", "Lcom/vacsdk/vacwebsocket/model/User;", RewardsTrackingProviderFactoryKt.USER, "author", "Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;", "joinContent", "Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;", "leaveContent", "Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;", "updateContent", "partnerId", "participantType", "cpUserId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/User;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/User;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/Participant;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/vacsdk/vacwebsocket/model/User;", "component4", "component5", "()Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;", "component6", "()Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;", "component7", "()Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/User;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/vacsdk/vacwebsocket/model/Participant;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getConversationId", "getParticipantId", "Lcom/vacsdk/vacwebsocket/model/User;", "getUser", "getAuthor", "Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;", "getJoinContent", "Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;", "getLeaveContent", "Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;", "getUpdateContent", "getPartnerId", "getParticipantType", "getCpUserId", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class Participant {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String author;

    @NotNull
    private final String conversationId;
    private final String cpUserId;
    private final ParticipantJoinedEventContent joinContent;
    private final ParticipantLeaveEventContent leaveContent;

    @NotNull
    private final String participantId;
    private final String participantType;

    @NotNull
    private final String partnerId;
    private final ParticipantUpdateEventContent updateContent;

    @NotNull
    private final User user;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Participant$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/Participant;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<Participant> serializer() {
            return Participant$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ Participant(int i14, String str, String str2, User user, String str3, ParticipantJoinedEventContent participantJoinedEventContent, ParticipantLeaveEventContent participantLeaveEventContent, ParticipantUpdateEventContent participantUpdateEventContent, String str4, String str5, String str6, C66281s2 c66281s2) {
        if (131 != (i14 & 131)) {
            C66206d2.m207664a(i14, 131, Participant$$serializer.INSTANCE.getDescriptor());
        }
        this.conversationId = str;
        this.participantId = str2;
        if ((i14 & 4) == 0) {
            this.user = new User((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, (Map) null, (ArrayList) null, 2047, (DefaultConstructorMarker) null);
        } else {
            this.user = user;
        }
        if ((i14 & 8) == 0) {
            this.author = null;
        } else {
            this.author = str3;
        }
        if ((i14 & 16) == 0) {
            this.joinContent = null;
        } else {
            this.joinContent = participantJoinedEventContent;
        }
        if ((i14 & 32) == 0) {
            this.leaveContent = null;
        } else {
            this.leaveContent = participantLeaveEventContent;
        }
        if ((i14 & 64) == 0) {
            this.updateContent = null;
        } else {
            this.updateContent = participantUpdateEventContent;
        }
        this.partnerId = str4;
        if ((i14 & 256) == 0) {
            this.participantType = null;
        } else {
            this.participantType = str5;
        }
        if ((i14 & 512) == 0) {
            this.cpUserId = null;
        } else {
            this.cpUserId = str6;
        }
    }

    public static /* synthetic */ Participant copy$default(Participant participant, String str, String str2, User user, String str3, ParticipantJoinedEventContent participantJoinedEventContent, ParticipantLeaveEventContent participantLeaveEventContent, ParticipantUpdateEventContent participantUpdateEventContent, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = participant.conversationId;
        }
        if ((i14 & 2) != 0) {
            str2 = participant.participantId;
        }
        if ((i14 & 4) != 0) {
            user = participant.user;
        }
        if ((i14 & 8) != 0) {
            str3 = participant.author;
        }
        if ((i14 & 16) != 0) {
            participantJoinedEventContent = participant.joinContent;
        }
        if ((i14 & 32) != 0) {
            participantLeaveEventContent = participant.leaveContent;
        }
        if ((i14 & 64) != 0) {
            participantUpdateEventContent = participant.updateContent;
        }
        if ((i14 & 128) != 0) {
            str4 = participant.partnerId;
        }
        if ((i14 & 256) != 0) {
            str5 = participant.participantType;
        }
        if ((i14 & 512) != 0) {
            str6 = participant.cpUserId;
        }
        String str7 = str5;
        String str8 = str6;
        ParticipantUpdateEventContent participantUpdateEventContent2 = participantUpdateEventContent;
        String str9 = str4;
        ParticipantJoinedEventContent participantJoinedEventContent2 = participantJoinedEventContent;
        ParticipantLeaveEventContent participantLeaveEventContent2 = participantLeaveEventContent;
        return participant.copy(str, str2, user, str3, participantJoinedEventContent2, participantLeaveEventContent2, participantUpdateEventContent2, str9, str7, str8);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0037  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void write$Self(com.vacsdk.vacwebsocket.model.Participant r19, qw3.InterfaceC63334d r20, pw3.InterfaceC61517f r21) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 0
            java.lang.String r4 = r0.conversationId
            r1.mo196984w(r2, r3, r4)
            r3 = 1
            java.lang.String r4 = r0.participantId
            r1.mo196984w(r2, r3, r4)
            r3 = 2
            boolean r4 = r1.mo196960F(r2, r3)
            if (r4 == 0) goto L1a
            goto L37
        L1a:
            com.vacsdk.vacwebsocket.model.User r4 = r0.user
            com.vacsdk.vacwebsocket.model.User r5 = new com.vacsdk.vacwebsocket.model.User
            r17 = 2047(0x7ff, float:2.868E-42)
            r18 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r4 != 0) goto L3e
        L37:
            com.vacsdk.vacwebsocket.model.User$$serializer r4 = com.vacsdk.vacwebsocket.model.User$$serializer.INSTANCE
            com.vacsdk.vacwebsocket.model.User r5 = r0.user
            r1.mo196976o(r2, r3, r4, r5)
        L3e:
            r3 = 3
            boolean r4 = r1.mo196960F(r2, r3)
            if (r4 == 0) goto L46
            goto L4a
        L46:
            java.lang.String r4 = r0.author
            if (r4 == 0) goto L51
        L4a:
            rw3.x2 r4 = rw3.C66302x2.f265857a
            java.lang.String r5 = r0.author
            r1.mo196987z(r2, r3, r4, r5)
        L51:
            r3 = 4
            boolean r4 = r1.mo196960F(r2, r3)
            if (r4 == 0) goto L59
            goto L5d
        L59:
            com.vacsdk.vacwebsocket.model.ParticipantJoinedEventContent r4 = r0.joinContent
            if (r4 == 0) goto L64
        L5d:
            com.vacsdk.vacwebsocket.model.ParticipantJoinedEventContent$$serializer r4 = com.vacsdk.vacwebsocket.model.ParticipantJoinedEventContent$$serializer.INSTANCE
            com.vacsdk.vacwebsocket.model.ParticipantJoinedEventContent r5 = r0.joinContent
            r1.mo196987z(r2, r3, r4, r5)
        L64:
            r3 = 5
            boolean r4 = r1.mo196960F(r2, r3)
            if (r4 == 0) goto L6c
            goto L70
        L6c:
            com.vacsdk.vacwebsocket.model.ParticipantLeaveEventContent r4 = r0.leaveContent
            if (r4 == 0) goto L77
        L70:
            com.vacsdk.vacwebsocket.model.ParticipantLeaveEventContent$$serializer r4 = com.vacsdk.vacwebsocket.model.ParticipantLeaveEventContent$$serializer.INSTANCE
            com.vacsdk.vacwebsocket.model.ParticipantLeaveEventContent r5 = r0.leaveContent
            r1.mo196987z(r2, r3, r4, r5)
        L77:
            r3 = 6
            boolean r4 = r1.mo196960F(r2, r3)
            if (r4 == 0) goto L7f
            goto L83
        L7f:
            com.vacsdk.vacwebsocket.model.ParticipantUpdateEventContent r4 = r0.updateContent
            if (r4 == 0) goto L8a
        L83:
            com.vacsdk.vacwebsocket.model.ParticipantUpdateEventContent$$serializer r4 = com.vacsdk.vacwebsocket.model.ParticipantUpdateEventContent$$serializer.INSTANCE
            com.vacsdk.vacwebsocket.model.ParticipantUpdateEventContent r5 = r0.updateContent
            r1.mo196987z(r2, r3, r4, r5)
        L8a:
            r3 = 7
            java.lang.String r4 = r0.partnerId
            r1.mo196984w(r2, r3, r4)
            r3 = 8
            boolean r4 = r1.mo196960F(r2, r3)
            if (r4 == 0) goto L99
            goto L9d
        L99:
            java.lang.String r4 = r0.participantType
            if (r4 == 0) goto La4
        L9d:
            rw3.x2 r4 = rw3.C66302x2.f265857a
            java.lang.String r5 = r0.participantType
            r1.mo196987z(r2, r3, r4, r5)
        La4:
            r3 = 9
            boolean r4 = r1.mo196960F(r2, r3)
            if (r4 == 0) goto Lad
            goto Lb1
        Lad:
            java.lang.String r4 = r0.cpUserId
            if (r4 == 0) goto Lb8
        Lb1:
            rw3.x2 r4 = rw3.C66302x2.f265857a
            java.lang.String r0 = r0.cpUserId
            r1.mo196987z(r2, r3, r4, r0)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vacsdk.vacwebsocket.model.Participant.write$Self(com.vacsdk.vacwebsocket.model.Participant, qw3.d, pw3.f):void");
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getCpUserId() {
        return this.cpUserId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: component5, reason: from getter */
    public final ParticipantJoinedEventContent getJoinContent() {
        return this.joinContent;
    }

    /* renamed from: component6, reason: from getter */
    public final ParticipantLeaveEventContent getLeaveContent() {
        return this.leaveContent;
    }

    /* renamed from: component7, reason: from getter */
    public final ParticipantUpdateEventContent getUpdateContent() {
        return this.updateContent;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    /* renamed from: component9, reason: from getter */
    public final String getParticipantType() {
        return this.participantType;
    }

    @NotNull
    public final Participant copy(@NotNull String conversationId, @NotNull String participantId, @NotNull User user, String author, ParticipantJoinedEventContent joinContent, ParticipantLeaveEventContent leaveContent, ParticipantUpdateEventContent updateContent, @NotNull String partnerId, String participantType, String cpUserId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        return new Participant(conversationId, participantId, user, author, joinContent, leaveContent, updateContent, partnerId, participantType, cpUserId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Participant)) {
            return false;
        }
        Participant participant = (Participant) other;
        return Intrinsics.m123810e(this.conversationId, participant.conversationId) && Intrinsics.m123810e(this.participantId, participant.participantId) && Intrinsics.m123810e(this.user, participant.user) && Intrinsics.m123810e(this.author, participant.author) && Intrinsics.m123810e(this.joinContent, participant.joinContent) && Intrinsics.m123810e(this.leaveContent, participant.leaveContent) && Intrinsics.m123810e(this.updateContent, participant.updateContent) && Intrinsics.m123810e(this.partnerId, participant.partnerId) && Intrinsics.m123810e(this.participantType, participant.participantType) && Intrinsics.m123810e(this.cpUserId, participant.cpUserId);
    }

    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getCpUserId() {
        return this.cpUserId;
    }

    public final ParticipantJoinedEventContent getJoinContent() {
        return this.joinContent;
    }

    public final ParticipantLeaveEventContent getLeaveContent() {
        return this.leaveContent;
    }

    @NotNull
    public final String getParticipantId() {
        return this.participantId;
    }

    public final String getParticipantType() {
        return this.participantType;
    }

    @NotNull
    public final String getPartnerId() {
        return this.partnerId;
    }

    public final ParticipantUpdateEventContent getUpdateContent() {
        return this.updateContent;
    }

    @NotNull
    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = ((((this.conversationId.hashCode() * 31) + this.participantId.hashCode()) * 31) + this.user.hashCode()) * 31;
        String str = this.author;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ParticipantJoinedEventContent participantJoinedEventContent = this.joinContent;
        int iHashCode3 = (iHashCode2 + (participantJoinedEventContent == null ? 0 : participantJoinedEventContent.hashCode())) * 31;
        ParticipantLeaveEventContent participantLeaveEventContent = this.leaveContent;
        int iHashCode4 = (iHashCode3 + (participantLeaveEventContent == null ? 0 : participantLeaveEventContent.hashCode())) * 31;
        ParticipantUpdateEventContent participantUpdateEventContent = this.updateContent;
        int iHashCode5 = (((iHashCode4 + (participantUpdateEventContent == null ? 0 : participantUpdateEventContent.hashCode())) * 31) + this.partnerId.hashCode()) * 31;
        String str2 = this.participantType;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cpUserId;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Participant(conversationId=" + this.conversationId + ", participantId=" + this.participantId + ", user=" + this.user + ", author=" + this.author + ", joinContent=" + this.joinContent + ", leaveContent=" + this.leaveContent + ", updateContent=" + this.updateContent + ", partnerId=" + this.partnerId + ", participantType=" + this.participantType + ", cpUserId=" + this.cpUserId + ')';
    }

    public Participant(@NotNull String conversationId, @NotNull String participantId, @NotNull User user, String str, ParticipantJoinedEventContent participantJoinedEventContent, ParticipantLeaveEventContent participantLeaveEventContent, ParticipantUpdateEventContent participantUpdateEventContent, @NotNull String partnerId, String str2, String str3) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        this.conversationId = conversationId;
        this.participantId = participantId;
        this.user = user;
        this.author = str;
        this.joinContent = participantJoinedEventContent;
        this.leaveContent = participantLeaveEventContent;
        this.updateContent = participantUpdateEventContent;
        this.partnerId = partnerId;
        this.participantType = str2;
        this.cpUserId = str3;
    }

    public /* synthetic */ Participant(String str, String str2, User user, String str3, ParticipantJoinedEventContent participantJoinedEventContent, ParticipantLeaveEventContent participantLeaveEventContent, ParticipantUpdateEventContent participantUpdateEventContent, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? new User((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, (Map) null, (ArrayList) null, 2047, (DefaultConstructorMarker) null) : user, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : participantJoinedEventContent, (i14 & 32) != 0 ? null : participantLeaveEventContent, (i14 & 64) != 0 ? null : participantUpdateEventContent, str4, (i14 & 256) != 0 ? null : str5, (i14 & 512) != 0 ? null : str6);
    }
}
