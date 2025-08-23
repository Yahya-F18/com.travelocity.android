package mp1;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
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
import md0.ContextInput;
import md0.xx1;
import op1.C58180h;
import p212ek.SmartFormQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_SmartFormContainer.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a·\u0001\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lmd0/u40;", "context", "", "sessionId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroidx/compose/ui/Modifier;", "modifier", "Lop1/h;", "smartFormViewModel", "sessionToken", "legacyUrl", "onShowToast", "shouldNavigateToConfirmationScreen", "b", "(Lmd0/u40;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lop1/h;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;III)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mp1.c */
/* loaded from: classes18.dex */
public final class C52885c {

    /* compiled from: QueryComponents_SmartFormContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.standard.QueryComponents_SmartFormContainerKt$SmartFormContainer$1$1", m123675f = "QueryComponents_SmartFormContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mp1.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f211859d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SmartFormQuery.Data> f211860e;

        /* renamed from: f */
        public final /* synthetic */ SmartFormQuery f211861f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f211862g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f211863h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f211864i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SmartFormQuery.Data> interfaceC0087n, SmartFormQuery smartFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f211860e = interfaceC0087n;
            this.f211861f = smartFormQuery;
            this.f211862g = enumC81214a;
            this.f211863h = enumC76865f;
            this.f211864i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f211860e, this.f211861f, this.f211862g, this.f211863h, this.f211864i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f211859d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f211860e.mo242w(this.f211861f, this.f211862g, this.f211863h, false, this.f211864i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_SmartFormContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp1.c$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SmartFormQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<SmartFormQuery.Data> f211865d;

        /* renamed from: e */
        public final /* synthetic */ String f211866e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f211867f;

        /* renamed from: g */
        public final /* synthetic */ C58180h f211868g;

        /* renamed from: h */
        public final /* synthetic */ String f211869h;

        /* renamed from: i */
        public final /* synthetic */ String f211870i;

        /* renamed from: j */
        public final /* synthetic */ c f211871j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f211872k;

        /* renamed from: l */
        public final /* synthetic */ boolean f211873l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<SmartFormQuery.Data> abstractC76863d, String str, xx1 xx1Var, C58180h c58180h, String str2, String str3, c cVar, Function1<? super String, Unit> function1, boolean z14) {
            this.f211865d = abstractC76863d;
            this.f211866e = str;
            this.f211867f = xx1Var;
            this.f211868g = c58180h;
            this.f211869h = str2;
            this.f211870i = str3;
            this.f211871j = cVar;
            this.f211872k = function1;
            this.f211873l = z14;
        }

        /* renamed from: a */
        public final void m166303a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<SmartFormQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1102504356, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.variant.standard.SmartFormContainer.<anonymous> (QueryComponents_SmartFormContainer.kt:110)");
            }
            C52901s.m166346p(this.f211865d, this.f211866e, this.f211867f, modifier, this.f211868g, this.f211869h, this.f211870i, this.f211871j, this.f211872k, this.f211873l, interfaceC3048a, AbstractC76863d.f311893d | ((i15 << 9) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SmartFormQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m166303a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_SmartFormContainer.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"mp1/c$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp1.c$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SmartFormQuery.Data> f211874a;

        /* renamed from: b */
        public final /* synthetic */ SmartFormQuery f211875b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f211876c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f211877d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f211878e;

        public c(InterfaceC0087n<SmartFormQuery.Data> interfaceC0087n, SmartFormQuery smartFormQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f211874a = interfaceC0087n;
            this.f211875b = smartFormQuery;
            this.f211876c = enumC81214a;
            this.f211877d = viewMetadata;
            this.f211878e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f211874a.mo242w(this.f211875b, this.f211876c, fetchStrategy, true, this.f211877d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f211874a.mo242w(this.f211875b, this.f211876c, this.f211878e, true, this.f211877d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0148  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166301b(md0.ContextInput r35, @org.jetbrains.annotations.NotNull final java.lang.String r36, wz2.EnumC81214a r37, uz2.EnumC76865f r38, vz2.AbstractC78634e r39, boolean r40, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, java.lang.String r42, java.lang.String r43, @org.jetbrains.annotations.NotNull final md0.xx1 r44, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r45, @org.jetbrains.annotations.NotNull final op1.C58180h r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, @org.jetbrains.annotations.NotNull final java.lang.String r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r49, final boolean r50, androidx.compose.runtime.InterfaceC3048a r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mp1.C52885c.m166301b(md0.u40, java.lang.String, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, op1.h, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m166302c(ContextInput contextInput, String str, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str2, String str3, xx1 xx1Var, Modifier modifier, C58180h c58180h, String str4, String str5, Function1 function1, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166301b(contextInput, str, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str2, str3, xx1Var, modifier, c58180h, str4, str5, function1, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
