package mp;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.EnumC46789an;
import md0.v11;
import mp.FlightSelectableBaggageCardFragment;
import nd0.C54067cd;
import nd0.C54312j2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightSelectableBaggageCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/o0;", "Lma/a;", "Lmp/k0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/k0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/k0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.o0 */
/* loaded from: classes14.dex */
public final class C52796o0 implements InterfaceC46460a<FlightSelectableBaggageCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52796o0 f211473a = new C52796o0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("enabled", IconElement.JSON_PROPERTY_ICON, PillElement.JSON_PROPERTY_LABEL, "subLabel", "ancillaryApplicability", "selectableBaggageAncillary", "bagSelectionExpando", "weightSelectionRadioGroup", "baggageType", "theme", "egcsDisplayAnalytics");

    /* renamed from: c */
    public static final int f211475c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightSelectableBaggageCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        FlightSelectableBaggageCardFragment.Icon icon = null;
        FlightSelectableBaggageCardFragment.Label label = null;
        FlightSelectableBaggageCardFragment.SubLabel subLabel = null;
        FlightSelectableBaggageCardFragment.AncillaryApplicability ancillaryApplicability = null;
        FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableBaggageAncillary = null;
        FlightSelectableBaggageCardFragment.BagSelectionExpando bagSelectionExpando = null;
        FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup weightSelectionRadioGroup = null;
        EnumC46789an enumC46789anFromJson = null;
        v11 v11Var = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    icon = (FlightSelectableBaggageCardFragment.Icon) C46463b.m146338b(C46463b.m146339c(C52804p0.f211497a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    label = (FlightSelectableBaggageCardFragment.Label) C46463b.m146338b(C46463b.m146339c(C52812q0.f211521a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    subLabel = (FlightSelectableBaggageCardFragment.SubLabel) C46463b.m146338b(C46463b.m146339c(C52826s0.f211601a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    ancillaryApplicability = (FlightSelectableBaggageCardFragment.AncillaryApplicability) C46463b.m146338b(C46463b.m146339c(C52772l0.f211366a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    selectableBaggageAncillary = (FlightSelectableBaggageCardFragment.SelectableBaggageAncillary) C46463b.m146338b(C46463b.m146339c(C52819r0.f211571a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bagSelectionExpando = (FlightSelectableBaggageCardFragment.BagSelectionExpando) C46463b.m146338b(C46463b.m146339c(C52780m0.f211390a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    weightSelectionRadioGroup = (FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup) C46463b.m146338b(C46463b.m146339c(C52833t0.f211623a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    enumC46789anFromJson = C54312j2.f216708a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    v11Var = (v11) C46463b.m146338b(C54067cd.f216456a).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C52788n0.f211437a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "enabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (enumC46789anFromJson == null) {
                        C46471f.m146418a(reader, "baggageType");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new FlightSelectableBaggageCardFragment(zBooleanValue, icon, label, subLabel, ancillaryApplicability, selectableBaggageAncillary, bagSelectionExpando, weightSelectionRadioGroup, enumC46789anFromJson, v11Var, listFromJson);
                    }
                    C46471f.m146418a(reader, "egcsDisplayAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightSelectableBaggageCardFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("enabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEnabled()));
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C52804p0.f211497a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.m146338b(C46463b.m146339c(C52812q0.f211521a, true)).toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("subLabel");
        C46463b.m146338b(C46463b.m146339c(C52826s0.f211601a, true)).toJson(writer, customScalarAdapters, value.getSubLabel());
        writer.mo193593r0("ancillaryApplicability");
        C46463b.m146338b(C46463b.m146339c(C52772l0.f211366a, true)).toJson(writer, customScalarAdapters, value.getAncillaryApplicability());
        writer.mo193593r0("selectableBaggageAncillary");
        C46463b.m146338b(C46463b.m146339c(C52819r0.f211571a, true)).toJson(writer, customScalarAdapters, value.getSelectableBaggageAncillary());
        writer.mo193593r0("bagSelectionExpando");
        C46463b.m146338b(C46463b.m146339c(C52780m0.f211390a, true)).toJson(writer, customScalarAdapters, value.getBagSelectionExpando());
        writer.mo193593r0("weightSelectionRadioGroup");
        C46463b.m146338b(C46463b.m146339c(C52833t0.f211623a, true)).toJson(writer, customScalarAdapters, value.getWeightSelectionRadioGroup());
        writer.mo193593r0("baggageType");
        C54312j2.f216708a.toJson(writer, customScalarAdapters, value.getBaggageType());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54067cd.f216456a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52788n0.f211437a, true)).toJson(writer, customScalarAdapters, value.m165893d());
    }
}
