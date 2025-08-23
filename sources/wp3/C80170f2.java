package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.TileOverlay;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wp3.InterfaceC80182j0;

/* compiled from: TileOverlay.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lwp3/f2;", "Lwp3/j0;", "Lcom/google/android/gms/maps/model/TileOverlay;", "tileOverlay", "Lwp3/g2;", "tileOverlayState", "Lkotlin/Function1;", "", "onTileOverlayClick", "<init>", "(Lcom/google/android/gms/maps/model/TileOverlay;Lwp3/g2;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/google/android/gms/maps/model/TileOverlay;", "d", "()Lcom/google/android/gms/maps/model/TileOverlay;", PhoneLaunchActivity.TAG, "(Lcom/google/android/gms/maps/model/TileOverlay;)V", "Lwp3/g2;", "getTileOverlayState", "()Lwp3/g2;", "setTileOverlayState", "(Lwp3/g2;)V", "Lkotlin/jvm/functions/Function1;", "getOnTileOverlayClick", "()Lkotlin/jvm/functions/Function1;", "e", "(Lkotlin/jvm/functions/Function1;)V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.f2 */
/* loaded from: classes10.dex */
public final class C80170f2 implements InterfaceC80182j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public TileOverlay tileOverlay;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C80174g2 tileOverlayState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Function1<? super TileOverlay, Unit> onTileOverlayClick;

    public C80170f2(@NotNull TileOverlay tileOverlay, @NotNull C80174g2 tileOverlayState, @NotNull Function1<? super TileOverlay, Unit> onTileOverlayClick) {
        Intrinsics.checkNotNullParameter(tileOverlay, "tileOverlay");
        Intrinsics.checkNotNullParameter(tileOverlayState, "tileOverlayState");
        Intrinsics.checkNotNullParameter(onTileOverlayClick, "onTileOverlayClick");
        this.tileOverlay = tileOverlay;
        this.tileOverlayState = tileOverlayState;
        this.onTileOverlayClick = onTileOverlayClick;
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: a */
    public void mo253294a() {
        InterfaceC80182j0.a.m253374b(this);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: b */
    public void mo253295b() {
        this.tileOverlay.remove();
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: c */
    public void mo253296c() {
        this.tileOverlayState.m253344a(this.tileOverlay);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TileOverlay getTileOverlay() {
        return this.tileOverlay;
    }

    /* renamed from: e */
    public final void m253338e(@NotNull Function1<? super TileOverlay, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onTileOverlayClick = function1;
    }

    /* renamed from: f */
    public final void m253339f(@NotNull TileOverlay tileOverlay) {
        Intrinsics.checkNotNullParameter(tileOverlay, "<set-?>");
        this.tileOverlay = tileOverlay;
    }
}
