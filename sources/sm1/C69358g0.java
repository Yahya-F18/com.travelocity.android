package sm1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import be.CouponRedemptionQuery;
import bk0.ViewMetadata;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.xx1;
import um1.C76076d;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_CouponModule.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001añ\u0001\u0010 \u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lmd0/u40;", "context", "", "sessionId", "Lma/w0;", "checkoutURL", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "sessionToken", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "toggleLoadingSpinnerState", "Lum1/d;", "couponViewModel", "onShowToast", "onSignInLinkClick", "isUserLoggedIn", "isNewInModuleErrorEnabled", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Lum1/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;III)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sm1.g0 */
/* loaded from: classes18.dex */
public final class C69358g0 {

    /* compiled from: QueryComponents_CouponModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.presentation.ui.QueryComponents_CouponModuleKt$CouponModule$1$1", m123675f = "QueryComponents_CouponModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sm1.g0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277960d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<CouponRedemptionQuery.Data> f277961e;

        /* renamed from: f */
        public final /* synthetic */ CouponRedemptionQuery f277962f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f277963g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f277964h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f277965i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<CouponRedemptionQuery.Data> interfaceC0087n, CouponRedemptionQuery couponRedemptionQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f277961e = interfaceC0087n;
            this.f277962f = couponRedemptionQuery;
            this.f277963g = enumC81214a;
            this.f277964h = enumC76865f;
            this.f277965i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f277961e, this.f277962f, this.f277963g, this.f277964h, this.f277965i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f277960d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f277961e.mo242w(this.f277962f, this.f277963g, this.f277964h, false, this.f277965i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_CouponModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sm1.g0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends CouponRedemptionQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<CouponRedemptionQuery.Data> f277966d;

        /* renamed from: e */
        public final /* synthetic */ String f277967e;

        /* renamed from: f */
        public final /* synthetic */ String f277968f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f277969g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f277970h;

        /* renamed from: i */
        public final /* synthetic */ C76076d f277971i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f277972j;

        /* renamed from: k */
        public final /* synthetic */ c f277973k;

        /* renamed from: l */
        public final /* synthetic */ Function1<String, Unit> f277974l;

        /* renamed from: m */
        public final /* synthetic */ boolean f277975m;

        /* renamed from: n */
        public final /* synthetic */ boolean f277976n;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<CouponRedemptionQuery.Data> abstractC76863d, String str, String str2, xx1 xx1Var, Function1<? super Boolean, Unit> function1, C76076d c76076d, Function1<? super String, Unit> function12, c cVar, Function1<? super String, Unit> function13, boolean z14, boolean z15) {
            this.f277966d = abstractC76863d;
            this.f277967e = str;
            this.f277968f = str2;
            this.f277969g = xx1Var;
            this.f277970h = function1;
            this.f277971i = c76076d;
            this.f277972j = function12;
            this.f277973k = cVar;
            this.f277974l = function13;
            this.f277975m = z14;
            this.f277976n = z15;
        }

        /* renamed from: a */
        public final void m216656a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<CouponRedemptionQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(modifier) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(661226631, i15, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.CouponModule.<anonymous> (QueryComponents_CouponModule.kt:114)");
            }
            C69352d0.m216597N(this.f277966d, modifier, this.f277967e, this.f277968f, this.f277969g, this.f277970h, this.f277971i, this.f277972j, this.f277973k, this.f277974l, this.f277975m, this.f277976n, interfaceC3048a, ((i15 << 3) & 112) | AbstractC76863d.f311893d, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends CouponRedemptionQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m216656a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_CouponModule.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"sm1/g0$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sm1.g0$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<CouponRedemptionQuery.Data> f277977a;

        /* renamed from: b */
        public final /* synthetic */ CouponRedemptionQuery f277978b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f277979c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f277980d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f277981e;

        public c(InterfaceC0087n<CouponRedemptionQuery.Data> interfaceC0087n, CouponRedemptionQuery couponRedemptionQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f277977a = interfaceC0087n;
            this.f277978b = couponRedemptionQuery;
            this.f277979c = enumC81214a;
            this.f277980d = viewMetadata;
            this.f277981e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f277977a.mo242w(this.f277978b, this.f277979c, fetchStrategy, true, this.f277980d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f277977a.mo242w(this.f277978b, this.f277979c, this.f277981e, true, this.f277980d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0151  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216654b(md0.ContextInput r37, @org.jetbrains.annotations.NotNull final java.lang.String r38, ma.AbstractC46506w0<java.lang.String> r39, wz2.EnumC81214a r40, uz2.EnumC76865f r41, vz2.AbstractC78634e r42, boolean r43, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, java.lang.String r45, java.lang.String r46, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r47, @org.jetbrains.annotations.NotNull final java.lang.String r48, @org.jetbrains.annotations.NotNull final md0.xx1 r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r50, @org.jetbrains.annotations.NotNull final um1.C76076d r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r53, final boolean r54, final boolean r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sm1.C69358g0.m216654b(md0.u40, java.lang.String, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, md0.xx1, kotlin.jvm.functions.Function1, um1.d, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m216655c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str2, String str3, Modifier modifier, String str4, xx1 xx1Var, Function1 function1, C76076d c76076d, Function1 function12, Function1 function13, boolean z15, boolean z16, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m216654b(contextInput, str, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str2, str3, modifier, str4, xx1Var, function1, c76076d, function12, function13, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
