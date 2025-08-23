package p378kc;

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
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesDownloadableImage;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesDownloadableImageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/nb;", "Lma/a;", "Lkc/mb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/mb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/mb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.nb */
/* loaded from: classes12.dex */
public final class C39623nb implements InterfaceC46460a<AffiliatesDownloadableImage> {

    /* renamed from: a */
    @NotNull
    public static final C39623nb f153846a = new C39623nb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "downloadUrl", "defaultButton", "successButton");

    /* renamed from: c */
    public static final int f153848c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesDownloadableImage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesDownloadableImage.Image image = null;
        String strFromJson = null;
        AffiliatesDownloadableImage.DefaultButton defaultButton = null;
        AffiliatesDownloadableImage.SuccessButton successButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                image = (AffiliatesDownloadableImage.Image) C46463b.m146339c(C39697pb.f154179a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                defaultButton = (AffiliatesDownloadableImage.DefaultButton) C46463b.m146339c(C39660ob.f154004a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                successButton = (AffiliatesDownloadableImage.SuccessButton) C46463b.m146339c(C39734qb.f154304a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (image == null) {
            C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "downloadUrl");
            throw new KotlinNothingValueException();
        }
        if (defaultButton == null) {
            C46471f.m146418a(reader, "defaultButton");
            throw new KotlinNothingValueException();
        }
        if (successButton != null) {
            return new AffiliatesDownloadableImage(image, strFromJson, defaultButton, successButton);
        }
        C46471f.m146418a(reader, "successButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesDownloadableImage value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C39697pb.f154179a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("downloadUrl");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getDownloadUrl());
        writer.mo193593r0("defaultButton");
        C46463b.m146339c(C39660ob.f154004a, true).toJson(writer, customScalarAdapters, value.getDefaultButton());
        writer.mo193593r0("successButton");
        C46463b.m146339c(C39734qb.f154304a, true).toJson(writer, customScalarAdapters, value.getSuccessButton());
    }
}
