package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import p813zj.ShoppingTextInputField;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingTextInputFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/cc;", "Lma/a;", "Lzj/wb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/wb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/wb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.cc */
/* loaded from: classes13.dex */
public final class C87539cc implements InterfaceC46460a<ShoppingTextInputField> {

    /* renamed from: a */
    @NotNull
    public static final C87539cc f362479a = new C87539cc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "action", "id", PillElement.JSON_PROPERTY_LABEL, "placeholder", "primary", "secondary", "selected", "typeaheadInfo", IconElement.JSON_PROPERTY_ICON, "analytics", "multiSelections", "autoSuggest", "textInputReceivers", "textInputEmitters");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingTextInputField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ShoppingTextInputField.Action action = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        ShoppingTextInputField.TypeaheadInfo typeaheadInfo = null;
        ShoppingTextInputField.Icon icon = null;
        ShoppingTextInputField.Analytics analytics = null;
        List list = null;
        ShoppingTextInputField.AutoSuggest autoSuggest = null;
        List list2 = null;
        List list3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    action = (ShoppingTextInputField.Action) C46463b.m146338b(C46463b.m146339c(C87852xb.f363696a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = strFromJson;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = strFromJson;
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str = strFromJson;
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    str = strFromJson;
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    str = strFromJson;
                    typeaheadInfo = (ShoppingTextInputField.TypeaheadInfo) C46463b.m146338b(C46463b.m146339c(C87584fc.f362712a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    str = strFromJson;
                    icon = (ShoppingTextInputField.Icon) C46463b.m146338b(C46463b.m146339c(C87509ac.f362320a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    str = strFromJson;
                    analytics = (ShoppingTextInputField.Analytics) C46463b.m146339c(C87866yb.f363746a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    str = strFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87524bc.f362379a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    autoSuggest = (ShoppingTextInputField.AutoSuggest) C46463b.m146338b(C46463b.m146339c(C87880zb.f363777a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 13:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87569ec.f362621a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 14:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87554dc.f362520a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    reader.rewind();
                    ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFieldsFromJson = C87566e9.f362615a.fromJson(reader, customScalarAdapters);
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (analytics != null) {
                        return new ShoppingTextInputField(strFromJson, action, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, strFromJson7, typeaheadInfo, icon, analytics, list, autoSuggest, list2, list3, shoppingSortAndFilterCommonFieldsFromJson);
                    }
                    C46471f.m146418a(reader, "analytics");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingTextInputField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C87852xb.f363696a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("id");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("placeholder");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
        writer.mo193593r0("primary");
        c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondary");
        c46496r0.toJson(writer, customScalarAdapters, value.getSecondary());
        writer.mo193593r0("selected");
        c46496r0.toJson(writer, customScalarAdapters, value.getSelected());
        writer.mo193593r0("typeaheadInfo");
        C46463b.m146338b(C46463b.m146339c(C87584fc.f362712a, true)).toJson(writer, customScalarAdapters, value.getTypeaheadInfo());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C87509ac.f362320a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C87866yb.f363746a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("multiSelections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87524bc.f362379a, false, 1, null))).toJson(writer, customScalarAdapters, value.m276284i());
        writer.mo193593r0("autoSuggest");
        C46463b.m146338b(C46463b.m146339c(C87880zb.f363777a, true)).toJson(writer, customScalarAdapters, value.getAutoSuggest());
        writer.mo193593r0("textInputReceivers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87569ec.f362621a, true))).toJson(writer, customScalarAdapters, value.m276291p());
        writer.mo193593r0("textInputEmitters");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87554dc.f362520a, true))).toJson(writer, customScalarAdapters, value.m276290o());
        C87566e9.f362615a.toJson(writer, customScalarAdapters, value.getShoppingSortAndFilterCommonFields());
    }
}
