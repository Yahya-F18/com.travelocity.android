package re;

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
import re.OffersInquiryFormLayout;

/* compiled from: OffersInquiryFormLayoutImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/t40;", "Lma/a;", "Lre/n40;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/n40;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/n40;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class t40 implements InterfaceC46460a<OffersInquiryFormLayout> {

    /* renamed from: a */
    @NotNull
    public static final t40 f260028a = new t40();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", "analytics", "submitButton", "formInput", "disclaimer", "bookNowMessaging", "datePicker", "footer");

    /* renamed from: c */
    public static final int f260030c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OffersInquiryFormLayout fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        OffersInquiryFormLayout.Analytics analytics = null;
        OffersInquiryFormLayout.SubmitButton submitButton = null;
        List list = null;
        List list2 = null;
        OffersInquiryFormLayout.BookNowMessaging bookNowMessaging = null;
        OffersInquiryFormLayout.DatePicker datePicker = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (OffersInquiryFormLayout.Analytics) C46463b.m146338b(C46463b.m146339c(o40.f258837a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    submitButton = (OffersInquiryFormLayout.SubmitButton) C46463b.m146338b(C46463b.m146339c(u40.f260272a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(s40.f259780a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(r40.f259578a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bookNowMessaging = (OffersInquiryFormLayout.BookNowMessaging) C46463b.m146338b(C46463b.m146339c(p40.f259114a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    datePicker = (OffersInquiryFormLayout.DatePicker) C46463b.m146338b(C46463b.m146339c(q40.f259367a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new OffersInquiryFormLayout(strFromJson, analytics, submitButton, list, list2, bookNowMessaging, datePicker, strFromJson2);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OffersInquiryFormLayout value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(o40.f258837a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("submitButton");
        C46463b.m146338b(C46463b.m146339c(u40.f260272a, true)).toJson(writer, customScalarAdapters, value.getSubmitButton());
        writer.mo193593r0("formInput");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(s40.f259780a, true))).toJson(writer, customScalarAdapters, value.m201788f());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(r40.f259578a, true))).toJson(writer, customScalarAdapters, value.m201786d());
        writer.mo193593r0("bookNowMessaging");
        C46463b.m146338b(C46463b.m146339c(p40.f259114a, true)).toJson(writer, customScalarAdapters, value.getBookNowMessaging());
        writer.mo193593r0("datePicker");
        C46463b.m146338b(C46463b.m146339c(q40.f259367a, true)).toJson(writer, customScalarAdapters, value.getDatePicker());
        writer.mo193593r0("footer");
        c46496r0.toJson(writer, customScalarAdapters, value.getFooter());
    }
}
