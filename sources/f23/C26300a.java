package f23;

import a13.InterfaceC0113a;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import b23.AbstractC5920q0;
import c23.AbstractC7438e;
import c23.C7434a;
import c23.C7437d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d23.C21199a;
import d23.C21202d;
import d23.C21204f;
import d23.C21206h;
import d23.C21208j;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21205g;
import d23.InterfaceC21207i;
import e23.InterfaceC23888d;
import f23.C26300a;
import g23.MigrationParams;
import j03.InterfaceC35906e;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import l13.C42747f;
import org.jetbrains.annotations.NotNull;
import p338j7.C36208j;
import p658v0.C76975c;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;
import v13.AbstractC77121m;
import xv3.C84060e1;
import y13.C84666e;

/* compiled from: IdentityView.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a¥\u0001\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a-\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b&\u0010'\u001aI\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b*\u0010+\u001aw\u00102\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b2\u00103\"\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lc23/e;", "screenContext", "Lj03/e;", "networkingModule", "La13/a;", "socialModule", "Lkotlin/Function1;", "Lb23/q0;", "", "actionHandler", "Lv03/a;", "analyticsProvider", "Lv03/c;", "clickStreamAnalyticsProvider", "Lv03/r;", "telemetryProvider", "Ld23/g;", "trustWidgetProvider", "Ld23/i;", "performanceTrackerProvider", "Lv03/u;", "experimentProvider", "Ld23/c;", "sharedUIProvider", "Lg23/b;", "migrationParams", "Ld23/b;", "migrationProvider", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc23/e;Lj03/e;La13/a;Lkotlin/jvm/functions/Function1;Lv03/a;Lv03/c;Lv03/r;Ld23/g;Ld23/i;Lv03/u;Ld23/c;Lg23/b;Ld23/b;Landroidx/compose/runtime/a;III)V", "Lf23/c;", "identityViewModel", "b", "(Lf23/c;Landroidx/compose/runtime/a;I)V", "Landroidx/lifecycle/x;", "lifecycleOwner", "Landroidx/lifecycle/q$a;", "lifecycleEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Li7/b0;", "navHostController", "h", "(Li7/b0;La13/a;Lj03/e;Lkotlin/jvm/functions/Function1;Lc23/e;)V", "Lc23/d;", "navigationViewModel", "Le23/d;", "reCaptchaClient", "Ly13/e;", "resourceHelper", "g", "(Lc23/d;Le23/d;Ly13/e;Lv03/a;Lv03/c;Lv03/r;Ld23/g;Ld23/i;Lv03/u;Ld23/c;Ld23/b;)Lf23/c;", "Lc23/d;", PhoneLaunchActivity.TAG, "()Lc23/d;", "i", "(Lc23/d;)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f23.a */
/* loaded from: classes3.dex */
public final class C26300a {

    /* renamed from: a */
    public static C7437d f95383a;

    /* compiled from: IdentityView.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.a$a */
    public static final class a extends Lambda implements Function1<AbstractC5920q0, Unit> {

        /* renamed from: d */
        public static final a f95384d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m78054a(@NotNull AbstractC5920q0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC5920q0 abstractC5920q0) {
            m78054a(abstractC5920q0);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: f23.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0113a f95385d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35906e f95386e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f95387f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7438e f95388g;

        /* renamed from: h */
        public final /* synthetic */ MigrationParams f95389h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC21200b f95390i;

        /* compiled from: IdentityView.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/q$a;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/q$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: f23.a$b$a */
        public static final class a extends Lambda implements Function1<AbstractC4126q.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC7438e f95391d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC7438e abstractC7438e) {
                super(1);
                this.f95391d = abstractC7438e;
            }

            /* renamed from: a */
            public final void m78055a(@NotNull AbstractC4126q.a event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == AbstractC4126q.a.ON_CREATE) {
                    C26300a.m78050f().m31248p3();
                    C26300a.m78050f().m31247o3();
                    C26300a.m78050f().m31245C3(this.f95391d);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC4126q.a aVar) {
                m78055a(aVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC0113a interfaceC0113a, InterfaceC35906e interfaceC35906e, Function1<? super AbstractC5920q0, Unit> function1, AbstractC7438e abstractC7438e, MigrationParams migrationParams, InterfaceC21200b interfaceC21200b) {
            super(2);
            this.f95385d = interfaceC0113a;
            this.f95386e = interfaceC35906e;
            this.f95387f = function1;
            this.f95388g = abstractC7438e;
            this.f95389h = migrationParams;
            this.f95390i = interfaceC21200b;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1645243554, i14, -1, "com.eg.universal_login.ui.screen.IdentityView.<anonymous> (IdentityView.kt:70)");
            }
            C26300a.m78052h(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 8), this.f95385d, this.f95386e, this.f95387f, this.f95388g);
            if (this.f95389h == null) {
                interfaceC3048a.mo12197N(-2036190918);
                C7434a.m31228a(C26300a.m78050f(), interfaceC3048a, 8);
                interfaceC3048a.mo12221Z();
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a.mo12197N(-2036190795);
                interfaceC3048a2 = interfaceC3048a;
                C7434a.m31230c(C26300a.m78050f(), this.f95389h, this.f95390i, interfaceC3048a2, 8, 0);
                interfaceC3048a2.mo12221Z();
            }
            InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            interfaceC3048a2.mo12197N(-2036190518);
            boolean zMo12268t = interfaceC3048a2.mo12268t(this.f95388g);
            AbstractC7438e abstractC7438e = this.f95388g;
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(abstractC7438e);
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12221Z();
            C26300a.m78047c(interfaceC4149x, (Function1) objMo12199O, interfaceC3048a2, 8, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: IdentityView.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7438e f95392d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35906e f95393e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0113a f95394f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f95395g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC76995a f95396h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC76997c f95397i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC77012r f95398j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC21205g f95399k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC21207i f95400l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC77015u f95401m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC21201c f95402n;

        /* renamed from: o */
        public final /* synthetic */ MigrationParams f95403o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC21200b f95404p;

        /* renamed from: q */
        public final /* synthetic */ int f95405q;

        /* renamed from: r */
        public final /* synthetic */ int f95406r;

        /* renamed from: s */
        public final /* synthetic */ int f95407s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC7438e abstractC7438e, InterfaceC35906e interfaceC35906e, InterfaceC0113a interfaceC0113a, Function1<? super AbstractC5920q0, Unit> function1, InterfaceC76995a interfaceC76995a, InterfaceC76997c interfaceC76997c, InterfaceC77012r interfaceC77012r, InterfaceC21205g interfaceC21205g, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, InterfaceC21201c interfaceC21201c, MigrationParams migrationParams, InterfaceC21200b interfaceC21200b, int i14, int i15, int i16) {
            super(2);
            this.f95392d = abstractC7438e;
            this.f95393e = interfaceC35906e;
            this.f95394f = interfaceC0113a;
            this.f95395g = function1;
            this.f95396h = interfaceC76995a;
            this.f95397i = interfaceC76997c;
            this.f95398j = interfaceC77012r;
            this.f95399k = interfaceC21205g;
            this.f95400l = interfaceC21207i;
            this.f95401m = interfaceC77015u;
            this.f95402n = interfaceC21201c;
            this.f95403o = migrationParams;
            this.f95404p = interfaceC21200b;
            this.f95405q = i14;
            this.f95406r = i15;
            this.f95407s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C26300a.m78045a(this.f95392d, this.f95393e, this.f95394f, this.f95395g, this.f95396h, this.f95397i, this.f95398j, this.f95399k, this.f95400l, this.f95401m, this.f95402n, this.f95403o, this.f95404p, interfaceC3048a, C53512x1.m167679a(this.f95405q | 1), C53512x1.m167679a(this.f95406r), this.f95407s);
        }
    }

    /* compiled from: IdentityView.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/q$a;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/q$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.a$d */
    public static final class d extends Lambda implements Function1<AbstractC4126q.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f95408d;

        /* compiled from: IdentityView.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: f23.a$d$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f95409a;

            static {
                int[] iArr = new int[AbstractC4126q.a.values().length];
                try {
                    iArr[AbstractC4126q.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f95409a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC26302c interfaceC26302c) {
            super(1);
            this.f95408d = interfaceC26302c;
        }

        /* renamed from: a */
        public final void m78056a(@NotNull AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(event, "event");
            int i14 = a.f95409a[event.ordinal()];
            if (i14 == 1) {
                this.f95408d.mo78187j0(AbstractC77121m.a.f313229a);
                return;
            }
            if (i14 == 2) {
                this.f95408d.mo78072b0();
            } else if (i14 == 3) {
                this.f95408d.onStop();
            } else {
                if (i14 != 4) {
                    return;
                }
                this.f95408d.onDestroy();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC4126q.a aVar) {
            m78056a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityView.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f95410d;

        /* renamed from: e */
        public final /* synthetic */ int f95411e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f95410d = interfaceC26302c;
            this.f95411e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C26300a.m78046b(this.f95410d, interfaceC3048a, C53512x1.m167679a(this.f95411e | 1));
        }
    }

    /* compiled from: IdentityView.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.a$f */
    public static final class f extends Lambda implements Function1<AbstractC4126q.a, Unit> {

        /* renamed from: d */
        public static final f f95412d = new f();

        public f() {
            super(1);
        }

        /* renamed from: a */
        public final void m78057a(@NotNull AbstractC4126q.a it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC4126q.a aVar) {
            m78057a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", "g", "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: f23.a$g */
    public static final class g extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4149x f95413d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC4126q.a, Unit> f95414e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"f23/a$g$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: f23.a$g$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC4149x f95415a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC4139u f95416b;

            public a(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u) {
                this.f95415a = interfaceC4149x;
                this.f95416b = interfaceC4139u;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f95415a.getLifecycle().mo18746d(this.f95416b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC4149x interfaceC4149x, Function1<? super AbstractC4126q.a, Unit> function1) {
            super(1);
            this.f95413d = interfaceC4149x;
            this.f95414e = function1;
        }

        /* renamed from: h */
        public static final void m78059h(Function1 function1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(event, "event");
            function1.invoke(event);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            final Function1<AbstractC4126q.a, Unit> function1 = this.f95414e;
            InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: f23.b
                @Override // androidx.view.InterfaceC4139u
                public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                    C26300a.g.m78059h(function1, interfaceC4149x, aVar);
                }
            };
            this.f95413d.getLifecycle().mo18743a(interfaceC4139u);
            return new a(this.f95413d, interfaceC4139u);
        }
    }

    /* compiled from: IdentityView.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.a$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4149x f95417d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC4126q.a, Unit> f95418e;

        /* renamed from: f */
        public final /* synthetic */ int f95419f;

        /* renamed from: g */
        public final /* synthetic */ int f95420g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC4149x interfaceC4149x, Function1<? super AbstractC4126q.a, Unit> function1, int i14, int i15) {
            super(2);
            this.f95417d = interfaceC4149x;
            this.f95418e = function1;
            this.f95419f = i14;
            this.f95420g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C26300a.m78047c(this.f95417d, this.f95418e, interfaceC3048a, C53512x1.m167679a(this.f95419f | 1), this.f95420g);
        }
    }

    /* renamed from: a */
    public static final void m78045a(@NotNull AbstractC7438e screenContext, @NotNull InterfaceC35906e networkingModule, @NotNull InterfaceC0113a socialModule, Function1<? super AbstractC5920q0, Unit> function1, InterfaceC76995a interfaceC76995a, InterfaceC76997c interfaceC76997c, InterfaceC77012r interfaceC77012r, InterfaceC21205g interfaceC21205g, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, InterfaceC21201c interfaceC21201c, MigrationParams migrationParams, @NotNull InterfaceC21200b migrationProvider, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        int i17;
        int i18;
        Intrinsics.checkNotNullParameter(screenContext, "screenContext");
        Intrinsics.checkNotNullParameter(networkingModule, "networkingModule");
        Intrinsics.checkNotNullParameter(socialModule, "socialModule");
        Intrinsics.checkNotNullParameter(migrationProvider, "migrationProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-62126110);
        Function1<? super AbstractC5920q0, Unit> function12 = (i16 & 8) != 0 ? a.f95384d : function1;
        InterfaceC76995a interfaceC76995a2 = (i16 & 16) != 0 ? null : interfaceC76995a;
        InterfaceC76997c interfaceC76997c2 = (i16 & 32) != 0 ? null : interfaceC76997c;
        InterfaceC77012r interfaceC77012r2 = (i16 & 64) != 0 ? null : interfaceC77012r;
        InterfaceC21205g interfaceC21205g2 = (i16 & 128) != 0 ? null : interfaceC21205g;
        InterfaceC21207i interfaceC21207i2 = (i16 & 256) != 0 ? null : interfaceC21207i;
        InterfaceC77015u interfaceC77015u2 = (i16 & 512) != 0 ? null : interfaceC77015u;
        InterfaceC21201c interfaceC21201c2 = (i16 & 1024) != 0 ? null : interfaceC21201c;
        MigrationParams migrationParams2 = (i16 & 2048) != 0 ? null : migrationParams;
        if (C3049b.m12463J()) {
            i17 = i14;
            i18 = i15;
            C3049b.m12472S(-62126110, i17, i18, "com.eg.universal_login.ui.screen.IdentityView (IdentityView.kt:59)");
        } else {
            i17 = i14;
            i18 = i15;
        }
        C53504v1[] c53504v1Arr = {C21199a.m62288a().m167645d(interfaceC76995a2), C21199a.m62289b().m167645d(interfaceC76997c2), C21204f.m62312a().m167645d(interfaceC77012r2), C21199a.m62290c().m167645d(interfaceC21205g2), C21208j.m62316a().m167645d(interfaceC21207i2), C21206h.m62314a().m167645d(interfaceC77015u2), C21202d.m62295a().m167645d(interfaceC21201c2)};
        Function1<? super AbstractC5920q0, Unit> function13 = function12;
        MigrationParams migrationParams3 = migrationParams2;
        InterfaceC76997c interfaceC76997c3 = interfaceC76997c2;
        InterfaceC21207i interfaceC21207i3 = interfaceC21207i2;
        C53482q.m167586b(c53504v1Arr, C76975c.m241305b(interfaceC3048aMo12172C, 1645243554, true, new b(socialModule, networkingModule, function13, screenContext, migrationParams3, migrationProvider)), interfaceC3048aMo12172C, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(screenContext, networkingModule, socialModule, function13, interfaceC76995a2, interfaceC76997c3, interfaceC77012r2, interfaceC21205g2, interfaceC21207i3, interfaceC77015u2, interfaceC21201c2, migrationParams3, migrationProvider, i17, i18, i16));
        }
    }

    /* renamed from: b */
    public static final void m78046b(@NotNull InterfaceC26302c identityViewModel, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(identityViewModel, "identityViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(668547196);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(identityViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(668547196, i15, -1, "com.eg.universal_login.ui.screen.IdentityViewExecution (IdentityView.kt:103)");
            }
            interfaceC3048aMo12172C.mo12197N(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(companion);
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            C42747f.m134701a(identityViewModel, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            m78047c((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()), new d(identityViewModel), interfaceC3048aMo12172C, 8, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(identityViewModel, i14));
        }
    }

    /* renamed from: c */
    public static final void m78047c(InterfaceC4149x interfaceC4149x, Function1<? super AbstractC4126q.a, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1162955544);
        if ((i15 & 2) != 0) {
            function1 = f.f95412d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1162955544, i14, -1, "com.eg.universal_login.ui.screen.ObserveViewStatus (IdentityView.kt:138)");
        }
        C90423g0.m167423c(interfaceC4149x, new g(interfaceC4149x, function1), interfaceC3048aMo12172C, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(interfaceC4149x, function1, i14, i15));
        }
    }

    @NotNull
    /* renamed from: f */
    public static final C7437d m78050f() {
        C7437d c7437d = f95383a;
        if (c7437d != null) {
            return c7437d;
        }
        Intrinsics.m123828w("navigationViewModel");
        return null;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC26302c m78051g(@NotNull C7437d navigationViewModel, @NotNull InterfaceC23888d reCaptchaClient, @NotNull C84666e resourceHelper, InterfaceC76995a interfaceC76995a, InterfaceC76997c interfaceC76997c, InterfaceC77012r interfaceC77012r, InterfaceC21205g interfaceC21205g, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, InterfaceC21201c interfaceC21201c, InterfaceC21200b interfaceC21200b) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(reCaptchaClient, "reCaptchaClient");
        Intrinsics.checkNotNullParameter(resourceHelper, "resourceHelper");
        C26304e c26304e = new C26304e(navigationViewModel.getSocialModule(), navigationViewModel.getNetworkingModule(), reCaptchaClient, interfaceC76995a, interfaceC76997c, interfaceC77012r, interfaceC21205g, interfaceC21207i, interfaceC77015u, interfaceC21201c, C84060e1.m264495b(), resourceHelper, interfaceC21200b);
        c26304e.m78155U4(navigationViewModel.getScreenContext());
        c26304e.m78153S4(navigationViewModel.m31250r3());
        c26304e.m78154T4(navigationViewModel);
        return c26304e;
    }

    /* renamed from: h */
    public static final void m78052h(C33721b0 c33721b0, InterfaceC0113a interfaceC0113a, InterfaceC35906e interfaceC35906e, Function1<? super AbstractC5920q0, Unit> function1, AbstractC7438e abstractC7438e) {
        if (f95383a != null) {
            m78050f().m31243A3(c33721b0);
            m78050f().m31258y3(function1);
        } else {
            m78053i(new C7437d(c33721b0, interfaceC0113a, interfaceC35906e, function1));
            m78050f().m31245C3(abstractC7438e);
        }
    }

    /* renamed from: i */
    public static final void m78053i(@NotNull C7437d c7437d) {
        Intrinsics.checkNotNullParameter(c7437d, "<set-?>");
        f95383a = c7437d;
    }
}
