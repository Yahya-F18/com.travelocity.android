package p415lq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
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
import p415lq.FlightsFareChoiceInformation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsFareChoiceInformationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/i6;", "Lma/a;", "Llq/c6$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/c6$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/c6$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.i6 */
/* loaded from: classes14.dex */
public final class C44716i6 implements InterfaceC46460a<FlightsFareChoiceInformation.ChangeCancellationMessages> {

    /* renamed from: a */
    @NotNull
    public static final C44716i6 f179700a = new C44716i6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", C20312i.f69494e, "displayAction", "displayAnalytics", "onViewedAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsFareChoiceInformation.ChangeCancellationMessages fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        FlightsFareChoiceInformation.DisplayAction displayAction = null;
        FlightsFareChoiceInformation.DisplayAnalytics1 displayAnalytics1 = null;
        FlightsFareChoiceInformation.OnViewedAnalytics onViewedAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C44597c7.f179252a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                displayAction = (FlightsFareChoiceInformation.DisplayAction) C46463b.m146338b(C46463b.m146339c(C44795m6.f179983a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                displayAnalytics1 = (FlightsFareChoiceInformation.DisplayAnalytics1) C46463b.m146338b(C46463b.m146339c(C44815n6.f180037a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                onViewedAnalytics = (FlightsFareChoiceInformation.OnViewedAnalytics) C46463b.m146338b(C46463b.m146339c(C44617d7.f179315a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new FlightsFareChoiceInformation.ChangeCancellationMessages(strFromJson, listFromJson, displayAction, displayAnalytics1, onViewedAnalytics);
        }
        C46471f.m146418a(reader, C20312i.f69494e);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsFareChoiceInformation.ChangeCancellationMessages value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(C20312i.f69494e);
        C46463b.m146337a(C46463b.m146340d(C44597c7.f179252a, false, 1, null)).toJson(writer, customScalarAdapters, value.m140425d());
        writer.mo193593r0("displayAction");
        C46463b.m146338b(C46463b.m146339c(C44795m6.f179983a, true)).toJson(writer, customScalarAdapters, value.getDisplayAction());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44815n6.f180037a, true)).toJson(writer, customScalarAdapters, value.getDisplayAnalytics());
        writer.mo193593r0("onViewedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44617d7.f179315a, true)).toJson(writer, customScalarAdapters, value.getOnViewedAnalytics());
    }
}
