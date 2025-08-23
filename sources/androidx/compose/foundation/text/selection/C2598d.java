package androidx.compose.foundation.text.selection;

import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p421m1.C45868m;
import p421m1.PointerInputChange;

/* compiled from: SelectionGestures.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/d;", "", "Landroidx/compose/ui/platform/c3;", "viewConfiguration", "<init>", "(Landroidx/compose/ui/platform/c3;)V", "Lm1/m;", "event", "", "d", "(Lm1/m;)V", "Lm1/x;", "prevClick", "newClick", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/x;Lm1/x;)Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/platform/c3;", "", "I", "()I", "setClicks", "(I)V", "clicks", "Lm1/x;", "getPrevClick", "()Lm1/x;", "setPrevClick", "(Lm1/x;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.d */
/* loaded from: classes.dex */
public final class C2598d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3450c3 viewConfiguration;

    /* renamed from: b, reason: from kotlin metadata */
    public int clicks;

    /* renamed from: c, reason: from kotlin metadata */
    public PointerInputChange prevClick;

    public C2598d(@NotNull InterfaceC3450c3 interfaceC3450c3) {
        this.viewConfiguration = interfaceC3450c3;
    }

    /* renamed from: a, reason: from getter */
    public final int getClicks() {
        return this.clicks;
    }

    /* renamed from: b */
    public final boolean m9988b(@NotNull PointerInputChange prevClick, @NotNull PointerInputChange newClick) {
        return C2639z.m10380i(this.viewConfiguration, prevClick, newClick);
    }

    /* renamed from: c */
    public final boolean m9989c(@NotNull PointerInputChange prevClick, @NotNull PointerInputChange newClick) {
        return newClick.getUptimeMillis() - prevClick.getUptimeMillis() < this.viewConfiguration.mo14332e();
    }

    /* renamed from: d */
    public final void m9990d(@NotNull C45868m event) {
        PointerInputChange pointerInputChange = this.prevClick;
        PointerInputChange pointerInputChange2 = event.m144477c().get(0);
        if (pointerInputChange != null && m9989c(pointerInputChange, pointerInputChange2) && m9988b(pointerInputChange, pointerInputChange2)) {
            this.clicks++;
        } else {
            this.clicks = 1;
        }
        this.prevClick = pointerInputChange2;
    }
}
