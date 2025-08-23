package e60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import e60.TripsUIItemCardMediaGalleryImage;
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

/* compiled from: TripsUIItemCardMediaGalleryImageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le60/n2;", "Lma/a;", "Le60/f2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le60/f2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le60/f2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.n2 */
/* loaded from: classes16.dex */
public final class C24193n2 implements InterfaceC46460a<TripsUIItemCardMediaGalleryImage> {

    /* renamed from: a */
    @NotNull
    public static final C24193n2 f85491a = new C24193n2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "galleryButton", ConditionArgument.JSON_PROPERTY_IDENTIFIER, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);

    /* renamed from: c */
    public static final int f85493c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemCardMediaGalleryImage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItemCardMediaGalleryImage.Action action = null;
        TripsUIItemCardMediaGalleryImage.GalleryButton galleryButton = null;
        String strFromJson = null;
        TripsUIItemCardMediaGalleryImage.Image image = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (TripsUIItemCardMediaGalleryImage.Action) C46463b.m146339c(C24178k2.f85439a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                galleryButton = (TripsUIItemCardMediaGalleryImage.GalleryButton) C46463b.m146339c(C24183l2.f85458a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                image = (TripsUIItemCardMediaGalleryImage.Image) C46463b.m146339c(C24188m2.f85473a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (action == null) {
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }
        if (galleryButton == null) {
            C46471f.m146418a(reader, "galleryButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
            throw new KotlinNothingValueException();
        }
        if (image != null) {
            return new TripsUIItemCardMediaGalleryImage(action, galleryButton, strFromJson, image);
        }
        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemCardMediaGalleryImage value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146339c(C24178k2.f85439a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("galleryButton");
        C46463b.m146339c(C24183l2.f85458a, true).toJson(writer, customScalarAdapters, value.getGalleryButton());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C24188m2.f85473a, true).toJson(writer, customScalarAdapters, value.getImage());
    }
}
