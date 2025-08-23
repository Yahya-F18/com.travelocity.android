package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlInboundMessageGroupFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lte/d8;", "Lma/m0;", "", "eyebrow", "", "Lte/d8$a;", C20312i.f69494e, "timeStamp", "__typename", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.d8, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VirtualAgentControlInboundMessageGroupFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String eyebrow;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Message> messages;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String timeStamp;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: VirtualAgentControlInboundMessageGroupFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/d8$a;", "", "", "__typename", "Lte/b8;", "virtualAgentControlInboundMessageFragment", "<init>", "(Ljava/lang/String;Lte/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/b8;", "()Lte/b8;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.d8$a, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragment;

        public Message(@NotNull String __typename, @NotNull VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(virtualAgentControlInboundMessageFragment, "virtualAgentControlInboundMessageFragment");
            this.__typename = __typename;
            this.virtualAgentControlInboundMessageFragment = virtualAgentControlInboundMessageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlInboundMessageFragment getVirtualAgentControlInboundMessageFragment() {
            return this.virtualAgentControlInboundMessageFragment;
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
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.virtualAgentControlInboundMessageFragment, message.virtualAgentControlInboundMessageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.virtualAgentControlInboundMessageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", virtualAgentControlInboundMessageFragment=" + this.virtualAgentControlInboundMessageFragment + ")";
        }
    }

    public VirtualAgentControlInboundMessageGroupFragment(String str, @NotNull List<Message> messages, String str2, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.eyebrow = str;
        this.messages = messages;
        this.timeStamp = str2;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final String getEyebrow() {
        return this.eyebrow;
    }

    @NotNull
    /* renamed from: b */
    public final List<Message> m225506b() {
        return this.messages;
    }

    /* renamed from: c, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlInboundMessageGroupFragment)) {
            return false;
        }
        VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment = (VirtualAgentControlInboundMessageGroupFragment) other;
        return Intrinsics.m123810e(this.eyebrow, virtualAgentControlInboundMessageGroupFragment.eyebrow) && Intrinsics.m123810e(this.messages, virtualAgentControlInboundMessageGroupFragment.messages) && Intrinsics.m123810e(this.timeStamp, virtualAgentControlInboundMessageGroupFragment.timeStamp) && Intrinsics.m123810e(this.__typename, virtualAgentControlInboundMessageGroupFragment.__typename);
    }

    public int hashCode() {
        String str = this.eyebrow;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.messages.hashCode()) * 31;
        String str2 = this.timeStamp;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlInboundMessageGroupFragment(eyebrow=" + this.eyebrow + ", messages=" + this.messages + ", timeStamp=" + this.timeStamp + ", __typename=" + this.__typename + ")";
    }
}
