package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.PublishedApi;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\u0013\u001a\u00020\t8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\r¨\u0006\u0014"}, m122960d2 = {"Lxv3/c2;", "Lxv3/g2;", "Lxv3/a0;", "Lxv3/b2;", LocalState.JSON_PROPERTY_PARENT, "<init>", "(Lxv3/b2;)V", "", "exception", "", "b", "(Ljava/lang/Throwable;)Z", "X0", "()Z", PhoneLaunchActivity.TAG, "Z", "e0", "handlesException", "f0", "onCancelComplete", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: xv3.c2 */
/* loaded from: classes11.dex */
public class C84051c2 extends C84071g2 implements InterfaceC84039a0 {

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean handlesException;

    public C84051c2(InterfaceC84046b2 interfaceC84046b2) {
        super(true);
        m264569u0(interfaceC84046b2);
        this.handlesException = m264458X0();
    }

    /* renamed from: X0 */
    public final boolean m264458X0() {
        C84071g2 c84071g2M264519t;
        InterfaceC84126u interfaceC84126uM264564j0 = m264564j0();
        C84130v c84130v = interfaceC84126uM264564j0 instanceof C84130v ? (C84130v) interfaceC84126uM264564j0 : null;
        if (c84130v != null && (c84071g2M264519t = c84130v.m264519t()) != null) {
            while (!c84071g2M264519t.getHandlesException()) {
                InterfaceC84126u interfaceC84126uM264564j02 = c84071g2M264519t.m264564j0();
                C84130v c84130v2 = interfaceC84126uM264564j02 instanceof C84130v ? (C84130v) interfaceC84126uM264564j02 : null;
                if (c84130v2 == null || (c84071g2M264519t = c84130v2.m264519t()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // xv3.InterfaceC84039a0
    /* renamed from: b */
    public boolean mo264416b(@NotNull Throwable exception) {
        return m264527A0(new C84049c0(exception, false, 2, null));
    }

    @Override // xv3.C84071g2
    /* renamed from: e0, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // xv3.C84071g2
    /* renamed from: f0 */
    public boolean mo264460f0() {
        return true;
    }
}
