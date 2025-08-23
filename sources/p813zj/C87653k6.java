package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.xe3;
import nd0.C54229gs;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingRangeFilterOption;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingRangeFilterOptionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/k6;", "Lma/a;", "Lzj/e6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/e6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/e6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.k6 */
/* loaded from: classes13.dex */
public final class C87653k6 implements InterfaceC46460a<ShoppingRangeFilterOption> {

    /* renamed from: a */
    @NotNull
    public static final C87653k6 f362954a = new C87653k6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analytics", "selected", "characteristics", "receivers", "emitters", "maxAccessibility", "minAccessibility", "sliderType");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingRangeFilterOption fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ShoppingRangeFilterOption.Analytics analytics = null;
        ShoppingRangeFilterOption.Selected selected = null;
        ShoppingRangeFilterOption.Characteristics characteristics = null;
        List list = null;
        List list2 = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        xe3 xe3VarFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (ShoppingRangeFilterOption.Analytics) C46463b.m146338b(C46463b.m146339c(C87578f6.f362646a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    selected = (ShoppingRangeFilterOption.Selected) C46463b.m146339c(C87638j6.f362909a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    characteristics = (ShoppingRangeFilterOption.Characteristics) C46463b.m146339c(C87593g6.f362756a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87623i6.f362872a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87608h6.f362826a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    xe3VarFromJson = C54229gs.f216622a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    reader.rewind();
                    ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFieldsFromJson = C87657ka.f362962a.fromJson(reader, customScalarAdapters);
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (selected == null) {
                        C46471f.m146418a(reader, "selected");
                        throw new KotlinNothingValueException();
                    }
                    if (characteristics == null) {
                        C46471f.m146418a(reader, "characteristics");
                        throw new KotlinNothingValueException();
                    }
                    if (xe3VarFromJson != null) {
                        return new ShoppingRangeFilterOption(strFromJson, analytics, selected, characteristics, list, list2, strFromJson2, strFromJson3, xe3VarFromJson, shoppingSortAndFilterOptionFieldsFromJson);
                    }
                    C46471f.m146418a(reader, "sliderType");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingRangeFilterOption value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C87578f6.f362646a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("selected");
        C46463b.m146339c(C87638j6.f362909a, true).toJson(writer, customScalarAdapters, value.getSelected());
        writer.mo193593r0("characteristics");
        C46463b.m146339c(C87593g6.f362756a, true).toJson(writer, customScalarAdapters, value.getCharacteristics());
        writer.mo193593r0("receivers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87623i6.f362872a, true))).toJson(writer, customScalarAdapters, value.m275180h());
        writer.mo193593r0("emitters");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87608h6.f362826a, true))).toJson(writer, customScalarAdapters, value.m275177e());
        writer.mo193593r0("maxAccessibility");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getMaxAccessibility());
        writer.mo193593r0("minAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getMinAccessibility());
        writer.mo193593r0("sliderType");
        C54229gs.f216622a.toJson(writer, customScalarAdapters, value.getSliderType());
        C87657ka.f362962a.toJson(writer, customScalarAdapters, value.getShoppingSortAndFilterOptionFields());
    }
}
