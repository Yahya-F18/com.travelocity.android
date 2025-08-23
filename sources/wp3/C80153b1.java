package wp3;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.GoogleMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: MapUpdater.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/r0;", "Landroidx/compose/foundation/layout/f1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/r0;Landroidx/compose/foundation/layout/f1;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* renamed from: wp3.b1 */
/* loaded from: classes10.dex */
public final class C80153b1 extends Lambda implements Function2<C80206r0, InterfaceC2006f1, Unit> {

    /* renamed from: d */
    public final /* synthetic */ GoogleMap f331178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80153b1(GoogleMap googleMap) {
        super(2);
        this.f331178d = googleMap;
    }

    /* renamed from: a */
    public final void m253293a(@NotNull C80206r0 set, @NotNull InterfaceC2006f1 it) {
        Intrinsics.checkNotNullParameter(set, "$this$set");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC42755d density = set.getDensity();
        this.f331178d.setPadding(density.mo6757S0(it.mo7410b(set.getLayoutDirection())), density.mo6757S0(it.getTop()), density.mo6757S0(it.mo7411c(set.getLayoutDirection())), density.mo6757S0(it.getBottom()));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C80206r0 c80206r0, InterfaceC2006f1 interfaceC2006f1) {
        m253293a(c80206r0, interfaceC2006f1);
        return Unit.f159932a;
    }
}
