package p654uv;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p654uv.ShoppingListingContentListAttributes;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingListingContentListAttributesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luv/g0;", "Lma/a;", "Luv/c0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luv/c0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luv/c0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uv.g0 */
/* loaded from: classes15.dex */
public final class C76509g0 implements InterfaceC46460a<ShoppingListingContentListAttributes> {

    /* renamed from: a */
    @NotNull
    public static final C76509g0 f310354a = new C76509g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingListingContentListAttributes fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        ShoppingListingContentListAttributes.OnProductListContentEventAttributes onProductListContentEventAttributesFromJson;
        ShoppingListingContentListAttributes.OnDestinationListContentEventAttributes onDestinationListContentEventAttributesFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShoppingListingContentListAttributes.OnCategoryListContentEventAttributes onCategoryListContentEventAttributesFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ProductListContentEventAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onProductListContentEventAttributesFromJson = C76507f0.f310313a.fromJson(reader, customScalarAdapters);
        } else {
            onProductListContentEventAttributesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DestinationListContentEventAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onDestinationListContentEventAttributesFromJson = C76505e0.f310309a.fromJson(reader, customScalarAdapters);
        } else {
            onDestinationListContentEventAttributesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CategoryListContentEventAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCategoryListContentEventAttributesFromJson = C76503d0.f310305a.fromJson(reader, customScalarAdapters);
        }
        return new ShoppingListingContentListAttributes(strFromJson, onProductListContentEventAttributesFromJson, onDestinationListContentEventAttributesFromJson, onCategoryListContentEventAttributesFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingListingContentListAttributes value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnProductListContentEventAttributes() != null) {
            C76507f0.f310313a.toJson(writer, customScalarAdapters, value.getOnProductListContentEventAttributes());
        }
        if (value.getOnDestinationListContentEventAttributes() != null) {
            C76505e0.f310309a.toJson(writer, customScalarAdapters, value.getOnDestinationListContentEventAttributes());
        }
        if (value.getOnCategoryListContentEventAttributes() != null) {
            C76503d0.f310305a.toJson(writer, customScalarAdapters, value.getOnCategoryListContentEventAttributes());
        }
    }
}
