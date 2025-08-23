package al2;

import al.PriceAffirmMessagingQuery;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.text.C2574m;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.affirm.android.Affirm;
import com.affirm.android.C8555R;
import com.affirm.android.model.PromoPageType;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import db3.C21573d;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import du3.C23268a;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Map;
import kotlin.AbstractC7402n;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.InterfaceC42755d;
import p520px.LodgingInstallmentPlan;
import p607t1.C71323b;
import p607t1.C71326e;
import p658v0.C76975c;
import p724x1.C81400d;
import p724x1.C81442y;
import p724x1.Placeholder;
import p724x1.SpanStyle;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: PriceAffirmMessaging.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a=\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\t\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\"\u001a\u00020\u001d*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a3\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020)0(2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0000H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010-\u001a\u0004\u0018\u00010,*\u00020\u001eH\u0002¢\u0006\u0004\b-\u0010.\u001a\u0015\u00100\u001a\u0004\u0018\u00010/*\u00020\u001eH\u0002¢\u0006\u0004\b0\u00101\u001a\u0015\u00104\u001a\u0004\u0018\u000103*\u000202H\u0002¢\u0006\u0004\b4\u00105¨\u00066"}, m122960d2 = {"", "inDebugMode", "Ln0/d3;", "Luz2/d;", "Lal/a$b;", "state", "", "r", "(ZLn0/d3;Landroidx/compose/runtime/a;I)V", "affirmData", "Lal2/t;", "affirmViewModel", "Lal2/e;", "size", "p", "(Lal/a$b;ZLal2/t;Lal2/e;Landroidx/compose/runtime/a;II)V", "Lpx/a;", "lodgingInstallmentPlan", "Landroidx/compose/ui/Modifier;", "modifier", "l", "(Lpx/a;Landroidx/compose/ui/Modifier;ZLal2/t;Lal2/e;Landroidx/compose/runtime/a;II)V", "Lcom/affirm/android/Affirm$PromoRequestData;", "requestData", "Lal2/f;", "q", "(Lcom/affirm/android/Affirm$PromoRequestData;Lal2/f;Lal2/e;Landroidx/compose/runtime/a;I)V", "z", "(Lal2/e;Landroidx/compose/runtime/a;I)V", "Lx1/d;", "", "triggerText", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "B", "(Lx1/d;Ljava/lang/String;J)Lx1/d;", "Ll2/v;", "logoWidth", "logoHeight", "isDarkMode", "", "Landroidx/compose/foundation/text/m;", "C", "(JJZ)Ljava/util/Map;", "Ljava/math/BigDecimal;", "D", "(Ljava/lang/String;)Ljava/math/BigDecimal;", "Lcom/affirm/android/model/PromoPageType;", "E", "(Ljava/lang/String;)Lcom/affirm/android/model/PromoPageType;", "Landroid/content/Context;", "Landroid/app/Activity;", "F", "(Landroid/content/Context;)Landroid/app/Activity;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: al2.r */
/* loaded from: classes2.dex */
public final class C1339r {

    /* compiled from: PriceAffirmMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: al2.r$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ EnumEntries<PromoPageType> f6706a = EnumEntriesKt.m123683a(PromoPageType.values());
    }

    /* compiled from: PriceAffirmMessaging.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceaffirm.PriceAffirmMessagingKt$LodgingInstallmentPlan$3$1", m123675f = "PriceAffirmMessaging.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: al2.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6707d;

        /* renamed from: e */
        public final /* synthetic */ C1341t f6708e;

        /* renamed from: f */
        public final /* synthetic */ Affirm.PromoRequestData f6709f;

        /* renamed from: g */
        public final /* synthetic */ String f6710g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1341t c1341t, Affirm.PromoRequestData promoRequestData, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f6708e = c1341t;
            this.f6709f = promoRequestData;
            this.f6710g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f6708e, this.f6709f, this.f6710g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f6707d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C1341t c1341t = this.f6708e;
            Affirm.PromoRequestData promoRequestData = this.f6709f;
            Intrinsics.m123812g(promoRequestData);
            c1341t.m4297r3(promoRequestData, this.f6710g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceAffirmMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: al2.r$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6711a;

        static {
            int[] iArr = new int[EnumC1326e.values().length];
            try {
                iArr[EnumC1326e.f6651d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1326e.f6652e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6711a = iArr;
        }
    }

    /* compiled from: PriceAffirmMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: al2.r$d */
    public static final class d implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f6712d;

        /* renamed from: e */
        public final /* synthetic */ long f6713e;

        public d(int i14, long j14) {
            this.f6712d = i14;
            this.f6713e = j14;
        }

        /* renamed from: a */
        public final void m4293a(String it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1761590899, i14, -1, "com.eg.shareduicomponents.priceaffirm.affirmMessagingLogo.<anonymous> (PriceAffirmMessaging.kt:269)");
            }
            C2801r1.m11139a(C71326e.m223049c(this.f6712d, interfaceC3048a, 0), "", C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48239Q4(interfaceC3048a, C18518c.f60318b)), "affirm messaging icon"), this.f6713e, interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m4293a(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m4261A(EnumC1326e enumC1326e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4292z(enumC1326e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final C81400d m4262B(C81400d c81400d, String str, long j14) {
        C81400d.a aVar = new C81400d.a(0, 1, null);
        aVar.m257448g(" ");
        int iM257456o = aVar.m257456o(new SpanStyle(j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
        try {
            aVar.m257448g(str);
            Unit unit = Unit.f159932a;
            aVar.m257453l(iM257456o);
            return c81400d.m257439q(aVar.m257458q());
        } catch (Throwable th4) {
            aVar.m257453l(iM257456o);
            throw th4;
        }
    }

    /* renamed from: C */
    public static final Map<String, C2574m> m4263C(long j14, long j15, boolean z14) {
        return C41076s.m123584f(new Pair("affirmLogo", new C2574m(new Placeholder(j14, j15, C81442y.INSTANCE.m257860a(), null), C76975c.m241306c(-1761590899, true, new d(z14 ? C8555R.drawable.affirm_black_logo_transparent_bg : C8555R.drawable.affirm_blue_black_logo_transparent_bg, z14 ? Color.INSTANCE.m13139i() : Color.INSTANCE.m13138h())))));
    }

    /* renamed from: D */
    public static final BigDecimal m4264D(String str) {
        try {
            return new BigDecimal(StringsKt.m130290N0(str, str.length() - 2, str.length() - 2, TypeaheadConstants.DOT_VALUE).toString());
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: E */
    public static final PromoPageType m4265E(String str) {
        PromoPageType next;
        Iterator<PromoPageType> it = a.f6706a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(next.getType(), str)) {
                break;
            }
        }
        return next;
    }

    /* renamed from: F */
    public static final Activity m4266F(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return m4266F(baseContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0127  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m4278l(@org.jetbrains.annotations.NotNull final p520px.LodgingInstallmentPlan r15, androidx.compose.p019ui.Modifier r16, boolean r17, al2.C1341t r18, @org.jetbrains.annotations.NotNull final al2.EnumC1326e r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: al2.C1339r.m4278l(px.a, androidx.compose.ui.Modifier, boolean, al2.t, al2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m4279m(LodgingInstallmentPlan lodgingInstallmentPlan, Modifier modifier, boolean z14, C1341t c1341t, EnumC1326e enumC1326e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4278l(lodgingInstallmentPlan, modifier, z14, c1341t, enumC1326e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m4280n(LodgingInstallmentPlan lodgingInstallmentPlan, Modifier modifier, boolean z14, C1341t c1341t, EnumC1326e enumC1326e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4278l(lodgingInstallmentPlan, modifier, z14, c1341t, enumC1326e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m4281o(LodgingInstallmentPlan lodgingInstallmentPlan, Modifier modifier, boolean z14, C1341t c1341t, EnumC1326e enumC1326e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4278l(lodgingInstallmentPlan, modifier, z14, c1341t, enumC1326e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0168  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m4282p(@org.jetbrains.annotations.NotNull final al.PriceAffirmMessagingQuery.Data r19, boolean r20, al2.C1341t r21, al2.EnumC1326e r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: al2.C1339r.m4282p(al.a$b, boolean, al2.t, al2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Type inference failed for: r8v7, types: [T, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r9v18, types: [T, kotlin.jvm.functions.Function0] */
    /* renamed from: q */
    public static final void m4283q(final Affirm.PromoRequestData promoRequestData, @NotNull final PriceAffirmMessagingData affirmData, @NotNull final EnumC1326e size, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jMo6754B;
        long jMo6754B2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(affirmData, "affirmData");
        Intrinsics.checkNotNullParameter(size, "size");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1234348357);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(promoRequestData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(affirmData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(size) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1234348357, i15, -1, "com.eg.shareduicomponents.priceaffirm.PriceAffirmMessaging (PriceAffirmMessaging.kt:172)");
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            interfaceC3048aMo12172C.mo12271u(-1049385891);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: al2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C1339r.m4287u();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            objectRef.f160328d = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12271u(-1049384951);
            if (promoRequestData != null) {
                final Activity activityM4266F = m4266F((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
                interfaceC3048aMo12172C.mo12271u(1905775141);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(activityM4266F) | interfaceC3048aMo12172C.mo12203Q(promoRequestData);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: al2.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C1339r.m4288v(activityM4266F, promoRequestData, affirmData);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                objectRef.f160328d = (Function0) objMo12199O2;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC52073a abstractC52073aM4257b = size.m4257b();
            String linkText = affirmData.getLinkText();
            interfaceC3048aMo12172C.mo12271u(-1049373461);
            if (linkText != null) {
                C81400d primaryText = affirmData.getPrimaryText();
                interfaceC3048aMo12172C.mo12271u(-1049372289);
                c81400d = primaryText != null ? m4262B(primaryText, linkText, C71323b.m223039a(C18515R.color.link__active__text_color, interfaceC3048aMo12172C, 0)) : null;
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            if (c81400d == null) {
                c81400d = affirmData.getPrimaryText();
            }
            interfaceC3048aMo12172C.mo12271u(-1049364754);
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            int[] iArr = c.f6711a;
            int i16 = iArr[size.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1905795583);
                jMo6754B = interfaceC42755d.mo6754B(C18518c.f60317a.m48460s4(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048aMo12172C.mo12271u(1905792730);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1905798079);
                jMo6754B = interfaceC42755d.mo6754B(C18518c.f60317a.m48412m4(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1049356212);
            InterfaceC42755d interfaceC42755d2 = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            int i17 = iArr[size.ordinal()];
            if (i17 == 1) {
                interfaceC3048aMo12172C.mo12271u(1905804095);
                jMo6754B2 = interfaceC42755d2.mo6754B(C18518c.f60317a.m48239Q4(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i17 != 2) {
                    interfaceC3048aMo12172C.mo12271u(1905801272);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1905806559);
                jMo6754B2 = interfaceC42755d2.mo6754B(C18518c.f60317a.m48215N4(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            Map<String, C2574m> mapM4263C = m4263C(jMo6754B, jMo6754B2, C2654u.m10476a(interfaceC3048aMo12172C, 0));
            if (c81400d == null) {
                c81400d = new C81400d("", null, null, 6, null);
            }
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            long jM223039a = C71323b.m223039a(abstractC52073aM4257b.getTheme().getColor(), interfaceC3048aMo12172C, 0);
            int i18 = AbstractC52073a.f208120e;
            long jMo163777b = abstractC52073aM4257b.mo163777b(interfaceC3048aMo12172C, i18);
            long jMo163778c = abstractC52073aM4257b.mo163778c(interfaceC3048aMo12172C, i18);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C81400d c81400d = c81400d;
            C2711a4.m10604c(c81400d, C2258n.m8471d(C3519q2.m15206a(Modifier.INSTANCE, "affirm messaging text"), false, null, null, new Function0() { // from class: al2.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1339r.m4290x(objectRef);
                }
            }, 7, null), jM223039a, jMo163777b, null, abstractC52073aM4257b.getTextWeight().getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), abstractC7402nM63398a, 0L, abstractC52073aM4257b.getTextDecoration(), C33519j.m99518h(abstractC52073aM4257b.getAlignment()), jMo163778c, 0, false, 0, 0, mapM4263C, null, null, interfaceC3048a2, 0, 0, 227472);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: al2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1339r.m4291y(promoRequestData, affirmData, size, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final void m4284r(boolean z14, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<PriceAffirmMessagingQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-928221025);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-928221025, i15, -1, "com.eg.shareduicomponents.priceaffirm.PriceAffirmMessaging (PriceAffirmMessaging.kt:65)");
            }
            EnumC1326e enumC1326e = EnumC1326e.f6651d;
            AbstractC76863d<PriceAffirmMessagingQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1049491362);
                z15 = z14;
                m4282p((PriceAffirmMessagingQuery.Data) ((AbstractC76863d.Success) value).mo240752a(), z15, null, enumC1326e, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 3072, 4);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                z15 = z14;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(1825667720);
                    m4292z(enumC1326e, interfaceC3048aMo12172C, 6);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(-1049493241);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1825760038);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: al2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1339r.m4285s(z15, state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m4285s(boolean z14, InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4284r(z14, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m4286t(PriceAffirmMessagingQuery.Data data, boolean z14, C1341t c1341t, EnumC1326e enumC1326e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4282p(data, z14, c1341t, enumC1326e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m4287u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m4288v(Activity activity, Affirm.PromoRequestData promoRequestData, PriceAffirmMessagingData priceAffirmMessagingData) {
        if (activity != null) {
            Affirm.onPromotionClick(activity, promoRequestData, priceAffirmMessagingData.getShowPrequal());
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m4289w(PriceAffirmMessagingQuery.Data data, boolean z14, C1341t c1341t, EnumC1326e enumC1326e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m4282p(data, z14, c1341t, enumC1326e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m4290x(Ref.ObjectRef objectRef) {
        ((Function0) objectRef.f160328d).invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m4291y(Affirm.PromoRequestData promoRequestData, PriceAffirmMessagingData priceAffirmMessagingData, EnumC1326e enumC1326e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4283q(promoRequestData, priceAffirmMessagingData, enumC1326e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m4292z(@NotNull final EnumC1326e size, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(size, "size");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(68667021);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(size) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(68667021, i15, -1, "com.eg.shareduicomponents.priceaffirm.PriceAffirmMessagingLoading (PriceAffirmMessaging.kt:227)");
            }
            C18449p0.m46232b(false, new AbstractC21644g.b.Primary(new AbstractC21641d.FromText(size.m4257b())), null, 0, false, null, null, null, C1322a.f6637a.m4248a(), interfaceC3048aMo12172C, (AbstractC21644g.b.Primary.f74855d << 3) | 100663302, 252);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: al2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1339r.m4261A(size, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
