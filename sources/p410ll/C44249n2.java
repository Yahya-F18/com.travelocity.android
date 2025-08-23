package p410ll;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p410ll.SweepstakesDashboardResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SweepstakesDashboardResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/n2;", "Lma/a;", "Lll/m2$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/m2$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/m2$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.n2 */
/* loaded from: classes13.dex */
public final class C44249n2 implements InterfaceC46460a<SweepstakesDashboardResponse.Action1> {

    /* renamed from: a */
    @NotNull
    public static final C44249n2 f177504a = new C44249n2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("standardBadge", "actionButtonType", "heading", "description", "actionType", "campaignId", "triviaId", "shareText", "rightNavIcon", "uiAction");

    /* renamed from: c */
    public static final int f177506c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SweepstakesDashboardResponse.Action1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SweepstakesDashboardResponse.StandardBadge standardBadge = null;
        SweepstakesDashboardResponse.ActionButtonType actionButtonType = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        SweepstakesDashboardResponse.RightNavIcon rightNavIcon = null;
        SweepstakesDashboardResponse.UiAction uiAction = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    standardBadge = (SweepstakesDashboardResponse.StandardBadge) C46463b.m146338b(C46463b.m146339c(C44256o3.f177525a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    actionButtonType = (SweepstakesDashboardResponse.ActionButtonType) C46463b.m146338b(C46463b.m146339c(C44261p2.f177547a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    rightNavIcon = (SweepstakesDashboardResponse.RightNavIcon) C46463b.m146338b(C46463b.m146339c(C44238l3.f177374a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    uiAction = (SweepstakesDashboardResponse.UiAction) C46463b.m146339c(C44274r3.f177594a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (uiAction != null) {
                        return new SweepstakesDashboardResponse.Action1(standardBadge, actionButtonType, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, rightNavIcon, uiAction);
                    }
                    C46471f.m146418a(reader, "uiAction");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SweepstakesDashboardResponse.Action1 value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("standardBadge");
        C46463b.m146338b(C46463b.m146339c(C44256o3.f177525a, true)).toJson(writer, customScalarAdapters, value.getStandardBadge());
        writer.mo193593r0("actionButtonType");
        C46463b.m146338b(C46463b.m146339c(C44261p2.f177547a, true)).toJson(writer, customScalarAdapters, value.getActionButtonType());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("description");
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("actionType");
        c46496r0.toJson(writer, customScalarAdapters, value.getActionType());
        writer.mo193593r0("campaignId");
        c46496r0.toJson(writer, customScalarAdapters, value.getCampaignId());
        writer.mo193593r0("triviaId");
        c46496r0.toJson(writer, customScalarAdapters, value.getTriviaId());
        writer.mo193593r0("shareText");
        c46496r0.toJson(writer, customScalarAdapters, value.getShareText());
        writer.mo193593r0("rightNavIcon");
        C46463b.m146338b(C46463b.m146339c(C44238l3.f177374a, true)).toJson(writer, customScalarAdapters, value.getRightNavIcon());
        writer.mo193593r0("uiAction");
        C46463b.m146339c(C44274r3.f177594a, true).toJson(writer, customScalarAdapters, value.getUiAction());
    }
}
