package p402l8;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p313i8.C33813a;
import p339j8.C36229d;
import p339j8.C36230e;
import p531q8.C62090a;

/* compiled from: SafeWindowLayoutComponentProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0001¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0006\u0012\u0002\b\u00030\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0006\u0012\u0002\b\u00030\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006$"}, m122960d2 = {"Ll8/e;", "", "Ljava/lang/ClassLoader;", "loader", "Lj8/d;", "consumerAdapter", "<init>", "(Ljava/lang/ClassLoader;Lj8/d;)V", "", "n", "()Z", "i", "j", "e", "o", "k", "l", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/ClassLoader;", "b", "Lj8/d;", "Li8/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li8/a;", "safeWindowExtensionsProvider", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "g", "()Landroidx/window/extensions/layout/WindowLayoutComponent;", "windowLayoutComponent", "Ljava/lang/Class;", PhoneLaunchActivity.TAG, "()Ljava/lang/Class;", "foldingFeatureClass", "h", "windowLayoutComponentClass", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l8.e */
/* loaded from: classes12.dex */
public final class C43231e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ClassLoader loader;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C36229d consumerAdapter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C33813a safeWindowExtensionsProvider;

    /* compiled from: SafeWindowLayoutComponentProvider.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l8.e$a */
    public static final class a extends Lambda implements Function0<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
            /*
                r4 = this;
                l8.e r4 = p402l8.C43231e.this
                java.lang.Class r4 = p402l8.C43231e.m136424b(r4)
                java.lang.String r0 = "getBounds"
                r1 = 0
                java.lang.reflect.Method r0 = r4.getMethod(r0, r1)
                java.lang.String r2 = "getType"
                java.lang.reflect.Method r2 = r4.getMethod(r2, r1)
                java.lang.String r3 = "getState"
                java.lang.reflect.Method r4 = r4.getMethod(r3, r1)
                q8.a r1 = p531q8.C62090a.f246903a
                java.lang.String r3 = "getBoundsMethod"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
                java.lang.Class<android.graphics.Rect> r3 = android.graphics.Rect.class
                kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.m123839c(r3)
                boolean r3 = r1.m193488c(r0, r3)
                if (r3 == 0) goto L60
                boolean r0 = r1.m193489d(r0)
                if (r0 == 0) goto L60
                java.lang.String r0 = "getTypeMethod"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                java.lang.Class r0 = java.lang.Integer.TYPE
                kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.m123839c(r0)
                boolean r3 = r1.m193488c(r2, r3)
                if (r3 == 0) goto L60
                boolean r2 = r1.m193489d(r2)
                if (r2 == 0) goto L60
                java.lang.String r2 = "getStateMethod"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.m123839c(r0)
                boolean r0 = r1.m193488c(r4, r0)
                if (r0 == 0) goto L60
                boolean r4 = r1.m193489d(r4)
                if (r4 == 0) goto L60
                r4 = 1
                goto L61
            L60:
                r4 = 0
            L61:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p402l8.C43231e.a.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: SafeWindowLayoutComponentProvider.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l8.e$b */
    public static final class b extends Lambda implements Function0<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
            /*
                r3 = this;
                l8.e r0 = p402l8.C43231e.this
                j8.d r0 = p402l8.C43231e.m136423a(r0)
                java.lang.Class r0 = r0.m108355b()
                if (r0 != 0) goto Lf
                java.lang.Boolean r3 = java.lang.Boolean.FALSE
                return r3
            Lf:
                l8.e r3 = p402l8.C43231e.this
                java.lang.Class r3 = p402l8.C43231e.m136426d(r3)
                java.lang.Class<android.app.Activity> r1 = android.app.Activity.class
                java.lang.Class[] r1 = new java.lang.Class[]{r1, r0}
                java.lang.String r2 = "addWindowLayoutInfoListener"
                java.lang.reflect.Method r1 = r3.getMethod(r2, r1)
                java.lang.String r2 = "removeWindowLayoutInfoListener"
                java.lang.Class[] r0 = new java.lang.Class[]{r0}
                java.lang.reflect.Method r3 = r3.getMethod(r2, r0)
                q8.a r0 = p531q8.C62090a.f246903a
                java.lang.String r2 = "addListenerMethod"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                boolean r1 = r0.m193489d(r1)
                if (r1 == 0) goto L45
                java.lang.String r1 = "removeListenerMethod"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
                boolean r3 = r0.m193489d(r3)
                if (r3 == 0) goto L45
                r3 = 1
                goto L46
            L45:
                r3 = 0
            L46:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: p402l8.C43231e.b.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: SafeWindowLayoutComponentProvider.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l8.e$c */
    public static final class c extends Lambda implements Function0<Boolean> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0038  */
        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
            /*
                r3 = this;
                l8.e r3 = p402l8.C43231e.this
                java.lang.Class r3 = p402l8.C43231e.m136426d(r3)
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Class<androidx.window.extensions.core.util.function.Consumer> r1 = androidx.window.extensions.core.util.function.Consumer.class
                java.lang.Class[] r0 = new java.lang.Class[]{r0, r1}
                java.lang.String r2 = "addWindowLayoutInfoListener"
                java.lang.reflect.Method r0 = r3.getMethod(r2, r0)
                java.lang.String r2 = "removeWindowLayoutInfoListener"
                java.lang.Class[] r1 = new java.lang.Class[]{r1}
                java.lang.reflect.Method r3 = r3.getMethod(r2, r1)
                q8.a r1 = p531q8.C62090a.f246903a
                java.lang.String r2 = "addListenerMethod"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                boolean r0 = r1.m193489d(r0)
                if (r0 == 0) goto L38
                java.lang.String r0 = "removeListenerMethod"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                boolean r3 = r1.m193489d(r3)
                if (r3 == 0) goto L38
                r3 = 1
                goto L39
            L38:
                r3 = 0
            L39:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: p402l8.C43231e.c.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: SafeWindowLayoutComponentProvider.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l8.e$d */
    public static final class d extends Lambda implements Function0<Boolean> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() throws NoSuchMethodException, SecurityException, ClassNotFoundException {
            Method getWindowLayoutComponentMethod = C43231e.this.safeWindowExtensionsProvider.m100567c().getMethod("getWindowLayoutComponent", null);
            Class<?> clsM136430h = C43231e.this.m136430h();
            C62090a c62090a = C62090a.f246903a;
            Intrinsics.checkNotNullExpressionValue(getWindowLayoutComponentMethod, "getWindowLayoutComponentMethod");
            return Boolean.valueOf(c62090a.m193489d(getWindowLayoutComponentMethod) && c62090a.m193487b(getWindowLayoutComponentMethod, clsM136430h));
        }
    }

    public C43231e(@NotNull ClassLoader loader, @NotNull C36229d consumerAdapter) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(consumerAdapter, "consumerAdapter");
        this.loader = loader;
        this.consumerAdapter = consumerAdapter;
        this.safeWindowExtensionsProvider = new C33813a(loader);
    }

    /* renamed from: e */
    public final boolean m136427e() {
        if (!m136436n()) {
            return false;
        }
        int iM108363a = C36230e.f139023a.m108363a();
        if (iM108363a == 1) {
            return m136431i();
        }
        if (2 > iM108363a || iM108363a > Integer.MAX_VALUE) {
            return false;
        }
        return m136432j();
    }

    /* renamed from: f */
    public final Class<?> m136428f() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.loader.loadClass("androidx.window.extensions.layout.FoldingFeature");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
        return clsLoadClass;
    }

    /* renamed from: g */
    public final WindowLayoutComponent m136429g() {
        if (!m136427e()) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public final Class<?> m136430h() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.loader.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
        return clsLoadClass;
    }

    /* renamed from: i */
    public final boolean m136431i() {
        return m136434l();
    }

    /* renamed from: j */
    public final boolean m136432j() {
        return m136431i() && m136435m();
    }

    /* renamed from: k */
    public final boolean m136433k() {
        return C62090a.m193485e("FoldingFeature class is not valid", new a());
    }

    /* renamed from: l */
    public final boolean m136434l() {
        return C62090a.m193485e("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new b());
    }

    /* renamed from: m */
    public final boolean m136435m() {
        return C62090a.m193485e("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new c());
    }

    /* renamed from: n */
    public final boolean m136436n() {
        return this.safeWindowExtensionsProvider.m100570f() && m136437o() && m136433k();
    }

    /* renamed from: o */
    public final boolean m136437o() {
        return C62090a.m193485e("WindowExtensions#getWindowLayoutComponent is not valid", new d());
    }
}
