package o93;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarActionIcon;
import nd3.EGDSToolBarButtonDimens;
import nd3.EGDSToolBarButtonIconDimens;
import nd3.EGDSToolBarButtonLabelDimens;
import nd3.EGDSToolbarButtonColors;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71326e;
import p607t1.C71327f;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pf3.C60012a;
import pf3.C60013b;
import r93.AbstractC63901c;
import r93.AbstractC63904f;
import r93.C63905g;

/* compiled from: EGDSTeamToolbarActions.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001ac\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aU\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u0015H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0017*\u00020\u0015H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001f\u001a\u00020\u001e2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a,\u0010%\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#H\u0003ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a3\u0010(\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010'\u001a\u00020\u0002H\u0003¢\u0006\u0004\b(\u0010)\u001a!\u0010+\u001a\u00020\u00172\b\u0010*\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-²\u0006\f\u0010'\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Lr93/c;", "buttonType", "", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", "Lnd3/b;", IconElement.JSON_PROPERTY_ICON, "", PillElement.JSON_PROPERTY_LABEL, "Lr93/f;", "toolbarType", "Lkotlin/Function0;", "", "onClick", "", "onClickLabel", "e", "(Lr93/c;ZLandroidx/compose/ui/Modifier;Lnd3/b;Ljava/lang/CharSequence;Lr93/f;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lr93/c;ZLandroidx/compose/ui/Modifier;Lnd3/b;Lr93/f;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lnd3/h;", "Lkotlin/Pair;", "Ll2/h;", "m", "(Lnd3/h;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "n", "(Lnd3/h;Landroidx/compose/runtime/a;I)F", "", "cornerRadius", "Landroidx/compose/foundation/shape/d;", "l", "(Ljava/lang/Integer;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "Lnd3/l;", "labelDimens", "Landroidx/compose/ui/graphics/Color;", "labelColor", "b", "(Ljava/lang/String;Lnd3/l;JLandroidx/compose/runtime/a;I)V", "isPressed", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lr93/c;ZLnd3/b;ZLandroidx/compose/runtime/a;II)V", "elevation", "k", "(Ljava/lang/Integer;Lr93/f;Landroidx/compose/runtime/a;I)F", "app-shell_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o93.b */
/* loaded from: classes7.dex */
public final class C57200b {

    /* compiled from: EGDSTeamToolbarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63901c f226826d;

        /* renamed from: e */
        public final /* synthetic */ boolean f226827e;

        /* renamed from: f */
        public final /* synthetic */ EGDSToolBarActionIcon f226828f;

        /* renamed from: g */
        public final /* synthetic */ boolean f226829g;

        /* renamed from: h */
        public final /* synthetic */ int f226830h;

        /* renamed from: i */
        public final /* synthetic */ int f226831i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC63901c abstractC63901c, boolean z14, EGDSToolBarActionIcon eGDSToolBarActionIcon, boolean z15, int i14, int i15) {
            super(2);
            this.f226826d = abstractC63901c;
            this.f226827e = z14;
            this.f226828f = eGDSToolBarActionIcon;
            this.f226829g = z15;
            this.f226830h = i14;
            this.f226831i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57200b.m178329a(this.f226826d, this.f226827e, this.f226828f, this.f226829g, interfaceC3048a, C53512x1.m167679a(this.f226830h | 1), this.f226831i);
        }
    }

    /* compiled from: EGDSTeamToolbarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f226832d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarButtonLabelDimens f226833e;

        /* renamed from: f */
        public final /* synthetic */ long f226834f;

        /* renamed from: g */
        public final /* synthetic */ int f226835g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, EGDSToolBarButtonLabelDimens eGDSToolBarButtonLabelDimens, long j14, int i14) {
            super(2);
            this.f226832d = str;
            this.f226833e = eGDSToolBarButtonLabelDimens;
            this.f226834f = j14;
            this.f226835g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57200b.m178330b(this.f226832d, this.f226833e, this.f226834f, interfaceC3048a, C53512x1.m167679a(this.f226835g | 1));
        }
    }

    /* compiled from: EGDSTeamToolbarActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: o93.b$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f226836d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f226837e;

        /* compiled from: EGDSTeamToolbarActions.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: o93.b$c$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f226838d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f226838d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f226838d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Function0<Unit> function0) {
            super(1);
            this.f226836d = str;
            this.f226837e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "toolbarIconOnlyActionButton");
            C77035t.m241591A(semantics, this.f226836d, new a(this.f226837e));
        }
    }

    /* compiled from: EGDSTeamToolbarActions.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: o93.b$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionIcon f226839d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC63901c f226840e;

        /* renamed from: f */
        public final /* synthetic */ boolean f226841f;

        /* renamed from: g */
        public final /* synthetic */ EGDSToolBarButtonIconDimens f226842g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f226843h;

        /* compiled from: EGDSTeamToolbarActions.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: o93.b$d$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f226844d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i14) {
                super(1);
                this.f226844d = i14;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241666u0(semantics, "toolbarActionButtonIcon");
                C60013b.f238599a.m187451a(semantics, this.f226844d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSToolBarActionIcon eGDSToolBarActionIcon, AbstractC63901c abstractC63901c, boolean z14, EGDSToolBarButtonIconDimens eGDSToolBarButtonIconDimens, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            super(2);
            this.f226839d = eGDSToolBarActionIcon;
            this.f226840e = abstractC63901c;
            this.f226841f = z14;
            this.f226842g = eGDSToolBarButtonIconDimens;
            this.f226843h = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1718452131, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.IconOnlyToolbarActionButton.<anonymous> (EGDSTeamToolbarActions.kt:167)");
            }
            String iconContentDescription = this.f226839d.getIconContentDescription();
            Integer iconRes = this.f226839d.getIconRes();
            if (iconRes != null) {
                AbstractC63901c abstractC63901c = this.f226840e;
                boolean z14 = this.f226841f;
                EGDSToolBarButtonIconDimens eGDSToolBarButtonIconDimens = this.f226842g;
                InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f226843h;
                int iIntValue = iconRes.intValue();
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048a, 0);
                long jM198757f = C63905g.m198757f(abstractC63901c, z14, C57200b.m178332d(interfaceC53426d3), interfaceC3048a, EGDSToolbarButtonColors.f217376c);
                Modifier modifierM7580o = C2043r1.m7580o(Modifier.INSTANCE, C42759h.m134762p(C71327f.m223050a(eGDSToolBarButtonIconDimens.getIconSize(), interfaceC3048a, 0) * C60012a.m187448a(interfaceC3048a, 0)));
                interfaceC3048a.mo12271u(212081011);
                boolean zMo12283y = interfaceC3048a.mo12283y(iIntValue);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(iIntValue);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C2801r1.m11139a(abstractC31158cM223049c, iconContentDescription, C77028m.m241498f(modifierM7580o, false, (Function1) objMo12199O, 1, null), jM198757f, interfaceC3048a, 8, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamToolbarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.b$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63901c f226845d;

        /* renamed from: e */
        public final /* synthetic */ boolean f226846e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f226847f;

        /* renamed from: g */
        public final /* synthetic */ EGDSToolBarActionIcon f226848g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC63904f f226849h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f226850i;

        /* renamed from: j */
        public final /* synthetic */ String f226851j;

        /* renamed from: k */
        public final /* synthetic */ int f226852k;

        /* renamed from: l */
        public final /* synthetic */ int f226853l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC63901c abstractC63901c, boolean z14, Modifier modifier, EGDSToolBarActionIcon eGDSToolBarActionIcon, AbstractC63904f abstractC63904f, Function0<Unit> function0, String str, int i14, int i15) {
            super(2);
            this.f226845d = abstractC63901c;
            this.f226846e = z14;
            this.f226847f = modifier;
            this.f226848g = eGDSToolBarActionIcon;
            this.f226849h = abstractC63904f;
            this.f226850i = function0;
            this.f226851j = str;
            this.f226852k = i14;
            this.f226853l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57200b.m178331c(this.f226845d, this.f226846e, this.f226847f, this.f226848g, this.f226849h, this.f226850i, this.f226851j, interfaceC3048a, C53512x1.m167679a(this.f226852k | 1), this.f226853l);
        }
    }

    /* compiled from: EGDSTeamToolbarActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: o93.b$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionIcon f226854d;

        /* renamed from: e */
        public final /* synthetic */ String f226855e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f226856f;

        /* compiled from: EGDSTeamToolbarActions.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: o93.b$f$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f226857d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f226857d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f226857d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EGDSToolBarActionIcon eGDSToolBarActionIcon, String str, Function0<Unit> function0) {
            super(1);
            this.f226854d = eGDSToolBarActionIcon;
            this.f226855e = str;
            this.f226856f = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Integer iconRes;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "toolbarActionButton");
            EGDSToolBarActionIcon eGDSToolBarActionIcon = this.f226854d;
            if (eGDSToolBarActionIcon != null && (iconRes = eGDSToolBarActionIcon.getIconRes()) != null) {
                C60013b.f238599a.m187451a(semantics, iconRes.intValue());
            }
            C77035t.m241591A(semantics, this.f226855e, new a(this.f226856f));
        }
    }

    /* compiled from: EGDSTeamToolbarActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: o93.b$g */
    public static final class g extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f226858d;

        /* renamed from: e */
        public final /* synthetic */ float f226859e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC63901c f226860f;

        /* renamed from: g */
        public final /* synthetic */ boolean f226861g;

        /* renamed from: h */
        public final /* synthetic */ EGDSToolBarActionIcon f226862h;

        /* renamed from: i */
        public final /* synthetic */ CharSequence f226863i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f226864j;

        /* renamed from: k */
        public final /* synthetic */ EGDSToolBarButtonDimens f226865k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f14, float f15, AbstractC63901c abstractC63901c, boolean z14, EGDSToolBarActionIcon eGDSToolBarActionIcon, CharSequence charSequence, InterfaceC53426d3<Boolean> interfaceC53426d3, EGDSToolBarButtonDimens eGDSToolBarButtonDimens) {
            super(3);
            this.f226858d = f14;
            this.f226859e = f15;
            this.f226860f = abstractC63901c;
            this.f226861g = z14;
            this.f226862h = eGDSToolBarActionIcon;
            this.f226863i = charSequence;
            this.f226864j = interfaceC53426d3;
            this.f226865k = eGDSToolBarButtonDimens;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(252925003, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolBarActionButton.<anonymous> (EGDSTeamToolbarActions.kt:103)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM7566a = C2043r1.m7566a(Modifier.INSTANCE, this.f226858d, this.f226859e);
            AbstractC63901c abstractC63901c = this.f226860f;
            boolean z14 = this.f226861g;
            EGDSToolBarActionIcon eGDSToolBarActionIcon = this.f226862h;
            CharSequence charSequence = this.f226863i;
            InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f226864j;
            EGDSToolBarButtonDimens eGDSToolBarButtonDimens = this.f226865k;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7566a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            boolean zM178334f = C57200b.m178334f(interfaceC53426d3);
            int i15 = EGDSToolbarButtonColors.f217376c;
            C57200b.m178329a(abstractC63901c, z14, eGDSToolBarActionIcon, zM178334f, interfaceC3048a, (EGDSToolBarActionIcon.f217379d << 6) | i15, 0);
            interfaceC3048a.mo12271u(-2052353959);
            if (charSequence != null) {
                C57200b.m178330b(charSequence.toString(), eGDSToolBarButtonDimens.getLabelDimens(), C63905g.m198754c(abstractC63901c, z14, C57200b.m178334f(interfaceC53426d3), interfaceC3048a, i15), interfaceC3048a, EGDSToolBarButtonLabelDimens.f217426d << 3);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamToolbarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.b$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63901c f226866d;

        /* renamed from: e */
        public final /* synthetic */ boolean f226867e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f226868f;

        /* renamed from: g */
        public final /* synthetic */ EGDSToolBarActionIcon f226869g;

        /* renamed from: h */
        public final /* synthetic */ CharSequence f226870h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC63904f f226871i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f226872j;

        /* renamed from: k */
        public final /* synthetic */ String f226873k;

        /* renamed from: l */
        public final /* synthetic */ int f226874l;

        /* renamed from: m */
        public final /* synthetic */ int f226875m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC63901c abstractC63901c, boolean z14, Modifier modifier, EGDSToolBarActionIcon eGDSToolBarActionIcon, CharSequence charSequence, AbstractC63904f abstractC63904f, Function0<Unit> function0, String str, int i14, int i15) {
            super(2);
            this.f226866d = abstractC63901c;
            this.f226867e = z14;
            this.f226868f = modifier;
            this.f226869g = eGDSToolBarActionIcon;
            this.f226870h = charSequence;
            this.f226871i = abstractC63904f;
            this.f226872j = function0;
            this.f226873k = str;
            this.f226874l = i14;
            this.f226875m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57200b.m178333e(this.f226866d, this.f226867e, this.f226868f, this.f226869g, this.f226870h, this.f226871i, this.f226872j, this.f226873k, interfaceC3048a, C53512x1.m167679a(this.f226874l | 1), this.f226875m);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178329a(r93.AbstractC63901c r22, boolean r23, nd3.EGDSToolBarActionIcon r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o93.C57200b.m178329a(r93.c, boolean, nd3.b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m178330b(String str, EGDSToolBarButtonLabelDimens eGDSToolBarButtonLabelDimens, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1847026372);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSToolBarButtonLabelDimens) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1847026372, i15, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ButtonLabel (EGDSTeamToolbarActions.kt:212)");
            }
            if (eGDSToolBarButtonLabelDimens == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "toolbarActionLabel"), j14, 0L, null, null, null, C42774w.m134876f(0), null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 1, 0, null, C72522f.f292892a.m228463L0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, 12582960 | (i15 & 14) | (i15 & 896), 3072, 56696);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(str, eGDSToolBarButtonLabelDimens, j14, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0137  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178331c(@org.jetbrains.annotations.NotNull r93.AbstractC63901c r29, boolean r30, androidx.compose.p019ui.Modifier r31, nd3.EGDSToolBarActionIcon r32, @org.jetbrains.annotations.NotNull r93.AbstractC63904f r33, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r34, java.lang.String r35, androidx.compose.runtime.InterfaceC3048a r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o93.C57200b.m178331c(r93.c, boolean, androidx.compose.ui.Modifier, nd3.b, r93.f, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final boolean m178332d(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178333e(@org.jetbrains.annotations.NotNull r93.AbstractC63901c r33, boolean r34, androidx.compose.p019ui.Modifier r35, nd3.EGDSToolBarActionIcon r36, java.lang.CharSequence r37, @org.jetbrains.annotations.NotNull r93.AbstractC63904f r38, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r39, java.lang.String r40, androidx.compose.runtime.InterfaceC3048a r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o93.C57200b.m178333e(r93.c, boolean, androidx.compose.ui.Modifier, nd3.b, java.lang.CharSequence, r93.f, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final boolean m178334f(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final float m178339k(Integer num, AbstractC63904f abstractC63904f, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(350954405);
        if (C3049b.m12463J()) {
            C3049b.m12472S(350954405, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.buttonElevation (EGDSTeamToolbarActions.kt:256)");
        }
        int i15 = (i14 >> 3) & 14;
        if (C57201c.m178363u(abstractC63904f, interfaceC3048a, i15) && C57201c.m178362t(abstractC63904f, interfaceC3048a, i15) && num != null) {
            float fM223050a = C71327f.m223050a(num.intValue(), interfaceC3048a, i14 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM223050a;
        }
        float fM134762p = C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: l */
    public static final RoundedCornerShape m178340l(Integer num, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-981380439);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-981380439, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.getButtonShape (EGDSTeamToolbarActions.kt:202)");
        }
        interfaceC3048a.mo12271u(-1517754941);
        C42759h c42759hM134760k = num == null ? null : C42759h.m134760k(C71327f.m223050a(num.intValue(), interfaceC3048a, 0));
        interfaceC3048a.mo12262r();
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c42759hM134760k == null ? C18518c.f60317a.m48242R(interfaceC3048a, C18518c.f60318b) : c42759hM134760k.m134769v());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: m */
    public static final Pair<C42759h, C42759h> m178341m(EGDSToolBarButtonDimens eGDSToolBarButtonDimens, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(10193490);
        if (C3049b.m12463J()) {
            C3049b.m12472S(10193490, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.getButtonSizes (EGDSTeamToolbarActions.kt:187)");
        }
        float fM134762p = C42759h.m134762p(C71327f.m223050a(eGDSToolBarButtonDimens.getHeight(), interfaceC3048a, 0) * C60012a.m187448a(interfaceC3048a, 0));
        Integer width = eGDSToolBarButtonDimens.getWidth();
        C42759h c42759hM134760k = width == null ? null : C42759h.m134760k(C42759h.m134762p(C71327f.m223050a(width.intValue(), interfaceC3048a, 0) * C60012a.m187448a(interfaceC3048a, 0)));
        Pair<C42759h, C42759h> pair = new Pair<>(C42759h.m134760k(fM134762p), C42759h.m134760k(c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* renamed from: n */
    public static final float m178342n(EGDSToolBarButtonDimens eGDSToolBarButtonDimens, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1473179773);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1473179773, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.getHorizontalSpacing (EGDSTeamToolbarActions.kt:194)");
        }
        Integer horizontalSpacing = eGDSToolBarButtonDimens.getHorizontalSpacing();
        C42759h c42759hM134760k = horizontalSpacing == null ? null : C42759h.m134760k(C71327f.m223050a(horizontalSpacing.intValue(), interfaceC3048a, 0));
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }
}
