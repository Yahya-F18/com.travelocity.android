package sy;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.TravelerSortAndFilter;

/* compiled from: TravelerSortAndFilterImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/qz;", "Lma/a;", "Lsy/jz$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/jz$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/jz$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.qz */
/* loaded from: classes15.dex */
public final class C70864qz implements InterfaceC46460a<TravelerSortAndFilter.SortAndFilter> {

    /* renamed from: a */
    @NotNull
    public static final C70864qz f284131a = new C70864qz();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", PillElement.JSON_PROPERTY_LABEL, "graphic", UrlParamsAndKeys.optionsParam, "clickAnalytics", "initiatedAnalytics", "placeholder", "submittedAnalytics", "showListOptions");

    /* renamed from: c */
    public static final int f284133c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TravelerSortAndFilter.SortAndFilter fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        TravelerSortAndFilter.Graphic graphic = null;
        List listFromJson = null;
        TravelerSortAndFilter.ClickAnalytics1 clickAnalytics1 = null;
        String str = null;
        String strFromJson3 = null;
        String str2 = null;
        TravelerSortAndFilter.ShowListOptions showListOptions = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    graphic = (TravelerSortAndFilter.Graphic) C46463b.m146338b(C46463b.m146339c(C70716mz.f283366a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C70790oz.f283806a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    clickAnalytics1 = (TravelerSortAndFilter.ClickAnalytics1) C46463b.m146338b(C46463b.m146339c(C70642kz.f283071a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    str2 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    showListOptions = (TravelerSortAndFilter.ShowListOptions) C46463b.m146338b(C46463b.m146340d(C70827pz.f283962a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new TravelerSortAndFilter.SortAndFilter(strFromJson, strFromJson2, graphic, listFromJson, clickAnalytics1, str, strFromJson3, str2, showListOptions);
                    }
                    C46471f.m146418a(reader, UrlParamsAndKeys.optionsParam);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TravelerSortAndFilter.SortAndFilter value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C70716mz.f283366a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146337a(C46463b.m146340d(C70790oz.f283806a, false, 1, null)).toJson(writer, customScalarAdapters, value.m220569g());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C70642kz.f283071a, true)).toJson(writer, customScalarAdapters, value.getClickAnalytics());
        writer.mo193593r0("initiatedAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getInitiatedAnalytics());
        writer.mo193593r0("placeholder");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
        writer.mo193593r0("submittedAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getSubmittedAnalytics());
        writer.mo193593r0("showListOptions");
        C46463b.m146338b(C46463b.m146340d(C70827pz.f283962a, false, 1, null)).toJson(writer, customScalarAdapters, value.getShowListOptions());
    }
}
