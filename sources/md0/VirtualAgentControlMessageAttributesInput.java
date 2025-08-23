package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlMessageAttributesInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/r25;", "", "Lma/w0;", "", "incomingEndChatMessageId", "travelerEndChat", "<init>", "(Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.r25, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class VirtualAgentControlMessageAttributesInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> incomingEndChatMessageId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> travelerEndChat;

    /* JADX WARN: Multi-variable type inference failed */
    public VirtualAgentControlMessageAttributesInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m156564a() {
        return this.incomingEndChatMessageId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m156565b() {
        return this.travelerEndChat;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlMessageAttributesInput)) {
            return false;
        }
        VirtualAgentControlMessageAttributesInput virtualAgentControlMessageAttributesInput = (VirtualAgentControlMessageAttributesInput) other;
        return Intrinsics.m123810e(this.incomingEndChatMessageId, virtualAgentControlMessageAttributesInput.incomingEndChatMessageId) && Intrinsics.m123810e(this.travelerEndChat, virtualAgentControlMessageAttributesInput.travelerEndChat);
    }

    public int hashCode() {
        return (this.incomingEndChatMessageId.hashCode() * 31) + this.travelerEndChat.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlMessageAttributesInput(incomingEndChatMessageId=" + this.incomingEndChatMessageId + ", travelerEndChat=" + this.travelerEndChat + ")";
    }

    public VirtualAgentControlMessageAttributesInput(@NotNull AbstractC46506w0<String> incomingEndChatMessageId, @NotNull AbstractC46506w0<String> travelerEndChat) {
        Intrinsics.checkNotNullParameter(incomingEndChatMessageId, "incomingEndChatMessageId");
        Intrinsics.checkNotNullParameter(travelerEndChat, "travelerEndChat");
        this.incomingEndChatMessageId = incomingEndChatMessageId;
        this.travelerEndChat = travelerEndChat;
    }

    public /* synthetic */ VirtualAgentControlMessageAttributesInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
