package m62;

import android.content.res.Resources;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import e52.C24064h;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cx0;
import p415lq.ClientActionFragment;
import p415lq.InsuranceCriteriaFragment;
import p415lq.PriceMatchPromiseContentSection;
import p415lq.PriceMatchPromiseHeadingSection;
import p415lq.PriceMatchPromiseToggleCard;
import p760y0.SnapshotStateMap;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: PriceMatchPromiseToggleableCard.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a{\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Llq/jh;", "heading", "Llq/dh;", "content", "Le52/h;", "actionHandler", "Ly0/x;", "", "", "dialogState", "Lkotlin/Function2;", "Llq/j;", "", "onToggleStatusChanged", "", "Llq/nh$c;", "onDisplayAnalytics", "Lmd0/cx0;", "fareState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Llq/jh;Llq/dh;Le52/h;Ly0/x;Lkotlin/jvm/functions/Function2;Ljava/util/List;Lmd0/cx0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m62.e */
/* loaded from: classes19.dex */
public final class C46337e {

    /* compiled from: PriceMatchPromiseToggleableCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.pdrp.PriceMatchPromiseToggleableCardKt$PriceMatchPromiseToggleableCard$1$1", m123675f = "PriceMatchPromiseToggleableCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: m62.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f185796d;

        /* renamed from: e */
        public final /* synthetic */ List<PriceMatchPromiseToggleCard.OnDisplayAnalytic> f185797e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f185798f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<PriceMatchPromiseToggleCard.OnDisplayAnalytic> list, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f185797e = list;
            this.f185798f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f185797e, this.f185798f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f185796d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<PriceMatchPromiseToggleCard.OnDisplayAnalytic> list = this.f185797e;
            if (list != null) {
                InterfaceC74590v interfaceC74590v = this.f185798f;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((PriceMatchPromiseToggleCard.OnDisplayAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m145971c(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final p415lq.PriceMatchPromiseHeadingSection r21, @org.jetbrains.annotations.NotNull final p415lq.PriceMatchPromiseContentSection r22, @org.jetbrains.annotations.NotNull final e52.C24064h r23, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, kotlin.Unit> r25, java.util.List<p415lq.PriceMatchPromiseToggleCard.OnDisplayAnalytic> r26, md0.cx0 r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m62.C46337e.m145971c(androidx.compose.ui.Modifier, lq.jh, lq.dh, e52.h, y0.x, kotlin.jvm.functions.Function2, java.util.List, md0.cx0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m145972d(View view, Function2 function2, boolean z14, ClientActionFragment actionFragment) {
        Intrinsics.checkNotNullParameter(actionFragment, "actionFragment");
        if (z14) {
            InsuranceCriteriaFragment insuranceCriteriaFragment = actionFragment.getInsuranceCriteriaFragment();
            view.announceForAccessibility(insuranceCriteriaFragment != null ? insuranceCriteriaFragment.getCheckedAccessibilityAnnouncement() : null);
        } else {
            InsuranceCriteriaFragment insuranceCriteriaFragment2 = actionFragment.getInsuranceCriteriaFragment();
            view.announceForAccessibility(insuranceCriteriaFragment2 != null ? insuranceCriteriaFragment2.getUncheckedAccessibilityAnnouncement() : null);
        }
        function2.invoke(Boolean.valueOf(z14), actionFragment);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m145973e(Modifier modifier, PriceMatchPromiseHeadingSection priceMatchPromiseHeadingSection, PriceMatchPromiseContentSection priceMatchPromiseContentSection, C24064h c24064h, SnapshotStateMap snapshotStateMap, Function2 function2, List list, cx0 cx0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m145971c(modifier, priceMatchPromiseHeadingSection, priceMatchPromiseContentSection, c24064h, snapshotStateMap, function2, list, cx0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
