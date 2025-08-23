package w70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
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
import w70.TripCustomerSupportSuccessResponse;

/* compiled from: TripCustomerSupportSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lw70/o;", "Lma/a;", "Lw70/j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lw70/j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lw70/j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w70.o */
/* loaded from: classes16.dex */
public final class C78959o implements InterfaceC46460a<TripCustomerSupportSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C78959o f324034a = new C78959o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "secondaries", "content", "impressionAnalytics", "customerSupportAccessibility", TabsElement.JSON_PROPERTY_DIVIDER);

    /* renamed from: c */
    public static final int f324036c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripCustomerSupportSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        TripCustomerSupportSuccessResponse.Content content = null;
        TripCustomerSupportSuccessResponse.ImpressionAnalytics impressionAnalytics = null;
        String strFromJson2 = null;
        TripCustomerSupportSuccessResponse.Divider divider = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C78958n.f324031a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                content = (TripCustomerSupportSuccessResponse.Content) C46463b.m146339c(C78955k.f324022a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                impressionAnalytics = (TripCustomerSupportSuccessResponse.ImpressionAnalytics) C46463b.m146339c(C78957m.f324028a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                divider = (TripCustomerSupportSuccessResponse.Divider) C46463b.m146338b(C46463b.m146339c(C78956l.f324025a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "secondaries");
            throw new KotlinNothingValueException();
        }
        if (content == null) {
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }
        if (impressionAnalytics != null) {
            return new TripCustomerSupportSuccessResponse(strFromJson, listFromJson, content, impressionAnalytics, strFromJson2, divider);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripCustomerSupportSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C78958n.f324031a, true)).toJson(writer, customScalarAdapters, value.m247882f());
        writer.mo193593r0("content");
        C46463b.m146339c(C78955k.f324022a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C78957m.f324028a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("customerSupportAccessibility");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getCustomerSupportAccessibility());
        writer.mo193593r0(TabsElement.JSON_PROPERTY_DIVIDER);
        C46463b.m146338b(C46463b.m146339c(C78956l.f324025a, true)).toJson(writer, customScalarAdapters, value.getDivider());
    }
}
