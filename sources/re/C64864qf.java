package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.ClaimIncentiveFragment;

/* compiled from: ClaimIncentiveFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/qf;", "Lma/a;", "Lre/of;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/of;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/of;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.qf */
/* loaded from: classes13.dex */
public final class C64864qf implements InterfaceC46460a<ClaimIncentiveFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64864qf f259443a = new C64864qf();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("button", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "impressionAnalytics", "link", "subtext", "title");

    /* renamed from: c */
    public static final int f259445c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ClaimIncentiveFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ClaimIncentiveFragment.Button button = null;
        ClaimIncentiveFragment.Image image = null;
        ClaimIncentiveFragment.ImpressionAnalytics impressionAnalytics = null;
        ClaimIncentiveFragment.Link link = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                button = (ClaimIncentiveFragment.Button) C46463b.m146338b(C46463b.m146339c(C64822pf.f259212a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                image = (ClaimIncentiveFragment.Image) C46463b.m146338b(C46463b.m146339c(C64908rf.f259670a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impressionAnalytics = (ClaimIncentiveFragment.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C64949sf.f259850a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                link = (ClaimIncentiveFragment.Link) C46463b.m146338b(C46463b.m146339c(C64997tf.f260108a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new ClaimIncentiveFragment(button, image, impressionAnalytics, link, strFromJson, strFromJson2);
                }
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ClaimIncentiveFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C64822pf.f259212a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C64908rf.f259670a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C64949sf.f259850a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146339c(C64997tf.f260108a, true)).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("subtext");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getSubtext());
        writer.mo193593r0("title");
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
