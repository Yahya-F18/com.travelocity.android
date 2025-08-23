package v80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import v80.TripsUITripItemRideShareSummaryResponse;

/* compiled from: TripsUITripItemRideShareSummaryResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lv80/v0;", "Lma/a;", "Lv80/r0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lv80/r0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lv80/r0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v80.v0 */
/* loaded from: classes16.dex */
public final class C77401v0 implements InterfaceC46460a<TripsUITripItemRideShareSummaryResponse> {

    /* renamed from: a */
    @NotNull
    public static final C77401v0 f314479a = new C77401v0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "primary", "secondary", "locationSelectorGroup", "requestLocation");

    /* renamed from: c */
    public static final int f314481c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUITripItemRideShareSummaryResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUITripItemRideShareSummaryResponse.Badge badge = null;
        String strFromJson = null;
        String strFromJson2 = null;
        TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup locationSelectorGroup = null;
        TripsUITripItemRideShareSummaryResponse.RequestLocation requestLocation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                badge = (TripsUITripItemRideShareSummaryResponse.Badge) C46463b.m146338b(C46463b.m146339c(C77395s0.f314461a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                locationSelectorGroup = (TripsUITripItemRideShareSummaryResponse.LocationSelectorGroup) C46463b.m146339c(C77397t0.f314467a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                requestLocation = (TripsUITripItemRideShareSummaryResponse.RequestLocation) C46463b.m146338b(C46463b.m146339c(C77399u0.f314473a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (locationSelectorGroup != null) {
            return new TripsUITripItemRideShareSummaryResponse(badge, strFromJson, strFromJson2, locationSelectorGroup, requestLocation);
        }
        C46471f.m146418a(reader, "locationSelectorGroup");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUITripItemRideShareSummaryResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C77395s0.f314461a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSecondary());
        writer.mo193593r0("locationSelectorGroup");
        C46463b.m146339c(C77397t0.f314467a, true).toJson(writer, customScalarAdapters, value.getLocationSelectorGroup());
        writer.mo193593r0("requestLocation");
        C46463b.m146338b(C46463b.m146339c(C77399u0.f314473a, true)).toJson(writer, customScalarAdapters, value.getRequestLocation());
    }
}
