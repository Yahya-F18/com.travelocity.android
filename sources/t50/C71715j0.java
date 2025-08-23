package t50;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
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
import md0.EnumC51754ym;
import nd0.C54277i2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import t50.TripsMessagingCard;

/* compiled from: TripsMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt50/j0;", "Lma/a;", "Lt50/b0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lt50/b0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lt50/b0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.j0 */
/* loaded from: classes16.dex */
public final class C71715j0 implements InterfaceC46460a<TripsMessagingCard> {

    /* renamed from: a */
    @NotNull
    public static final C71715j0 f287446a = new C71715j0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", GrowthMobileProviderImpl.MESSAGE, Constants.HOTEL_FILTER_ACCESSIBILITY, "graphic", "analytics", "background", "trailingGraphic", "impressionAnalytics");

    /* renamed from: c */
    public static final int f287448c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsMessagingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        TripsMessagingCard.Graphic graphic = null;
        TripsMessagingCard.Analytics analytics = null;
        EnumC51754ym enumC51754ym = null;
        TripsMessagingCard.TrailingGraphic trailingGraphic = null;
        TripsMessagingCard.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    graphic = (TripsMessagingCard.Graphic) C46463b.m146339c(C71673d0.f287304a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    analytics = (TripsMessagingCard.Analytics) C46463b.m146338b(C46463b.m146339c(C71666c0.f287275a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    enumC51754ym = (EnumC51754ym) C46463b.m146338b(C54277i2.f216672a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    trailingGraphic = (TripsMessagingCard.TrailingGraphic) C46463b.m146338b(C46463b.m146339c(C71708i0.f287422a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    impressionAnalytics = (TripsMessagingCard.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C71680e0.f287325a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                        throw new KotlinNothingValueException();
                    }
                    if (graphic != null) {
                        return new TripsMessagingCard(strFromJson, strFromJson2, strFromJson3, graphic, analytics, enumC51754ym, trailingGraphic, impressionAnalytics);
                    }
                    C46471f.m146418a(reader, "graphic");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsMessagingCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("graphic");
        C46463b.m146339c(C71673d0.f287304a, true).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C71666c0.f287275a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("background");
        C46463b.m146338b(C54277i2.f216672a).toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("trailingGraphic");
        C46463b.m146338b(C46463b.m146339c(C71708i0.f287422a, true)).toJson(writer, customScalarAdapters, value.getTrailingGraphic());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C71680e0.f287325a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
