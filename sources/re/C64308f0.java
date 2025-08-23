package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingAcceptConfirmationSuccessFragment;

/* compiled from: BookingServicingAcceptConfirmationSuccessFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/f0;", "Lma/a;", "Lre/e0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/e0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/e0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.f0 */
/* loaded from: classes13.dex */
public final class C64308f0 implements InterfaceC46460a<BookingServicingAcceptConfirmationSuccessFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64308f0 f256703a = new C64308f0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("confirmationFooter", "presentation");

    /* renamed from: c */
    public static final int f256705c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingAcceptConfirmationSuccessFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingAcceptConfirmationSuccessFragment.ConfirmationFooter confirmationFooter = null;
        BookingServicingAcceptConfirmationSuccessFragment.Presentation presentation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                confirmationFooter = (BookingServicingAcceptConfirmationSuccessFragment.ConfirmationFooter) C46463b.m146338b(C46463b.m146339c(C64355g0.f256892a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    return new BookingServicingAcceptConfirmationSuccessFragment(confirmationFooter, presentation);
                }
                presentation = (BookingServicingAcceptConfirmationSuccessFragment.Presentation) C46463b.m146338b(C46463b.m146339c(C64401h0.f257171a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingAcceptConfirmationSuccessFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("confirmationFooter");
        C46463b.m146338b(C46463b.m146339c(C64355g0.f256892a, true)).toJson(writer, customScalarAdapters, value.getConfirmationFooter());
        writer.mo193593r0("presentation");
        C46463b.m146338b(C46463b.m146339c(C64401h0.f257171a, true)).toJson(writer, customScalarAdapters, value.getPresentation());
    }
}
