package hk3;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.C3161d;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import ju3.C38171b;
import kotlin.C53513x2;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p275h1.AbstractC31158c;
import p396l2.EnumC42771t;

/* compiled from: DrawablePainter.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0007*\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR+\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R4\u0010/\u001a\u00020)2\u0006\u0010!\u001a\u00020)8B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u00101\u001a\u0004\b2\u00103R\u001d\u00105\u001a\u00020)8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\"\u0010,\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00066"}, m122960d2 = {"Lhk3/a;", "Lh1/c;", "Ln0/d2;", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "<init>", "(Landroid/graphics/drawable/Drawable;)V", "", "b", "()V", "e", PhoneLaunchActivity.TAG, "", "alpha", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/j0;)Z", "Ll2/t;", "layoutDirection", "d", "(Ll2/t;)Z", "Lf1/f;", "m", "(Lf1/f;)V", "j", "Landroid/graphics/drawable/Drawable;", "s", "()Landroid/graphics/drawable/Drawable;", "", "<set-?>", "k", "Ln0/i1;", "r", "()I", "u", "(I)V", "drawInvalidateTick", "Ld1/m;", "l", "t", "()J", Defaults.ABLY_VERSION_PARAM, "(J)V", "drawableIntrinsicSize", "Landroid/graphics/drawable/Drawable$Callback;", "Lkotlin/Lazy;", "q", "()Landroid/graphics/drawable/Drawable$Callback;", "callback", "intrinsicSize", "drawablepainter_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hk3.a */
/* loaded from: classes10.dex */
public final class C32336a extends AbstractC31158c implements InterfaceC53425d2 {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Drawable drawable;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 drawInvalidateTick;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 drawableIntrinsicSize;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy callback;

    /* compiled from: DrawablePainter.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: hk3.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f121625a;

        static {
            int[] iArr = new int[EnumC42771t.values().length];
            try {
                iArr[EnumC42771t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42771t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f121625a = iArr;
        }
    }

    /* compiled from: DrawablePainter.kt */
    @Metadata(m122959d1 = {"\u0000\u0007\n\u0002\b\u0003*\u0001\u0000\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"hk3/a$b$a", "g", "()Lhk3/a$b$a;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: hk3.a$b */
    public static final class b extends Lambda implements Function0<a> {

        /* compiled from: DrawablePainter.kt */
        @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"hk3/a$b$a", "Landroid/graphics/drawable/Drawable$Callback;", "Landroid/graphics/drawable/Drawable;", "d", "", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Ljava/lang/Runnable;", "what", "", "time", "scheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V", "unscheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V", "drawablepainter_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: hk3.a$b$a */
        public static final class a implements Drawable.Callback {

            /* renamed from: d */
            public final /* synthetic */ C32336a f121627d;

            public a(C32336a c32336a) {
                this.f121627d = c32336a;
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(@NotNull Drawable d14) {
                Intrinsics.checkNotNullParameter(d14, "d");
                C32336a c32336a = this.f121627d;
                c32336a.m95737u(c32336a.m95734r() + 1);
                C32336a c32336a2 = this.f121627d;
                c32336a2.m95738v(C32337b.m95742c(c32336a2.getDrawable()));
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(@NotNull Drawable d14, @NotNull Runnable what, long time) {
                Intrinsics.checkNotNullParameter(d14, "d");
                Intrinsics.checkNotNullParameter(what, "what");
                C32337b.m95743d().postAtTime(what, time);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(@NotNull Drawable d14, @NotNull Runnable what) {
                Intrinsics.checkNotNullParameter(d14, "d");
                Intrinsics.checkNotNullParameter(what, "what");
                C32337b.m95743d().removeCallbacks(what);
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(C32336a.this);
        }
    }

    public C32336a(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.drawable = drawable;
        this.drawInvalidateTick = C53513x2.m167685f(0, null, 2, null);
        this.drawableIntrinsicSize = C53513x2.m167685f(C21067m.m61962c(C32337b.m95742c(drawable)), null, 2, null);
        this.callback = LazyKt__LazyJVMKt.m122956b(new b());
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* renamed from: q */
    private final Drawable.Callback m95733q() {
        return (Drawable.Callback) this.callback.getValue();
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: a */
    public boolean mo13531a(float alpha) {
        this.drawable.setAlpha(C41123b.m123979q(C38171b.m114355d(alpha * SuggestionResultType.REGION), 0, SuggestionResultType.REGION));
        return true;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
        this.drawable.setCallback(m95733q());
        this.drawable.setVisible(true, true);
        Object obj = this.drawable;
        if (obj instanceof Animatable) {
            ((Animatable) obj).start();
        }
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: c */
    public boolean mo13532c(C3186j0 colorFilter) {
        this.drawable.setColorFilter(colorFilter != null ? C3161d.m13258d(colorFilter) : null);
        return true;
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: d */
    public boolean mo92906d(@NotNull EnumC42771t layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Drawable drawable = this.drawable;
        int i14 = a.f121625a[layoutDirection.ordinal()];
        int i15 = 1;
        if (i14 == 1) {
            i15 = 0;
        } else if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return drawable.setLayoutDirection(i15);
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
        mo6437f();
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        Object obj = this.drawable;
        if (obj instanceof Animatable) {
            ((Animatable) obj).stop();
        }
        this.drawable.setVisible(false, false);
        this.drawable.setCallback(null);
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: k */
    public long getIntrinsicSize() {
        return m95736t();
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: m */
    public void mo13534m(@NotNull InterfaceC26244f interfaceC26244f) {
        Intrinsics.checkNotNullParameter(interfaceC26244f, "<this>");
        InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26244f.getDrawContext().mo77857b();
        m95734r();
        this.drawable.setBounds(0, 0, C38171b.m114355d(C21067m.m61968i(interfaceC26244f.mo77893d())), C38171b.m114355d(C21067m.m61966g(interfaceC26244f.mo77893d())));
        try {
            interfaceC3162d0Mo77857b.mo13211v();
            this.drawable.draw(C3157c.m13233d(interfaceC3162d0Mo77857b));
        } finally {
            interfaceC3162d0Mo77857b.mo13207n();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final int m95734r() {
        return ((Number) this.drawInvalidateTick.getValue()).intValue();
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final Drawable getDrawable() {
        return this.drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final long m95736t() {
        return ((C21067m) this.drawableIntrinsicSize.getValue()).getPackedValue();
    }

    /* renamed from: u */
    public final void m95737u(int i14) {
        this.drawInvalidateTick.setValue(Integer.valueOf(i14));
    }

    /* renamed from: v */
    public final void m95738v(long j14) {
        this.drawableIntrinsicSize.setValue(C21067m.m61962c(j14));
    }
}
