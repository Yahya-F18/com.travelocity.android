package p714wr;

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
import p714wr.FlightsFaresScrollAnalytics;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsFaresScrollAnalyticsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/e8;", "Lma/a;", "Lwr/d8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/d8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/d8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.e8 */
/* loaded from: classes14.dex */
public final class C80349e8 implements InterfaceC46460a<FlightsFaresScrollAnalytics> {

    /* renamed from: a */
    @NotNull
    public static final C80349e8 f332270a = new C80349e8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("scrollDown", "scrollDownButtonClick", "scrollLeft", "scrollRight", "scrollUp");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsFaresScrollAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsFaresScrollAnalytics.ScrollDown scrollDown = null;
        List list = null;
        FlightsFaresScrollAnalytics.ScrollLeft scrollLeft = null;
        FlightsFaresScrollAnalytics.ScrollRight scrollRight = null;
        FlightsFaresScrollAnalytics.ScrollUp scrollUp = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                scrollDown = (FlightsFaresScrollAnalytics.ScrollDown) C46463b.m146339c(C80370f8.f332381a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80391g8.f332437a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                scrollLeft = (FlightsFaresScrollAnalytics.ScrollLeft) C46463b.m146339c(C80412h8.f332532a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                scrollRight = (FlightsFaresScrollAnalytics.ScrollRight) C46463b.m146339c(C80433i8.f332604a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                scrollUp = (FlightsFaresScrollAnalytics.ScrollUp) C46463b.m146339c(C80453j8.f332657a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (scrollDown == null) {
            C46471f.m146418a(reader, "scrollDown");
            throw new KotlinNothingValueException();
        }
        if (scrollLeft == null) {
            C46471f.m146418a(reader, "scrollLeft");
            throw new KotlinNothingValueException();
        }
        if (scrollRight == null) {
            C46471f.m146418a(reader, "scrollRight");
            throw new KotlinNothingValueException();
        }
        if (scrollUp != null) {
            return new FlightsFaresScrollAnalytics(scrollDown, list, scrollLeft, scrollRight, scrollUp);
        }
        C46471f.m146418a(reader, "scrollUp");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsFaresScrollAnalytics value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("scrollDown");
        C46463b.m146339c(C80370f8.f332381a, true).toJson(writer, customScalarAdapters, value.getScrollDown());
        writer.mo193593r0("scrollDownButtonClick");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80391g8.f332437a, true))).toJson(writer, customScalarAdapters, value.m253975b());
        writer.mo193593r0("scrollLeft");
        C46463b.m146339c(C80412h8.f332532a, true).toJson(writer, customScalarAdapters, value.getScrollLeft());
        writer.mo193593r0("scrollRight");
        C46463b.m146339c(C80433i8.f332604a, true).toJson(writer, customScalarAdapters, value.getScrollRight());
        writer.mo193593r0("scrollUp");
        C46463b.m146339c(C80453j8.f332657a, true).toJson(writer, customScalarAdapters, value.getScrollUp());
    }
}
