package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalConfig;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalConfigImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/t0;", "Lma/a;", "Loo/o0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/o0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/o0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.t0 */
/* loaded from: classes14.dex */
public final class C58090t0 implements InterfaceC46460a<ExperimentalConfig> {

    /* renamed from: a */
    @NotNull
    public static final C58090t0 f231054a = new C58090t0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("card", "carousel", "container", "grid", "infoSection", PlaceTypes.INTERSECTION, "media", "modal", "spacing", "rating", "textIconTooltip", "tabs", "clickable");

    /* renamed from: c */
    public static final int f231056c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalConfig fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ExperimentalConfig.Card card = null;
        ExperimentalConfig.Carousel carousel = null;
        ExperimentalConfig.Container container = null;
        ExperimentalConfig.Grid grid = null;
        ExperimentalConfig.InfoSection infoSection = null;
        ExperimentalConfig.Intersection intersection = null;
        ExperimentalConfig.Media media = null;
        ExperimentalConfig.Modal modal = null;
        ExperimentalConfig.Spacing spacing = null;
        ExperimentalConfig.Rating rating = null;
        ExperimentalConfig.TextIconTooltip textIconTooltip = null;
        ExperimentalConfig.Tabs tabs = null;
        ExperimentalConfig.Clickable clickable = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    card = (ExperimentalConfig.Card) C46463b.m146338b(C46463b.m146339c(C58069p0.f230968a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    carousel = (ExperimentalConfig.Carousel) C46463b.m146338b(C46463b.m146339c(C58075q0.f230988a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    container = (ExperimentalConfig.Container) C46463b.m146338b(C46463b.m146339c(C58085s0.f231038a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    grid = (ExperimentalConfig.Grid) C46463b.m146338b(C46463b.m146339c(C58095u0.f231069a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    infoSection = (ExperimentalConfig.InfoSection) C46463b.m146338b(C46463b.m146339c(C58100v0.f231093a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    intersection = (ExperimentalConfig.Intersection) C46463b.m146338b(C46463b.m146339c(C58105w0.f231113a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    media = (ExperimentalConfig.Media) C46463b.m146338b(C46463b.m146339c(C58110x0.f231129a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    modal = (ExperimentalConfig.Modal) C46463b.m146338b(C46463b.m146339c(C58115y0.f231144a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    spacing = (ExperimentalConfig.Spacing) C46463b.m146338b(C46463b.m146339c(C57980a1.f230576a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    rating = (ExperimentalConfig.Rating) C46463b.m146338b(C46463b.m146339c(C58120z0.f231170a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    textIconTooltip = (ExperimentalConfig.TextIconTooltip) C46463b.m146338b(C46463b.m146339c(C57992c1.f230616a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    tabs = (ExperimentalConfig.Tabs) C46463b.m146338b(C46463b.m146339c(C57986b1.f230594a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    clickable = (ExperimentalConfig.Clickable) C46463b.m146338b(C46463b.m146339c(C58080r0.f231018a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new ExperimentalConfig(card, carousel, container, grid, infoSection, intersection, media, modal, spacing, rating, textIconTooltip, tabs, clickable);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalConfig value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("card");
        C46463b.m146338b(C46463b.m146339c(C58069p0.f230968a, true)).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("carousel");
        C46463b.m146338b(C46463b.m146339c(C58075q0.f230988a, true)).toJson(writer, customScalarAdapters, value.getCarousel());
        writer.mo193593r0("container");
        C46463b.m146338b(C46463b.m146339c(C58085s0.f231038a, true)).toJson(writer, customScalarAdapters, value.getContainer());
        writer.mo193593r0("grid");
        C46463b.m146338b(C46463b.m146339c(C58095u0.f231069a, true)).toJson(writer, customScalarAdapters, value.getGrid());
        writer.mo193593r0("infoSection");
        C46463b.m146338b(C46463b.m146339c(C58100v0.f231093a, true)).toJson(writer, customScalarAdapters, value.getInfoSection());
        writer.mo193593r0(PlaceTypes.INTERSECTION);
        C46463b.m146338b(C46463b.m146339c(C58105w0.f231113a, true)).toJson(writer, customScalarAdapters, value.getIntersection());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C58110x0.f231129a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("modal");
        C46463b.m146338b(C46463b.m146339c(C58115y0.f231144a, true)).toJson(writer, customScalarAdapters, value.getModal());
        writer.mo193593r0("spacing");
        C46463b.m146338b(C46463b.m146339c(C57980a1.f230576a, true)).toJson(writer, customScalarAdapters, value.getSpacing());
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146339c(C58120z0.f231170a, true)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("textIconTooltip");
        C46463b.m146338b(C46463b.m146339c(C57992c1.f230616a, true)).toJson(writer, customScalarAdapters, value.getTextIconTooltip());
        writer.mo193593r0("tabs");
        C46463b.m146338b(C46463b.m146339c(C57986b1.f230594a, true)).toJson(writer, customScalarAdapters, value.getTabs());
        writer.mo193593r0("clickable");
        C46463b.m146338b(C46463b.m146339c(C58080r0.f231018a, true)).toJson(writer, customScalarAdapters, value.getClickable());
    }
}
