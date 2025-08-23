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
import p237fc.AffiliatesTravelShopRecommendationSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelShopRecommendationSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/s1;", "Lma/a;", "Lfc/r1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/r1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/r1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.s1 */
/* loaded from: classes12.dex */
public final class C26887s1 implements InterfaceC46460a<AffiliatesTravelShopRecommendationSection> {

    /* renamed from: a */
    @NotNull
    public static final C26887s1 f98509a = new C26887s1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dismissButton", "impressionAnalytics", "picks", "shareButton", "title", "viewMoreShopsCard");

    /* renamed from: c */
    public static final int f98511c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTravelShopRecommendationSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesTravelShopRecommendationSection.DismissButton dismissButton = null;
        List listFromJson = null;
        List listFromJson2 = null;
        AffiliatesTravelShopRecommendationSection.ShareButton shareButton = null;
        String strFromJson = null;
        AffiliatesTravelShopRecommendationSection.ViewMoreShopsCard viewMoreShopsCard = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dismissButton = (AffiliatesTravelShopRecommendationSection.DismissButton) C46463b.m146339c(C26895t1.f98541a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C26903u1.f98569a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C26911v1.f98599a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                shareButton = (AffiliatesTravelShopRecommendationSection.ShareButton) C46463b.m146339c(C26919w1.f98628a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                viewMoreShopsCard = (AffiliatesTravelShopRecommendationSection.ViewMoreShopsCard) C46463b.m146339c(C26927x1.f98658a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (dismissButton == null) {
            C46471f.m146418a(reader, "dismissButton");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 == null) {
            C46471f.m146418a(reader, "picks");
            throw new KotlinNothingValueException();
        }
        if (shareButton == null) {
            C46471f.m146418a(reader, "shareButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (viewMoreShopsCard != null) {
            return new AffiliatesTravelShopRecommendationSection(dismissButton, listFromJson, listFromJson2, shareButton, strFromJson, viewMoreShopsCard);
        }
        C46471f.m146418a(reader, "viewMoreShopsCard");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTravelShopRecommendationSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C26895t1.f98541a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C26903u1.f98569a, true)).toJson(writer, customScalarAdapters, value.m79800b());
        writer.mo193593r0("picks");
        C46463b.m146337a(C46463b.m146339c(C26911v1.f98599a, true)).toJson(writer, customScalarAdapters, value.m79801c());
        writer.mo193593r0("shareButton");
        C46463b.m146339c(C26919w1.f98628a, true).toJson(writer, customScalarAdapters, value.getShareButton());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("viewMoreShopsCard");
        C46463b.m146339c(C26927x1.f98658a, true).toJson(writer, customScalarAdapters, value.getViewMoreShopsCard());
    }
}
