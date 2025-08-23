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
import p714wr.FareJourneySummaryFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FareJourneySummaryFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/c2;", "Lma/a;", "Lwr/s1$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/s1$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/s1$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.c2 */
/* loaded from: classes14.dex */
public final class C80301c2 implements InterfaceC46460a<FareJourneySummaryFragment.FlightsSelectedJourneyAvailableFaresInformation> {

    /* renamed from: a */
    @NotNull
    public static final C80301c2 f332022a = new C80301c2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("openAccessibility", "flightsJourneyHeaders", "signInMessagingCard", "fareChoiceInformation");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FareJourneySummaryFragment.FlightsSelectedJourneyAvailableFaresInformation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FareJourneySummaryFragment.FlightsJourneyHeaders flightsJourneyHeaders = null;
        FareJourneySummaryFragment.SignInMessagingCard signInMessagingCard = null;
        FareJourneySummaryFragment.FareChoiceInformation fareChoiceInformation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                flightsJourneyHeaders = (FareJourneySummaryFragment.FlightsJourneyHeaders) C46463b.m146339c(C80280b2.f331936a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                signInMessagingCard = (FareJourneySummaryFragment.SignInMessagingCard) C46463b.m146338b(C46463b.m146339c(C80322d2.f332170a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                fareChoiceInformation = (FareJourneySummaryFragment.FareChoiceInformation) C46463b.m146339c(C80761y1.f333774a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "openAccessibility");
            throw new KotlinNothingValueException();
        }
        if (flightsJourneyHeaders == null) {
            C46471f.m146418a(reader, "flightsJourneyHeaders");
            throw new KotlinNothingValueException();
        }
        if (fareChoiceInformation != null) {
            return new FareJourneySummaryFragment.FlightsSelectedJourneyAvailableFaresInformation(strFromJson, flightsJourneyHeaders, signInMessagingCard, fareChoiceInformation);
        }
        C46471f.m146418a(reader, "fareChoiceInformation");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FareJourneySummaryFragment.FlightsSelectedJourneyAvailableFaresInformation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("openAccessibility");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getOpenAccessibility());
        writer.mo193593r0("flightsJourneyHeaders");
        C46463b.m146339c(C80280b2.f331936a, true).toJson(writer, customScalarAdapters, value.getFlightsJourneyHeaders());
        writer.mo193593r0("signInMessagingCard");
        C46463b.m146338b(C46463b.m146339c(C80322d2.f332170a, true)).toJson(writer, customScalarAdapters, value.getSignInMessagingCard());
        writer.mo193593r0("fareChoiceInformation");
        C46463b.m146339c(C80761y1.f333774a, true).toJson(writer, customScalarAdapters, value.getFareChoiceInformation());
    }
}
