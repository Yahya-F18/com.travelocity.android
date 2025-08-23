package tk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: AndroidActivityDetailsActivityInfoQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltk/d1;", "Lma/a;", "Lsk/i$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsk/i$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsk/i$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk.d1 */
/* loaded from: classes13.dex */
public final class C72757d1 implements InterfaceC46460a<AndroidActivityDetailsActivityInfoQuery.Activity> {

    /* renamed from: a */
    @NotNull
    public static final C72757d1 f293704a = new C72757d1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "redemptionType", "badges", "features", "reviewSummary", "description", "thirdPartyPartnerName");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidActivityDetailsActivityInfoQuery.Activity fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AndroidActivityDetailsActivityInfoQuery.RedemptionType redemptionType = null;
        AndroidActivityDetailsActivityInfoQuery.Badges badges = null;
        AndroidActivityDetailsActivityInfoQuery.Features features = null;
        AndroidActivityDetailsActivityInfoQuery.ReviewSummary reviewSummary = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    redemptionType = (AndroidActivityDetailsActivityInfoQuery.RedemptionType) C46463b.m146338b(C46463b.m146340d(C72793k2.f293784a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    badges = (AndroidActivityDetailsActivityInfoQuery.Badges) C46463b.m146338b(C46463b.m146340d(C72772g1.f293737a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    features = (AndroidActivityDetailsActivityInfoQuery.Features) C46463b.m146340d(C72824r1.f293856a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    reviewSummary = (AndroidActivityDetailsActivityInfoQuery.ReviewSummary) C46463b.m146338b(C46463b.m146340d(C72813o2.f293832a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (features != null) {
                        return new AndroidActivityDetailsActivityInfoQuery.Activity(strFromJson, redemptionType, badges, features, reviewSummary, strFromJson2, strFromJson3);
                    }
                    C46471f.m146418a(reader, "features");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidActivityDetailsActivityInfoQuery.Activity value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("redemptionType");
        C46463b.m146338b(C46463b.m146340d(C72793k2.f293784a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRedemptionType());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146340d(C72772g1.f293737a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadges());
        writer.mo193593r0("features");
        C46463b.m146340d(C72824r1.f293856a, false, 1, null).toJson(writer, customScalarAdapters, value.getFeatures());
        writer.mo193593r0("reviewSummary");
        C46463b.m146338b(C46463b.m146340d(C72813o2.f293832a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewSummary());
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("thirdPartyPartnerName");
        c46496r0.toJson(writer, customScalarAdapters, value.getThirdPartyPartnerName());
    }
}
