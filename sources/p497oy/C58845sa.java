package p497oy;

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
import p497oy.ProductCardContent;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductCardContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/sa;", "Lma/a;", "Loy/ra$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/ra$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/ra$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.sa */
/* loaded from: classes15.dex */
public final class C58845sa implements InterfaceC46460a<ProductCardContent.Content> {

    /* renamed from: a */
    @NotNull
    public static final C58845sa f233912a = new C58845sa();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductCardContent.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        ProductCardContent.OnShoppingLoadSharedUI onShoppingLoadSharedUIFromJson;
        ProductCardSheetListContent productCardSheetListContentFromJson;
        ProductCardSheetTabularContent productCardSheetTabularContentFromJson;
        ProductCardSheetTabListContent productCardSheetTabListContentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ProductCardSheetSectionalContent productCardSheetSectionalContentFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingLoadSharedUI"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onShoppingLoadSharedUIFromJson = C58879ua.f234002a.fromJson(reader, customScalarAdapters);
        } else {
            onShoppingLoadSharedUIFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingProductCardSheetListContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productCardSheetListContentFromJson = C58559cb.f232981a.fromJson(reader, customScalarAdapters);
        } else {
            productCardSheetListContentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingProductCardSheetTabularContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productCardSheetTabularContentFromJson = C58828rb.f233871a.fromJson(reader, customScalarAdapters);
        } else {
            productCardSheetTabularContentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingProductCardSheetTabListContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productCardSheetTabListContentFromJson = C58738mb.f233575a.fromJson(reader, customScalarAdapters);
        } else {
            productCardSheetTabListContentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingProductCardSheetSectionalContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productCardSheetSectionalContentFromJson = C58631gb.f233203a.fromJson(reader, customScalarAdapters);
        }
        return new ProductCardContent.Content(strFromJson, onShoppingLoadSharedUIFromJson, productCardSheetListContentFromJson, productCardSheetTabularContentFromJson, productCardSheetTabListContentFromJson, productCardSheetSectionalContentFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductCardContent.Content value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnShoppingLoadSharedUI() != null) {
            C58879ua.f234002a.toJson(writer, customScalarAdapters, value.getOnShoppingLoadSharedUI());
        }
        if (value.getProductCardSheetListContent() != null) {
            C58559cb.f232981a.toJson(writer, customScalarAdapters, value.getProductCardSheetListContent());
        }
        if (value.getProductCardSheetTabularContent() != null) {
            C58828rb.f233871a.toJson(writer, customScalarAdapters, value.getProductCardSheetTabularContent());
        }
        if (value.getProductCardSheetTabListContent() != null) {
            C58738mb.f233575a.toJson(writer, customScalarAdapters, value.getProductCardSheetTabListContent());
        }
        if (value.getProductCardSheetSectionalContent() != null) {
            C58631gb.f233203a.toJson(writer, customScalarAdapters, value.getProductCardSheetSectionalContent());
        }
    }
}
