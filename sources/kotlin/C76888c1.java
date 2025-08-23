package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Transition.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005R+\u0010\u0016\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011\"\u0004\b\u0015\u0010\u0005R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lv/c1;", "S", "Lv/x1;", "initialState", "<init>", "(Ljava/lang/Object;)V", "Lv/v1;", "transition", "", PhoneLaunchActivity.TAG, "(Lv/v1;)V", "g", "()V", "<set-?>", "b", "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "d", "currentState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "targetState", "", "h", "()Z", "isIdle", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.c1 */
/* loaded from: classes.dex */
public final class C76888c1<S> extends AbstractC76966x1<S> {

    /* renamed from: d */
    public static final int f312130d = 0;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 targetState;

    public C76888c1(S s14) {
        super(null);
        this.currentState = C53513x2.m167685f(s14, null, 2, null);
        this.targetState = C53513x2.m167685f(s14, null, 2, null);
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: a */
    public S mo240897a() {
        return (S) this.currentState.getValue();
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: b */
    public S mo240898b() {
        return (S) this.targetState.getValue();
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: d */
    public void mo240899d(S s14) {
        this.currentState.setValue(s14);
    }

    /* renamed from: h */
    public final boolean m240902h() {
        return Intrinsics.m123810e(mo240897a(), mo240898b()) && !m241275c();
    }

    /* renamed from: i */
    public void m240903i(S s14) {
        this.targetState.setValue(s14);
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: g */
    public void mo240901g() {
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: f */
    public void mo240900f(@NotNull C76960v1<S> transition) {
    }
}
