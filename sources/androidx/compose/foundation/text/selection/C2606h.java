package androidx.compose.foundation.text.selection;

import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p226f1.C26239a;

/* compiled from: AndroidSelectionHandles.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/h;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/b1;", "b", "Landroidx/compose/ui/graphics/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/ui/graphics/b1;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/graphics/b1;)V", "imageBitmap", "Landroidx/compose/ui/graphics/d0;", "Landroidx/compose/ui/graphics/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/graphics/d0;", "d", "(Landroidx/compose/ui/graphics/d0;)V", "canvas", "Lf1/a;", "Lf1/a;", "()Lf1/a;", "e", "(Lf1/a;)V", "canvasDrawScope", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.h */
/* loaded from: classes.dex */
public final class C2606h {

    /* renamed from: a */
    @NotNull
    public static final C2606h f13385a = new C2606h();

    /* renamed from: b, reason: from kotlin metadata */
    public static InterfaceC3155b1 imageBitmap;

    /* renamed from: c, reason: from kotlin metadata */
    public static InterfaceC3162d0 canvas;

    /* renamed from: d, reason: from kotlin metadata */
    public static C26239a canvasDrawScope;

    /* renamed from: a */
    public final InterfaceC3162d0 m10039a() {
        return canvas;
    }

    /* renamed from: b */
    public final C26239a m10040b() {
        return canvasDrawScope;
    }

    /* renamed from: c */
    public final InterfaceC3155b1 m10041c() {
        return imageBitmap;
    }

    /* renamed from: d */
    public final void m10042d(InterfaceC3162d0 interfaceC3162d0) {
        canvas = interfaceC3162d0;
    }

    /* renamed from: e */
    public final void m10043e(C26239a c26239a) {
        canvasDrawScope = c26239a;
    }

    /* renamed from: f */
    public final void m10044f(InterfaceC3155b1 interfaceC3155b1) {
        imageBitmap = interfaceC3155b1;
    }
}
