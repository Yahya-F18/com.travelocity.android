package re;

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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.OffersInquiryFormBookNowMessaging;

/* compiled from: OffersInquiryFormBookNowMessagingImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/d40;", "Lma/a;", "Lre/z30;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/z30;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/z30;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class d40 implements InterfaceC46460a<OffersInquiryFormBookNowMessaging> {

    /* renamed from: a */
    @NotNull
    public static final d40 f256255a = new d40();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("availabilityMessage", "availabilityMessageSubText", "lodgingPrepareCheckout", "reserveSubText");

    /* renamed from: c */
    public static final int f256257c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OffersInquiryFormBookNowMessaging fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        OffersInquiryFormBookNowMessaging.AvailabilityMessage availabilityMessage = null;
        OffersInquiryFormBookNowMessaging.AvailabilityMessageSubText availabilityMessageSubText = null;
        OffersInquiryFormBookNowMessaging.LodgingPrepareCheckout lodgingPrepareCheckout = null;
        OffersInquiryFormBookNowMessaging.ReserveSubText reserveSubText = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                availabilityMessage = (OffersInquiryFormBookNowMessaging.AvailabilityMessage) C46463b.m146339c(a40.f255564a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                availabilityMessageSubText = (OffersInquiryFormBookNowMessaging.AvailabilityMessageSubText) C46463b.m146338b(C46463b.m146339c(b40.f255778a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                lodgingPrepareCheckout = (OffersInquiryFormBookNowMessaging.LodgingPrepareCheckout) C46463b.m146338b(C46463b.m146339c(c40.f256037a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                reserveSubText = (OffersInquiryFormBookNowMessaging.ReserveSubText) C46463b.m146338b(C46463b.m146339c(e40.f256509a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (availabilityMessage != null) {
            return new OffersInquiryFormBookNowMessaging(availabilityMessage, availabilityMessageSubText, lodgingPrepareCheckout, reserveSubText);
        }
        C46471f.m146418a(reader, "availabilityMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OffersInquiryFormBookNowMessaging value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("availabilityMessage");
        C46463b.m146339c(a40.f255564a, true).toJson(writer, customScalarAdapters, value.getAvailabilityMessage());
        writer.mo193593r0("availabilityMessageSubText");
        C46463b.m146338b(C46463b.m146339c(b40.f255778a, true)).toJson(writer, customScalarAdapters, value.getAvailabilityMessageSubText());
        writer.mo193593r0("lodgingPrepareCheckout");
        C46463b.m146338b(C46463b.m146339c(c40.f256037a, true)).toJson(writer, customScalarAdapters, value.getLodgingPrepareCheckout());
        writer.mo193593r0("reserveSubText");
        C46463b.m146338b(C46463b.m146339c(e40.f256509a, true)).toJson(writer, customScalarAdapters, value.getReserveSubText());
    }
}
