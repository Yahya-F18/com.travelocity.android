package e20;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e20.PackagesSearchFormFragment;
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

/* compiled from: PackagesSearchFormFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le20/e;", "Lma/a;", "Le20/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le20/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le20/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e20.e */
/* loaded from: classes15.dex */
public final class C23855e implements InterfaceC46460a<PackagesSearchFormFragment> {

    /* renamed from: a */
    @NotNull
    public static final C23855e f83652a = new C23855e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("packageSelection", "elements", ClickstreamConstants.SEARCH_CATEGORY, "playback", "errorSummary", "searchLocation", "partialStay");

    /* renamed from: c */
    public static final int f83654c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackagesSearchFormFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PackagesSearchFormFragment.PackageSelection packageSelection = null;
        List listFromJson = null;
        PackagesSearchFormFragment.Search search = null;
        PackagesSearchFormFragment.Playback playback = null;
        PackagesSearchFormFragment.ErrorSummary errorSummary = null;
        PackagesSearchFormFragment.SearchLocation searchLocation = null;
        PackagesSearchFormFragment.PartialStay partialStay = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    packageSelection = (PackagesSearchFormFragment.PackageSelection) C46463b.m146338b(C46463b.m146339c(C23854d.f83649a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C23852b.f83643a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    search = (PackagesSearchFormFragment.Search) C46463b.m146338b(C46463b.m146339c(C23858h.f83661a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    playback = (PackagesSearchFormFragment.Playback) C46463b.m146338b(C46463b.m146339c(C23857g.f83658a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    errorSummary = (PackagesSearchFormFragment.ErrorSummary) C46463b.m146338b(C46463b.m146339c(C23853c.f83646a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    searchLocation = (PackagesSearchFormFragment.SearchLocation) C46463b.m146338b(C46463b.m146339c(C23859i.f83664a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    partialStay = (PackagesSearchFormFragment.PartialStay) C46463b.m146338b(C46463b.m146339c(C23856f.f83655a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new PackagesSearchFormFragment(packageSelection, listFromJson, search, playback, errorSummary, searchLocation, partialStay);
                    }
                    C46471f.m146418a(reader, "elements");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackagesSearchFormFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("packageSelection");
        C46463b.m146338b(C46463b.m146339c(C23854d.f83649a, true)).toJson(writer, customScalarAdapters, value.getPackageSelection());
        writer.mo193593r0("elements");
        C46463b.m146337a(C46463b.m146339c(C23852b.f83643a, true)).toJson(writer, customScalarAdapters, value.m70129a());
        writer.mo193593r0(ClickstreamConstants.SEARCH_CATEGORY);
        C46463b.m146338b(C46463b.m146339c(C23858h.f83661a, true)).toJson(writer, customScalarAdapters, value.getSearch());
        writer.mo193593r0("playback");
        C46463b.m146338b(C46463b.m146339c(C23857g.f83658a, true)).toJson(writer, customScalarAdapters, value.getPlayback());
        writer.mo193593r0("errorSummary");
        C46463b.m146338b(C46463b.m146339c(C23853c.f83646a, true)).toJson(writer, customScalarAdapters, value.getErrorSummary());
        writer.mo193593r0("searchLocation");
        C46463b.m146338b(C46463b.m146339c(C23859i.f83664a, true)).toJson(writer, customScalarAdapters, value.getSearchLocation());
        writer.mo193593r0("partialStay");
        C46463b.m146338b(C46463b.m146339c(C23856f.f83655a, true)).toJson(writer, customScalarAdapters, value.getPartialStay());
    }
}
