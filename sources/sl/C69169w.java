package sl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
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
import p579rl.CarDetailQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDetailQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/w;", "Lma/a;", "Lrl/a$x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/a$x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/a$x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.w */
/* loaded from: classes14.dex */
public final class C69169w implements InterfaceC46460a<CarDetailQuery.DialogContent> {

    /* renamed from: a */
    @NotNull
    public static final C69169w f277307a = new C69169w();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "totalRatings", "disclaimerTitle", "disclaimerFullDescription", "disclaimerTextList", "disclaimerLink", "userFeedback", "reviewBreakdown", "reviewsSeeMoreAction", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "disclaimerTitleAction");

    /* renamed from: c */
    public static final int f277309c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailQuery.DialogContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List list = null;
        CarDetailQuery.DisclaimerLink disclaimerLink = null;
        CarDetailQuery.UserFeedback userFeedback = null;
        List listFromJson = null;
        CarDetailQuery.ReviewsSeeMoreAction reviewsSeeMoreAction = null;
        List list2 = null;
        CarDetailQuery.DisclaimerTitleAction disclaimerTitleAction = null;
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
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    disclaimerLink = (CarDetailQuery.DisclaimerLink) C46463b.m146338b(C46463b.m146339c(C69187z.f277359a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    userFeedback = (CarDetailQuery.UserFeedback) C46463b.m146339c(C69154t2.f277262a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C69069f2.f277009a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    reviewsSeeMoreAction = (CarDetailQuery.ReviewsSeeMoreAction) C46463b.m146338b(C46463b.m146340d(C69076g2.f277028a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C69062e2.f276988a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    disclaimerTitleAction = (CarDetailQuery.DisclaimerTitleAction) C46463b.m146339c(C69032a0.f276898a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "totalRatings");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "disclaimerTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "disclaimerFullDescription");
                        throw new KotlinNothingValueException();
                    }
                    if (userFeedback == null) {
                        C46471f.m146418a(reader, "userFeedback");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "reviewBreakdown");
                        throw new KotlinNothingValueException();
                    }
                    if (disclaimerTitleAction != null) {
                        return new CarDetailQuery.DialogContent(strFromJson, strFromJson2, strFromJson3, strFromJson4, list, disclaimerLink, userFeedback, listFromJson, reviewsSeeMoreAction, list2, disclaimerTitleAction);
                    }
                    C46471f.m146418a(reader, "disclaimerTitleAction");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailQuery.DialogContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("totalRatings");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTotalRatings());
        writer.mo193593r0("disclaimerTitle");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDisclaimerTitle());
        writer.mo193593r0("disclaimerFullDescription");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDisclaimerFullDescription());
        writer.mo193593r0("disclaimerTextList");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m205589d());
        writer.mo193593r0("disclaimerLink");
        C46463b.m146338b(C46463b.m146339c(C69187z.f277359a, true)).toJson(writer, customScalarAdapters, value.getDisclaimerLink());
        writer.mo193593r0("userFeedback");
        C46463b.m146339c(C69154t2.f277262a, true).toJson(writer, customScalarAdapters, value.getUserFeedback());
        writer.mo193593r0("reviewBreakdown");
        C46463b.m146337a(C46463b.m146340d(C69069f2.f277009a, false, 1, null)).toJson(writer, customScalarAdapters, value.m205592g());
        writer.mo193593r0("reviewsSeeMoreAction");
        C46463b.m146338b(C46463b.m146340d(C69076g2.f277028a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewsSeeMoreAction());
        writer.mo193593r0(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C69062e2.f276988a, false, 1, null))).toJson(writer, customScalarAdapters, value.m205593h());
        writer.mo193593r0("disclaimerTitleAction");
        C46463b.m146339c(C69032a0.f276898a, true).toJson(writer, customScalarAdapters, value.getDisclaimerTitleAction());
    }
}
