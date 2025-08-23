package qg2;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import og2.EnumC57483a;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import s72.EventWrapper;
import tz2.InterfaceC74590v;

/* compiled from: OffersDetailsStickyBarVM.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R$\u0010(\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lqg2/l;", "Landroidx/lifecycle/d1;", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "", "s3", "()V", "t3", "", "targetScrollStateValue", "Ld1/g;", "positionInRoot", "v3", "(IJ)V", "Ld1/i;", "bounds", "u3", "(Ld1/i;)V", "d", "Ltz2/v;", "getTracking", "()Ltz2/v;", "Ln0/i1;", "e", "Ln0/i1;", "_roomOptionBounds", "Ln0/d3;", "", PhoneLaunchActivity.TAG, "Ln0/d3;", "q3", "()Ln0/d3;", "isVisible", "value", "g", "I", "p3", "()I", "scrollToOptions", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qg2.l */
/* loaded from: classes19.dex */
public final class C62336l extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<C21063i> _roomOptionBounds;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Boolean> isVisible;

    /* renamed from: g, reason: from kotlin metadata */
    public int scrollToOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public C62336l() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: r3 */
    public static final boolean m194246r3(C62336l c62336l) {
        return c62336l._roomOptionBounds.getValue().m61924i() <= 0.0f;
    }

    /* renamed from: p3, reason: from getter */
    public final int getScrollToOptions() {
        return this.scrollToOptions;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC53426d3<Boolean> m194248q3() {
        return this.isVisible;
    }

    /* renamed from: s3 */
    public final void m194249s3() {
        EventWrapper event = EnumC57483a.f228445f.getEvent();
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, event.getEventName(), event.getLinkName(), null, null, 12, null);
        }
    }

    /* renamed from: t3 */
    public final void m194250t3() {
        EventWrapper event = EnumC57483a.f228444e.getEvent();
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, event.getEventName(), event.getLinkName(), null, null, 12, null);
        }
    }

    /* renamed from: u3 */
    public final void m194251u3(@NotNull C21063i bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this._roomOptionBounds.setValue(bounds);
    }

    /* renamed from: v3 */
    public final void m194252v3(int targetScrollStateValue, long positionInRoot) {
        this.scrollToOptions = (int) (targetScrollStateValue + C21061g.m61897n(positionInRoot));
    }

    public C62336l(InterfaceC74590v interfaceC74590v) {
        this.tracking = interfaceC74590v;
        this._roomOptionBounds = C53513x2.m167685f(C21063i.INSTANCE.m61942a(), null, 2, null);
        this.isVisible = C53493s2.m167617d(new Function0() { // from class: qg2.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C62336l.m194246r3(this.f248381d));
            }
        });
    }

    public /* synthetic */ C62336l(InterfaceC74590v interfaceC74590v, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : interfaceC74590v);
    }
}
