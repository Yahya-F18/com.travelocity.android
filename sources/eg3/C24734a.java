package eg3;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoverTabLoadingSpinnerDisplayController.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\u0006R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Leg3/a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Law3/e0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/e0;", "_spinnerVisibleState", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "spinnerVisibleState", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eg3.a */
/* loaded from: classes6.dex */
public final class C24734a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _spinnerVisibleState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> spinnerVisibleState;

    public C24734a() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._spinnerVisibleState = interfaceC5597e0M25784a;
        this.spinnerVisibleState = interfaceC5597e0M25784a;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5625s0<Boolean> m73410a() {
        return this.spinnerVisibleState;
    }

    /* renamed from: b */
    public final Object m73411b(@NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._spinnerVisibleState.emit(Boxing.m123669a(false), continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    /* renamed from: c */
    public final Object m73412c(@NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._spinnerVisibleState.emit(Boxing.m123669a(true), continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }
}
