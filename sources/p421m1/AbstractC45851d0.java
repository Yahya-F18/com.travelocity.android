package p421m1;

import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointerEvent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u0003R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00168VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"Lm1/d0;", "", "<init>", "()V", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "", "e", "(Lm1/m;Lm1/o;J)V", "d", "Landroidx/compose/ui/layout/w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/layout/w;", "b", "()Landroidx/compose/ui/layout/w;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/w;)V", "layoutCoordinates", "", "()Z", "interceptOutOfBoundsChildEvents", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getShareWithSiblings$annotations", "shareWithSiblings", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC45851d0 {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC3348w layoutCoordinates;

    /* renamed from: a */
    public boolean m144403a() {
        return false;
    }

    /* renamed from: b, reason: from getter */
    public final InterfaceC3348w getLayoutCoordinates() {
        return this.layoutCoordinates;
    }

    /* renamed from: c */
    public abstract boolean mo13873c();

    /* renamed from: d */
    public abstract void mo13874d();

    /* renamed from: e */
    public abstract void mo13875e(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds);

    /* renamed from: f */
    public final void m144405f(InterfaceC3348w interfaceC3348w) {
        this.layoutCoordinates = interfaceC3348w;
    }
}
