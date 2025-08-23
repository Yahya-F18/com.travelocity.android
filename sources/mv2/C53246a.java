package mv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;

/* compiled from: TripOverviewTabIdProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028AX\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmv2/a;", "", "Ly0/v;", "", "mutableTabIdList", "<init>", "(Ly0/v;)V", "tabId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Z", "", "ids", "", "b", "(Ljava/util/Set;)V", "Ly0/v;", "getMutableTabIdList$trips_productionRelease", "()Ly0/v;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mv2.a */
/* loaded from: classes2.dex */
public final class C53246a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<String> mutableTabIdList;

    /* JADX WARN: Multi-variable type inference failed */
    public C53246a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final boolean m167036a(@NotNull String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.mutableTabIdList.contains(tabId);
    }

    /* renamed from: b */
    public final void m167037b(@NotNull Set<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.mutableTabIdList.clear();
        this.mutableTabIdList.addAll(ids);
    }

    public C53246a(@NotNull SnapshotStateList<String> mutableTabIdList) {
        Intrinsics.checkNotNullParameter(mutableTabIdList, "mutableTabIdList");
        this.mutableTabIdList = mutableTabIdList;
    }

    public /* synthetic */ C53246a(SnapshotStateList snapshotStateList, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C53493s2.m167619f() : snapshotStateList);
    }
}
