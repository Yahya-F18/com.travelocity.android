package p734xb;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p699wb.PackagePriceSummaryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackagePriceSummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/sd;", "Lma/a;", "Lwb/s0$u;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/s0$u;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/s0$u;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.sd */
/* loaded from: classes12.dex */
public final class C82287sd implements InterfaceC46460a<PackagePriceSummaryQuery.Products> {

    /* renamed from: a */
    @NotNull
    public static final C82287sd f339802a = new C82287sd();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("flights", "properties", "groundTransfers", Constants.SERVICE_PACKAGES, "activities");

    /* renamed from: c */
    public static final int f339804c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackagePriceSummaryQuery.Products fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82068hd.f339205a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82306td.f339849a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82088id.f339259a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82167md.f339482a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new PackagePriceSummaryQuery.Products(list, list2, list3, list4, list5);
                }
                list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C82419zc.f340166a, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackagePriceSummaryQuery.Products value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("flights");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82068hd.f339205a, true))).toJson(writer, customScalarAdapters, value.m249203b());
        writer.mo193593r0("properties");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82306td.f339849a, true))).toJson(writer, customScalarAdapters, value.m249206e());
        writer.mo193593r0("groundTransfers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82088id.f339259a, true))).toJson(writer, customScalarAdapters, value.m249204c());
        writer.mo193593r0(Constants.SERVICE_PACKAGES);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82167md.f339482a, true))).toJson(writer, customScalarAdapters, value.m249205d());
        writer.mo193593r0("activities");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C82419zc.f340166a, false, 1, null))).toJson(writer, customScalarAdapters, value.m249202a());
    }
}
