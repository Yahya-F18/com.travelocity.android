package p159cp;

import com.expedia.bookings.utils.Constants;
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
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.l41;
import nd0.C54804wd;
import org.jetbrains.annotations.NotNull;
import p159cp.FlightsFlexSearchResultCell;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsFlexSearchResultCellImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcp/c;", "Lma/a;", "Lcp/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lcp/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lcp/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp.c */
/* loaded from: classes14.dex */
public final class C20410c implements InterfaceC46460a<FlightsFlexSearchResultCell> {

    /* renamed from: a */
    @NotNull
    public static final C20410c f70122a = new C20410c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("nextSearchCriteria", "valueText", "labelText", "theme", Constants.HOTEL_FILTER_ACCESSIBILITY, "selectAnalytics");

    /* renamed from: c */
    public static final int f70124c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsFlexSearchResultCell fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsFlexSearchResultCell.NextSearchCriteria nextSearchCriteria = null;
        String strFromJson = null;
        String strFromJson2 = null;
        l41 l41VarFromJson = null;
        FlightsFlexSearchResultCell.Accessibility accessibility = null;
        FlightsFlexSearchResultCell.SelectAnalytics selectAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                nextSearchCriteria = (FlightsFlexSearchResultCell.NextSearchCriteria) C46463b.m146338b(C46463b.m146339c(C20411d.f70125a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                l41VarFromJson = C54804wd.f217204a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                accessibility = (FlightsFlexSearchResultCell.Accessibility) C46463b.m146340d(C20409b.f70119a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                selectAnalytics = (FlightsFlexSearchResultCell.SelectAnalytics) C46463b.m146339c(C20412e.f70128a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (l41VarFromJson == null) {
            C46471f.m146418a(reader, "theme");
            throw new KotlinNothingValueException();
        }
        if (accessibility == null) {
            C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
            throw new KotlinNothingValueException();
        }
        if (selectAnalytics != null) {
            return new FlightsFlexSearchResultCell(nextSearchCriteria, strFromJson, strFromJson2, l41VarFromJson, accessibility, selectAnalytics);
        }
        C46471f.m146418a(reader, "selectAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsFlexSearchResultCell value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("nextSearchCriteria");
        C46463b.m146338b(C46463b.m146339c(C20411d.f70125a, true)).toJson(writer, customScalarAdapters, value.getNextSearchCriteria());
        writer.mo193593r0("valueText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getValueText());
        writer.mo193593r0("labelText");
        c46496r0.toJson(writer, customScalarAdapters, value.getLabelText());
        writer.mo193593r0("theme");
        C54804wd.f217204a.toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146340d(C20409b.f70119a, false, 1, null).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("selectAnalytics");
        C46463b.m146339c(C20412e.f70128a, true).toJson(writer, customScalarAdapters, value.getSelectAnalytics());
    }
}
