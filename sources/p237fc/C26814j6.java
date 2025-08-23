package p237fc;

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
import p237fc.SuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/j6;", "Lma/a;", "Lfc/b6$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/b6$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/b6$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.j6 */
/* loaded from: classes12.dex */
public final class C26814j6 implements InterfaceC46460a<SuccessResponse.Creator> {

    /* renamed from: a */
    @NotNull
    public static final C26814j6 f98134a = new C26814j6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("creatorBio", "creatorBioBadges", "creatorHandle", "creatorImage", "creatorName", "socialPlatformLinks", "expandableCreatorBio", "partnerEngagementText");

    /* renamed from: c */
    public static final int f98136c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SuccessResponse.Creator fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        List list = null;
        String strFromJson = null;
        SuccessResponse.CreatorImage creatorImage = null;
        String strFromJson2 = null;
        List listFromJson2 = null;
        SuccessResponse.ExpandableCreatorBio expandableCreatorBio = null;
        SuccessResponse.PartnerEngagementText partnerEngagementText = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C26823k6.f98169a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C26832l6.f98251a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    creatorImage = (SuccessResponse.CreatorImage) C46463b.m146339c(C26841m6.f98278a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C26797h7.f98084a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    expandableCreatorBio = (SuccessResponse.ExpandableCreatorBio) C46463b.m146338b(C46463b.m146339c(C26884r6.f98500a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    partnerEngagementText = (SuccessResponse.PartnerEngagementText) C46463b.m146338b(C46463b.m146340d(C26734a7.f97773a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "creatorBio");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "creatorHandle");
                        throw new KotlinNothingValueException();
                    }
                    if (creatorImage == null) {
                        C46471f.m146418a(reader, "creatorImage");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "creatorName");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new SuccessResponse.Creator(listFromJson, list, strFromJson, creatorImage, strFromJson2, listFromJson2, expandableCreatorBio, partnerEngagementText);
                    }
                    C46471f.m146418a(reader, "socialPlatformLinks");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SuccessResponse.Creator value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("creatorBio");
        C46463b.m146337a(C46463b.m146340d(C26823k6.f98169a, false, 1, null)).toJson(writer, customScalarAdapters, value.m79342a());
        writer.mo193593r0("creatorBioBadges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C26832l6.f98251a, true))).toJson(writer, customScalarAdapters, value.m79343b());
        writer.mo193593r0("creatorHandle");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCreatorHandle());
        writer.mo193593r0("creatorImage");
        C46463b.m146339c(C26841m6.f98278a, true).toJson(writer, customScalarAdapters, value.getCreatorImage());
        writer.mo193593r0("creatorName");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCreatorName());
        writer.mo193593r0("socialPlatformLinks");
        C46463b.m146337a(C46463b.m146340d(C26797h7.f98084a, false, 1, null)).toJson(writer, customScalarAdapters, value.m79349h());
        writer.mo193593r0("expandableCreatorBio");
        C46463b.m146338b(C46463b.m146339c(C26884r6.f98500a, true)).toJson(writer, customScalarAdapters, value.getExpandableCreatorBio());
        writer.mo193593r0("partnerEngagementText");
        C46463b.m146338b(C46463b.m146340d(C26734a7.f97773a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPartnerEngagementText());
    }
}
