package p785yq;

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
import p749xq.PackagesStaticCrossSellQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackagesStaticCrossSellQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lyq/o;", "Lma/a;", "Lxq/b$k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxq/b$k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxq/b$k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yq.o */
/* loaded from: classes14.dex */
public final class C85902o implements InterfaceC46460a<PackagesStaticCrossSellQuery.SearchResultListing> {

    /* renamed from: a */
    @NotNull
    public static final C85902o f354238a = new C85902o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("crossSell", "impressionAnalytics");

    /* renamed from: c */
    public static final int f354240c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackagesStaticCrossSellQuery.SearchResultListing fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PackagesStaticCrossSellQuery.CrossSell1 crossSell1 = null;
        PackagesStaticCrossSellQuery.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                crossSell1 = (PackagesStaticCrossSellQuery.CrossSell1) C46463b.m146340d(C85895h.f354217a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                impressionAnalytics = (PackagesStaticCrossSellQuery.ImpressionAnalytics) C46463b.m146339c(C85900m.f354232a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (crossSell1 == null) {
            C46471f.m146418a(reader, "crossSell");
            throw new KotlinNothingValueException();
        }
        if (impressionAnalytics != null) {
            return new PackagesStaticCrossSellQuery.SearchResultListing(crossSell1, impressionAnalytics);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackagesStaticCrossSellQuery.SearchResultListing value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("crossSell");
        C46463b.m146340d(C85895h.f354217a, false, 1, null).toJson(writer, customScalarAdapters, value.getCrossSell());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C85900m.f354232a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
