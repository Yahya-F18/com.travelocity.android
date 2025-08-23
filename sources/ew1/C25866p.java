package ew1;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import hm.UniversalProfileQuery;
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
import tw1.InterfaceC74303b;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_CommunicationPreferences.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008d\u0001\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lew1/b;", "actionHandler", "Ltw1/b;", "signInActionHandler", "b", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lew1/b;Ltw1/b;Landroidx/compose/runtime/a;III)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ew1.p */
/* loaded from: classes18.dex */
public final class C25866p {

    /* compiled from: QueryComponents_CommunicationPreferences.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.QueryComponents_CommunicationPreferencesKt$CommunicationPreferences$1$1", m123675f = "QueryComponents_CommunicationPreferences.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ew1.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f93671d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<UniversalProfileQuery.Data> f93672e;

        /* renamed from: f */
        public final /* synthetic */ UniversalProfileQuery f93673f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f93674g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f93675h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f93676i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<UniversalProfileQuery.Data> interfaceC0087n, UniversalProfileQuery universalProfileQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f93672e = interfaceC0087n;
            this.f93673f = universalProfileQuery;
            this.f93674g = enumC81214a;
            this.f93675h = enumC76865f;
            this.f93676i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f93672e, this.f93673f, this.f93674g, this.f93675h, this.f93676i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f93671d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f93672e.mo242w(this.f93673f, this.f93674g, this.f93675h, false, this.f93676i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.p$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends UniversalProfileQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<UniversalProfileQuery.Data>> f93677d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC25852b f93678e;

        /* renamed from: f */
        public final /* synthetic */ c f93679f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74303b f93680g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<UniversalProfileQuery.Data>> interfaceC53426d3, InterfaceC25852b interfaceC25852b, c cVar, InterfaceC74303b interfaceC74303b) {
            this.f93677d = interfaceC53426d3;
            this.f93678e = interfaceC25852b;
            this.f93679f = cVar;
            this.f93680g = interfaceC74303b;
        }

        /* renamed from: a */
        public final void m76671a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<UniversalProfileQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1796704950, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.CommunicationPreferences.<anonymous> (QueryComponents_CommunicationPreferences.kt:105)");
            }
            C25860j.m76634h(this.f93677d, this.f93678e, this.f93679f, this.f93680g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends UniversalProfileQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m76671a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_CommunicationPreferences.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"ew1/p$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.p$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<UniversalProfileQuery.Data> f93681a;

        /* renamed from: b */
        public final /* synthetic */ UniversalProfileQuery f93682b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f93683c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f93684d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f93685e;

        public c(InterfaceC0087n<UniversalProfileQuery.Data> interfaceC0087n, UniversalProfileQuery universalProfileQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f93681a = interfaceC0087n;
            this.f93682b = universalProfileQuery;
            this.f93683c = enumC81214a;
            this.f93684d = viewMetadata;
            this.f93685e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f93681a.mo242w(this.f93682b, this.f93683c, fetchStrategy, true, this.f93684d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f93681a.mo242w(this.f93682b, this.f93683c, this.f93685e, true, this.f93684d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0111  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76669b(md0.ContextInput r30, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r31, @org.jetbrains.annotations.NotNull final md0.UniversalProfileClientInfoInput r32, wz2.EnumC81214a r33, uz2.EnumC76865f r34, vz2.AbstractC78634e r35, boolean r36, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r37, java.lang.String r38, java.lang.String r39, @org.jetbrains.annotations.NotNull final ew1.InterfaceC25852b r40, final tw1.InterfaceC74303b r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1077
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ew1.C25866p.m76669b(md0.u40, md0.qu4, md0.nt4, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, ew1.b, tw1.b, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m76670c(ContextInput contextInput, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, InterfaceC25852b interfaceC25852b, InterfaceC74303b interfaceC74303b, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m76669b(contextInput, universalProfileContextInput, universalProfileClientInfoInput, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, interfaceC25852b, interfaceC74303b, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
