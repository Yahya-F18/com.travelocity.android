package vu;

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
import p653uu.PostPurchaseInsurtechShoppingQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PostPurchaseInsurtechShoppingQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvu/m;", "Lma/a;", "Luu/b$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luu/b$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luu/b$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vu.m */
/* loaded from: classes15.dex */
public final class C78349m implements InterfaceC46460a<PostPurchaseInsurtechShoppingQuery.OnInsurtechShoppingCarouselSection> {

    /* renamed from: a */
    @NotNull
    public static final C78349m f320939a = new C78349m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "heading", "residencySection", "disclaimer", "carousel", "forceChoice");

    /* renamed from: c */
    public static final int f320941c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PostPurchaseInsurtechShoppingQuery.OnInsurtechShoppingCarouselSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PostPurchaseInsurtechShoppingQuery.Analytics analytics = null;
        String strFromJson = null;
        PostPurchaseInsurtechShoppingQuery.ResidencySection residencySection = null;
        String strFromJson2 = null;
        PostPurchaseInsurtechShoppingQuery.Carousel carousel = null;
        PostPurchaseInsurtechShoppingQuery.ForceChoice forceChoice = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (PostPurchaseInsurtechShoppingQuery.Analytics) C46463b.m146338b(C46463b.m146339c(C78343g.f320921a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                residencySection = (PostPurchaseInsurtechShoppingQuery.ResidencySection) C46463b.m146338b(C46463b.m146339c(C78353q.f320951a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                carousel = (PostPurchaseInsurtechShoppingQuery.Carousel) C46463b.m146339c(C78344h.f320924a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                forceChoice = (PostPurchaseInsurtechShoppingQuery.ForceChoice) C46463b.m146338b(C46463b.m146339c(C78347k.f320933a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (carousel != null) {
            return new PostPurchaseInsurtechShoppingQuery.OnInsurtechShoppingCarouselSection(analytics, strFromJson, residencySection, strFromJson2, carousel, forceChoice);
        }
        C46471f.m146418a(reader, "carousel");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PostPurchaseInsurtechShoppingQuery.OnInsurtechShoppingCarouselSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C78343g.f320921a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("residencySection");
        C46463b.m146338b(C46463b.m146339c(C78353q.f320951a, true)).toJson(writer, customScalarAdapters, value.getResidencySection());
        writer.mo193593r0("disclaimer");
        c46496r0.toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("carousel");
        C46463b.m146339c(C78344h.f320924a, true).toJson(writer, customScalarAdapters, value.getCarousel());
        writer.mo193593r0("forceChoice");
        C46463b.m146338b(C46463b.m146339c(C78347k.f320933a, true)).toJson(writer, customScalarAdapters, value.getForceChoice());
    }
}
