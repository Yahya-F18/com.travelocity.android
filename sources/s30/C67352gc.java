package s30;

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
import ma.InterfaceC46460a;
import md0.e24;
import nd0.C54233gw;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsIconToggle;

/* compiled from: TripsIconToggleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/gc;", "Lma/a;", "Ls30/bc;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/bc;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/bc;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.gc */
/* loaded from: classes16.dex */
public final class C67352gc implements InterfaceC46460a<TripsIconToggle> {

    /* renamed from: a */
    @NotNull
    public static final C67352gc f269571a = new C67352gc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("disabledIcon", "enabledIcon", "initialStatus", "signal", "impressionAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsIconToggle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsIconToggle.DisabledIcon disabledIcon = null;
        TripsIconToggle.EnabledIcon enabledIcon = null;
        e24 e24VarFromJson = null;
        TripsIconToggle.Signal signal = null;
        TripsIconToggle.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                disabledIcon = (TripsIconToggle.DisabledIcon) C46463b.m146338b(C46463b.m146339c(C67241cc.f269059a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                enabledIcon = (TripsIconToggle.EnabledIcon) C46463b.m146338b(C46463b.m146339c(C67269dc.f269179a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                e24VarFromJson = C54233gw.f216626a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                signal = (TripsIconToggle.Signal) C46463b.m146338b(C46463b.m146339c(C67324fc.f269398a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                impressionAnalytics = (TripsIconToggle.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C67296ec.f269265a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (e24VarFromJson != null) {
            return new TripsIconToggle(disabledIcon, enabledIcon, e24VarFromJson, signal, impressionAnalytics);
        }
        C46471f.m146418a(reader, "initialStatus");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsIconToggle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("disabledIcon");
        C46463b.m146338b(C46463b.m146339c(C67241cc.f269059a, true)).toJson(writer, customScalarAdapters, value.getDisabledIcon());
        writer.mo193593r0("enabledIcon");
        C46463b.m146338b(C46463b.m146339c(C67269dc.f269179a, true)).toJson(writer, customScalarAdapters, value.getEnabledIcon());
        writer.mo193593r0("initialStatus");
        C54233gw.f216626a.toJson(writer, customScalarAdapters, value.getInitialStatus());
        writer.mo193593r0("signal");
        C46463b.m146338b(C46463b.m146339c(C67324fc.f269398a, true)).toJson(writer, customScalarAdapters, value.getSignal());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C67296ec.f269265a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
