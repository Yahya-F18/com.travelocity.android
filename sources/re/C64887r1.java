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
import re.BookingServicingCardFragment;

/* compiled from: BookingServicingCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/r1;", "Lma/a;", "Lre/q1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/q1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/q1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.r1 */
/* loaded from: classes13.dex */
public final class C64887r1 implements InterfaceC46460a<BookingServicingCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64887r1 f259551a = new C64887r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "graphic", "content", "callToAction", "displayAnalytics");

    /* renamed from: c */
    public static final int f259553c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        BookingServicingCardFragment.Graphic graphic = null;
        List listFromJson = null;
        BookingServicingCardFragment.CallToAction callToAction = null;
        BookingServicingCardFragment.DisplayAnalytics displayAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                graphic = (BookingServicingCardFragment.Graphic) C46463b.m146338b(C46463b.m146339c(C65065v1.f260455a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C64982t1.f260002a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                callToAction = (BookingServicingCardFragment.CallToAction) C46463b.m146338b(C46463b.m146339c(C64931s1.f259753a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                displayAnalytics = (BookingServicingCardFragment.DisplayAnalytics) C46463b.m146338b(C46463b.m146339c(C65020u1.f260237a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new BookingServicingCardFragment(strFromJson, graphic, listFromJson, callToAction, displayAnalytics);
        }
        C46471f.m146418a(reader, "content");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingCardFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C65065v1.f260455a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("content");
        C46463b.m146337a(C46463b.m146339c(C64982t1.f260002a, true)).toJson(writer, customScalarAdapters, value.m202417b());
        writer.mo193593r0("callToAction");
        C46463b.m146338b(C46463b.m146339c(C64931s1.f259753a, true)).toJson(writer, customScalarAdapters, value.getCallToAction());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146339c(C65020u1.f260237a, true)).toJson(writer, customScalarAdapters, value.getDisplayAnalytics());
    }
}
