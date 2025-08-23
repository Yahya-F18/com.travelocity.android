package je3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76954t1;
import kotlin.C76969y1;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamProgressBarRadial.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\u001ae\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a=\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a%\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0012\u0010\"\u001a\u00020!H\u0001ø\u0001\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0012\u0010$\u001a\u00020!H\u0001ø\u0001\u0001¢\u0006\u0004\b$\u0010#\u001a\u001a\u0010%\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0002H\u0001ø\u0001\u0001¢\u0006\u0004\b%\u0010&\u001a\u001a\u0010'\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0002H\u0001ø\u0001\u0001¢\u0006\u0004\b'\u0010&\u001a\u0016\u0010(\u001a\u00020\u000f*\u00020\u0016H\u0007ø\u0001\u0001¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010*\u001a\u00020\u0016*\u00020\u000fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b*\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006,²\u0006\u000e\u0010+\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "theme", "", "percent", "secondaryPercent", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lkotlin/Function0;", "", "link", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "e", "(ILjava/lang/Integer;Ljava/lang/String;FFLandroidx/compose/runtime/a;I)V", "Lje3/b;", "type", "", "strokePx", "widthPx", "b", "(Lje3/b;FFILjava/lang/String;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/a;I)V", "h", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "g", "(Ljava/lang/String;FLandroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "s", "(Landroidx/compose/runtime/a;I)J", "r", "p", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)J", "q", "t", "(FLandroidx/compose/runtime/a;I)F", "u", "sweepAngle", "components-loyalty-experience_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: je3.a */
/* loaded from: classes8.dex */
public final class C36568a {

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: je3.a$a */
    public static final class a extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f140247d;

        /* renamed from: e */
        public final /* synthetic */ String f140248e;

        /* renamed from: f */
        public final /* synthetic */ int f140249f;

        /* renamed from: g */
        public final /* synthetic */ int f140250g;

        /* renamed from: h */
        public final /* synthetic */ Integer f140251h;

        /* renamed from: i */
        public final /* synthetic */ String f140252i;

        /* renamed from: j */
        public final /* synthetic */ String f140253j;

        /* renamed from: k */
        public final /* synthetic */ String f140254k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f140255l;

        /* compiled from: EGDSTeamProgressBarRadial.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: je3.a$a$a, reason: collision with other inner class name */
        public static final class C89836a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f140256d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89836a(String str) {
                super(1);
                this.f140256d = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241632d0(semantics, this.f140256d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, String str, int i14, int i15, Integer num, String str2, String str3, String str4, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(3);
            this.f140247d = modifier;
            this.f140248e = str;
            this.f140249f = i14;
            this.f140250g = i15;
            this.f140251h = num;
            this.f140252i = str2;
            this.f140253j = str3;
            this.f140254k = str4;
            this.f140255l = function2;
        }

        /* renamed from: a */
        public final void m109236a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-688206331, i15, -1, "com.expediagroup.egds.components.loyalty_experience.composables.EGDSTeamProgressBarRadial.<anonymous> (EGDSTeamProgressBarRadial.kt:61)");
            }
            float fMo7530f = BoxWithConstraints.mo7530f();
            float fM134762p = C42759h.m134762p(0.7f * fMo7530f);
            Modifier modifier = this.f140247d;
            String str = this.f140248e;
            interfaceC3048a.mo12197N(1157296644);
            boolean zMo12268t = interfaceC3048a.mo12268t(str);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89836a(str);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            Modifier modifierM7589x = C2043r1.m7589x(C77028m.m241497e(modifier, true, (Function1) objMo12199O), fMo7530f, fM134762p);
            InterfaceC3070c interfaceC3070cM12799b = InterfaceC3070c.INSTANCE.m12799b();
            int i16 = this.f140250g;
            Integer num = this.f140251h;
            String str2 = this.f140252i;
            int i17 = this.f140249f;
            String str3 = this.f140253j;
            String str4 = this.f140254k;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f140255l;
            interfaceC3048a.mo12197N(733328855);
            InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12799b, false, interfaceC3048a, 6);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7589x);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2024l c2024l = C2024l.f10204a;
            int i18 = i17 >> 3;
            C36568a.m109219e(i16, num, str2, C42759h.m134762p(fMo7530f - C42759h.m134762p(40)), fM134762p, interfaceC3048a, ((i17 >> 12) & WebSocketProtocol.PAYLOAD_SHORT) | (i18 & 896));
            C36568a.m109220f(str3, str4, function2, fMo7530f, interfaceC3048a, (i18 & WebSocketProtocol.PAYLOAD_SHORT) | ((i17 >> 15) & 896));
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m109236a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: je3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f140257d;

        /* renamed from: e */
        public final /* synthetic */ String f140258e;

        /* renamed from: f */
        public final /* synthetic */ String f140259f;

        /* renamed from: g */
        public final /* synthetic */ String f140260g;

        /* renamed from: h */
        public final /* synthetic */ int f140261h;

        /* renamed from: i */
        public final /* synthetic */ Integer f140262i;

        /* renamed from: j */
        public final /* synthetic */ String f140263j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f140264k;

        /* renamed from: l */
        public final /* synthetic */ int f140265l;

        /* renamed from: m */
        public final /* synthetic */ int f140266m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, String str2, String str3, int i14, Integer num, String str4, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i15, int i16) {
            super(2);
            this.f140257d = modifier;
            this.f140258e = str;
            this.f140259f = str2;
            this.f140260g = str3;
            this.f140261h = i14;
            this.f140262i = num;
            this.f140263j = str4;
            this.f140264k = function2;
            this.f140265l = i15;
            this.f140266m = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36568a.m109215a(this.f140257d, this.f140258e, this.f140259f, this.f140260g, this.f140261h, this.f140262i, this.f140263j, this.f140264k, interfaceC3048a, C53512x1.m167679a(this.f140265l | 1), this.f140266m);
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.loyalty_experience.composables.EGDSTeamProgressBarRadialKt$ProgressBar$1$1", m123675f = "EGDSTeamProgressBarRadial.kt", m123676l = {121}, m123677m = "invokeSuspend")
    /* renamed from: je3.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f140267d;

        /* renamed from: e */
        public final /* synthetic */ int f140268e;

        /* renamed from: f */
        public final /* synthetic */ boolean f140269f;

        /* renamed from: g */
        public final /* synthetic */ int f140270g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53429e1 f140271h;

        /* compiled from: EGDSTeamProgressBarRadial.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "value", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: je3.a$c$a */
        public static final class a extends Lambda implements Function2<Float, Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53429e1 f140272d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53429e1 interfaceC53429e1) {
                super(2);
                this.f140272d = interfaceC53429e1;
            }

            /* renamed from: a */
            public final void m109237a(float f14, float f15) {
                C36568a.m109218d(this.f140272d, f14);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f14, Float f15) {
                m109237a(f14.floatValue(), f15.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, boolean z14, int i15, InterfaceC53429e1 interfaceC53429e1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f140268e = i14;
            this.f140269f = z14;
            this.f140270g = i15;
            this.f140271h = interfaceC53429e1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f140268e, this.f140269f, this.f140270g, this.f140271h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f140267d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                int i15 = this.f140268e;
                float f14 = i15 == 0 ? 0.1f : i15 * 2.2f;
                if (this.f140269f) {
                    C36568a.m109218d(this.f140271h, f14);
                } else {
                    float fM109217c = C36568a.m109217c(this.f140271h);
                    C76969y1 c76969y1M240973m = C76914j.m240973m(400, this.f140270g, C76927m0.m241043e());
                    a aVar = new a(this.f140271h);
                    this.f140267d = 1;
                    if (C76954t1.m241108e(fM109217c, f14, 0.0f, c76969y1M240973m, aVar, this, 4, null) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: je3.a$d */
    public static final class d extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f140273d;

        /* renamed from: e */
        public final /* synthetic */ float f140274e;

        /* renamed from: f */
        public final /* synthetic */ long f140275f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53429e1 f140276g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f14, float f15, long j14, InterfaceC53429e1 interfaceC53429e1) {
            super(1);
            this.f140273d = f14;
            this.f140274e = f15;
            this.f140275f = j14;
            this.f140276g = interfaceC53429e1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f Canvas) {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            float f14 = this.f140273d;
            float f15 = 2;
            long jM61909a = C21062h.m61909a(f14 / f15, f14 / f15);
            float fM109217c = C36568a.m109217c(this.f140276g);
            float f16 = this.f140274e;
            float f17 = this.f140273d;
            InterfaceC26244f.m77889n0(Canvas, this.f140275f, 160.0f, fM109217c, false, jM61909a, C21068n.m61976a(f16 - f17, f16 - f17), 0.0f, new Stroke(Canvas.mo6765w1(C42759h.m134762p(16)), 0.0f, C3180h2.INSTANCE.m13360b(), 0, null, 26, null), null, 0, 832, null);
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: je3.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC36569b f140277d;

        /* renamed from: e */
        public final /* synthetic */ float f140278e;

        /* renamed from: f */
        public final /* synthetic */ float f140279f;

        /* renamed from: g */
        public final /* synthetic */ int f140280g;

        /* renamed from: h */
        public final /* synthetic */ String f140281h;

        /* renamed from: i */
        public final /* synthetic */ int f140282i;

        /* renamed from: j */
        public final /* synthetic */ int f140283j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EnumC36569b enumC36569b, float f14, float f15, int i14, String str, int i15, int i16) {
            super(2);
            this.f140277d = enumC36569b;
            this.f140278e = f14;
            this.f140279f = f15;
            this.f140280g = i14;
            this.f140281h = str;
            this.f140282i = i15;
            this.f140283j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36568a.m109216b(this.f140277d, this.f140278e, this.f140279f, this.f140280g, this.f140281h, interfaceC3048a, C53512x1.m167679a(this.f140282i | 1), this.f140283j);
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: je3.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f140284d;

        /* renamed from: e */
        public final /* synthetic */ Integer f140285e;

        /* renamed from: f */
        public final /* synthetic */ String f140286f;

        /* renamed from: g */
        public final /* synthetic */ float f140287g;

        /* renamed from: h */
        public final /* synthetic */ float f140288h;

        /* renamed from: i */
        public final /* synthetic */ int f140289i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i14, Integer num, String str, float f14, float f15, int i15) {
            super(2);
            this.f140284d = i14;
            this.f140285e = num;
            this.f140286f = str;
            this.f140287g = f14;
            this.f140288h = f15;
            this.f140289i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36568a.m109219e(this.f140284d, this.f140285e, this.f140286f, this.f140287g, this.f140288h, interfaceC3048a, C53512x1.m167679a(this.f140289i | 1));
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: je3.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f140290d;

        /* renamed from: e */
        public final /* synthetic */ String f140291e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f140292f;

        /* renamed from: g */
        public final /* synthetic */ float f140293g;

        /* renamed from: h */
        public final /* synthetic */ int f140294h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(String str, String str2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, float f14, int i14) {
            super(2);
            this.f140290d = str;
            this.f140291e = str2;
            this.f140292f = function2;
            this.f140293g = f14;
            this.f140294h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36568a.m109220f(this.f140290d, this.f140291e, this.f140292f, this.f140293g, interfaceC3048a, C53512x1.m167679a(this.f140294h | 1));
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: je3.a$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final h f140295d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "");
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: je3.a$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f140296d;

        /* renamed from: e */
        public final /* synthetic */ float f140297e;

        /* renamed from: f */
        public final /* synthetic */ int f140298f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, float f14, int i14) {
            super(2);
            this.f140296d = str;
            this.f140297e = f14;
            this.f140298f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36568a.m109221g(this.f140296d, this.f140297e, interfaceC3048a, C53512x1.m167679a(this.f140298f | 1));
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: je3.a$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final j f140299d = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "");
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: je3.a$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f140300d;

        /* renamed from: e */
        public final /* synthetic */ int f140301e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, int i14) {
            super(2);
            this.f140300d = str;
            this.f140301e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36568a.m109222h(this.f140300d, interfaceC3048a, C53512x1.m167679a(this.f140301e | 1));
        }
    }

    /* compiled from: EGDSTeamProgressBarRadial.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: je3.a$l */
    public /* synthetic */ class l {

        /* renamed from: a */
        public static final /* synthetic */ int[] f140302a;

        static {
            int[] iArr = new int[EnumC36569b.values().length];
            try {
                iArr[EnumC36569b.f140303d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC36569b.f140304e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC36569b.f140305f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f140302a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0192 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109215a(androidx.compose.p019ui.Modifier r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, int r23, java.lang.Integer r24, @org.jetbrains.annotations.NotNull java.lang.String r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: je3.C36568a.m109215a(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Integer, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0218 A[LOOP:1: B:102:0x0216->B:103:0x0218, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0255 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109216b(je3.EnumC36569b r21, float r22, float r23, int r24, java.lang.String r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: je3.C36568a.m109216b(je3.b, float, float, int, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final float m109217c(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: d */
    public static final void m109218d(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: e */
    public static final void m109219e(int i14, Integer num, String str, float f14, float f15, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(96562163);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(num) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i15 & 57344) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i16) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(96562163, i16, -1, "com.expediagroup.egds.components.loyalty_experience.composables.ProgressBars (EGDSTeamProgressBarRadial.kt:84)");
            }
            float fMo6765w1 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(16));
            float fMo6765w12 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(f14);
            Modifier modifierM7589x = C2043r1.m7589x(Modifier.INSTANCE, f14, f15);
            interfaceC3048aMo12172C.mo12197N(733328855);
            InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(InterfaceC3070c.INSTANCE.m12812o(), false, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7589x);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2024l c2024l = C2024l.f10204a;
            m109216b(EnumC36569b.f140305f, fMo6765w1, fMo6765w12, 0, null, interfaceC3048aMo12172C, 6, 24);
            interfaceC3048aMo12172C.mo12197N(-1043593610);
            if (num != null) {
                int i17 = i16 << 6;
                m109216b(EnumC36569b.f140304e, fMo6765w1, fMo6765w12, num.intValue(), str, interfaceC3048aMo12172C, (i17 & 7168) | 6 | (i17 & 57344), 0);
            }
            interfaceC3048aMo12172C.mo12221Z();
            m109216b(EnumC36569b.f140303d, fMo6765w1, fMo6765w12, i14, str, interfaceC3048aMo12172C, ((i16 << 9) & 7168) | 6 | ((i16 << 6) & 57344), 0);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new f(i14, num, str, f14, f15, i15));
    }

    /* renamed from: f */
    public static final void m109220f(String str, String str2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1034085227);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1034085227, i15, -1, "com.expediagroup.egds.components.loyalty_experience.composables.ProgressText (EGDSTeamProgressBarRadial.kt:155)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, interfaceC42755d.mo6766x(interfaceC42755d.mo6765w1(f14) / 6), 7, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            interfaceC3048aMo12172C.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            m109222h(str, interfaceC3048aMo12172C, i15 & 14);
            int i16 = (i15 >> 3) & 14;
            int i17 = i15 >> 6;
            m109221g(str2, f14, interfaceC3048aMo12172C, i16 | (i17 & 112));
            interfaceC3048aMo12172C.mo12197N(-1304035698);
            if (function2 != null) {
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i17 & 14));
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new g(str, str2, function2, f14, i14));
    }

    /* renamed from: g */
    public static final void m109221g(String str, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1682828300);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1682828300, i15, -1, "com.expediagroup.egds.components.loyalty_experience.composables.ProgressTextSubtitle (EGDSTeamProgressBarRadial.kt:189)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241498f(C3519q2.m15206a(C2043r1.m7557A(Modifier.INSTANCE, m109234t(m109235u(f14, interfaceC3048aMo12172C, (i15 >> 3) & 14) / 2, interfaceC3048aMo12172C, 0)), "ProgressBarRadialSubtitle"), false, h.f140295d, 1, null), m109232r(interfaceC3048aMo12172C, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C72522f.f292892a.m228458J(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, i15 & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new i(str, f14, i14));
    }

    /* renamed from: h */
    public static final void m109222h(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1297158718);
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
                C3049b.m12472S(-1297158718, i15, -1, "com.expediagroup.egds.components.loyalty_experience.composables.ProgressTextTitle (EGDSTeamProgressBarRadial.kt:171)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241498f(C3519q2.m15206a(Modifier.INSTANCE, "ProgressBarRadialTitle"), false, j.f140299d, 1, null), m109233s(interfaceC3048aMo12172C, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C72522f.f292892a.m228474R(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, i15 & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new k(str, i14));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m109230p(@org.jetbrains.annotations.NotNull java.lang.String r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            java.lang.String r0 = "theme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = -943170104(0xffffffffc7c85dc8, float:-102587.56)
            r4.mo12197N(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "com.expediagroup.egds.components.loyalty_experience.composables.progressBarRadialForegroundColor (EGDSTeamProgressBarRadial.kt:214)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L17:
            int r5 = r3.hashCode()
            switch(r5) {
                case -1526518431: goto Lc8;
                case -437326358: goto Lad;
                case -219122322: goto L92;
                case 104264043: goto L77;
                case 747805177: goto L5a;
                case 1235992332: goto L3d;
                case 1312628413: goto L20;
                default: goto L1e;
            }
        L1e:
            goto Ld0
        L20:
            java.lang.String r5 = "standard"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L2a
            goto Ld0
        L2a:
            r3 = -642986491(0xffffffffd9acce05, float:-6.0800271E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m47073N0(r4, r5)
            r4.mo12221Z()
            goto Lf3
        L3d:
            java.lang.String r5 = "global-lowtier"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L47
            goto Ld0
        L47:
            r3 = -642986778(0xffffffffd9accce6, float:-6.079873E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m47875rc(r4, r5)
            r4.mo12221Z()
            goto Lf3
        L5a:
            java.lang.String r5 = "positive"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L64
            goto Ld0
        L64:
            r3 = -642986416(0xffffffffd9acce50, float:-6.0800674E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m47781nm(r4, r5)
            r4.mo12221Z()
            goto Lf3
        L77:
            java.lang.String r5 = "muted"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L80
            goto Ld0
        L80:
            r3 = -642986347(0xffffffffd9acce95, float:-6.0801044E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m47755mm(r4, r5)
            r4.mo12221Z()
            goto Lf3
        L92:
            java.lang.String r5 = "global-hightier"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L9b
            goto Ld0
        L9b:
            r3 = -642986636(0xffffffffd9accd74, float:-6.0799493E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m47609ha(r4, r5)
            r4.mo12221Z()
            goto Lf3
        Lad:
            java.lang.String r5 = "global-extrahightier"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto Lb6
            goto Ld0
        Lb6:
            r3 = -642986560(0xffffffffd9accdc0, float:-6.0799901E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m47340X7(r4, r5)
            r4.mo12221Z()
            goto Lf3
        Lc8:
            java.lang.String r5 = "global-middletier"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto Le2
        Ld0:
            r3 = -642986284(0xffffffffd9acced4, float:-6.0801382E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m46984Jf(r4, r5)
            r4.mo12221Z()
            goto Lf3
        Le2:
            r3 = -642986706(0xffffffffd9accd2e, float:-6.0799117E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m46775Be(r4, r5)
            r4.mo12221Z()
        Lf3:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lfc
            androidx.compose.runtime.C3049b.m12471R()
        Lfc:
            r4.mo12221Z()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: je3.C36568a.m109230p(java.lang.String, androidx.compose.runtime.a, int):long");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m109231q(@org.jetbrains.annotations.NotNull java.lang.String r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            java.lang.String r0 = "theme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = -184455125(0xfffffffff501702b, float:-1.6408236E32)
            r4.mo12197N(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "com.expediagroup.egds.components.loyalty_experience.composables.progressBarRadialSecondaryColor (EGDSTeamProgressBarRadial.kt:227)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L17:
            int r5 = r3.hashCode()
            switch(r5) {
                case -1526518431: goto L70;
                case -437326358: goto L55;
                case -219122322: goto L3a;
                case 1235992332: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L78
        L1f:
            java.lang.String r5 = "global-lowtier"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L28
            goto L78
        L28:
            r3 = 1494309266(0x59115992, float:2.5570222E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m48006wd(r4, r5)
            r4.mo12221Z()
            goto L9b
        L3a:
            java.lang.String r5 = "global-hightier"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L43
            goto L78
        L43:
            r3 = 1494309396(0x59115a14, float:2.5570571E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m47744mb(r4, r5)
            r4.mo12221Z()
            goto L9b
        L55:
            java.lang.String r5 = "global-extrahightier"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L5e
            goto L78
        L5e:
            r3 = 1494309466(0x59115a5a, float:2.55707589E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m47474c9(r4, r5)
            r4.mo12221Z()
            goto L9b
        L70:
            java.lang.String r5 = "global-middletier"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L8a
        L78:
            r3 = 1494309523(0x59115a93, float:2.55709119E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m46984Jf(r4, r5)
            r4.mo12221Z()
            goto L9b
        L8a:
            r3 = 1494309332(0x591159d4, float:2.55703992E15)
            r4.mo12197N(r3)
            com.expediagroup.egds.tokens.a r3 = com.expediagroup.egds.tokens.C18516a.f60310a
            int r5 = com.expediagroup.egds.tokens.C18516a.f60311b
            long r0 = r3.m46932Hf(r4, r5)
            r4.mo12221Z()
        L9b:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto La4
            androidx.compose.runtime.C3049b.m12471R()
        La4:
            r4.mo12221Z()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: je3.C36568a.m109231q(java.lang.String, androidx.compose.runtime.a, int):long");
    }

    /* renamed from: r */
    public static final long m109232r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1565923244);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1565923244, i14, -1, "com.expediagroup.egds.components.loyalty_experience.composables.progressBarRadialSubtitleColor (EGDSTeamProgressBarRadial.kt:210)");
        }
        long jM47807om = C18516a.f60310a.m47807om(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM47807om;
    }

    /* renamed from: s */
    public static final long m109233s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(2122809182);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2122809182, i14, -1, "com.expediagroup.egds.components.loyalty_experience.composables.progressBarRadialTitleColor (EGDSTeamProgressBarRadial.kt:207)");
        }
        long jM47859qm = C18516a.f60310a.m47859qm(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM47859qm;
    }

    /* renamed from: t */
    public static final float m109234t(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(54166130);
        if (C3049b.m12463J()) {
            C3049b.m12472S(54166130, i14, -1, "com.expediagroup.egds.components.loyalty_experience.composables.toDp (EGDSTeamProgressBarRadial.kt:236)");
        }
        float fMo6766x = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x(f14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fMo6766x;
    }

    /* renamed from: u */
    public static final float m109235u(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-401379070);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-401379070, i14, -1, "com.expediagroup.egds.components.loyalty_experience.composables.toPx (EGDSTeamProgressBarRadial.kt:239)");
        }
        float fMo6765w1 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(f14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fMo6765w1;
    }
}
