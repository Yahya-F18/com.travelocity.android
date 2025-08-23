package k60;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import k60.TripsUIEducationCard;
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

/* compiled from: TripsUIEducationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lk60/y;", "Lma/a;", "Lk60/s;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lk60/s;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lk60/s;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k60.y */
/* loaded from: classes16.dex */
public final class C38769y implements InterfaceC46460a<TripsUIEducationCard> {

    /* renamed from: a */
    @NotNull
    public static final C38769y f149982a = new C38769y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "action", "footerIcon", "heading", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, PillElement.JSON_PROPERTY_LABEL);

    /* renamed from: c */
    public static final int f149984c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIEducationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsUIEducationCard.Analytics analytics = null;
        TripsUIEducationCard.Action action = null;
        TripsUIEducationCard.FooterIcon footerIcon = null;
        String strFromJson2 = null;
        TripsUIEducationCard.Image image = null;
        TripsUIEducationCard.Label label = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (TripsUIEducationCard.Analytics) C46463b.m146338b(C46463b.m146339c(C38765u.f149970a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    action = (TripsUIEducationCard.Action) C46463b.m146338b(C46463b.m146339c(C38764t.f149967a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    footerIcon = (TripsUIEducationCard.FooterIcon) C46463b.m146338b(C46463b.m146339c(C38766v.f149973a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    image = (TripsUIEducationCard.Image) C46463b.m146339c(C38767w.f149976a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    label = (TripsUIEducationCard.Label) C46463b.m146339c(C38768x.f149979a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (image == null) {
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                        throw new KotlinNothingValueException();
                    }
                    if (label != null) {
                        return new TripsUIEducationCard(strFromJson, analytics, action, footerIcon, strFromJson2, image, label);
                    }
                    C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIEducationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C38765u.f149970a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C38764t.f149967a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("footerIcon");
        C46463b.m146338b(C46463b.m146339c(C38766v.f149973a, true)).toJson(writer, customScalarAdapters, value.getFooterIcon());
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C38767w.f149976a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.m146339c(C38768x.f149979a, true).toJson(writer, customScalarAdapters, value.getLabel());
    }
}
