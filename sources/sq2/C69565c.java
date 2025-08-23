package sq2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l20.SocialShareButtonQuery;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.sk3;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_SocialShareButton.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aé\u0001\u0010#\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150 H\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lmd0/sk3;", "strategy", "Lma/w0;", "", "pageId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/y93;", "shareType", "Lmd0/u40;", "context", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lsq2/d;", "socialShareActionArgument", "Lxb3/h;", "buttonSize", "controlLoadingWithSpinner", "Lkotlin/Function0;", "onShareSheetOpened", "onShareSheetDismissed", "b", "(Lmd0/sk3;Lma/w0;Lma/w0;Lma/w0;Lmd0/u40;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsq2/d;Lxb3/h;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sq2.c */
/* loaded from: classes2.dex */
public final class C69565c {

    /* compiled from: QueryComponents_SocialShareButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.socialShareButton.QueryComponents_SocialShareButtonKt$SocialShareButton$1$1", m123675f = "QueryComponents_SocialShareButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sq2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f278844d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SocialShareButtonQuery.Data> f278845e;

        /* renamed from: f */
        public final /* synthetic */ SocialShareButtonQuery f278846f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f278847g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f278848h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f278849i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SocialShareButtonQuery.Data> interfaceC0087n, SocialShareButtonQuery c42779b, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f278845e = interfaceC0087n;
            this.f278846f = c42779b;
            this.f278847g = enumC81214a;
            this.f278848h = enumC76865f;
            this.f278849i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f278845e, this.f278846f, this.f278847g, this.f278848h, this.f278849i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f278844d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f278845e.mo242w(this.f278846f, this.f278847g, this.f278848h, false, this.f278849i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_SocialShareButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq2.c$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SocialShareButtonQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ sk3 f278850d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<String> f278851e;

        /* renamed from: f */
        public final /* synthetic */ SocialShareActionArgument f278852f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<SocialShareButtonQuery.Data>> f278853g;

        /* renamed from: h */
        public final /* synthetic */ EnumC82438h f278854h;

        /* renamed from: i */
        public final /* synthetic */ boolean f278855i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f278856j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f278857k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(sk3 sk3Var, AbstractC46506w0<String> abstractC46506w0, SocialShareActionArgument socialShareActionArgument, InterfaceC53426d3<? extends AbstractC76863d<SocialShareButtonQuery.Data>> interfaceC53426d3, EnumC82438h enumC82438h, boolean z14, Function0<Unit> function0, Function0<Unit> function02) {
            this.f278850d = sk3Var;
            this.f278851e = abstractC46506w0;
            this.f278852f = socialShareActionArgument;
            this.f278853g = interfaceC53426d3;
            this.f278854h = enumC82438h;
            this.f278855i = z14;
            this.f278856j = function0;
            this.f278857k = function02;
        }

        /* renamed from: a */
        public final void m217262a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<SocialShareButtonQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(1717606420, i15, -1, "com.eg.shareduicomponents.share.socialShareButton.SocialShareButton.<anonymous> (QueryComponents_SocialShareButton.kt:101)");
            }
            C69576h0.m217307a0(modifier, this.f278850d, this.f278851e, this.f278852f, this.f278853g, this.f278854h, this.f278855i, this.f278856j, this.f278857k, interfaceC3048a, i15 & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SocialShareButtonQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m217262a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217260b(@org.jetbrains.annotations.NotNull final md0.sk3 r36, ma.AbstractC46506w0<java.lang.String> r37, ma.AbstractC46506w0<? extends md0.xx1> r38, ma.AbstractC46506w0<? extends md0.y93> r39, md0.ContextInput r40, wz2.EnumC81214a r41, uz2.EnumC76865f r42, vz2.AbstractC78634e r43, boolean r44, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, java.lang.String r46, java.lang.String r47, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r48, final sq2.SocialShareActionArgument r49, final xb3.EnumC82438h r50, final boolean r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instructions count: 1327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sq2.C69565c.m217260b(md0.sk3, ma.w0, ma.w0, ma.w0, md0.u40, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, sq2.d, xb3.h, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m217261c(sk3 sk3Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, ContextInput contextInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, SocialShareActionArgument socialShareActionArgument, EnumC82438h enumC82438h, boolean z15, Function0 function0, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m217260b(sk3Var, abstractC46506w0, abstractC46506w02, abstractC46506w03, contextInput, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, socialShareActionArgument, enumC82438h, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
