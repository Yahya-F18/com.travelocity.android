package p731x8;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemIdInfoDao.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H'¢\u0006\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0003"}, m122960d2 = {"Lx8/j;", "", "Lx8/i;", "systemIdInfo", "", "h", "(Lx8/i;)V", "", "workSpecId", "", "generation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;I)Lx8/i;", "Lx8/m;", "id", "e", "(Lx8/m;)Lx8/i;", "g", "(Ljava/lang/String;I)V", "i", "(Ljava/lang/String;)V", "d", "(Lx8/m;)V", "", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x8.j */
/* loaded from: classes12.dex */
public interface InterfaceC81804j {

    /* compiled from: SystemIdInfoDao.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x8.j$a */
    public static final class a {
        @Deprecated
        /* renamed from: a */
        public static SystemIdInfo m259118a(@NotNull InterfaceC81804j interfaceC81804j, @NotNull WorkGenerationalId id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            return InterfaceC81804j.super.mo259113e(id4);
        }

        @Deprecated
        /* renamed from: b */
        public static void m259119b(@NotNull InterfaceC81804j interfaceC81804j, @NotNull WorkGenerationalId id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            InterfaceC81804j.super.mo259112d(id4);
        }
    }

    /* renamed from: c */
    SystemIdInfo mo259111c(@NotNull String workSpecId, int generation);

    /* renamed from: d */
    default void mo259112d(@NotNull WorkGenerationalId id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        mo259115g(id4.getWorkSpecId(), id4.getGeneration());
    }

    /* renamed from: e */
    default SystemIdInfo mo259113e(@NotNull WorkGenerationalId id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return mo259111c(id4.getWorkSpecId(), id4.getGeneration());
    }

    @NotNull
    /* renamed from: f */
    List<String> mo259114f();

    /* renamed from: g */
    void mo259115g(@NotNull String workSpecId, int generation);

    /* renamed from: h */
    void mo259116h(@NotNull SystemIdInfo systemIdInfo);

    /* renamed from: i */
    void mo259117i(@NotNull String workSpecId);
}
