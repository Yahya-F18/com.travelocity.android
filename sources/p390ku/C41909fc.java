package p390ku;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.m53;
import nd0.C54854xq;
import org.jetbrains.annotations.NotNull;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UpfunnelInsurtechSetResidencyActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/fc;", "Lma/a;", "Lku/cc;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/cc;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/cc;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.fc */
/* loaded from: classes15.dex */
public final class C41909fc implements InterfaceC46460a<UpfunnelInsurtechSetResidencyAction> {

    /* renamed from: a */
    @NotNull
    public static final C41909fc f166390a = new C41909fc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "egClickStreamAnalytics", "residencyState", "value");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpfunnelInsurtechSetResidencyAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        UpfunnelInsurtechSetResidencyAction.Analytics analytics = null;
        List list = null;
        m53 m53Var = null;
        UpfunnelInsurtechSetResidencyAction.Value value = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                analytics = (UpfunnelInsurtechSetResidencyAction.Analytics) C46463b.m146338b(C46463b.m146339c(C41881dc.f166276a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C41895ec.f166349a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                m53Var = (m53) C46463b.m146338b(C54854xq.f217254a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new UpfunnelInsurtechSetResidencyAction(strFromJson, analytics, list, m53Var, value);
                }
                value = (UpfunnelInsurtechSetResidencyAction.Value) C46463b.m146338b(C46463b.m146340d(C41923gc.f166451a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UpfunnelInsurtechSetResidencyAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C41881dc.f166276a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("egClickStreamAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C41895ec.f166349a, true))).toJson(writer, customScalarAdapters, value.m131816c());
        writer.mo193593r0("residencyState");
        C46463b.m146338b(C54854xq.f217254a).toJson(writer, customScalarAdapters, value.getResidencyState());
        writer.mo193593r0("value");
        C46463b.m146338b(C46463b.m146340d(C41923gc.f166451a, false, 1, null)).toJson(writer, customScalarAdapters, value.getValue());
    }
}
