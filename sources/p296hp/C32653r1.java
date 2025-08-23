package p296hp;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import md0.uh1;
import nd0.C54217gg;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailInterlineFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailInterlineFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhp/r1;", "Lma/a;", "Lhp/q1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhp/q1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhp/q1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.r1 */
/* loaded from: classes14.dex */
public final class C32653r1 implements InterfaceC46460a<FlightsDetailInterlineFragment> {

    /* renamed from: a */
    @NotNull
    public static final C32653r1 f122751a = new C32653r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "imageSize", "onViewedAnalyticsList");

    /* renamed from: c */
    public static final int f122753c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailInterlineFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FlightsDetailInterlineFragment.Image image = null;
        uh1 uh1VarFromJson = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                image = (FlightsDetailInterlineFragment.Image) C46463b.m146339c(C32658s1.f122774a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                uh1VarFromJson = C54217gg.f216610a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C32663t1.f122790a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (image == null) {
            C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            throw new KotlinNothingValueException();
        }
        if (uh1VarFromJson == null) {
            C46471f.m146418a(reader, "imageSize");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new FlightsDetailInterlineFragment(strFromJson, image, uh1VarFromJson, listFromJson);
        }
        C46471f.m146418a(reader, "onViewedAnalyticsList");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailInterlineFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C32658s1.f122774a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("imageSize");
        C54217gg.f216610a.toJson(writer, customScalarAdapters, value.getImageSize());
        writer.mo193593r0("onViewedAnalyticsList");
        C46463b.m146337a(C46463b.m146339c(C32663t1.f122790a, true)).toJson(writer, customScalarAdapters, value.m96688d());
    }
}
