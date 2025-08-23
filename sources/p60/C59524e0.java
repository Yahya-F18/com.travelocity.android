package p60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import md0.pt0;
import nd0.C54727ua;
import org.jetbrains.annotations.NotNull;
import p60.TripsUIExpandoCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIExpandoCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp60/e0;", "Lma/a;", "Lp60/a0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lp60/a0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lp60/a0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.e0 */
/* loaded from: classes16.dex */
public final class C59524e0 implements InterfaceC46460a<TripsUIExpandoCard> {

    /* renamed from: a */
    @NotNull
    public static final C59524e0 f236478a = new C59524e0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collapseAnalytics", "collapsedLabel", "expandAnalytics", "expandedLabel", "expanded", NotificationMessage.NOTIF_KEY_SUB_TITLE, "triggerPosition", "headingGraphic");

    /* renamed from: c */
    public static final int f236480c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIExpandoCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        TripsUIExpandoCard.CollapseAnalytics collapseAnalytics = null;
        String strFromJson = null;
        TripsUIExpandoCard.ExpandAnalytics expandAnalytics = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        pt0 pt0Var = null;
        TripsUIExpandoCard.HeadingGraphic headingGraphic = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    collapseAnalytics = (TripsUIExpandoCard.CollapseAnalytics) C46463b.m146338b(C46463b.m146339c(C59506b0.f236405a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    expandAnalytics = (TripsUIExpandoCard.ExpandAnalytics) C46463b.m146338b(C46463b.m146339c(C59512c0.f236423a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    pt0Var = (pt0) C46463b.m146338b(C54727ua.f217127a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    headingGraphic = (TripsUIExpandoCard.HeadingGraphic) C46463b.m146338b(C46463b.m146339c(C59518d0.f236447a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "collapsedLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "expandedLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson != null) {
                        return new TripsUIExpandoCard(collapseAnalytics, strFromJson, expandAnalytics, strFromJson2, boolFromJson.booleanValue(), strFromJson3, pt0Var, headingGraphic);
                    }
                    C46471f.m146418a(reader, "expanded");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIExpandoCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collapseAnalytics");
        C46463b.m146338b(C46463b.m146339c(C59506b0.f236405a, true)).toJson(writer, customScalarAdapters, value.getCollapseAnalytics());
        writer.mo193593r0("collapsedLabel");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollapsedLabel());
        writer.mo193593r0("expandAnalytics");
        C46463b.m146338b(C46463b.m146339c(C59512c0.f236423a, true)).toJson(writer, customScalarAdapters, value.getExpandAnalytics());
        writer.mo193593r0("expandedLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExpandedLabel());
        writer.mo193593r0("expanded");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getExpanded()));
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("triggerPosition");
        C46463b.m146338b(C54727ua.f217127a).toJson(writer, customScalarAdapters, value.getTriggerPosition());
        writer.mo193593r0("headingGraphic");
        C46463b.m146338b(C46463b.m146339c(C59518d0.f236447a, true)).toJson(writer, customScalarAdapters, value.getHeadingGraphic());
    }
}
