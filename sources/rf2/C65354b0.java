package rf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: PropertyDetailsSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lrf2/b0;", "Lvj0/c;", "", "", "topic", "payload", "<init>", "(Ljava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Z", "()Ljava/lang/Boolean;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf2.b0 */
/* loaded from: classes19.dex */
public final class C65354b0 implements InterfaceC77834c<String, Boolean> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String topic;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean payload;

    public C65354b0(@NotNull String topic, boolean z14) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = z14;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean getPayload() {
        return Boolean.valueOf(this.payload);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getTopic() {
        return this.topic;
    }

    public /* synthetic */ C65354b0(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "STANDOUT_STAYS_RIBBON" : str, z14);
    }
}
