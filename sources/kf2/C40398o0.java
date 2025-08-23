package kf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: AboutTheHost.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\r\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lkf2/o0;", "Lvj0/c;", "", "", "actionId", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "topic", "b", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "payload", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kf2.o0 */
/* loaded from: classes19.dex */
public final class C40398o0 implements InterfaceC77834c<String, Object> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String topic;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object payload;

    public C40398o0(@NotNull String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        this.topic = actionId;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTopic() {
        return this.topic;
    }

    @Override // vj0.InterfaceC77834c
    public Object getPayload() {
        return this.payload;
    }
}
