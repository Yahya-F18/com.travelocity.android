package p183dn;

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
import org.jetbrains.annotations.NotNull;
import p183dn.EstimatorPackagesButtonFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EstimatorPackagesButtonFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/u5;", "Lma/a;", "Ldn/s5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/s5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/s5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.u5 */
/* loaded from: classes14.dex */
public final class C22710u5 implements InterfaceC46460a<EstimatorPackagesButtonFragment> {

    /* renamed from: a */
    @NotNull
    public static final C22710u5 f78583a = new C22710u5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("originAirport", "destinationAirport", "destinationRegionId", "numberOfRooms", "numberOfTravelers", "startDate", "endDate", "packagesButton");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EstimatorPackagesButtonFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        EstimatorPackagesButtonFragment.StartDate startDate = null;
        EstimatorPackagesButtonFragment.EndDate endDate = null;
        EstimatorPackagesButtonFragment.PackagesButton packagesButton = null;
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
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    startDate = (EstimatorPackagesButtonFragment.StartDate) C46463b.m146338b(C46463b.m146339c(C22731w5.f78662a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    endDate = (EstimatorPackagesButtonFragment.EndDate) C46463b.m146338b(C46463b.m146339c(C22699t5.f78511a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    packagesButton = (EstimatorPackagesButtonFragment.PackagesButton) C46463b.m146339c(C22721v5.f78616a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (packagesButton != null) {
                        return new EstimatorPackagesButtonFragment(strFromJson, strFromJson2, strFromJson3, numFromJson, numFromJson2, startDate, endDate, packagesButton);
                    }
                    C46471f.m146418a(reader, "packagesButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EstimatorPackagesButtonFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("originAirport");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getOriginAirport());
        writer.mo193593r0("destinationAirport");
        c46496r0.toJson(writer, customScalarAdapters, value.getDestinationAirport());
        writer.mo193593r0("destinationRegionId");
        c46496r0.toJson(writer, customScalarAdapters, value.getDestinationRegionId());
        writer.mo193593r0("numberOfRooms");
        C46496r0<Integer> c46496r02 = C46463b.f186417k;
        c46496r02.toJson(writer, customScalarAdapters, value.getNumberOfRooms());
        writer.mo193593r0("numberOfTravelers");
        c46496r02.toJson(writer, customScalarAdapters, value.getNumberOfTravelers());
        writer.mo193593r0("startDate");
        C46463b.m146338b(C46463b.m146339c(C22731w5.f78662a, true)).toJson(writer, customScalarAdapters, value.getStartDate());
        writer.mo193593r0("endDate");
        C46463b.m146338b(C46463b.m146339c(C22699t5.f78511a, true)).toJson(writer, customScalarAdapters, value.getEndDate());
        writer.mo193593r0("packagesButton");
        C46463b.m146339c(C22721v5.f78616a, true).toJson(writer, customScalarAdapters, value.getPackagesButton());
    }
}
