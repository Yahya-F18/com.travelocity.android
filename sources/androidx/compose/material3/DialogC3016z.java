package androidx.compose.material3;

import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.platform.InterfaceC3470g3;
import androidx.compose.p019ui.window.EnumC3641o;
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
import kotlin.C76878a;
import kotlin.C76926m;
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
import p423m3.C46084r2;
import xv3.InterfaceC84103o0;

/* compiled from: ModalBottomSheet.android.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002Ba\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010$J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010.R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00100R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00102R\u001a\u00106\u001a\u0002048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u00105\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00067"}, m122960d2 = {"Landroidx/compose/material3/z;", "Landroidx/activity/k;", "Landroidx/compose/ui/platform/g3;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/material3/b0;", "properties", "Landroid/view/View;", "composeView", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Ljava/util/UUID;", "dialogId", "Lv/a;", "", "Lv/m;", "predictiveBackProgress", "Lxv3/o0;", "scope", "", "darkThemeEnabled", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/b0;Landroid/view/View;Ll2/t;Ll2/d;Ljava/util/UUID;Lv/a;Lxv3/o0;Z)V", PhoneLaunchActivity.TAG, "(Ll2/t;)V", "Landroidx/compose/runtime/c;", "parentComposition", "children", "e", "(Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", "h", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/b0;Ll2/t;)V", "d", "()V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "Landroidx/compose/ui/window/o;", "securePolicy", "g", "(Landroidx/compose/ui/window/o;)V", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/material3/b0;", "Landroid/view/View;", "Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "dialogLayout", "Ll2/h;", "F", "maxSupportedElevation", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.z */
/* loaded from: classes.dex */
public final class DialogC3016z extends DialogC1512k implements InterfaceC3470g3 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onDismissRequest;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C2926b0 properties;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final View composeView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ModalBottomSheetDialogLayout dialogLayout;

    /* renamed from: h, reason: from kotlin metadata */
    public final float maxSupportedElevation;

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/compose/material3/z$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.z$a */
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(@NotNull View view, @NotNull Outline result) {
            result.setRect(0, 0, view.getWidth(), view.getHeight());
            result.setAlpha(0.0f);
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/activity/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/activity/s;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.z$b */
    public static final class b extends Lambda implements Function1<AbstractC1524s, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m12133a(@NotNull AbstractC1524s abstractC1524s) {
            if (DialogC3016z.this.properties.getShouldDismissOnBackPress()) {
                DialogC3016z.this.onDismissRequest.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC1524s abstractC1524s) {
            m12133a(abstractC1524s);
            return Unit.f159932a;
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.z$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17557a;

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
            f17557a = iArr;
        }
    }

    public DialogC3016z(@NotNull Function0<Unit> function0, @NotNull C2926b0 c2926b0, @NotNull View view, @NotNull EnumC42771t enumC42771t, @NotNull InterfaceC42755d interfaceC42755d, @NotNull UUID uuid, @NotNull C76878a<Float, C76926m> c76878a, @NotNull InterfaceC84103o0 interfaceC84103o0, boolean z14) {
        super(new ContextThemeWrapper(view.getContext(), C2867R.style.EdgeToEdgeFloatingDialogWindowTheme), 0, 2, null);
        this.onDismissRequest = function0;
        this.properties = c2926b0;
        this.composeView = view;
        float fM134762p = C42759h.m134762p(8);
        this.maxSupportedElevation = fM134762p;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        C46079q1.m145380b(window, false);
        ModalBottomSheetDialogLayout modalBottomSheetDialogLayout = new ModalBottomSheetDialogLayout(getContext(), window, this.properties.getShouldDismissOnBackPress(), this.onDismissRequest, c76878a, interfaceC84103o0);
        modalBottomSheetDialogLayout.setTag(C3067R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        modalBottomSheetDialogLayout.setClipChildren(false);
        modalBottomSheetDialogLayout.setElevation(interfaceC42755d.mo6765w1(fM134762p));
        modalBottomSheetDialogLayout.setOutlineProvider(new a());
        this.dialogLayout = modalBottomSheetDialogLayout;
        setContentView(modalBottomSheetDialogLayout);
        C90393j1.m18708b(modalBottomSheetDialogLayout, C90393j1.m18707a(view));
        C90394k1.m18713b(modalBottomSheetDialogLayout, C90394k1.m18712a(view));
        C90395a.m22834b(modalBottomSheetDialogLayout, C90395a.m22833a(view));
        m12132h(this.onDismissRequest, this.properties, enumC42771t);
        C46084r2 c46084r2M145379a = C46079q1.m145379a(window, window.getDecorView());
        c46084r2M145379a.m145425e(!z14);
        c46084r2M145379a.m145424d(!z14);
        C1527v.m4823b(getOnBackPressedDispatcher(), this, false, new b(), 2, null);
    }

    /* renamed from: f */
    private final void m12128f(EnumC42771t layoutDirection) {
        ModalBottomSheetDialogLayout modalBottomSheetDialogLayout = this.dialogLayout;
        int i14 = c.f17557a[layoutDirection.ordinal()];
        int i15 = 1;
        if (i14 == 1) {
            i15 = 0;
        } else if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        modalBottomSheetDialogLayout.setLayoutDirection(i15);
    }

    /* renamed from: d */
    public final void m12129d() {
        this.dialogLayout.disposeComposition();
    }

    /* renamed from: e */
    public final void m12130e(@NotNull AbstractC3050c parentComposition, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> children) {
        this.dialogLayout.m11399c(parentComposition, children);
    }

    /* renamed from: g */
    public final void m12131g(EnumC3641o securePolicy) {
        boolean zM11603f = C2929c0.m11603f(securePolicy, C2929c0.m11602e(this.composeView));
        Window window = getWindow();
        Intrinsics.m123812g(window);
        window.setFlags(zM11603f ? 8192 : -8193, Segment.SIZE);
    }

    /* renamed from: h */
    public final void m12132h(@NotNull Function0<Unit> onDismissRequest, @NotNull C2926b0 properties, @NotNull EnumC42771t layoutDirection) {
        this.onDismissRequest = onDismissRequest;
        this.properties = properties;
        m12131g(properties.getSecurePolicy());
        m12128f(layoutDirection);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent) {
            this.onDismissRequest.invoke();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }
}
