package ge;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsCarousel;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import us.C76411x1;
import us.ValuePropBannerCardItem;

/* compiled from: EgdsCarouselImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lge/b2;", "Lma/a;", "Lge/z1$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lge/z1$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lge/z1$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.b2 */
/* loaded from: classes12.dex */
public final class C29378b2 implements InterfaceC46460a<EgdsCarousel.Item> {

    /* renamed from: a */
    @NotNull
    public static final C29378b2 f109612a = new C29378b2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsCarousel.Item fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        EgdsCardCarouselItem egdsCardCarouselItemFromJson;
        EgdsMediaCarouselItem egdsMediaCarouselItemM87770a;
        CarouselButton carouselButtonFromJson;
        DiscoverMoreItem discoverMoreItemM87831a;
        ValuePropBannerCardItem valuePropBannerCardItemM239406a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        HomeCarouselItem homeCarouselItemM87390a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSCardCarouselItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsCardCarouselItemFromJson = C29608s1.f110465a.fromJson(reader, customScalarAdapters);
        } else {
            egdsCardCarouselItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMediaCarouselItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsMediaCarouselItemM87770a = C29493j5.f110052a.fromJson(reader, customScalarAdapters);
        } else {
            egdsMediaCarouselItemM87770a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarouselButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            carouselButtonFromJson = C29431f.f109844a.fromJson(reader, customScalarAdapters);
        } else {
            carouselButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DiscoverMoreItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            discoverMoreItemM87831a = C29515l.f110113a.fromJson(reader, customScalarAdapters);
        } else {
            discoverMoreItemM87831a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ValuePropBannerCardItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            valuePropBannerCardItemM239406a = C76411x1.f309889a.fromJson(reader, customScalarAdapters);
        } else {
            valuePropBannerCardItemM239406a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("HomeCarouselItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            homeCarouselItemM87390a = C29388bc.f109682a.fromJson(reader, customScalarAdapters);
        }
        return new EgdsCarousel.Item(strFromJson, egdsCardCarouselItemFromJson, egdsMediaCarouselItemM87770a, carouselButtonFromJson, discoverMoreItemM87831a, valuePropBannerCardItemM239406a, homeCarouselItemM87390a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsCarousel.Item value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsCardCarouselItem() != null) {
            C29608s1.f110465a.toJson(writer, customScalarAdapters, value.getEgdsCardCarouselItem());
        }
        if (value.getEgdsMediaCarouselItem() != null) {
            C29493j5.f110052a.toJson(writer, customScalarAdapters, value.getEgdsMediaCarouselItem());
        }
        if (value.getCarouselButton() != null) {
            C29431f.f109844a.toJson(writer, customScalarAdapters, value.getCarouselButton());
        }
        if (value.getDiscoverMoreItem() != null) {
            C29515l.f110113a.toJson(writer, customScalarAdapters, value.getDiscoverMoreItem());
        }
        if (value.getValuePropBannerCardItem() != null) {
            C76411x1.f309889a.toJson(writer, customScalarAdapters, value.getValuePropBannerCardItem());
        }
        if (value.getHomeCarouselItem() != null) {
            C29388bc.f109682a.toJson(writer, customScalarAdapters, value.getHomeCarouselItem());
        }
    }
}
