package z10;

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
import z10.LodgingSearchFormFragment;

/* compiled from: LodgingSearchFormFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lz10/v;", "Lma/a;", "Lz10/q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lz10/q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lz10/q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z10.v */
/* loaded from: classes15.dex */
public final class C86490v implements InterfaceC46460a<LodgingSearchFormFragment> {

    /* renamed from: a */
    @NotNull
    public static final C86490v f356946a = new C86490v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("button", "elements", "playback", ClickstreamConstants.SEARCH_CATEGORY, "errorSummary", "lodgingSearchFormInputIds", "searchLocation", "adaptExSuccessEvent", "softPackages", "valuePropMessage", "searchFormAnalytics");

    /* renamed from: c */
    public static final int f356948c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingSearchFormFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingSearchFormFragment.Button button = null;
        List listFromJson = null;
        LodgingSearchFormFragment.Playback playback = null;
        LodgingSearchFormFragment.Search search = null;
        LodgingSearchFormFragment.ErrorSummary errorSummary = null;
        LodgingSearchFormFragment.LodgingSearchFormInputIds lodgingSearchFormInputIds = null;
        LodgingSearchFormFragment.SearchLocation searchLocation = null;
        LodgingSearchFormFragment.AdaptExSuccessEvent adaptExSuccessEvent = null;
        LodgingSearchFormFragment.SoftPackages softPackages = null;
        LodgingSearchFormFragment.ValuePropMessage valuePropMessage = null;
        LodgingSearchFormFragment.SearchFormAnalytics searchFormAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    button = (LodgingSearchFormFragment.Button) C46463b.m146339c(C86484s.f356928a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C86486t.f356934a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    playback = (LodgingSearchFormFragment.Playback) C46463b.m146338b(C46463b.m146339c(C86494x.f356958a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    search = (LodgingSearchFormFragment.Search) C46463b.m146338b(C46463b.m146339c(C86496y.f356970a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    errorSummary = (LodgingSearchFormFragment.ErrorSummary) C46463b.m146338b(C46463b.m146339c(C86488u.f356940a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    lodgingSearchFormInputIds = (LodgingSearchFormFragment.LodgingSearchFormInputIds) C46463b.m146339c(C86492w.f356952a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    searchLocation = (LodgingSearchFormFragment.SearchLocation) C46463b.m146338b(C46463b.m146339c(C86447a0.f356749a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    adaptExSuccessEvent = (LodgingSearchFormFragment.AdaptExSuccessEvent) C46463b.m146338b(C46463b.m146339c(C86482r.f356922a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    softPackages = (LodgingSearchFormFragment.SoftPackages) C46463b.m146338b(C46463b.m146339c(C86450b0.f356758a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    valuePropMessage = (LodgingSearchFormFragment.ValuePropMessage) C46463b.m146338b(C46463b.m146339c(C86453c0.f356767a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    searchFormAnalytics = (LodgingSearchFormFragment.SearchFormAnalytics) C46463b.m146338b(C46463b.m146339c(C86498z.f356976a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (button == null) {
                        C46471f.m146418a(reader, "button");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "elements");
                        throw new KotlinNothingValueException();
                    }
                    if (lodgingSearchFormInputIds != null) {
                        return new LodgingSearchFormFragment(button, listFromJson, playback, search, errorSummary, lodgingSearchFormInputIds, searchLocation, adaptExSuccessEvent, softPackages, valuePropMessage, searchFormAnalytics);
                    }
                    C46471f.m146418a(reader, "lodgingSearchFormInputIds");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingSearchFormFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("button");
        C46463b.m146339c(C86484s.f356928a, true).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("elements");
        C46463b.m146337a(C46463b.m146339c(C86486t.f356934a, true)).toJson(writer, customScalarAdapters, value.m271378c());
        writer.mo193593r0("playback");
        C46463b.m146338b(C46463b.m146339c(C86494x.f356958a, true)).toJson(writer, customScalarAdapters, value.getPlayback());
        writer.mo193593r0(ClickstreamConstants.SEARCH_CATEGORY);
        C46463b.m146338b(C46463b.m146339c(C86496y.f356970a, true)).toJson(writer, customScalarAdapters, value.getSearch());
        writer.mo193593r0("errorSummary");
        C46463b.m146338b(C46463b.m146339c(C86488u.f356940a, true)).toJson(writer, customScalarAdapters, value.getErrorSummary());
        writer.mo193593r0("lodgingSearchFormInputIds");
        C46463b.m146339c(C86492w.f356952a, true).toJson(writer, customScalarAdapters, value.getLodgingSearchFormInputIds());
        writer.mo193593r0("searchLocation");
        C46463b.m146338b(C46463b.m146339c(C86447a0.f356749a, true)).toJson(writer, customScalarAdapters, value.getSearchLocation());
        writer.mo193593r0("adaptExSuccessEvent");
        C46463b.m146338b(C46463b.m146339c(C86482r.f356922a, true)).toJson(writer, customScalarAdapters, value.getAdaptExSuccessEvent());
        writer.mo193593r0("softPackages");
        C46463b.m146338b(C46463b.m146339c(C86450b0.f356758a, true)).toJson(writer, customScalarAdapters, value.getSoftPackages());
        writer.mo193593r0("valuePropMessage");
        C46463b.m146338b(C46463b.m146339c(C86453c0.f356767a, true)).toJson(writer, customScalarAdapters, value.getValuePropMessage());
        writer.mo193593r0("searchFormAnalytics");
        C46463b.m146338b(C46463b.m146339c(C86498z.f356976a, true)).toJson(writer, customScalarAdapters, value.getSearchFormAnalytics());
    }
}
