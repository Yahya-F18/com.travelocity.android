package p813zj;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p813zj.ShoppingSelectableFilterOption;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingSelectableFilterOptionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/l7;", "Lma/a;", "Lzj/g7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/g7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/g7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.l7 */
/* loaded from: classes13.dex */
public final class C87669l7 implements InterfaceC46460a<ShoppingSelectableFilterOption> {

    /* renamed from: a */
    @NotNull
    public static final C87669l7 f362992a = new C87669l7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "value", "description", Constants.HOTEL_FILTER_ACCESSIBILITY, "selected", "disabled", "default", "selectAnalytics", "deselectAnalytics", "receivers", "emitters");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingSelectableFilterOption fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        Boolean boolFromJson3 = null;
        ShoppingSelectableFilterOption.SelectAnalytics selectAnalytics = null;
        ShoppingSelectableFilterOption.DeselectAnalytics deselectAnalytics = null;
        List list = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    bool = boolFromJson2;
                    boolFromJson3 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson2;
                    selectAnalytics = (ShoppingSelectableFilterOption.SelectAnalytics) C46463b.m146339c(C87654k7.f362956a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson2;
                    deselectAnalytics = (ShoppingSelectableFilterOption.DeselectAnalytics) C46463b.m146339c(C87609h7.f362828a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    bool = boolFromJson2;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87639j7.f362911a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    bool = boolFromJson2;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87624i7.f362874a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    reader.rewind();
                    ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFieldsFromJson = C87657ka.f362962a.fromJson(reader, customScalarAdapters);
                    Boolean bool2 = boolFromJson2;
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "value");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "selected");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool3 = boolFromJson3;
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "disabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = bool2.booleanValue();
                    if (bool3 == null) {
                        C46471f.m146418a(reader, "default");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue3 = bool3.booleanValue();
                    if (selectAnalytics == null) {
                        C46471f.m146418a(reader, "selectAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (deselectAnalytics != null) {
                        return new ShoppingSelectableFilterOption(strFromJson, strFromJson2, strFromJson3, strFromJson4, zBooleanValue, zBooleanValue2, zBooleanValue3, selectAnalytics, deselectAnalytics, list, list2, shoppingSortAndFilterOptionFieldsFromJson);
                    }
                    C46471f.m146418a(reader, "deselectAnalytics");
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingSelectableFilterOption value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("value");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("selected");
        InterfaceC46460a<Boolean> interfaceC46460a2 = C46463b.f186412f;
        interfaceC46460a2.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSelected()));
        writer.mo193593r0("disabled");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
        writer.mo193593r0("default");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDefault()));
        writer.mo193593r0("selectAnalytics");
        C46463b.m146339c(C87654k7.f362956a, true).toJson(writer, customScalarAdapters, value.getSelectAnalytics());
        writer.mo193593r0("deselectAnalytics");
        C46463b.m146339c(C87609h7.f362828a, true).toJson(writer, customScalarAdapters, value.getDeselectAnalytics());
        writer.mo193593r0("receivers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87639j7.f362911a, true))).toJson(writer, customScalarAdapters, value.m275369i());
        writer.mo193593r0("emitters");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87624i7.f362874a, true))).toJson(writer, customScalarAdapters, value.m275368h());
        C87657ka.f362962a.toJson(writer, customScalarAdapters, value.getShoppingSortAndFilterOptionFields());
    }
}
