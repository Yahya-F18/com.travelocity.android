package tk;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: AndroidActivityDetailsActivityInfoQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltk/e1;", "Lma/a;", "Lsk/i$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsk/i$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsk/i$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk.e1 */
/* loaded from: classes13.dex */
public final class C72762e1 implements InterfaceC46460a<AndroidActivityDetailsActivityInfoQuery.ActivityInfo> {

    /* renamed from: a */
    @NotNull
    public static final C72762e1 f293716a = new C72762e1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("gallery", "loyaltyPoints", "activity", "location", "presentation", "availabilities", "directFeedbackLink", "offers", "offersSummary", "navigationBar", "uisPayload");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidActivityDetailsActivityInfoQuery.ActivityInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        AndroidActivityDetailsActivityInfoQuery.UisPayload uisPayload;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidActivityDetailsActivityInfoQuery.Gallery gallery = null;
        AndroidActivityDetailsActivityInfoQuery.LoyaltyPoints loyaltyPoints = null;
        AndroidActivityDetailsActivityInfoQuery.Activity activity = null;
        AndroidActivityDetailsActivityInfoQuery.Location location = null;
        AndroidActivityDetailsActivityInfoQuery.Presentation presentation = null;
        List listFromJson = null;
        AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink directFeedbackLink = null;
        List listFromJson2 = null;
        AndroidActivityDetailsActivityInfoQuery.OffersSummary offersSummary = null;
        AndroidActivityDetailsActivityInfoQuery.NavigationBar navigationBar = null;
        AndroidActivityDetailsActivityInfoQuery.UisPayload uisPayload2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    uisPayload = uisPayload2;
                    gallery = (AndroidActivityDetailsActivityInfoQuery.Gallery) C46463b.m146340d(C72832t1.f293876a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    uisPayload = uisPayload2;
                    loyaltyPoints = (AndroidActivityDetailsActivityInfoQuery.LoyaltyPoints) C46463b.m146338b(C46463b.m146340d(C72848x1.f293914a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    uisPayload = uisPayload2;
                    activity = (AndroidActivityDetailsActivityInfoQuery.Activity) C46463b.m146340d(C72757d1.f293704a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    uisPayload = uisPayload2;
                    location = (AndroidActivityDetailsActivityInfoQuery.Location) C46463b.m146340d(C72844w1.f293906a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    uisPayload = uisPayload2;
                    presentation = (AndroidActivityDetailsActivityInfoQuery.Presentation) C46463b.m146340d(C72773g2.f293739a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    uisPayload = uisPayload2;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C72767f1.f293728a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    uisPayload = uisPayload2;
                    directFeedbackLink = (AndroidActivityDetailsActivityInfoQuery.DirectFeedbackLink) C46463b.m146338b(C46463b.m146340d(C72812o1.f293830a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    uisPayload = uisPayload2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C72748b2.f293683a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    uisPayload = uisPayload2;
                    offersSummary = (AndroidActivityDetailsActivityInfoQuery.OffersSummary) C46463b.m146340d(C72753c2.f293694a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    uisPayload = uisPayload2;
                    navigationBar = (AndroidActivityDetailsActivityInfoQuery.NavigationBar) C46463b.m146338b(C46463b.m146340d(C72743a2.f293670a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    uisPayload2 = (AndroidActivityDetailsActivityInfoQuery.UisPayload) C46463b.m146340d(C72845w2.f293908a, false, 1, null).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (gallery == null) {
                        C46471f.m146418a(reader, "gallery");
                        throw new KotlinNothingValueException();
                    }
                    if (activity == null) {
                        C46471f.m146418a(reader, "activity");
                        throw new KotlinNothingValueException();
                    }
                    if (location == null) {
                        C46471f.m146418a(reader, "location");
                        throw new KotlinNothingValueException();
                    }
                    if (presentation == null) {
                        C46471f.m146418a(reader, "presentation");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "availabilities");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "offers");
                        throw new KotlinNothingValueException();
                    }
                    if (offersSummary == null) {
                        C46471f.m146418a(reader, "offersSummary");
                        throw new KotlinNothingValueException();
                    }
                    if (uisPayload2 != null) {
                        return new AndroidActivityDetailsActivityInfoQuery.ActivityInfo(gallery, loyaltyPoints, activity, location, presentation, listFromJson, directFeedbackLink, listFromJson2, offersSummary, navigationBar, uisPayload2);
                    }
                    C46471f.m146418a(reader, "uisPayload");
                    throw new KotlinNothingValueException();
            }
            uisPayload2 = uisPayload;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidActivityDetailsActivityInfoQuery.ActivityInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("gallery");
        C46463b.m146340d(C72832t1.f293876a, false, 1, null).toJson(writer, customScalarAdapters, value.getGallery());
        writer.mo193593r0("loyaltyPoints");
        C46463b.m146338b(C46463b.m146340d(C72848x1.f293914a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLoyaltyPoints());
        writer.mo193593r0("activity");
        C46463b.m146340d(C72757d1.f293704a, false, 1, null).toJson(writer, customScalarAdapters, value.getActivity());
        writer.mo193593r0("location");
        C46463b.m146340d(C72844w1.f293906a, false, 1, null).toJson(writer, customScalarAdapters, value.getLocation());
        writer.mo193593r0("presentation");
        C46463b.m146340d(C72773g2.f293739a, false, 1, null).toJson(writer, customScalarAdapters, value.getPresentation());
        writer.mo193593r0("availabilities");
        C46463b.m146337a(C46463b.m146340d(C72767f1.f293728a, false, 1, null)).toJson(writer, customScalarAdapters, value.m215484b());
        writer.mo193593r0("directFeedbackLink");
        C46463b.m146338b(C46463b.m146340d(C72812o1.f293830a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDirectFeedbackLink());
        writer.mo193593r0("offers");
        C46463b.m146337a(C46463b.m146339c(C72748b2.f293683a, true)).toJson(writer, customScalarAdapters, value.m215490h());
        writer.mo193593r0("offersSummary");
        C46463b.m146340d(C72753c2.f293694a, false, 1, null).toJson(writer, customScalarAdapters, value.getOffersSummary());
        writer.mo193593r0("navigationBar");
        C46463b.m146338b(C46463b.m146340d(C72743a2.f293670a, false, 1, null)).toJson(writer, customScalarAdapters, value.getNavigationBar());
        writer.mo193593r0("uisPayload");
        C46463b.m146340d(C72845w2.f293908a, false, 1, null).toJson(writer, customScalarAdapters, value.getUisPayload());
    }
}
