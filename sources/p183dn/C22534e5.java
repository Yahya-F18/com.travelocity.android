package p183dn;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsBasicStepInputFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/e5;", "Lma/a;", "Ldn/d5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/d5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/d5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.e5 */
/* loaded from: classes14.dex */
public final class C22534e5 implements InterfaceC46460a<EgdsBasicStepInputFragment> {

    /* renamed from: a */
    @NotNull
    public static final C22534e5 f77869a = new C22534e5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("decreaseText", "egdsElementId", "increaseText", Element.JSON_PROPERTY_KEY, PillElement.JSON_PROPERTY_LABEL, "max", "min", "step", "subLabel", "value");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsBasicStepInputFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        Integer numFromJson3 = null;
        Integer numFromJson4 = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    num = numFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    num = numFromJson2;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    num = numFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    num = numFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    num = numFromJson2;
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    num = numFromJson2;
                    numFromJson3 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    num = numFromJson2;
                    numFromJson4 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    num = numFromJson2;
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    Integer num2 = numFromJson2;
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "step");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = numFromJson.intValue();
                    if (num2 != null) {
                        return new EgdsBasicStepInputFragment(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, numFromJson3, numFromJson4, iIntValue, strFromJson6, num2.intValue());
                    }
                    C46471f.m146418a(reader, "value");
                    throw new KotlinNothingValueException();
            }
            numFromJson2 = num;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsBasicStepInputFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("decreaseText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDecreaseText());
        writer.mo193593r0("egdsElementId");
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("increaseText");
        c46496r0.toJson(writer, customScalarAdapters, value.getIncreaseText());
        writer.mo193593r0(Element.JSON_PROPERTY_KEY);
        c46496r0.toJson(writer, customScalarAdapters, value.getKey());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("max");
        C46496r0<Integer> c46496r02 = C46463b.f186417k;
        c46496r02.toJson(writer, customScalarAdapters, value.getMax());
        writer.mo193593r0("min");
        c46496r02.toJson(writer, customScalarAdapters, value.getMin());
        writer.mo193593r0("step");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getStep()));
        writer.mo193593r0("subLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubLabel());
        writer.mo193593r0("value");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getValue()));
    }
}
