package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: FastTrackSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\n¨\u0006\f"}, m122960d2 = {"Ly12/t;", "Lvj0/c;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "signalId", "getPayload", "()Ljava/lang/Object;", "payload", "()Ljava/lang/String;", "topic", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.t */
/* loaded from: classes19.dex */
public final class C84650t implements InterfaceC77834c<String, Object> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String signalId;

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter and merged with bridge method [inline-methods] */
    public String getTopic() {
        return this.signalId;
    }

    @Override // vj0.InterfaceC77834c
    public Object getPayload() {
        return null;
    }
}
