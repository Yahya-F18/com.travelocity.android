package wp3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.GroundOverlay;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import wp3.InterfaceC80182j0;

/* compiled from: GroundOverlay.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lwp3/o;", "Lwp3/j0;", "", "b", "()V", "Lcom/google/android/gms/maps/model/GroundOverlay;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/google/android/gms/maps/model/GroundOverlay;", "d", "()Lcom/google/android/gms/maps/model/GroundOverlay;", "groundOverlay", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "setOnGroundOverlayClick", "(Lkotlin/jvm/functions/Function1;)V", "onGroundOverlayClick", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.o */
/* loaded from: classes10.dex */
public final class C80196o implements InterfaceC80182j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GroundOverlay groundOverlay;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Function1<? super GroundOverlay, Unit> onGroundOverlayClick;

    @Override // wp3.InterfaceC80182j0
    /* renamed from: a */
    public void mo253294a() {
        InterfaceC80182j0.a.m253374b(this);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: b */
    public void mo253295b() {
        this.groundOverlay.remove();
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: c */
    public void mo253296c() {
        InterfaceC80182j0.a.m253373a(this);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final GroundOverlay getGroundOverlay() {
        return this.groundOverlay;
    }

    @NotNull
    /* renamed from: e */
    public final Function1<GroundOverlay, Unit> m253420e() {
        return this.onGroundOverlayClick;
    }
}
