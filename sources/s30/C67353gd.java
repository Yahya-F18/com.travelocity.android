package s30;

import com.expedia.bookings.utils.Constants;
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
import s30.TripsImageTopCard;

/* compiled from: TripsImageTopCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/gd;", "Lma/a;", "Ls30/bd;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/bd;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/bd;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.gd */
/* loaded from: classes16.dex */
public final class C67353gd implements InterfaceC46460a<TripsImageTopCard> {

    /* renamed from: a */
    @NotNull
    public static final C67353gd f269573a = new C67353gd();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "primary", "secondaries", Constants.HOTEL_FILTER_ACCESSIBILITY, "background", "action", "impressionTracking");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsImageTopCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        TripsImageTopCard.Accessibility accessibility = null;
        TripsImageTopCard.Background background = null;
        TripsImageTopCard.Action action = null;
        TripsImageTopCard.ImpressionTracking impressionTracking = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    accessibility = (TripsImageTopCard.Accessibility) C46463b.m146338b(C46463b.m146340d(C67242cd.f269061a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    background = (TripsImageTopCard.Background) C46463b.m146338b(C46463b.m146339c(C67297ed.f269267a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    action = (TripsImageTopCard.Action) C46463b.m146338b(C46463b.m146339c(C67270dd.f269181a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionTracking = (TripsImageTopCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C67325fd.f269400a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new TripsImageTopCard(strFromJson, strFromJson2, list, accessibility, background, action, impressionTracking);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsImageTopCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("primary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m210707f());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146338b(C46463b.m146340d(C67242cd.f269061a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("background");
        C46463b.m146338b(C46463b.m146339c(C67297ed.f269267a, true)).toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C67270dd.f269181a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C67325fd.f269400a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
    }
}
