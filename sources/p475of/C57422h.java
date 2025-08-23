package p475of;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p475of.Activity;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lof/h;", "Lma/a;", "Lof/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lof/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lof/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: of.h */
/* loaded from: classes13.dex */
public final class C57422h implements InterfaceC46460a<Activity> {

    /* renamed from: a */
    @NotNull
    public static final C57422h f228225a = new C57422h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badges", "features", "description", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "id", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "clickAction", "name", "location", "redemption", "reviewSummary", "leadTicketPrice", "thirdPartyPartnerName", "saveItem");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Activity fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Activity.Badges badges;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Activity.Badges badges2 = null;
        Activity.Features features = null;
        String strFromJson = null;
        Activity.Duration duration = null;
        String strFromJson2 = null;
        Activity.Image image = null;
        Activity.ClickAction clickAction = null;
        String strFromJson3 = null;
        Activity.Location location = null;
        Activity.Redemption redemption = null;
        Activity.ReviewSummary reviewSummary = null;
        Activity.LeadTicketPrice leadTicketPrice = null;
        String strFromJson4 = null;
        Activity.SaveItem saveItem = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    badges2 = (Activity.Badges) C46463b.m146338b(C46463b.m146340d(C57426j.f228233a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    features = features;
                    continue;
                case 1:
                    badges = badges2;
                    features = (Activity.Features) C46463b.m146340d(C57438p.f228257a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    badges = badges2;
                    duration = (Activity.Duration) C46463b.m146340d(C57436o.f228253a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    badges = badges2;
                    image = (Activity.Image) C46463b.m146338b(C46463b.m146340d(C57442r.f228270a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    badges = badges2;
                    clickAction = (Activity.ClickAction) C46463b.m146338b(C46463b.m146340d(C57428k.f228237a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    location = (Activity.Location) C46463b.m146338b(C46463b.m146339c(C57445u.f228276a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    badges = badges2;
                    redemption = (Activity.Redemption) C46463b.m146338b(C46463b.m146340d(C57448x.f228282a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    badges = badges2;
                    reviewSummary = (Activity.ReviewSummary) C46463b.m146338b(C46463b.m146340d(C57450z.f228286a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    badges = badges2;
                    leadTicketPrice = (Activity.LeadTicketPrice) C46463b.m146340d(C57443s.f228272a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 13:
                    saveItem = (Activity.SaveItem) C46463b.m146338b(C46463b.m146339c(C57411b0.f228184a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (features == null) {
                        C46471f.m146418a(reader, "features");
                        throw new KotlinNothingValueException();
                    }
                    if (duration == null) {
                        C46471f.m146418a(reader, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "name");
                        throw new KotlinNothingValueException();
                    }
                    if (leadTicketPrice != null) {
                        return new Activity(badges2, features, strFromJson, duration, strFromJson2, image, clickAction, strFromJson3, location, redemption, reviewSummary, leadTicketPrice, strFromJson4, saveItem);
                    }
                    C46471f.m146418a(reader, "leadTicketPrice");
                    throw new KotlinNothingValueException();
            }
            badges2 = badges;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull Activity value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146340d(C57426j.f228233a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadges());
        writer.mo193593r0("features");
        C46463b.m146340d(C57438p.f228257a, false, 1, null).toJson(writer, customScalarAdapters, value.getFeatures());
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
        C46463b.m146340d(C57436o.f228253a, false, 1, null).toJson(writer, customScalarAdapters, value.getDuration());
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146340d(C57442r.f228270a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("clickAction");
        C46463b.m146338b(C46463b.m146340d(C57428k.f228237a, false, 1, null)).toJson(writer, customScalarAdapters, value.getClickAction());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("location");
        C46463b.m146338b(C46463b.m146339c(C57445u.f228276a, true)).toJson(writer, customScalarAdapters, value.getLocation());
        writer.mo193593r0("redemption");
        C46463b.m146338b(C46463b.m146340d(C57448x.f228282a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRedemption());
        writer.mo193593r0("reviewSummary");
        C46463b.m146338b(C46463b.m146340d(C57450z.f228286a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewSummary());
        writer.mo193593r0("leadTicketPrice");
        C46463b.m146340d(C57443s.f228272a, false, 1, null).toJson(writer, customScalarAdapters, value.getLeadTicketPrice());
        writer.mo193593r0("thirdPartyPartnerName");
        c46496r0.toJson(writer, customScalarAdapters, value.getThirdPartyPartnerName());
        writer.mo193593r0("saveItem");
        C46463b.m146338b(C46463b.m146339c(C57411b0.f228184a, true)).toJson(writer, customScalarAdapters, value.getSaveItem());
    }
}
