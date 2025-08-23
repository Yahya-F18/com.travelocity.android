package sn1;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import jm1.EnumC37216d;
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
import md0.af2;
import md0.xx1;
import md0.zl2;
import p671vh.MessageModuleQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import ym1.ErrorScreenIdentifiers;

/* compiled from: QueryComponents_CheckoutMessaging.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a·\u0002\u0010+\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0014\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00170\u00152\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010 \u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u000b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/af2;", "notificationLocation", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/zl2;", "pageLocation", "Lma/w0;", "Lmd0/ef2;", "optionalContext", "", "optionalPageId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "checkoutSessionId", "onPrimaryLinkClick", "onSecondaryLinkClick", "currentPage", "Ljm1/d;", "signalType", "Ll2/h;", "topMargin", "notificationInModuleModuleName", "notificationInModuleMessageName", "Lym1/a;", "navigateToError", "screenIdentifiers", "reasonUrn", "b", "(Lmd0/u40;Lmd0/af2;Lmd0/xx1;Lmd0/zl2;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljm1/d;FLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lym1/a;Ljava/lang/String;Landroidx/compose/runtime/a;IIII)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sn1.j */
/* loaded from: classes18.dex */
public final class C69418j {

    /* compiled from: QueryComponents_CheckoutMessaging.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.QueryComponents_CheckoutMessagingKt$CheckoutMessaging$1$1", m123675f = "QueryComponents_CheckoutMessaging.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sn1.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f278241d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<MessageModuleQuery.Data> f278242e;

        /* renamed from: f */
        public final /* synthetic */ MessageModuleQuery f278243f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f278244g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f278245h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f278246i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<MessageModuleQuery.Data> interfaceC0087n, MessageModuleQuery messageModuleQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f278242e = interfaceC0087n;
            this.f278243f = messageModuleQuery;
            this.f278244g = enumC81214a;
            this.f278245h = enumC76865f;
            this.f278246i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f278242e, this.f278243f, this.f278244g, this.f278245h, this.f278246i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f278241d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f278242e.mo242w(this.f278243f, this.f278244g, this.f278245h, false, this.f278246i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_CheckoutMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn1.j$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends MessageModuleQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<MessageModuleQuery.Data> f278247d;

        /* renamed from: e */
        public final /* synthetic */ String f278248e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f278249f;

        /* renamed from: g */
        public final /* synthetic */ af2 f278250g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f278251h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f278252i;

        /* renamed from: j */
        public final /* synthetic */ String f278253j;

        /* renamed from: k */
        public final /* synthetic */ EnumC37216d f278254k;

        /* renamed from: l */
        public final /* synthetic */ float f278255l;

        /* renamed from: m */
        public final /* synthetic */ String f278256m;

        /* renamed from: n */
        public final /* synthetic */ String f278257n;

        /* renamed from: o */
        public final /* synthetic */ Function1<ErrorScreenIdentifiers, Unit> f278258o;

        /* renamed from: p */
        public final /* synthetic */ ErrorScreenIdentifiers f278259p;

        /* renamed from: q */
        public final /* synthetic */ String f278260q;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<MessageModuleQuery.Data> abstractC76863d, String str, xx1 xx1Var, af2 af2Var, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, String str2, EnumC37216d enumC37216d, float f14, String str3, String str4, Function1<? super ErrorScreenIdentifiers, Unit> function13, ErrorScreenIdentifiers errorScreenIdentifiers, String str5) {
            this.f278247d = abstractC76863d;
            this.f278248e = str;
            this.f278249f = xx1Var;
            this.f278250g = af2Var;
            this.f278251h = function1;
            this.f278252i = function12;
            this.f278253j = str2;
            this.f278254k = enumC37216d;
            this.f278255l = f14;
            this.f278256m = str3;
            this.f278257n = str4;
            this.f278258o = function13;
            this.f278259p = errorScreenIdentifiers;
            this.f278260q = str5;
        }

        /* renamed from: a */
        public final void m216794a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<MessageModuleQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(1114843957, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.CheckoutMessaging.<anonymous> (QueryComponents_CheckoutMessaging.kt:111)");
            }
            C69415g.m216781g(modifier, this.f278247d, this.f278248e, this.f278249f, this.f278250g, this.f278251h, this.f278252i, this.f278253j, this.f278254k, this.f278255l, this.f278256m, this.f278257n, this.f278258o, this.f278259p, this.f278260q, interfaceC3048a, (i15 & 14) | (AbstractC76863d.f311893d << 3), 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends MessageModuleQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m216794a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:388:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0169  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216792b(md0.ContextInput r40, @org.jetbrains.annotations.NotNull final md0.af2 r41, @org.jetbrains.annotations.NotNull final md0.xx1 r42, @org.jetbrains.annotations.NotNull final md0.zl2 r43, ma.AbstractC46506w0<md0.NotificationOptionalContextInput> r44, ma.AbstractC46506w0<java.lang.String> r45, wz2.EnumC81214a r46, uz2.EnumC76865f r47, vz2.AbstractC78634e r48, boolean r49, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r50, java.lang.String r51, java.lang.String r52, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r53, @org.jetbrains.annotations.NotNull final java.lang.String r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final java.lang.String r57, final jm1.EnumC37216d r58, final float r59, final java.lang.String r60, final java.lang.String r61, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r62, @org.jetbrains.annotations.NotNull final ym1.ErrorScreenIdentifiers r63, final java.lang.String r64, androidx.compose.runtime.InterfaceC3048a r65, final int r66, final int r67, final int r68, final int r69) {
        /*
            Method dump skipped, instructions count: 1673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sn1.C69418j.m216792b(md0.u40, md0.af2, md0.xx1, md0.zl2, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, jm1.d, float, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, ym1.a, java.lang.String, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m216793c(ContextInput contextInput, af2 af2Var, xx1 xx1Var, zl2 zl2Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, String str3, Function1 function1, Function1 function12, String str4, EnumC37216d enumC37216d, float f14, String str5, String str6, Function1 function13, ErrorScreenIdentifiers errorScreenIdentifiers, String str7, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m216792b(contextInput, af2Var, xx1Var, zl2Var, abstractC46506w0, abstractC46506w02, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, str3, function1, function12, str4, enumC37216d, f14, str5, str6, function13, errorScreenIdentifiers, str7, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
