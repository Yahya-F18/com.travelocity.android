package p291hh;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gh.DealListingResultQuery;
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

/* compiled from: DealListingResultQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhh/d;", "Lma/a;", "Lgh/a$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgh/a$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgh/a$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hh.d */
/* loaded from: classes13.dex */
public final class C32091d implements InterfaceC46460a<DealListingResultQuery.DealsGroup> {

    /* renamed from: a */
    @NotNull
    public static final C32091d f120686a = new C32091d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dealResultsWithRefinements", "staticInfo");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DealListingResultQuery.DealsGroup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DealListingResultQuery.DealResultsWithRefinements dealResultsWithRefinements = null;
        DealListingResultQuery.StaticInfo staticInfo = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dealResultsWithRefinements = (DealListingResultQuery.DealResultsWithRefinements) C46463b.m146340d(C32090c.f120684a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                staticInfo = (DealListingResultQuery.StaticInfo) C46463b.m146339c(C32098k.f120700a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (dealResultsWithRefinements == null) {
            C46471f.m146418a(reader, "dealResultsWithRefinements");
            throw new KotlinNothingValueException();
        }
        if (staticInfo != null) {
            return new DealListingResultQuery.DealsGroup(dealResultsWithRefinements, staticInfo);
        }
        C46471f.m146418a(reader, "staticInfo");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DealListingResultQuery.DealsGroup value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dealResultsWithRefinements");
        C46463b.m146340d(C32090c.f120684a, false, 1, null).toJson(writer, customScalarAdapters, value.getDealResultsWithRefinements());
        writer.mo193593r0("staticInfo");
        C46463b.m146339c(C32098k.f120700a, true).toJson(writer, customScalarAdapters, value.getStaticInfo());
    }
}
