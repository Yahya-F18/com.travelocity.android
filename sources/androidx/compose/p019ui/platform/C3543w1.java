package androidx.compose.p019ui.platform;

import androidx.compose.p019ui.InterfaceC3250i;
import kotlin.C53480p1;
import kotlin.InterfaceC53429e1;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowRecomposer.android.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/platform/w1;", "Landroidx/compose/ui/i;", "<init>", "()V", "", "<set-?>", "d", "Ln0/e1;", "c0", "()F", "e", "(F)V", "scaleFactor", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.w1 */
/* loaded from: classes.dex */
public final class C3543w1 implements InterfaceC3250i {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 scaleFactor = C53480p1.m167583a(1.0f);

    @Override // androidx.compose.p019ui.InterfaceC3250i
    /* renamed from: c0 */
    public float mo6711c0() {
        return this.scaleFactor.mo12771a();
    }

    /* renamed from: e */
    public void m15345e(float f14) {
        this.scaleFactor.mo12772k(f14);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) InterfaceC3250i.a.m13770a(this, r14, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        return (E) InterfaceC3250i.a.m13771b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        return InterfaceC3250i.a.m13772c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return InterfaceC3250i.a.m13773d(this, coroutineContext);
    }
}
