package sy;

import com.expedia.bookings.utils.Constants;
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
import md0.y13;
import nd0.C54007aq;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.RatePlan;

/* compiled from: RatePlanImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/cu;", "Lma/a;", "Lsy/qt$l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/qt$l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/qt$l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.cu */
/* loaded from: classes15.dex */
public final class C70338cu implements InterfaceC46460a<RatePlan.PaymentPolicy> {

    /* renamed from: a */
    @NotNull
    public static final C70338cu f281792a = new C70338cu();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, "heading", "descriptionsV2", "paymentReassuranceMessage");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RatePlan.PaymentPolicy fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        y13 y13VarFromJson = null;
        String strFromJson = null;
        List listFromJson = null;
        RatePlan.PaymentReassuranceMessage paymentReassuranceMessage = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                y13VarFromJson = C54007aq.f216394a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C71006ut.f284641a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                paymentReassuranceMessage = (RatePlan.PaymentReassuranceMessage) C46463b.m146338b(C46463b.m146339c(C70412eu.f282043a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (y13VarFromJson == null) {
            C46471f.m146418a(reader, Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY);
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new RatePlan.PaymentPolicy(y13VarFromJson, strFromJson, listFromJson, paymentReassuranceMessage);
        }
        C46471f.m146418a(reader, "descriptionsV2");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull RatePlan.PaymentPolicy value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY);
        C54007aq.f216394a.toJson(writer, customScalarAdapters, value.getPaymentType());
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("descriptionsV2");
        C46463b.m146337a(C46463b.m146339c(C71006ut.f284641a, true)).toJson(writer, customScalarAdapters, value.m221678a());
        writer.mo193593r0("paymentReassuranceMessage");
        C46463b.m146338b(C46463b.m146339c(C70412eu.f282043a, true)).toJson(writer, customScalarAdapters, value.getPaymentReassuranceMessage());
    }
}
