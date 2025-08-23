package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Effects.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bR%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Ln0/b0;", "Ln0/d2;", "Lkotlin/Function1;", "Ln0/d0;", "Ln0/c0;", "Lkotlin/ExtensionFunctionType;", "effect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "b", "()V", PhoneLaunchActivity.TAG, "e", "d", "Lkotlin/jvm/functions/Function1;", "Ln0/c0;", "onDispose", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.b0 */
/* loaded from: classes.dex */
public final class C53413b0 implements InterfaceC53425d2 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<C53423d0, InterfaceC53418c0> effect;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC53418c0 onDispose;

    /* JADX WARN: Multi-variable type inference failed */
    public C53413b0(@NotNull Function1<? super C53423d0, ? extends InterfaceC53418c0> function1) {
        this.effect = function1;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
        this.onDispose = this.effect.invoke(C90423g0.f214154a);
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        InterfaceC53418c0 interfaceC53418c0 = this.onDispose;
        if (interfaceC53418c0 != null) {
            interfaceC53418c0.dispose();
        }
        this.onDispose = null;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
    }
}
