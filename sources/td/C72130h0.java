package td;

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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import td.ProfileDetailsSuccessResponse;

/* compiled from: ProfileDetailsSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltd/h0;", "Lma/a;", "Ltd/o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltd/o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltd/o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: td.h0 */
/* loaded from: classes12.dex */
public final class C72130h0 implements InterfaceC46460a<ProfileDetailsSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C72130h0 f289218a = new C72130h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "avatar", "country", "fullName", "navigationTitle", "backButton", "loyaltyBadge", "interests", "visitedPlaces", "travelerBio", "ctas");

    /* renamed from: c */
    public static final int f289220c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProfileDetailsSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ProfileDetailsSuccessResponse.Avatar avatar = null;
        ProfileDetailsSuccessResponse.Country country = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        ProfileDetailsSuccessResponse.BackButton backButton = null;
        ProfileDetailsSuccessResponse.LoyaltyBadge loyaltyBadge = null;
        ProfileDetailsSuccessResponse.Interests interests = null;
        ProfileDetailsSuccessResponse.VisitedPlaces visitedPlaces = null;
        ProfileDetailsSuccessResponse.TravelerBio travelerBio = null;
        ProfileDetailsSuccessResponse.Ctas ctas = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    avatar = (ProfileDetailsSuccessResponse.Avatar) C46463b.m146339c(C72159r.f289398a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    country = (ProfileDetailsSuccessResponse.Country) C46463b.m146339c(C72171v.f289435a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    backButton = (ProfileDetailsSuccessResponse.BackButton) C46463b.m146340d(C72162s.f289407a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    loyaltyBadge = (ProfileDetailsSuccessResponse.LoyaltyBadge) C46463b.m146338b(C46463b.m146340d(C72118d0.f289164a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    interests = (ProfileDetailsSuccessResponse.Interests) C46463b.m146338b(C46463b.m146340d(C72112b0.f289134a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    visitedPlaces = (ProfileDetailsSuccessResponse.VisitedPlaces) C46463b.m146338b(C46463b.m146340d(C72136j0.f289248a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    travelerBio = (ProfileDetailsSuccessResponse.TravelerBio) C46463b.m146339c(C72133i0.f289239a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    ctas = (ProfileDetailsSuccessResponse.Ctas) C46463b.m146339c(C72174w.f289444a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (avatar == null) {
                        C46471f.m146418a(reader, "avatar");
                        throw new KotlinNothingValueException();
                    }
                    if (country == null) {
                        C46471f.m146418a(reader, "country");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "fullName");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "navigationTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (backButton == null) {
                        C46471f.m146418a(reader, "backButton");
                        throw new KotlinNothingValueException();
                    }
                    if (travelerBio == null) {
                        C46471f.m146418a(reader, "travelerBio");
                        throw new KotlinNothingValueException();
                    }
                    if (ctas != null) {
                        return new ProfileDetailsSuccessResponse(strFromJson, avatar, country, strFromJson2, strFromJson3, backButton, loyaltyBadge, interests, visitedPlaces, travelerBio, ctas);
                    }
                    C46471f.m146418a(reader, "ctas");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileDetailsSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("avatar");
        C46463b.m146339c(C72159r.f289398a, true).toJson(writer, customScalarAdapters, value.getAvatar());
        writer.mo193593r0("country");
        C46463b.m146339c(C72171v.f289435a, true).toJson(writer, customScalarAdapters, value.getCountry());
        writer.mo193593r0("fullName");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFullName());
        writer.mo193593r0("navigationTitle");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getNavigationTitle());
        writer.mo193593r0("backButton");
        C46463b.m146340d(C72162s.f289407a, false, 1, null).toJson(writer, customScalarAdapters, value.getBackButton());
        writer.mo193593r0("loyaltyBadge");
        C46463b.m146338b(C46463b.m146340d(C72118d0.f289164a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLoyaltyBadge());
        writer.mo193593r0("interests");
        C46463b.m146338b(C46463b.m146340d(C72112b0.f289134a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInterests());
        writer.mo193593r0("visitedPlaces");
        C46463b.m146338b(C46463b.m146340d(C72136j0.f289248a, false, 1, null)).toJson(writer, customScalarAdapters, value.getVisitedPlaces());
        writer.mo193593r0("travelerBio");
        C46463b.m146339c(C72133i0.f289239a, true).toJson(writer, customScalarAdapters, value.getTravelerBio());
        writer.mo193593r0("ctas");
        C46463b.m146339c(C72174w.f289444a, true).toJson(writer, customScalarAdapters, value.getCtas());
    }
}
