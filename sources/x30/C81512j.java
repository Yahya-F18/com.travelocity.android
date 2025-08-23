package x30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x30.DealsTrackingView;

/* compiled from: DealsTrackingViewImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx30/j;", "Lma/a;", "Lx30/g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx30/g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx30/g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x30.j */
/* loaded from: classes16.dex */
public final class C81512j implements InterfaceC46460a<DealsTrackingView> {

    /* renamed from: a */
    @NotNull
    public static final C81512j f336950a = new C81512j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("graphic", "insightsToggle", "insightsToast", "actionContainer", "contentContainer", "toggleErrorId");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DealsTrackingView fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DealsTrackingView.Graphic graphic = null;
        DealsTrackingView.InsightsToggle insightsToggle = null;
        DealsTrackingView.InsightsToast insightsToast = null;
        DealsTrackingView.ActionContainer actionContainer = null;
        List list = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                graphic = (DealsTrackingView.Graphic) C46463b.m146338b(C46463b.m146339c(C81514k.f336963a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                insightsToggle = (DealsTrackingView.InsightsToggle) C46463b.m146338b(C46463b.m146339c(C81518m.f336971a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                insightsToast = (DealsTrackingView.InsightsToast) C46463b.m146338b(C46463b.m146340d(C81516l.f336967a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                actionContainer = (DealsTrackingView.ActionContainer) C46463b.m146338b(C46463b.m146339c(C81508h.f336942a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C81510i.f336946a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new DealsTrackingView(graphic, insightsToggle, insightsToast, actionContainer, list, strFromJson);
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DealsTrackingView value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C81514k.f336963a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("insightsToggle");
        C46463b.m146338b(C46463b.m146339c(C81518m.f336971a, true)).toJson(writer, customScalarAdapters, value.getInsightsToggle());
        writer.mo193593r0("insightsToast");
        C46463b.m146338b(C46463b.m146340d(C81516l.f336967a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInsightsToast());
        writer.mo193593r0("actionContainer");
        C46463b.m146338b(C46463b.m146339c(C81508h.f336942a, true)).toJson(writer, customScalarAdapters, value.getActionContainer());
        writer.mo193593r0("contentContainer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C81510i.f336946a, true))).toJson(writer, customScalarAdapters, value.m258090b());
        writer.mo193593r0("toggleErrorId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getToggleErrorId());
    }
}
