package q10;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsSearchFormTravelersFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lq10/m1;", "Lma/a;", "Lq10/k1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lq10/k1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lq10/k1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.m1 */
/* loaded from: classes15.dex */
public final class C61791m1 implements InterfaceC46460a<EgdsSearchFormTravelersField> {

    /* renamed from: a */
    @NotNull
    public static final C61791m1 f245711a = new C61791m1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "travelSelectorElementId", "errorMessage", "instructions", "travelSelectorLabel", "labelTemplate", "leftIcon", "placeholder", "required", "readOnly", "rightIcon", "validations", "value");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsSearchFormTravelersField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        EgdsSearchFormTravelersField.Action action = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        EgdsSearchFormTravelersField.LabelTemplate labelTemplate = null;
        EgdsSearchFormTravelersField.LeftIcon leftIcon = null;
        String strFromJson5 = null;
        Boolean boolFromJson2 = null;
        EgdsSearchFormTravelersField.RightIcon rightIcon = null;
        List list = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    action = (EgdsSearchFormTravelersField.Action) C46463b.m146338b(C46463b.m146339c(C61788l1.f245705a, true)).fromJson(reader, customScalarAdapters);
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
                    labelTemplate = (EgdsSearchFormTravelersField.LabelTemplate) C46463b.m146338b(C46463b.m146339c(C61794n1.f245736a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    leftIcon = (EgdsSearchFormTravelersField.LeftIcon) C46463b.m146338b(C46463b.m146339c(C61797o1.f245747a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    rightIcon = (EgdsSearchFormTravelersField.RightIcon) C46463b.m146338b(C46463b.m146339c(C61800p1.f245753a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C61803q1.f245759a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "travelSelectorElementId");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson != null) {
                        return new EgdsSearchFormTravelersField(action, strFromJson, strFromJson2, strFromJson3, strFromJson4, labelTemplate, leftIcon, strFromJson5, boolFromJson2, boolFromJson.booleanValue(), rightIcon, list, strFromJson6);
                    }
                    C46471f.m146418a(reader, "readOnly");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsSearchFormTravelersField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C61788l1.f245705a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("travelSelectorElementId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTravelSelectorElementId());
        writer.mo193593r0("errorMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("instructions");
        c46496r0.toJson(writer, customScalarAdapters, value.getInstructions());
        writer.mo193593r0("travelSelectorLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getTravelSelectorLabel());
        writer.mo193593r0("labelTemplate");
        C46463b.m146338b(C46463b.m146339c(C61794n1.f245736a, true)).toJson(writer, customScalarAdapters, value.getLabelTemplate());
        writer.mo193593r0("leftIcon");
        C46463b.m146338b(C46463b.m146339c(C61797o1.f245747a, true)).toJson(writer, customScalarAdapters, value.getLeftIcon());
        writer.mo193593r0("placeholder");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
        writer.mo193593r0("required");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
        writer.mo193593r0("readOnly");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getReadOnly()));
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C61800p1.f245753a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C61803q1.f245759a, true))).toJson(writer, customScalarAdapters, value.m192742n());
        writer.mo193593r0("value");
        c46496r0.toJson(writer, customScalarAdapters, value.getValue());
    }
}
