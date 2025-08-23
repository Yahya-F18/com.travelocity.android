package wp3;

import com.google.android.gms.maps.model.IndoorBuilding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapClickListeners.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lwp3/p;", "", "", "onIndoorBuildingFocused", "()V", "Lcom/google/android/gms/maps/model/IndoorBuilding;", "building", "onIndoorLevelActivated", "(Lcom/google/android/gms/maps/model/IndoorBuilding;)V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.p */
/* loaded from: classes10.dex */
public interface InterfaceC80199p {
    void onIndoorBuildingFocused();

    void onIndoorLevelActivated(@NotNull IndoorBuilding building);

    /* compiled from: MapClickListeners.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wp3.p$a */
    public static final class a {
        /* renamed from: b */
        public static void m253423b(@NotNull InterfaceC80199p interfaceC80199p, @NotNull IndoorBuilding building) {
            Intrinsics.checkNotNullParameter(building, "building");
        }

        /* renamed from: a */
        public static void m253422a(@NotNull InterfaceC80199p interfaceC80199p) {
        }
    }
}
