package y40;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import y40.TripsVAInitAction;

/* compiled from: TripsVAInitActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ly40/q0;", "Lma/a;", "Ly40/k0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ly40/k0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ly40/k0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y40.q0 */
/* loaded from: classes16.dex */
public final class C84813q0 implements InterfaceC46460a<TripsVAInitAction> {

    /* renamed from: a */
    @NotNull
    public static final C84813q0 f349286a = new C84813q0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, "applicationName", "analytics", "clientOverrides", "accessibilityVA", "clickstreamAnalytics");

    /* renamed from: c */
    public static final int f349288c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsVAInitAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        TripsVAInitAction.Analytics analytics = null;
        TripsVAInitAction.ClientOverrides clientOverrides = null;
        String strFromJson3 = null;
        TripsVAInitAction.ClickstreamAnalytics clickstreamAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                analytics = (TripsVAInitAction.Analytics) C46463b.m146339c(C84803l0.f349249a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                clientOverrides = (TripsVAInitAction.ClientOverrides) C46463b.m146338b(C46463b.m146340d(C84807n0.f349268a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                clickstreamAnalytics = (TripsVAInitAction.ClickstreamAnalytics) C46463b.m146339c(C84805m0.f349255a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 == null) {
            C46471f.m146418a(reader, "accessibilityVA");
            throw new KotlinNothingValueException();
        }
        if (clickstreamAnalytics != null) {
            return new TripsVAInitAction(strFromJson, strFromJson2, analytics, clientOverrides, strFromJson3, clickstreamAnalytics);
        }
        C46471f.m146418a(reader, "clickstreamAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsVAInitAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("applicationName");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getApplicationName());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C84803l0.f349249a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("clientOverrides");
        C46463b.m146338b(C46463b.m146340d(C84807n0.f349268a, false, 1, null)).toJson(writer, customScalarAdapters, value.getClientOverrides());
        writer.mo193593r0("accessibilityVA");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibilityVA());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146339c(C84805m0.f349255a, true).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
    }
}
