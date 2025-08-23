package com.expediagroup.egds.components.search_experience.composables;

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
import kotlin.C6470b;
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

/* compiled from: FullScreenOverlay.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0003\u0018\u00002\u00020\u0001:\u0001\"B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R$\u00104\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00078\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u00103R7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lcom/expediagroup/egds/components/search_experience/composables/FullScreenOverlay;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/view/View;", "composeView", "Lkotlin/Function0;", "", "onBackPressed", "", "insetTopPaddingEnabled", "insetBottomPaddingEnabled", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;ZZ)V", "Landroid/view/WindowManager$LayoutParams;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/view/WindowManager$LayoutParams;", "Content", "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "content", "d", "(Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "e", "()V", "b", "Landroid/view/WindowInsets;", "insets", "Lcom/expediagroup/egds/components/search_experience/composables/FullScreenOverlay$c;", "paddingType", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/WindowInsets;Lcom/expediagroup/egds/components/search_experience/composables/FullScreenOverlay$c;)I", "Landroid/view/View;", "Lkotlin/jvm/functions/Function0;", PhoneLaunchActivity.TAG, "Z", "g", "Landroid/view/WindowManager;", "h", "Landroid/view/WindowManager;", "windowManager", "i", "Landroid/view/WindowManager$LayoutParams;", Navigation.CAR_SEARCH_PARAMS, "<set-?>", "j", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "shouldCreateCompositionOnAttachedToWindow", "k", "Ln0/i1;", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
/* loaded from: classes9.dex */
final class FullScreenOverlay extends AbstractComposeView {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View composeView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onBackPressed;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean insetTopPaddingEnabled;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean insetBottomPaddingEnabled;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final WindowManager windowManager;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final WindowManager.LayoutParams params;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean shouldCreateCompositionOnAttachedToWindow;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 content;

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.FullScreenOverlay$a */
    public static final class C18508a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f59901e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18508a(int i14) {
            super(2);
            this.f59901e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            FullScreenOverlay.this.Content(interfaceC3048a, C53512x1.m167679a(this.f59901e | 1));
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.FullScreenOverlay$b */
    public /* synthetic */ class C18509b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f59902a;

        static {
            int[] iArr = new int[EnumC18510c.values().length];
            try {
                iArr[EnumC18510c.f59903d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18510c.f59904e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC18510c.f59905f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC18510c.f59906g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f59902a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expediagroup/egds/components/search_experience/composables/FullScreenOverlay$c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.FullScreenOverlay$c */
    public static final class EnumC18510c {

        /* renamed from: d */
        public static final EnumC18510c f59903d = new EnumC18510c("TOP", 0);

        /* renamed from: e */
        public static final EnumC18510c f59904e = new EnumC18510c("BOTTOM", 1);

        /* renamed from: f */
        public static final EnumC18510c f59905f = new EnumC18510c("LEFT", 2);

        /* renamed from: g */
        public static final EnumC18510c f59906g = new EnumC18510c("RIGHT", 3);

        /* renamed from: h */
        public static final /* synthetic */ EnumC18510c[] f59907h;

        /* renamed from: i */
        public static final /* synthetic */ EnumEntries f59908i;

        static {
            EnumC18510c[] enumC18510cArrM46724a = m46724a();
            f59907h = enumC18510cArrM46724a;
            f59908i = EnumEntriesKt.m123683a(enumC18510cArrM46724a);
        }

        public EnumC18510c(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ EnumC18510c[] m46724a() {
            return new EnumC18510c[]{f59903d, f59904e, f59905f, f59906g};
        }

        public static EnumC18510c valueOf(String str) {
            return (EnumC18510c) Enum.valueOf(EnumC18510c.class, str);
        }

        public static EnumC18510c[] values() {
            return (EnumC18510c[]) f59907h.clone();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FullScreenOverlay(@NotNull View composeView, @NotNull Function0<Unit> onBackPressed, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Context context = composeView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context, null, 0, 6, null);
        this.composeView = composeView;
        this.onBackPressed = onBackPressed;
        this.insetTopPaddingEnabled = z14;
        this.insetBottomPaddingEnabled = z15;
        Object systemService = composeView.getContext().getSystemService("window");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.params = m46719a();
        setId(R.id.content);
        C90393j1.m18708b(this, C90393j1.m18707a(composeView));
        C90394k1.m18713b(this, C90394k1.m18712a(composeView));
        C90395a.m22834b(this, C90395a.m22833a(composeView));
        this.content = C53513x2.m167685f(C6470b.f33674a.m28080a(), null, 2, null);
    }

    /* renamed from: a */
    private final WindowManager.LayoutParams m46719a() {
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
        if (this.insetTopPaddingEnabled || this.insetBottomPaddingEnabled) {
            Context context = this.composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityM46730f = C18511a.m46730f(context);
            if (activityM46730f != null && (window = activityM46730f.getWindow()) != null && (decorView = window.getDecorView()) != null && (rootWindowInsets = decorView.getRootWindowInsets()) != null) {
                Intrinsics.m123812g(rootWindowInsets);
                setPadding(0, this.insetTopPaddingEnabled ? m46721c(rootWindowInsets, EnumC18510c.f59903d) : 0, 0, this.insetBottomPaddingEnabled ? m46721c(rootWindowInsets, EnumC18510c.f59904e) : 0);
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
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1895191269);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1895191269, i14, -1, "com.expediagroup.egds.components.search_experience.composables.FullScreenOverlay.Content (FullScreenOverlay.kt:214)");
        }
        getContent().invoke(interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C18508a(i14));
        }
    }

    /* renamed from: b */
    public final void m46720b() {
        disposeComposition();
        C90393j1.m18708b(this, C90393j1.m18707a(this));
        this.windowManager.removeViewImmediate(this);
    }

    /* renamed from: c */
    public final int m46721c(WindowInsets insets, EnumC18510c paddingType) {
        if (Build.VERSION.SDK_INT < 30) {
            int i14 = C18509b.f59902a[paddingType.ordinal()];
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
        int i15 = C18509b.f59902a[paddingType.ordinal()];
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
    public final void m46722d(@NotNull AbstractC3050c parent, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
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
        }
        return super.dispatchKeyEvent(event);
    }

    /* renamed from: e */
    public final void m46723e() {
        this.windowManager.addView(this, this.params);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }
}
