package l10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchFormLocationsFieldFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSSearchFormLocationsFieldFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll10/l0;", "Lma/a;", "Ll10/j0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ll10/j0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ll10/j0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.l0 */
/* loaded from: classes15.dex */
public final class C42676l0 implements InterfaceC46460a<EGDSSearchFormLocationsFieldFragment> {

    /* renamed from: a */
    @NotNull
    public static final C42676l0 f170131a = new C42676l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", "origin", "destination", "horizontalSwapper", "verticalSwapper", "validations");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSSearchFormLocationsFieldFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        EGDSSearchFormLocationsFieldFragment.Origin origin = null;
        EGDSSearchFormLocationsFieldFragment.Destination destination = null;
        EGDSSearchFormLocationsFieldFragment.HorizontalSwapper horizontalSwapper = null;
        EGDSSearchFormLocationsFieldFragment.VerticalSwapper verticalSwapper = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                origin = (EGDSSearchFormLocationsFieldFragment.Origin) C46463b.m146339c(C42684n0.f170147a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                destination = (EGDSSearchFormLocationsFieldFragment.Destination) C46463b.m146339c(C42672k0.f170122a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                horizontalSwapper = (EGDSSearchFormLocationsFieldFragment.HorizontalSwapper) C46463b.m146338b(C46463b.m146339c(C42680m0.f170139a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                verticalSwapper = (EGDSSearchFormLocationsFieldFragment.VerticalSwapper) C46463b.m146338b(C46463b.m146339c(C42692p0.f170174a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42688o0.f170166a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "egdsElementId");
            throw new KotlinNothingValueException();
        }
        if (origin == null) {
            C46471f.m146418a(reader, "origin");
            throw new KotlinNothingValueException();
        }
        if (destination != null) {
            return new EGDSSearchFormLocationsFieldFragment(strFromJson, origin, destination, horizontalSwapper, verticalSwapper, list);
        }
        C46471f.m146418a(reader, "destination");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSSearchFormLocationsFieldFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("egdsElementId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("origin");
        C46463b.m146339c(C42684n0.f170147a, true).toJson(writer, customScalarAdapters, value.getOrigin());
        writer.mo193593r0("destination");
        C46463b.m146339c(C42672k0.f170122a, true).toJson(writer, customScalarAdapters, value.getDestination());
        writer.mo193593r0("horizontalSwapper");
        C46463b.m146338b(C46463b.m146339c(C42680m0.f170139a, true)).toJson(writer, customScalarAdapters, value.getHorizontalSwapper());
        writer.mo193593r0("verticalSwapper");
        C46463b.m146338b(C46463b.m146339c(C42692p0.f170174a, true)).toJson(writer, customScalarAdapters, value.getVerticalSwapper());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42688o0.f170166a, true))).toJson(writer, customScalarAdapters, value.m134436g());
    }
}
