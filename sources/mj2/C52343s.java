package mj2;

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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.xx1;
import md0.zl2;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_OneKeyLoyaltyBanner.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0095\u0002\u0010*\u001a\u00020\u001b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00022\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00032\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "", "useLoyaltyCurrency", "Lmd0/zl2;", "pageLocation", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/ak2;", "packageType", "Lmd0/uh2;", "oneKeyCashLoginCardData", "Lmd0/g73;", "searchContext", "Lmd0/am2;", "pageLocationContext", "packageLOB", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/c;", "border", "Lmj2/c;", "oneKeyLoyaltySwitchAction", "Lmj2/q;", "oneKeyMessagingCardAction", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "b", "(Lmd0/u40;Lma/w0;Lmd0/zl2;Lmd0/xx1;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lsb3/c;Lmj2/c;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;IIII)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mj2.s */
/* loaded from: classes2.dex */
public final class C52343s {

    /* compiled from: QueryComponents_OneKeyLoyaltyBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.onekeyloyalty.QueryComponents_OneKeyLoyaltyBannerKt$OneKeyLoyaltyBanner$1$1", m123675f = "QueryComponents_OneKeyLoyaltyBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mj2.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f209624d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AndroidOneKeyLoyaltyBannerQuery.Data> f209625e;

        /* renamed from: f */
        public final /* synthetic */ AndroidOneKeyLoyaltyBannerQuery f209626f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f209627g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f209628h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f209629i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<AndroidOneKeyLoyaltyBannerQuery.Data> interfaceC0087n, AndroidOneKeyLoyaltyBannerQuery androidOneKeyLoyaltyBannerQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f209625e = interfaceC0087n;
            this.f209626f = androidOneKeyLoyaltyBannerQuery;
            this.f209627g = enumC81214a;
            this.f209628h = enumC76865f;
            this.f209629i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f209625e, this.f209626f, this.f209627g, this.f209628h, this.f209629i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f209624d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f209625e.mo242w(this.f209626f, this.f209627g, this.f209628h, false, this.f209629i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_OneKeyLoyaltyBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj2.s$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidOneKeyLoyaltyBannerQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> f209630d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68178c f209631e;

        /* renamed from: f */
        public final /* synthetic */ OneKeyBurnSwitchAction f209632f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyMessagingCardAction f209633g;

        /* renamed from: h */
        public final /* synthetic */ UISPrimePageIdentity f209634h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3, EnumC68178c enumC68178c, OneKeyBurnSwitchAction oneKeyBurnSwitchAction, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f209630d = interfaceC53426d3;
            this.f209631e = enumC68178c;
            this.f209632f = oneKeyBurnSwitchAction;
            this.f209633g = oneKeyMessagingCardAction;
            this.f209634h = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m164610a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
            }
            if ((i14 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1795292710, i14, -1, "com.eg.shareduicomponents.onekeyloyalty.OneKeyLoyaltyBanner.<anonymous> (QueryComponents_OneKeyLoyaltyBanner.kt:107)");
            }
            C52337m.m164595c(modifier, this.f209630d, this.f209631e, this.f209632f, this.f209633g, this.f209634h, interfaceC3048a, (i14 & 14) | (UISPrimePageIdentity.f272094d << 15), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m164610a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:361:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164608b(md0.ContextInput r33, ma.AbstractC46506w0<java.lang.Boolean> r34, @org.jetbrains.annotations.NotNull final md0.zl2 r35, @org.jetbrains.annotations.NotNull final md0.xx1 r36, ma.AbstractC46506w0<? extends md0.ak2> r37, ma.AbstractC46506w0<md0.OneKeyCashLoginCardDataInput> r38, ma.AbstractC46506w0<md0.SearchContextInput> r39, ma.AbstractC46506w0<md0.PageLocationContextInput> r40, ma.AbstractC46506w0<? extends md0.xx1> r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, vz2.AbstractC78634e r44, boolean r45, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, java.lang.String r47, java.lang.String r48, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r49, @org.jetbrains.annotations.NotNull final sb3.EnumC68178c r50, final mj2.OneKeyBurnSwitchAction r51, final mj2.OneKeyMessagingCardAction r52, final s72.UISPrimePageIdentity r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mj2.C52343s.m164608b(md0.u40, ma.w0, md0.zl2, md0.xx1, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, sb3.c, mj2.c, mj2.q, s72.s, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m164609c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, zl2 zl2Var, xx1 xx1Var, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, EnumC68178c enumC68178c, OneKeyBurnSwitchAction oneKeyBurnSwitchAction, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m164608b(contextInput, abstractC46506w0, zl2Var, xx1Var, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, enumC68178c, oneKeyBurnSwitchAction, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
