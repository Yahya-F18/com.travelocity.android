package p060ce;

import be.ApplyCouponMutation;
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

/* compiled from: ApplyCouponMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lce/a;", "Lma/a;", "Lbe/a$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lbe/a$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lbe/a$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ce.a */
/* loaded from: classes12.dex */
public final class C7996a implements InterfaceC46460a<ApplyCouponMutation.ApplyCoupon> {

    /* renamed from: a */
    @NotNull
    public static final C7996a f41220a = new C7996a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("confirmationMessage", "couponDetail", "couponErrorBanner", "signals", "serverSignals");

    /* renamed from: c */
    public static final int f41222c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ApplyCouponMutation.ApplyCoupon fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ApplyCouponMutation.CouponDetail couponDetail = null;
        ApplyCouponMutation.CouponErrorBanner couponErrorBanner = null;
        List listFromJson = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                couponDetail = (ApplyCouponMutation.CouponDetail) C46463b.m146338b(C46463b.m146339c(C7997b.f41223a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                couponErrorBanner = (ApplyCouponMutation.CouponErrorBanner) C46463b.m146338b(C46463b.m146340d(C7998c.f41226a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C8001f.f41235a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C8000e.f41232a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "signals");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new ApplyCouponMutation.ApplyCoupon(strFromJson, couponDetail, couponErrorBanner, listFromJson, listFromJson2);
        }
        C46471f.m146418a(reader, "serverSignals");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ApplyCouponMutation.ApplyCoupon value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("confirmationMessage");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getConfirmationMessage());
        writer.mo193593r0("couponDetail");
        C46463b.m146338b(C46463b.m146339c(C7997b.f41223a, true)).toJson(writer, customScalarAdapters, value.getCouponDetail());
        writer.mo193593r0("couponErrorBanner");
        C46463b.m146338b(C46463b.m146340d(C7998c.f41226a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCouponErrorBanner());
        writer.mo193593r0("signals");
        C46463b.m146337a(C46463b.m146339c(C8001f.f41235a, true)).toJson(writer, customScalarAdapters, value.m27922e());
        writer.mo193593r0("serverSignals");
        C46463b.m146337a(C46463b.m146339c(C8000e.f41232a, true)).toJson(writer, customScalarAdapters, value.m27921d());
    }
}
