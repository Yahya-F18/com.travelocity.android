package eq2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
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
import l10.EGDSSearchPlaybackFragment;
import ma.AbstractC46506w0;
import md0.ContextInput;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import x10.LodgingSearchFormQuery;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_FocusedSearchCollapsedPlaybackQueryInternal.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÛ\u0001\u0010\u001d\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\b2\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/w23;", "propertySearchCriteriaInput", "", "", "features", "", "includeProductSelector", "Lmd0/zl2;", "pageLocation", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "useIcons", "Lkotlin/Function2;", "Ll10/v0;", "onDataReceived", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eq2.o */
/* loaded from: classes2.dex */
public final class C25466o {

    /* compiled from: QueryComponents_FocusedSearchCollapsedPlaybackQueryInternal.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.focusedsearchentry.playback.QueryComponents_FocusedSearchCollapsedPlaybackQueryInternalKt$FocusedSearchCollapsedPlaybackQueryInternal$1$1", m123675f = "QueryComponents_FocusedSearchCollapsedPlaybackQueryInternal.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eq2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f91841d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<LodgingSearchFormQuery.Data> f91842e;

        /* renamed from: f */
        public final /* synthetic */ LodgingSearchFormQuery f91843f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f91844g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f91845h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f91846i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<LodgingSearchFormQuery.Data> interfaceC0087n, LodgingSearchFormQuery lodgingSearchFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f91842e = interfaceC0087n;
            this.f91843f = lodgingSearchFormQuery;
            this.f91844g = enumC81214a;
            this.f91845h = enumC76865f;
            this.f91846i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f91842e, this.f91843f, this.f91844g, this.f91845h, this.f91846i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f91841d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f91842e.mo242w(this.f91843f, this.f91844g, this.f91845h, false, this.f91846i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_FocusedSearchCollapsedPlaybackQueryInternal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eq2.o$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingSearchFormQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<LodgingSearchFormQuery.Data>> f91847d;

        /* renamed from: e */
        public final /* synthetic */ boolean f91848e;

        /* renamed from: f */
        public final /* synthetic */ Function2<EGDSSearchPlaybackFragment, Boolean, Unit> f91849f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<LodgingSearchFormQuery.Data>> interfaceC53426d3, boolean z14, Function2<? super EGDSSearchPlaybackFragment, ? super Boolean, Unit> function2) {
            this.f91847d = interfaceC53426d3;
            this.f91848e = z14;
            this.f91849f = function2;
        }

        /* renamed from: a */
        public final void m75499a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<LodgingSearchFormQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1504380942, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.focusedsearchentry.playback.FocusedSearchCollapsedPlaybackQueryInternal.<anonymous> (QueryComponents_FocusedSearchCollapsedPlaybackQueryInternal.kt:96)");
            }
            C25454c.m75457b(this.f91847d, this.f91848e, this.f91849f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingSearchFormQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m75499a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75497b(md0.ContextInput r33, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r34, ma.AbstractC46506w0<? extends java.util.List<java.lang.String>> r35, ma.AbstractC46506w0<java.lang.Boolean> r36, ma.AbstractC46506w0<? extends md0.zl2> r37, wz2.EnumC81214a r38, uz2.EnumC76865f r39, vz2.AbstractC78634e r40, boolean r41, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, java.lang.String r43, java.lang.String r44, final boolean r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super l10.EGDSSearchPlaybackFragment, ? super java.lang.Boolean, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eq2.C25466o.m75497b(md0.u40, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m75498c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, boolean z15, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m75497b(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, z15, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
