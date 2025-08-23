package p714wr;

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
import p714wr.FlightsFlexibleSearchResultCell;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsFlexibleSearchResultCellImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/r8;", "Lma/a;", "Lwr/m8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/m8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/m8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.r8 */
/* loaded from: classes14.dex */
public final class C80621r8 implements InterfaceC46460a<FlightsFlexibleSearchResultCell> {

    /* renamed from: a */
    @NotNull
    public static final C80621r8 f333241a = new C80621r8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("valueText", "labelText", "theme", Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "domain", "nextSearchCriteria", "selectAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsFlexibleSearchResultCell fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        l41 l41VarFromJson = null;
        FlightsFlexibleSearchResultCell.Accessibility accessibility = null;
        FlightsFlexibleSearchResultCell.Analytics analytics = null;
        FlightsFlexibleSearchResultCell.Domain domain = null;
        FlightsFlexibleSearchResultCell.NextSearchCriteria nextSearchCriteria = null;
        FlightsFlexibleSearchResultCell.SelectAnalytics selectAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    l41VarFromJson = C54804wd.f217204a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    accessibility = (FlightsFlexibleSearchResultCell.Accessibility) C46463b.m146340d(C80537n8.f332978a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    analytics = (FlightsFlexibleSearchResultCell.Analytics) C46463b.m146338b(C46463b.m146340d(C80558o8.f333035a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    domain = (FlightsFlexibleSearchResultCell.Domain) C46463b.m146338b(C46463b.m146340d(C80600q8.f333183a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    nextSearchCriteria = (FlightsFlexibleSearchResultCell.NextSearchCriteria) C46463b.m146338b(C46463b.m146339c(C80642s8.f333316a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    selectAnalytics = (FlightsFlexibleSearchResultCell.SelectAnalytics) C46463b.m146339c(C80684u8.f333496a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (l41VarFromJson == null) {
                        C46471f.m146418a(reader, "theme");
                        throw new KotlinNothingValueException();
                    }
                    if (accessibility == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                        throw new KotlinNothingValueException();
                    }
                    if (selectAnalytics != null) {
                        return new FlightsFlexibleSearchResultCell(strFromJson, strFromJson2, l41VarFromJson, accessibility, analytics, domain, nextSearchCriteria, selectAnalytics);
                    }
                    C46471f.m146418a(reader, "selectAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsFlexibleSearchResultCell value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("valueText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getValueText());
        writer.mo193593r0("labelText");
        c46496r0.toJson(writer, customScalarAdapters, value.getLabelText());
        writer.mo193593r0("theme");
        C54804wd.f217204a.toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146340d(C80537n8.f332978a, false, 1, null).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146340d(C80558o8.f333035a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("domain");
        C46463b.m146338b(C46463b.m146340d(C80600q8.f333183a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDomain());
        writer.mo193593r0("nextSearchCriteria");
        C46463b.m146338b(C46463b.m146339c(C80642s8.f333316a, true)).toJson(writer, customScalarAdapters, value.getNextSearchCriteria());
        writer.mo193593r0("selectAnalytics");
        C46463b.m146339c(C80684u8.f333496a, true).toJson(writer, customScalarAdapters, value.getSelectAnalytics());
    }
}
