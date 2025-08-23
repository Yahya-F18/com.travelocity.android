package p241fg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.PackageDetailsQuery;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackageDetailsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfg/e3;", "Lma/a;", "Leg/d$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Leg/d$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Leg/d$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.e3 */
/* loaded from: classes13.dex */
public final class C27121e3 implements InterfaceC46460a<PackageDetailsQuery.PackageDetails> {

    /* renamed from: a */
    @NotNull
    public static final C27121e3 f99427a = new C27121e3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("oneKeyBanner", "priceDetails", "propertyContent");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackageDetailsQuery.PackageDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PackageDetailsQuery.OneKeyBanner oneKeyBanner = null;
        PackageDetailsQuery.PriceDetails priceDetails = null;
        PackageDetailsQuery.PropertyContent propertyContent = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                oneKeyBanner = (PackageDetailsQuery.OneKeyBanner) C46463b.m146338b(C46463b.m146339c(C27116d3.f99417a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                priceDetails = (PackageDetailsQuery.PriceDetails) C46463b.m146338b(C46463b.m146339c(C27126f3.f99437a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    return new PackageDetailsQuery.PackageDetails(oneKeyBanner, priceDetails, propertyContent);
                }
                propertyContent = (PackageDetailsQuery.PropertyContent) C46463b.m146338b(C46463b.m146339c(C27136h3.f99457a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackageDetailsQuery.PackageDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("oneKeyBanner");
        C46463b.m146338b(C46463b.m146339c(C27116d3.f99417a, true)).toJson(writer, customScalarAdapters, value.getOneKeyBanner());
        writer.mo193593r0("priceDetails");
        C46463b.m146338b(C46463b.m146339c(C27126f3.f99437a, true)).toJson(writer, customScalarAdapters, value.getPriceDetails());
        writer.mo193593r0("propertyContent");
        C46463b.m146338b(C46463b.m146339c(C27136h3.f99457a, true)).toJson(writer, customScalarAdapters, value.getPropertyContent());
    }
}
