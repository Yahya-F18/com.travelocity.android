package l62;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import oz2.InterfaceC59117a;
import xv3.InterfaceC84103o0;

/* compiled from: OneClickFareUpgradeCard.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/layout/f1;", "paddingValues", "Ll62/w;", "oneClickFareUpgradeDataHelper", "", "tripType", "Ll62/k1;", "viewModel", "", "b", "(Landroidx/compose/foundation/layout/f1;Ll62/w;Ljava/lang/String;Ll62/k1;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l62.t */
/* loaded from: classes19.dex */
public final class C43136t {

    /* compiled from: OneClickFareUpgradeCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeCardKt$OneClickFareUpgradeCard$1$1", m123675f = "OneClickFareUpgradeCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l62.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172042d;

        /* renamed from: e */
        public final /* synthetic */ OneClickFareUpgradeDataHelper f172043e;

        /* renamed from: f */
        public final /* synthetic */ C43117k1 f172044f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC59117a f172045g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, C43117k1 c43117k1, InterfaceC59117a interfaceC59117a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f172043e = oneClickFareUpgradeDataHelper;
            this.f172044f = c43117k1;
            this.f172045g = interfaceC59117a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f172043e, this.f172044f, this.f172045g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f172042d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper = this.f172043e;
            this.f172044f.m135903S3(this.f172045g.mo184982c(), oneClickFareUpgradeDataHelper.getContextInput(), oneClickFareUpgradeDataHelper.m136023p(), oneClickFareUpgradeDataHelper.m136016i(), oneClickFareUpgradeDataHelper.m136017j(), oneClickFareUpgradeDataHelper.m136018k(), oneClickFareUpgradeDataHelper.m136025r(), oneClickFareUpgradeDataHelper.m136019l(), oneClickFareUpgradeDataHelper.getRaaoFareUpgrade(), oneClickFareUpgradeDataHelper.getIsFlightDetailsSheetEnabled(), oneClickFareUpgradeDataHelper.m136026s());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135948b(androidx.compose.foundation.layout.InterfaceC2006f1 r23, @org.jetbrains.annotations.NotNull final l62.OneClickFareUpgradeDataHelper r24, java.lang.String r25, l62.C43117k1 r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43136t.m135948b(androidx.compose.foundation.layout.f1, l62.w, java.lang.String, l62.k1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m135949c(InterfaceC2006f1 interfaceC2006f1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, String str, C43117k1 c43117k1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135948b(interfaceC2006f1, oneClickFareUpgradeDataHelper, str, c43117k1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
