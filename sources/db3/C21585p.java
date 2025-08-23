package db3;

import androidx.compose.material.Colors;
import androidx.compose.material.Shapes;
import androidx.compose.material.Typography;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.AbstractC72524h;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ld3.EnumC43634c;
import ld3.GridContext;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p396l2.C42762k;
import p420m0.C45725d;
import sc3.EGDSLayoutContext;

/* compiled from: LocalEGDSProviders.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0003\u001a\u0004\b\b\u0010\u0005\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\u0005\"\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0005\"(\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0003\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0005\"(\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0003\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0005\"#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00008\u0006¢\u0006\u0012\n\u0004\b\u001e\u0010\u0003\u0012\u0004\b \u0010\u0016\u001a\u0004\b\u001f\u0010\u0005\"#\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00008\u0006¢\u0006\u0012\n\u0004\b#\u0010\u0003\u0012\u0004\b$\u0010\u0016\u001a\u0004\b#\u0010\u0005\"\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00008\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u000f\u0010\u0005\"\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00008\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0019\u0010\u0005\" \u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\u0005\"\"\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u001e\u0010\u0005\"\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00008\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0003\u001a\u0004\b.\u0010\u0005\" \u00100\u001a\b\u0012\u0004\u0012\u00020*0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010\u0003\u001a\u0004\b\u0002\u0010\u0005\"\u001d\u00102\u001a\b\u0012\u0004\u0012\u0002010\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\u0003\u001a\u0004\b\u0013\u0010\u0005¨\u00063"}, m122960d2 = {"Ln0/u1;", "Landroidx/compose/material/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "b", "()Ln0/u1;", "LocalColorsProvider", "Landroidx/compose/material/c4;", "o", "LocalTypographyProvider", "Landroidx/compose/material/y2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "LocalShapesProvider", "Lg9/e;", "d", "j", "LocalImageLoaderProvider", "Landroidx/compose/ui/focus/y;", "e", "l", "getLocalSkipLinkDestinationFocusRequesterProvider$annotations", "()V", "LocalSkipLinkDestinationFocusRequesterProvider", "", PhoneLaunchActivity.TAG, "m", "getLocalSkipLinkOriginLabelProvider$annotations", "LocalSkipLinkOriginLabelProvider", "Lld3/e;", "g", "i", "getLocalGridContextProvider$annotations", "LocalGridContextProvider", "Lld3/c;", "h", "getLocalEGDSWindowSizeProvider$annotations", "LocalEGDSWindowSizeProvider", "Ldb3/c;", "LocalEGDSColorThemeProvider", "Ltf3/h;", "LocalEGDSSpacingThemeProvider", "", "LocalEGDSCalendarAutoSubmitEnabled", "Landroidx/compose/ui/graphics/Color;", "LocalEGDSToolBarSheetColor", "n", "LocalToolbarFocusRequesterProvider", "LocalCalendarNavigationAutoScrollEnabled", "Lsc3/b;", "LocalEGDSLayoutContext", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: db3.p */
/* loaded from: classes7.dex */
public final class C21585p {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<Colors> f74591a = C53482q.m167588d(null, b.f74607d, 1, null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<Typography> f74592b = C53482q.m167588d(null, o.f74620d, 1, null);

    /* renamed from: c */
    @NotNull
    public static final AbstractC53500u1<Shapes> f74593c = C53482q.m167588d(null, k.f74616d, 1, null);

    /* renamed from: d */
    @NotNull
    public static final AbstractC53500u1<InterfaceC29139e> f74594d = C53482q.m167590f(j.f74615d);

    /* renamed from: e */
    @NotNull
    public static final AbstractC53500u1<C3143y> f74595e = C53482q.m167590f(l.f74617d);

    /* renamed from: f */
    @NotNull
    public static final AbstractC53500u1<String> f74596f = C53482q.m167590f(m.f74618d);

    /* renamed from: g */
    @NotNull
    public static final AbstractC53500u1<GridContext> f74597g = C53482q.m167588d(null, i.f74614d, 1, null);

    /* renamed from: h */
    @NotNull
    public static final AbstractC53500u1<EnumC43634c> f74598h = C53482q.m167588d(null, h.f74613d, 1, null);

    /* renamed from: i */
    @NotNull
    public static final AbstractC53500u1<EGDSColorTheme> f74599i = C53482q.m167590f(d.f74609d);

    /* renamed from: j */
    @NotNull
    public static final AbstractC53500u1<AbstractC72524h> f74600j = C53482q.m167590f(f.f74611d);

    /* renamed from: k */
    @NotNull
    public static final AbstractC53500u1<Boolean> f74601k = C53482q.m167590f(c.f74608d);

    /* renamed from: l */
    @NotNull
    public static final AbstractC53500u1<Color> f74602l = C53482q.m167588d(null, g.f74612d, 1, null);

    /* renamed from: m */
    @NotNull
    public static final AbstractC53500u1<C3143y> f74603m = C53482q.m167590f(n.f74619d);

    /* renamed from: n */
    @NotNull
    public static final AbstractC53500u1<Boolean> f74604n = C53482q.m167590f(a.f74606d);

    /* renamed from: o */
    @NotNull
    public static final AbstractC53500u1<EGDSLayoutContext> f74605o = C53482q.m167590f(e.f74610d);

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: db3.p$a */
    public static final class a extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final a f74606d = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/x;", "g", "()Landroidx/compose/material/x;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$b */
    public static final class b extends Lambda implements Function0<Colors> {

        /* renamed from: d */
        public static final b f74607d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Colors invoke() {
            throw new IllegalStateException("not Colors");
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: db3.p$c */
    public static final class c extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final c f74608d = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ldb3/c;", "g", "()Ldb3/c;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$d */
    public static final class d extends Lambda implements Function0<EGDSColorTheme> {

        /* renamed from: d */
        public static final d f74609d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final EGDSColorTheme invoke() {
            return C21587r.m63448a();
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lsc3/b;", "g", "()Lsc3/b;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$e */
    public static final class e extends Lambda implements Function0<EGDSLayoutContext> {

        /* renamed from: d */
        public static final e f74610d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final EGDSLayoutContext invoke() {
            return new EGDSLayoutContext(C45725d.INSTANCE.m144069d(), C42762k.INSTANCE.m134797a(), null);
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ltf3/h;", "g", "()Ltf3/h;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$f */
    public static final class f extends Lambda implements Function0<AbstractC72524h> {

        /* renamed from: d */
        public static final f f74611d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final AbstractC72524h invoke() {
            return AbstractC72524h.a.f292900b;
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "g", "()Landroidx/compose/ui/graphics/Color;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$g */
    public static final class g extends Lambda implements Function0<Color> {

        /* renamed from: d */
        public static final g f74612d = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Color invoke() {
            return null;
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lld3/c;", "g", "()Lld3/c;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$h */
    public static final class h extends Lambda implements Function0<EnumC43634c> {

        /* renamed from: d */
        public static final h f74613d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final EnumC43634c invoke() {
            throw new IllegalStateException("No valid EGDSWindowSize");
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lld3/e;", "g", "()Lld3/e;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$i */
    public static final class i extends Lambda implements Function0<GridContext> {

        /* renamed from: d */
        public static final i f74614d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final GridContext invoke() {
            throw new IllegalStateException("no valid GridContext");
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lg9/e;", "g", "()Lg9/e;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$j */
    public static final class j extends Lambda implements Function0<InterfaceC29139e> {

        /* renamed from: d */
        public static final j f74615d = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC29139e invoke() {
            return null;
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/y2;", "g", "()Landroidx/compose/material/y2;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$k */
    public static final class k extends Lambda implements Function0<Shapes> {

        /* renamed from: d */
        public static final k f74616d = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Shapes invoke() {
            throw new IllegalStateException("not Shapes");
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/focus/y;", "g", "()Landroidx/compose/ui/focus/y;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$l */
    public static final class l extends Lambda implements Function0<C3143y> {

        /* renamed from: d */
        public static final l f74617d = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C3143y invoke() {
            return null;
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: db3.p$m */
    public static final class m extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final m f74618d = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return null;
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/focus/y;", "g", "()Landroidx/compose/ui/focus/y;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$n */
    public static final class n extends Lambda implements Function0<C3143y> {

        /* renamed from: d */
        public static final n f74619d = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C3143y invoke() {
            return null;
        }
    }

    /* compiled from: LocalEGDSProviders.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/c4;", "g", "()Landroidx/compose/material/c4;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.p$o */
    public static final class o extends Lambda implements Function0<Typography> {

        /* renamed from: d */
        public static final o f74620d = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Typography invoke() {
            throw new IllegalStateException("not Typography");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC53500u1<Boolean> m63420a() {
        return f74604n;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC53500u1<Colors> m63421b() {
        return f74591a;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<Boolean> m63422c() {
        return f74601k;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC53500u1<EGDSColorTheme> m63423d() {
        return f74599i;
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC53500u1<EGDSLayoutContext> m63424e() {
        return f74605o;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC53500u1<AbstractC72524h> m63425f() {
        return f74600j;
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC53500u1<Color> m63426g() {
        return f74602l;
    }

    @NotNull
    /* renamed from: h */
    public static final AbstractC53500u1<EnumC43634c> m63427h() {
        return f74598h;
    }

    @NotNull
    /* renamed from: i */
    public static final AbstractC53500u1<GridContext> m63428i() {
        return f74597g;
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC53500u1<InterfaceC29139e> m63429j() {
        return f74594d;
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC53500u1<Shapes> m63430k() {
        return f74593c;
    }

    @NotNull
    /* renamed from: l */
    public static final AbstractC53500u1<C3143y> m63431l() {
        return f74595e;
    }

    @NotNull
    /* renamed from: m */
    public static final AbstractC53500u1<String> m63432m() {
        return f74596f;
    }

    @NotNull
    /* renamed from: n */
    public static final AbstractC53500u1<C3143y> m63433n() {
        return f74603m;
    }

    @NotNull
    /* renamed from: o */
    public static final AbstractC53500u1<Typography> m63434o() {
        return f74592b;
    }
}
