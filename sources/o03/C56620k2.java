package o03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import o03.IdentityImage;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x03.EnumC81380x0;
import y03.C84530w;

/* compiled from: IdentityImageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/k2;", "Lma/a;", "Lo03/g2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/g2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/g2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.k2 */
/* loaded from: classes3.dex */
public final class C56620k2 implements InterfaceC46460a<IdentityImage> {

    /* renamed from: a */
    @NotNull
    public static final C56620k2 f224387a = new C56620k2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "overlayToolbar", "analyticsPayloadType", "overlayToolbarAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityImage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        IdentityImage.Image image = null;
        IdentityImage.OverlayToolbar overlayToolbar = null;
        EnumC81380x0 enumC81380x0 = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                image = (IdentityImage.Image) C46463b.m146338b(C46463b.m146339c(C56632l2.f224426a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                overlayToolbar = (IdentityImage.OverlayToolbar) C46463b.m146338b(C46463b.m146339c(C56644m2.f224456a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                enumC81380x0 = (EnumC81380x0) C46463b.m146338b(C84530w.f348253a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C56656n2.f224498a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new IdentityImage(strFromJson, image, overlayToolbar, enumC81380x0, listFromJson);
        }
        C46471f.m146418a(reader, "overlayToolbarAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityImage value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C56632l2.f224426a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("overlayToolbar");
        C46463b.m146338b(C46463b.m146339c(C56644m2.f224456a, true)).toJson(writer, customScalarAdapters, value.getOverlayToolbar());
        writer.mo193593r0("analyticsPayloadType");
        C46463b.m146338b(C84530w.f348253a).toJson(writer, customScalarAdapters, value.getAnalyticsPayloadType());
        writer.mo193593r0("overlayToolbarAnalytics");
        C46463b.m146337a(C46463b.m146339c(C56656n2.f224498a, true)).toJson(writer, customScalarAdapters, value.m176388d());
    }
}
