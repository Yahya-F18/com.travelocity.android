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
import ma.InterfaceC46460a;
import md0.xz3;
import nd0.C54711tv;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsView;

/* compiled from: TripsViewImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/eq;", "Lma/a;", "Ls30/ip;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/ip;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/ip;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.eq */
/* loaded from: classes16.dex */
public final class C67310eq implements InterfaceC46460a<TripsView> {

    /* renamed from: a */
    @NotNull
    public static final C67310eq f269324a = new C67310eq();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", "elements", "floatingActionButton", "tripFloatingActionButtons", "customerNotifications", "customerNotificationBanner", "toast", "status", "prefetchOperations", "tripsSideEffects");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsView fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsView.Header header = null;
        List listFromJson = null;
        TripsView.FloatingActionButton floatingActionButton = null;
        List list = null;
        TripsView.CustomerNotifications customerNotifications = null;
        TripsView.CustomerNotificationBanner customerNotificationBanner = null;
        TripsView.Toast toast = null;
        xz3 xz3Var = null;
        List list2 = null;
        List list3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    header = (TripsView.Header) C46463b.m146338b(C46463b.m146339c(C67882zp.f271409a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C67828xp.f271231a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    floatingActionButton = (TripsView.FloatingActionButton) C46463b.m146338b(C46463b.m146339c(C67855yp.f271298a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67255cq.f269113a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    customerNotifications = (TripsView.CustomerNotifications) C46463b.m146338b(C46463b.m146339c(C67801wp.f271161a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    customerNotificationBanner = (TripsView.CustomerNotificationBanner) C46463b.m146338b(C46463b.m146339c(C67774vp.f271070a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    toast = (TripsView.Toast) C46463b.m146338b(C46463b.m146339c(C67227bq.f269030a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    xz3Var = (xz3) C46463b.m146338b(C54711tv.f217111a).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67199aq.f268930a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67282dq.f269214a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new TripsView(header, listFromJson, floatingActionButton, list, customerNotifications, customerNotificationBanner, toast, xz3Var, list2, list3);
                    }
                    C46471f.m146418a(reader, "elements");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsView value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C67882zp.f271409a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("elements");
        C46463b.m146337a(C46463b.m146339c(C67828xp.f271231a, true)).toJson(writer, customScalarAdapters, value.m211534c());
        writer.mo193593r0("floatingActionButton");
        C46463b.m146338b(C46463b.m146339c(C67855yp.f271298a, true)).toJson(writer, customScalarAdapters, value.getFloatingActionButton());
        writer.mo193593r0("tripFloatingActionButtons");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67255cq.f269113a, true))).toJson(writer, customScalarAdapters, value.m211540i());
        writer.mo193593r0("customerNotifications");
        C46463b.m146338b(C46463b.m146339c(C67801wp.f271161a, true)).toJson(writer, customScalarAdapters, value.getCustomerNotifications());
        writer.mo193593r0("customerNotificationBanner");
        C46463b.m146338b(C46463b.m146339c(C67774vp.f271070a, true)).toJson(writer, customScalarAdapters, value.getCustomerNotificationBanner());
        writer.mo193593r0("toast");
        C46463b.m146338b(C46463b.m146339c(C67227bq.f269030a, true)).toJson(writer, customScalarAdapters, value.getToast());
        writer.mo193593r0("status");
        C46463b.m146338b(C54711tv.f217111a).toJson(writer, customScalarAdapters, value.getStatus());
        writer.mo193593r0("prefetchOperations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67199aq.f268930a, true))).toJson(writer, customScalarAdapters, value.m211537f());
        writer.mo193593r0("tripsSideEffects");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67282dq.f269214a, true))).toJson(writer, customScalarAdapters, value.m211541j());
    }
}
