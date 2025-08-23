package p415lq;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsFareChoiceInformation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsFareChoiceInformationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/t6;", "Lma/a;", "Llq/c6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/c6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/c6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.t6 */
/* loaded from: classes14.dex */
public final class C44929t6 implements InterfaceC46460a<FlightsFareChoiceInformation> {

    /* renamed from: a */
    @NotNull
    public static final C44929t6 f180525a = new C44929t6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", GrowthMobileProviderImpl.MESSAGE, "tripTypePerTraveler", "displayAnalytics", "fares", "dialogs", "priceMatchPromiseDialogs");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsFareChoiceInformation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsFareChoiceInformation.Heading heading = null;
        String strFromJson = null;
        String strFromJson2 = null;
        FlightsFareChoiceInformation.DisplayAnalytics displayAnalytics = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    heading = (FlightsFareChoiceInformation.Heading) C46463b.m146340d(C45024y6.f180871a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    displayAnalytics = (FlightsFareChoiceInformation.DisplayAnalytics) C46463b.m146339c(C44834o6.f180116a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44872q6.f180293a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44775l6.f179879a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44657f7.f179437a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "tripTypePerTraveler");
                        throw new KotlinNothingValueException();
                    }
                    if (displayAnalytics != null) {
                        return new FlightsFareChoiceInformation(heading, strFromJson, strFromJson2, displayAnalytics, list, list2, list3);
                    }
                    C46471f.m146418a(reader, "displayAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsFareChoiceInformation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146340d(C45024y6.f180871a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("tripTypePerTraveler");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTripTypePerTraveler());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146339c(C44834o6.f180116a, true).toJson(writer, customScalarAdapters, value.getDisplayAnalytics());
        writer.mo193593r0("fares");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44872q6.f180293a, true))).toJson(writer, customScalarAdapters, value.m140393c());
        writer.mo193593r0("dialogs");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44775l6.f179879a, true))).toJson(writer, customScalarAdapters, value.m140391a());
        writer.mo193593r0("priceMatchPromiseDialogs");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44657f7.f179437a, true))).toJson(writer, customScalarAdapters, value.m140396f());
    }
}
