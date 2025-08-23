package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.vp4;
import md0.yu3;
import md0.zy4;
import nd0.C54195fv;
import nd0.C54271hx;
import nd0.C54493nz;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsNavigateToViewAction;

/* compiled from: TripsNavigateToViewActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/cg;", "Lma/a;", "Ls30/zf;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/zf;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/zf;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.cg */
/* loaded from: classes16.dex */
public final class C67245cg implements InterfaceC46460a<TripsNavigateToViewAction> {

    /* renamed from: a */
    @NotNull
    public static final C67245cg f269067a = new C67245cg();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("essentialInfoItem", "inviteId", "tripItemId", "tripViewId", "viewFilter", "viewType", "viewUrl", "updateHistory", "displayMode", "clickstreamAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsNavigateToViewAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsNavigateToViewAction.EssentialInfoItem essentialInfoItem = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        TripsNavigateToViewAction.ViewFilter viewFilter = null;
        vp4 vp4VarFromJson = null;
        String str = null;
        zy4 zy4Var = null;
        yu3 yu3VarFromJson = null;
        TripsNavigateToViewAction.ClickstreamAnalytics clickstreamAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    essentialInfoItem = (TripsNavigateToViewAction.EssentialInfoItem) C46463b.m146338b(C46463b.m146340d(C67217bg.f269010a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    viewFilter = (TripsNavigateToViewAction.ViewFilter) C46463b.m146338b(C46463b.m146340d(C67273dg.f269196a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    vp4VarFromJson = C54271hx.f216665a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    zy4Var = (zy4) C46463b.m146338b(C54493nz.f216893a).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    yu3VarFromJson = C54195fv.f216587a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    clickstreamAnalytics = (TripsNavigateToViewAction.ClickstreamAnalytics) C46463b.m146338b(C46463b.m146339c(C67189ag.f268901a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (vp4VarFromJson == null) {
                        C46471f.m146418a(reader, "viewType");
                        throw new KotlinNothingValueException();
                    }
                    if (yu3VarFromJson != null) {
                        return new TripsNavigateToViewAction(essentialInfoItem, strFromJson, strFromJson2, strFromJson3, viewFilter, vp4VarFromJson, str, zy4Var, yu3VarFromJson, clickstreamAnalytics);
                    }
                    C46471f.m146418a(reader, "displayMode");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsNavigateToViewAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("essentialInfoItem");
        C46463b.m146338b(C46463b.m146340d(C67217bg.f269010a, false, 1, null)).toJson(writer, customScalarAdapters, value.getEssentialInfoItem());
        writer.mo193593r0("inviteId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getInviteId());
        writer.mo193593r0("tripItemId");
        c46496r0.toJson(writer, customScalarAdapters, value.getTripItemId());
        writer.mo193593r0("tripViewId");
        c46496r0.toJson(writer, customScalarAdapters, value.getTripViewId());
        writer.mo193593r0("viewFilter");
        C46463b.m146338b(C46463b.m146340d(C67273dg.f269196a, false, 1, null)).toJson(writer, customScalarAdapters, value.getViewFilter());
        writer.mo193593r0("viewType");
        C54271hx.f216665a.toJson(writer, customScalarAdapters, value.getViewType());
        writer.mo193593r0("viewUrl");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getViewUrl());
        writer.mo193593r0("updateHistory");
        C46463b.m146338b(C54493nz.f216893a).toJson(writer, customScalarAdapters, value.getUpdateHistory());
        writer.mo193593r0("displayMode");
        C54195fv.f216587a.toJson(writer, customScalarAdapters, value.getDisplayMode());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C67189ag.f268901a, true)).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
    }
}
