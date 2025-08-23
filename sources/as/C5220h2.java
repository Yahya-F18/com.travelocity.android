package as;

import as.FlightsSeatAncillaryJourneyFooterFragment;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatAncillaryJourneyFooterFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/h2;", "Lma/a;", "Las/b2$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/b2$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/b2$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.h2 */
/* loaded from: classes14.dex */
public final class C5220h2 implements InterfaceC46460a<FlightsSeatAncillaryJourneyFooterFragment.SelectedSeatsSummary> {

    /* renamed from: a */
    @NotNull
    public static final C5220h2 f28408a = new C5220h2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityMessage", PillElement.JSON_PROPERTY_LABEL, GrowthMobileProviderImpl.MESSAGE, "totalPrice", "__typename");

    /* renamed from: c */
    public static final int f28410c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatAncillaryJourneyFooterFragment.SelectedSeatsSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FlightsSeatAncillaryJourneyFooterFragment.Label label = null;
        FlightsSeatAncillaryJourneyFooterFragment.Message message = null;
        FlightsSeatAncillaryJourneyFooterFragment.TotalPrice totalPrice = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                label = (FlightsSeatAncillaryJourneyFooterFragment.Label) C46463b.m146339c(C5204f2.f28322a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                message = (FlightsSeatAncillaryJourneyFooterFragment.Message) C46463b.m146339c(C5212g2.f28347a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                totalPrice = (FlightsSeatAncillaryJourneyFooterFragment.TotalPrice) C46463b.m146339c(C5228i2.f28436a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "accessibilityMessage");
            throw new KotlinNothingValueException();
        }
        if (label == null) {
            C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
            throw new KotlinNothingValueException();
        }
        if (message == null) {
            C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
            throw new KotlinNothingValueException();
        }
        if (totalPrice == null) {
            C46471f.m146418a(reader, "totalPrice");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new FlightsSeatAncillaryJourneyFooterFragment.SelectedSeatsSummary(strFromJson, label, message, totalPrice, strFromJson2);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatAncillaryJourneyFooterFragment.SelectedSeatsSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityMessage");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.m146339c(C5204f2.f28322a, true).toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.m146339c(C5212g2.f28347a, true).toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("totalPrice");
        C46463b.m146339c(C5228i2.f28436a, true).toJson(writer, customScalarAdapters, value.getTotalPrice());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
