package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3292a1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59260e;

/* compiled from: FocusRestorer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\tR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR&\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u0012\u0004\b \u0010\u0010¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/focus/e0;", "Lp1/e;", "Landroidx/compose/ui/focus/u;", "Landroidx/compose/ui/focus/a0;", "Landroidx/compose/ui/Modifier$a;", "Lkotlin/Function0;", "Landroidx/compose/ui/focus/y;", "onRestoreFailed", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/focus/r;", "focusProperties", "", "h1", "(Landroidx/compose/ui/focus/r;)V", "onDetach", "()V", "d", "Lkotlin/jvm/functions/Function0;", "J1", "()Lkotlin/jvm/functions/Function0;", "K1", "Landroidx/compose/ui/layout/a1$a;", "e", "Landroidx/compose/ui/layout/a1$a;", "pinnedHandle", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/e;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "onExit", "g", "getOnEnter$annotations", "onEnter", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.e0 */
/* loaded from: classes.dex */
public final class C3112e0 extends Modifier.AbstractC3066a implements InterfaceC59260e, InterfaceC3139u, InterfaceC3104a0 {

    /* renamed from: d, reason: from kotlin metadata */
    public Function0<C3143y> onRestoreFailed;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC3292a1.a pinnedHandle;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<C3111e, C3143y> onExit = new b();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function1<C3111e, C3143y> onEnter = new a();

    /* compiled from: FocusRestorer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/ui/focus/y;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.e0$a */
    public static final class a extends Lambda implements Function1<C3111e, C3143y> {
        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C3143y m12969a(int i14) {
            C3143y c3143yInvoke;
            if (C3106b0.m12933d(C3112e0.this)) {
                c3143yInvoke = C3143y.INSTANCE.m13097b();
            } else {
                Function0<C3143y> function0M12967J1 = C3112e0.this.m12967J1();
                c3143yInvoke = function0M12967J1 != null ? function0M12967J1.invoke() : null;
            }
            InterfaceC3292a1.a aVar = C3112e0.this.pinnedHandle;
            if (aVar != null) {
                aVar.release();
            }
            C3112e0.this.pinnedHandle = null;
            return c3143yInvoke == null ? C3143y.INSTANCE.m13098c() : c3143yInvoke;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3143y invoke(C3111e c3111e) {
            return m12969a(c3111e.getValue());
        }
    }

    /* compiled from: FocusRestorer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/ui/focus/y;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.e0$b */
    public static final class b extends Lambda implements Function1<C3111e, C3143y> {
        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C3143y m12970a(int i14) {
            C3106b0.m12934e(C3112e0.this);
            InterfaceC3292a1.a aVar = C3112e0.this.pinnedHandle;
            if (aVar != null) {
                aVar.release();
            }
            C3112e0 c3112e0 = C3112e0.this;
            c3112e0.pinnedHandle = C3106b0.m12931b(c3112e0);
            return C3143y.INSTANCE.m13098c();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3143y invoke(C3111e c3111e) {
            return m12970a(c3111e.getValue());
        }
    }

    public C3112e0(Function0<C3143y> function0) {
        this.onRestoreFailed = function0;
    }

    /* renamed from: J1 */
    public final Function0<C3143y> m12967J1() {
        return this.onRestoreFailed;
    }

    /* renamed from: K1 */
    public final void m12968K1(Function0<C3143y> function0) {
        this.onRestoreFailed = function0;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3139u
    /* renamed from: h1 */
    public void mo6733h1(@NotNull InterfaceC3136r focusProperties) {
        focusProperties.mo13079x(this.onEnter);
        focusProperties.mo13076u(this.onExit);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        InterfaceC3292a1.a aVar = this.pinnedHandle;
        if (aVar != null) {
            aVar.release();
        }
        this.pinnedHandle = null;
        super.onDetach();
    }
}
