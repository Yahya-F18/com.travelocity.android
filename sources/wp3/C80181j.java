package wp3;

import com.google.android.gms.maps.model.IndoorBuilding;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wp3.InterfaceC80199p;

/* compiled from: MapClickListeners.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwp3/j;", "Lwp3/p;", "<init>", "()V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.j */
/* loaded from: classes10.dex */
public final class C80181j implements InterfaceC80199p {

    /* renamed from: a */
    @NotNull
    public static final C80181j f331308a = new C80181j();

    @Override // wp3.InterfaceC80199p
    public void onIndoorBuildingFocused() {
        InterfaceC80199p.a.m253422a(this);
    }

    @Override // wp3.InterfaceC80199p
    public void onIndoorLevelActivated(@NotNull IndoorBuilding indoorBuilding) {
        InterfaceC80199p.a.m253423b(this, indoorBuilding);
    }
}
