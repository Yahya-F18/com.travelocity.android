package o93;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import l93.C43322a;
import nd3.EGDSToolBarActionIcon;
import nd3.EGDSToolBarActionItem;
import nd3.EGDSToolbarButtonColors;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p607t1.C71327f;
import p658v0.C76975c;
import pf3.C60012a;
import r93.AbstractC63901c;
import r93.AbstractC63904f;
import r93.C63905g;

/* compiled from: EGDSTeamToolbar.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\u001a¾\u0001\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u00152\u0019\b\u0002\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0015¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a³\u0001\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0019\b\u0002\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0015¢\u0006\u0002\b\u00182\u0019\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u0018H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010\u001f\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\tH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\tH\u0003¢\u0006\u0004\b%\u0010#\u001a9\u0010'\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010&\u001a\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0015H\u0003¢\u0006\u0004\b'\u0010(\u001a3\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0015H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0080\u0001\u0010/\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0015¢\u0006\u0002\b\u00182\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0015¢\u0006\u0002\b\u00182\u0019\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00182\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0015¢\u0006\u0002\b\u0018H\u0003ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a\u0017\u00102\u001a\u0002012\u0006\u0010&\u001a\u00020\u0000H\u0003¢\u0006\u0004\b2\u00103\u001aY\u0010:\u001a\u00020\u00072\b\b\u0001\u00105\u001a\u0002042\u0006\u0010&\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u00107\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\t2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b:\u0010;\u001a\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0000H\u0001¢\u0006\u0004\b<\u0010=\u001a\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0000H\u0001¢\u0006\u0004\b>\u0010=\"\u0014\u0010A\u001a\u00020,8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006B"}, m122960d2 = {"Lr93/f;", "type", "Lnd3/t;", "navigationIcon", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onNavigationItemClick", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", "rating", "", "navigationItemEnabled", "navigationIconContentDescription", "navigationOnClickLabel", "", "Lnd3/e;", "actions", "Lkotlin/Function1;", "onActionItemClick", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "flexibleContent", "b", "(Lr93/f;Lnd3/t;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "h", "(Lr93/f;Lnd3/t;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "toolBarType", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lr93/f;Landroidx/compose/runtime/a;I)V", "titleText", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "subTitleText", "e", "toolbarType", "d", "(Ljava/util/List;Lr93/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnd3/e;Lr93/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "pageMargin", "navigationContent", "i", "(FLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lr93/c;", "r", "(Lr93/f;Landroidx/compose/runtime/a;I)Lr93/c;", "", "iconRes", "isEnabled", "iconContentDescription", "onClickLabel", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILr93/f;ZLandroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "u", "(Lr93/f;Landroidx/compose/runtime/a;I)Z", "t", "s", "(Landroidx/compose/runtime/a;I)F", "teamToolbarSizingHeight", "app-shell_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o93.c */
/* loaded from: classes7.dex */
public final class C57201c {

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f226876d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC63904f f226877e;

        /* renamed from: f */
        public final /* synthetic */ boolean f226878f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f226879g;

        /* renamed from: h */
        public final /* synthetic */ String f226880h;

        /* renamed from: i */
        public final /* synthetic */ String f226881i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f226882j;

        /* renamed from: k */
        public final /* synthetic */ int f226883k;

        /* renamed from: l */
        public final /* synthetic */ int f226884l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, AbstractC63904f abstractC63904f, boolean z14, Modifier modifier, String str, String str2, Function0<Unit> function0, int i15, int i16) {
            super(2);
            this.f226876d = i14;
            this.f226877e = abstractC63904f;
            this.f226878f = z14;
            this.f226879g = modifier;
            this.f226880h = str;
            this.f226881i = str2;
            this.f226882j = function0;
            this.f226883k = i15;
            this.f226884l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178343a(this.f226876d, this.f226877e, this.f226878f, this.f226879g, this.f226880h, this.f226881i, this.f226882j, interfaceC3048a, C53512x1.m167679a(this.f226883k | 1), this.f226884l);
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$b */
    public static final class b extends Lambda implements Function1<EGDSToolBarActionItem, Unit> {

        /* renamed from: d */
        public static final b f226885d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m178364a(@NotNull EGDSToolBarActionItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionItem eGDSToolBarActionItem) {
            m178364a(eGDSToolBarActionItem);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: o93.c$c */
    public static final class c extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionItem> f226886d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC63904f f226887e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f226888f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<EGDSToolBarActionItem> list, AbstractC63904f abstractC63904f, Function1<? super EGDSToolBarActionItem, Unit> function1) {
            super(3);
            this.f226886d = list;
            this.f226887e = abstractC63904f;
            this.f226888f = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 ToolbarContainer, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(ToolbarContainer, "$this$ToolbarContainer");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(789456778, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.EGDSTeamToolbar.<anonymous> (EGDSTeamToolbar.kt:117)");
            }
            C57201c.m178346d(this.f226886d, this.f226887e, this.f226888f, interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63904f f226889d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f226890e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f226891f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f226892g;

        /* renamed from: h */
        public final /* synthetic */ String f226893h;

        /* renamed from: i */
        public final /* synthetic */ String f226894i;

        /* renamed from: j */
        public final /* synthetic */ Float f226895j;

        /* renamed from: k */
        public final /* synthetic */ boolean f226896k;

        /* renamed from: l */
        public final /* synthetic */ String f226897l;

        /* renamed from: m */
        public final /* synthetic */ String f226898m;

        /* renamed from: n */
        public final /* synthetic */ List<EGDSToolBarActionItem> f226899n;

        /* renamed from: o */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f226900o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226901p;

        /* renamed from: q */
        public final /* synthetic */ int f226902q;

        /* renamed from: r */
        public final /* synthetic */ int f226903r;

        /* renamed from: s */
        public final /* synthetic */ int f226904s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC63904f abstractC63904f, EnumC54971t enumC54971t, Modifier modifier, Function0<Unit> function0, String str, String str2, Float f14, boolean z14, String str3, String str4, List<EGDSToolBarActionItem> list, Function1<? super EGDSToolBarActionItem, Unit> function1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15, int i16) {
            super(2);
            this.f226889d = abstractC63904f;
            this.f226890e = enumC54971t;
            this.f226891f = modifier;
            this.f226892g = function0;
            this.f226893h = str;
            this.f226894i = str2;
            this.f226895j = f14;
            this.f226896k = z14;
            this.f226897l = str3;
            this.f226898m = str4;
            this.f226899n = list;
            this.f226900o = function1;
            this.f226901p = function3;
            this.f226902q = i14;
            this.f226903r = i15;
            this.f226904s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178344b(this.f226889d, this.f226890e, this.f226891f, this.f226892g, this.f226893h, this.f226894i, this.f226895j, this.f226896k, this.f226897l, this.f226898m, this.f226899n, this.f226900o, this.f226901p, interfaceC3048a, C53512x1.m167679a(this.f226902q | 1), C53512x1.m167679a(this.f226903r), this.f226904s);
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f226905d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionItem f226906e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super EGDSToolBarActionItem, Unit> function1, EGDSToolBarActionItem eGDSToolBarActionItem) {
            super(0);
            this.f226905d = function1;
            this.f226906e = eGDSToolBarActionItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f226905d.invoke(this.f226906e);
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f226907d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionItem f226908e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super EGDSToolBarActionItem, Unit> function1, EGDSToolBarActionItem eGDSToolBarActionItem) {
            super(0);
            this.f226907d = function1;
            this.f226908e = eGDSToolBarActionItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f226907d.invoke(this.f226908e);
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f226909d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionItem f226910e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super EGDSToolBarActionItem, Unit> function1, EGDSToolBarActionItem eGDSToolBarActionItem) {
            super(0);
            this.f226909d = function1;
            this.f226910e = eGDSToolBarActionItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f226909d.invoke(this.f226910e);
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionItem f226911d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC63904f f226912e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f226913f;

        /* renamed from: g */
        public final /* synthetic */ int f226914g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(EGDSToolBarActionItem eGDSToolBarActionItem, AbstractC63904f abstractC63904f, Function1<? super EGDSToolBarActionItem, Unit> function1, int i14) {
            super(2);
            this.f226911d = eGDSToolBarActionItem;
            this.f226912e = abstractC63904f;
            this.f226913f = function1;
            this.f226914g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178345c(this.f226911d, this.f226912e, this.f226913f, interfaceC3048a, C53512x1.m167679a(this.f226914g | 1));
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionItem> f226915d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC63904f f226916e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionItem, Unit> f226917f;

        /* renamed from: g */
        public final /* synthetic */ int f226918g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(List<EGDSToolBarActionItem> list, AbstractC63904f abstractC63904f, Function1<? super EGDSToolBarActionItem, Unit> function1, int i14) {
            super(2);
            this.f226915d = list;
            this.f226916e = abstractC63904f;
            this.f226917f = function1;
            this.f226918g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178346d(this.f226915d, this.f226916e, this.f226917f, interfaceC3048a, C53512x1.m167679a(this.f226918g | 1));
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f226919d;

        /* renamed from: e */
        public final /* synthetic */ int f226920e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, int i14) {
            super(2);
            this.f226919d = str;
            this.f226920e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178347e(this.f226919d, interfaceC3048a, C53512x1.m167679a(this.f226920e | 1));
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f226921d;

        /* renamed from: e */
        public final /* synthetic */ int f226922e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, int i14) {
            super(2);
            this.f226921d = str;
            this.f226922e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178348f(this.f226921d, interfaceC3048a, C53512x1.m167679a(this.f226922e | 1));
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f226923d;

        /* renamed from: e */
        public final /* synthetic */ String f226924e;

        /* renamed from: f */
        public final /* synthetic */ Float f226925f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC63904f f226926g;

        /* renamed from: h */
        public final /* synthetic */ int f226927h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, String str2, Float f14, AbstractC63904f abstractC63904f, int i14) {
            super(2);
            this.f226923d = str;
            this.f226924e = str2;
            this.f226925f = f14;
            this.f226926g = abstractC63904f;
            this.f226927h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178349g(this.f226923d, this.f226924e, this.f226925f, this.f226926g, interfaceC3048a, C53512x1.m167679a(this.f226927h | 1));
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: o93.c$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63904f f226928d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226929e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226930f;

        /* renamed from: g */
        public final /* synthetic */ String f226931g;

        /* renamed from: h */
        public final /* synthetic */ String f226932h;

        /* renamed from: i */
        public final /* synthetic */ Float f226933i;

        /* renamed from: j */
        public final /* synthetic */ EnumC54971t f226934j;

        /* renamed from: k */
        public final /* synthetic */ boolean f226935k;

        /* renamed from: l */
        public final /* synthetic */ String f226936l;

        /* renamed from: m */
        public final /* synthetic */ String f226937m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f226938n;

        /* compiled from: EGDSTeamToolbar.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: o93.c$m$a */
        public static final class a extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f226939d;

            /* renamed from: e */
            public final /* synthetic */ String f226940e;

            /* renamed from: f */
            public final /* synthetic */ Float f226941f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC63904f f226942g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, Float f14, AbstractC63904f abstractC63904f) {
                super(3);
                this.f226939d = str;
                this.f226940e = str2;
                this.f226941f = f14;
                this.f226942g = abstractC63904f;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2035o1 ToolbarContent, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(ToolbarContent, "$this$ToolbarContent");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(159065866, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous>.<anonymous> (EGDSTeamToolbar.kt:152)");
                }
                String str = this.f226939d;
                if (str != null) {
                    C57201c.m178349g(str, this.f226940e, this.f226941f, this.f226942g, interfaceC3048a, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: EGDSTeamToolbar.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: o93.c$m$b */
        public static final class b extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EnumC54971t f226943d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC63904f f226944e;

            /* renamed from: f */
            public final /* synthetic */ boolean f226945f;

            /* renamed from: g */
            public final /* synthetic */ String f226946g;

            /* renamed from: h */
            public final /* synthetic */ String f226947h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f226948i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EnumC54971t enumC54971t, AbstractC63904f abstractC63904f, boolean z14, String str, String str2, Function0<Unit> function0) {
                super(3);
                this.f226943d = enumC54971t;
                this.f226944e = abstractC63904f;
                this.f226945f = z14;
                this.f226946g = str;
                this.f226947h = str2;
                this.f226948i = function0;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2035o1 ToolbarContent, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(ToolbarContent, "$this$ToolbarContent");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(730295209, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous>.<anonymous> (EGDSTeamToolbar.kt:162)");
                }
                C57201c.m178343a(this.f226943d.getCom.expediagroup.ui.platform.mojo.protocol.model.IconElement.JSON_PROPERTY_ICON java.lang.String(), this.f226944e, this.f226945f, null, this.f226946g, this.f226947h, this.f226948i, interfaceC3048a, 0, 8);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(AbstractC63904f abstractC63904f, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, String str, String str2, Float f14, EnumC54971t enumC54971t, boolean z14, String str3, String str4, Function0<Unit> function0) {
            super(2);
            this.f226928d = abstractC63904f;
            this.f226929e = function3;
            this.f226930f = function32;
            this.f226931g = str;
            this.f226932h = str2;
            this.f226933i = f14;
            this.f226934j = enumC54971t;
            this.f226935k = z14;
            this.f226936l = str3;
            this.f226937m = str4;
            this.f226938n = function0;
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
                C3049b.m12472S(-649712450, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous> (EGDSTeamToolbar.kt:149)");
            }
            C57201c.m178351i(C71327f.m223050a(this.f226928d.getMarginType().getCom.expediagroup.ui.platform.mojo.protocol.model.SpacingElement.JSON_PROPERTY_MARGIN java.lang.String(), interfaceC3048a, 0), C76975c.m241308e(159065866, true, new a(this.f226931g, this.f226932h, this.f226933i, this.f226928d), interfaceC3048a, 54), C76975c.m241308e(730295209, true, new b(this.f226934j, this.f226928d, this.f226935k, this.f226936l, this.f226937m, this.f226938n), interfaceC3048a, 54), this.f226929e, this.f226930f, interfaceC3048a, 432);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63904f f226949d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f226950e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f226951f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f226952g;

        /* renamed from: h */
        public final /* synthetic */ String f226953h;

        /* renamed from: i */
        public final /* synthetic */ String f226954i;

        /* renamed from: j */
        public final /* synthetic */ Float f226955j;

        /* renamed from: k */
        public final /* synthetic */ boolean f226956k;

        /* renamed from: l */
        public final /* synthetic */ String f226957l;

        /* renamed from: m */
        public final /* synthetic */ String f226958m;

        /* renamed from: n */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226959n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226960o;

        /* renamed from: p */
        public final /* synthetic */ int f226961p;

        /* renamed from: q */
        public final /* synthetic */ int f226962q;

        /* renamed from: r */
        public final /* synthetic */ int f226963r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(AbstractC63904f abstractC63904f, EnumC54971t enumC54971t, Modifier modifier, Function0<Unit> function0, String str, String str2, Float f14, boolean z14, String str3, String str4, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f226949d = abstractC63904f;
            this.f226950e = enumC54971t;
            this.f226951f = modifier;
            this.f226952g = function0;
            this.f226953h = str;
            this.f226954i = str2;
            this.f226955j = f14;
            this.f226956k = z14;
            this.f226957l = str3;
            this.f226958m = str4;
            this.f226959n = function3;
            this.f226960o = function32;
            this.f226961p = i14;
            this.f226962q = i15;
            this.f226963r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178350h(this.f226949d, this.f226950e, this.f226951f, this.f226952g, this.f226953h, this.f226954i, this.f226955j, this.f226956k, this.f226957l, this.f226958m, this.f226959n, this.f226960o, interfaceC3048a, C53512x1.m167679a(this.f226961p | 1), C53512x1.m167679a(this.f226962q), this.f226963r);
        }
    }

    /* compiled from: EGDSTeamToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o93.c$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f226964d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226965e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226966f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226967g;

        /* renamed from: h */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f226968h;

        /* renamed from: i */
        public final /* synthetic */ int f226969i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(float f14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function33, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function34, int i14) {
            super(2);
            this.f226964d = f14;
            this.f226965e = function3;
            this.f226966f = function32;
            this.f226967g = function33;
            this.f226968h = function34;
            this.f226969i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57201c.m178351i(this.f226964d, this.f226965e, this.f226966f, this.f226967g, this.f226968h, interfaceC3048a, C53512x1.m167679a(this.f226969i | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178343a(int r18, r93.AbstractC63904f r19, boolean r20, androidx.compose.p019ui.Modifier r21, java.lang.String r22, java.lang.String r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o93.C57201c.m178343a(int, r93.f, boolean, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0134  */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178344b(@org.jetbrains.annotations.NotNull r93.AbstractC63904f r29, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r30, androidx.compose.p019ui.Modifier r31, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r32, java.lang.String r33, java.lang.String r34, java.lang.Float r35, boolean r36, java.lang.String r37, java.lang.String r38, java.util.List<nd3.EGDSToolBarActionItem> r39, kotlin.jvm.functions.Function1<? super nd3.EGDSToolBarActionItem, kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, int r43, int r44, int r45) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o93.C57201c.m178344b(r93.f, nd3.t, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, boolean, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m178345c(EGDSToolBarActionItem eGDSToolBarActionItem, AbstractC63904f abstractC63904f, Function1<? super EGDSToolBarActionItem, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC63904f abstractC63904f2 = abstractC63904f;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1769309320);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSToolBarActionItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC63904f2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1769309320, i15, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolBarActions (EGDSTeamToolbar.kt:256)");
            }
            AbstractC63901c abstractC63901cM178360r = m178360r(abstractC63904f2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            String title = eGDSToolBarActionItem.getTitle();
            if (title == null) {
                title = "";
            }
            if (title.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(1483941655);
                Integer iconResource = eGDSToolBarActionItem.getIconResource();
                if (iconResource != null) {
                    int iIntValue = iconResource.intValue();
                    boolean isEnabled = eGDSToolBarActionItem.getIsEnabled();
                    String contentDescription = eGDSToolBarActionItem.getContentDescription();
                    String onClickLabel = eGDSToolBarActionItem.getOnClickLabel();
                    interfaceC3048aMo12172C.mo12271u(929612518);
                    boolean z14 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new e(function1, eGDSToolBarActionItem);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m178343a(iIntValue, abstractC63904f, isEnabled, null, contentDescription, onClickLabel, (Function0) objMo12199O, interfaceC3048aMo12172C, i15 & 112, 8);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
                abstractC63904f2 = abstractC63904f;
            } else if (eGDSToolBarActionItem.getIconResource() != null) {
                interfaceC3048aMo12172C.mo12271u(1484427022);
                boolean isEnabled2 = eGDSToolBarActionItem.getIsEnabled();
                EGDSToolBarActionIcon eGDSToolBarActionIcon = new EGDSToolBarActionIcon(eGDSToolBarActionItem.getIconResource(), eGDSToolBarActionItem.getContentDescription(), null, 4, null);
                String title2 = eGDSToolBarActionItem.getTitle();
                interfaceC3048aMo12172C.mo12271u(1571915271);
                boolean z15 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new f(function1, eGDSToolBarActionItem);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                abstractC63904f2 = abstractC63904f;
                C57200b.m178333e(abstractC63901cM178360r, isEnabled2, null, eGDSToolBarActionIcon, title2, abstractC63904f2, (Function0) objMo12199O2, eGDSToolBarActionItem.getOnClickLabel(), interfaceC3048aMo12172C, ((i15 << 12) & 458752) | EGDSToolbarButtonColors.f217376c | (EGDSToolBarActionIcon.f217379d << 9), 4);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1484864556);
                boolean isEnabled3 = eGDSToolBarActionItem.getIsEnabled();
                String title3 = eGDSToolBarActionItem.getTitle();
                interfaceC3048aMo12172C.mo12271u(1571926471);
                boolean z16 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new g(function1, eGDSToolBarActionItem);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                abstractC63904f2 = abstractC63904f;
                C57200b.m178333e(abstractC63901cM178360r, isEnabled3, null, null, title3, abstractC63904f2, (Function0) objMo12199O3, eGDSToolBarActionItem.getOnClickLabel(), interfaceC3048aMo12172C, ((i15 << 12) & 458752) | EGDSToolbarButtonColors.f217376c, 12);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(eGDSToolBarActionItem, abstractC63904f2, function1, i14));
        }
    }

    /* renamed from: d */
    public static final void m178346d(List<EGDSToolBarActionItem> list, AbstractC63904f abstractC63904f, Function1<? super EGDSToolBarActionItem, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1087522202);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1087522202, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolBarActionsArea (EGDSTeamToolbar.kt:237)");
        }
        C2008g.e eVarM7422c = C2008g.f10113a.m7422c();
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), "toolbarActionItems");
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7422c, cVarM12806i, interfaceC3048aMo12172C, 54);
        int i15 = 0;
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12271u(1591816064);
        for (Object obj : list) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            m178345c((EGDSToolBarActionItem) obj, abstractC63904f, function1, interfaceC3048aMo12172C, i14 & 1008);
            i15 = i16;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(list, abstractC63904f, function1, i14));
        }
    }

    /* renamed from: e */
    public static final void m178347e(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(512529161);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(512529161, i15, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolBarSubTitle (EGDSTeamToolbar.kt:220)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "toolbarSubtitle"), C63905g.m198759h(interfaceC3048aMo12172C, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99528d()), 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, C72522f.f292892a.m228465M0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, (i15 & 14) | 48, 3120, 54776);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(str, i14));
        }
    }

    /* renamed from: f */
    public static final void m178348f(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-632276253);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632276253, i15, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolBarTitle (EGDSTeamToolbar.kt:207)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "EGDSToolbarTitle"), C63905g.m198760i(interfaceC3048aMo12172C, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99528d()), 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, C72522f.f292892a.m228467N0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, (i15 & 14) | 48, 3120, 54776);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(str, i14));
        }
    }

    /* renamed from: g */
    public static final void m178349g(String str, String str2, Float f14, AbstractC63904f abstractC63904f, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-814626212);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(f14) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC63904f) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-814626212, i15, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolBarTitleArea (EGDSTeamToolbar.kt:184)");
            }
            boolean zM178363u = m178363u(abstractC63904f, interfaceC3048aMo12172C, (i15 >> 9) & 14);
            if (str != null && str.length() != 0 && !zM178363u) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48177I6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                m178348f(str, interfaceC3048aMo12172C, i15 & 14);
                if (str2 != null) {
                    interfaceC3048aMo12172C.mo12271u(1126132568);
                    m178347e(str2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (f14 != null) {
                    interfaceC3048aMo12172C.mo12271u(1126220453);
                    C43322a.m136623a(f14.floatValue(), C3519q2.m15206a(companion, "toolbarRating"), null, false, C63905g.m198758g(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 48, 12);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1126447249);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(str, str2, f14, abstractC63904f, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178350h(r93.AbstractC63904f r27, nd3.EnumC54971t r28, androidx.compose.p019ui.Modifier r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, java.lang.String r31, java.lang.String r32, java.lang.Float r33, boolean r34, java.lang.String r35, java.lang.String r36, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r37, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o93.C57201c.m178350h(r93.f, nd3.t, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i */
    public static final void m178351i(float f14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function33, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function34, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-479148623);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function33) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function34) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-479148623, i15, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.ToolbarContent (EGDSTeamToolbar.kt:304)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion2.m12808k();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), bVarM12808k, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(C2043r1.m7574i(companion, C42759h.m134762p(m178361s(interfaceC3048aMo12172C, 0) * C60012a.m187448a(interfaceC3048aMo12172C, 0))), 0.0f, 1, null), f14, 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(companion, 0.0f, 1, null), "toolbarNagivationButton");
            int i16 = ((i15 << 3) & 7168) | 438;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            function32.invoke(c2038p1, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 6) & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7569d(companion, 0.0f, 1, null), 1.0f, false, 2, null);
            int i17 = ((i15 << 6) & 7168) | 384;
            InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            function3.invoke(c2038p1, interfaceC3048aMo12172C, Integer.valueOf(((i17 >> 6) & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(806099061);
            if (function33 != null) {
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7569d(companion, 0.0f, 1, null), "toolbarActionArea");
                InterfaceC3321k0 interfaceC3321k0M7537b4 = C2032n1.m7537b(c2008g.m7422c(), companion2.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a5);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7537b4, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
                if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                    interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                    interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                }
                C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
                function33.invoke(c2038p1, interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            Modifier modifierM15206a3 = C3519q2.m15206a(companion, "toolbarFlexibleContent");
            int i18 = ((i15 >> 3) & 7168) | 390;
            InterfaceC3321k0 interfaceC3321k0M7537b5 = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a6 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i6 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f6 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a3);
            Function0<InterfaceC3377c> function0M14357a6 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a6);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a6 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC3321k0M7537b5, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC53486rMo12239i6, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b6 = companion3.m14358b();
            if (interfaceC3048aM167455a6.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a6.mo12199O(), Integer.valueOf(iM167445a6))) {
                interfaceC3048aM167455a6.mo12187I(Integer.valueOf(iM167445a6));
                interfaceC3048aM167455a6.mo12235g(Integer.valueOf(iM167445a6), function2M14358b6);
            }
            C53451i3.m167457c(interfaceC3048aM167455a6, modifierM12883f6, companion3.m14362f());
            function34.invoke(c2038p1, interfaceC3048aMo12172C, Integer.valueOf(((i18 >> 6) & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(f14, function3, function32, function33, function34, i14));
        }
    }

    /* renamed from: r */
    public static final AbstractC63901c m178360r(AbstractC63904f abstractC63904f, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1507200361);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1507200361, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.buttonOverlayType (EGDSTeamToolbar.kt:353)");
        }
        AbstractC63901c abstractC63901c = m178362t(abstractC63904f, interfaceC3048a, i14 & 14) ? AbstractC63901c.a.f254804f : AbstractC63901c.d.f254807f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC63901c;
    }

    @JvmName
    /* renamed from: s */
    public static final float m178361s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1600478104);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1600478104, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.<get-teamToolbarSizingHeight> (EGDSTeamToolbar.kt:398)");
        }
        float fM48468t4 = C18518c.f60317a.m48468t4(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48468t4;
    }

    /* renamed from: t */
    public static final boolean m178362t(@NotNull AbstractC63904f toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(-406114812);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-406114812, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.isNonOverlayToolBar (EGDSTeamToolbar.kt:391)");
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return true;
    }

    /* renamed from: u */
    public static final boolean m178363u(@NotNull AbstractC63904f toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(-2113487709);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2113487709, i14, -1, "com.expediagroup.egds.components.app_shell.composables.toolbar.isTransparentToolBar (EGDSTeamToolbar.kt:385)");
        }
        boolean z14 = toolbarType instanceof AbstractC63904f.c;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }
}
