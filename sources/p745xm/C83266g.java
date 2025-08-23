package p745xm;

import com.expedia.bookings.utils.Constants;
import com.expedia.destination.navigation.ScreenKt;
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
import p709wm.DeleteDestinationFromWishlistMutation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DeleteDestinationFromWishlistMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/g;", "Lma/a;", "Lwm/b$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/b$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/b$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.g */
/* loaded from: classes14.dex */
public final class C83266g implements InterfaceC46460a<DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist> {

    /* renamed from: a */
    @NotNull
    public static final C83266g f343552a = new C83266g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "deeplink", "impression", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "toast");

    /* renamed from: c */
    public static final int f343554c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        DeleteDestinationFromWishlistMutation.Impression impression = null;
        String strFromJson3 = null;
        DeleteDestinationFromWishlistMutation.Toast toast = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impression = (DeleteDestinationFromWishlistMutation.Impression) C46463b.m146338b(C46463b.m146339c(C83273h.f343569a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                toast = (DeleteDestinationFromWishlistMutation.Toast) C46463b.m146339c(C83280i.f343587a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (toast != null) {
            return new DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist(strFromJson, strFromJson2, impression, strFromJson3, toast);
        }
        C46471f.m146418a(reader, "toast");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("deeplink");
        c46496r0.toJson(writer, customScalarAdapters, value.getDeeplink());
        writer.mo193593r0("impression");
        C46463b.m146338b(C46463b.m146339c(C83273h.f343569a, true)).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0(ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME);
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceId());
        writer.mo193593r0("toast");
        C46463b.m146339c(C83280i.f343587a, true).toJson(writer, customScalarAdapters, value.getToast());
    }
}
