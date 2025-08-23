package gb3;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import db3.C21585p;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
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
import nd3.AbstractC54951c;
import nd3.AbstractC54968q;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarActionElement;
import nd3.EGDSToolBarActionIconElement;
import nd3.EnumC54971t;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71327f;
import p658v0.C76975c;
import qd3.AbstractC62273b;

/* compiled from: EGDSToolbarV2.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u001aù\u0001\u0010!\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u001b2\u0019\b\u0002\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\u001e2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a¾\u0001\u0010#\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u001b2\u0019\b\u0002\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0004\b#\u0010$\u001aá\u0001\u0010&\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010%\u001a\u00020\u00162\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u001b2\u0019\b\u0002\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a,\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a½\u0001\u0010-\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010,\u001a\u00020\u000f2\u0019\b\u0002\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\u001e2\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b¢\u0006\u0002\b\u001eH\u0003¢\u0006\u0004\b-\u0010.\u001a9\u00100\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010/\u001a\u00020\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u001bH\u0003¢\u0006\u0004\b0\u00101\u001a3\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u001bH\u0003¢\u0006\u0004\b3\u00104\u001aW\u0010;\u001a\u00020\u00052\u0006\u00106\u001a\u0002052\u0006\u0010/\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u00108\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\n2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b;\u0010<\"\u0014\u0010?\u001a\u00020\u00148CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A²\u0006\f\u0010@\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lnd3/y;", "type", "Lnd3/t;", "navigationIcon", "Lkotlin/Function0;", "", "onNavigationItemClick", "Landroidx/compose/ui/Modifier;", "modifier", "columnModifier", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", "rating", "", "navigationItemEnabled", "navigationIconContentDescription", "navigationOnClickLabel", "viewHeadingTransitionEnabled", "Ll2/h;", "contentAboveViewHeadingHeight", "Lqd3/b;", "paddingAboveViewHeading", "", "Lnd3/a;", "actions", "Lkotlin/Function1;", "onActionItemClick", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "flexibleContent", "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnd3/y;Lnd3/t;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;ZLjava/lang/String;Ljava/lang/String;ZFLqd3/b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "b", "(Lnd3/y;Lnd3/t;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "toolbarPadding", "d", "(Lnd3/y;Lnd3/t;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;FLqd3/b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/ScrollState;", "scrollState", "m", "(Landroidx/compose/foundation/ScrollState;Lqd3/b;FLandroidx/compose/runtime/a;II)Z", "showTitleAreaAnimation", "g", "(Lnd3/y;Lnd3/t;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;ZLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "toolbarType", PhoneLaunchActivity.TAG, "(Ljava/util/List;Lnd3/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "action", "e", "(Lnd3/a;Lnd3/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lnd3/c;", "iconContent", "isEnabled", "iconContentDescription", "onClickLabel", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/c;Lnd3/y;ZLandroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "l", "(Landroidx/compose/runtime/a;I)F", "iconContainerSizingHeight", "isIntersecting", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gb3.h */
/* loaded from: classes7.dex */
public final class C29279h {

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54951c f109001d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC54976y f109002e;

        /* renamed from: f */
        public final /* synthetic */ boolean f109003f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f109004g;

        /* renamed from: h */
        public final /* synthetic */ String f109005h;

        /* renamed from: i */
        public final /* synthetic */ String f109006i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f109007j;

        /* renamed from: k */
        public final /* synthetic */ int f109008k;

        /* renamed from: l */
        public final /* synthetic */ int f109009l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC54951c abstractC54951c, AbstractC54976y abstractC54976y, boolean z14, Modifier modifier, String str, String str2, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f109001d = abstractC54951c;
            this.f109002e = abstractC54976y;
            this.f109003f = z14;
            this.f109004g = modifier;
            this.f109005h = str;
            this.f109006i = str2;
            this.f109007j = function0;
            this.f109008k = i14;
            this.f109009l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29279h.m87160a(this.f109001d, this.f109002e, this.f109003f, this.f109004g, this.f109005h, this.f109006i, this.f109007j, interfaceC3048a, C53512x1.m167679a(this.f109008k | 1), this.f109009l);
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54976y f109010d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f109011e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f109012f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f109013g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f109014h;

        /* renamed from: i */
        public final /* synthetic */ String f109015i;

        /* renamed from: j */
        public final /* synthetic */ String f109016j;

        /* renamed from: k */
        public final /* synthetic */ boolean f109017k;

        /* renamed from: l */
        public final /* synthetic */ String f109018l;

        /* renamed from: m */
        public final /* synthetic */ String f109019m;

        /* renamed from: n */
        public final /* synthetic */ float f109020n;

        /* renamed from: o */
        public final /* synthetic */ AbstractC62273b f109021o;

        /* renamed from: p */
        public final /* synthetic */ List<EGDSToolBarActionElement> f109022p;

        /* renamed from: q */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109023q;

        /* renamed from: r */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f109024r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f109025s;

        /* renamed from: t */
        public final /* synthetic */ int f109026t;

        /* renamed from: u */
        public final /* synthetic */ int f109027u;

        /* renamed from: v */
        public final /* synthetic */ int f109028v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC54976y abstractC54976y, EnumC54971t enumC54971t, Function0<Unit> function0, Modifier modifier, Modifier modifier2, String str, String str2, boolean z14, String str3, String str4, float f14, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function1<? super EGDSToolBarActionElement, Unit> function1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f109010d = abstractC54976y;
            this.f109011e = enumC54971t;
            this.f109012f = function0;
            this.f109013g = modifier;
            this.f109014h = modifier2;
            this.f109015i = str;
            this.f109016j = str2;
            this.f109017k = z14;
            this.f109018l = str3;
            this.f109019m = str4;
            this.f109020n = f14;
            this.f109021o = abstractC62273b;
            this.f109022p = list;
            this.f109023q = function1;
            this.f109024r = function3;
            this.f109025s = function2;
            this.f109026t = i14;
            this.f109027u = i15;
            this.f109028v = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29279h.m87163d(this.f109010d, this.f109011e, this.f109012f, this.f109013g, this.f109014h, this.f109015i, this.f109016j, this.f109017k, this.f109018l, this.f109019m, this.f109020n, this.f109021o, this.f109022p, this.f109023q, this.f109024r, this.f109025s, interfaceC3048a, C53512x1.m167679a(this.f109026t | 1), C53512x1.m167679a(this.f109027u), this.f109028v);
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$c */
    public static final class c extends Lambda implements Function1<EGDSToolBarActionElement, Unit> {

        /* renamed from: d */
        public static final c f109029d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m87174a(@NotNull EGDSToolBarActionElement it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionElement eGDSToolBarActionElement) {
            m87174a(eGDSToolBarActionElement);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54976y f109030d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f109031e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f109032f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f109033g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f109034h;

        /* renamed from: i */
        public final /* synthetic */ String f109035i;

        /* renamed from: j */
        public final /* synthetic */ String f109036j;

        /* renamed from: k */
        public final /* synthetic */ Float f109037k;

        /* renamed from: l */
        public final /* synthetic */ boolean f109038l;

        /* renamed from: m */
        public final /* synthetic */ String f109039m;

        /* renamed from: n */
        public final /* synthetic */ String f109040n;

        /* renamed from: o */
        public final /* synthetic */ boolean f109041o;

        /* renamed from: p */
        public final /* synthetic */ float f109042p;

        /* renamed from: q */
        public final /* synthetic */ AbstractC62273b f109043q;

        /* renamed from: r */
        public final /* synthetic */ List<EGDSToolBarActionElement> f109044r;

        /* renamed from: s */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109045s;

        /* renamed from: t */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f109046t;

        /* renamed from: u */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f109047u;

        /* renamed from: v */
        public final /* synthetic */ int f109048v;

        /* renamed from: w */
        public final /* synthetic */ int f109049w;

        /* renamed from: x */
        public final /* synthetic */ int f109050x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC54976y abstractC54976y, EnumC54971t enumC54971t, Function0<Unit> function0, Modifier modifier, Modifier modifier2, String str, String str2, Float f14, boolean z14, String str3, String str4, boolean z15, float f15, AbstractC62273b abstractC62273b, List<EGDSToolBarActionElement> list, Function1<? super EGDSToolBarActionElement, Unit> function1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f109030d = abstractC54976y;
            this.f109031e = enumC54971t;
            this.f109032f = function0;
            this.f109033g = modifier;
            this.f109034h = modifier2;
            this.f109035i = str;
            this.f109036j = str2;
            this.f109037k = f14;
            this.f109038l = z14;
            this.f109039m = str3;
            this.f109040n = str4;
            this.f109041o = z15;
            this.f109042p = f15;
            this.f109043q = abstractC62273b;
            this.f109044r = list;
            this.f109045s = function1;
            this.f109046t = function3;
            this.f109047u = function2;
            this.f109048v = i14;
            this.f109049w = i15;
            this.f109050x = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29279h.m87162c(this.f109030d, this.f109031e, this.f109032f, this.f109033g, this.f109034h, this.f109035i, this.f109036j, this.f109037k, this.f109038l, this.f109039m, this.f109040n, this.f109041o, this.f109042p, this.f109043q, this.f109044r, this.f109045s, this.f109046t, this.f109047u, interfaceC3048a, C53512x1.m167679a(this.f109048v | 1), C53512x1.m167679a(this.f109049w), this.f109050x);
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$e */
    public static final class e extends Lambda implements Function1<EGDSToolBarActionElement, Unit> {

        /* renamed from: d */
        public static final e f109051d = new e();

        public e() {
            super(1);
        }

        /* renamed from: a */
        public final void m87175a(@NotNull EGDSToolBarActionElement it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionElement eGDSToolBarActionElement) {
            m87175a(eGDSToolBarActionElement);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.h$f */
    public static final class f extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionElement> f109052d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC54976y f109053e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109054f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(List<EGDSToolBarActionElement> list, AbstractC54976y abstractC54976y, Function1<? super EGDSToolBarActionElement, Unit> function1) {
            super(3);
            this.f109052d = list;
            this.f109053e = abstractC54976y;
            this.f109054f = function1;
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
                C3049b.m12472S(-752056842, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.EGDSToolbar.<anonymous> (EGDSToolbarV2.kt:184)");
            }
            C29279h.m87165f(this.f109052d, this.f109053e, this.f109054f, interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54976y f109055d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f109056e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f109057f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f109058g;

        /* renamed from: h */
        public final /* synthetic */ String f109059h;

        /* renamed from: i */
        public final /* synthetic */ String f109060i;

        /* renamed from: j */
        public final /* synthetic */ Float f109061j;

        /* renamed from: k */
        public final /* synthetic */ boolean f109062k;

        /* renamed from: l */
        public final /* synthetic */ String f109063l;

        /* renamed from: m */
        public final /* synthetic */ String f109064m;

        /* renamed from: n */
        public final /* synthetic */ List<EGDSToolBarActionElement> f109065n;

        /* renamed from: o */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109066o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f109067p;

        /* renamed from: q */
        public final /* synthetic */ int f109068q;

        /* renamed from: r */
        public final /* synthetic */ int f109069r;

        /* renamed from: s */
        public final /* synthetic */ int f109070s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(AbstractC54976y abstractC54976y, EnumC54971t enumC54971t, Function0<Unit> function0, Modifier modifier, String str, String str2, Float f14, boolean z14, String str3, String str4, List<EGDSToolBarActionElement> list, Function1<? super EGDSToolBarActionElement, Unit> function1, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15, int i16) {
            super(2);
            this.f109055d = abstractC54976y;
            this.f109056e = enumC54971t;
            this.f109057f = function0;
            this.f109058g = modifier;
            this.f109059h = str;
            this.f109060i = str2;
            this.f109061j = f14;
            this.f109062k = z14;
            this.f109063l = str3;
            this.f109064m = str4;
            this.f109065n = list;
            this.f109066o = function1;
            this.f109067p = function3;
            this.f109068q = i14;
            this.f109069r = i15;
            this.f109070s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29279h.m87161b(this.f109055d, this.f109056e, this.f109057f, this.f109058g, this.f109059h, this.f109060i, this.f109061j, this.f109062k, this.f109063l, this.f109064m, this.f109065n, this.f109066o, this.f109067p, interfaceC3048a, C53512x1.m167679a(this.f109068q | 1), C53512x1.m167679a(this.f109069r), this.f109070s);
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$h */
    public static final class h extends Lambda implements Function1<EGDSToolBarActionElement, Unit> {

        /* renamed from: d */
        public static final h f109071d = new h();

        public h() {
            super(1);
        }

        /* renamed from: a */
        public final void m87176a(@NotNull EGDSToolBarActionElement it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGDSToolBarActionElement eGDSToolBarActionElement) {
            m87176a(eGDSToolBarActionElement);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.h$i */
    public static final class i extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionElement> f109072d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC54976y f109073e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109074f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(List<EGDSToolBarActionElement> list, AbstractC54976y abstractC54976y, Function1<? super EGDSToolBarActionElement, Unit> function1) {
            super(3);
            this.f109072d = list;
            this.f109073e = abstractC54976y;
            this.f109074f = function1;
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
                C3049b.m12472S(-242505739, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.EGDSToolbar.<anonymous> (EGDSToolbarV2.kt:251)");
            }
            C29279h.m87165f(this.f109072d, this.f109073e, this.f109074f, interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$j */
    public static final class j extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109075d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionElement f109076e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super EGDSToolBarActionElement, Unit> function1, EGDSToolBarActionElement eGDSToolBarActionElement) {
            super(0);
            this.f109075d = function1;
            this.f109076e = eGDSToolBarActionElement;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f109075d.invoke(this.f109076e);
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109077d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionElement f109078e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super EGDSToolBarActionElement, Unit> function1, EGDSToolBarActionElement eGDSToolBarActionElement) {
            super(0);
            this.f109077d = function1;
            this.f109078e = eGDSToolBarActionElement;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f109077d.invoke(this.f109078e);
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$l */
    public static final class l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109079d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionElement f109080e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Function1<? super EGDSToolBarActionElement, Unit> function1, EGDSToolBarActionElement eGDSToolBarActionElement) {
            super(0);
            this.f109079d = function1;
            this.f109080e = eGDSToolBarActionElement;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f109079d.invoke(this.f109080e);
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionElement f109081d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC54976y f109082e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109083f;

        /* renamed from: g */
        public final /* synthetic */ int f109084g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(EGDSToolBarActionElement eGDSToolBarActionElement, AbstractC54976y abstractC54976y, Function1<? super EGDSToolBarActionElement, Unit> function1, int i14) {
            super(2);
            this.f109081d = eGDSToolBarActionElement;
            this.f109082e = abstractC54976y;
            this.f109083f = function1;
            this.f109084g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29279h.m87164e(this.f109081d, this.f109082e, this.f109083f, interfaceC3048a, C53512x1.m167679a(this.f109084g | 1));
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSToolBarActionElement> f109085d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC54976y f109086e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSToolBarActionElement, Unit> f109087f;

        /* renamed from: g */
        public final /* synthetic */ int f109088g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(List<EGDSToolBarActionElement> list, AbstractC54976y abstractC54976y, Function1<? super EGDSToolBarActionElement, Unit> function1, int i14) {
            super(2);
            this.f109085d = list;
            this.f109086e = abstractC54976y;
            this.f109087f = function1;
            this.f109088g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29279h.m87165f(this.f109085d, this.f109086e, this.f109087f, interfaceC3048a, C53512x1.m167679a(this.f109088g | 1));
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.h$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54976y f109089d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f109090e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f109091f;

        /* renamed from: g */
        public final /* synthetic */ String f109092g;

        /* renamed from: h */
        public final /* synthetic */ boolean f109093h;

        /* renamed from: i */
        public final /* synthetic */ String f109094i;

        /* renamed from: j */
        public final /* synthetic */ Float f109095j;

        /* renamed from: k */
        public final /* synthetic */ EnumC54971t f109096k;

        /* renamed from: l */
        public final /* synthetic */ boolean f109097l;

        /* renamed from: m */
        public final /* synthetic */ String f109098m;

        /* renamed from: n */
        public final /* synthetic */ String f109099n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f109100o;

        /* compiled from: EGDSToolbarV2.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: gb3.h$o$a */
        public static final class a extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f109101d;

            /* renamed from: e */
            public final /* synthetic */ boolean f109102e;

            /* renamed from: f */
            public final /* synthetic */ String f109103f;

            /* renamed from: g */
            public final /* synthetic */ Float f109104g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC54976y f109105h;

            /* compiled from: EGDSToolbarV2.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/animation/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/g;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: gb3.h$o$a$a, reason: collision with other inner class name */
            public static final class C89724a extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ String f109106d;

                /* renamed from: e */
                public final /* synthetic */ String f109107e;

                /* renamed from: f */
                public final /* synthetic */ Float f109108f;

                /* renamed from: g */
                public final /* synthetic */ AbstractC54976y f109109g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89724a(String str, String str2, Float f14, AbstractC54976y abstractC54976y) {
                    super(3);
                    this.f109106d = str;
                    this.f109107e = str2;
                    this.f109108f = f14;
                    this.f109109g = abstractC54976y;
                }

                /* renamed from: a */
                public final void m87177a(@NotNull InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(94759940, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSToolbarV2.kt:325)");
                    }
                    String str = this.f109106d;
                    if (str != null) {
                        C29278g.m87152c(str, this.f109107e, this.f109108f, this.f109109g, interfaceC3048a, 0);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                    m87177a(interfaceC1813g, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z14, String str2, Float f14, AbstractC54976y abstractC54976y) {
                super(3);
                this.f109101d = str;
                this.f109102e = z14;
                this.f109103f = str2;
                this.f109104g = f14;
                this.f109105h = abstractC54976y;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2035o1 ToolbarContent, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(ToolbarContent, "$this$ToolbarContent");
                if ((i14 & 14) == 0) {
                    i14 |= interfaceC3048a.mo12268t(ToolbarContent) ? 4 : 2;
                }
                if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1810227412, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous>.<anonymous> (EGDSToolbarV2.kt:321)");
                }
                String str = this.f109101d;
                C1811f.m6365e(ToolbarContent, !(str == null || str.length() == 0), null, this.f109102e ? C1836s.m6522o(null, 0.0f, 3, null) : AbstractC1840u.INSTANCE.m6606a(), null, null, C76975c.m241308e(94759940, true, new C89724a(this.f109101d, this.f109103f, this.f109104g, this.f109105h), interfaceC3048a, 54), interfaceC3048a, (i14 & 14) | 1572864, 26);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: EGDSToolbarV2.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: gb3.h$o$b */
        public static final class b extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EnumC54971t f109110d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC54976y f109111e;

            /* renamed from: f */
            public final /* synthetic */ boolean f109112f;

            /* renamed from: g */
            public final /* synthetic */ String f109113g;

            /* renamed from: h */
            public final /* synthetic */ String f109114h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f109115i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EnumC54971t enumC54971t, AbstractC54976y abstractC54976y, boolean z14, String str, String str2, Function0<Unit> function0) {
                super(3);
                this.f109110d = enumC54971t;
                this.f109111e = abstractC54976y;
                this.f109112f = z14;
                this.f109113g = str;
                this.f109114h = str2;
                this.f109115i = function0;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v6, types: [androidx.compose.ui.Modifier] */
            public final void invoke(@NotNull InterfaceC2035o1 ToolbarContent, InterfaceC3048a interfaceC3048a, int i14) {
                Modifier.Companion companionM6656b;
                Intrinsics.checkNotNullParameter(ToolbarContent, "$this$ToolbarContent");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1238998069, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous>.<anonymous> (EGDSToolbarV2.kt:336)");
                }
                interfaceC3048a.mo12271u(790653175);
                boolean z14 = false;
                if (this.f109110d == EnumC54971t.f217475e && C57260b.m178533f(interfaceC3048a, 0)) {
                    z14 = true;
                }
                interfaceC3048a.mo12262r();
                AbstractC54951c.Icon icon = new AbstractC54951c.Icon(z14 ? C18376R.drawable.icon__arrow_forward : this.f109110d.getCom.expediagroup.ui.platform.mojo.protocol.model.IconElement.JSON_PROPERTY_ICON java.lang.String());
                interfaceC3048a.mo12271u(790666202);
                Modifier.Companion companion = Modifier.INSTANCE;
                C3143y c3143y = (C3143y) interfaceC3048a.mo12231e(C21585p.m63433n());
                interfaceC3048a.mo12271u(790668706);
                if (c3143y == null) {
                    companionM6656b = null;
                } else {
                    interfaceC3048a.mo12271u(716281822);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = C0015k.m16a();
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    companionM6656b = FocusableKt.m6656b(C3144z.m13102a(companion, c3143y), true, (InterfaceC0016l) objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier.Companion companion2 = companionM6656b == null ? companion : companionM6656b;
                interfaceC3048a.mo12262r();
                C29279h.m87160a(icon, this.f109111e, this.f109112f, companion2, this.f109113g, this.f109114h, this.f109115i, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(AbstractC54976y abstractC54976y, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, String str, boolean z14, String str2, Float f14, EnumC54971t enumC54971t, boolean z15, String str3, String str4, Function0<Unit> function0) {
            super(2);
            this.f109089d = abstractC54976y;
            this.f109090e = function3;
            this.f109091f = function32;
            this.f109092g = str;
            this.f109093h = z14;
            this.f109094i = str2;
            this.f109095j = f14;
            this.f109096k = enumC54971t;
            this.f109097l = z15;
            this.f109098m = str3;
            this.f109099n = str4;
            this.f109100o = function0;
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
                C3049b.m12472S(1675961568, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolbarContainer.<anonymous>.<anonymous> (EGDSToolbarV2.kt:318)");
            }
            C29278g.m87153d(C71327f.m223050a(this.f109089d.getMarginType().getCom.expediagroup.ui.platform.mojo.protocol.model.SpacingElement.JSON_PROPERTY_MARGIN java.lang.String(), interfaceC3048a, 0), C76975c.m241308e(-1810227412, true, new a(this.f109092g, this.f109093h, this.f109094i, this.f109095j, this.f109089d), interfaceC3048a, 54), C76975c.m241308e(-1238998069, true, new b(this.f109096k, this.f109089d, this.f109097l, this.f109098m, this.f109099n, this.f109100o), interfaceC3048a, 54), this.f109090e, this.f109091f, interfaceC3048a, 432);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54976y f109116d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54971t f109117e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f109118f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f109119g;

        /* renamed from: h */
        public final /* synthetic */ String f109120h;

        /* renamed from: i */
        public final /* synthetic */ String f109121i;

        /* renamed from: j */
        public final /* synthetic */ Float f109122j;

        /* renamed from: k */
        public final /* synthetic */ boolean f109123k;

        /* renamed from: l */
        public final /* synthetic */ String f109124l;

        /* renamed from: m */
        public final /* synthetic */ String f109125m;

        /* renamed from: n */
        public final /* synthetic */ boolean f109126n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f109127o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f109128p;

        /* renamed from: q */
        public final /* synthetic */ int f109129q;

        /* renamed from: r */
        public final /* synthetic */ int f109130r;

        /* renamed from: s */
        public final /* synthetic */ int f109131s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(AbstractC54976y abstractC54976y, EnumC54971t enumC54971t, Modifier modifier, Function0<Unit> function0, String str, String str2, Float f14, boolean z14, String str3, String str4, boolean z15, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f109116d = abstractC54976y;
            this.f109117e = enumC54971t;
            this.f109118f = modifier;
            this.f109119g = function0;
            this.f109120h = str;
            this.f109121i = str2;
            this.f109122j = f14;
            this.f109123k = z14;
            this.f109124l = str3;
            this.f109125m = str4;
            this.f109126n = z15;
            this.f109127o = function3;
            this.f109128p = function32;
            this.f109129q = i14;
            this.f109130r = i15;
            this.f109131s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29279h.m87166g(this.f109116d, this.f109117e, this.f109118f, this.f109119g, this.f109120h, this.f109121i, this.f109122j, this.f109123k, this.f109124l, this.f109125m, this.f109126n, this.f109127o, this.f109128p, interfaceC3048a, C53512x1.m167679a(this.f109129q | 1), C53512x1.m167679a(this.f109130r), this.f109131s);
        }
    }

    /* compiled from: EGDSToolbarV2.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.h$q */
    public static final class q extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ ScrollState f109132d;

        /* renamed from: e */
        public final /* synthetic */ float f109133e;

        /* renamed from: f */
        public final /* synthetic */ float f109134f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(ScrollState scrollState, float f14, float f15) {
            super(0);
            this.f109132d = scrollState;
            this.f109133e = f14;
            this.f109134f = f15;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(((float) this.f109132d.m6678j()) >= this.f109133e - this.f109134f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87160a(nd3.AbstractC54951c r20, nd3.AbstractC54976y r21, boolean r22, androidx.compose.p019ui.Modifier r23, java.lang.String r24, java.lang.String r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29279h.m87160a(nd3.c, nd3.y, boolean, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0131  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87161b(@org.jetbrains.annotations.NotNull nd3.AbstractC54976y r34, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r35, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r36, androidx.compose.p019ui.Modifier r37, java.lang.String r38, java.lang.String r39, java.lang.Float r40, boolean r41, java.lang.String r42, java.lang.String r43, java.util.List<nd3.EGDSToolBarActionElement> r44, kotlin.jvm.functions.Function1<? super nd3.EGDSToolBarActionElement, kotlin.Unit> r45, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, int r48, int r49, int r50) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29279h.m87161b(nd3.y, nd3.t, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.Float, boolean, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0143  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87162c(@org.jetbrains.annotations.NotNull nd3.AbstractC54976y r50, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r51, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r52, androidx.compose.p019ui.Modifier r53, androidx.compose.p019ui.Modifier r54, java.lang.String r55, java.lang.String r56, java.lang.Float r57, boolean r58, java.lang.String r59, java.lang.String r60, boolean r61, float r62, qd3.AbstractC62273b r63, java.util.List<nd3.EGDSToolBarActionElement> r64, kotlin.jvm.functions.Function1<? super nd3.EGDSToolBarActionElement, kotlin.Unit> r65, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r66, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r67, androidx.compose.runtime.InterfaceC3048a r68, int r69, int r70, int r71) {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29279h.m87162c(nd3.y, nd3.t, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.Float, boolean, java.lang.String, java.lang.String, boolean, float, qd3.b, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0148  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87163d(@org.jetbrains.annotations.NotNull nd3.AbstractC54976y r43, @org.jetbrains.annotations.NotNull nd3.EnumC54971t r44, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.p019ui.Modifier r46, androidx.compose.p019ui.Modifier r47, java.lang.String r48, java.lang.String r49, boolean r50, java.lang.String r51, java.lang.String r52, float r53, qd3.AbstractC62273b r54, java.util.List<nd3.EGDSToolBarActionElement> r55, kotlin.jvm.functions.Function1<? super nd3.EGDSToolBarActionElement, kotlin.Unit> r56, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r57, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r58, androidx.compose.runtime.InterfaceC3048a r59, int r60, int r61, int r62) {
        /*
            Method dump skipped, instructions count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29279h.m87163d(nd3.y, nd3.t, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, float, qd3.b, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final void m87164e(EGDSToolBarActionElement eGDSToolBarActionElement, AbstractC54976y abstractC54976y, Function1<? super EGDSToolBarActionElement, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC54976y abstractC54976y2 = abstractC54976y;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1508962779);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSToolBarActionElement) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC54976y2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1508962779, i15, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarActions (EGDSToolbarV2.kt:387)");
            }
            AbstractC54968q abstractC54968qM87154e = C29278g.m87154e(abstractC54976y2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "toolbarActionItems");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (eGDSToolBarActionElement.getIconContent() instanceof AbstractC54951c.a) {
                interfaceC3048aMo12172C.mo12271u(1051948070);
                ((AbstractC54951c.a) eGDSToolBarActionElement.getIconContent()).m171027a().invoke(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                String title = eGDSToolBarActionElement.getTitle();
                if (title == null || title.length() == 0) {
                    interfaceC3048aMo12172C.mo12271u(1052072442);
                    AbstractC54951c iconContent = eGDSToolBarActionElement.getIconContent();
                    if (iconContent == null) {
                        abstractC54976y2 = abstractC54976y;
                    } else {
                        boolean enabled = eGDSToolBarActionElement.getEnabled();
                        String contentDescription = eGDSToolBarActionElement.getContentDescription();
                        String onClickLabel = eGDSToolBarActionElement.getOnClickLabel();
                        interfaceC3048aMo12172C.mo12271u(1533621142);
                        boolean z14 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new j(function1, eGDSToolBarActionElement);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m87160a(iconContent, abstractC54976y, enabled, null, contentDescription, onClickLabel, (Function0) objMo12199O, interfaceC3048aMo12172C, i15 & 112, 8);
                        abstractC54976y2 = abstractC54976y;
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else if (eGDSToolBarActionElement.getIconContent() != null) {
                    interfaceC3048aMo12172C.mo12271u(1052605611);
                    boolean enabled2 = eGDSToolBarActionElement.getEnabled();
                    EGDSToolBarActionIconElement eGDSToolBarActionIconElement = new EGDSToolBarActionIconElement(eGDSToolBarActionElement.getIconContent(), eGDSToolBarActionElement.getContentDescription(), null, 4, null);
                    String title2 = eGDSToolBarActionElement.getTitle();
                    interfaceC3048aMo12172C.mo12271u(-658770569);
                    boolean z15 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new k(function1, eGDSToolBarActionElement);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C29276e.m87136e(abstractC54968qM87154e, enabled2, null, eGDSToolBarActionIconElement, title2, abstractC54976y2, (Function0) objMo12199O2, eGDSToolBarActionElement.getOnClickLabel(), interfaceC3048aMo12172C, (i15 << 12) & 458752, 4);
                    interfaceC3048aMo12172C.mo12262r();
                    abstractC54976y2 = abstractC54976y;
                } else {
                    interfaceC3048aMo12172C.mo12271u(1053097178);
                    boolean enabled3 = eGDSToolBarActionElement.getEnabled();
                    String title3 = eGDSToolBarActionElement.getTitle();
                    interfaceC3048aMo12172C.mo12271u(-658758153);
                    boolean z16 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new l(function1, eGDSToolBarActionElement);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    abstractC54976y2 = abstractC54976y;
                    C29276e.m87136e(abstractC54968qM87154e, enabled3, null, null, title3, abstractC54976y2, (Function0) objMo12199O3, eGDSToolBarActionElement.getOnClickLabel(), interfaceC3048aMo12172C, (i15 << 12) & 458752, 12);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(eGDSToolBarActionElement, abstractC54976y2, function1, i14));
        }
    }

    /* renamed from: f */
    public static final void m87165f(List<EGDSToolBarActionElement> list, AbstractC54976y abstractC54976y, Function1<? super EGDSToolBarActionElement, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(275091962);
        if (C3049b.m12463J()) {
            C3049b.m12472S(275091962, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarActionsArea (EGDSToolbarV2.kt:368)");
        }
        C2008g.e eVarM7422c = C2008g.f10113a.m7422c();
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), "toolbarActionItemsContentArea");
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
        interfaceC3048aMo12172C.mo12271u(-1538854543);
        for (Object obj : list) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            m87164e((EGDSToolBarActionElement) obj, abstractC54976y, function1, interfaceC3048aMo12172C, i14 & 1008);
            i15 = i16;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(list, abstractC54976y, function1, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87166g(nd3.AbstractC54976y r31, nd3.EnumC54971t r32, androidx.compose.p019ui.Modifier r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, java.lang.String r35, java.lang.String r36, java.lang.Float r37, boolean r38, java.lang.String r39, java.lang.String r40, boolean r41, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, int r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29279h.m87166g(nd3.y, nd3.t, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.Float, boolean, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    @JvmName
    /* renamed from: l */
    public static final float m87171l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(70252482);
        if (C3049b.m12463J()) {
            C3049b.m12472S(70252482, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.<get-iconContainerSizingHeight> (EGDSToolbarV2.kt:504)");
        }
        float fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48444q4;
    }

    /* renamed from: m */
    public static final boolean m87172m(@NotNull ScrollState scrollState, AbstractC62273b abstractC62273b, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        interfaceC3048a.mo12271u(1654424986);
        if ((i15 & 2) != 0) {
            abstractC62273b = AbstractC62273b.b.f247952b;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1654424986, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.isToolbarIntersectingWithViewHeading (EGDSToolbarV2.kt:282)");
        }
        float fM134762p = C42759h.m134762p(abstractC62273b.mo194024a(interfaceC3048a, (i14 >> 3) & 14) + f14);
        C18518c c18518c = C18518c.f60317a;
        int i16 = C18518c.f60318b;
        float fM134762p2 = C42759h.m134762p(fM134762p + c18518c.m48468t4(interfaceC3048a, i16));
        interfaceC3048a.mo12271u(-784193194);
        float fMo6765w1 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(c18518c.m48468t4(interfaceC3048a, i16));
        interfaceC3048a.mo12262r();
        float fMo6765w12 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(fM134762p2);
        interfaceC3048a.mo12271u(-784187817);
        boolean z14 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12277w(f14)) || (i14 & 384) == 256;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53493s2.m167617d(new q(scrollState, fMo6765w12, fMo6765w1));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        boolean zM87173n = m87173n((InterfaceC53426d3) objMo12199O);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM87173n;
    }

    /* renamed from: n */
    public static final boolean m87173n(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
