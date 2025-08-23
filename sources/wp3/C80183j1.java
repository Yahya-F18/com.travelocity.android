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
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lwp3/r0;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp3/r0;Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* renamed from: wp3.j1 */
/* loaded from: classes10.dex */
public final class C80183j1 extends Lambda implements Function2<C80206r0, Boolean, Unit> {

    /* renamed from: d */
    public final /* synthetic */ GoogleMap f331309d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80183j1(GoogleMap googleMap) {
        super(2);
        this.f331309d = googleMap;
    }

    /* renamed from: a */
    public final void m253376a(@NotNull C80206r0 set, boolean z14) {
        Intrinsics.checkNotNullParameter(set, "$this$set");
        this.f331309d.getUiSettings().setScrollGesturesEnabledDuringRotateOrZoom(z14);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C80206r0 c80206r0, Boolean bool) {
        m253376a(c80206r0, bool.booleanValue());
        return Unit.f159932a;
    }
}
