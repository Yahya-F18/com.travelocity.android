package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingChangeRedirectPresentationFragment;

/* compiled from: BookingServicingChangeRedirectPresentationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/v2;", "Lma/a;", "Lre/u2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/u2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/u2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.v2 */
/* loaded from: classes13.dex */
public final class C65066v2 implements InterfaceC46460a<BookingServicingChangeRedirectPresentationFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65066v2 f260461a = new C65066v2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f260463c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingChangeRedirectPresentationFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        BookingServicingChangeRedirectPresentationFragment.OnBookingServicingChangeRedirectAction onBookingServicingChangeRedirectActionM203757a;
        BookingServicingChangeRedirectPresentationFragment.OnBookingServicingErrorSummary onBookingServicingErrorSummaryFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingChangeRedirectPresentationFragment.OnBookingServicingAppNavigation onBookingServicingAppNavigationM203549a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingChangeRedirectAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingChangeRedirectActionM203757a = C65160x2.f260955a.fromJson(reader, customScalarAdapters);
        } else {
            onBookingServicingChangeRedirectActionM203757a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingErrorSummary"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingErrorSummaryFromJson = C65205y2.f261148a.fromJson(reader, customScalarAdapters);
        } else {
            onBookingServicingErrorSummaryFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("BookingServicingAppNavigation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onBookingServicingAppNavigationM203549a = C65114w2.f260708a.fromJson(reader, customScalarAdapters);
        }
        return new BookingServicingChangeRedirectPresentationFragment(strFromJson, onBookingServicingChangeRedirectActionM203757a, onBookingServicingErrorSummaryFromJson, onBookingServicingAppNavigationM203549a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingChangeRedirectPresentationFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnBookingServicingChangeRedirectAction() != null) {
            C65160x2.f260955a.toJson(writer, customScalarAdapters, value.getOnBookingServicingChangeRedirectAction());
        }
        if (value.getOnBookingServicingErrorSummary() != null) {
            C65205y2.f261148a.toJson(writer, customScalarAdapters, value.getOnBookingServicingErrorSummary());
        }
        if (value.getOnBookingServicingAppNavigation() != null) {
            C65114w2.f260708a.toJson(writer, customScalarAdapters, value.getOnBookingServicingAppNavigation());
        }
    }
}
