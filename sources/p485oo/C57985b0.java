package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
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
import p485oo.ExperimentalCarouselConfig;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalCarouselConfigImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/b0;", "Lma/a;", "Loo/z;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/z;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/z;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.b0 */
/* loaded from: classes14.dex */
public final class C57985b0 implements InterfaceC46460a<ExperimentalCarouselConfig> {

    /* renamed from: a */
    @NotNull
    public static final C57985b0 f230591a = new C57985b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "hideNav", "imagesList", "itemsVisible", "nextButton", "prevButton", "naturalWidth", CarouselElement.JSON_PROPERTY_PEEK);

    /* renamed from: c */
    public static final int f230593c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalCarouselConfig fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        ExperimentalCarouselConfig.Analytics analytics = null;
        Boolean boolFromJson3 = null;
        List list = null;
        ExperimentalCarouselConfig.ItemsVisible itemsVisible = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    analytics = (ExperimentalCarouselConfig.Analytics) C46463b.m146338b(C46463b.m146339c(C57979a0.f230573a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 2:
                    bool = boolFromJson2;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57991c0.f230613a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson2;
                    itemsVisible = (ExperimentalCarouselConfig.ItemsVisible) C46463b.m146338b(C46463b.m146339c(C57997d0.f230631a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson2;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    bool = boolFromJson2;
                    boolFromJson3 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "hideNav");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool3 = boolFromJson3;
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "naturalWidth");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = bool2.booleanValue();
                    if (bool3 != null) {
                        return new ExperimentalCarouselConfig(analytics, zBooleanValue, list, itemsVisible, strFromJson, strFromJson2, zBooleanValue2, bool3.booleanValue());
                    }
                    C46471f.m146418a(reader, CarouselElement.JSON_PROPERTY_PEEK);
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalCarouselConfig value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C57979a0.f230573a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("hideNav");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getHideNav()));
        writer.mo193593r0("imagesList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57991c0.f230613a, true))).toJson(writer, customScalarAdapters, value.m181836c());
        writer.mo193593r0("itemsVisible");
        C46463b.m146338b(C46463b.m146339c(C57997d0.f230631a, true)).toJson(writer, customScalarAdapters, value.getItemsVisible());
        writer.mo193593r0("nextButton");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getNextButton());
        writer.mo193593r0("prevButton");
        c46496r0.toJson(writer, customScalarAdapters, value.getPrevButton());
        writer.mo193593r0("naturalWidth");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getNaturalWidth()));
        writer.mo193593r0(CarouselElement.JSON_PROPERTY_PEEK);
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getPeek()));
    }
}
