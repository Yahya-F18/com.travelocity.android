package androidx.compose.p019ui.graphics;

import android.content.ComponentCallbacks2;
import android.view.View;
import android.view.ViewGroup;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p257g1.C28694f;

/* compiled from: AndroidGraphicsContext.android.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0002\u0007\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/graphics/f;", "Landroidx/compose/ui/graphics/x0;", "Landroid/view/ViewGroup;", "ownerView", "<init>", "(Landroid/view/ViewGroup;)V", "Lg1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lg1/c;", "layer", "", "b", "(Lg1/c;)V", "Landroid/view/View;", "view", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;)J", "Landroid/view/ViewGroup;", "", "Ljava/lang/Object;", "lock", "Landroid/content/ComponentCallbacks2;", "Landroid/content/ComponentCallbacks2;", "componentCallback", "d", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.f */
/* loaded from: classes.dex */
public final class C3169f implements InterfaceC3241x0 {

    /* renamed from: e */
    public static boolean f18111e = true;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup ownerView;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object lock = new Object();

    /* renamed from: c, reason: from kotlin metadata */
    public final ComponentCallbacks2 componentCallback = null;

    /* compiled from: AndroidGraphicsContext.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/graphics/f$b;", "", "<init>", "()V", "Landroid/view/View;", "view", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)J", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.f$b */
    public static final class b {

        /* renamed from: a */
        @NotNull
        public static final b f18115a = new b();

        @JvmStatic
        /* renamed from: a */
        public static final long m13278a(@NotNull View view) {
            return view.getUniqueDrawingId();
        }
    }

    public C3169f(@NotNull ViewGroup viewGroup) {
        this.ownerView = viewGroup;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3241x0
    @NotNull
    /* renamed from: a */
    public C28691c mo12871a() {
        C28691c c28691c;
        synchronized (this.lock) {
            c28691c = new C28691c(new C28694f(m13277c(this.ownerView), null, null, 6, null), null);
        }
        return c28691c;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3241x0
    /* renamed from: b */
    public void mo12872b(@NotNull C28691c layer) {
        synchronized (this.lock) {
            layer.m85473H();
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: c */
    public final long m13277c(View view) {
        return b.m13278a(view);
    }
}
