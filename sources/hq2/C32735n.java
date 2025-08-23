package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: LodgingSearchFormSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\b\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lhq2/n;", "Lvj0/c;", "Lhq2/o;", "", "signal", "formId", "<init>", "(Lhq2/o;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhq2/o;", "b", "()Lhq2/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "topic", "I", "()Ljava/lang/Integer;", "payload", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.n */
/* loaded from: classes2.dex */
public final class C32735n implements InterfaceC77834c<InterfaceC32736o, Integer> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32736o signal;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32736o topic;

    /* renamed from: c, reason: from kotlin metadata */
    public final int payload;

    public C32735n(@NotNull InterfaceC32736o signal, int i14) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.signal = signal;
        this.topic = signal;
        this.payload = i14;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getPayload() {
        return Integer.valueOf(this.payload);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC32736o getSignal() {
        return this.signal;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: c, reason: from getter */
    public InterfaceC32736o getTopic() {
        return this.topic;
    }

    public /* synthetic */ C32735n(InterfaceC32736o interfaceC32736o, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC32736o, (i15 & 2) != 0 ? 0 : i14);
    }
}
