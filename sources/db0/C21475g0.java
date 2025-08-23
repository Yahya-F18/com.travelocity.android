package db0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import db0.TripsUIScheduleItemCard;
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

/* compiled from: TripsUIScheduleItemCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldb0/g0;", "Lma/a;", "Ldb0/x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldb0/x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldb0/x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db0.g0 */
/* loaded from: classes16.dex */
public final class C21475g0 implements InterfaceC46460a<TripsUIScheduleItemCard> {

    /* renamed from: a */
    @NotNull
    public static final C21475g0 f74138a = new C21475g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("background", "badge", "clickstreamAnalytics", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "logo", "media", "primary", "rating", "scheduleItemAction", "secondaries", "trailingButton");

    /* renamed from: c */
    public static final int f74140c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIScheduleItemCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsUIScheduleItemCard.Badge badge = null;
        TripsUIScheduleItemCard.ClickstreamAnalytics clickstreamAnalytics = null;
        String strFromJson2 = null;
        TripsUIScheduleItemCard.Logo logo = null;
        TripsUIScheduleItemCard.Media media = null;
        String strFromJson3 = null;
        TripsUIScheduleItemCard.Rating rating = null;
        TripsUIScheduleItemCard.ScheduleItemAction scheduleItemAction = null;
        List listFromJson = null;
        TripsUIScheduleItemCard.TrailingButton trailingButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    badge = (TripsUIScheduleItemCard.Badge) C46463b.m146339c(C21526y.f74343a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    clickstreamAnalytics = (TripsUIScheduleItemCard.ClickstreamAnalytics) C46463b.m146338b(C46463b.m146339c(C21528z.f74347a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    logo = (TripsUIScheduleItemCard.Logo) C46463b.m146338b(C46463b.m146339c(C21457a0.f74058a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    media = (TripsUIScheduleItemCard.Media) C46463b.m146338b(C46463b.m146339c(C21460b0.f74069a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    rating = (TripsUIScheduleItemCard.Rating) C46463b.m146338b(C46463b.m146339c(C21463c0.f74077a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    scheduleItemAction = (TripsUIScheduleItemCard.ScheduleItemAction) C46463b.m146338b(C46463b.m146339c(C21466d0.f74086a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C21469e0.f74120a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    trailingButton = (TripsUIScheduleItemCard.TrailingButton) C46463b.m146338b(C46463b.m146339c(C21472f0.f74129a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "background");
                        throw new KotlinNothingValueException();
                    }
                    if (badge == null) {
                        C46471f.m146418a(reader, "badge");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new TripsUIScheduleItemCard(strFromJson, badge, clickstreamAnalytics, strFromJson2, logo, media, strFromJson3, rating, scheduleItemAction, listFromJson, trailingButton);
                    }
                    C46471f.m146418a(reader, "secondaries");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIScheduleItemCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("background");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("badge");
        C46463b.m146339c(C21526y.f74343a, true).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C21528z.f74347a, true)).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C21457a0.f74058a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C21460b0.f74069a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("primary");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146339c(C21463c0.f74077a, true)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("scheduleItemAction");
        C46463b.m146338b(C46463b.m146339c(C21466d0.f74086a, true)).toJson(writer, customScalarAdapters, value.getScheduleItemAction());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C21469e0.f74120a, true)).toJson(writer, customScalarAdapters, value.m63223j());
        writer.mo193593r0("trailingButton");
        C46463b.m146338b(C46463b.m146339c(C21472f0.f74129a, true)).toJson(writer, customScalarAdapters, value.getTrailingButton());
    }
}
