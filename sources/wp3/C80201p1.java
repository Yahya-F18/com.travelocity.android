package wp3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapUpdater.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/r0;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/r0;Ljava/lang/String;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* renamed from: wp3.p1 */
/* loaded from: classes10.dex */
public final class C80201p1 extends Lambda implements Function2<C80206r0, String, Unit> {

    /* renamed from: d */
    public static final C80201p1 f331422d = new C80201p1();

    public C80201p1() {
        super(2);
    }

    /* renamed from: a */
    public final void m253424a(@NotNull C80206r0 update, String str) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        update.m253448o(str);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C80206r0 c80206r0, String str) {
        m253424a(c80206r0, str);
        return Unit.f159932a;
    }
}
