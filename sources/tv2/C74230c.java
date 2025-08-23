package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ta0.TripsUIManageParticipantsSheetSection;

/* compiled from: TripsEGSignal.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ltv2/c;", "Ltv2/l0;", "", "Lta0/o0;", "payload", "<init>", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Ltv2/r0;", "b", "Ltv2/r0;", "()Ltv2/r0;", "topic", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.c */
/* loaded from: classes2.dex */
public final class C74230c extends AbstractC74249l0<List<? extends TripsUIManageParticipantsSheetSection>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<TripsUIManageParticipantsSheetSection> payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC74261r0 topic;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74230c(@NotNull List<TripsUIManageParticipantsSheetSection> payload) {
        super(null);
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
        this.topic = EnumC74261r0.f300068K;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<TripsUIManageParticipantsSheetSection> getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public EnumC74261r0 getTopic() {
        return this.topic;
    }
}
