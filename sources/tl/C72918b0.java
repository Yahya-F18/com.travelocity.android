package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import tl.CarDetailMessagingCard;

/* compiled from: CarDetailMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/b0;", "Lma/a;", "Ltl/z;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/z;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/z;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.b0 */
/* loaded from: classes14.dex */
public final class C72918b0 implements InterfaceC46460a<CarDetailMessagingCard> {

    /* renamed from: a */
    @NotNull
    public static final C72918b0 f294298a = new C72918b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "cardTitle", "cardDescriptions", OTUXParamsKeys.OT_UX_LINKS, "mark", "illustrationURL", IconElement.JSON_PROPERTY_ICON, "dialog", "analytics");

    /* renamed from: c */
    public static final int f294300c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailMessagingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CarDetailMessagingCard.CardTitle cardTitle = null;
        List listFromJson = null;
        List listFromJson2 = null;
        String strFromJson2 = null;
        CarDetailMessagingCard.IllustrationURL illustrationURL = null;
        CarDetailMessagingCard.Icon icon = null;
        CarDetailMessagingCard.Dialog dialog = null;
        CarDetailMessagingCard.Analytics analytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    cardTitle = (CarDetailMessagingCard.CardTitle) C46463b.m146338b(C46463b.m146339c(C72942d0.f294458a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C72930c0.f294334a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C72990h0.f294640a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    illustrationURL = (CarDetailMessagingCard.IllustrationURL) C46463b.m146338b(C46463b.m146340d(C72978g0.f294594a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    icon = (CarDetailMessagingCard.Icon) C46463b.m146338b(C46463b.m146339c(C72966f0.f294539a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    dialog = (CarDetailMessagingCard.Dialog) C46463b.m146338b(C46463b.m146339c(C72954e0.f294494a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    analytics = (CarDetailMessagingCard.Analytics) C46463b.m146338b(C46463b.m146339c(C72906a0.f294262a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "cardDescriptions");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new CarDetailMessagingCard(strFromJson, cardTitle, listFromJson, listFromJson2, strFromJson2, illustrationURL, icon, dialog, analytics);
                    }
                    C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_LINKS);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailMessagingCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("cardTitle");
        C46463b.m146338b(C46463b.m146339c(C72942d0.f294458a, true)).toJson(writer, customScalarAdapters, value.getCardTitle());
        writer.mo193593r0("cardDescriptions");
        C46463b.m146337a(C46463b.m146339c(C72930c0.f294334a, true)).toJson(writer, customScalarAdapters, value.m230740b());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146337a(C46463b.m146339c(C72990h0.f294640a, true)).toJson(writer, customScalarAdapters, value.m230745g());
        writer.mo193593r0("mark");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getMark());
        writer.mo193593r0("illustrationURL");
        C46463b.m146338b(C46463b.m146340d(C72978g0.f294594a, false, 1, null)).toJson(writer, customScalarAdapters, value.getIllustrationURL());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C72966f0.f294539a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("dialog");
        C46463b.m146338b(C46463b.m146339c(C72954e0.f294494a, true)).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C72906a0.f294262a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
    }
}
