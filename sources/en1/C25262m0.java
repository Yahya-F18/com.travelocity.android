package en1;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import gn1.C30407h;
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
import md0.GiftCardRequestInput;
import md0.xx1;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import ve.GiftCardQuery;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_GiftCardModule.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÓ\u0001\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lmd0/xe1;", "giftCardRequest", "Lmd0/u40;", "context", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "sessionId", "sessionToken", "onShowToast", "Landroidx/compose/ui/Modifier;", "modifier", "Lgn1/h;", "giftCardViewModel", "toggleLoadingSpinnerState", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "isPaypalTnlEnabled", "isNewInModuleErrorEnabled", "b", "(Lmd0/xe1;Lmd0/u40;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lgn1/h;Lkotlin/jvm/functions/Function1;Lmd0/xx1;ZZLandroidx/compose/runtime/a;III)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: en1.m0 */
/* loaded from: classes18.dex */
public final class C25262m0 {

    /* compiled from: QueryComponents_GiftCardModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.QueryComponents_GiftCardModuleKt$GiftCardModule$1$1", m123675f = "QueryComponents_GiftCardModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: en1.m0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f91062d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<GiftCardQuery.Data> f91063e;

        /* renamed from: f */
        public final /* synthetic */ GiftCardQuery f91064f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f91065g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f91066h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f91067i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<GiftCardQuery.Data> interfaceC0087n, GiftCardQuery giftCardQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f91063e = interfaceC0087n;
            this.f91064f = giftCardQuery;
            this.f91065g = enumC81214a;
            this.f91066h = enumC76865f;
            this.f91067i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f91063e, this.f91064f, this.f91065g, this.f91066h, this.f91067i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f91062d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f91063e.mo242w(this.f91064f, this.f91065g, this.f91066h, false, this.f91067i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_GiftCardModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en1.m0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends GiftCardQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f91068d;

        /* renamed from: e */
        public final /* synthetic */ String f91069e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<GiftCardQuery.Data> f91070f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f91071g;

        /* renamed from: h */
        public final /* synthetic */ C30407h f91072h;

        /* renamed from: i */
        public final /* synthetic */ c f91073i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f91074j;

        /* renamed from: k */
        public final /* synthetic */ xx1 f91075k;

        /* renamed from: l */
        public final /* synthetic */ boolean f91076l;

        /* renamed from: m */
        public final /* synthetic */ boolean f91077m;

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, String str2, AbstractC76863d<GiftCardQuery.Data> abstractC76863d, Function1<? super String, Unit> function1, C30407h c30407h, c cVar, Function1<? super Boolean, Unit> function12, xx1 xx1Var, boolean z14, boolean z15) {
            this.f91068d = str;
            this.f91069e = str2;
            this.f91070f = abstractC76863d;
            this.f91071g = function1;
            this.f91072h = c30407h;
            this.f91073i = cVar;
            this.f91074j = function12;
            this.f91075k = xx1Var;
            this.f91076l = z14;
            this.f91077m = z15;
        }

        /* renamed from: a */
        public final void m75006a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<GiftCardQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(1611513909, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardModule.<anonymous> (QueryComponents_GiftCardModule.kt:113)");
            }
            C25256j0.m74956e0(this.f91068d, this.f91069e, this.f91070f, this.f91071g, modifier, this.f91072h, this.f91073i, this.f91074j, this.f91075k, this.f91076l, this.f91077m, interfaceC3048a, ((i15 << 12) & 57344) | (AbstractC76863d.f311893d << 6), 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends GiftCardQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m75006a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_GiftCardModule.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"en1/m0$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en1.m0$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<GiftCardQuery.Data> f91078a;

        /* renamed from: b */
        public final /* synthetic */ GiftCardQuery f91079b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f91080c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f91081d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f91082e;

        public c(InterfaceC0087n<GiftCardQuery.Data> interfaceC0087n, GiftCardQuery giftCardQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f91078a = interfaceC0087n;
            this.f91079b = giftCardQuery;
            this.f91080c = enumC81214a;
            this.f91081d = viewMetadata;
            this.f91082e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f91078a.mo242w(this.f91079b, this.f91080c, fetchStrategy, true, this.f91081d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f91078a.mo242w(this.f91079b, this.f91080c, this.f91082e, true, this.f91081d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0152  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75004b(@org.jetbrains.annotations.NotNull final md0.GiftCardRequestInput r37, md0.ContextInput r38, wz2.EnumC81214a r39, uz2.EnumC76865f r40, vz2.AbstractC78634e r41, boolean r42, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, java.lang.String r44, java.lang.String r45, @org.jetbrains.annotations.NotNull final java.lang.String r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r49, @org.jetbrains.annotations.NotNull final gn1.C30407h r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r51, @org.jetbrains.annotations.NotNull final md0.xx1 r52, final boolean r53, final boolean r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: en1.C25262m0.m75004b(md0.xe1, md0.u40, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, gn1.h, kotlin.jvm.functions.Function1, md0.xx1, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m75005c(GiftCardRequestInput giftCardRequestInput, ContextInput contextInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, String str3, String str4, Function1 function1, Modifier modifier, C30407h c30407h, Function1 function12, xx1 xx1Var, boolean z15, boolean z16, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m75004b(giftCardRequestInput, contextInput, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, str3, str4, function1, modifier, c30407h, function12, xx1Var, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
