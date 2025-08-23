package wy1;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import java.util.List;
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
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import md0.ContextInput;
import md0.DiscoveryRecommendationContextInput;
import md0.ki0;
import md0.nh0;
import md0.ti0;
import p709wm.PropertyRecommendationsQuery;
import s30.TripsSaveItem;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PropertyRecommendations.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aí\u0001\u0010&\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010$\u001a\u00020\u00162\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0018H\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lmd0/nh0;", "contentSize", "Lmd0/u40;", "context", "", "Lmd0/si0;", "input", "Lmd0/ki0;", "offeringType", "", "placementId", "Lmd0/ri0;", "recommendationContext", "Lmd0/ti0;", "strategy", "configurationIdentifier", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalytics", "Ls30/zj;", "tripSaveItem", "isVrboApp", "shouldShowModule", "b", "(Lmd0/nh0;Lmd0/u40;Ljava/util/List;Lmd0/ki0;Ljava/lang/String;Lmd0/ri0;Lmd0/ti0;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lly1/m0;Lly1/f0;Lkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wy1.x0 */
/* loaded from: classes18.dex */
public final class C81129x0 {

    /* compiled from: QueryComponents_PropertyRecommendations.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.propertyrecs.QueryComponents_PropertyRecommendationsKt$PropertyRecommendations$1$1", m123675f = "QueryComponents_PropertyRecommendations.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wy1.x0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f335037d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyRecommendationsQuery.Data> f335038e;

        /* renamed from: f */
        public final /* synthetic */ PropertyRecommendationsQuery f335039f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f335040g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f335041h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f335042i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyRecommendationsQuery.Data> interfaceC0087n, PropertyRecommendationsQuery propertyRecommendationsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f335038e = interfaceC0087n;
            this.f335039f = propertyRecommendationsQuery;
            this.f335040g = enumC81214a;
            this.f335041h = enumC76865f;
            this.f335042i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f335038e, this.f335039f, this.f335040g, this.f335041h, this.f335042i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f335037d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f335038e.mo242w(this.f335039f, this.f335040g, this.f335041h, false, this.f335042i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PropertyRecommendations.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wy1.x0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyRecommendationsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyRecommendationsQuery.Data>> f335043d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f335044e;

        /* renamed from: f */
        public final /* synthetic */ ExternalDestinationAnalyticsData f335045f;

        /* renamed from: g */
        public final /* synthetic */ Function3<TripsSaveItem, InterfaceC3048a, Integer, Unit> f335046g;

        /* renamed from: h */
        public final /* synthetic */ boolean f335047h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f335048i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<PropertyRecommendationsQuery.Data>> interfaceC53426d3, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function3<? super TripsSaveItem, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z14, Function1<? super Boolean, Unit> function1) {
            this.f335043d = interfaceC53426d3;
            this.f335044e = interfaceC45644m0;
            this.f335045f = externalDestinationAnalyticsData;
            this.f335046g = function3;
            this.f335047h = z14;
            this.f335048i = function1;
        }

        /* renamed from: a */
        public final void m256551a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<PropertyRecommendationsQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1001966853, i14, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyRecommendations.<anonymous> (QueryComponents_PropertyRecommendations.kt:106)");
            }
            C81092f.m256431b(this.f335043d, this.f335044e, this.f335045f, this.f335046g, this.f335047h, this.f335048i, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyRecommendationsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m256551a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:321:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0150  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256549b(@org.jetbrains.annotations.NotNull final md0.nh0 r36, md0.ContextInput r37, @org.jetbrains.annotations.NotNull final java.util.List<? extends md0.si0> r38, @org.jetbrains.annotations.NotNull final md0.ki0 r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, @org.jetbrains.annotations.NotNull final md0.DiscoveryRecommendationContextInput r41, @org.jetbrains.annotations.NotNull final md0.ti0 r42, @org.jetbrains.annotations.NotNull final java.lang.String r43, wz2.EnumC81214a r44, uz2.EnumC76865f r45, vz2.AbstractC78634e r46, boolean r47, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r48, java.lang.String r49, java.lang.String r50, @org.jetbrains.annotations.NotNull final ly1.InterfaceC45644m0 r51, final ly1.ExternalDestinationAnalyticsData r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super s30.TripsSaveItem, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, final boolean r54, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wy1.C81129x0.m256549b(md0.nh0, md0.u40, java.util.List, md0.ki0, java.lang.String, md0.ri0, md0.ti0, java.lang.String, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, ly1.m0, ly1.f0, kotlin.jvm.functions.Function3, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m256550c(nh0 nh0Var, ContextInput contextInput, List list, ki0 ki0Var, String str, DiscoveryRecommendationContextInput discoveryRecommendationContextInput, ti0 ti0Var, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str3, String str4, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function3 function32, boolean z15, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m256549b(nh0Var, contextInput, list, ki0Var, str, discoveryRecommendationContextInput, ti0Var, str2, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str3, str4, interfaceC45644m0, externalDestinationAnalyticsData, function32, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
