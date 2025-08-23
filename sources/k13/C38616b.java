package k13;

import a13.InterfaceC0113a;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b23.AbstractC5920q0;
import c23.AbstractC7438e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21205g;
import d23.InterfaceC21207i;
import f23.C26300a;
import g23.MigrationParams;
import j03.InterfaceC35906e;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;

/* compiled from: UIModuleImp.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001Be\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001e\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010\"\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010%R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lk13/b;", "Lk13/a;", "La13/a;", "socialModule", "Lj03/e;", "networkingModule", "Lv03/a;", "analyticsProvider", "Lv03/c;", "clickStreamAnalyticsProvider", "Lv03/r;", "telemetryProvider", "Ld23/g;", "trustWidgetProvider", "Ld23/i;", "performanceTrackerProvider", "Lv03/u;", "experimentProvider", "Ld23/c;", "sharedUIProvider", "Ld23/b;", "migrationProvider", "<init>", "(La13/a;Lj03/e;Lv03/a;Lv03/c;Lv03/r;Ld23/g;Ld23/i;Lv03/u;Ld23/c;Ld23/b;)V", "Lkotlin/Function1;", "Lb23/q0;", "", "actionHandler", "Lc23/e;", "screenContext", "b", "(Lkotlin/jvm/functions/Function1;Lc23/e;Landroidx/compose/runtime/a;I)V", "Lg23/b;", "migrationParams", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;Lc23/e;Lg23/b;Landroidx/compose/runtime/a;I)V", "La13/a;", "Lj03/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv03/a;", "d", "Lv03/c;", "e", "Lv03/r;", PhoneLaunchActivity.TAG, "Ld23/g;", "g", "Ld23/i;", "h", "Lv03/u;", "i", "Ld23/c;", "j", "Ld23/b;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: k13.b */
/* loaded from: classes3.dex */
public final class C38616b implements InterfaceC38615a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0113a socialModule;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35906e networkingModule;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC76995a analyticsProvider;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC76997c clickStreamAnalyticsProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC77012r telemetryProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC21205g trustWidgetProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC21207i performanceTrackerProvider;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC77015u experimentProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21201c sharedUIProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21200b migrationProvider;

    /* compiled from: UIModuleImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: k13.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f149344e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC7438e f149345f;

        /* renamed from: g */
        public final /* synthetic */ int f149346g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AbstractC5920q0, Unit> function1, AbstractC7438e abstractC7438e, int i14) {
            super(2);
            this.f149344e = function1;
            this.f149345f = abstractC7438e;
            this.f149346g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C38616b.this.mo115483b(this.f149344e, this.f149345f, interfaceC3048a, C53512x1.m167679a(this.f149346g | 1));
        }
    }

    /* compiled from: UIModuleImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: k13.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f149348e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC7438e f149349f;

        /* renamed from: g */
        public final /* synthetic */ MigrationParams f149350g;

        /* renamed from: h */
        public final /* synthetic */ int f149351h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC5920q0, Unit> function1, AbstractC7438e abstractC7438e, MigrationParams migrationParams, int i14) {
            super(2);
            this.f149348e = function1;
            this.f149349f = abstractC7438e;
            this.f149350g = migrationParams;
            this.f149351h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C38616b.this.mo115482a(this.f149348e, this.f149349f, this.f149350g, interfaceC3048a, C53512x1.m167679a(this.f149351h | 1));
        }
    }

    public C38616b(@NotNull InterfaceC0113a socialModule, @NotNull InterfaceC35906e networkingModule, InterfaceC76995a interfaceC76995a, InterfaceC76997c interfaceC76997c, InterfaceC77012r interfaceC77012r, InterfaceC21205g interfaceC21205g, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, @NotNull InterfaceC21201c sharedUIProvider, @NotNull InterfaceC21200b migrationProvider) {
        Intrinsics.checkNotNullParameter(socialModule, "socialModule");
        Intrinsics.checkNotNullParameter(networkingModule, "networkingModule");
        Intrinsics.checkNotNullParameter(sharedUIProvider, "sharedUIProvider");
        Intrinsics.checkNotNullParameter(migrationProvider, "migrationProvider");
        this.socialModule = socialModule;
        this.networkingModule = networkingModule;
        this.analyticsProvider = interfaceC76995a;
        this.clickStreamAnalyticsProvider = interfaceC76997c;
        this.telemetryProvider = interfaceC77012r;
        this.trustWidgetProvider = interfaceC21205g;
        this.performanceTrackerProvider = interfaceC21207i;
        this.experimentProvider = interfaceC77015u;
        this.sharedUIProvider = sharedUIProvider;
        this.migrationProvider = migrationProvider;
    }

    @Override // k13.InterfaceC38615a
    /* renamed from: a */
    public void mo115482a(@NotNull Function1<? super AbstractC5920q0, Unit> actionHandler, @NotNull AbstractC7438e screenContext, MigrationParams migrationParams, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(screenContext, "screenContext");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-752723724);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-752723724, i14, -1, "com.eg.universal_login.ui.UIModuleImp.GetSetPasswordView (UIModuleImp.kt:58)");
        }
        int i15 = i14 >> 3;
        C26300a.m78045a(screenContext, this.networkingModule, this.socialModule, actionHandler, this.analyticsProvider, this.clickStreamAnalyticsProvider, this.telemetryProvider, this.trustWidgetProvider, this.performanceTrackerProvider, this.experimentProvider, this.sharedUIProvider, migrationParams, this.migrationProvider, interfaceC3048aMo12172C, (i15 & 14) | 1076134464 | ((i14 << 9) & 7168), i15 & 112, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(actionHandler, screenContext, migrationParams, i14));
        }
    }

    @Override // k13.InterfaceC38615a
    /* renamed from: b */
    public void mo115483b(@NotNull Function1<? super AbstractC5920q0, Unit> actionHandler, @NotNull AbstractC7438e screenContext, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(screenContext, "screenContext");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1239184629);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1239184629, i14, -1, "com.eg.universal_login.ui.UIModuleImp.GetIdentityView (UIModuleImp.kt:35)");
        }
        C26300a.m78045a(screenContext, this.networkingModule, this.socialModule, actionHandler, this.analyticsProvider, this.clickStreamAnalyticsProvider, this.telemetryProvider, this.trustWidgetProvider, this.performanceTrackerProvider, this.experimentProvider, this.sharedUIProvider, null, this.migrationProvider, interfaceC3048aMo12172C, ((i14 << 9) & 7168) | ((i14 >> 3) & 14) | 1076134464, 0, 2048);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(actionHandler, screenContext, i14));
        }
    }
}
