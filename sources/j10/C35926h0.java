package j10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import j10.EgdsSearchFormDatePickerField;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsSearchFormDatePickerFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lj10/h0;", "Lma/a;", "Lj10/f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lj10/f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lj10/f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j10.h0 */
/* loaded from: classes15.dex */
public final class C35926h0 implements InterfaceC46460a<EgdsSearchFormDatePickerField> {

    /* renamed from: a */
    @NotNull
    public static final C35926h0 f137680a = new C35926h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "labelTemplate", "leftIcon", "placeholder", "required", "rightIcon", "validations", "value");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsSearchFormDatePickerField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsSearchFormDatePickerField.Action action = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        EgdsSearchFormDatePickerField.LabelTemplate labelTemplate = null;
        EgdsSearchFormDatePickerField.LeftIcon leftIcon = null;
        String strFromJson5 = null;
        Boolean boolFromJson = null;
        EgdsSearchFormDatePickerField.RightIcon rightIcon = null;
        List list = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    action = (EgdsSearchFormDatePickerField.Action) C46463b.m146338b(C46463b.m146339c(C35924g0.f137676a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    labelTemplate = (EgdsSearchFormDatePickerField.LabelTemplate) C46463b.m146338b(C46463b.m146339c(C35928i0.f137684a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    leftIcon = (EgdsSearchFormDatePickerField.LeftIcon) C46463b.m146338b(C46463b.m146339c(C35930j0.f137688a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    rightIcon = (EgdsSearchFormDatePickerField.RightIcon) C46463b.m146338b(C46463b.m146339c(C35932k0.f137692a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35934l0.f137696a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new EgdsSearchFormDatePickerField(action, strFromJson, strFromJson2, strFromJson3, strFromJson4, labelTemplate, leftIcon, strFromJson5, boolFromJson, rightIcon, list, strFromJson6);
                    }
                    C46471f.m146418a(reader, "egdsElementId");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsSearchFormDatePickerField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C35924g0.f137676a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("egdsElementId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("errorMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("instructions");
        c46496r0.toJson(writer, customScalarAdapters, value.getInstructions());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("labelTemplate");
        C46463b.m146338b(C46463b.m146339c(C35928i0.f137684a, true)).toJson(writer, customScalarAdapters, value.getLabelTemplate());
        writer.mo193593r0("leftIcon");
        C46463b.m146338b(C46463b.m146339c(C35930j0.f137688a, true)).toJson(writer, customScalarAdapters, value.getLeftIcon());
        writer.mo193593r0("placeholder");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
        writer.mo193593r0("required");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C35932k0.f137692a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35934l0.f137696a, true))).toJson(writer, customScalarAdapters, value.m107495m());
        writer.mo193593r0("value");
        c46496r0.toJson(writer, customScalarAdapters, value.getValue());
    }
}
