package m92;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.C24391q;
import kotlin.C24396v;
import kotlin.C53512x1;
import kotlin.C90404e;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p324iu.InsurtechDialogQuery;
import p658v0.C76975c;
import p92.C59779a;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechQueryDialog.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aG\u0010\u0016\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0013H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"", "dialogId", "Lmd0/u40;", "context", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lp92/a;", "insurtechViewModel", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lmd0/u40;Lvz2/e;Lwz2/a;Luz2/f;Lp92/a;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Liu/a$b;", "state", "Lkotlin/Function0;", "onCloseClicked", "onRefreshClicked", "g", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lp92/a;Landroidx/compose/runtime/a;I)V", "data", "l", "(Liu/a$b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m92.d0 */
/* loaded from: classes19.dex */
public final class C46434d0 {

    /* compiled from: InsurtechQueryDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechQueryDialogKt$InsurtechQueryDialog$1$1", m123675f = "InsurtechQueryDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: m92.d0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f186220d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f186221e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0087n<InsurtechDialogQuery.Data> f186222f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechDialogQuery f186223g;

        /* renamed from: h */
        public final /* synthetic */ EnumC81214a f186224h;

        /* renamed from: i */
        public final /* synthetic */ EnumC76865f f186225i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC0087n<InsurtechDialogQuery.Data> interfaceC0087n, InsurtechDialogQuery insurtechDialogQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f186221e = interfaceC53426d3;
            this.f186222f = interfaceC0087n;
            this.f186223g = insurtechDialogQuery;
            this.f186224h = enumC81214a;
            this.f186225i = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f186221e, this.f186222f, this.f186223g, this.f186224h, this.f186225i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f186220d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f186221e.getValue().booleanValue()) {
                this.f186222f.mo241L2(this.f186223g, this.f186224h, this.f186225i, false);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechQueryDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m92.d0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<InsurtechDialogQuery.Data>> f186226d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f186227e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f186228f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<InsurtechDialogQuery.Data>> interfaceC53426d3, Function0<Unit> function0, Function0<Unit> function02) {
            this.f186226d = interfaceC53426d3;
            this.f186227e = function0;
            this.f186228f = function02;
        }

        /* renamed from: a */
        public final void m146254a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1626927760, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechQueryDialog.<anonymous> (InsurtechQueryDialog.kt:68)");
            }
            AbstractC76863d<InsurtechDialogQuery.Data> value = this.f186226d.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-1496607574);
                C46434d0.m146251l(this.f186226d.getValue().mo240752a(), this.f186227e, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(-1496420830);
                C90404e.m72057d(this.f186228f, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1496208914);
                C24396v.m72107k(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m146254a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0131  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146245f(@org.jetbrains.annotations.NotNull final java.lang.String r22, md0.ContextInput r23, vz2.AbstractC78634e r24, @org.jetbrains.annotations.NotNull wz2.EnumC81214a r25, @org.jetbrains.annotations.NotNull final uz2.EnumC76865f r26, @org.jetbrains.annotations.NotNull final p92.C59779a r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m92.C46434d0.m146245f(java.lang.String, md0.u40, vz2.e, wz2.a, uz2.f, p92.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final void m146246g(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<InsurtechDialogQuery.Data>> state, @NotNull final Function0<Unit> onCloseClicked, @NotNull final Function0<Unit> onRefreshClicked, @NotNull final C59779a insurtechViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InsurtechDialogQuery.InsurtechDialog insurtechDialog;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        Intrinsics.checkNotNullParameter(onRefreshClicked, "onRefreshClicked");
        Intrinsics.checkNotNullParameter(insurtechViewModel, "insurtechViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1687855476);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseClicked) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRefreshClicked) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechViewModel) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1687855476, i15, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechQueryDialog (InsurtechQueryDialog.kt:62)");
            }
            InsurtechDialogQuery.Data dataMo240752a = state.getValue().mo240752a();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46448q.m146259A((dataMo240752a == null || (insurtechDialog = dataMo240752a.getInsurtechDialog()) == null) ? null : insurtechDialog.getInsurtechDialog(), insurtechViewModel, null, null, null, null, null, false, null, null, null, false, null, C76975c.m241308e(-1626927760, true, new b(state, onCloseClicked, onRefreshClicked), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i15 >> 6) & 112, 3072, 8188);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m92.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46434d0.m146250k(state, onCloseClicked, onRefreshClicked, insurtechViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m146247h(C59779a c59779a) {
        c59779a.m186882o3();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m146248i(InterfaceC0087n interfaceC0087n, InsurtechDialogQuery insurtechDialogQuery, EnumC81214a enumC81214a) {
        InterfaceC0087n.a.m243a(interfaceC0087n, insurtechDialogQuery, enumC81214a, EnumC76865f.f311915g, false, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m146249j(String str, ContextInput contextInput, AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f, C59779a c59779a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m146245f(str, contextInput, abstractC78634e, enumC81214a, enumC76865f, c59779a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m146250k(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, C59779a c59779a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m146246g(interfaceC53426d3, function0, function02, c59779a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m146251l(final InsurtechDialogQuery.Data data, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1547087313);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1547087313, i15, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechQueryDialogContent (InsurtechQueryDialog.kt:95)");
            }
            if ((data != null ? C46454w.f186395a.m146327a(data) : null) == EnumC46455x.f186396e) {
                C24391q.m72063C(data, function0, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m92.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46434d0.m146252m(data, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m146252m(InsurtechDialogQuery.Data data, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m146251l(data, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
