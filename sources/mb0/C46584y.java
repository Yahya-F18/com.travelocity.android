package mb0;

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
import mb0.TripsUIItemCardLinkContextualContent;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIItemCardLinkContextualContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmb0/y;", "Lma/a;", "Lmb0/t;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmb0/t;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmb0/t;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mb0.y */
/* loaded from: classes16.dex */
public final class C46584y implements InterfaceC46460a<TripsUIItemCardLinkContextualContent> {

    /* renamed from: a */
    @NotNull
    public static final C46584y f187194a = new C46584y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "trailingIcon", "linkAction", "leadingGraphic", "clickstreamAnalytics");

    /* renamed from: c */
    public static final int f187196c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemCardLinkContextualContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsUIItemCardLinkContextualContent.TrailingIcon trailingIcon = null;
        TripsUIItemCardLinkContextualContent.LinkAction linkAction = null;
        TripsUIItemCardLinkContextualContent.LeadingGraphic leadingGraphic = null;
        TripsUIItemCardLinkContextualContent.ClickstreamAnalytics clickstreamAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                trailingIcon = (TripsUIItemCardLinkContextualContent.TrailingIcon) C46463b.m146338b(C46463b.m146339c(C46583x.f187191a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                linkAction = (TripsUIItemCardLinkContextualContent.LinkAction) C46463b.m146339c(C46582w.f187188a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                leadingGraphic = (TripsUIItemCardLinkContextualContent.LeadingGraphic) C46463b.m146338b(C46463b.m146339c(C46581v.f187185a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                clickstreamAnalytics = (TripsUIItemCardLinkContextualContent.ClickstreamAnalytics) C46463b.m146339c(C46580u.f187182a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (linkAction == null) {
            C46471f.m146418a(reader, "linkAction");
            throw new KotlinNothingValueException();
        }
        if (clickstreamAnalytics != null) {
            return new TripsUIItemCardLinkContextualContent(strFromJson, trailingIcon, linkAction, leadingGraphic, clickstreamAnalytics);
        }
        C46471f.m146418a(reader, "clickstreamAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemCardLinkContextualContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("trailingIcon");
        C46463b.m146338b(C46463b.m146339c(C46583x.f187191a, true)).toJson(writer, customScalarAdapters, value.getTrailingIcon());
        writer.mo193593r0("linkAction");
        C46463b.m146339c(C46582w.f187188a, true).toJson(writer, customScalarAdapters, value.getLinkAction());
        writer.mo193593r0("leadingGraphic");
        C46463b.m146338b(C46463b.m146339c(C46581v.f187185a, true)).toJson(writer, customScalarAdapters, value.getLeadingGraphic());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146339c(C46580u.f187182a, true).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
    }
}
