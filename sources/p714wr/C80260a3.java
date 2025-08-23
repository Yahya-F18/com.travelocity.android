package p714wr;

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
import p714wr.FlightJourneyDetailsFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightJourneyDetailsFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/a3;", "Lma/a;", "Lwr/w2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/w2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/w2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.a3 */
/* loaded from: classes14.dex */
public final class C80260a3 implements InterfaceC46460a<FlightJourneyDetailsFragment> {

    /* renamed from: a */
    @NotNull
    public static final C80260a3 f331843a = new C80260a3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "journeyAmenities", "journeyParts", "trigger", "dialog");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightJourneyDetailsFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightJourneyDetailsFragment.Badge badge = null;
        List list = null;
        List listFromJson = null;
        FlightJourneyDetailsFragment.Trigger trigger = null;
        FlightJourneyDetailsFragment.Dialog dialog = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                badge = (FlightJourneyDetailsFragment.Badge) C46463b.m146338b(C46463b.m146340d(C80762y2.f333776a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80281b3.f331938a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C80302c3.f332024a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                trigger = (FlightJourneyDetailsFragment.Trigger) C46463b.m146338b(C46463b.m146339c(C80344e3.f332260a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                dialog = (FlightJourneyDetailsFragment.Dialog) C46463b.m146338b(C46463b.m146339c(C80783z2.f333831a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new FlightJourneyDetailsFragment(badge, list, listFromJson, trigger, dialog);
        }
        C46471f.m146418a(reader, "journeyParts");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightJourneyDetailsFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146340d(C80762y2.f333776a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("journeyAmenities");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80281b3.f331938a, true))).toJson(writer, customScalarAdapters, value.m255375c());
        writer.mo193593r0("journeyParts");
        C46463b.m146337a(C46463b.m146339c(C80302c3.f332024a, true)).toJson(writer, customScalarAdapters, value.m255376d());
        writer.mo193593r0("trigger");
        C46463b.m146338b(C46463b.m146339c(C80344e3.f332260a, true)).toJson(writer, customScalarAdapters, value.getTrigger());
        writer.mo193593r0("dialog");
        C46463b.m146338b(C46463b.m146339c(C80783z2.f333831a, true)).toJson(writer, customScalarAdapters, value.getDialog());
    }
}
