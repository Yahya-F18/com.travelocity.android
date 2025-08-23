package s00;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import s00.ActivitySearchFormFragment;

/* compiled from: ActivitySearchFormFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls00/b;", "Lma/a;", "Ls00/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls00/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls00/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.b */
/* loaded from: classes15.dex */
public final class C66953b implements InterfaceC46460a<ActivitySearchFormFragment> {

    /* renamed from: a */
    @NotNull
    public static final C66953b f267982a = new C66953b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("errorSummary", "elements", ClickstreamConstants.SEARCH_CATEGORY, "playback", "searchLocation");

    /* renamed from: c */
    public static final int f267984c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivitySearchFormFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivitySearchFormFragment.ErrorSummary errorSummary = null;
        List listFromJson = null;
        ActivitySearchFormFragment.Search search = null;
        ActivitySearchFormFragment.Playback playback = null;
        ActivitySearchFormFragment.SearchLocation searchLocation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                errorSummary = (ActivitySearchFormFragment.ErrorSummary) C46463b.m146338b(C46463b.m146339c(C66957d.f268003a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C66955c.f267997a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                search = (ActivitySearchFormFragment.Search) C46463b.m146338b(C46463b.m146339c(C66961f.f268015a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                playback = (ActivitySearchFormFragment.Playback) C46463b.m146338b(C46463b.m146339c(C66959e.f268009a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                searchLocation = (ActivitySearchFormFragment.SearchLocation) C46463b.m146338b(C46463b.m146339c(C66963g.f268021a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new ActivitySearchFormFragment(errorSummary, listFromJson, search, playback, searchLocation);
        }
        C46471f.m146418a(reader, "elements");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivitySearchFormFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("errorSummary");
        C46463b.m146338b(C46463b.m146339c(C66957d.f268003a, true)).toJson(writer, customScalarAdapters, value.getErrorSummary());
        writer.mo193593r0("elements");
        C46463b.m146337a(C46463b.m146339c(C66955c.f267997a, true)).toJson(writer, customScalarAdapters, value.m209879a());
        writer.mo193593r0(ClickstreamConstants.SEARCH_CATEGORY);
        C46463b.m146338b(C46463b.m146339c(C66961f.f268015a, true)).toJson(writer, customScalarAdapters, value.getSearch());
        writer.mo193593r0("playback");
        C46463b.m146338b(C46463b.m146339c(C66959e.f268009a, true)).toJson(writer, customScalarAdapters, value.getPlayback());
        writer.mo193593r0("searchLocation");
        C46463b.m146338b(C46463b.m146339c(C66963g.f268021a, true)).toJson(writer, customScalarAdapters, value.getSearchLocation());
    }
}
