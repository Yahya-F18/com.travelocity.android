package s30;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsCustomerNotificationQueryParameters;

/* compiled from: TripsCustomerNotificationQueryParametersImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/l8;", "Lma/a;", "Ls30/j8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/j8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/j8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.l8 */
/* loaded from: classes16.dex */
public final class C67487l8 implements InterfaceC46460a<TripsCustomerNotificationQueryParameters> {

    /* renamed from: a */
    @NotNull
    public static final C67487l8 f270028a = new C67487l8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(CarConstants.KEY_FUNNEL_LOCATION, CarConstants.KEY_LINE_OF_BUSINESS, "notificationLocation", "optionalContext", "xPageID");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsCustomerNotificationQueryParameters fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        TripsCustomerNotificationQueryParameters.OptionalContext optionalContext = null;
        String strFromJson4 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                optionalContext = (TripsCustomerNotificationQueryParameters.OptionalContext) C46463b.m146338b(C46463b.m146339c(C67459k8.f269950a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new TripsCustomerNotificationQueryParameters(strFromJson, strFromJson2, strFromJson3, optionalContext, strFromJson4);
                }
                strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsCustomerNotificationQueryParameters value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CarConstants.KEY_FUNNEL_LOCATION);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getFunnelLocation());
        writer.mo193593r0(CarConstants.KEY_LINE_OF_BUSINESS);
        c46496r0.toJson(writer, customScalarAdapters, value.getLineOfBusiness());
        writer.mo193593r0("notificationLocation");
        c46496r0.toJson(writer, customScalarAdapters, value.getNotificationLocation());
        writer.mo193593r0("optionalContext");
        C46463b.m146338b(C46463b.m146339c(C67459k8.f269950a, true)).toJson(writer, customScalarAdapters, value.getOptionalContext());
        writer.mo193593r0("xPageID");
        c46496r0.toJson(writer, customScalarAdapters, value.getXPageID());
    }
}
