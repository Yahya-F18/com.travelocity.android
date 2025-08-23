package pl;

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
import md0.w43;
import nd0.C54743uq;
import org.jetbrains.annotations.NotNull;
import p483ol.CampaignRecommendationsQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CampaignRecommendationsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpl/b;", "Lma/a;", "Lol/a$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lol/a$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lol/a$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pl.b */
/* loaded from: classes13.dex */
public final class C60521b implements InterfaceC46460a<CampaignRecommendationsQuery.Campaign> {

    /* renamed from: a */
    @NotNull
    public static final C60521b f240637a = new C60521b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "offersUrl", "headline", "description", "banner", "recommendedType", "landingPageUrl");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CampaignRecommendationsQuery.Campaign fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CampaignRecommendationsQuery.OffersUrl offersUrl = null;
        String strFromJson2 = null;
        CampaignRecommendationsQuery.Description description = null;
        CampaignRecommendationsQuery.Banner banner = null;
        w43 w43VarFromJson = null;
        String str = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    offersUrl = (CampaignRecommendationsQuery.OffersUrl) C46463b.m146340d(C60525f.f240645a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    description = (CampaignRecommendationsQuery.Description) C46463b.m146340d(C60524e.f240643a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    banner = (CampaignRecommendationsQuery.Banner) C46463b.m146340d(C60520a.f240635a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    w43VarFromJson = C54743uq.f217143a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (offersUrl == null) {
                        C46471f.m146418a(reader, "offersUrl");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "headline");
                        throw new KotlinNothingValueException();
                    }
                    if (description == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (banner == null) {
                        C46471f.m146418a(reader, "banner");
                        throw new KotlinNothingValueException();
                    }
                    if (w43VarFromJson != null) {
                        return new CampaignRecommendationsQuery.Campaign(strFromJson, offersUrl, strFromJson2, description, banner, w43VarFromJson, str);
                    }
                    C46471f.m146418a(reader, "recommendedType");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CampaignRecommendationsQuery.Campaign value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("offersUrl");
        C46463b.m146340d(C60525f.f240645a, false, 1, null).toJson(writer, customScalarAdapters, value.getOffersUrl());
        writer.mo193593r0("headline");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeadline());
        writer.mo193593r0("description");
        C46463b.m146340d(C60524e.f240643a, false, 1, null).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("banner");
        C46463b.m146340d(C60520a.f240635a, false, 1, null).toJson(writer, customScalarAdapters, value.getBanner());
        writer.mo193593r0("recommendedType");
        C54743uq.f217143a.toJson(writer, customScalarAdapters, value.getRecommendedType());
        writer.mo193593r0("landingPageUrl");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getLandingPageUrl());
    }
}
