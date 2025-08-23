package p714wr;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsStandardFareSelectedJourneyDetailsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/ke;", "Lma/a;", "Lwr/ee$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/ee$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/ee$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.ke */
/* loaded from: classes14.dex */
public final class C80480ke implements InterfaceC46460a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> {

    /* renamed from: a */
    @NotNull
    public static final C80480ke f332759a = new C80480ke();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("actions", GrowthMobileProviderImpl.MESSAGE, "displayedAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        String strFromJson = null;
        FlightsStandardFareSelectedJourneyDetails.DisplayedAnalytics displayedAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C80397ge.f332465a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                displayedAnalytics = (FlightsStandardFareSelectedJourneyDetails.DisplayedAnalytics) C46463b.m146338b(C46463b.m146339c(C80522me.f332945a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog(listFromJson, strFromJson, displayedAnalytics);
        }
        C46471f.m146418a(reader, "actions");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("actions");
        C46463b.m146337a(C46463b.m146339c(C80397ge.f332465a, true)).toJson(writer, customScalarAdapters, value.m254085a());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("displayedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C80522me.f332945a, true)).toJson(writer, customScalarAdapters, value.getDisplayedAnalytics());
    }
}
