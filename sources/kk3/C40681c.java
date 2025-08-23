package kk3;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.window.InterfaceC3633g;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemUiController.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0016\u0010\b\u001a\u0004\u0018\u00010\u0000*\u00020\u0007H\u0082\u0010¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000e8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m122960d2 = {"Landroid/view/Window;", "window", "Lkk3/b;", "e", "(Landroid/view/Window;Landroidx/compose/runtime/a;II)Lkk3/b;", "d", "(Landroidx/compose/runtime/a;I)Landroid/view/Window;", "Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Landroid/view/Window;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "BlackScrim", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "BlackScrimmed", "systemuicontroller_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kk3.c */
/* loaded from: classes10.dex */
public final class C40681c {

    /* renamed from: a */
    public static final long f158311a = ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.3f, null, 16, null);

    /* renamed from: b */
    @NotNull
    public static final Function1<Color, Color> f158312b = a.f158313d;

    /* compiled from: SystemUiController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "original", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: kk3.c$a */
    public static final class a extends Lambda implements Function1<Color, Color> {

        /* renamed from: d */
        public static final a f158313d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final long m122226a(long j14) {
            return ColorKt.m279780compositeOverOWjLjI(C40681c.f158311a, j14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Color invoke(Color color) {
            return Color.m13116j(m122226a(color.getValue()));
        }
    }

    /* renamed from: c */
    public static final Window m122223c(Context context) {
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        return ((Activity) context).getWindow();
    }

    /* renamed from: d */
    public static final Window m122224d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1009281237);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1009281237, i14, -1, "com.google.accompanist.systemuicontroller.findWindow (SystemUiController.kt:192)");
        }
        ViewParent parent = ((View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k())).getParent();
        InterfaceC3633g interfaceC3633g = parent instanceof InterfaceC3633g ? (InterfaceC3633g) parent : null;
        Window window = interfaceC3633g != null ? interfaceC3633g.getWindow() : null;
        if (window == null) {
            Context context = ((View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k())).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            window = m122223c(context);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return window;
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC40680b m122225e(Window window, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12197N(-715745933);
        if ((i15 & 1) != 0) {
            window = m122224d(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-715745933, i14, -1, "com.google.accompanist.systemuicontroller.rememberSystemUiController (SystemUiController.kt:185)");
        }
        View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        interfaceC3048a.mo12197N(511388516);
        boolean zMo12268t = interfaceC3048a.mo12268t(view) | interfaceC3048a.mo12268t(window);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C40679a(view, window);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C40679a c40679a = (C40679a) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c40679a;
    }
}
