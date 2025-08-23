package xz2;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import zv3.EnumC88742a;

/* compiled from: DefaultSignalProvider.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lxz2/b;", "Lxz2/c;", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/coroutines/CoroutineContext;", "Law3/d0;", "", "b", "Lkotlin/Lazy;", "getSignalFlow", "()Law3/d0;", "signalFlow", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xz2.b */
/* loaded from: classes2.dex */
public class C84420b implements InterfaceC84421c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext dispatcher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy signalFlow;

    public C84420b(@NotNull CoroutineContext dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        this.signalFlow = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: xz2.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C84420b.m265624b();
            }
        });
    }

    /* renamed from: b */
    public static final InterfaceC5595d0 m265624b() {
        return C5609k0.m25715b(0, 50, EnumC88742a.f367005e, 1, null);
    }

    public /* synthetic */ C84420b(CoroutineContext coroutineContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C84060e1.m264494a() : coroutineContext);
    }
}
