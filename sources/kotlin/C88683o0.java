package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC88641a0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: RefreshPageSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lzv1/o0;", "Lvj0/c;", "Lzv1/a0$b;", "", "", "toast", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzv1/a0$b;", "b", "()Lzv1/a0$b;", "topic", "Lkotlin/Unit;", "()Lkotlin/Unit;", "payload", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv1.o0 */
/* loaded from: classes18.dex */
public final class C88683o0 implements InterfaceC77834c<AbstractC88641a0.Toast, Unit> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC88641a0.Toast topic;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Unit payload;

    public C88683o0(@NotNull String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.topic = new AbstractC88641a0.Toast(toast);
        this.payload = Unit.f159932a;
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
    public AbstractC88641a0.Toast getTopic() {
        return this.topic;
    }
}
