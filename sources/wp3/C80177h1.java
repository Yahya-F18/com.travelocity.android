package wp3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: MapUpdater.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/r0;", "Ll2/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/r0;Ll2/d;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* renamed from: wp3.h1 */
/* loaded from: classes10.dex */
public final class C80177h1 extends Lambda implements Function2<C80206r0, InterfaceC42755d, Unit> {

    /* renamed from: d */
    public static final C80177h1 f331293d = new C80177h1();

    public C80177h1() {
        super(2);
    }

    /* renamed from: a */
    public final void m253370a(@NotNull C80206r0 update, @NotNull InterfaceC42755d it) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        Intrinsics.checkNotNullParameter(it, "it");
        update.m253449p(it);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C80206r0 c80206r0, InterfaceC42755d interfaceC42755d) {
        m253370a(c80206r0, interfaceC42755d);
        return Unit.f159932a;
    }
}
