package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b23.C5899g;
import c23.C7437d;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.universal_login.p068ui.C9492R;
import f23.InterfaceC26302c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import nd3.AbstractC54976y;
import nd3.EnumC54973v;
import o03.Icon;
import o03.IdentitySingleColumnComponentLayout;
import o03.TertiaryButton;
import o03.UiToolBar;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;

/* compiled from: Toolbar.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\u000b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u0010\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aO\u0010\u0017\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aC\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a9\u0010\u001e\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010!\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lo03/o4$e;", "Lf23/c;", "viewModel", "", "b", "(Lo03/o4$e;Lf23/c;Landroidx/compose/runtime/a;I)V", "Lo03/xa;", "Lnd3/y;", "egdsToolBarVariant", "Lkotlin/Function0;", "onCloseCallback", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/xa;Lf23/c;Lnd3/y;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lc23/d;", "navigationViewModel", "onCloseToolbarClick", "d", "(Lc23/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "iconToken", "", "isClose", MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "e", "(Ljava/lang/String;Lf23/c;ZLjava/lang/String;Lnd3/y;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "g", "(ZLc23/d;Lkotlin/jvm/functions/Function0;Lf23/c;)Lkotlin/jvm/functions/Function0;", "onClose", "isCloseButton", "description", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Lnd3/y;Landroidx/compose/runtime/a;II)V", "token", "i", "(Ljava/lang/String;)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: m13.v */
/* loaded from: classes3.dex */
public final class C45970v {

    /* compiled from: Toolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UiToolBar f184790d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184791e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC54976y f184792f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f184793g;

        /* renamed from: h */
        public final /* synthetic */ int f184794h;

        /* renamed from: i */
        public final /* synthetic */ int f184795i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(UiToolBar uiToolBar, InterfaceC26302c interfaceC26302c, AbstractC54976y abstractC54976y, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f184790d = uiToolBar;
            this.f184791e = interfaceC26302c;
            this.f184792f = abstractC54976y;
            this.f184793g = function0;
            this.f184794h = i14;
            this.f184795i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45970v.m144823a(this.f184790d, this.f184791e, this.f184792f, this.f184793g, interfaceC3048a, C53512x1.m167679a(this.f184794h | 1), this.f184795i);
        }
    }

    /* compiled from: Toolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentitySingleColumnComponentLayout.Toolbar f184796d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184797e;

        /* renamed from: f */
        public final /* synthetic */ int f184798f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(IdentitySingleColumnComponentLayout.Toolbar toolbar, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f184796d = toolbar;
            this.f184797e = interfaceC26302c;
            this.f184798f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45970v.m144824b(this.f184796d, this.f184797e, interfaceC3048a, C53512x1.m167679a(this.f184798f | 1));
        }
    }

    /* compiled from: Toolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f184799d;

        /* renamed from: e */
        public final /* synthetic */ boolean f184800e;

        /* renamed from: f */
        public final /* synthetic */ String f184801f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC54976y f184802g;

        /* renamed from: h */
        public final /* synthetic */ int f184803h;

        /* renamed from: i */
        public final /* synthetic */ int f184804i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, boolean z14, String str, AbstractC54976y abstractC54976y, int i14, int i15) {
            super(2);
            this.f184799d = function0;
            this.f184800e = z14;
            this.f184801f = str;
            this.f184802g = abstractC54976y;
            this.f184803h = i14;
            this.f184804i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45970v.m144825c(this.f184799d, this.f184800e, this.f184801f, this.f184802g, interfaceC3048a, C53512x1.m167679a(this.f184803h | 1), this.f184804i);
        }
    }

    /* compiled from: Toolbar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f184805d;

        /* renamed from: e */
        public final /* synthetic */ C7437d f184806e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f184807f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, C7437d c7437d, Function0<Unit> function0) {
            super(0);
            this.f184805d = z14;
            this.f184806e = c7437d;
            this.f184807f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C45970v.m144830h(this.f184805d, this.f184806e, this.f184807f, null, 8, null).invoke();
        }
    }

    /* compiled from: Toolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C7437d f184808d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f184809e;

        /* renamed from: f */
        public final /* synthetic */ int f184810f;

        /* renamed from: g */
        public final /* synthetic */ int f184811g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C7437d c7437d, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f184808d = c7437d;
            this.f184809e = function0;
            this.f184810f = i14;
            this.f184811g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45970v.m144826d(this.f184808d, this.f184809e, interfaceC3048a, C53512x1.m167679a(this.f184810f | 1), this.f184811g);
        }
    }

    /* compiled from: Toolbar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final f f184812d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: Toolbar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f184813d;

        /* renamed from: e */
        public final /* synthetic */ C7437d f184814e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26302c f184815f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f184816g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, C7437d c7437d, InterfaceC26302c interfaceC26302c, Function0<Unit> function0) {
            super(0);
            this.f184813d = z14;
            this.f184814e = c7437d;
            this.f184815f = interfaceC26302c;
            this.f184816g = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C45970v.m144830h(this.f184813d, this.f184814e, null, this.f184815f, 4, null).invoke();
            Function0<Unit> function0 = this.f184816g;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: Toolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f184817d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184818e;

        /* renamed from: f */
        public final /* synthetic */ boolean f184819f;

        /* renamed from: g */
        public final /* synthetic */ String f184820g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC54976y f184821h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f184822i;

        /* renamed from: j */
        public final /* synthetic */ int f184823j;

        /* renamed from: k */
        public final /* synthetic */ int f184824k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, InterfaceC26302c interfaceC26302c, boolean z14, String str2, AbstractC54976y abstractC54976y, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f184817d = str;
            this.f184818e = interfaceC26302c;
            this.f184819f = z14;
            this.f184820g = str2;
            this.f184821h = abstractC54976y;
            this.f184822i = function0;
            this.f184823j = i14;
            this.f184824k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45970v.m144827e(this.f184817d, this.f184818e, this.f184819f, this.f184820g, this.f184821h, this.f184822i, interfaceC3048a, C53512x1.m167679a(this.f184823j | 1), this.f184824k);
        }
    }

    /* compiled from: Toolbar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.v$i */
    public static final class i extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f184825d;

        /* renamed from: e */
        public final /* synthetic */ boolean f184826e;

        /* renamed from: f */
        public final /* synthetic */ C7437d f184827f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC26302c f184828g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Function0<Unit> function0, boolean z14, C7437d c7437d, InterfaceC26302c interfaceC26302c) {
            super(0);
            this.f184825d = function0;
            this.f184826e = z14;
            this.f184827f = c7437d;
            this.f184828g = interfaceC26302c;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Function0<Unit> function0 = this.f184825d;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            if (this.f184826e) {
                this.f184827f.m31249q3().invoke(C5899g.f31077a);
                return;
            }
            if (this.f184827f.getNavController().m100304w().isEmpty()) {
                InterfaceC26302c interfaceC26302c = this.f184828g;
                if ((interfaceC26302c != null ? interfaceC26302c.getMigrationParams() : null) != null) {
                    this.f184828g.mo78065L();
                    return;
                }
            }
            this.f184827f.getNavController().m100283f0();
        }
    }

    /* renamed from: a */
    public static final void m144823a(@NotNull UiToolBar uiToolBar, @NotNull InterfaceC26302c viewModel, AbstractC54976y abstractC54976y, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        AbstractC54976y dVar;
        int i17;
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(uiToolBar, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1756419022);
        if ((i15 & 2) != 0) {
            i16 = i14;
            dVar = new AbstractC54976y.d(EnumC54973v.f217488e);
            i17 = i16 & (-897);
        } else {
            i16 = i14;
            dVar = abstractC54976y;
            i17 = i16;
        }
        String description = null;
        Function0<Unit> function02 = (i15 & 4) != 0 ? null : function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1756419022, i17, -1, "com.eg.universal_login.ui.common.component.creation.ToOverlayToolBar (Toolbar.kt:42)");
        }
        TertiaryButton.Icon icon3 = uiToolBar.getActions().getToolbarAction().getPrimary().getTertiaryButton().getIcon();
        String token = (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getToken();
        boolean zU = token != null ? StringsKt.m130301U(token, "close", false, 2, null) : true;
        TertiaryButton.Icon icon4 = uiToolBar.getActions().getToolbarAction().getPrimary().getTertiaryButton().getIcon();
        if (icon4 != null && (icon = icon4.getIcon()) != null) {
            description = icon.getDescription();
        }
        int i18 = (i17 & 112) | (AbstractC54976y.f217504c << 12);
        int i19 = i17 << 6;
        int i24 = i18 | (57344 & i19) | (i19 & 458752);
        Function0<Unit> function03 = function02;
        boolean z14 = zU;
        AbstractC54976y abstractC54976y2 = dVar;
        m144827e(token, viewModel, z14, description, abstractC54976y2, function03, interfaceC3048aMo12172C, i24, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(uiToolBar, viewModel, abstractC54976y2, function03, i16, i15));
        }
    }

    /* renamed from: b */
    public static final void m144824b(@NotNull IdentitySingleColumnComponentLayout.Toolbar toolbar, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(toolbar, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-145626170);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-145626170, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToULToolbar (Toolbar.kt:28)");
        }
        TertiaryButton.Icon icon3 = toolbar.getActions().getToolbarAction().getPrimary().getTertiaryButton().getIcon();
        String description = null;
        String token = (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getToken();
        boolean zU = token != null ? StringsKt.m130301U(token, "close", false, 2, null) : true;
        TertiaryButton.Icon icon4 = toolbar.getActions().getToolbarAction().getPrimary().getTertiaryButton().getIcon();
        if (icon4 != null && (icon = icon4.getIcon()) != null) {
            description = icon.getDescription();
        }
        m144827e(token, viewModel, zU, description, null, null, interfaceC3048aMo12172C, i14 & 112, 48);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(toolbar, viewModel, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144825c(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r18, boolean r19, @org.jetbrains.annotations.NotNull java.lang.String r20, nd3.AbstractC54976y r21, androidx.compose.runtime.InterfaceC3048a r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C45970v.m144825c(kotlin.jvm.functions.Function0, boolean, java.lang.String, nd3.y, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final void m144826d(C7437d c7437d, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1242727519);
        if ((i15 & 2) != 0) {
            function0 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1242727519, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToolbarWithCloseButton (Toolbar.kt:57)");
        }
        if (c7437d != null) {
            m144825c(new d(c7437d.getNavController().m100304w().size() <= 2, c7437d, function0), true, C71330i.m223057b(C9492R.string.ul_navigation_description_close, interfaceC3048aMo12172C, 0), null, interfaceC3048aMo12172C, 48, 8);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(c7437d, function0, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014a  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144827e(java.lang.String r12, f23.InterfaceC26302c r13, boolean r14, java.lang.String r15, nd3.AbstractC54976y r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C45970v.m144827e(java.lang.String, f23.c, boolean, java.lang.String, nd3.y, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Function0<Unit> m144829g(boolean z14, C7437d c7437d, Function0<Unit> function0, InterfaceC26302c interfaceC26302c) {
        return new i(function0, z14, c7437d, interfaceC26302c);
    }

    /* renamed from: h */
    public static /* synthetic */ Function0 m144830h(boolean z14, C7437d c7437d, Function0 function0, InterfaceC26302c interfaceC26302c, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function0 = null;
        }
        if ((i14 & 8) != 0) {
            interfaceC26302c = null;
        }
        return m144829g(z14, c7437d, function0, interfaceC26302c);
    }

    /* renamed from: i */
    public static final boolean m144831i(String str) {
        if (str != null) {
            return StringsKt.m130301U(str, "close", false, 2, null) || StringsKt.m130301U(str, PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, false, 2, null);
        }
        return false;
    }
}
