package x60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x60.TripsItemCardGallery;

/* compiled from: TripsItemCardGalleryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx60/d1;", "Lma/a;", "Lx60/s0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx60/s0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx60/s0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x60.d1 */
/* loaded from: classes16.dex */
public final class C81658d1 implements InterfaceC46460a<TripsItemCardGallery> {

    /* renamed from: a */
    @NotNull
    public static final C81658d1 f337618a = new C81658d1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "action", "galleryButton", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "badge", "unsaveTrigger");

    /* renamed from: c */
    public static final int f337620c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsItemCardGallery fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsItemCardGallery.Image image = null;
        TripsItemCardGallery.Action action = null;
        TripsItemCardGallery.GalleryButton galleryButton = null;
        String strFromJson = null;
        TripsItemCardGallery.Badge badge = null;
        TripsItemCardGallery.UnsaveTrigger unsaveTrigger = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                image = (TripsItemCardGallery.Image) C46463b.m146339c(C81655c1.f337599a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                action = (TripsItemCardGallery.Action) C46463b.m146339c(C81723z0.f337897a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                galleryButton = (TripsItemCardGallery.GalleryButton) C46463b.m146339c(C81651b1.f337587a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                badge = (TripsItemCardGallery.Badge) C46463b.m146338b(C46463b.m146339c(C81647a1.f337575a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                unsaveTrigger = (TripsItemCardGallery.UnsaveTrigger) C46463b.m146338b(C46463b.m146339c(C81661e1.f337627a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (image == null) {
            C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            throw new KotlinNothingValueException();
        }
        if (action == null) {
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }
        if (galleryButton == null) {
            C46471f.m146418a(reader, "galleryButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new TripsItemCardGallery(image, action, galleryButton, strFromJson, badge, unsaveTrigger);
        }
        C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsItemCardGallery value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C81655c1.f337599a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("action");
        C46463b.m146339c(C81723z0.f337897a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("galleryButton");
        C46463b.m146339c(C81651b1.f337587a, true).toJson(writer, customScalarAdapters, value.getGalleryButton());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C81647a1.f337575a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("unsaveTrigger");
        C46463b.m146338b(C46463b.m146339c(C81661e1.f337627a, true)).toJson(writer, customScalarAdapters, value.getUnsaveTrigger());
    }
}
