package mp;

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
import ma.InterfaceC46460a;
import mp.FlightsBaggageDetailsInformationSuccessFragment;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBaggageDetailsInformationSuccessFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/e3;", "Lma/a;", "Lmp/b3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/b3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/b3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.e3 */
/* loaded from: classes14.dex */
public final class C52719e3 implements InterfaceC46460a<FlightsBaggageDetailsInformationSuccessFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52719e3 f211135a = new C52719e3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("offerIdentifier", "content", "bagSelectionToastMessages");

    /* renamed from: c */
    public static final int f211137c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBaggageDetailsInformationSuccessFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FlightsBaggageDetailsInformationSuccessFragment.Content content = null;
        FlightsBaggageDetailsInformationSuccessFragment.BagSelectionToastMessages bagSelectionToastMessages = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                content = (FlightsBaggageDetailsInformationSuccessFragment.Content) C46463b.m146339c(C52711d3.f211107a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                bagSelectionToastMessages = (FlightsBaggageDetailsInformationSuccessFragment.BagSelectionToastMessages) C46463b.m146339c(C52703c3.f211069a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "offerIdentifier");
            throw new KotlinNothingValueException();
        }
        if (content == null) {
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }
        if (bagSelectionToastMessages != null) {
            return new FlightsBaggageDetailsInformationSuccessFragment(strFromJson, content, bagSelectionToastMessages);
        }
        C46471f.m146418a(reader, "bagSelectionToastMessages");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBaggageDetailsInformationSuccessFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("offerIdentifier");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getOfferIdentifier());
        writer.mo193593r0("content");
        C46463b.m146339c(C52711d3.f211107a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("bagSelectionToastMessages");
        C46463b.m146339c(C52703c3.f211069a, true).toJson(writer, customScalarAdapters, value.getBagSelectionToastMessages());
    }
}
