package sy;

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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PriceInsightExpandoCard;

/* compiled from: PriceInsightExpandoCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/md;", "Lma/a;", "Lsy/jd;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/jd;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/jd;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.md */
/* loaded from: classes15.dex */
public final class C70694md implements InterfaceC46460a<PriceInsightExpandoCard> {

    /* renamed from: a */
    @NotNull
    public static final C70694md f283217a = new C70694md();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collapseAnalytics", "collapsedLabel", "expandAnalytics", "expandedLabel", "expanded", NotificationMessage.NOTIF_KEY_SUB_TITLE);

    /* renamed from: c */
    public static final int f283219c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PriceInsightExpandoCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        PriceInsightExpandoCard.CollapseAnalytics collapseAnalytics = null;
        String strFromJson = null;
        PriceInsightExpandoCard.ExpandAnalytics expandAnalytics = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                collapseAnalytics = (PriceInsightExpandoCard.CollapseAnalytics) C46463b.m146338b(C46463b.m146339c(C70620kd.f282991a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                expandAnalytics = (PriceInsightExpandoCard.ExpandAnalytics) C46463b.m146338b(C46463b.m146339c(C70657ld.f283115a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "collapsedLabel");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "expandedLabel");
            throw new KotlinNothingValueException();
        }
        if (boolFromJson != null) {
            return new PriceInsightExpandoCard(collapseAnalytics, strFromJson, expandAnalytics, strFromJson2, boolFromJson.booleanValue(), strFromJson3);
        }
        C46471f.m146418a(reader, "expanded");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PriceInsightExpandoCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collapseAnalytics");
        C46463b.m146338b(C46463b.m146339c(C70620kd.f282991a, true)).toJson(writer, customScalarAdapters, value.getCollapseAnalytics());
        writer.mo193593r0("collapsedLabel");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollapsedLabel());
        writer.mo193593r0("expandAnalytics");
        C46463b.m146338b(C46463b.m146339c(C70657ld.f283115a, true)).toJson(writer, customScalarAdapters, value.getExpandAnalytics());
        writer.mo193593r0("expandedLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExpandedLabel());
        writer.mo193593r0("expanded");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getExpanded()));
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSubtitle());
    }
}
