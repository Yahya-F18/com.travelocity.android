package w70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import w70.TripCustomerSupportFailureResponse;

/* compiled from: TripCustomerSupportFailureResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lw70/i;", "Lma/a;", "Lw70/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lw70/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lw70/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w70.i */
/* loaded from: classes16.dex */
public final class C78953i implements InterfaceC46460a<TripCustomerSupportFailureResponse> {

    /* renamed from: a */
    @NotNull
    public static final C78953i f324004a = new C78953i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, "customerSupportAccessibility", "refreshButton", "impressionAnalytics", TabsElement.JSON_PROPERTY_DIVIDER);

    /* renamed from: c */
    public static final int f324006c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripCustomerSupportFailureResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        TripCustomerSupportFailureResponse.RefreshButton refreshButton = null;
        TripCustomerSupportFailureResponse.ImpressionAnalytics impressionAnalytics = null;
        TripCustomerSupportFailureResponse.Divider divider = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                refreshButton = (TripCustomerSupportFailureResponse.RefreshButton) C46463b.m146339c(C78952h.f324001a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                impressionAnalytics = (TripCustomerSupportFailureResponse.ImpressionAnalytics) C46463b.m146339c(C78951g.f323998a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                divider = (TripCustomerSupportFailureResponse.Divider) C46463b.m146338b(C46463b.m146339c(C78950f.f323995a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (refreshButton == null) {
            C46471f.m146418a(reader, "refreshButton");
            throw new KotlinNothingValueException();
        }
        if (impressionAnalytics != null) {
            return new TripCustomerSupportFailureResponse(strFromJson, strFromJson2, refreshButton, impressionAnalytics, divider);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripCustomerSupportFailureResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("customerSupportAccessibility");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getCustomerSupportAccessibility());
        writer.mo193593r0("refreshButton");
        C46463b.m146339c(C78952h.f324001a, true).toJson(writer, customScalarAdapters, value.getRefreshButton());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C78951g.f323998a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0(TabsElement.JSON_PROPERTY_DIVIDER);
        C46463b.m146338b(C46463b.m146339c(C78950f.f323995a, true)).toJson(writer, customScalarAdapters, value.getDivider());
    }
}
