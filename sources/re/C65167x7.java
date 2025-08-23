package re;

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
import re.BookingServicingHeadsUpSuccessFragment;

/* compiled from: BookingServicingHeadsUpSuccessFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/x7;", "Lma/a;", "Lre/w7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/w7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/w7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.x7 */
/* loaded from: classes13.dex */
public final class C65167x7 implements InterfaceC46460a<BookingServicingHeadsUpSuccessFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65167x7 f260988a = new C65167x7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("contents", "elements", "displayAnalytics", "successHeading", "footer");

    /* renamed from: c */
    public static final int f260990c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingHeadsUpSuccessFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        List listFromJson2 = null;
        List listFromJson3 = null;
        BookingServicingHeadsUpSuccessFragment.SuccessHeading successHeading = null;
        BookingServicingHeadsUpSuccessFragment.Footer footer = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C65211y7.f261181a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C64087a8.f255585a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson3 = C46463b.m146337a(C46463b.m146339c(C65260z7.f261438a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                successHeading = (BookingServicingHeadsUpSuccessFragment.SuccessHeading) C46463b.m146339c(C64183c8.f256062a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                footer = (BookingServicingHeadsUpSuccessFragment.Footer) C46463b.m146339c(C64131b8.f255802a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "contents");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 == null) {
            C46471f.m146418a(reader, "elements");
            throw new KotlinNothingValueException();
        }
        if (listFromJson3 == null) {
            C46471f.m146418a(reader, "displayAnalytics");
            throw new KotlinNothingValueException();
        }
        if (successHeading == null) {
            C46471f.m146418a(reader, "successHeading");
            throw new KotlinNothingValueException();
        }
        if (footer != null) {
            return new BookingServicingHeadsUpSuccessFragment(listFromJson, listFromJson2, listFromJson3, successHeading, footer);
        }
        C46471f.m146418a(reader, "footer");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingHeadsUpSuccessFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("contents");
        C46463b.m146337a(C46463b.m146339c(C65211y7.f261181a, true)).toJson(writer, customScalarAdapters, value.m203578a());
        writer.mo193593r0("elements");
        C46463b.m146337a(C46463b.m146339c(C64087a8.f255585a, true)).toJson(writer, customScalarAdapters, value.m203580c());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C65260z7.f261438a, true)).toJson(writer, customScalarAdapters, value.m203579b());
        writer.mo193593r0("successHeading");
        C46463b.m146339c(C64183c8.f256062a, true).toJson(writer, customScalarAdapters, value.getSuccessHeading());
        writer.mo193593r0("footer");
        C46463b.m146339c(C64131b8.f255802a, true).toJson(writer, customScalarAdapters, value.getFooter());
    }
}
