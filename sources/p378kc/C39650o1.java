package p378kc;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesAccountDashboardSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesAccountDashboardSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/o1;", "Lma/a;", "Lkc/n1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/n1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/n1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.o1 */
/* loaded from: classes12.dex */
public final class C39650o1 implements InterfaceC46460a<AffiliatesAccountDashboardSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39650o1 f153965a = new C39650o1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("affiliatesProgramLink", "creatorBio", "description", "heading", "backButton", "impressionAnalyticEvent", UrlParamsAndKeys.optionsParam);

    /* renamed from: c */
    public static final int f153967c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesAccountDashboardSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        AffiliatesAccountDashboardSuccessResponse.CreatorBio creatorBio = null;
        List listFromJson2 = null;
        String strFromJson = null;
        AffiliatesAccountDashboardSuccessResponse.BackButton backButton = null;
        List listFromJson3 = null;
        List listFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39687p1.f154146a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    creatorBio = (AffiliatesAccountDashboardSuccessResponse.CreatorBio) C46463b.m146339c(C39761r1.f154430a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C39798s1.f154597a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    backButton = (AffiliatesAccountDashboardSuccessResponse.BackButton) C46463b.m146339c(C39724q1.f154260a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C39835t1.f154762a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson4 = C46463b.m146337a(C46463b.m146339c(C39872u1.f154917a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "affiliatesProgramLink");
                        throw new KotlinNothingValueException();
                    }
                    if (creatorBio == null) {
                        C46471f.m146418a(reader, "creatorBio");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (backButton == null) {
                        C46471f.m146418a(reader, "backButton");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 == null) {
                        C46471f.m146418a(reader, "impressionAnalyticEvent");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson4 != null) {
                        return new AffiliatesAccountDashboardSuccessResponse(listFromJson, creatorBio, listFromJson2, strFromJson, backButton, listFromJson3, listFromJson4);
                    }
                    C46471f.m146418a(reader, UrlParamsAndKeys.optionsParam);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesAccountDashboardSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("affiliatesProgramLink");
        C46463b.m146337a(C46463b.m146339c(C39687p1.f154146a, true)).toJson(writer, customScalarAdapters, value.m118577a());
        writer.mo193593r0("creatorBio");
        C46463b.m146339c(C39761r1.f154430a, true).toJson(writer, customScalarAdapters, value.getCreatorBio());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C39798s1.f154597a, true)).toJson(writer, customScalarAdapters, value.m118580d());
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("backButton");
        C46463b.m146339c(C39724q1.f154260a, true).toJson(writer, customScalarAdapters, value.getBackButton());
        writer.mo193593r0("impressionAnalyticEvent");
        C46463b.m146337a(C46463b.m146339c(C39835t1.f154762a, true)).toJson(writer, customScalarAdapters, value.m118582f());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146337a(C46463b.m146339c(C39872u1.f154917a, true)).toJson(writer, customScalarAdapters, value.m118583g());
    }
}
