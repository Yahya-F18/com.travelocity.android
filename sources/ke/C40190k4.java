package ke;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import ke.UiToggle;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UiToggleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lke/k4;", "Lma/a;", "Lke/i4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lke/i4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lke/i4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.k4 */
/* loaded from: classes12.dex */
public final class C40190k4 implements InterfaceC46460a<UiToggle> {

    /* renamed from: a */
    @NotNull
    public static final C40190k4 f156401a = new C40190k4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("checked", "enabled", PillElement.JSON_PROPERTY_LABEL, "checkedLabel", "uncheckedLabel", "checkedAccessibilityLabel", "uncheckedAccessibilityLabel", "checkedAnalytics", "uncheckedAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UiToggle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        UiToggle.CheckedAnalytics checkedAnalytics = null;
        UiToggle.UncheckedAnalytics uncheckedAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    checkedAnalytics = (UiToggle.CheckedAnalytics) C46463b.m146338b(C46463b.m146339c(C40184j4.f156384a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    uncheckedAnalytics = (UiToggle.UncheckedAnalytics) C46463b.m146338b(C46463b.m146339c(C40196l4.f156415a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "checked");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (boolFromJson2 == null) {
                        C46471f.m146418a(reader, "enabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = boolFromJson2.booleanValue();
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "checkedLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new UiToggle(zBooleanValue, zBooleanValue2, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, checkedAnalytics, uncheckedAnalytics);
                    }
                    C46471f.m146418a(reader, "uncheckedLabel");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UiToggle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("checked");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getChecked()));
        writer.mo193593r0("enabled");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEnabled()));
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        InterfaceC46460a<String> interfaceC46460a2 = C46463b.f186407a;
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("checkedLabel");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getCheckedLabel());
        writer.mo193593r0("uncheckedLabel");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getUncheckedLabel());
        writer.mo193593r0("checkedAccessibilityLabel");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCheckedAccessibilityLabel());
        writer.mo193593r0("uncheckedAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getUncheckedAccessibilityLabel());
        writer.mo193593r0("checkedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C40184j4.f156384a, true)).toJson(writer, customScalarAdapters, value.getCheckedAnalytics());
        writer.mo193593r0("uncheckedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C40196l4.f156415a, true)).toJson(writer, customScalarAdapters, value.getUncheckedAnalytics());
    }
}
