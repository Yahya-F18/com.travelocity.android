package p707wk;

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
import p707wk.ActivityAddToTripActionFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityAddToTripActionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/e;", "Lma/a;", "Lwk/d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.e */
/* loaded from: classes13.dex */
public final class C79648e implements InterfaceC46460a<ActivityAddToTripActionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C79648e f328721a = new C79648e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityText", "clientSideAnalytics", "offerNaturalKey", "callbackMessages");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityAddToTripActionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ActivityAddToTripActionFragment.ClientSideAnalytics clientSideAnalytics = null;
        ActivityAddToTripActionFragment.OfferNaturalKey offerNaturalKey = null;
        ActivityAddToTripActionFragment.CallbackMessages callbackMessages = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                clientSideAnalytics = (ActivityAddToTripActionFragment.ClientSideAnalytics) C46463b.m146339c(C79676g.f328839a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                offerNaturalKey = (ActivityAddToTripActionFragment.OfferNaturalKey) C46463b.m146340d(C79690h.f328883a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                callbackMessages = (ActivityAddToTripActionFragment.CallbackMessages) C46463b.m146338b(C46463b.m146340d(C79662f.f328775a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "accessibilityText");
            throw new KotlinNothingValueException();
        }
        if (clientSideAnalytics == null) {
            C46471f.m146418a(reader, "clientSideAnalytics");
            throw new KotlinNothingValueException();
        }
        if (offerNaturalKey != null) {
            return new ActivityAddToTripActionFragment(strFromJson, clientSideAnalytics, offerNaturalKey, callbackMessages);
        }
        C46471f.m146418a(reader, "offerNaturalKey");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityAddToTripActionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityText");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getAccessibilityText());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146339c(C79676g.f328839a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("offerNaturalKey");
        C46463b.m146340d(C79690h.f328883a, false, 1, null).toJson(writer, customScalarAdapters, value.getOfferNaturalKey());
        writer.mo193593r0("callbackMessages");
        C46463b.m146338b(C46463b.m146340d(C79662f.f328775a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCallbackMessages());
    }
}
