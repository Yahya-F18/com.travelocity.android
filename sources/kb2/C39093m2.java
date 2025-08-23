package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsToolbar;
import s30.TripsViewHeader;

/* compiled from: TripsViewHeaderVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/rp;", "Lkb2/l2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/rp;)Lkb2/l2;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.m2 */
/* loaded from: classes19.dex */
public final class C39093m2 {
    @NotNull
    /* renamed from: a */
    public static final TripsViewHeaderVM m116769a(@NotNull TripsViewHeader tripsViewHeader) {
        TripsToolbar tripsToolbar;
        Intrinsics.checkNotNullParameter(tripsViewHeader, "<this>");
        String primary = tripsViewHeader.getPrimary();
        List<String> listM212336c = tripsViewHeader.m212336c();
        TripsViewHeader.Toolbar toolbar = tripsViewHeader.getToolbar();
        return new TripsViewHeaderVM(primary, listM212336c, (toolbar == null || (tripsToolbar = toolbar.getTripsToolbar()) == null) ? null : C39073h2.m116685a(tripsToolbar));
    }
}
