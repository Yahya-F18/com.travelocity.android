package rs1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rs1.AbstractC65923a;
import vj0.InterfaceC77834c;

/* compiled from: InboxSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lrs1/b;", "Lvj0/c;", "Lrs1/a;", "", "Lrs1/a$a;", "topic", "payload", "<init>", "(Lrs1/a$a;Lkotlin/Unit;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrs1/a$a;", "b", "()Lrs1/a$a;", "Lkotlin/Unit;", "()Lkotlin/Unit;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rs1.b */
/* loaded from: classes18.dex */
public final class C65924b implements InterfaceC77834c<AbstractC65923a, Unit> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC65923a.a topic;

    /* renamed from: b, reason: from kotlin metadata */
    public final Unit payload;

    public C65924b(@NotNull AbstractC65923a.a topic, Unit unit) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = unit;
    }

    @Override // vj0.InterfaceC77834c
    /* renamed from: a, reason: from getter */
    public Unit getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC65923a.a getTopic() {
        return this.topic;
    }

    public /* synthetic */ C65924b(AbstractC65923a.a aVar, Unit unit, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC65923a.a.f264820a : aVar, (i14 & 2) != 0 ? null : unit);
    }
}
