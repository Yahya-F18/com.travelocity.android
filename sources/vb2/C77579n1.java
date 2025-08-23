package vb2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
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
import md0.PropertySearchCriteriaInput;
import p363jy.PriceTrackingHeaderQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xb2.AbstractC82429a;
import xv3.InterfaceC84103o0;
import zk2.InterfaceC87968d;

/* compiled from: QueryComponents_LodgingPriceAlertsButton.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aË\u0001\u0010 \u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00022\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00120\u0010H\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lmd0/u40;", "context", "", "freshInstall", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "isForToolbar", "Lzk2/d;", "permissionHandler", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "triggerActionByDeeplink", "Lxb2/a;", "onAction", "b", "(Lmd0/u40;ZLjava/lang/String;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLzk2/d;Lvb2/f;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.n1 */
/* loaded from: classes19.dex */
public final class C77579n1 {

    /* compiled from: QueryComponents_LodgingPriceAlertsButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.QueryComponents_LodgingPriceAlertsButtonKt$LodgingPriceAlertsButton$1$1", m123675f = "QueryComponents_LodgingPriceAlertsButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vb2.n1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316339d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PriceTrackingHeaderQuery.Data> f316340e;

        /* renamed from: f */
        public final /* synthetic */ PriceTrackingHeaderQuery f316341f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f316342g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f316343h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f316344i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PriceTrackingHeaderQuery.Data> interfaceC0087n, PriceTrackingHeaderQuery c38430c, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f316340e = interfaceC0087n;
            this.f316341f = c38430c;
            this.f316342g = enumC81214a;
            this.f316343h = enumC76865f;
            this.f316344i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f316340e, this.f316341f, this.f316342g, this.f316343h, this.f316344i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f316339d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f316340e.mo242w(this.f316341f, this.f316342g, this.f316343h, false, this.f316344i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_LodgingPriceAlertsButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vb2.n1$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PriceTrackingHeaderQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PriceTrackingHeaderQuery.Data> f316345d;

        /* renamed from: e */
        public final /* synthetic */ String f316346e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f316347f;

        /* renamed from: g */
        public final /* synthetic */ boolean f316348g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC87968d f316349h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC77553f f316350i;

        /* renamed from: j */
        public final /* synthetic */ boolean f316351j;

        /* renamed from: k */
        public final /* synthetic */ c f316352k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AbstractC82429a, Unit> f316353l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<PriceTrackingHeaderQuery.Data> abstractC76863d, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, boolean z14, InterfaceC87968d interfaceC87968d, InterfaceC77553f interfaceC77553f, boolean z15, c cVar, Function1<? super AbstractC82429a, Unit> function1) {
            this.f316345d = abstractC76863d;
            this.f316346e = str;
            this.f316347f = abstractC46506w0;
            this.f316348g = z14;
            this.f316349h = interfaceC87968d;
            this.f316350i = interfaceC77553f;
            this.f316351j = z15;
            this.f316352k = cVar;
            this.f316353l = function1;
        }

        /* renamed from: a */
        public final void m243405a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PriceTrackingHeaderQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(1397546501, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsButton.<anonymous> (QueryComponents_LodgingPriceAlertsButton.kt:113)");
            }
            C77583p.m243423r(modifier, this.f316345d, this.f316346e, this.f316347f, this.f316348g, this.f316349h, this.f316350i, this.f316351j, this.f316352k, this.f316353l, interfaceC3048a, (i15 & 14) | (AbstractC76863d.f311893d << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PriceTrackingHeaderQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m243405a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_LodgingPriceAlertsButton.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"vb2/n1$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vb2.n1$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<PriceTrackingHeaderQuery.Data> f316354a;

        /* renamed from: b */
        public final /* synthetic */ PriceTrackingHeaderQuery f316355b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f316356c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f316357d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f316358e;

        public c(InterfaceC0087n<PriceTrackingHeaderQuery.Data> interfaceC0087n, PriceTrackingHeaderQuery c38430c, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f316354a = interfaceC0087n;
            this.f316355b = c38430c;
            this.f316356c = enumC81214a;
            this.f316357d = viewMetadata;
            this.f316358e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f316354a.mo242w(this.f316355b, this.f316356c, fetchStrategy, true, this.f316357d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f316354a.mo242w(this.f316355b, this.f316356c, this.f316358e, true, this.f316357d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243403b(md0.ContextInput r36, final boolean r37, @org.jetbrains.annotations.NotNull final java.lang.String r38, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r39, wz2.EnumC81214a r40, uz2.EnumC76865f r41, vz2.AbstractC78634e r42, boolean r43, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, java.lang.String r45, java.lang.String r46, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r47, final boolean r48, @org.jetbrains.annotations.NotNull final zk2.InterfaceC87968d r49, final vb2.InterfaceC77553f r50, final boolean r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super xb2.AbstractC82429a, kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vb2.C77579n1.m243403b(md0.u40, boolean, java.lang.String, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, boolean, zk2.d, vb2.f, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m243404c(ContextInput contextInput, boolean z14, String str, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z15, Function3 function3, String str2, String str3, Modifier modifier, boolean z16, InterfaceC87968d interfaceC87968d, InterfaceC77553f interfaceC77553f, boolean z17, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m243403b(contextInput, z14, str, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z15, function3, str2, str3, modifier, z16, interfaceC87968d, interfaceC77553f, z17, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
