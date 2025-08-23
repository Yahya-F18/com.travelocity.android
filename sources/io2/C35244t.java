package io2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.cars.utils.CarConstants;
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
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import p699wb.SduiInlineNotificationQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_RewardsInlineNotification.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¹\u0001\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170\u0015H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/zl2;", "pageLocation", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/af2;", "notificationLocation", "Lmd0/ef2;", "optionalContext", "Lma/w0;", "", "optionalPageId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "onLinkClick", "b", "(Lmd0/u40;Lmd0/zl2;Lmd0/xx1;Lmd0/af2;Lmd0/ef2;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: io2.t */
/* loaded from: classes2.dex */
public final class C35244t {

    /* compiled from: QueryComponents_RewardsInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.rewardsactivity.v2.components.QueryComponents_RewardsInlineNotificationKt$RewardsInlineNotification$1$1", m123675f = "QueryComponents_RewardsInlineNotification.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: io2.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f134554d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SduiInlineNotificationQuery.Data> f134555e;

        /* renamed from: f */
        public final /* synthetic */ SduiInlineNotificationQuery f134556f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f134557g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f134558h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f134559i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SduiInlineNotificationQuery.Data> interfaceC0087n, SduiInlineNotificationQuery sduiInlineNotificationQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f134555e = interfaceC0087n;
            this.f134556f = sduiInlineNotificationQuery;
            this.f134557g = enumC81214a;
            this.f134558h = enumC76865f;
            this.f134559i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f134555e, this.f134556f, this.f134557g, this.f134558h, this.f134559i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f134554d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f134555e.mo242w(this.f134556f, this.f134557g, this.f134558h, false, this.f134559i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_RewardsInlineNotification.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: io2.t$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SduiInlineNotificationQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<SduiInlineNotificationQuery.Data> f134560d;

        /* renamed from: e */
        public final /* synthetic */ c f134561e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f134562f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<SduiInlineNotificationQuery.Data> abstractC76863d, c cVar, Function1<? super String, Unit> function1) {
            this.f134560d = abstractC76863d;
            this.f134561e = cVar;
            this.f134562f = function1;
        }

        /* renamed from: a */
        public final void m105467a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<SduiInlineNotificationQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
            }
            if ((i14 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(164061894, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsInlineNotification.<anonymous> (QueryComponents_RewardsInlineNotification.kt:112)");
            }
            C35222l1.m105366t(this.f134560d, modifier, this.f134561e, this.f134562f, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SduiInlineNotificationQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m105467a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_RewardsInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"io2/t$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: io2.t$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SduiInlineNotificationQuery.Data> f134563a;

        /* renamed from: b */
        public final /* synthetic */ SduiInlineNotificationQuery f134564b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f134565c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f134566d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f134567e;

        public c(InterfaceC0087n<SduiInlineNotificationQuery.Data> interfaceC0087n, SduiInlineNotificationQuery sduiInlineNotificationQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f134563a = interfaceC0087n;
            this.f134564b = sduiInlineNotificationQuery;
            this.f134565c = enumC81214a;
            this.f134566d = viewMetadata;
            this.f134567e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f134563a.mo242w(this.f134564b, this.f134565c, fetchStrategy, true, this.f134566d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f134563a.mo242w(this.f134564b, this.f134565c, this.f134567e, true, this.f134566d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0134  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105465b(md0.ContextInput r35, @org.jetbrains.annotations.NotNull final md0.zl2 r36, @org.jetbrains.annotations.NotNull final md0.xx1 r37, @org.jetbrains.annotations.NotNull final md0.af2 r38, @org.jetbrains.annotations.NotNull final md0.NotificationOptionalContextInput r39, ma.AbstractC46506w0<java.lang.String> r40, wz2.EnumC81214a r41, uz2.EnumC76865f r42, vz2.AbstractC78634e r43, boolean r44, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, java.lang.String r46, java.lang.String r47, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io2.C35244t.m105465b(md0.u40, md0.zl2, md0.xx1, md0.af2, md0.ef2, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m105466c(ContextInput contextInput, zl2 zl2Var, xx1 xx1Var, af2 af2Var, NotificationOptionalContextInput notificationOptionalContextInput, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m105465b(contextInput, zl2Var, xx1Var, af2Var, notificationOptionalContextInput, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
