package wp3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.GoogleMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapUpdater.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/r0;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/r0;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* renamed from: wp3.z0 */
/* loaded from: classes10.dex */
public final class C80230z0 extends Lambda implements Function2<C80206r0, Float, Unit> {

    /* renamed from: d */
    public final /* synthetic */ GoogleMap f331694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80230z0(GoogleMap googleMap) {
        super(2);
        this.f331694d = googleMap;
    }

    /* renamed from: a */
    public final void m253553a(@NotNull C80206r0 set, float f14) {
        Intrinsics.checkNotNullParameter(set, "$this$set");
        this.f331694d.setMaxZoomPreference(f14);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C80206r0 c80206r0, Float f14) {
        m253553a(c80206r0, f14.floatValue());
        return Unit.f159932a;
    }
}
