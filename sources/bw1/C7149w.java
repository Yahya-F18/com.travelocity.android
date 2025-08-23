package bw1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import hm.BrandComponentsQuery;
import iz2.InterfaceC35841c;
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
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_BrandPreferences.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0083\u0001\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lbw1/b;", "actionHandler", "b", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lbw1/b;Landroidx/compose/runtime/a;III)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw1.w */
/* loaded from: classes18.dex */
public final class C7149w {

    /* compiled from: QueryComponents_BrandPreferences.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.QueryComponents_BrandPreferencesKt$BrandPreferences$1$1", m123675f = "QueryComponents_BrandPreferences.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bw1.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37248d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<BrandComponentsQuery.Data> f37249e;

        /* renamed from: f */
        public final /* synthetic */ BrandComponentsQuery f37250f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f37251g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f37252h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f37253i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<BrandComponentsQuery.Data> interfaceC0087n, BrandComponentsQuery brandComponentsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37249e = interfaceC0087n;
            this.f37250f = brandComponentsQuery;
            this.f37251g = enumC81214a;
            this.f37252h = enumC76865f;
            this.f37253i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f37249e, this.f37250f, this.f37251g, this.f37252h, this.f37253i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f37248d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f37249e.mo242w(this.f37250f, this.f37251g, this.f37252h, false, this.f37253i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.w$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BrandComponentsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BrandComponentsQuery.Data>> f37254d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC7128b f37255e;

        /* renamed from: f */
        public final /* synthetic */ c f37256f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<BrandComponentsQuery.Data>> interfaceC53426d3, InterfaceC7128b interfaceC7128b, c cVar) {
            this.f37254d = interfaceC53426d3;
            this.f37255e = interfaceC7128b;
            this.f37256f = cVar;
        }

        /* renamed from: a */
        public final void m30360a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<BrandComponentsQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1515357523, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferences.<anonymous> (QueryComponents_BrandPreferences.kt:103)");
            }
            C7144r.m30334q(this.f37254d, this.f37255e, this.f37256f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BrandComponentsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m30360a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_BrandPreferences.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"bw1/w$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.w$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<BrandComponentsQuery.Data> f37257a;

        /* renamed from: b */
        public final /* synthetic */ BrandComponentsQuery f37258b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f37259c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f37260d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f37261e;

        public c(InterfaceC0087n<BrandComponentsQuery.Data> interfaceC0087n, BrandComponentsQuery brandComponentsQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f37257a = interfaceC0087n;
            this.f37258b = brandComponentsQuery;
            this.f37259c = enumC81214a;
            this.f37260d = viewMetadata;
            this.f37261e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f37257a.mo242w(this.f37258b, this.f37259c, fetchStrategy, true, this.f37260d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f37257a.mo242w(this.f37258b, this.f37259c, this.f37261e, true, this.f37260d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30358b(md0.ContextInput r28, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r29, @org.jetbrains.annotations.NotNull final md0.UniversalProfileClientInfoInput r30, wz2.EnumC81214a r31, uz2.EnumC76865f r32, vz2.AbstractC78634e r33, boolean r34, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, java.lang.String r36, java.lang.String r37, @org.jetbrains.annotations.NotNull final bw1.InterfaceC7128b r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bw1.C7149w.m30358b(md0.u40, md0.qu4, md0.nt4, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, bw1.b, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m30359c(ContextInput contextInput, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, InterfaceC7128b interfaceC7128b, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m30358b(contextInput, universalProfileContextInput, universalProfileClientInfoInput, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, interfaceC7128b, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
