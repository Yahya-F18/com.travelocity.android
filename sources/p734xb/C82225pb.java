package p734xb;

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
import md0.t11;
import nd0.C54031bd;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageDetailsPrimersQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackageDetailsPrimersQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/pb;", "Lma/a;", "Lwb/r0$z;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/r0$z;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/r0$z;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.pb */
/* loaded from: classes12.dex */
public final class C82225pb implements InterfaceC46460a<PackageDetailsPrimersQuery.JourneyCriterium> {

    /* renamed from: a */
    @NotNull
    public static final C82225pb f339636a = new C82225pb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("origin", "destination", "departureDate", "flightsCabinClass");

    /* renamed from: c */
    public static final int f339638c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackageDetailsPrimersQuery.JourneyCriterium fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        PackageDetailsPrimersQuery.DepartureDate departureDate = null;
        t11 t11VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                departureDate = (PackageDetailsPrimersQuery.DepartureDate) C46463b.m146339c(C81986db.f338981a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                t11VarFromJson = C54031bd.f216419a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "origin");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "destination");
            throw new KotlinNothingValueException();
        }
        if (departureDate == null) {
            C46471f.m146418a(reader, "departureDate");
            throw new KotlinNothingValueException();
        }
        if (t11VarFromJson != null) {
            return new PackageDetailsPrimersQuery.JourneyCriterium(strFromJson, strFromJson2, departureDate, t11VarFromJson);
        }
        C46471f.m146418a(reader, "flightsCabinClass");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackageDetailsPrimersQuery.JourneyCriterium value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("origin");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOrigin());
        writer.mo193593r0("destination");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDestination());
        writer.mo193593r0("departureDate");
        C46463b.m146339c(C81986db.f338981a, true).toJson(writer, customScalarAdapters, value.getDepartureDate());
        writer.mo193593r0("flightsCabinClass");
        C54031bd.f216419a.toJson(writer, customScalarAdapters, value.getFlightsCabinClass());
    }
}
