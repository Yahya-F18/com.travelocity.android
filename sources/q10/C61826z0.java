package q10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import q10.EGDSTravelerStepInputFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSTravelerStepInputFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lq10/z0;", "Lma/a;", "Lq10/w0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lq10/w0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lq10/w0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.z0 */
/* loaded from: classes15.dex */
public final class C61826z0 implements InterfaceC46460a<EGDSTravelerStepInputFragment> {

    /* renamed from: a */
    @NotNull
    public static final C61826z0 f245852a = new C61826z0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("decreaseAnalytics", "decreaseText", "decreaseTextTemplate", "egdsElementId", "increaseAnalytics", "increaseText", "increaseTextTemplate", Element.JSON_PROPERTY_KEY, PillElement.JSON_PROPERTY_LABEL, "max", "min", "step", "subLabel", "value");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0026. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSTravelerStepInputFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        EGDSTravelerStepInputFragment.DecreaseAnalytics decreaseAnalytics = null;
        String strFromJson = null;
        EGDSTravelerStepInputFragment.DecreaseTextTemplate decreaseTextTemplate = null;
        String strFromJson2 = null;
        EGDSTravelerStepInputFragment.IncreaseAnalytics increaseAnalytics = null;
        String strFromJson3 = null;
        EGDSTravelerStepInputFragment.IncreaseTextTemplate increaseTextTemplate = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        Integer numFromJson3 = null;
        Integer numFromJson4 = null;
        String strFromJson6 = null;
        while (true) {
            Integer num2 = numFromJson;
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    num = numFromJson2;
                    decreaseAnalytics = (EGDSTravelerStepInputFragment.DecreaseAnalytics) C46463b.m146339c(C61822x0.f245837a, true).fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                    numFromJson2 = num;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                case 2:
                    num = numFromJson2;
                    decreaseTextTemplate = (EGDSTravelerStepInputFragment.DecreaseTextTemplate) C46463b.m146338b(C46463b.m146339c(C61824y0.f245841a, true)).fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                    numFromJson2 = num;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                case 4:
                    num = numFromJson2;
                    increaseAnalytics = (EGDSTravelerStepInputFragment.IncreaseAnalytics) C46463b.m146339c(C61755a1.f245571a, true).fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                    numFromJson2 = num;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                case 6:
                    num = numFromJson2;
                    increaseTextTemplate = (EGDSTravelerStepInputFragment.IncreaseTextTemplate) C46463b.m146338b(C46463b.m146339c(C61758b1.f245577a, true)).fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                    numFromJson2 = num;
                case 7:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                case 8:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                case 9:
                    numFromJson3 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                case 10:
                    numFromJson4 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                case 11:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                case 12:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                case 13:
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
            }
            Integer num3 = numFromJson2;
            if (decreaseAnalytics == null) {
                C46471f.m146418a(reader, "decreaseAnalytics");
                throw new KotlinNothingValueException();
            }
            if (increaseAnalytics == null) {
                C46471f.m146418a(reader, "increaseAnalytics");
                throw new KotlinNothingValueException();
            }
            if (strFromJson5 == null) {
                C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                throw new KotlinNothingValueException();
            }
            if (num2 == null) {
                C46471f.m146418a(reader, "step");
                throw new KotlinNothingValueException();
            }
            int iIntValue = num2.intValue();
            if (num3 != null) {
                return new EGDSTravelerStepInputFragment(decreaseAnalytics, strFromJson, decreaseTextTemplate, strFromJson2, increaseAnalytics, strFromJson3, increaseTextTemplate, strFromJson4, strFromJson5, numFromJson3, numFromJson4, iIntValue, strFromJson6, num3.intValue());
            }
            C46471f.m146418a(reader, "value");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSTravelerStepInputFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("decreaseAnalytics");
        C46463b.m146339c(C61822x0.f245837a, true).toJson(writer, customScalarAdapters, value.getDecreaseAnalytics());
        writer.mo193593r0("decreaseText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDecreaseText());
        writer.mo193593r0("decreaseTextTemplate");
        C46463b.m146338b(C46463b.m146339c(C61824y0.f245841a, true)).toJson(writer, customScalarAdapters, value.getDecreaseTextTemplate());
        writer.mo193593r0("egdsElementId");
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("increaseAnalytics");
        C46463b.m146339c(C61755a1.f245571a, true).toJson(writer, customScalarAdapters, value.getIncreaseAnalytics());
        writer.mo193593r0("increaseText");
        c46496r0.toJson(writer, customScalarAdapters, value.getIncreaseText());
        writer.mo193593r0("increaseTextTemplate");
        C46463b.m146338b(C46463b.m146339c(C61758b1.f245577a, true)).toJson(writer, customScalarAdapters, value.getIncreaseTextTemplate());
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
