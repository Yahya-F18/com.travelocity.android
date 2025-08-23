package e60;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import e60.TripsUICanceledItemCard;
import java.io.IOException;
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

/* compiled from: TripsUICanceledItemCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le60/z0;", "Lma/a;", "Le60/r0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le60/r0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le60/r0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.z0 */
/* loaded from: classes16.dex */
public final class C24242z0 implements InterfaceC46460a<TripsUICanceledItemCard> {

    /* renamed from: a */
    @NotNull
    public static final C24242z0 f85714a = new C24242z0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "badge", "logo", "enrichedSecondaries", "media", "menu", "primary", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "cancelledCardAction");

    /* renamed from: c */
    public static final int f85716c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUICanceledItemCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsUICanceledItemCard.Analytics analytics = null;
        TripsUICanceledItemCard.Badge badge = null;
        TripsUICanceledItemCard.Logo logo = null;
        List list = null;
        TripsUICanceledItemCard.Media media = null;
        TripsUICanceledItemCard.Menu menu = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        TripsUICanceledItemCard.CancelledCardAction cancelledCardAction = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (TripsUICanceledItemCard.Analytics) C46463b.m146338b(C46463b.m146339c(C24214s0.f85596a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    badge = (TripsUICanceledItemCard.Badge) C46463b.m146338b(C46463b.m146339c(C24218t0.f85614a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    logo = (TripsUICanceledItemCard.Logo) C46463b.m146338b(C46463b.m146339c(C24230w0.f85659a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24226v0.f85644a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    media = (TripsUICanceledItemCard.Media) C46463b.m146338b(C46463b.m146339c(C24234x0.f85690a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    menu = (TripsUICanceledItemCard.Menu) C46463b.m146338b(C46463b.m146339c(C24238y0.f85702a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    cancelledCardAction = (TripsUICanceledItemCard.CancelledCardAction) C46463b.m146339c(C24222u0.f85626a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
                        throw new KotlinNothingValueException();
                    }
                    if (cancelledCardAction != null) {
                        return new TripsUICanceledItemCard(strFromJson, analytics, badge, logo, list, media, menu, strFromJson2, strFromJson3, cancelledCardAction);
                    }
                    C46471f.m146418a(reader, "cancelledCardAction");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUICanceledItemCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C24214s0.f85596a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C24218t0.f85614a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C24230w0.f85659a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("enrichedSecondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24226v0.f85644a, true))).toJson(writer, customScalarAdapters, value.m71369e());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C24234x0.f85690a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("menu");
        C46463b.m146338b(C46463b.m146339c(C24238y0.f85702a, true)).toJson(writer, customScalarAdapters, value.getMenu());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0("cancelledCardAction");
        C46463b.m146339c(C24222u0.f85626a, true).toJson(writer, customScalarAdapters, value.getCancelledCardAction());
    }
}
