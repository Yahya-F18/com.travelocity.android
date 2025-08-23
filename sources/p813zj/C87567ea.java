package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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

/* compiled from: ShoppingSortAndFilterFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/ea;", "Lma/a;", "Lzj/da;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/da;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/da;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.ea */
/* loaded from: classes13.dex */
public final class C87567ea implements InterfaceC46460a<ShoppingSortAndFilterField> {

    /* renamed from: a */
    @NotNull
    public static final C87567ea f362617a = new C87567ea();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingSortAndFilterField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        ShoppingDropdownField shoppingDropdownFieldFromJson;
        ShoppingSelectionField shoppingSelectionFieldFromJson;
        ShoppingMultiSelectionField shoppingMultiSelectionFieldFromJson;
        ShoppingRangeField shoppingRangeFieldFromJson;
        ShoppingMultiSelectionTileField shoppingMultiSelectionTileFieldFromJson;
        ShoppingMultiSelectionStackedTileField shoppingMultiSelectionStackedTileFieldFromJson;
        ShoppingTextInputField shoppingTextInputFieldFromJson;
        ShoppingStepInputField shoppingStepInputFieldFromJson;
        ShoppingSelectedFiltersField shoppingSelectedFiltersFieldFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShoppingRangeTextInputField shoppingRangeTextInputFieldFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingDropdownField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingDropdownFieldFromJson = C87517b5.f362353a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingDropdownFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingSelectionField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingSelectionFieldFromJson = C87625i8.f362876a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingSelectionFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingMultiSelectionField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingMultiSelectionFieldFromJson = C87577f5.f362644a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingMultiSelectionFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingRangeField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingRangeFieldFromJson = C87548d6.f362499a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingRangeFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingMultiSelectionTileField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingMultiSelectionTileFieldFromJson = C87682m5.f363028a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingMultiSelectionTileFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingMultiSelectionStackedTileField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingMultiSelectionStackedTileFieldFromJson = C87622i5.f362870a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingMultiSelectionStackedTileFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingTextInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingTextInputFieldFromJson = C87539cc.f362479a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingTextInputFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingStepInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingStepInputFieldFromJson = C87808ub.f363488a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingStepInputFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingSelectedFiltersField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingSelectedFiltersFieldFromJson = C87505a8.f362312a.fromJson(reader, customScalarAdapters);
        } else {
            shoppingSelectedFiltersFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingRangeTextInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingRangeTextInputFieldFromJson = C87534c7.f362437a.fromJson(reader, customScalarAdapters);
        }
        return new ShoppingSortAndFilterField(strFromJson, shoppingDropdownFieldFromJson, shoppingSelectionFieldFromJson, shoppingMultiSelectionFieldFromJson, shoppingRangeFieldFromJson, shoppingMultiSelectionTileFieldFromJson, shoppingMultiSelectionStackedTileFieldFromJson, shoppingTextInputFieldFromJson, shoppingStepInputFieldFromJson, shoppingSelectedFiltersFieldFromJson, shoppingRangeTextInputFieldFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingSortAndFilterField value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getShoppingDropdownField() != null) {
            C87517b5.f362353a.toJson(writer, customScalarAdapters, value.getShoppingDropdownField());
        }
        if (value.getShoppingSelectionField() != null) {
            C87625i8.f362876a.toJson(writer, customScalarAdapters, value.getShoppingSelectionField());
        }
        if (value.getShoppingMultiSelectionField() != null) {
            C87577f5.f362644a.toJson(writer, customScalarAdapters, value.getShoppingMultiSelectionField());
        }
        if (value.getShoppingRangeField() != null) {
            C87548d6.f362499a.toJson(writer, customScalarAdapters, value.getShoppingRangeField());
        }
        if (value.getShoppingMultiSelectionTileField() != null) {
            C87682m5.f363028a.toJson(writer, customScalarAdapters, value.getShoppingMultiSelectionTileField());
        }
        if (value.getShoppingMultiSelectionStackedTileField() != null) {
            C87622i5.f362870a.toJson(writer, customScalarAdapters, value.getShoppingMultiSelectionStackedTileField());
        }
        if (value.getShoppingTextInputField() != null) {
            C87539cc.f362479a.toJson(writer, customScalarAdapters, value.getShoppingTextInputField());
        }
        if (value.getShoppingStepInputField() != null) {
            C87808ub.f363488a.toJson(writer, customScalarAdapters, value.getShoppingStepInputField());
        }
        if (value.getShoppingSelectedFiltersField() != null) {
            C87505a8.f362312a.toJson(writer, customScalarAdapters, value.getShoppingSelectedFiltersField());
        }
        if (value.getShoppingRangeTextInputField() != null) {
            C87534c7.f362437a.toJson(writer, customScalarAdapters, value.getShoppingRangeTextInputField());
        }
    }
}
