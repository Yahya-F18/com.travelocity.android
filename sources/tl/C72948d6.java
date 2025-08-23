package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarRecommendationCard;

/* compiled from: CarRecommendationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/d6;", "Lma/a;", "Ltl/w4$f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/w4$f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/w4$f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.d6 */
/* loaded from: classes14.dex */
public final class C72948d6 implements InterfaceC46460a<CarRecommendationCard.OnLocationRecommendationCard> {

    /* renamed from: a */
    @NotNull
    public static final C72948d6 f294476a = new C72948d6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "location", "city", "distanceText", "action", "pickUpLocation");

    /* renamed from: c */
    public static final int f294478c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarRecommendationCard.OnLocationRecommendationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarRecommendationCard.Icon2 icon2 = null;
        CarRecommendationCard.Location location = null;
        CarRecommendationCard.City city = null;
        CarRecommendationCard.DistanceText distanceText = null;
        CarRecommendationCard.Action2 action2 = null;
        CarRecommendationCard.PickUpLocation pickUpLocation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                icon2 = (CarRecommendationCard.Icon2) C46463b.m146338b(C46463b.m146339c(C73115r5.f295160a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                location = (CarRecommendationCard.Location) C46463b.m146338b(C46463b.m146339c(C73204z5.f295728a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                city = (CarRecommendationCard.City) C46463b.m146338b(C46463b.m146339c(C73031k5.f294784a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                distanceText = (CarRecommendationCard.DistanceText) C46463b.m146338b(C46463b.m146339c(C73091p5.f295078a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                action2 = (CarRecommendationCard.Action2) C46463b.m146338b(C46463b.m146339c(C73192y4.f295662a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new CarRecommendationCard.OnLocationRecommendationCard(icon2, location, city, distanceText, action2, pickUpLocation);
                }
                pickUpLocation = (CarRecommendationCard.PickUpLocation) C46463b.m146338b(C46463b.m146339c(C72996h6.f294658a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarRecommendationCard.OnLocationRecommendationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C73115r5.f295160a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("location");
        C46463b.m146338b(C46463b.m146339c(C73204z5.f295728a, true)).toJson(writer, customScalarAdapters, value.getLocation());
        writer.mo193593r0("city");
        C46463b.m146338b(C46463b.m146339c(C73031k5.f294784a, true)).toJson(writer, customScalarAdapters, value.getCity());
        writer.mo193593r0("distanceText");
        C46463b.m146338b(C46463b.m146339c(C73091p5.f295078a, true)).toJson(writer, customScalarAdapters, value.getDistanceText());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C73192y4.f295662a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("pickUpLocation");
        C46463b.m146338b(C46463b.m146339c(C72996h6.f294658a, true)).toJson(writer, customScalarAdapters, value.getPickUpLocation());
    }
}
