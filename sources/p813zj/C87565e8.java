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
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSelectionExpando;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingSelectionExpandoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/e8;", "Lma/a;", "Lzj/b8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/b8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/b8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.e8 */
/* loaded from: classes13.dex */
public final class C87565e8 implements InterfaceC46460a<ShoppingSelectionExpando> {

    /* renamed from: a */
    @NotNull
    public static final C87565e8 f362613a = new C87565e8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("threshold", "collapseLabel", "expandLabel", "collapseAccessibilityLabel", "expandAccessibilityLabel", "collapseAnalytics", "expandAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingSelectionExpando fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        ShoppingSelectionExpando.CollapseAnalytics collapseAnalytics = null;
        ShoppingSelectionExpando.ExpandAnalytics expandAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    collapseAnalytics = (ShoppingSelectionExpando.CollapseAnalytics) C46463b.m146339c(C87535c8.f362439a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    expandAnalytics = (ShoppingSelectionExpando.ExpandAnalytics) C46463b.m146339c(C87550d8.f362503a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "collapseLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "expandLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (collapseAnalytics == null) {
                        C46471f.m146418a(reader, "collapseAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (expandAnalytics != null) {
                        return new ShoppingSelectionExpando(numFromJson, strFromJson, strFromJson2, strFromJson3, strFromJson4, collapseAnalytics, expandAnalytics);
                    }
                    C46471f.m146418a(reader, "expandAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingSelectionExpando value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("threshold");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getThreshold());
        writer.mo193593r0("collapseLabel");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollapseLabel());
        writer.mo193593r0("expandLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExpandLabel());
        writer.mo193593r0("collapseAccessibilityLabel");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCollapseAccessibilityLabel());
        writer.mo193593r0("expandAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getExpandAccessibilityLabel());
        writer.mo193593r0("collapseAnalytics");
        C46463b.m146339c(C87535c8.f362439a, true).toJson(writer, customScalarAdapters, value.getCollapseAnalytics());
        writer.mo193593r0("expandAnalytics");
        C46463b.m146339c(C87550d8.f362503a, true).toJson(writer, customScalarAdapters, value.getExpandAnalytics());
    }
}
