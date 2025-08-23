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
import v80.TripsUITripItemRideShareOffersErrorResponse;

/* compiled from: TripsUITripItemRideShareOffersErrorResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lv80/m0;", "Lma/a;", "Lv80/i0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lv80/i0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lv80/i0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v80.m0 */
/* loaded from: classes16.dex */
public final class C77383m0 implements InterfaceC46460a<TripsUITripItemRideShareOffersErrorResponse> {

    /* renamed from: a */
    @NotNull
    public static final C77383m0 f314409a = new C77383m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "secondaries", "graphic", "button", "impressionAnalytics");

    /* renamed from: c */
    public static final int f314411c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUITripItemRideShareOffersErrorResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        TripsUITripItemRideShareOffersErrorResponse.Graphic graphic = null;
        TripsUITripItemRideShareOffersErrorResponse.Button button = null;
        TripsUITripItemRideShareOffersErrorResponse.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                graphic = (TripsUITripItemRideShareOffersErrorResponse.Graphic) C46463b.m146338b(C46463b.m146339c(C77379k0.f314397a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                button = (TripsUITripItemRideShareOffersErrorResponse.Button) C46463b.m146338b(C46463b.m146339c(C77377j0.f314382a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                impressionAnalytics = (TripsUITripItemRideShareOffersErrorResponse.ImpressionAnalytics) C46463b.m146339c(C77381l0.f314403a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (impressionAnalytics != null) {
            return new TripsUITripItemRideShareOffersErrorResponse(strFromJson, list, graphic, button, impressionAnalytics);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUITripItemRideShareOffersErrorResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m242743e());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C77379k0.f314397a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C77377j0.f314382a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C77381l0.f314403a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
