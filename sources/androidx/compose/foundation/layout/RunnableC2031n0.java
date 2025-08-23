package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p423m3.C46032e2;
import p423m3.C46083r1;
import p423m3.InterfaceC46050j0;

/* compiled from: WindowInsets.android.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\"\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00102\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R$\u00109\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006:"}, m122960d2 = {"Landroidx/compose/foundation/layout/n0;", "Lm3/r1$b;", "Ljava/lang/Runnable;", "Lm3/j0;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/foundation/layout/z1;", "composeInsets", "<init>", "(Landroidx/compose/foundation/layout/z1;)V", "Lm3/r1;", DialogElement.JSON_PROPERTY_ANIMATION, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm3/r1;)V", "Lm3/r1$a;", "bounds", "e", "(Lm3/r1;Lm3/r1$a;)Lm3/r1$a;", "Lm3/e2;", "insets", "", "runningAnimations", "d", "(Lm3/e2;Ljava/util/List;)Lm3/e2;", "b", "Landroid/view/View;", "view", "onApplyWindowInsets", "(Landroid/view/View;Lm3/e2;)Lm3/e2;", "run", "()V", "onViewAttachedToWindow", "(Landroid/view/View;)V", Defaults.ABLY_VERSION_PARAM, "onViewDetachedFromWindow", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/layout/z1;", "getComposeInsets", "()Landroidx/compose/foundation/layout/z1;", "", "g", "Z", "getPrepared", "()Z", "setPrepared", "(Z)V", "prepared", "h", "getRunningAnimation", "setRunningAnimation", "runningAnimation", "i", "Lm3/e2;", "getSavedInsets", "()Lm3/e2;", "setSavedInsets", "(Lm3/e2;)V", "savedInsets", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.n0 */
/* loaded from: classes.dex */
public final class RunnableC2031n0 extends C46083r1.b implements Runnable, InterfaceC46050j0, View.OnAttachStateChangeListener {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C2067z1 composeInsets;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean prepared;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean runningAnimation;

    /* renamed from: i, reason: from kotlin metadata */
    public C46032e2 savedInsets;

    public RunnableC2031n0(@NotNull C2067z1 c2067z1) {
        super(!c2067z1.getConsumes() ? 1 : 0);
        this.composeInsets = c2067z1;
    }

    @Override // p423m3.C46083r1.b
    /* renamed from: b */
    public void mo7532b(@NotNull C46083r1 animation) {
        this.prepared = false;
        this.runningAnimation = false;
        C46032e2 c46032e2 = this.savedInsets;
        if (animation.m145390a() != 0 && c46032e2 != null) {
            this.composeInsets.m7657m(c46032e2);
            this.composeInsets.m7658n(c46032e2);
            C2067z1.m7646l(this.composeInsets, c46032e2, 0, 2, null);
        }
        this.savedInsets = null;
        super.mo7532b(animation);
    }

    @Override // p423m3.C46083r1.b
    /* renamed from: c */
    public void mo7533c(@NotNull C46083r1 animation) {
        this.prepared = true;
        this.runningAnimation = true;
        super.mo7533c(animation);
    }

    @Override // p423m3.C46083r1.b
    @NotNull
    /* renamed from: d */
    public C46032e2 mo7534d(@NotNull C46032e2 insets, @NotNull List<C46083r1> runningAnimations) {
        C2067z1.m7646l(this.composeInsets, insets, 0, 2, null);
        return this.composeInsets.getConsumes() ? C46032e2.f184976b : insets;
    }

    @Override // p423m3.C46083r1.b
    @NotNull
    /* renamed from: e */
    public C46083r1.a mo7535e(@NotNull C46083r1 animation, @NotNull C46083r1.a bounds) {
        this.prepared = false;
        return super.mo7535e(animation, bounds);
    }

    @Override // p423m3.InterfaceC46050j0
    @NotNull
    public C46032e2 onApplyWindowInsets(@NotNull View view, @NotNull C46032e2 insets) {
        this.savedInsets = insets;
        this.composeInsets.m7658n(insets);
        if (this.prepared) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.runningAnimation) {
            this.composeInsets.m7657m(insets);
            C2067z1.m7646l(this.composeInsets, insets, 0, 2, null);
        }
        return this.composeInsets.getConsumes() ? C46032e2.f184976b : insets;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.prepared) {
            this.prepared = false;
            this.runningAnimation = false;
            C46032e2 c46032e2 = this.savedInsets;
            if (c46032e2 != null) {
                this.composeInsets.m7657m(c46032e2);
                C2067z1.m7646l(this.composeInsets, c46032e2, 0, 2, null);
                this.savedInsets = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View v14) {
    }
}
