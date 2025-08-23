package ff2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nz0.EnumC56421e;
import nz0.FeeInclusiveReassuranceModalClosed;
import nz0.Identifiers;
import org.jetbrains.annotations.NotNull;
import oz0.EnumC59113e;
import oz0.FeeInclusiveReassuranceModalOpened;
import pz0.EnumC61690e;
import pz0.FeeInclusiveReassuranceModalPresented;
import s71.Event;
import s71.Experience;
import s71.PriceRequestFeeInclusivePricingSubmitted;
import tz2.InterfaceC74590v;

/* compiled from: TrackLodgingPropertyListing.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\t\u001a\u00020\b*\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\b*\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"", "", "additionalEvents", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Z", "Ltz2/v;", "pageName", "", "b", "(Ltz2/v;Ljava/util/List;Ljava/lang/String;)V", "payload", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;)V", "Lpz0/c;", PhoneLaunchActivity.TAG, "()Lpz0/c;", "actionLocation", "Lnz0/c;", "d", "(Ljava/lang/String;)Lnz0/c;", "Loz0/c;", "e", "()Loz0/c;", "Ljava/lang/String;", "feeInclusiveEventName", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ff2.a */
/* loaded from: classes19.dex */
public final class C27085a {

    /* renamed from: a */
    @NotNull
    public static final String f99300a = Event.INSTANCE.m213489a().m213488a().getEventName();

    /* renamed from: a */
    public static final boolean m80402a(@NotNull List<String> additionalEvents) {
        Intrinsics.checkNotNullParameter(additionalEvents, "additionalEvents");
        List<String> list = additionalEvents;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.m130301U((String) it.next(), f99300a, false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final void m80403b(@NotNull InterfaceC74590v interfaceC74590v, @NotNull List<String> additionalEvents, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(additionalEvents, "additionalEvents");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        for (String str : additionalEvents) {
            if (StringsKt.m130301U(str, f99300a, false, 2, null)) {
                m80404c(interfaceC74590v, str, pageName);
            }
        }
    }

    /* renamed from: c */
    public static final void m80404c(InterfaceC74590v interfaceC74590v, String str, String str2) {
        if (str == null) {
            return;
        }
        interfaceC74590v.track(PriceRequestFeeInclusivePricingSubmitted.INSTANCE.m213493a(Event.INSTANCE.m213489a().m213488a(), Experience.INSTANCE.m213491a(str2).m213490a()).m213492a(), str);
    }

    @NotNull
    /* renamed from: d */
    public static final FeeInclusiveReassuranceModalClosed m80405d(String str) {
        return new FeeInclusiveReassuranceModalClosed(new nz0.Event(null, "fee_inclusive_reassurance_modal", null, null, str, null, null, null, 237, null), new Identifiers(null, null, 3, null), new nz0.Experience("Product Details", "Product Details Lodging Dated", EnumC56421e.f223617d, null, null, 24, null));
    }

    @NotNull
    /* renamed from: e */
    public static final FeeInclusiveReassuranceModalOpened m80406e() {
        return new FeeInclusiveReassuranceModalOpened(new oz0.Event(null, "fee_inclusive_reassurance_modal", null, null, null, null, null, null, 253, null), new oz0.Identifiers(null, null, 3, null), new oz0.Experience("Product Details", "Product Details Lodging Dated", EnumC59113e.f235034d, null, null, 24, null));
    }

    @NotNull
    /* renamed from: f */
    public static final FeeInclusiveReassuranceModalPresented m80407f() {
        return new FeeInclusiveReassuranceModalPresented(new pz0.Event(null, "fee_inclusive_reassurance_modal", null, null, null, null, null, null, 253, null), new pz0.Identifiers(null, null, 3, null), new pz0.Experience("Product Details", "Product Details Lodging Dated", EnumC61690e.f245367d, null, null, 24, null));
    }
}
