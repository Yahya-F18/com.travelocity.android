package em1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: BookingServicingReviewRefreshSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001b\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lem1/c;", "Lvj0/c;", "Lem1/b;", "", "payload", "topic", "<init>", "(Ljava/lang/Object;Lem1/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "b", "Lem1/b;", "()Lem1/b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em1.c */
/* loaded from: classes18.dex */
public final class C25169c implements InterfaceC77834c<AbstractC25168b, Object> {

    /* renamed from: a, reason: from kotlin metadata */
    public final Object payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC25168b topic;

    public C25169c(Object obj, @NotNull AbstractC25168b topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.payload = obj;
        this.topic = topic;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public AbstractC25168b getTopic() {
        return this.topic;
    }

    @Override // vj0.InterfaceC77834c
    public Object getPayload() {
        return this.payload;
    }

    public /* synthetic */ C25169c(Object obj, AbstractC25168b abstractC25168b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : obj, abstractC25168b);
    }
}
