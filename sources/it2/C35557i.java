package it2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import it2.AbstractC35551c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: CoachmarkSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lit2/i;", "Lvj0/c;", "Lit2/c$b;", "Lit2/h;", "coachMarkState", "<init>", "(Lit2/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lit2/h;", "()Lit2/h;", "payload", "b", "Lit2/c$b;", "()Lit2/c$b;", "topic", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: it2.i */
/* loaded from: classes2.dex */
public final class C35557i implements InterfaceC77834c<AbstractC35551c.b, ShowCoachMarkData> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ShowCoachMarkData payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC35551c.b topic;

    public C35557i(@NotNull ShowCoachMarkData coachMarkState) {
        Intrinsics.checkNotNullParameter(coachMarkState, "coachMarkState");
        this.payload = coachMarkState;
        this.topic = AbstractC35551c.b.f135847a;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public ShowCoachMarkData getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC35551c.b getTopic() {
        return this.topic;
    }
}
