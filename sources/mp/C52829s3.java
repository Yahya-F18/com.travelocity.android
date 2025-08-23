package mp;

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
import ma.InterfaceC46460a;
import mp.FlightsBaggageRadioButtonFragment;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBaggageRadioButtonFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/s3;", "Lma/a;", "Lmp/q3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/q3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/q3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.s3 */
/* loaded from: classes14.dex */
public final class C52829s3 implements InterfaceC46460a<FlightsBaggageRadioButtonFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52829s3 f211610a = new C52829s3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(PillElement.JSON_PROPERTY_LABEL, "subLabel", "radioButton", "weightLabel", "weightSubLabel", "egcsOnClickAnalytics");

    /* renamed from: c */
    public static final int f211612c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBaggageRadioButtonFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsBaggageRadioButtonFragment.Label label = null;
        FlightsBaggageRadioButtonFragment.SubLabel subLabel = null;
        FlightsBaggageRadioButtonFragment.RadioButton radioButton = null;
        FlightsBaggageRadioButtonFragment.WeightLabel weightLabel = null;
        FlightsBaggageRadioButtonFragment.WeightSubLabel weightSubLabel = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                label = (FlightsBaggageRadioButtonFragment.Label) C46463b.m146339c(C52836t3.f211638a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                subLabel = (FlightsBaggageRadioButtonFragment.SubLabel) C46463b.m146339c(C52850v3.f211682a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                radioButton = (FlightsBaggageRadioButtonFragment.RadioButton) C46463b.m146339c(C52843u3.f211661a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                weightLabel = (FlightsBaggageRadioButtonFragment.WeightLabel) C46463b.m146339c(C52857w3.f211718a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                weightSubLabel = (FlightsBaggageRadioButtonFragment.WeightSubLabel) C46463b.m146338b(C46463b.m146339c(C52864x3.f211758a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C52822r3.f211589a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (label == null) {
            C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
            throw new KotlinNothingValueException();
        }
        if (subLabel == null) {
            C46471f.m146418a(reader, "subLabel");
            throw new KotlinNothingValueException();
        }
        if (radioButton == null) {
            C46471f.m146418a(reader, "radioButton");
            throw new KotlinNothingValueException();
        }
        if (weightLabel == null) {
            C46471f.m146418a(reader, "weightLabel");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new FlightsBaggageRadioButtonFragment(label, subLabel, radioButton, weightLabel, weightSubLabel, listFromJson);
        }
        C46471f.m146418a(reader, "egcsOnClickAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBaggageRadioButtonFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.m146339c(C52836t3.f211638a, true).toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("subLabel");
        C46463b.m146339c(C52850v3.f211682a, true).toJson(writer, customScalarAdapters, value.getSubLabel());
        writer.mo193593r0("radioButton");
        C46463b.m146339c(C52843u3.f211661a, true).toJson(writer, customScalarAdapters, value.getRadioButton());
        writer.mo193593r0("weightLabel");
        C46463b.m146339c(C52857w3.f211718a, true).toJson(writer, customScalarAdapters, value.getWeightLabel());
        writer.mo193593r0("weightSubLabel");
        C46463b.m146338b(C46463b.m146339c(C52864x3.f211758a, true)).toJson(writer, customScalarAdapters, value.getWeightSubLabel());
        writer.mo193593r0("egcsOnClickAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52822r3.f211589a, true)).toJson(writer, customScalarAdapters, value.m166057a());
    }
}
