package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv2.AbstractC74267u0;
import u90.TripsUIItineraryItemSaveToggle;

/* compiled from: TripsUIMutationBookableItineraryItemPayload.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "saving", "Lu90/e5;", "toggle", "Ltv2/u0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLu90/e5;)Ltv2/u0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.v0 */
/* loaded from: classes2.dex */
public final class C74269v0 {
    @NotNull
    /* renamed from: a */
    public static final AbstractC74267u0 m234039a(boolean z14, @NotNull TripsUIItineraryItemSaveToggle toggle) {
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        if (z14 && toggle.getTripsUISaveItineraryItem() != null) {
            return new AbstractC74267u0.Save(toggle.getTripsUISaveItineraryItem().getPrimer());
        }
        if (!z14 && toggle.getTripsUIUnsaveItineraryItem() != null) {
            return new AbstractC74267u0.Unsave(toggle.getTripsUIUnsaveItineraryItem().getPrimer());
        }
        throw new IllegalStateException(("TripsUIMutationBookableItineraryItemPayload(saving = " + z14 + ") cannot be created for the TripsUIItineraryItemSaveToggle state provided: " + toggle).toString());
    }
}
