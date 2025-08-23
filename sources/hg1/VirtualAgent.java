package hg1;

import com.expedia.communications.activity.ConversationActivityKt;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgent.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u0011\u0016B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, m122960d2 = {"Lhg1/e;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "conversationType", "messageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getConversationId", "setConversationId", "(Ljava/lang/String;)V", "b", "getConversationType", "setConversationType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getMessageId", "setMessageId", "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hg1.e, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class VirtualAgent {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f120609e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ConversationActivityKt.CONVERSATION_ID_ARG)
    public String conversationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("conversation_type")
    public String conversationType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("message_id")
    public String messageId;

    /* compiled from: VirtualAgent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhg1/e$a;", "", "<init>", "()V", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "b", "(Ljava/lang/String;)Lhg1/e$a;", "conversationType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "messageId", "d", "Lhg1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhg1/e;", "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hg1.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public String conversationId;

        /* renamed from: b, reason: from kotlin metadata */
        public String conversationType;

        /* renamed from: c, reason: from kotlin metadata */
        public String messageId;

        @NotNull
        /* renamed from: a */
        public final VirtualAgent m94968a() {
            return new VirtualAgent(this.conversationId, this.conversationType, this.messageId);
        }

        @NotNull
        /* renamed from: b */
        public final a m94969b(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m94970c(String conversationType) {
            this.conversationType = conversationType;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m94971d(String messageId) {
            this.messageId = messageId;
            return this;
        }
    }

    /* compiled from: VirtualAgent.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lhg1/e$b;", "", "<init>", "()V", "Lhg1/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhg1/e$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hg1.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m94972a() {
            return new a();
        }

        public Companion() {
        }
    }

    public VirtualAgent() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgent)) {
            return false;
        }
        VirtualAgent virtualAgent = (VirtualAgent) other;
        return Intrinsics.m123810e(this.conversationId, virtualAgent.conversationId) && Intrinsics.m123810e(this.conversationType, virtualAgent.conversationType) && Intrinsics.m123810e(this.messageId, virtualAgent.messageId);
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.conversationType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.messageId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VirtualAgent(conversationId=" + this.conversationId + ", conversationType=" + this.conversationType + ", messageId=" + this.messageId + ")";
    }

    public VirtualAgent(String str, String str2, String str3) {
        this.conversationId = str;
        this.conversationType = str2;
        this.messageId = str3;
    }

    public /* synthetic */ VirtualAgent(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}
