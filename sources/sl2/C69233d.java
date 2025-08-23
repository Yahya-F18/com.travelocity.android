package sl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sl2.AbstractC69280s;
import vj0.InterfaceC77834c;

/* compiled from: ProductSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lsl2/d;", "Lvj0/c;", "Lsl2/s;", "", "topic", "payload", "<init>", "(Lsl2/s;Lkotlin/Unit;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsl2/s;", "b", "()Lsl2/s;", "Lkotlin/Unit;", "()Lkotlin/Unit;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl2.d */
/* loaded from: classes2.dex */
public final class C69233d implements InterfaceC77834c<AbstractC69280s, Unit> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC69280s topic;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Unit payload;

    /* JADX WARN: Multi-variable type inference failed */
    public C69233d() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public Unit getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC69280s getTopic() {
        return this.topic;
    }

    public C69233d(@NotNull AbstractC69280s topic, @NotNull Unit payload) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.topic = topic;
        this.payload = payload;
    }

    public /* synthetic */ C69233d(AbstractC69280s abstractC69280s, Unit unit, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC69280s.a.f277662a : abstractC69280s, (i14 & 2) != 0 ? Unit.f159932a : unit);
    }
}
