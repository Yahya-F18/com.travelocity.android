package p237fc;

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
import p237fc.AffiliatesGetTravelerShopsSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesGetTravelerShopsSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/r0;", "Lma/a;", "Lfc/q0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/q0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/q0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.r0 */
/* loaded from: classes12.dex */
public final class C26878r0 implements InterfaceC46460a<AffiliatesGetTravelerShopsSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C26878r0 f98417a = new C26878r0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "dismissButton", "shareButton", "heroImage", "heading", "description", "shops", "impressionAnalytics");

    /* renamed from: c */
    public static final int f98419c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesGetTravelerShopsSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton = null;
        AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton = null;
        AffiliatesGetTravelerShopsSuccessResponse.HeroImage heroImage = null;
        List listFromJson = null;
        List listFromJson2 = null;
        List listFromJson3 = null;
        List listFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    dismissButton = (AffiliatesGetTravelerShopsSuccessResponse.DismissButton) C46463b.m146339c(C26894t0.f98538a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    shareButton = (AffiliatesGetTravelerShopsSuccessResponse.ShareButton) C46463b.m146339c(C26926x0.f98655a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    heroImage = (AffiliatesGetTravelerShopsSuccessResponse.HeroImage) C46463b.m146339c(C26910v0.f98596a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C26902u0.f98566a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C26886s0.f98506a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C26934y0.f98679a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson4 = C46463b.m146337a(C46463b.m146339c(C26918w0.f98625a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (dismissButton == null) {
                        C46471f.m146418a(reader, "dismissButton");
                        throw new KotlinNothingValueException();
                    }
                    if (shareButton == null) {
                        C46471f.m146418a(reader, "shareButton");
                        throw new KotlinNothingValueException();
                    }
                    if (heroImage == null) {
                        C46471f.m146418a(reader, "heroImage");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 == null) {
                        C46471f.m146418a(reader, "shops");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson4 != null) {
                        return new AffiliatesGetTravelerShopsSuccessResponse(strFromJson, dismissButton, shareButton, heroImage, listFromJson, listFromJson2, listFromJson3, listFromJson4);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesGetTravelerShopsSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C26894t0.f98538a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("shareButton");
        C46463b.m146339c(C26926x0.f98655a, true).toJson(writer, customScalarAdapters, value.getShareButton());
        writer.mo193593r0("heroImage");
        C46463b.m146339c(C26910v0.f98596a, true).toJson(writer, customScalarAdapters, value.getHeroImage());
        writer.mo193593r0("heading");
        C46463b.m146337a(C46463b.m146339c(C26902u0.f98566a, true)).toJson(writer, customScalarAdapters, value.m79763c());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C26886s0.f98506a, true)).toJson(writer, customScalarAdapters, value.m79761a());
        writer.mo193593r0("shops");
        C46463b.m146337a(C46463b.m146339c(C26934y0.f98679a, true)).toJson(writer, customScalarAdapters, value.m79767g());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C26918w0.f98625a, true)).toJson(writer, customScalarAdapters, value.m79765e());
    }
}
