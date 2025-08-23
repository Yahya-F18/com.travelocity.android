package androidx.compose.p019ui.window;

import android.R;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.platform.InterfaceC3470g3;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC1524s;
import androidx.view.C1527v;
import androidx.view.C90393j1;
import androidx.view.C90394k1;
import androidx.view.C90395a;
import androidx.view.DialogC1512k;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p423m3.C46079q1;

/* compiled from: AndroidDialog.android.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010 R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u001a\u00100\u001a\u00020.8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00102\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m122960d2 = {"Landroidx/compose/ui/window/h;", "Landroidx/activity/k;", "Landroidx/compose/ui/platform/g3;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/f;", "properties", "Landroid/view/View;", "composeView", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Ljava/util/UUID;", "dialogId", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/f;Landroid/view/View;Ll2/t;Ll2/d;Ljava/util/UUID;)V", "g", "(Ll2/t;)V", "Landroidx/compose/ui/window/o;", "securePolicy", "h", "(Landroidx/compose/ui/window/o;)V", "Landroidx/compose/runtime/c;", "parentComposition", "children", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", "i", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/f;Ll2/t;)V", "e", "()V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "d", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/window/f;", "Landroid/view/View;", "Landroidx/compose/ui/window/DialogLayout;", "Landroidx/compose/ui/window/DialogLayout;", "dialogLayout", "Ll2/h;", "F", "maxSupportedElevation", "", "I", "defaultSoftInputMode", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.window.h */
/* loaded from: classes.dex */
public final class DialogC3634h extends DialogC1512k implements InterfaceC3470g3 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onDismissRequest;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C3632f properties;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final View composeView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final DialogLayout dialogLayout;

    /* renamed from: h, reason: from kotlin metadata */
    public final float maxSupportedElevation;

    /* renamed from: i, reason: from kotlin metadata */
    public final int defaultSoftInputMode;

    /* compiled from: AndroidDialog.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/compose/ui/window/h$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.h$a */
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(@NotNull View view, @NotNull Outline result) {
            result.setRect(0, 0, view.getWidth(), view.getHeight());
            result.setAlpha(0.0f);
        }
    }

    /* compiled from: AndroidDialog.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/activity/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/activity/s;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.window.h$b */
    public static final class b extends Lambda implements Function1<AbstractC1524s, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m15553a(@NotNull AbstractC1524s abstractC1524s) {
            if (DialogC3634h.this.properties.getDismissOnBackPress()) {
                DialogC3634h.this.onDismissRequest.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC1524s abstractC1524s) {
            m15553a(abstractC1524s);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidDialog.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.h$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20164a;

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
            f20164a = iArr;
        }
    }

    public DialogC3634h(@NotNull Function0<Unit> function0, @NotNull C3632f c3632f, @NotNull View view, @NotNull EnumC42771t enumC42771t, @NotNull InterfaceC42755d interfaceC42755d, @NotNull UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), (Build.VERSION.SDK_INT >= 31 || c3632f.getDecorFitsSystemWindows()) ? C3067R.style.DialogWindowTheme : C3067R.style.FloatingDialogWindowTheme), 0, 2, null);
        this.onDismissRequest = function0;
        this.properties = c3632f;
        this.composeView = view;
        float fM134762p = C42759h.m134762p(8);
        this.maxSupportedElevation = fM134762p;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        this.defaultSoftInputMode = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        C46079q1.m145380b(window, this.properties.getDecorFitsSystemWindows());
        DialogLayout dialogLayout = new DialogLayout(getContext(), window);
        dialogLayout.setTag(C3067R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        dialogLayout.setClipChildren(false);
        dialogLayout.setElevation(interfaceC42755d.mo6765w1(fM134762p));
        dialogLayout.setOutlineProvider(new a());
        this.dialogLayout = dialogLayout;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            m15545b(viewGroup);
        }
        setContentView(dialogLayout);
        C90393j1.m18708b(dialogLayout, C90393j1.m18707a(view));
        C90394k1.m18713b(dialogLayout, C90394k1.m18712a(view));
        C90395a.m22834b(dialogLayout, C90395a.m22833a(view));
        m15552i(this.onDismissRequest, this.properties, enumC42771t);
        C1527v.m4823b(getOnBackPressedDispatcher(), this, false, new b(), 2, null);
    }

    /* renamed from: b */
    public static final void m15545b(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof DialogLayout) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = viewGroup.getChildAt(i14);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                m15545b(viewGroup2);
            }
        }
    }

    /* renamed from: g */
    private final void m15548g(EnumC42771t layoutDirection) {
        DialogLayout dialogLayout = this.dialogLayout;
        int i14 = c.f20164a[layoutDirection.ordinal()];
        int i15 = 1;
        if (i14 == 1) {
            i15 = 0;
        } else if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        dialogLayout.setLayoutDirection(i15);
    }

    /* renamed from: h */
    private final void m15549h(EnumC3641o securePolicy) {
        boolean zM15564a = C3642p.m15564a(securePolicy, AndroidPopup_androidKt.m15500j(this.composeView));
        Window window = getWindow();
        Intrinsics.m123812g(window);
        window.setFlags(zM15564a ? 8192 : -8193, Segment.SIZE);
    }

    /* renamed from: e */
    public final void m15550e() {
        this.dialogLayout.disposeComposition();
    }

    /* renamed from: f */
    public final void m15551f(@NotNull AbstractC3050c parentComposition, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> children) {
        this.dialogLayout.m15513b(parentComposition, children);
    }

    /* renamed from: i */
    public final void m15552i(@NotNull Function0<Unit> onDismissRequest, @NotNull C3632f properties, @NotNull EnumC42771t layoutDirection) {
        Window window;
        this.onDismissRequest = onDismissRequest;
        this.properties = properties;
        m15549h(properties.getSecurePolicy());
        m15548g(layoutDirection);
        if (properties.getUsePlatformDefaultWidth() && !this.dialogLayout.getUsePlatformDefaultWidth() && (window = getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        this.dialogLayout.m15514c(properties.getUsePlatformDefaultWidth());
        if (Build.VERSION.SDK_INT < 31) {
            if (properties.getDecorFitsSystemWindows()) {
                Window window2 = getWindow();
                if (window2 != null) {
                    window2.setSoftInputMode(this.defaultSoftInputMode);
                    return;
                }
                return;
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setSoftInputMode(16);
            }
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent && this.properties.getDismissOnClickOutside()) {
            this.onDismissRequest.invoke();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }
}
