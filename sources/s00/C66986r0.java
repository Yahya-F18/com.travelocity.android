package s00;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s00.SearchLocationRecentSearchFragment;

/* compiled from: SearchLocationRecentSearchFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls00/r0;", "Lma/a;", "Ls00/l0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls00/l0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls00/l0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.r0 */
/* loaded from: classes15.dex */
public final class C66986r0 implements InterfaceC46460a<SearchLocationRecentSearchFragment> {

    /* renamed from: a */
    @NotNull
    public static final C66986r0 f268131a = new C66986r0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dateRange", "item", "travelers");

    /* renamed from: c */
    public static final int f268133c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SearchLocationRecentSearchFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SearchLocationRecentSearchFragment.DateRange dateRange = null;
        SearchLocationRecentSearchFragment.Item item = null;
        SearchLocationRecentSearchFragment.Travelers travelers = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dateRange = (SearchLocationRecentSearchFragment.DateRange) C46463b.m146338b(C46463b.m146340d(C66976m0.f268101a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                item = (SearchLocationRecentSearchFragment.Item) C46463b.m146339c(C66980o0.f268113a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                travelers = (SearchLocationRecentSearchFragment.Travelers) C46463b.m146338b(C46463b.m146339c(C66990t0.f268143a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (item != null) {
            return new SearchLocationRecentSearchFragment(dateRange, item, travelers);
        }
        C46471f.m146418a(reader, "item");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchLocationRecentSearchFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dateRange");
        C46463b.m146338b(C46463b.m146340d(C66976m0.f268101a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDateRange());
        writer.mo193593r0("item");
        C46463b.m146339c(C66980o0.f268113a, true).toJson(writer, customScalarAdapters, value.getItem());
        writer.mo193593r0("travelers");
        C46463b.m146338b(C46463b.m146339c(C66990t0.f268143a, true)).toJson(writer, customScalarAdapters, value.getTravelers());
    }
}
