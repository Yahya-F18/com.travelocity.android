package mr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: LobSelectorSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lmr1/c;", "Lvj0/c;", "Lmd0/s73;", "", "topic", "payload", "<init>", "(Lmd0/s73;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/s73;", "()Lmd0/s73;", "b", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mr1.c */
/* loaded from: classes18.dex */
public final class C53094c implements InterfaceC77834c<s73, Object> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final s73 topic;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object payload;

    public C53094c(@NotNull s73 topic, Object obj) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = obj;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public s73 getTopic() {
        return this.topic;
    }

    @Override // vj0.InterfaceC77834c
    public Object getPayload() {
        return this.payload;
    }

    public /* synthetic */ C53094c(s73 s73Var, Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(s73Var, (i14 & 2) != 0 ? null : obj);
    }
}
