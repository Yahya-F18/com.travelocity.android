package com.vacsdk.vacwebsocket.model;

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
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tBC\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012HÇ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J:\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0018J\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0018¨\u0006."}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Recipient;", "", "", "participantId", "Lcom/vacsdk/vacwebsocket/model/User;", RewardsTrackingProviderFactoryKt.USER, "channelId", "participantType", "<init>", "(Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/User;Ljava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/vacsdk/vacwebsocket/model/User;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/Recipient;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/vacsdk/vacwebsocket/model/User;", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/User;Ljava/lang/String;Ljava/lang/String;)Lcom/vacsdk/vacwebsocket/model/Recipient;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getParticipantId", "Lcom/vacsdk/vacwebsocket/model/User;", "getUser", "getChannelId", "getParticipantType", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class Recipient {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String channelId;

    @NotNull
    private final String participantId;

    @NotNull
    private final String participantType;
    private final User user;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Recipient$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/Recipient;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<Recipient> serializer() {
            return Recipient$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ Recipient(int i14, String str, User user, String str2, String str3, C66281s2 c66281s2) {
        if (13 != (i14 & 13)) {
            C66206d2.m207664a(i14, 13, Recipient$$serializer.INSTANCE.getDescriptor());
        }
        this.participantId = str;
        if ((i14 & 2) == 0) {
            this.user = new User((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, (Map) null, (ArrayList) null, 2047, (DefaultConstructorMarker) null);
        } else {
            this.user = user;
        }
        this.channelId = str2;
        this.participantType = str3;
    }

    public static /* synthetic */ Recipient copy$default(Recipient recipient, String str, User user, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = recipient.participantId;
        }
        if ((i14 & 2) != 0) {
            user = recipient.user;
        }
        if ((i14 & 4) != 0) {
            str2 = recipient.channelId;
        }
        if ((i14 & 8) != 0) {
            str3 = recipient.participantType;
        }
        return recipient.copy(str, user, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void write$Self(com.vacsdk.vacwebsocket.model.Recipient r19, qw3.InterfaceC63334d r20, pw3.InterfaceC61517f r21) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 0
            java.lang.String r4 = r0.participantId
            r1.mo196984w(r2, r3, r4)
            r3 = 1
            boolean r4 = r1.mo196960F(r2, r3)
            if (r4 == 0) goto L14
            goto L31
        L14:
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
            if (r4 != 0) goto L38
        L31:
            com.vacsdk.vacwebsocket.model.User$$serializer r4 = com.vacsdk.vacwebsocket.model.User$$serializer.INSTANCE
            com.vacsdk.vacwebsocket.model.User r5 = r0.user
            r1.mo196987z(r2, r3, r4, r5)
        L38:
            r3 = 2
            java.lang.String r4 = r0.channelId
            r1.mo196984w(r2, r3, r4)
            r3 = 3
            java.lang.String r0 = r0.participantType
            r1.mo196984w(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vacsdk.vacwebsocket.model.Recipient.write$Self(com.vacsdk.vacwebsocket.model.Recipient, qw3.d, pw3.f):void");
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    /* renamed from: component2, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getParticipantType() {
        return this.participantType;
    }

    @NotNull
    public final Recipient copy(@NotNull String participantId, User user, @NotNull String channelId, @NotNull String participantType) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(participantType, "participantType");
        return new Recipient(participantId, user, channelId, participantType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Recipient)) {
            return false;
        }
        Recipient recipient = (Recipient) other;
        return Intrinsics.m123810e(this.participantId, recipient.participantId) && Intrinsics.m123810e(this.user, recipient.user) && Intrinsics.m123810e(this.channelId, recipient.channelId) && Intrinsics.m123810e(this.participantType, recipient.participantType);
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final String getParticipantId() {
        return this.participantId;
    }

    @NotNull
    public final String getParticipantType() {
        return this.participantType;
    }

    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = this.participantId.hashCode() * 31;
        User user = this.user;
        return ((((iHashCode + (user == null ? 0 : user.hashCode())) * 31) + this.channelId.hashCode()) * 31) + this.participantType.hashCode();
    }

    @NotNull
    public String toString() {
        return "Recipient(participantId=" + this.participantId + ", user=" + this.user + ", channelId=" + this.channelId + ", participantType=" + this.participantType + ')';
    }

    public Recipient(@NotNull String participantId, User user, @NotNull String channelId, @NotNull String participantType) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(participantType, "participantType");
        this.participantId = participantId;
        this.user = user;
        this.channelId = channelId;
        this.participantType = participantType;
    }

    public /* synthetic */ Recipient(String str, User user, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        User user2;
        if ((i14 & 2) != 0) {
            user2 = new User((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, (Map) null, (ArrayList) null, 2047, (DefaultConstructorMarker) null);
        } else {
            user2 = user;
        }
        this(str, user2, str2, str3);
    }
}
