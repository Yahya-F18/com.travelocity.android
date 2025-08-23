package nf;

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
import p431mf.AndroidActivityResultsActivitySearchQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidActivityResultsActivitySearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnf/n0;", "Lma/a;", "Lmf/d$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmf/d$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmf/d$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nf.n0 */
/* loaded from: classes13.dex */
public final class C55020n0 implements InterfaceC46460a<AndroidActivityResultsActivitySearchQuery.ActivitySearch> {

    /* renamed from: a */
    @NotNull
    public static final C55020n0 f217613a = new C55020n0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("activityGroups", "searchSummary", "universalSortAndFilter");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidActivityResultsActivitySearchQuery.ActivitySearch fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary = null;
        AndroidActivityResultsActivitySearchQuery.UniversalSortAndFilter universalSortAndFilter = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C55018m0.f217609a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                searchSummary = (AndroidActivityResultsActivitySearchQuery.SearchSummary) C46463b.m146338b(C46463b.m146340d(C55034u0.f217641a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                universalSortAndFilter = (AndroidActivityResultsActivitySearchQuery.UniversalSortAndFilter) C46463b.m146338b(C46463b.m146339c(C55036v0.f217645a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new AndroidActivityResultsActivitySearchQuery.ActivitySearch(listFromJson, searchSummary, universalSortAndFilter);
        }
        C46471f.m146418a(reader, "activityGroups");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidActivityResultsActivitySearchQuery.ActivitySearch value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("activityGroups");
        C46463b.m146337a(C46463b.m146340d(C55018m0.f217609a, false, 1, null)).toJson(writer, customScalarAdapters, value.m164097a());
        writer.mo193593r0("searchSummary");
        C46463b.m146338b(C46463b.m146340d(C55034u0.f217641a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSearchSummary());
        writer.mo193593r0("universalSortAndFilter");
        C46463b.m146338b(C46463b.m146339c(C55036v0.f217645a, true)).toJson(writer, customScalarAdapters, value.getUniversalSortAndFilter());
    }
}
