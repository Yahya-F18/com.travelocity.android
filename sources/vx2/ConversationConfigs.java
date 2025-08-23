package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.realtime.Presence;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AuthenticationConfigInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationConfigs.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u001bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b!\u0010\u001bR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lvx2/s;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "conversationAuth", "participant", Presence.GET_CLIENTID, "Lvx2/s0;", "webSocketConfigs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvx2/s0;)V", "Lma/w0;", "Lmd0/km;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/w0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "h", "(Ljava/lang/String;)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "getParticipant", "setParticipant", PhoneLaunchActivity.TAG, "e", "Lvx2/s0;", "()Lvx2/s0;", "i", "(Lvx2/s0;)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.s, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ConversationConfigs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String conversationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String conversationAuth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public String participant;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String clientId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public WebSocketConfigs webSocketConfigs;

    public ConversationConfigs() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AuthenticationConfigInput> m246613a() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146519c(new AuthenticationConfigInput(companion.m146519c(this.conversationAuth), null, 2, null));
    }

    /* renamed from: b, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* renamed from: c, reason: from getter */
    public final String getConversationAuth() {
        return this.conversationAuth;
    }

    /* renamed from: d, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: e, reason: from getter */
    public final WebSocketConfigs getWebSocketConfigs() {
        return this.webSocketConfigs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationConfigs)) {
            return false;
        }
        ConversationConfigs conversationConfigs = (ConversationConfigs) other;
        return Intrinsics.m123810e(this.conversationId, conversationConfigs.conversationId) && Intrinsics.m123810e(this.conversationAuth, conversationConfigs.conversationAuth) && Intrinsics.m123810e(this.participant, conversationConfigs.participant) && Intrinsics.m123810e(this.clientId, conversationConfigs.clientId) && Intrinsics.m123810e(this.webSocketConfigs, conversationConfigs.webSocketConfigs);
    }

    /* renamed from: f */
    public final void m246618f(String str) {
        this.clientId = str;
    }

    /* renamed from: g */
    public final void m246619g(String str) {
        this.conversationAuth = str;
    }

    /* renamed from: h */
    public final void m246620h(String str) {
        this.conversationId = str;
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.conversationAuth;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.participant;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clientId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        WebSocketConfigs webSocketConfigs = this.webSocketConfigs;
        return iHashCode4 + (webSocketConfigs != null ? webSocketConfigs.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m246621i(WebSocketConfigs webSocketConfigs) {
        this.webSocketConfigs = webSocketConfigs;
    }

    @NotNull
    public String toString() {
        return "ConversationConfigs(conversationId=" + this.conversationId + ", conversationAuth=" + this.conversationAuth + ", participant=" + this.participant + ", clientId=" + this.clientId + ", webSocketConfigs=" + this.webSocketConfigs + ")";
    }

    public ConversationConfigs(String str, String str2, String str3, String str4, WebSocketConfigs webSocketConfigs) {
        this.conversationId = str;
        this.conversationAuth = str2;
        this.participant = str3;
        this.clientId = str4;
        this.webSocketConfigs = webSocketConfigs;
    }

    public /* synthetic */ ConversationConfigs(String str, String str2, String str3, String str4, WebSocketConfigs webSocketConfigs, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : webSocketConfigs);
    }
}
