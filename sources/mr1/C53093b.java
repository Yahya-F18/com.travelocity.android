package mr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import mr1.AbstractC53096e;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: LodgingPropertySignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lmr1/b;", "Lvj0/c;", "Lmr1/e$b;", "", "payload", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Ljava/lang/Boolean;", "b", "Lmr1/e$b;", "()Lmr1/e$b;", "topic", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mr1.b */
/* loaded from: classes18.dex */
public final class C53093b implements InterfaceC77834c<AbstractC53096e.b, Boolean> {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC53096e.b topic = AbstractC53096e.b.f212927a;

    public C53093b(boolean z14) {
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
    public AbstractC53096e.b getTopic() {
        return this.topic;
    }
}
