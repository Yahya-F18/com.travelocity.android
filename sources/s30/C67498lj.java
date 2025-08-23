package s30;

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
import s30.TripsSaveActionSheet;

/* compiled from: TripsSaveActionSheetImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/lj;", "Lma/a;", "Ls30/fj;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/fj;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/fj;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.lj */
/* loaded from: classes16.dex */
public final class C67498lj implements InterfaceC46460a<TripsSaveActionSheet> {

    /* renamed from: a */
    @NotNull
    public static final C67498lj f270061a = new C67498lj();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "heading", "impressionTracking", "primaryCTA", "savedTripSummarySection", "secondaryCTA", "toolbar");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsSaveActionSheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        String strFromJson = null;
        TripsSaveActionSheet.ImpressionTracking impressionTracking = null;
        TripsSaveActionSheet.PrimaryCTA primaryCTA = null;
        TripsSaveActionSheet.SavedTripSummarySection savedTripSummarySection = null;
        TripsSaveActionSheet.SecondaryCTA secondaryCTA = null;
        TripsSaveActionSheet.Toolbar toolbar = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    impressionTracking = (TripsSaveActionSheet.ImpressionTracking) C46463b.m146339c(C67359gj.f269585a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    primaryCTA = (TripsSaveActionSheet.PrimaryCTA) C46463b.m146339c(C67387hj.f269691a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    savedTripSummarySection = (TripsSaveActionSheet.SavedTripSummarySection) C46463b.m146339c(C67414ij.f269774a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    secondaryCTA = (TripsSaveActionSheet.SecondaryCTA) C46463b.m146339c(C67442jj.f269900a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    toolbar = (TripsSaveActionSheet.Toolbar) C46463b.m146339c(C67470kj.f269989a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (impressionTracking == null) {
                        C46471f.m146418a(reader, "impressionTracking");
                        throw new KotlinNothingValueException();
                    }
                    if (primaryCTA == null) {
                        C46471f.m146418a(reader, "primaryCTA");
                        throw new KotlinNothingValueException();
                    }
                    if (savedTripSummarySection == null) {
                        C46471f.m146418a(reader, "savedTripSummarySection");
                        throw new KotlinNothingValueException();
                    }
                    if (secondaryCTA == null) {
                        C46471f.m146418a(reader, "secondaryCTA");
                        throw new KotlinNothingValueException();
                    }
                    if (toolbar != null) {
                        return new TripsSaveActionSheet(list, strFromJson, impressionTracking, primaryCTA, savedTripSummarySection, secondaryCTA, toolbar);
                    }
                    C46471f.m146418a(reader, "toolbar");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsSaveActionSheet value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m211125a());
        writer.mo193593r0("heading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("impressionTracking");
        C46463b.m146339c(C67359gj.f269585a, true).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("primaryCTA");
        C46463b.m146339c(C67387hj.f269691a, true).toJson(writer, customScalarAdapters, value.getPrimaryCTA());
        writer.mo193593r0("savedTripSummarySection");
        C46463b.m146339c(C67414ij.f269774a, true).toJson(writer, customScalarAdapters, value.getSavedTripSummarySection());
        writer.mo193593r0("secondaryCTA");
        C46463b.m146339c(C67442jj.f269900a, true).toJson(writer, customScalarAdapters, value.getSecondaryCTA());
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C67470kj.f269989a, true).toJson(writer, customScalarAdapters, value.getToolbar());
    }
}
