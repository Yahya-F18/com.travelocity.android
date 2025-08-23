package androidx.compose.p019ui.platform;

import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.AbstractC53474o;
import kotlin.AbstractC53500u1;
import kotlin.AbstractC7402n;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC7400m;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p003a1.C0100i;
import p003a1.InterfaceC0095d;
import p166d2.C21176s0;
import p367k1.InterfaceC38595a;
import p395l1.InterfaceC42629b;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p421m1.InterfaceC45880u;

/* compiled from: CompositionLocals.kt */
@Metadata(m122959d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\"\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"(\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000e8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0012\"&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u0012\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001b\u0010\u0012\"\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u000e8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\"\u0010\u0012\"\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b%\u0010\u0012\"\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u000e8\u0006¢\u0006\f\n\u0004\b%\u0010\u0010\u001a\u0004\b(\u0010\u0012\"&\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u000e8GX\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\u0010\u0012\u0004\b,\u0010\u0018\u001a\u0004\b+\u0010\u0012\"\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020.0\u000e8\u0006¢\u0006\f\n\u0004\b/\u0010\u0010\u001a\u0004\b/\u0010\u0012\"\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002010\u000e8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b2\u0010\u0012\"\u001d\u00106\u001a\b\u0012\u0004\u0012\u0002040\u000e8\u0006¢\u0006\f\n\u0004\b2\u0010\u0010\u001a\u0004\b5\u0010\u0012\"\u001d\u00109\u001a\b\u0012\u0004\u0012\u0002070\u000e8\u0006¢\u0006\f\n\u0004\b5\u0010\u0010\u001a\u0004\b8\u0010\u0012\"(\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010\u0010\u0012\u0004\b<\u0010\u0018\u001a\u0004\b;\u0010\u0012\"\u001f\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0\u000e8\u0006¢\u0006\f\n\u0004\b?\u0010\u0010\u001a\u0004\b@\u0010\u0012\"\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020B0\u000e8\u0006¢\u0006\f\n\u0004\bC\u0010\u0010\u001a\u0004\bD\u0010\u0012\"\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010\u0010\u001a\u0004\bG\u0010\u0012\"\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020I0\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010\u0010\u001a\u0004\bJ\u0010\u0012\"\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020L0\u000e8\u0006¢\u0006\f\n\u0004\bD\u0010\u0010\u001a\u0004\bM\u0010\u0012\"\"\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010\u0010\u001a\u0004\b?\u0010\u0012\" \u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010\u0010\u001a\u0004\bC\u0010\u0012\"\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020Q0S8F¢\u0006\u0006\u001a\u0004\bF\u0010T¨\u0006V"}, m122960d2 = {"Landroidx/compose/ui/node/m;", "owner", "Landroidx/compose/ui/platform/v2;", "uriHandler", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/m;Landroidx/compose/ui/platform/v2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "", "name", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;)Ljava/lang/Void;", "Ln0/u1;", "Landroidx/compose/ui/platform/h;", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/u1;", "LocalAccessibilityManager", "La1/d;", "b", "d", "getLocalAutofill$annotations", "()V", "LocalAutofill", "La1/i;", "e", "getLocalAutofillTree$annotations", "LocalAutofillTree", "Landroidx/compose/ui/platform/a1;", PhoneLaunchActivity.TAG, "LocalClipboardManager", "Landroidx/compose/ui/graphics/x0;", "j", "LocalGraphicsContext", "Ll2/d;", "g", "LocalDensity", "Landroidx/compose/ui/focus/m;", "h", "LocalFocusManager", "Lc2/m$b;", "getLocalFontLoader", "getLocalFontLoader$annotations", "LocalFontLoader", "Lc2/n$b;", "i", "LocalFontFamilyResolver", "Lk1/a;", "k", "LocalHapticFeedback", "Ll1/b;", "l", "LocalInputModeManager", "Ll2/t;", "m", "LocalLayoutDirection", "Ld2/s0;", "getLocalTextInputService", "getLocalTextInputService$annotations", "LocalTextInputService", "Landroidx/compose/ui/platform/p2;", "n", "q", "LocalSoftwareKeyboardController", "Landroidx/compose/ui/platform/s2;", "o", "r", "LocalTextToolbar", "p", "s", "LocalUriHandler", "Landroidx/compose/ui/platform/c3;", "t", "LocalViewConfiguration", "Landroidx/compose/ui/platform/j3;", "u", "LocalWindowInfo", "Lm1/u;", "LocalPointerIconService", "", "LocalProvidableScrollCaptureInProgress", "Ln0/o;", "()Ln0/o;", "LocalScrollCaptureInProgress", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.c1 */
/* loaded from: classes.dex */
public final class C3448c1 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3471h> f19469a = C53482q.m167590f(a.f19489d);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<InterfaceC0095d> f19470b = C53482q.m167590f(b.f19490d);

    /* renamed from: c */
    @NotNull
    public static final AbstractC53500u1<C0100i> f19471c = C53482q.m167590f(c.f19491d);

    /* renamed from: d */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3438a1> f19472d = C53482q.m167590f(d.f19492d);

    /* renamed from: e */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3241x0> f19473e = C53482q.m167590f(i.f19497d);

    /* renamed from: f */
    @NotNull
    public static final AbstractC53500u1<InterfaceC42755d> f19474f = C53482q.m167590f(e.f19493d);

    /* renamed from: g */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3127m> f19475g = C53482q.m167590f(f.f19494d);

    /* renamed from: h */
    @NotNull
    public static final AbstractC53500u1<InterfaceC7400m.b> f19476h = C53482q.m167590f(h.f19496d);

    /* renamed from: i */
    @NotNull
    public static final AbstractC53500u1<AbstractC7402n.b> f19477i = C53482q.m167590f(g.f19495d);

    /* renamed from: j */
    @NotNull
    public static final AbstractC53500u1<InterfaceC38595a> f19478j = C53482q.m167590f(j.f19498d);

    /* renamed from: k */
    @NotNull
    public static final AbstractC53500u1<InterfaceC42629b> f19479k = C53482q.m167590f(k.f19499d);

    /* renamed from: l */
    @NotNull
    public static final AbstractC53500u1<EnumC42771t> f19480l = C53482q.m167590f(l.f19500d);

    /* renamed from: m */
    @NotNull
    public static final AbstractC53500u1<C21176s0> f19481m = C53482q.m167590f(p.f19504d);

    /* renamed from: n */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3514p2> f19482n = C53482q.m167590f(o.f19503d);

    /* renamed from: o */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3528s2> f19483o = C53482q.m167590f(q.f19505d);

    /* renamed from: p */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3540v2> f19484p = C53482q.m167590f(r.f19506d);

    /* renamed from: q */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3450c3> f19485q = C53482q.m167590f(s.f19507d);

    /* renamed from: r */
    @NotNull
    public static final AbstractC53500u1<InterfaceC3485j3> f19486r = C53482q.m167590f(t.f19508d);

    /* renamed from: s */
    @NotNull
    public static final AbstractC53500u1<InterfaceC45880u> f19487s = C53482q.m167590f(m.f19501d);

    /* renamed from: t */
    @NotNull
    public static final AbstractC53500u1<Boolean> f19488t = C53482q.m167588d(null, n.f19502d, 1, null);

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/h;", "g", "()Landroidx/compose/ui/platform/h;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$a */
    public static final class a extends Lambda implements Function0<InterfaceC3471h> {

        /* renamed from: d */
        public static final a f19489d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3471h invoke() {
            return null;
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"La1/d;", "g", "()La1/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$b */
    public static final class b extends Lambda implements Function0<InterfaceC0095d> {

        /* renamed from: d */
        public static final b f19490d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0095d invoke() {
            return null;
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"La1/i;", "g", "()La1/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$c */
    public static final class c extends Lambda implements Function0<C0100i> {

        /* renamed from: d */
        public static final c f19491d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C0100i invoke() {
            C3448c1.m14941v("LocalAutofillTree");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/a1;", "g", "()Landroidx/compose/ui/platform/a1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$d */
    public static final class d extends Lambda implements Function0<InterfaceC3438a1> {

        /* renamed from: d */
        public static final d f19492d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3438a1 invoke() {
            C3448c1.m14941v("LocalClipboardManager");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/d;", "g", "()Ll2/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$e */
    public static final class e extends Lambda implements Function0<InterfaceC42755d> {

        /* renamed from: d */
        public static final e f19493d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC42755d invoke() {
            C3448c1.m14941v("LocalDensity");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/focus/m;", "g", "()Landroidx/compose/ui/focus/m;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$f */
    public static final class f extends Lambda implements Function0<InterfaceC3127m> {

        /* renamed from: d */
        public static final f f19494d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3127m invoke() {
            C3448c1.m14941v("LocalFocusManager");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lc2/n$b;", "g", "()Lc2/n$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$g */
    public static final class g extends Lambda implements Function0<AbstractC7402n.b> {

        /* renamed from: d */
        public static final g f19495d = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final AbstractC7402n.b invoke() {
            C3448c1.m14941v("LocalFontFamilyResolver");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lc2/m$b;", "g", "()Lc2/m$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$h */
    public static final class h extends Lambda implements Function0<InterfaceC7400m.b> {

        /* renamed from: d */
        public static final h f19496d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC7400m.b invoke() {
            C3448c1.m14941v("LocalFontLoader");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/graphics/x0;", "g", "()Landroidx/compose/ui/graphics/x0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$i */
    public static final class i extends Lambda implements Function0<InterfaceC3241x0> {

        /* renamed from: d */
        public static final i f19497d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3241x0 invoke() {
            C3448c1.m14941v("LocalGraphicsContext");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lk1/a;", "g", "()Lk1/a;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$j */
    public static final class j extends Lambda implements Function0<InterfaceC38595a> {

        /* renamed from: d */
        public static final j f19498d = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC38595a invoke() {
            C3448c1.m14941v("LocalHapticFeedback");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll1/b;", "g", "()Ll1/b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$k */
    public static final class k extends Lambda implements Function0<InterfaceC42629b> {

        /* renamed from: d */
        public static final k f19499d = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC42629b invoke() {
            C3448c1.m14941v("LocalInputManager");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/t;", "g", "()Ll2/t;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$l */
    public static final class l extends Lambda implements Function0<EnumC42771t> {

        /* renamed from: d */
        public static final l f19500d = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final EnumC42771t invoke() {
            C3448c1.m14941v("LocalLayoutDirection");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lm1/u;", "g", "()Lm1/u;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$m */
    public static final class m extends Lambda implements Function0<InterfaceC45880u> {

        /* renamed from: d */
        public static final m f19501d = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC45880u invoke() {
            return null;
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.c1$n */
    public static final class n extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final n f19502d = new n();

        public n() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/p2;", "g", "()Landroidx/compose/ui/platform/p2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$o */
    public static final class o extends Lambda implements Function0<InterfaceC3514p2> {

        /* renamed from: d */
        public static final o f19503d = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3514p2 invoke() {
            return null;
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld2/s0;", "g", "()Ld2/s0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$p */
    public static final class p extends Lambda implements Function0<C21176s0> {

        /* renamed from: d */
        public static final p f19504d = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C21176s0 invoke() {
            return null;
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/s2;", "g", "()Landroidx/compose/ui/platform/s2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$q */
    public static final class q extends Lambda implements Function0<InterfaceC3528s2> {

        /* renamed from: d */
        public static final q f19505d = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3528s2 invoke() {
            C3448c1.m14941v("LocalTextToolbar");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/v2;", "g", "()Landroidx/compose/ui/platform/v2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$r */
    public static final class r extends Lambda implements Function0<InterfaceC3540v2> {

        /* renamed from: d */
        public static final r f19506d = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3540v2 invoke() {
            C3448c1.m14941v("LocalUriHandler");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/c3;", "g", "()Landroidx/compose/ui/platform/c3;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$s */
    public static final class s extends Lambda implements Function0<InterfaceC3450c3> {

        /* renamed from: d */
        public static final s f19507d = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3450c3 invoke() {
            C3448c1.m14941v("LocalViewConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/j3;", "g", "()Landroidx/compose/ui/platform/j3;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.c1$t */
    public static final class t extends Lambda implements Function0<InterfaceC3485j3> {

        /* renamed from: d */
        public static final t f19508d = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3485j3 invoke() {
            C3448c1.m14941v("LocalWindowInfo");
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: CompositionLocals.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.c1$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3387m f19509d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3540v2 f19510e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f19511f;

        /* renamed from: g */
        public final /* synthetic */ int f19512g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(InterfaceC3387m interfaceC3387m, InterfaceC3540v2 interfaceC3540v2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f19509d = interfaceC3387m;
            this.f19510e = interfaceC3540v2;
            this.f19511f = function2;
            this.f19512g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C3448c1.m14920a(this.f19509d, this.f19510e, this.f19511f, interfaceC3048a, C53512x1.m167679a(this.f19512g | 1));
        }
    }

    /* renamed from: a */
    public static final void m14920a(@NotNull InterfaceC3387m interfaceC3387m, @NotNull InterfaceC3540v2 interfaceC3540v2, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(874662829);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC3387m) : interfaceC3048aMo12172C.mo12203Q(interfaceC3387m) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC3540v2) : interfaceC3048aMo12172C.mo12203Q(interfaceC3540v2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(874662829, i15, -1, "androidx.compose.ui.platform.ProvideCommonCompositionLocals (CompositionLocals.kt:214)");
            }
            C53482q.m167586b(new C53504v1[]{f19469a.m167645d(interfaceC3387m.getAccessibilityManager()), f19470b.m167645d(interfaceC3387m.getAutofill()), f19471c.m167645d(interfaceC3387m.getAutofillTree()), f19472d.m167645d(interfaceC3387m.getClipboardManager()), f19474f.m167645d(interfaceC3387m.getDensity()), f19475g.m167645d(interfaceC3387m.getFocusOwner()), f19476h.m167646e(interfaceC3387m.getFontLoader()), f19477i.m167646e(interfaceC3387m.getFontFamilyResolver()), f19478j.m167645d(interfaceC3387m.getHapticFeedBack()), f19479k.m167645d(interfaceC3387m.getInputModeManager()), f19480l.m167645d(interfaceC3387m.getLayoutDirection()), f19481m.m167645d(interfaceC3387m.getTextInputService()), f19482n.m167645d(interfaceC3387m.getSoftwareKeyboardController()), f19483o.m167645d(interfaceC3387m.getTextToolbar()), f19484p.m167645d(interfaceC3540v2), f19485q.m167645d(interfaceC3387m.getViewConfiguration()), f19486r.m167645d(interfaceC3387m.getWindowInfo()), f19487s.m167645d(interfaceC3387m.getPointerIconService()), f19473e.m167645d(interfaceC3387m.getGraphicsContext())}, function2, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new u(interfaceC3387m, interfaceC3540v2, function2, i14));
        }
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<InterfaceC3471h> m14922c() {
        return f19469a;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC53500u1<InterfaceC0095d> m14923d() {
        return f19470b;
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC53500u1<C0100i> m14924e() {
        return f19471c;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC53500u1<InterfaceC3438a1> m14925f() {
        return f19472d;
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC53500u1<InterfaceC42755d> m14926g() {
        return f19474f;
    }

    @NotNull
    /* renamed from: h */
    public static final AbstractC53500u1<InterfaceC3127m> m14927h() {
        return f19475g;
    }

    @NotNull
    /* renamed from: i */
    public static final AbstractC53500u1<AbstractC7402n.b> m14928i() {
        return f19477i;
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC53500u1<InterfaceC3241x0> m14929j() {
        return f19473e;
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC53500u1<InterfaceC38595a> m14930k() {
        return f19478j;
    }

    @NotNull
    /* renamed from: l */
    public static final AbstractC53500u1<InterfaceC42629b> m14931l() {
        return f19479k;
    }

    @NotNull
    /* renamed from: m */
    public static final AbstractC53500u1<EnumC42771t> m14932m() {
        return f19480l;
    }

    @NotNull
    /* renamed from: n */
    public static final AbstractC53500u1<InterfaceC45880u> m14933n() {
        return f19487s;
    }

    @NotNull
    /* renamed from: o */
    public static final AbstractC53500u1<Boolean> m14934o() {
        return f19488t;
    }

    @NotNull
    /* renamed from: p */
    public static final AbstractC53474o<Boolean> m14935p() {
        return f19488t;
    }

    @NotNull
    /* renamed from: q */
    public static final AbstractC53500u1<InterfaceC3514p2> m14936q() {
        return f19482n;
    }

    @NotNull
    /* renamed from: r */
    public static final AbstractC53500u1<InterfaceC3528s2> m14937r() {
        return f19483o;
    }

    @NotNull
    /* renamed from: s */
    public static final AbstractC53500u1<InterfaceC3540v2> m14938s() {
        return f19484p;
    }

    @NotNull
    /* renamed from: t */
    public static final AbstractC53500u1<InterfaceC3450c3> m14939t() {
        return f19485q;
    }

    @NotNull
    /* renamed from: u */
    public static final AbstractC53500u1<InterfaceC3485j3> m14940u() {
        return f19486r;
    }

    /* renamed from: v */
    public static final Void m14941v(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
