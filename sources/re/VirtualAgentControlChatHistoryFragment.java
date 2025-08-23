package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundMessageGroupFragment;
import p618te.VirtualAgentControlMessageLoaderFragment;
import p618te.VirtualAgentControlMessageSeparatorFragment;
import p618te.VirtualAgentControlOutboundMessageElementGroupFragment;

/* compiled from: VirtualAgentControlChatHistoryFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, m122960d2 = {"Lre/pg0;", "Lma/m0;", "", "Lre/pg0$a;", C20312i.f69494e, "", "__typename", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.pg0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VirtualAgentControlChatHistoryFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Message> messages;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: VirtualAgentControlChatHistoryFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001a\u0010$¨\u0006%"}, m122960d2 = {"Lre/pg0$a;", "", "", "__typename", "Lte/g9;", "virtualAgentControlMessageSeparatorFragment", "Lte/d8;", "virtualAgentControlInboundMessageGroupFragment", "Lte/n9;", "virtualAgentControlOutboundMessageElementGroupFragment", "Lte/y8;", "virtualAgentControlMessageLoaderFragment", "<init>", "(Ljava/lang/String;Lte/g9;Lte/d8;Lte/n9;Lte/y8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lte/g9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lte/g9;", "Lte/d8;", "()Lte/d8;", "d", "Lte/n9;", "()Lte/n9;", "Lte/y8;", "()Lte/y8;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pg0$a, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlMessageLoaderFragment virtualAgentControlMessageLoaderFragment;

        public Message(@NotNull String __typename, VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment, VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment, VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment, VirtualAgentControlMessageLoaderFragment virtualAgentControlMessageLoaderFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.virtualAgentControlMessageSeparatorFragment = virtualAgentControlMessageSeparatorFragment;
            this.virtualAgentControlInboundMessageGroupFragment = virtualAgentControlInboundMessageGroupFragment;
            this.virtualAgentControlOutboundMessageElementGroupFragment = virtualAgentControlOutboundMessageElementGroupFragment;
            this.virtualAgentControlMessageLoaderFragment = virtualAgentControlMessageLoaderFragment;
        }

        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlInboundMessageGroupFragment getVirtualAgentControlInboundMessageGroupFragment() {
            return this.virtualAgentControlInboundMessageGroupFragment;
        }

        /* renamed from: b, reason: from getter */
        public final VirtualAgentControlMessageLoaderFragment getVirtualAgentControlMessageLoaderFragment() {
            return this.virtualAgentControlMessageLoaderFragment;
        }

        /* renamed from: c, reason: from getter */
        public final VirtualAgentControlMessageSeparatorFragment getVirtualAgentControlMessageSeparatorFragment() {
            return this.virtualAgentControlMessageSeparatorFragment;
        }

        /* renamed from: d, reason: from getter */
        public final VirtualAgentControlOutboundMessageElementGroupFragment getVirtualAgentControlOutboundMessageElementGroupFragment() {
            return this.virtualAgentControlOutboundMessageElementGroupFragment;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.virtualAgentControlMessageSeparatorFragment, message.virtualAgentControlMessageSeparatorFragment) && Intrinsics.m123810e(this.virtualAgentControlInboundMessageGroupFragment, message.virtualAgentControlInboundMessageGroupFragment) && Intrinsics.m123810e(this.virtualAgentControlOutboundMessageElementGroupFragment, message.virtualAgentControlOutboundMessageElementGroupFragment) && Intrinsics.m123810e(this.virtualAgentControlMessageLoaderFragment, message.virtualAgentControlMessageLoaderFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment = this.virtualAgentControlMessageSeparatorFragment;
            int iHashCode2 = (iHashCode + (virtualAgentControlMessageSeparatorFragment == null ? 0 : virtualAgentControlMessageSeparatorFragment.hashCode())) * 31;
            VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment = this.virtualAgentControlInboundMessageGroupFragment;
            int iHashCode3 = (iHashCode2 + (virtualAgentControlInboundMessageGroupFragment == null ? 0 : virtualAgentControlInboundMessageGroupFragment.hashCode())) * 31;
            VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment = this.virtualAgentControlOutboundMessageElementGroupFragment;
            int iHashCode4 = (iHashCode3 + (virtualAgentControlOutboundMessageElementGroupFragment == null ? 0 : virtualAgentControlOutboundMessageElementGroupFragment.hashCode())) * 31;
            VirtualAgentControlMessageLoaderFragment virtualAgentControlMessageLoaderFragment = this.virtualAgentControlMessageLoaderFragment;
            return iHashCode4 + (virtualAgentControlMessageLoaderFragment != null ? virtualAgentControlMessageLoaderFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", virtualAgentControlMessageSeparatorFragment=" + this.virtualAgentControlMessageSeparatorFragment + ", virtualAgentControlInboundMessageGroupFragment=" + this.virtualAgentControlInboundMessageGroupFragment + ", virtualAgentControlOutboundMessageElementGroupFragment=" + this.virtualAgentControlOutboundMessageElementGroupFragment + ", virtualAgentControlMessageLoaderFragment=" + this.virtualAgentControlMessageLoaderFragment + ")";
        }
    }

    public VirtualAgentControlChatHistoryFragment(@NotNull List<Message> messages, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.messages = messages;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a */
    public final List<Message> m202333a() {
        return this.messages;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlChatHistoryFragment)) {
            return false;
        }
        VirtualAgentControlChatHistoryFragment virtualAgentControlChatHistoryFragment = (VirtualAgentControlChatHistoryFragment) other;
        return Intrinsics.m123810e(this.messages, virtualAgentControlChatHistoryFragment.messages) && Intrinsics.m123810e(this.__typename, virtualAgentControlChatHistoryFragment.__typename);
    }

    public int hashCode() {
        return (this.messages.hashCode() * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlChatHistoryFragment(messages=" + this.messages + ", __typename=" + this.__typename + ")";
    }
}
