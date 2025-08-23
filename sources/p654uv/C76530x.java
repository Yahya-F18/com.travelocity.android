package p654uv;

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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p654uv.ShoppingListingContainer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingListingContainerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luv/x;", "Lma/a;", "Luv/g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luv/g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luv/g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uv.x */
/* loaded from: classes15.dex */
public final class C76530x implements InterfaceC46460a<ShoppingListingContainer> {

    /* renamed from: a */
    @NotNull
    public static final C76530x f310408a = new C76530x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("containerHeader", "impressionAnalytics", "items", "clickstreamAnalytics", "listingId", "actionItems", "shoppingJoinListContainer");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingListingContainer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShoppingListingContainer.ContainerHeader containerHeader = null;
        ShoppingListingContainer.ImpressionAnalytics impressionAnalytics = null;
        List listFromJson = null;
        ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics = null;
        String strFromJson = null;
        List list = null;
        ShoppingListingContainer.ShoppingJoinListContainer shoppingJoinListContainer = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    containerHeader = (ShoppingListingContainer.ContainerHeader) C46463b.m146338b(C46463b.m146339c(C76521o.f310390a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    impressionAnalytics = (ShoppingListingContainer.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C76524r.f310396a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C76525s.f310398a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    clickstreamAnalytics = (ShoppingListingContainer.ClickstreamAnalytics) C46463b.m146338b(C46463b.m146340d(C76520n.f310388a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76518l.f310384a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shoppingJoinListContainer = (ShoppingListingContainer.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146339c(C76529w.f310406a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new ShoppingListingContainer(containerHeader, impressionAnalytics, listFromJson, clickstreamAnalytics, strFromJson, list, shoppingJoinListContainer);
                    }
                    C46471f.m146418a(reader, "items");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingListingContainer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("containerHeader");
        C46463b.m146338b(C46463b.m146339c(C76521o.f310390a, true)).toJson(writer, customScalarAdapters, value.getContainerHeader());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C76524r.f310396a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146339c(C76525s.f310398a, true)).toJson(writer, customScalarAdapters, value.m239723e());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146338b(C46463b.m146340d(C76520n.f310388a, false, 1, null)).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
        writer.mo193593r0("listingId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getListingId());
        writer.mo193593r0("actionItems");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76518l.f310384a, true))).toJson(writer, customScalarAdapters, value.m239719a());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146339c(C76529w.f310406a, true)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
    }
}
