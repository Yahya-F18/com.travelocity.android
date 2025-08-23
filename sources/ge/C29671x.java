package ge;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicCheckBox;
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
import md0.kl0;
import nd0.C54541p9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsBasicCheckBoxImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lge/x;", "Lma/a;", "Lge/u;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lge/u;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lge/u;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.x */
/* loaded from: classes12.dex */
public final class C29671x implements InterfaceC46460a<EgdsBasicCheckBox> {

    /* renamed from: a */
    @NotNull
    public static final C29671x f110701a = new C29671x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("name", "checkboxLabel", "egdsElementId", "description", "state", "enabled", "errorMessage", "value", "checkboxRequired", "checkedAnalytics", "uncheckedAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsBasicCheckBox fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        EgdsBasicCheckBox.CheckboxLabel checkboxLabel = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        kl0 kl0VarFromJson = null;
        Boolean boolFromJson2 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        EgdsBasicCheckBox.CheckedAnalytics checkedAnalytics = null;
        EgdsBasicCheckBox.UncheckedAnalytics uncheckedAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    checkboxLabel = (EgdsBasicCheckBox.CheckboxLabel) C46463b.m146340d(C29645v.f110607a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson;
                    kl0VarFromJson = C54541p9.f216941a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    bool = boolFromJson;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson;
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson;
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    bool = boolFromJson;
                    checkedAnalytics = (EgdsBasicCheckBox.CheckedAnalytics) C46463b.m146338b(C46463b.m146339c(C29658w.f110659a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    bool = boolFromJson;
                    uncheckedAnalytics = (EgdsBasicCheckBox.UncheckedAnalytics) C46463b.m146338b(C46463b.m146339c(C29684y.f110736a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson;
                    if (checkboxLabel == null) {
                        C46471f.m146418a(reader, "checkboxLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (kl0VarFromJson == null) {
                        C46471f.m146418a(reader, "state");
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "enabled");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool3 = boolFromJson2;
                    boolean zBooleanValue = bool2.booleanValue();
                    if (bool3 != null) {
                        return new EgdsBasicCheckBox(strFromJson, checkboxLabel, strFromJson2, strFromJson3, kl0VarFromJson, zBooleanValue, strFromJson4, strFromJson5, bool3.booleanValue(), checkedAnalytics, uncheckedAnalytics);
                    }
                    C46471f.m146418a(reader, "checkboxRequired");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsBasicCheckBox value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("name");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("checkboxLabel");
        C46463b.m146340d(C29645v.f110607a, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckboxLabel());
        writer.mo193593r0("egdsElementId");
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("description");
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("state");
        C54541p9.f216941a.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("enabled");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEnabled()));
        writer.mo193593r0("errorMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("value");
        c46496r0.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("checkboxRequired");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getCheckboxRequired()));
        writer.mo193593r0("checkedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C29658w.f110659a, true)).toJson(writer, customScalarAdapters, value.getCheckedAnalytics());
        writer.mo193593r0("uncheckedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C29684y.f110736a, true)).toJson(writer, customScalarAdapters, value.getUncheckedAnalytics());
    }
}
