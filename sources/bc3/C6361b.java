package bc3;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: EGDSCalendarScroller.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0012\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lbc3/b;", "", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "", "d", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Law3/i;", "b", "(I)V", "Law3/j;", "Lbc3/a;", "collector", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzv3/g;", "Lzv3/g;", "scrollChannel", "Law3/i;", "scrollRequestsFlow", "Law3/d0;", "Law3/d0;", "scrollMonthsFlow", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: bc3.b */
/* loaded from: classes7.dex */
public final class C6361b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<CalendarScrollRequest> scrollChannel;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<CalendarScrollRequest> scrollRequestsFlow;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Integer> scrollMonthsFlow;

    public C6361b() {
        InterfaceC88748g<CalendarScrollRequest> interfaceC88748gM278926b = C88751j.m278926b(1, null, null, 6, null);
        this.scrollChannel = interfaceC88748gM278926b;
        this.scrollRequestsFlow = C5608k.m25674Y(interfaceC88748gM278926b);
        this.scrollMonthsFlow = C5609k0.m25715b(1, 0, null, 6, null);
    }

    /* renamed from: a */
    public final Object m27723a(@NotNull InterfaceC5606j<? super CalendarScrollRequest> interfaceC5606j, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.scrollRequestsFlow.collect(interfaceC5606j, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: b */
    public final void m27724b(int index) {
        this.scrollMonthsFlow.mo25601h(Integer.valueOf(index));
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC5604i<Integer> m27725c() {
        return C5608k.m25676a(this.scrollMonthsFlow);
    }

    /* renamed from: d */
    public final Object m27726d(int i14, int i15, @NotNull Continuation<? super Unit> continuation) {
        Object objMo136340t = this.scrollChannel.mo136340t(new CalendarScrollRequest(i14, i15, false, 4, null), continuation);
        return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
    }
}
