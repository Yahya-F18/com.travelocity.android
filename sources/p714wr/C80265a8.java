package p714wr;

import com.expedia.bookings.utils.Constants;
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
import md0.a41;
import nd0.C54656sd;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsFaresInformation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsFaresInformationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/a8;", "Lma/a;", "Lwr/w7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/w7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/w7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.a8 */
/* loaded from: classes14.dex */
public final class C80265a8 implements InterfaceC46460a<FlightsFaresInformation> {

    /* renamed from: a */
    @NotNull
    public static final C80265a8 f331861a = new C80265a8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("currentDisplayAnalytics", "fares", "heading", "scrollAnalytics", "subheading", "totalFareCount", "faresScrollDirection", "faresScrollAnalytics", "revealFaresToggle", Constants.HOTEL_FILTER_ACCESSIBILITY);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsFaresInformation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        String strFromJson = null;
        List listFromJson3 = null;
        String strFromJson2 = null;
        a41 a41Var = null;
        FlightsFaresInformation.FaresScrollAnalytics faresScrollAnalytics = null;
        FlightsFaresInformation.RevealFaresToggle revealFaresToggle = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C80746x7.f333728a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C80767y7.f333787a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C80307c8.f332034a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    a41Var = (a41) C46463b.m146338b(C54656sd.f217056a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    faresScrollAnalytics = (FlightsFaresInformation.FaresScrollAnalytics) C46463b.m146338b(C46463b.m146339c(C80788z7.f333868a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    revealFaresToggle = (FlightsFaresInformation.RevealFaresToggle) C46463b.m146338b(C46463b.m146339c(C80286b8.f331953a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "currentDisplayAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "fares");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 == null) {
                        C46471f.m146418a(reader, "scrollAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson != null) {
                        return new FlightsFaresInformation(listFromJson, listFromJson2, strFromJson, listFromJson3, strFromJson2, numFromJson.intValue(), a41Var, faresScrollAnalytics, revealFaresToggle, strFromJson3);
                    }
                    C46471f.m146418a(reader, "totalFareCount");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsFaresInformation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("currentDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C80746x7.f333728a, true)).toJson(writer, customScalarAdapters, value.m255401b());
        writer.mo193593r0("fares");
        C46463b.m146337a(C46463b.m146339c(C80767y7.f333787a, true)).toJson(writer, customScalarAdapters, value.m255402c());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("scrollAnalytics");
        C46463b.m146337a(C46463b.m146339c(C80307c8.f332034a, true)).toJson(writer, customScalarAdapters, value.m255407h());
        writer.mo193593r0("subheading");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubheading());
        writer.mo193593r0("totalFareCount");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getTotalFareCount()));
        writer.mo193593r0("faresScrollDirection");
        C46463b.m146338b(C54656sd.f217056a).toJson(writer, customScalarAdapters, value.getFaresScrollDirection());
        writer.mo193593r0("faresScrollAnalytics");
        C46463b.m146338b(C46463b.m146339c(C80788z7.f333868a, true)).toJson(writer, customScalarAdapters, value.getFaresScrollAnalytics());
        writer.mo193593r0("revealFaresToggle");
        C46463b.m146338b(C46463b.m146339c(C80286b8.f331953a, true)).toJson(writer, customScalarAdapters, value.getRevealFaresToggle());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
    }
}
