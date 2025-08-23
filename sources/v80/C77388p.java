package v80;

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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import v80.TripsUILocationSelectorGroup;

/* compiled from: TripsUILocationSelectorGroupImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lv80/p;", "Lma/a;", "Lv80/k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lv80/k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lv80/k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v80.p */
/* loaded from: classes16.dex */
public final class C77388p implements InterfaceC46460a<TripsUILocationSelectorGroup> {

    /* renamed from: a */
    @NotNull
    public static final C77388p f314426a = new C77388p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "dropoffLocationSelector", "pickupLocationSelector", "swapperButton");

    /* renamed from: c */
    public static final int f314428c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUILocationSelectorGroup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUILocationSelectorGroup.Analytics analytics = null;
        TripsUILocationSelectorGroup.DropoffLocationSelector dropoffLocationSelector = null;
        TripsUILocationSelectorGroup.PickupLocationSelector pickupLocationSelector = null;
        TripsUILocationSelectorGroup.SwapperButton swapperButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (TripsUILocationSelectorGroup.Analytics) C46463b.m146339c(C77380l.f314400a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dropoffLocationSelector = (TripsUILocationSelectorGroup.DropoffLocationSelector) C46463b.m146339c(C77382m.f314406a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                pickupLocationSelector = (TripsUILocationSelectorGroup.PickupLocationSelector) C46463b.m146339c(C77384n.f314412a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                swapperButton = (TripsUILocationSelectorGroup.SwapperButton) C46463b.m146339c(C77386o.f314420a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (dropoffLocationSelector == null) {
            C46471f.m146418a(reader, "dropoffLocationSelector");
            throw new KotlinNothingValueException();
        }
        if (pickupLocationSelector == null) {
            C46471f.m146418a(reader, "pickupLocationSelector");
            throw new KotlinNothingValueException();
        }
        if (swapperButton != null) {
            return new TripsUILocationSelectorGroup(analytics, dropoffLocationSelector, pickupLocationSelector, swapperButton);
        }
        C46471f.m146418a(reader, "swapperButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUILocationSelectorGroup value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C77380l.f314400a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("dropoffLocationSelector");
        C46463b.m146339c(C77382m.f314406a, true).toJson(writer, customScalarAdapters, value.getDropoffLocationSelector());
        writer.mo193593r0("pickupLocationSelector");
        C46463b.m146339c(C77384n.f314412a, true).toJson(writer, customScalarAdapters, value.getPickupLocationSelector());
        writer.mo193593r0("swapperButton");
        C46463b.m146339c(C77386o.f314420a, true).toJson(writer, customScalarAdapters, value.getSwapperButton());
    }
}
