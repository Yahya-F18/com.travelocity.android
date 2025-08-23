package er;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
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
import md0.bz0;
import nd0.C54359kc;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightSelectableBaggageAncillaryOptionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ler/e;", "Lma/a;", "Ler/d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ler/d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ler/d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: er.e */
/* loaded from: classes14.dex */
public final class C25489e implements InterfaceC46460a<FlightSelectableBaggageAncillaryOptionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C25489e f91930a = new C25489e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "disabled", PillElement.JSON_PROPERTY_LABEL, "labelSuffix", "optionType", "selectableAncillaryToken", "selected", "value", TextElement.JSON_PROPERTY_WEIGHT);

    /* renamed from: c */
    public static final int f91932c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightSelectableBaggageAncillaryOptionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        bz0 bz0VarFromJson = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 2:
                    bool = boolFromJson2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson2;
                    bz0VarFromJson = C54359kc.f216756a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson2;
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    bool = boolFromJson2;
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson2;
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "disabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (bz0VarFromJson == null) {
                        C46471f.m146418a(reader, "optionType");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "selectableAncillaryToken");
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "selected");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = bool2.booleanValue();
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "value");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 != null) {
                        return new FlightSelectableBaggageAncillaryOptionFragment(strFromJson, zBooleanValue, strFromJson2, strFromJson3, bz0VarFromJson, strFromJson4, zBooleanValue2, strFromJson5, strFromJson6);
                    }
                    C46471f.m146418a(reader, TextElement.JSON_PROPERTY_WEIGHT);
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightSelectableBaggageAncillaryOptionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("disabled");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        InterfaceC46460a<String> interfaceC46460a2 = C46463b.f186407a;
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("labelSuffix");
        c46496r0.toJson(writer, customScalarAdapters, value.getLabelSuffix());
        writer.mo193593r0("optionType");
        C54359kc.f216756a.toJson(writer, customScalarAdapters, value.getOptionType());
        writer.mo193593r0("selectableAncillaryToken");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getSelectableAncillaryToken());
        writer.mo193593r0("selected");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSelected()));
        writer.mo193593r0("value");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0(TextElement.JSON_PROPERTY_WEIGHT);
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getWeight());
    }
}
