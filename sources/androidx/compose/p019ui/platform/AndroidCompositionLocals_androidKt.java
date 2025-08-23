package androidx.compose.p019ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import androidx.compose.p019ui.platform.AndroidComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53423d0;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71325d;
import p607t1.C71328g;
import p658v0.C76975c;
import p662v4.C77249d;
import p695w7.InterfaceC78944e;
import p723x0.C81232j;

/* compiled from: AndroidCompositionLocals.android.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\"\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\" \u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019\" \u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00168\u0006¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b)\u0010\u0019\" \u0010/\u001a\b\u0012\u0004\u0012\u00020+0\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u0019¨\u00060²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Lt1/g;", "n", "(Landroid/content/Context;Landroidx/compose/runtime/a;I)Lt1/g;", "Landroid/content/res/Configuration;", "configuration", "Lt1/d;", "m", "(Landroid/content/Context;Landroid/content/res/Configuration;Landroidx/compose/runtime/a;I)Lt1/d;", "", "name", "", "l", "(Ljava/lang/String;)Ljava/lang/Void;", "Ln0/u1;", "Ln0/u1;", PhoneLaunchActivity.TAG, "()Ln0/u1;", "LocalConfiguration", "b", "g", "LocalContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "LocalImageVectorCache", "d", "i", "LocalResourceIdCache", "Lw7/e;", "e", "j", "LocalSavedStateRegistryOwner", "Landroid/view/View;", "k", "LocalView", "Landroidx/lifecycle/x;", "getLocalLifecycleOwner", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<Configuration> f19350a = C53482q.m167588d(null, C3415a.f19356d, 1, null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<Context> f19351b = C53482q.m167590f(C3416b.f19357d);

    /* renamed from: c */
    @NotNull
    public static final AbstractC53500u1<C71325d> f19352c = C53482q.m167590f(C3417c.f19358d);

    /* renamed from: d */
    @NotNull
    public static final AbstractC53500u1<C71328g> f19353d = C53482q.m167590f(C3418d.f19359d);

    /* renamed from: e */
    @NotNull
    public static final AbstractC53500u1<InterfaceC78944e> f19354e = C53482q.m167590f(C3419e.f19360d);

    /* renamed from: f */
    @NotNull
    public static final AbstractC53500u1<View> f19355f = C53482q.m167590f(C3420f.f19361d);

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/content/res/Configuration;", "g", "()Landroid/content/res/Configuration;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$a */
    public static final class C3415a extends Lambda implements Function0<Configuration> {

        /* renamed from: d */
        public static final C3415a f19356d = new C3415a();

        public C3415a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke() {
            AndroidCompositionLocals_androidKt.m14825l("LocalConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/content/Context;", "g", "()Landroid/content/Context;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$b */
    public static final class C3416b extends Lambda implements Function0<Context> {

        /* renamed from: d */
        public static final C3416b f19357d = new C3416b();

        public C3416b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Context invoke() {
            AndroidCompositionLocals_androidKt.m14825l("LocalContext");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lt1/d;", "g", "()Lt1/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$c */
    public static final class C3417c extends Lambda implements Function0<C71325d> {

        /* renamed from: d */
        public static final C3417c f19358d = new C3417c();

        public C3417c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C71325d invoke() {
            AndroidCompositionLocals_androidKt.m14825l("LocalImageVectorCache");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lt1/g;", "g", "()Lt1/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$d */
    public static final class C3418d extends Lambda implements Function0<C71328g> {

        /* renamed from: d */
        public static final C3418d f19359d = new C3418d();

        public C3418d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C71328g invoke() {
            AndroidCompositionLocals_androidKt.m14825l("LocalResourceIdCache");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lw7/e;", "g", "()Lw7/e;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$e */
    public static final class C3419e extends Lambda implements Function0<InterfaceC78944e> {

        /* renamed from: d */
        public static final C3419e f19360d = new C3419e();

        public C3419e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC78944e invoke() {
            AndroidCompositionLocals_androidKt.m14825l("LocalSavedStateRegistryOwner");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/view/View;", "g", "()Landroid/view/View;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$f */
    public static final class C3420f extends Lambda implements Function0<View> {

        /* renamed from: d */
        public static final C3420f f19361d = new C3420f();

        public C3420f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            AndroidCompositionLocals_androidKt.m14825l("LocalView");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/res/Configuration;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Configuration;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$g */
    public static final class C3421g extends Lambda implements Function1<Configuration, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Configuration> f19362d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3421g(InterfaceC53449i1<Configuration> interfaceC53449i1) {
            super(1);
            this.f19362d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m14834a(@NotNull Configuration configuration) {
            AndroidCompositionLocals_androidKt.m14816c(this.f19362d, new Configuration(configuration));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Configuration configuration) {
            m14834a(configuration);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$h */
    public static final class C3422h extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C3468g1 f19363d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$h$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$h$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C3468g1 f19364a;

            public a(C3468g1 c3468g1) {
                this.f19364a = c3468g1;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f19364a.m15049d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3422h(C3468g1 c3468g1) {
            super(1);
            this.f19363d = c3468g1;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            return new a(this.f19363d);
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$i */
    public static final class C3423i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AndroidComposeView f19365d;

        /* renamed from: e */
        public final /* synthetic */ C3512p0 f19366e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f19367f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3423i(AndroidComposeView androidComposeView, C3512p0 c3512p0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f19365d = androidComposeView;
            this.f19366e = c3512p0;
            this.f19367f = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1471621628, i14, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:131)");
            }
            C3448c1.m14920a(this.f19365d, this.f19366e, this.f19367f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$j */
    public static final class C3424j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AndroidComposeView f19368d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f19369e;

        /* renamed from: f */
        public final /* synthetic */ int f19370f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3424j(AndroidComposeView androidComposeView, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f19368d = androidComposeView;
            this.f19369e = function2;
            this.f19370f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AndroidCompositionLocals_androidKt.m14814a(this.f19368d, this.f19369e, interfaceC3048a, C53512x1.m167679a(this.f19370f | 1));
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$k */
    public static final class C3425k extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ Context f19371d;

        /* renamed from: e */
        public final /* synthetic */ ComponentCallbacks2C3426l f19372e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$k$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$k$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ Context f19373a;

            /* renamed from: b */
            public final /* synthetic */ ComponentCallbacks2C3426l f19374b;

            public a(Context context, ComponentCallbacks2C3426l componentCallbacks2C3426l) {
                this.f19373a = context;
                this.f19374b = componentCallbacks2C3426l;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f19373a.getApplicationContext().unregisterComponentCallbacks(this.f19374b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3425k(Context context, ComponentCallbacks2C3426l componentCallbacks2C3426l) {
            super(1);
            this.f19371d = context;
            this.f19372e = componentCallbacks2C3426l;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f19371d.getApplicationContext().registerComponentCallbacks(this.f19372e);
            return new a(this.f19371d, this.f19372e);
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$l", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "configuration", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", BranchConstants.BRANCH_EVENT_LEVEL, "onTrimMemory", "(I)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$l */
    public static final class ComponentCallbacks2C3426l implements ComponentCallbacks2 {

        /* renamed from: d */
        public final /* synthetic */ Configuration f19375d;

        /* renamed from: e */
        public final /* synthetic */ C71325d f19376e;

        public ComponentCallbacks2C3426l(Configuration configuration, C71325d c71325d) {
            this.f19375d = configuration;
            this.f19376e = c71325d;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NotNull Configuration configuration) {
            this.f19376e.m223043c(this.f19375d.updateFrom(configuration));
            this.f19375d.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f19376e.m223041a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            this.f19376e.m223041a();
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$m */
    public static final class C3427m extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ Context f19377d;

        /* renamed from: e */
        public final /* synthetic */ ComponentCallbacks2C3428n f19378e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$m$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$m$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ Context f19379a;

            /* renamed from: b */
            public final /* synthetic */ ComponentCallbacks2C3428n f19380b;

            public a(Context context, ComponentCallbacks2C3428n componentCallbacks2C3428n) {
                this.f19379a = context;
                this.f19380b = componentCallbacks2C3428n;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f19379a.getApplicationContext().unregisterComponentCallbacks(this.f19380b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3427m(Context context, ComponentCallbacks2C3428n componentCallbacks2C3428n) {
            super(1);
            this.f19377d = context;
            this.f19378e = componentCallbacks2C3428n;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f19377d.getApplicationContext().registerComponentCallbacks(this.f19378e);
            return new a(this.f19377d, this.f19378e);
        }
    }

    /* compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$n", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", BranchConstants.BRANCH_EVENT_LEVEL, "onTrimMemory", "(I)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$n */
    public static final class ComponentCallbacks2C3428n implements ComponentCallbacks2 {

        /* renamed from: d */
        public final /* synthetic */ C71328g f19381d;

        public ComponentCallbacks2C3428n(C71328g c71328g) {
            this.f19381d = c71328g;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NotNull Configuration newConfig) {
            this.f19381d.m223053a();
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f19381d.m223053a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            this.f19381d.m223053a();
        }
    }

    /* renamed from: a */
    public static final void m14814a(@NotNull AndroidComposeView androidComposeView, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1396852028);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(androidComposeView) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1396852028, i15, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:91)");
            }
            Context context = androidComposeView.getContext();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(new Configuration(context.getResources().getConfiguration()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3421g(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            androidComposeView.setConfigurationChangeObserver((Function1) objMo12199O2);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C3512p0(context);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            C3512p0 c3512p0 = (C3512p0) objMo12199O3;
            AndroidComposeView.C3390b viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C3478i1.m15064b(androidComposeView, viewTreeOwners.getSavedStateRegistryOwner());
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            C3468g1 c3468g1 = (C3468g1) objMo12199O4;
            Unit unit = Unit.f159932a;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c3468g1);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new C3422h(c3468g1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            C90423g0.m167423c(unit, (Function1) objMo12199O5, interfaceC3048aMo12172C, 6);
            C53482q.m167586b(new C53504v1[]{f19350a.m167645d(m14815b(interfaceC53449i1)), f19351b.m167645d(context), C77249d.m242502a().m167645d(viewTreeOwners.getLifecycleOwner()), f19354e.m167645d(viewTreeOwners.getSavedStateRegistryOwner()), C81232j.m256827d().m167645d(c3468g1), f19355f.m167645d(androidComposeView.getView()), f19352c.m167645d(m14826m(context, m14815b(interfaceC53449i1), interfaceC3048aMo12172C, 0)), f19353d.m167645d(m14827n(context, interfaceC3048aMo12172C, 0)), C3448c1.m14934o().m167645d(Boolean.valueOf(((Boolean) interfaceC3048aMo12172C.mo12231e(C3448c1.m14935p())).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release()))}, C76975c.m241308e(1471621628, true, new C3423i(androidComposeView, c3512p0, function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C3424j(androidComposeView, function2, i14));
        }
    }

    /* renamed from: b */
    public static final Configuration m14815b(InterfaceC53449i1<Configuration> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: c */
    public static final void m14816c(InterfaceC53449i1<Configuration> interfaceC53449i1, Configuration configuration) {
        interfaceC53449i1.setValue(configuration);
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC53500u1<Configuration> m14819f() {
        return f19350a;
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC53500u1<Context> m14820g() {
        return f19351b;
    }

    @NotNull
    public static final AbstractC53500u1<InterfaceC4149x> getLocalLifecycleOwner() {
        return C77249d.m242502a();
    }

    @NotNull
    /* renamed from: h */
    public static final AbstractC53500u1<C71325d> m14821h() {
        return f19352c;
    }

    @NotNull
    /* renamed from: i */
    public static final AbstractC53500u1<C71328g> m14822i() {
        return f19353d;
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC53500u1<InterfaceC78944e> m14823j() {
        return f19354e;
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC53500u1<View> m14824k() {
        return f19355f;
    }

    /* renamed from: l */
    public static final Void m14825l(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    /* renamed from: m */
    public static final C71325d m14826m(Context context, Configuration configuration, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-485908294, i14, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:172)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C71325d();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C71325d c71325d = (C71325d) objMo12199O;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        Object obj = objMo12199O2;
        if (objMo12199O2 == companion.m12453a()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            interfaceC3048a.mo12187I(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new ComponentCallbacks2C3426l(configuration3, c71325d);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        ComponentCallbacks2C3426l componentCallbacks2C3426l = (ComponentCallbacks2C3426l) objMo12199O3;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(context);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new C3425k(context, componentCallbacks2C3426l);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        C90423g0.m167423c(c71325d, (Function1) objMo12199O4, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c71325d;
    }

    /* renamed from: n */
    public static final C71328g m14827n(Context context, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1348507246, i14, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:141)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C71328g();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C71328g c71328g = (C71328g) objMo12199O;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new ComponentCallbacks2C3428n(c71328g);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        ComponentCallbacks2C3428n componentCallbacks2C3428n = (ComponentCallbacks2C3428n) objMo12199O2;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(context);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new C3427m(context, componentCallbacks2C3428n);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        C90423g0.m167423c(c71328g, (Function1) objMo12199O3, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c71328g;
    }
}
