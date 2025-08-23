package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;

/* compiled from: ChatModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lvx2/d0;", "", "<init>", "()V", "", "Lvx2/c0;", "participants", "", "b", "(Ljava/util/List;)V", "Ly0/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly0/v;", "getMutableParticipants", "()Ly0/v;", "mutableParticipants", "Ljava/util/List;", "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.d0 */
/* loaded from: classes2.dex */
public final class C78508d0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<ParticipantData> mutableParticipants;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<ParticipantData> participants;

    public C78508d0() {
        SnapshotStateList<ParticipantData> snapshotStateListM167619f = C53493s2.m167619f();
        this.mutableParticipants = snapshotStateListM167619f;
        this.participants = snapshotStateListM167619f;
    }

    @NotNull
    /* renamed from: a */
    public final List<ParticipantData> m246469a() {
        return this.participants;
    }

    /* renamed from: b */
    public final void m246470b(@NotNull List<ParticipantData> participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        this.mutableParticipants.clear();
        this.mutableParticipants.addAll(participants);
    }
}
