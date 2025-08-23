package com.expediagroup.egds.components.core.composables.sheet;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90393j1;
import androidx.view.C90394k1;
import androidx.view.C90395a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import za3.C87003c;

/* compiled from: FullScreenOverlay.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001:\u0001!B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010&R$\u00104\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00078\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u00103R7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/sheet/EGDSFullScreenOverlay;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/view/View;", "composeView", "Lkotlin/Function0;", "", "onBackPressed", "", "insetPaddingEnabled", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Z)V", "Landroid/view/WindowManager$LayoutParams;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/view/WindowManager$LayoutParams;", "Content", "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "content", "d", "(Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "e", "()V", "b", "Landroid/view/WindowInsets;", "insets", "Lcom/expediagroup/egds/components/core/composables/sheet/EGDSFullScreenOverlay$c;", "paddingType", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/WindowInsets;Lcom/expediagroup/egds/components/core/composables/sheet/EGDSFullScreenOverlay$c;)I", "Landroid/view/View;", "Lkotlin/jvm/functions/Function0;", PhoneLaunchActivity.TAG, "Z", "Landroid/view/WindowManager;", "g", "Landroid/view/WindowManager;", "windowManager", "h", "Landroid/view/WindowManager$LayoutParams;", Navigation.CAR_SEARCH_PARAMS, "i", "wasDismissed", "<set-?>", "j", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "shouldCreateCompositionOnAttachedToWindow", "k", "Ln0/i1;", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
/* loaded from: classes7.dex */
final class EGDSFullScreenOverlay extends AbstractComposeView {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View composeView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onBackPressed;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean insetPaddingEnabled;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final WindowManager windowManager;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final WindowManager.LayoutParams params;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean wasDismissed;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean shouldCreateCompositionOnAttachedToWindow;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 content;

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.sheet.EGDSFullScreenOverlay$a */
    public static final class C18456a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f58172e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18456a(int i14) {
            super(2);
            this.f58172e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSFullScreenOverlay.this.Content(interfaceC3048a, C53512x1.m167679a(this.f58172e | 1));
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.sheet.EGDSFullScreenOverlay$b */
    public /* synthetic */ class C18457b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f58173a;

        static {
            int[] iArr = new int[EnumC18458c.values().length];
            try {
                iArr[EnumC18458c.f58174d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18458c.f58175e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC18458c.f58176f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC18458c.f58177g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f58173a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/sheet/EGDSFullScreenOverlay$c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.sheet.EGDSFullScreenOverlay$c */
    public static final class EnumC18458c {

        /* renamed from: d */
        public static final EnumC18458c f58174d = new EnumC18458c("TOP", 0);

        /* renamed from: e */
        public static final EnumC18458c f58175e = new EnumC18458c("BOTTOM", 1);

        /* renamed from: f */
        public static final EnumC18458c f58176f = new EnumC18458c("LEFT", 2);

        /* renamed from: g */
        public static final EnumC18458c f58177g = new EnumC18458c("RIGHT", 3);

        /* renamed from: h */
        public static final /* synthetic */ EnumC18458c[] f58178h;

        /* renamed from: i */
        public static final /* synthetic */ EnumEntries f58179i;

        static {
            EnumC18458c[] enumC18458cArrM46393a = m46393a();
            f58178h = enumC18458cArrM46393a;
            f58179i = EnumEntriesKt.m123683a(enumC18458cArrM46393a);
        }

        public EnumC18458c(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ EnumC18458c[] m46393a() {
            return new EnumC18458c[]{f58174d, f58175e, f58176f, f58177g};
        }

        public static EnumC18458c valueOf(String str) {
            return (EnumC18458c) Enum.valueOf(EnumC18458c.class, str);
        }

        public static EnumC18458c[] values() {
            return (EnumC18458c[]) f58178h.clone();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EGDSFullScreenOverlay(@NotNull View composeView, @NotNull Function0<Unit> onBackPressed, boolean z14) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Context context = composeView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context, null, 0, 6, null);
        this.composeView = composeView;
        this.onBackPressed = onBackPressed;
        this.insetPaddingEnabled = z14;
        Object systemService = composeView.getContext().getSystemService("window");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.params = m46388a();
        setId(R.id.content);
        C90393j1.m18708b(this, C90393j1.m18707a(composeView));
        C90394k1.m18713b(this, C90394k1.m18712a(composeView));
        C90395a.m22834b(this, C90395a.m22833a(composeView));
        this.content = C53513x2.m167685f(C87003c.f359339a.m273019a(), null, 2, null);
    }

    /* renamed from: a */
    private final WindowManager.LayoutParams m46388a() {
        Window window;
        View decorView;
        WindowInsets rootWindowInsets;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 1000;
        layoutParams.token = this.composeView.getApplicationWindowToken();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.setTitle(" ");
        layoutParams.flags = 512;
        if (this.insetPaddingEnabled) {
            Context context = this.composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityM46395b = C18459a.m46395b(context);
            if (activityM46395b != null && (window = activityM46395b.getWindow()) != null && (decorView = window.getDecorView()) != null && (rootWindowInsets = decorView.getRootWindowInsets()) != null) {
                Intrinsics.m123812g(rootWindowInsets);
                setPadding(0, m46390c(rootWindowInsets, EnumC18458c.f58174d), 0, m46390c(rootWindowInsets, EnumC18458c.f58175e));
            }
        }
        return layoutParams;
    }

    private final Function2<InterfaceC3048a, Integer, Unit> getContent() {
        return (Function2) this.content.getValue();
    }

    private final void setContent(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        this.content.setValue(function2);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1579125629);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1579125629, i14, -1, "com.expediagroup.egds.components.core.composables.sheet.EGDSFullScreenOverlay.Content (FullScreenOverlay.kt:108)");
        }
        getContent().invoke(interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C18456a(i14));
        }
    }

    /* renamed from: b */
    public final void m46389b() {
        if (this.wasDismissed) {
            return;
        }
        this.wasDismissed = true;
        disposeComposition();
        C90393j1.m18708b(this, C90393j1.m18707a(this));
        this.windowManager.removeViewImmediate(this);
    }

    /* renamed from: c */
    public final int m46390c(WindowInsets insets, EnumC18458c paddingType) {
        if (Build.VERSION.SDK_INT < 30) {
            int i14 = C18457b.f58173a[paddingType.ordinal()];
            if (i14 == 1) {
                return insets.getSystemWindowInsetTop();
            }
            if (i14 == 2) {
                return insets.getSystemWindowInsetBottom();
            }
            if (i14 == 3) {
                return insets.getSystemWindowInsetLeft();
            }
            if (i14 == 4) {
                return insets.getSystemWindowInsetRight();
            }
            throw new NoWhenBranchMatchedException();
        }
        Insets insets2 = insets.getInsets(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        int i15 = C18457b.f58173a[paddingType.ordinal()];
        if (i15 == 1) {
            return insets2.top;
        }
        if (i15 == 2) {
            return insets2.bottom;
        }
        if (i15 == 3) {
            return insets2.left;
        }
        if (i15 == 4) {
            return insets2.right;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d */
    public final void m46391d(@NotNull AbstractC3050c parent, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(content, "content");
        setParentCompositionContext(parent);
        setContent(content);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        Integer numValueOf = event != null ? Integer.valueOf(event.getKeyCode()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 4) || (numValueOf != null && numValueOf.intValue() == 111)) {
            this.onBackPressed.invoke();
            m46389b();
        }
        return super.dispatchKeyEvent(event);
    }

    /* renamed from: e */
    public final void m46392e() {
        this.windowManager.addView(this, this.params);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }
}
