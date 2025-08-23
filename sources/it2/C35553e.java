package it2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import it2.AbstractC35551c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: CoachmarkSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lit2/e;", "Lvj0/c;", "Lit2/c$a;", "Lit2/d;", "coachMarkState", "<init>", "(Lit2/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lit2/d;", "()Lit2/d;", "payload", "b", "Lit2/c$a;", "()Lit2/c$a;", "topic", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: it2.e */
/* loaded from: classes2.dex */
public final class C35553e implements InterfaceC77834c<AbstractC35551c.a, HideCoachMarkData> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final HideCoachMarkData payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC35551c.a topic;

    public C35553e(@NotNull HideCoachMarkData coachMarkState) {
        Intrinsics.checkNotNullParameter(coachMarkState, "coachMarkState");
        this.payload = coachMarkState;
        this.topic = AbstractC35551c.a.f135846a;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public HideCoachMarkData getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC35551c.a getTopic() {
        return this.topic;
    }
}
