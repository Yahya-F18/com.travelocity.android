package p296hp;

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
import p296hp.FlightsDetailJourneyInformationFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailJourneyInformationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhp/l2;", "Lma/a;", "Lhp/j2$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhp/j2$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhp/j2$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.l2 */
/* loaded from: classes14.dex */
public final class C32624l2 implements InterfaceC46460a<FlightsDetailJourneyInformationFragment.FlightJourneyDetails> {

    /* renamed from: a */
    @NotNull
    public static final C32624l2 f122618a = new C32624l2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dialog", "trigger", "__typename", "journeySections", "interlineBannerDetails", "sustainabilityInfo");

    /* renamed from: c */
    public static final int f122620c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailJourneyInformationFragment.FlightJourneyDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsDetailJourneyInformationFragment.Dialog dialog = null;
        FlightsDetailJourneyInformationFragment.Trigger trigger = null;
        String strFromJson = null;
        List listFromJson = null;
        FlightsDetailJourneyInformationFragment.InterlineBannerDetails interlineBannerDetails = null;
        FlightsDetailJourneyInformationFragment.SustainabilityInfo sustainabilityInfo = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dialog = (FlightsDetailJourneyInformationFragment.Dialog) C46463b.m146338b(C46463b.m146339c(C32619k2.f122603a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                trigger = (FlightsDetailJourneyInformationFragment.Trigger) C46463b.m146338b(C46463b.m146339c(C32649q2.f122717a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C32639o2.f122672a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                interlineBannerDetails = (FlightsDetailJourneyInformationFragment.InterlineBannerDetails) C46463b.m146338b(C46463b.m146339c(C32634n2.f122654a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                sustainabilityInfo = (FlightsDetailJourneyInformationFragment.SustainabilityInfo) C46463b.m146338b(C46463b.m146339c(C32644p2.f122687a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new FlightsDetailJourneyInformationFragment.FlightJourneyDetails(dialog, trigger, strFromJson, listFromJson, interlineBannerDetails, sustainabilityInfo);
        }
        C46471f.m146418a(reader, "journeySections");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailJourneyInformationFragment.FlightJourneyDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dialog");
        C46463b.m146338b(C46463b.m146339c(C32619k2.f122603a, true)).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("trigger");
        C46463b.m146338b(C46463b.m146339c(C32649q2.f122717a, true)).toJson(writer, customScalarAdapters, value.getTrigger());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("journeySections");
        C46463b.m146337a(C46463b.m146339c(C32639o2.f122672a, true)).toJson(writer, customScalarAdapters, value.m96580c());
        writer.mo193593r0("interlineBannerDetails");
        C46463b.m146338b(C46463b.m146339c(C32634n2.f122654a, true)).toJson(writer, customScalarAdapters, value.getInterlineBannerDetails());
        writer.mo193593r0("sustainabilityInfo");
        C46463b.m146338b(C46463b.m146339c(C32644p2.f122687a, true)).toJson(writer, customScalarAdapters, value.getSustainabilityInfo());
    }
}
