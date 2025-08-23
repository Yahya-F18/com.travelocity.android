package i93;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import coil.compose.C8509h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18525j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import db3.C21585p;
import db3.EGDSColorTheme;
import k93.C38979a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p469o9.C57178i;
import p607t1.C71326e;
import p607t1.C71330i;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import zc3.AbstractC87105b;

/* compiled from: EGDSTeamPillMark.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u008f\u0001\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0017\u001a\u00020\u0004*\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b#\u0010$\u001a!\u0010&\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010*\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b*\u0010$\u001a\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010/\u001a\u00020.2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b/\u00100\u001a#\u00103\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u00102\u001a\u0004\u0018\u000101H\u0001¢\u0006\u0004\b3\u00104\u001a#\u00105\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u00102\u001a\u0004\u0018\u000101H\u0001¢\u0006\u0004\b5\u00104\u001a\u0017\u00106\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b6\u00107\u001a\u000f\u00109\u001a\u000208H\u0003¢\u0006\u0004\b9\u0010:\u001a%\u0010=\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010<\u001a\u00020;H\u0001¢\u0006\u0004\b=\u0010>¨\u0006?"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "", "selected", "Landroidx/compose/ui/Modifier;", "modifier", "", "leadingIconSrc", "url", "iconSize", "Lzc3/b;", "type", "enabled", "contentDescription", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "La0/l;", "interactionSource", "Lkotlin/Function0;", "", "onClick", "b", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lzc3/b;ZLjava/lang/String;ZLa0/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "pillStateDescription", "t", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/j;", "m", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "r", "(Lzc3/b;ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "s", "(ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "j", "(Lzc3/b;Z)Z", "iconSrc", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IZLandroidx/compose/runtime/a;I)V", "size", "d", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "e", "(Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll2/h;", "k", "(ZLandroidx/compose/runtime/a;I)F", "Landroidx/compose/ui/graphics/Color;", "l", "(ZZLandroidx/compose/runtime/a;I)J", "Ldb3/c;", "theme", "n", "(ZLdb3/c;Landroidx/compose/runtime/a;II)J", "p", "o", "(ZLandroidx/compose/runtime/a;I)J", "Landroidx/compose/foundation/shape/d;", "q", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "", "disabledOpacity", "u", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "air-app-excellence_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i93.g */
/* loaded from: classes7.dex */
public final class C33933g {

    /* compiled from: EGDSTeamPillMark.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.g$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f128680d;

        /* renamed from: e */
        public final /* synthetic */ boolean f128681e;

        /* renamed from: f */
        public final /* synthetic */ int f128682f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, boolean z14, int i15) {
            super(2);
            this.f128680d = i14;
            this.f128681e = z14;
            this.f128682f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33933g.m100924a(this.f128680d, this.f128681e, interfaceC3048a, C53512x1.m167679a(this.f128682f | 1));
        }
    }

    /* compiled from: EGDSTeamPillMark.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: i93.g$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128683d;

        /* renamed from: e */
        public final /* synthetic */ String f128684e;

        /* renamed from: f */
        public final /* synthetic */ boolean f128685f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC87105b f128686g;

        /* renamed from: h */
        public final /* synthetic */ String f128687h;

        /* renamed from: i */
        public final /* synthetic */ Integer f128688i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, boolean z14, AbstractC87105b abstractC87105b, String str3, Integer num) {
            super(2);
            this.f128683d = str;
            this.f128684e = str2;
            this.f128685f = z14;
            this.f128686g = abstractC87105b;
            this.f128687h = str3;
            this.f128688i = num;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Unit unit;
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2058051613, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamPillMark.<anonymous> (EGDSTeamPillMark.kt:126)");
            }
            Modifier modifierM7349l = C1998d1.m7349l(Modifier.INSTANCE, C18518c.f60317a.m48435p3(interfaceC3048a, C18518c.f60318b), C42759h.m134762p(0));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            String str = this.f128683d;
            String str2 = this.f128684e;
            boolean z14 = this.f128685f;
            AbstractC87105b abstractC87105b = this.f128686g;
            String str3 = this.f128687h;
            Integer num = this.f128688i;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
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
            interfaceC3048a.mo12271u(288738242);
            if (str == null) {
                unit = null;
            } else {
                C33933g.m100927d(str, str3, interfaceC3048a, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(288738212);
            if (unit == null) {
                interfaceC3048a.mo12271u(288741577);
                if (num != null) {
                    C33933g.m100926c(num.intValue(), z14, interfaceC3048a, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            C33933g.m100928e(str2, z14, interfaceC3048a, 0);
            Integer actionIcon = abstractC87105b.getActionIcon();
            interfaceC3048a.mo12271u(288746560);
            if (actionIcon != null) {
                C33933g.m100924a(actionIcon.intValue(), z14, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamPillMark.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.g$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128689d;

        /* renamed from: e */
        public final /* synthetic */ boolean f128690e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f128691f;

        /* renamed from: g */
        public final /* synthetic */ Integer f128692g;

        /* renamed from: h */
        public final /* synthetic */ String f128693h;

        /* renamed from: i */
        public final /* synthetic */ String f128694i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC87105b f128695j;

        /* renamed from: k */
        public final /* synthetic */ boolean f128696k;

        /* renamed from: l */
        public final /* synthetic */ String f128697l;

        /* renamed from: m */
        public final /* synthetic */ boolean f128698m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC0016l f128699n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f128700o;

        /* renamed from: p */
        public final /* synthetic */ int f128701p;

        /* renamed from: q */
        public final /* synthetic */ int f128702q;

        /* renamed from: r */
        public final /* synthetic */ int f128703r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z14, Modifier modifier, Integer num, String str2, String str3, AbstractC87105b abstractC87105b, boolean z15, String str4, boolean z16, InterfaceC0016l interfaceC0016l, Function0<Unit> function0, int i14, int i15, int i16) {
            super(2);
            this.f128689d = str;
            this.f128690e = z14;
            this.f128691f = modifier;
            this.f128692g = num;
            this.f128693h = str2;
            this.f128694i = str3;
            this.f128695j = abstractC87105b;
            this.f128696k = z15;
            this.f128697l = str4;
            this.f128698m = z16;
            this.f128699n = interfaceC0016l;
            this.f128700o = function0;
            this.f128701p = i14;
            this.f128702q = i15;
            this.f128703r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C33933g.m100925b(this.f128689d, this.f128690e, this.f128691f, this.f128692g, this.f128693h, this.f128694i, this.f128695j, this.f128696k, this.f128697l, this.f128698m, this.f128699n, this.f128700o, interfaceC3048a, C53512x1.m167679a(this.f128701p | 1), C53512x1.m167679a(this.f128702q), this.f128703r);
        }
    }

    /* compiled from: EGDSTeamPillMark.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.g$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f128704d;

        /* renamed from: e */
        public final /* synthetic */ boolean f128705e;

        /* renamed from: f */
        public final /* synthetic */ int f128706f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14, boolean z14, int i15) {
            super(2);
            this.f128704d = i14;
            this.f128705e = z14;
            this.f128706f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33933g.m100926c(this.f128704d, this.f128705e, interfaceC3048a, C53512x1.m167679a(this.f128706f | 1));
        }
    }

    /* compiled from: EGDSTeamPillMark.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.g$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128707d;

        /* renamed from: e */
        public final /* synthetic */ String f128708e;

        /* renamed from: f */
        public final /* synthetic */ int f128709f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, String str2, int i14) {
            super(2);
            this.f128707d = str;
            this.f128708e = str2;
            this.f128709f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33933g.m100927d(this.f128707d, this.f128708e, interfaceC3048a, C53512x1.m167679a(this.f128709f | 1));
        }
    }

    /* compiled from: EGDSTeamPillMark.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.g$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128710d;

        /* renamed from: e */
        public final /* synthetic */ boolean f128711e;

        /* renamed from: f */
        public final /* synthetic */ int f128712f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z14, int i14) {
            super(2);
            this.f128710d = str;
            this.f128711e = z14;
            this.f128712f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33933g.m100928e(this.f128710d, this.f128711e, interfaceC3048a, C53512x1.m167679a(this.f128712f | 1));
        }
    }

    /* compiled from: EGDSTeamPillMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i93.g$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128713d;

        /* renamed from: e */
        public final /* synthetic */ String f128714e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2) {
            super(1);
            this.f128713d = str;
            this.f128714e = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, this.f128713d);
            C77035t.m241664t0(clearAndSetSemantics, this.f128714e);
            C77035t.m241666u0(clearAndSetSemantics, "EGDSTeamPillMark");
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        }
    }

    /* compiled from: EGDSTeamPillMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i93.g$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128715d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(1);
            this.f128715d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241664t0(semantics, this.f128715d);
            C77035t.m241666u0(semantics, "EGDSTeamPillMark");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        }
    }

    /* renamed from: a */
    public static final void m100924a(int i14, boolean z14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1183650264);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1183650264, i16, -1, "com.expediagroup.egds.components.air_app_excellence.composables.ActionIcon (EGDSTeamPillMark.kt:248)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(i14, interfaceC3048aMo12172C, i16 & 14);
            long jM100938o = m100938o(z14, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7352o(companion, c18518c.m48387j3(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null), C42759h.m134762p(c18518c.m48403l3(interfaceC3048aMo12172C, i17) * C38979a.m116451a(interfaceC3048aMo12172C, 0))), "pillMarkActionIcon"), jM100938o, interfaceC3048aMo12172C, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(i14, z14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0129  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m100925b(@org.jetbrains.annotations.NotNull java.lang.String r31, boolean r32, androidx.compose.p019ui.Modifier r33, java.lang.Integer r34, java.lang.String r35, java.lang.String r36, zc3.AbstractC87105b r37, boolean r38, java.lang.String r39, boolean r40, p002a0.InterfaceC0016l r41, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45, int r46) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i93.C33933g.m100925b(java.lang.String, boolean, androidx.compose.ui.Modifier, java.lang.Integer, java.lang.String, java.lang.String, zc3.b, boolean, java.lang.String, boolean, a0.l, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m100926c(int i14, boolean z14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(774140764);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(774140764, i16, -1, "com.expediagroup.egds.components.air_app_excellence.composables.LeadingIcon (EGDSTeamPillMark.kt:199)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(i14, interfaceC3048aMo12172C, i16 & 14);
            long jM100938o = m100938o(z14, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48395k3(interfaceC3048aMo12172C, i17), 0.0f, 11, null), C42759h.m134762p(c18518c.m48403l3(interfaceC3048aMo12172C, i17) * C38979a.m116451a(interfaceC3048aMo12172C, 0))), "pillMarkLeadingIcon"), jM100938o, interfaceC3048aMo12172C, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(i14, z14, i15));
        }
    }

    /* renamed from: d */
    public static final void m100927d(String str, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        EnumC59867a enumC59867aValueOf;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-537993681);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-537993681, i15, -1, "com.expediagroup.egds.components.air_app_excellence.composables.LeadingImage (EGDSTeamPillMark.kt:212)");
            }
            if (str2 == null || (enumC59867aValueOf = EnumC59867a.valueOf(str2)) == null) {
                enumC59867aValueOf = EnumC59867a.f237975f;
            }
            AsyncImagePainter asyncImagePainterM34586a = C8509h.m34586a(new C57178i.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(str).m178274w(enumC59867aValueOf.getSize()).m178252a(), null, null, null, 0, interfaceC3048aMo12172C, 8, 30);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18430g0.m45933b(asyncImagePainterM34586a, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48395k3(interfaceC3048aMo12172C, i16), 0.0f, 11, null), C42759h.m134762p(c18518c.m48403l3(interfaceC3048aMo12172C, i16) * C38979a.m116451a(interfaceC3048aMo12172C, 0))), "pillMarkLeadingImage"), null, interfaceC3048aMo12172C, 384, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(str, str2, i14));
        }
    }

    /* renamed from: e */
    public static final void m100928e(String str, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1599159837);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1599159837, i15, -1, "com.expediagroup.egds.components.air_app_excellence.composables.PillMarkLabel (EGDSTeamPillMark.kt:233)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(C2043r1.m7558B(Modifier.INSTANCE, C42759h.m134762p(0), C18518c.f60317a.m48411m3(interfaceC3048aMo12172C, C18518c.f60318b)), "pillMarkLabel"), m100939p(z14, null, interfaceC3048aMo12172C, (i15 >> 3) & 14, 2), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, C72522f.f292892a.m228527v0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, i15 & 14, 3120, 54776);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(str, z14, i14));
        }
    }

    /* renamed from: j */
    public static final boolean m100933j(AbstractC87105b abstractC87105b, boolean z14) {
        if (abstractC87105b instanceof AbstractC87105b.a) {
            return true;
        }
        return z14;
    }

    /* renamed from: k */
    public static final float m100934k(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48443q3;
        interfaceC3048a.mo12271u(-131020813);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-131020813, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillBorderWidth (EGDSTeamPillMark.kt:263)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(674558049);
            fM48443q3 = C18518c.f60317a.m48419n3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(674613663);
            fM48443q3 = C18518c.f60317a.m48443q3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48443q3;
    }

    /* renamed from: l */
    public static final long m100935l(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47540em;
        interfaceC3048a.mo12271u(1283917310);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1283917310, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillMarkBackgroundColor (EGDSTeamPillMark.kt:275)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(-261923348);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondaryContainer()) : null;
            jM47540em = colorM13116j == null ? C18516a.f60310a.m47514dm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-261812740);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondaryContainerVariant()) : null;
            jM47540em = colorM13116j == null ? C18516a.f60310a.m47594gm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-261691158);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceLowElevation()) : null;
            jM47540em = colorM13116j == null ? C18516a.f60310a.m47540em(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47540em;
    }

    /* renamed from: m */
    public static final BorderStroke m100936m(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(171022344);
        if (C3049b.m12463J()) {
            C3049b.m12472S(171022344, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillMarkBorder (EGDSTeamPillMark.kt:165)");
        }
        int i15 = i14 & 14;
        BorderStroke borderStrokeM7183a = C1962k.m7183a(m100934k(z14, interfaceC3048a, i15), m100937n(z14, null, interfaceC3048a, i15, 2));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM7183a;
    }

    /* renamed from: n */
    public static final long m100937n(boolean z14, EGDSColorTheme eGDSColorTheme, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM47674jm;
        interfaceC3048a.mo12271u(-585114757);
        if ((i15 & 2) != 0) {
            eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-585114757, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillMarkBorderColor (EGDSTeamPillMark.kt:296)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1712512381);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47674jm = colorM13116j == null ? C18516a.f60310a.m47567fm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1712587773);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutline()) : null;
            jM47674jm = colorM13116j == null ? C18516a.f60310a.m47674jm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47674jm;
    }

    /* renamed from: o */
    public static final long m100938o(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47701km;
        interfaceC3048a.mo12271u(164694309);
        if (C3049b.m12463J()) {
            C3049b.m12472S(164694309, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillMarkIconColor (EGDSTeamPillMark.kt:319)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(-808087352);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47701km = colorM13116j == null ? C18516a.f60310a.m47621hm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-808009914);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47701km = colorM13116j == null ? C18516a.f60310a.m47701km(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47701km;
    }

    /* renamed from: p */
    public static final long m100939p(boolean z14, EGDSColorTheme eGDSColorTheme, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM47728lm;
        interfaceC3048a.mo12271u(-465919250);
        if ((i15 & 2) != 0) {
            eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-465919250, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillMarkLabelTextColor (EGDSTeamPillMark.kt:308)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(205322116);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47728lm = colorM13116j == null ? C18516a.f60310a.m47647im(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(205395586);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47728lm = colorM13116j == null ? C18516a.f60310a.m47728lm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47728lm;
    }

    /* renamed from: q */
    public static final RoundedCornerShape m100940q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(671858792);
        if (C3049b.m12463J()) {
            C3049b.m12472S(671858792, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillMarkShape (EGDSTeamPillMark.kt:329)");
        }
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48379i3(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: r */
    public static final String m100941r(AbstractC87105b abstractC87105b, boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(2052902340);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2052902340, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillMarkStateDescription (EGDSTeamPillMark.kt:173)");
        }
        if (Intrinsics.m123810e(abstractC87105b, AbstractC87105b.b.f360155b)) {
            interfaceC3048a.mo12271u(-1814025020);
            strM223057b = m100942s(z14, interfaceC3048a, (i14 >> 3) & 14);
            interfaceC3048a.mo12262r();
        } else if (Intrinsics.m123810e(abstractC87105b, AbstractC87105b.c.f360156b)) {
            interfaceC3048a.mo12271u(-1814022908);
            strM223057b = m100942s(z14, interfaceC3048a, (i14 >> 3) & 14);
            interfaceC3048a.mo12262r();
        } else {
            if (!Intrinsics.m123810e(abstractC87105b, AbstractC87105b.a.f360154b)) {
                interfaceC3048a.mo12271u(-1814265469);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-1814020706);
            strM223057b = C71330i.m223057b(C18376R.string.pill_removable_content_description, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: s */
    public static final String m100942s(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(-1186637963);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1186637963, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.pillSelectedDescription (EGDSTeamPillMark.kt:182)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1353416162);
            strM223057b = C71330i.m223057b(C18376R.string.pill_selected_content_description, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1353495584);
            strM223057b = C71330i.m223057b(C18376R.string.pill_unselected_content_description, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: t */
    public static final Modifier m100943t(Modifier modifier, String str, String str2) {
        return str != null ? C77028m.m241495c(modifier, new g(str, str2)) : C77028m.m241498f(modifier, false, new h(str2), 1, null);
    }

    @NotNull
    /* renamed from: u */
    public static final Modifier m100944u(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(2056057408);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2056057408, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.resolveAlpha (EGDSTeamPillMark.kt:379)");
        }
        if (!z14) {
            modifier = C3073a.m12816a(modifier, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }
}
