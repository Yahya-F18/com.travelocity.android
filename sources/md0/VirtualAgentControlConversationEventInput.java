package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlConversationEventInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR(\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001e"}, m122960d2 = {"Lmd0/i15;", "", "Lma/w0;", "Lmd0/ht0;", "content", "Lmd0/s15;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lmd0/iq4;", "typingIndicator", "<init>", "(Lma/w0;Lmd0/s15;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/s15;", "()Lmd0/s15;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getTypingIndicator$annotations", "()V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.i15, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class VirtualAgentControlConversationEventInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EventContentInput> content;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final s15 eventType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TypingIndicatorEventContentInput> typingIndicator;

    public VirtualAgentControlConversationEventInput(@NotNull AbstractC46506w0<EventContentInput> content, @NotNull s15 eventType, @NotNull AbstractC46506w0<TypingIndicatorEventContentInput> typingIndicator) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(typingIndicator, "typingIndicator");
        this.content = content;
        this.eventType = eventType;
        this.typingIndicator = typingIndicator;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<EventContentInput> m151389a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final s15 getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<TypingIndicatorEventContentInput> m151391c() {
        return this.typingIndicator;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlConversationEventInput)) {
            return false;
        }
        VirtualAgentControlConversationEventInput virtualAgentControlConversationEventInput = (VirtualAgentControlConversationEventInput) other;
        return Intrinsics.m123810e(this.content, virtualAgentControlConversationEventInput.content) && this.eventType == virtualAgentControlConversationEventInput.eventType && Intrinsics.m123810e(this.typingIndicator, virtualAgentControlConversationEventInput.typingIndicator);
    }

    public int hashCode() {
        return (((this.content.hashCode() * 31) + this.eventType.hashCode()) * 31) + this.typingIndicator.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlConversationEventInput(content=" + this.content + ", eventType=" + this.eventType + ", typingIndicator=" + this.typingIndicator + ")";
    }

    public /* synthetic */ VirtualAgentControlConversationEventInput(AbstractC46506w0 abstractC46506w0, s15 s15Var, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, s15Var, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
