package am;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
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
import p815zl.AndroidLodgingPrepareCheckoutMutation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidLodgingPrepareCheckoutMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lam/c;", "Lma/a;", "Lzl/a$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzl/a$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzl/a$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: am.c */
/* loaded from: classes14.dex */
public final class C1347c implements InterfaceC46460a<AndroidLodgingPrepareCheckoutMutation.PrepareCheckout> {

    /* renamed from: a */
    @NotNull
    public static final C1347c f6760a = new C1347c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(PackagesConstants.PACKAGES_CHECKOUT_URL, "checkoutSessionToken", "checkoutSessionId", "tripId", "checkoutErrorToken", "failureReason");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidLodgingPrepareCheckoutMutation.PrepareCheckout fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String str = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String str2 = null;
        String strFromJson3 = null;
        AndroidLodgingPrepareCheckoutMutation.FailureReason failureReason = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                str2 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new AndroidLodgingPrepareCheckoutMutation.PrepareCheckout(str, strFromJson, strFromJson2, str2, strFromJson3, failureReason);
                }
                failureReason = (AndroidLodgingPrepareCheckoutMutation.FailureReason) C46463b.m146338b(C46463b.m146340d(C1346b.f6758a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidLodgingPrepareCheckoutMutation.PrepareCheckout value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(PackagesConstants.PACKAGES_CHECKOUT_URL);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getCheckoutUrl());
        writer.mo193593r0("checkoutSessionToken");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCheckoutSessionToken());
        writer.mo193593r0("checkoutSessionId");
        c46496r0.toJson(writer, customScalarAdapters, value.getCheckoutSessionId());
        writer.mo193593r0("tripId");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getTripId());
        writer.mo193593r0("checkoutErrorToken");
        c46496r0.toJson(writer, customScalarAdapters, value.getCheckoutErrorToken());
        writer.mo193593r0("failureReason");
        C46463b.m146338b(C46463b.m146340d(C1346b.f6758a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFailureReason());
    }
}
