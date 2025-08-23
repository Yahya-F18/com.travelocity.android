package kotlin;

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
import ma.AbstractC46506w0;
import md0.ContextInput;
import p484on.WishlistWizardTypeaheadQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_TypeaheadComponentBlock.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0091\u0001\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/v;", "activitySearchCriteria", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lon/a$c;", "onSuccess", "b", "(Lmd0/u40;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iz1.f */
/* loaded from: classes18.dex */
public final class C35815f {

    /* compiled from: QueryComponents_TypeaheadComponentBlock.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.wishlist.wizard.QueryComponents_TypeaheadComponentBlockKt$TypeaheadComponentBlock$1$1", m123675f = "QueryComponents_TypeaheadComponentBlock.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iz1.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f137065d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<WishlistWizardTypeaheadQuery.Data> f137066e;

        /* renamed from: f */
        public final /* synthetic */ WishlistWizardTypeaheadQuery f137067f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f137068g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f137069h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f137070i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<WishlistWizardTypeaheadQuery.Data> interfaceC0087n, WishlistWizardTypeaheadQuery wishlistWizardTypeaheadQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f137066e = interfaceC0087n;
            this.f137067f = wishlistWizardTypeaheadQuery;
            this.f137068g = enumC81214a;
            this.f137069h = enumC76865f;
            this.f137070i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f137066e, this.f137067f, this.f137068g, this.f137069h, this.f137070i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f137065d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f137066e.mo242w(this.f137067f, this.f137068g, this.f137069h, false, this.f137070i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_TypeaheadComponentBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iz1.f$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends WishlistWizardTypeaheadQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<WishlistWizardTypeaheadQuery.Data>> f137071d;

        /* renamed from: e */
        public final /* synthetic */ Function3<WishlistWizardTypeaheadQuery.Data, InterfaceC3048a, Integer, Unit> f137072e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<WishlistWizardTypeaheadQuery.Data>> interfaceC53426d3, Function3<? super WishlistWizardTypeaheadQuery.Data, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f137071d = interfaceC53426d3;
            this.f137072e = function3;
        }

        /* renamed from: a */
        public final void m107072a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<WishlistWizardTypeaheadQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(675221644, i14, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.TypeaheadComponentBlock.<anonymous> (QueryComponents_TypeaheadComponentBlock.kt:89)");
            }
            C35820h0.m107074B(this.f137071d, this.f137072e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends WishlistWizardTypeaheadQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m107072a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0108  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107070b(md0.ContextInput r24, ma.AbstractC46506w0<md0.ActivitiySearchCriteriaInput> r25, wz2.EnumC81214a r26, uz2.EnumC76865f r27, vz2.AbstractC78634e r28, boolean r29, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, java.lang.String r31, java.lang.String r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super p484on.WishlistWizardTypeaheadQuery.Data, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C35815f.m107070b(md0.u40, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m107071c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Function3 function32, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m107070b(contextInput, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, function32, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
