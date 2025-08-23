package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Transition.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H ¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H ¢\u0006\u0004\b\n\u0010\u0004R+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0017\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00008&@`X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00008&@`X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016\u0082\u0001\u0002\u001b\u001c¨\u0006\u001d"}, m122960d2 = {"Lv/x1;", "S", "", "<init>", "()V", "Lv/v1;", "transition", "", PhoneLaunchActivity.TAG, "(Lv/v1;)V", "g", "", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "e", "(Z)V", "isRunning", "()Ljava/lang/Object;", "d", "(Ljava/lang/Object;)V", "currentState", "b", "setTargetState$animation_core_release", "targetState", "Lv/c1;", "Lv/j1;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.x1 */
/* loaded from: classes.dex */
public abstract class AbstractC76966x1<S> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isRunning;

    public /* synthetic */ AbstractC76966x1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract S mo240897a();

    /* renamed from: b */
    public abstract S mo240898b();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final boolean m241275c() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    /* renamed from: d */
    public abstract void mo240899d(S s14);

    /* renamed from: e */
    public final void m241276e(boolean z14) {
        this.isRunning.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f */
    public abstract void mo240900f(@NotNull C76960v1<S> transition);

    /* renamed from: g */
    public abstract void mo240901g();

    public AbstractC76966x1() {
        this.isRunning = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }
}
