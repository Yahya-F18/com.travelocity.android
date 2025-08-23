package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlMessageFlagsInput.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lmd0/t25;", "", "Lma/w0;", "", "actionType", "", "disableUserInput", "sourceMessageId", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.t25, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class VirtualAgentControlMessageFlagsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> actionType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> disableUserInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> sourceMessageId;

    public VirtualAgentControlMessageFlagsInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m158366a() {
        return this.actionType;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m158367b() {
        return this.disableUserInput;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m158368c() {
        return this.sourceMessageId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlMessageFlagsInput)) {
            return false;
        }
        VirtualAgentControlMessageFlagsInput virtualAgentControlMessageFlagsInput = (VirtualAgentControlMessageFlagsInput) other;
        return Intrinsics.m123810e(this.actionType, virtualAgentControlMessageFlagsInput.actionType) && Intrinsics.m123810e(this.disableUserInput, virtualAgentControlMessageFlagsInput.disableUserInput) && Intrinsics.m123810e(this.sourceMessageId, virtualAgentControlMessageFlagsInput.sourceMessageId);
    }

    public int hashCode() {
        return (((this.actionType.hashCode() * 31) + this.disableUserInput.hashCode()) * 31) + this.sourceMessageId.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlMessageFlagsInput(actionType=" + this.actionType + ", disableUserInput=" + this.disableUserInput + ", sourceMessageId=" + this.sourceMessageId + ")";
    }

    public VirtualAgentControlMessageFlagsInput(@NotNull AbstractC46506w0<String> actionType, @NotNull AbstractC46506w0<Boolean> disableUserInput, @NotNull AbstractC46506w0<String> sourceMessageId) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(disableUserInput, "disableUserInput");
        Intrinsics.checkNotNullParameter(sourceMessageId, "sourceMessageId");
        this.actionType = actionType;
        this.disableUserInput = disableUserInput;
        this.sourceMessageId = sourceMessageId;
    }

    public /* synthetic */ VirtualAgentControlMessageFlagsInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
