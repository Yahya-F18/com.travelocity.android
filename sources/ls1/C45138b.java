package ls1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls1.AbstractC45137a;
import ms1.MarkConversationAsSeenPayload;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: CommunicationCenterSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lls1/b;", "Lvj0/c;", "Lls1/a$a;", "Lms1/a;", "payload", "<init>", "(Lms1/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lms1/a;", "()Lms1/a;", "b", "Lls1/a$a;", "()Lls1/a$a;", "topic", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ls1.b */
/* loaded from: classes18.dex */
public final class C45138b implements InterfaceC77834c<AbstractC45137a.a, MarkConversationAsSeenPayload> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final MarkConversationAsSeenPayload payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC45137a.a topic;

    public C45138b(@NotNull MarkConversationAsSeenPayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
        this.topic = AbstractC45137a.a.f181391a;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public MarkConversationAsSeenPayload getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC45137a.a getTopic() {
        return this.topic;
    }
}
