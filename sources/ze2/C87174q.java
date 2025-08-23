package ze2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p325iv.StayOptionsSegmentedControlsQuery;

/* compiled from: SegmentedControlsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "Liv/d$d;", "Lze2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lze2/p;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ze2.q */
/* loaded from: classes19.dex */
public final class C87174q {
    /* renamed from: a */
    public static final SegmentedControlsData m273883a(@NotNull List<StayOptionsSegmentedControlsQuery.TnlField> list) {
        Object next;
        String value;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((StayOptionsSegmentedControlsQuery.TnlField) next).getKey(), "stay_options_segmented_controls_data")) {
                break;
            }
        }
        StayOptionsSegmentedControlsQuery.TnlField tnlField = (StayOptionsSegmentedControlsQuery.TnlField) next;
        if (tnlField == null || (value = tnlField.getValue()) == null) {
            return null;
        }
        return (SegmentedControlsData) new C19427e().m53906l(value, SegmentedControlsData.class);
    }
}
