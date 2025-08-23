package p166d2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextInputService.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001b\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010!\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001ej\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0016\u0010#\u001a\u0004\u0018\u00010\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\"¨\u0006$"}, m122960d2 = {"Ld2/s0;", "", "Ld2/l0;", "platformTextInputService", "<init>", "(Ld2/l0;)V", "Ld2/q0;", "value", "Ld2/s;", "imeOptions", "Lkotlin/Function1;", "", "Ld2/i;", "", "onEditCommand", "Ld2/r;", "onImeActionPerformed", "Ld2/y0;", "d", "(Ld2/q0;Ld2/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ld2/y0;", "e", "()V", "session", "g", "(Ld2/y0;)V", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld2/l0;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/text/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "_currentInputSession", "()Ld2/y0;", "currentInputSession", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.s0 */
/* loaded from: classes.dex */
public class C21176s0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21162l0 platformTextInputService;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<C21188y0> _currentInputSession = new AtomicReference<>(null);

    public C21176s0(@NotNull InterfaceC21162l0 interfaceC21162l0) {
        this.platformTextInputService = interfaceC21162l0;
    }

    /* renamed from: a */
    public final C21188y0 m62173a() {
        return this._currentInputSession.get();
    }

    @Deprecated
    /* renamed from: b */
    public final void m62174b() {
        this.platformTextInputService.mo9570e();
    }

    @Deprecated
    /* renamed from: c */
    public final void m62175c() {
        if (m62173a() != null) {
            this.platformTextInputService.mo9571h();
        }
    }

    @NotNull
    /* renamed from: d */
    public C21188y0 m62176d(@NotNull TextFieldValue value, @NotNull ImeOptions imeOptions, @NotNull Function1<? super List<? extends InterfaceC21155i>, Unit> onEditCommand, @NotNull Function1<? super C21173r, Unit> onImeActionPerformed) {
        this.platformTextInputService.mo9175g(value, imeOptions, onEditCommand, onImeActionPerformed);
        C21188y0 c21188y0 = new C21188y0(this, this.platformTextInputService);
        this._currentInputSession.set(c21188y0);
        return c21188y0;
    }

    /* renamed from: e */
    public final void m62177e() {
        this.platformTextInputService.mo9173d();
        this._currentInputSession.set(new C21188y0(this, this.platformTextInputService));
    }

    /* renamed from: f */
    public final void m62178f() {
        this.platformTextInputService.mo9170a();
    }

    /* renamed from: g */
    public void m62179g(@NotNull C21188y0 session) {
        if (C76896e1.m240924a(this._currentInputSession, session, null)) {
            this.platformTextInputService.mo9170a();
        }
    }
}
