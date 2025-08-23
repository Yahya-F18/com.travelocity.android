package p268gk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.jh3;
import nd0.C54523os;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormTextInput;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SmartFormTextInputImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgk/o2;", "Lma/a;", "Lgk/m2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgk/m2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgk/m2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.o2 */
/* loaded from: classes13.dex */
public final class C30264o2 implements InterfaceC46460a<SmartFormTextInput> {

    /* renamed from: a */
    @NotNull
    public static final C30264o2 f113179a = new C30264o2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "inputId", "instructions", PillElement.JSON_PROPERTY_LABEL, "placeholder", "readOnly", "required", "variant", "value", "analyticsData");

    /* renamed from: c */
    public static final int f113181c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SmartFormTextInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        Boolean boolFromJson2 = null;
        jh3 jh3VarFromJson = null;
        String strFromJson6 = null;
        SmartFormTextInput.AnalyticsData analyticsData = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson;
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson;
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    bool = boolFromJson;
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson;
                    jh3VarFromJson = C54523os.f216923a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson;
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    analyticsData = (SmartFormTextInput.AnalyticsData) C46463b.m146338b(C46463b.m146340d(C30260n2.f113167a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = boolFromJson;
                    boolFromJson2 = boolFromJson2;
                    continue;
                default:
                    Boolean bool2 = boolFromJson;
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "inputId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "readOnly");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool3 = boolFromJson2;
                    boolean zBooleanValue = bool2.booleanValue();
                    if (bool3 == null) {
                        C46471f.m146418a(reader, "required");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = bool3.booleanValue();
                    if (jh3VarFromJson != null) {
                        return new SmartFormTextInput(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, zBooleanValue, zBooleanValue2, jh3VarFromJson, strFromJson6, analyticsData);
                    }
                    C46471f.m146418a(reader, "variant");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SmartFormTextInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("inputId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getInputId());
        writer.mo193593r0("instructions");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getInstructions());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("placeholder");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
        writer.mo193593r0("readOnly");
        InterfaceC46460a<Boolean> interfaceC46460a2 = C46463b.f186412f;
        interfaceC46460a2.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getReadOnly()));
        writer.mo193593r0("required");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getRequired()));
        writer.mo193593r0("variant");
        C54523os.f216923a.toJson(writer, customScalarAdapters, value.getVariant());
        writer.mo193593r0("value");
        c46496r0.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("analyticsData");
        C46463b.m146338b(C46463b.m146340d(C30260n2.f113167a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAnalyticsData());
    }
}
