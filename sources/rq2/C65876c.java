package rq2;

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
import l20.SocialShareActionQuery;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ShareDestinationContextInput;
import md0.sk3;
import md0.xx1;
import md0.y93;
import sq2.SocialShareActionBottomSheetExtraData;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_SocialShareActionBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aß\u0001\u0010!\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001eH\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/v93;", "destinationContext", "Lmd0/u40;", "context", "Lmd0/sk3;", "strategy", "Lma/w0;", "", "optionalPageId", "referrerUrl", "Lmd0/y93;", "shareType", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Lsq2/e;", "extraData", "Lkotlin/Function0;", "onShareSheetOpened", "onModalDismissed", "b", "(Lmd0/xx1;Lmd0/v93;Lmd0/u40;Lmd0/sk3;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lsq2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rq2.c */
/* loaded from: classes2.dex */
public final class C65876c {

    /* compiled from: QueryComponents_SocialShareActionBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.sheet.ui.QueryComponents_SocialShareActionBottomSheetKt$SocialShareActionBottomSheet$1$1", m123675f = "QueryComponents_SocialShareActionBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rq2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f264580d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SocialShareActionQuery.Data> f264581e;

        /* renamed from: f */
        public final /* synthetic */ SocialShareActionQuery f264582f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f264583g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f264584h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f264585i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SocialShareActionQuery.Data> interfaceC0087n, SocialShareActionQuery c42778a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f264581e = interfaceC0087n;
            this.f264582f = c42778a;
            this.f264583g = enumC81214a;
            this.f264584h = enumC76865f;
            this.f264585i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f264581e, this.f264582f, this.f264583g, this.f264584h, this.f264585i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f264580d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f264581e.mo242w(this.f264582f, this.f264583g, this.f264584h, false, this.f264585i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_SocialShareActionBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rq2.c$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SocialShareActionQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<SocialShareActionQuery.Data>> f264586d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f264587e;

        /* renamed from: f */
        public final /* synthetic */ ShareDestinationContextInput f264588f;

        /* renamed from: g */
        public final /* synthetic */ sk3 f264589g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<String> f264590h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC46506w0<String> f264591i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC46506w0<y93> f264592j;

        /* renamed from: k */
        public final /* synthetic */ SocialShareActionBottomSheetExtraData f264593k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f264594l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f264595m;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<SocialShareActionQuery.Data>> interfaceC53426d3, xx1 xx1Var, ShareDestinationContextInput shareDestinationContextInput, sk3 sk3Var, AbstractC46506w0<String> abstractC46506w0, AbstractC46506w0<String> abstractC46506w02, AbstractC46506w0<? extends y93> abstractC46506w03, SocialShareActionBottomSheetExtraData socialShareActionBottomSheetExtraData, Function0<Unit> function0, Function0<Unit> function02) {
            this.f264586d = interfaceC53426d3;
            this.f264587e = xx1Var;
            this.f264588f = shareDestinationContextInput;
            this.f264589g = sk3Var;
            this.f264590h = abstractC46506w0;
            this.f264591i = abstractC46506w02;
            this.f264592j = abstractC46506w03;
            this.f264593k = socialShareActionBottomSheetExtraData;
            this.f264594l = function0;
            this.f264595m = function02;
        }

        /* renamed from: a */
        public final void m206785a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<SocialShareActionQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1709693260, i14, -1, "com.eg.shareduicomponents.share.sheet.ui.SocialShareActionBottomSheet.<anonymous> (QueryComponents_SocialShareActionBottomSheet.kt:100)");
            }
            C65888o.m206787B(this.f264586d, this.f264587e, this.f264588f, this.f264589g, this.f264590h, this.f264591i, this.f264592j, this.f264593k, this.f264594l, this.f264595m, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SocialShareActionQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m206785a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m206783b(@org.jetbrains.annotations.NotNull final md0.xx1 r33, @org.jetbrains.annotations.NotNull final md0.ShareDestinationContextInput r34, md0.ContextInput r35, @org.jetbrains.annotations.NotNull final md0.sk3 r36, ma.AbstractC46506w0<java.lang.String> r37, ma.AbstractC46506w0<java.lang.String> r38, ma.AbstractC46506w0<? extends md0.y93> r39, wz2.EnumC81214a r40, uz2.EnumC76865f r41, vz2.AbstractC78634e r42, boolean r43, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, java.lang.String r45, java.lang.String r46, final sq2.SocialShareActionBottomSheetExtraData r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rq2.C65876c.m206783b(md0.xx1, md0.v93, md0.u40, md0.sk3, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, sq2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m206784c(xx1 xx1Var, ShareDestinationContextInput shareDestinationContextInput, ContextInput contextInput, sk3 sk3Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, SocialShareActionBottomSheetExtraData socialShareActionBottomSheetExtraData, Function0 function0, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m206783b(xx1Var, shareDestinationContextInput, contextInput, sk3Var, abstractC46506w0, abstractC46506w02, abstractC46506w03, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, socialShareActionBottomSheetExtraData, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
