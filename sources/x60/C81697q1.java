package x60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import x60.TripsItemCardMediaGalleryImageCarousel;

/* compiled from: TripsItemCardMediaGalleryImageCarouselImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx60/q1;", "Lma/a;", "Lx60/k1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx60/k1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx60/k1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x60.q1 */
/* loaded from: classes16.dex */
public final class C81697q1 implements InterfaceC46460a<TripsItemCardMediaGalleryImageCarousel> {

    /* renamed from: a */
    @NotNull
    public static final C81697q1 f337782a = new C81697q1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("carousel", "items", "imageGalleryButton", "badge", "unsaveTrigger", "action", ConditionArgument.JSON_PROPERTY_IDENTIFIER);

    /* renamed from: c */
    public static final int f337784c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsItemCardMediaGalleryImageCarousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsItemCardMediaGalleryImageCarousel.Carousel carousel = null;
        List listFromJson = null;
        TripsItemCardMediaGalleryImageCarousel.ImageGalleryButton imageGalleryButton = null;
        TripsItemCardMediaGalleryImageCarousel.Badge badge = null;
        TripsItemCardMediaGalleryImageCarousel.UnsaveTrigger unsaveTrigger = null;
        TripsItemCardMediaGalleryImageCarousel.Action action = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    carousel = (TripsItemCardMediaGalleryImageCarousel.Carousel) C46463b.m146339c(C81688n1.f337751a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C81694p1.f337773a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    imageGalleryButton = (TripsItemCardMediaGalleryImageCarousel.ImageGalleryButton) C46463b.m146338b(C46463b.m146339c(C81691o1.f337764a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    badge = (TripsItemCardMediaGalleryImageCarousel.Badge) C46463b.m146338b(C46463b.m146339c(C81685m1.f337742a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    unsaveTrigger = (TripsItemCardMediaGalleryImageCarousel.UnsaveTrigger) C46463b.m146338b(C46463b.m146339c(C81700r1.f337791a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    action = (TripsItemCardMediaGalleryImageCarousel.Action) C46463b.m146339c(C81682l1.f337733a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (carousel == null) {
                        C46471f.m146418a(reader, "carousel");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "items");
                        throw new KotlinNothingValueException();
                    }
                    if (action == null) {
                        C46471f.m146418a(reader, "action");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson != null) {
                        return new TripsItemCardMediaGalleryImageCarousel(carousel, listFromJson, imageGalleryButton, badge, unsaveTrigger, action, strFromJson);
                    }
                    C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsItemCardMediaGalleryImageCarousel value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("carousel");
        C46463b.m146339c(C81688n1.f337751a, true).toJson(writer, customScalarAdapters, value.getCarousel());
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146339c(C81694p1.f337773a, true)).toJson(writer, customScalarAdapters, value.m258667f());
        writer.mo193593r0("imageGalleryButton");
        C46463b.m146338b(C46463b.m146339c(C81691o1.f337764a, true)).toJson(writer, customScalarAdapters, value.getImageGalleryButton());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C81685m1.f337742a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("unsaveTrigger");
        C46463b.m146338b(C46463b.m146339c(C81700r1.f337791a, true)).toJson(writer, customScalarAdapters, value.getUnsaveTrigger());
        writer.mo193593r0("action");
        C46463b.m146339c(C81682l1.f337733a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getIdentifier());
    }
}
