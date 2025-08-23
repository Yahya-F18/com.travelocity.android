package ki;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import ki.EGDSNumberInputField;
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

/* compiled from: EGDSNumberInputFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lki/b;", "Lma/a;", "Lki/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lki/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lki/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ki.b */
/* loaded from: classes13.dex */
public final class C40493b implements InterfaceC46460a<EGDSNumberInputField> {

    /* renamed from: a */
    @NotNull
    public static final C40493b f157546a = new C40493b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "max", "min", "placeholder", "step", "readOnly", "required", "leftIcon", "rightIcon", "validations", "value", "__typename");

    /* renamed from: c */
    public static final int f157548c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSNumberInputField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        Double dFromJson = null;
        Double dFromJson2 = null;
        String strFromJson5 = null;
        Double dFromJson3 = null;
        Boolean boolFromJson2 = null;
        EGDSNumberInputField.LeftIcon leftIcon = null;
        EGDSNumberInputField.RightIcon rightIcon = null;
        List list = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    dFromJson2 = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    dFromJson3 = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    leftIcon = (EGDSNumberInputField.LeftIcon) C46463b.m146338b(C46463b.m146339c(C40494c.f157549a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    rightIcon = (EGDSNumberInputField.RightIcon) C46463b.m146338b(C46463b.m146339c(C40495d.f157552a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C40496e.f157555a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    strFromJson7 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "readOnly");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (strFromJson7 != null) {
                        return new EGDSNumberInputField(strFromJson, strFromJson2, strFromJson3, strFromJson4, dFromJson, dFromJson2, strFromJson5, dFromJson3, zBooleanValue, boolFromJson2, leftIcon, rightIcon, list, strFromJson6, strFromJson7);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSNumberInputField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("egdsElementId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("errorMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("instructions");
        c46496r0.toJson(writer, customScalarAdapters, value.getInstructions());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("max");
        C46496r0<Double> c46496r02 = C46463b.f186416j;
        c46496r02.toJson(writer, customScalarAdapters, value.getMax());
        writer.mo193593r0("min");
        c46496r02.toJson(writer, customScalarAdapters, value.getMin());
        writer.mo193593r0("placeholder");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
        writer.mo193593r0("step");
        c46496r02.toJson(writer, customScalarAdapters, value.getStep());
        writer.mo193593r0("readOnly");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getReadOnly()));
        writer.mo193593r0("required");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
        writer.mo193593r0("leftIcon");
        C46463b.m146338b(C46463b.m146339c(C40494c.f157549a, true)).toJson(writer, customScalarAdapters, value.getLeftIcon());
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C40495d.f157552a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C40496e.f157555a, true))).toJson(writer, customScalarAdapters, value.m121567m());
        writer.mo193593r0("value");
        c46496r0.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
