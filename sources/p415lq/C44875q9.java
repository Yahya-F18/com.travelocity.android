package p415lq;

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
import ma.InterfaceC46460a;
import nd0.C54216gf;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneyDetailsSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneyDetailsSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/q9;", "Lma/a;", "Llq/l9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/l9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/l9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.q9 */
/* loaded from: classes14.dex */
public final class C44875q9 implements InterfaceC46460a<FlightsJourneyDetailsSection> {

    /* renamed from: a */
    @NotNull
    public static final C44875q9 f180299a = new C44875q9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", Constants.HOTEL_FILTER_AMENITIES_KEY, "decorator", "details", "graphic", "badge", "messageList");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneyDetailsSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        List list2 = null;
        List listFromJson = null;
        FlightsJourneyDetailsSection.Graphic graphic = null;
        FlightsJourneyDetailsSection.Badge badge = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44798m9.f179989a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C54216gf.f216609a)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C44856p9.f180225a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    graphic = (FlightsJourneyDetailsSection.Graphic) C46463b.m146338b(C46463b.m146339c(C44894r9.f180404a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    badge = (FlightsJourneyDetailsSection.Badge) C46463b.m146338b(C46463b.m146340d(C44837o9.f180136a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C44932t9.f180569a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "details");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new FlightsJourneyDetailsSection(strFromJson, list, list2, listFromJson, graphic, badge, listFromJson2);
                    }
                    C46471f.m146418a(reader, "messageList");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneyDetailsSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(Constants.HOTEL_FILTER_AMENITIES_KEY);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44798m9.f179989a, true))).toJson(writer, customScalarAdapters, value.m141108a());
        writer.mo193593r0("decorator");
        C46463b.m146338b(C46463b.m146337a(C54216gf.f216609a)).toJson(writer, customScalarAdapters, value.m141110c());
        writer.mo193593r0("details");
        C46463b.m146337a(C46463b.m146339c(C44856p9.f180225a, true)).toJson(writer, customScalarAdapters, value.m141111d());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C44894r9.f180404a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146340d(C44837o9.f180136a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("messageList");
        C46463b.m146337a(C46463b.m146339c(C44932t9.f180569a, true)).toJson(writer, customScalarAdapters, value.m141113f());
    }
}
