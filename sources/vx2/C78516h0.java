package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.VirtualAgentControlMessageAttributesInput;
import md0.VirtualAgentControlMessageFlagsInput;
import md0.VirtualAgentControlMessageInput;
import org.jetbrains.annotations.NotNull;
import p618te.VacQuickReplyItem;

/* compiled from: utils.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lte/z3$k;", "Lmd0/u25;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lte/z3$k;)Lmd0/u25;", "Lte/z3$g;", "Lmd0/t25;", "b", "(Lte/z3$g;)Lmd0/t25;", "Lte/z3$b;", "Lmd0/r25;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lte/z3$b;)Lmd0/r25;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vx2.h0 */
/* loaded from: classes2.dex */
public final class C78516h0 {
    @NotNull
    /* renamed from: a */
    public static final VirtualAgentControlMessageAttributesInput m246487a(@NotNull VacQuickReplyItem.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new VirtualAgentControlMessageAttributesInput(companion.m146519c(attributes.getIncomingEndChatMessageId()), companion.m146519c(attributes.getTravelerEndChat()));
    }

    @NotNull
    /* renamed from: b */
    public static final VirtualAgentControlMessageFlagsInput m246488b(@NotNull VacQuickReplyItem.Flags flags) {
        Intrinsics.checkNotNullParameter(flags, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new VirtualAgentControlMessageFlagsInput(companion.m146519c(flags.getActionType()), companion.m146519c(flags.getDisableUserInput()), companion.m146519c(flags.getSourceMessageId()));
    }

    @NotNull
    /* renamed from: c */
    public static final VirtualAgentControlMessageInput m246489c(@NotNull VacQuickReplyItem.SendMessage sendMessage) {
        Intrinsics.checkNotNullParameter(sendMessage, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        VacQuickReplyItem.Attributes attributes = sendMessage.getAttributes();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(attributes != null ? m246487a(attributes) : null);
        VacQuickReplyItem.Flags flags = sendMessage.getFlags();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(flags != null ? m246488b(flags) : null);
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(sendMessage.getIntent());
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(sendMessage.getPayload());
        AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(sendMessage.getMessageType());
        AbstractC46506w0 abstractC46506w0M146519c6 = companion.m146519c(sendMessage.getText());
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        String string = uuidRandomUUID.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new VirtualAgentControlMessageInput(null, abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, null, abstractC46506w0M146519c5, abstractC46506w0M146519c4, abstractC46506w0M146519c6, string, 17, null);
    }
}
