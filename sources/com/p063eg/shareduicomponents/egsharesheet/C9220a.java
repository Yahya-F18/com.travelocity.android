package com.p063eg.shareduicomponents.egsharesheet;

import a12.C0111e;
import a12.EnumC0110d;
import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.result.ActivityResult;
import b12.C5856a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.egsharesheet.C9220a;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C7360d;
import kotlin.C90397m;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p163d.C21024h;
import p396l2.C42759h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z02.C86435a;

/* compiled from: EGShareSheet.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lb12/a;", "productData", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "Lkotlin/Function0;", "", "onDismiss", PhoneLaunchActivity.TAG, "(Lb12/a;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/g2;", "previousState", "eg-share-sheet_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.egsharesheet.a */
/* loaded from: classes19.dex */
public final class C9220a {

    /* compiled from: EGShareSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.egsharesheet.EGShareSheetKt$EGShareSheet$2$1", m123675f = "EGShareSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.egsharesheet.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45346d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f45347e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f45348f;

        /* renamed from: g */
        public final /* synthetic */ C86435a f45349g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<EnumC2743g2> f45350h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Function0<Unit> function0, C86435a c86435a, InterfaceC53449i1<EnumC2743g2> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f45347e = c2738f2;
            this.f45348f = function0;
            this.f45349g = c86435a;
            this.f45350h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f45347e, this.f45348f, this.f45349g, this.f45350h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f45346d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EnumC2743g2 enumC2743g2M36246k = C9220a.m36246k(this.f45350h);
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Hidden;
            if (enumC2743g2M36246k != enumC2743g2 && this.f45347e.m10805e() == enumC2743g2) {
                this.f45348f.invoke();
            } else if (C9220a.m36246k(this.f45350h) == enumC2743g2 && this.f45347e.m10805e() != enumC2743g2) {
                this.f45349g.m271218d(this.f45347e.m10805e());
            }
            C9220a.m36247l(this.f45350h, this.f45347e.m10805e());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGShareSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.egsharesheet.EGShareSheetKt$EGShareSheet$3$1$1", m123675f = "EGShareSheet.kt", m123676l = {82}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.egsharesheet.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45351d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f45352e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f45352e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f45352e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f45351d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f45352e;
                this.f45351d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGShareSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.egsharesheet.EGShareSheetKt$EGShareSheet$style$1$1$1", m123675f = "EGShareSheet.kt", m123676l = {92}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.egsharesheet.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45353d;

        /* renamed from: e */
        public final /* synthetic */ C86435a f45354e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f45355f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C86435a c86435a, C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f45354e = c86435a;
            this.f45355f = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f45354e, this.f45355f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f45353d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f45354e.m271217c();
                C2738f2 c2738f2 = this.f45355f;
                this.f45353d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGShareSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.egsharesheet.a$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C5856a f45356d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f45357e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f45358f;

        /* renamed from: g */
        public final /* synthetic */ Context f45359g;

        /* renamed from: h */
        public final /* synthetic */ C21024h<Intent, ActivityResult> f45360h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3438a1 f45361i;

        /* renamed from: j */
        public final /* synthetic */ C86435a f45362j;

        /* compiled from: EGShareSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.egsharesheet.EGShareSheetKt$EGShareSheet$style$2$1$1$1$1", m123675f = "EGShareSheet.kt", m123676l = {112}, m123677m = "invokeSuspend")
        /* renamed from: com.eg.shareduicomponents.egsharesheet.a$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f45363d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f45364e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f45364e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f45364e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f45363d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f45364e;
                    this.f45363d = 1;
                    if (c2738f2.m10810j(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public d(C5856a c5856a, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Context context, C21024h<Intent, ActivityResult> c21024h, InterfaceC3438a1 interfaceC3438a1, C86435a c86435a) {
            this.f45356d = c5856a;
            this.f45357e = interfaceC84103o0;
            this.f45358f = c2738f2;
            this.f45359g = context;
            this.f45360h = c21024h;
            this.f45361i = interfaceC3438a1;
            this.f45362j = c86435a;
        }

        /* renamed from: h */
        public static final Unit m36252h(InterfaceC84103o0 interfaceC84103o0, C5856a c5856a, Context context, C21024h c21024h, InterfaceC3438a1 interfaceC3438a1, C86435a c86435a, C2738f2 c2738f2, EnumC0110d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
            C0111e.m331f(it, c5856a, context, c21024h, interfaceC3438a1);
            c86435a.m271216b(it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m36253g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1263091939, i14, -1, "com.eg.shareduicomponents.egsharesheet.EGShareSheet.<anonymous> (EGShareSheet.kt:95)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C1882e.m6778d(companion, C18516a.f60310a.m47149Po(interfaceC3048a, C18516a.f60311b), null, 2, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7352o(modifierM6667f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 4, null), 0.0f, 0.0f, 0.0f, C42759h.m134762p(c18518c.m48152F5(interfaceC3048a, i15) + c18518c.m48517z5(interfaceC3048a, i15)), 7, null);
            final C5856a c5856a = this.f45356d;
            final InterfaceC84103o0 interfaceC84103o0 = this.f45357e;
            final C2738f2 c2738f2 = this.f45358f;
            final Context context = this.f45359g;
            final C21024h<Intent, ActivityResult> c21024h = this.f45360h;
            final InterfaceC3438a1 interfaceC3438a1 = this.f45361i;
            final C86435a c86435a = this.f45362j;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C7360d.m31001b(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 11, null), c5856a, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(-1680878593);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(c2738f2) | interfaceC3048a.mo12203Q(c5856a) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(c21024h) | interfaceC3048a.mo12203Q(interfaceC3438a1) | interfaceC3048a.mo12203Q(c86435a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function1() { // from class: y02.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C9220a.d.m36252h(interfaceC84103o0, c5856a, context, c21024h, interfaceC3438a1, c86435a, c2738f2, (EnumC0110d) obj2);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048a.mo12262r();
            C90397m.m31031b((Function1) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36253g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b7  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36241f(@org.jetbrains.annotations.NotNull final b12.C5856a r31, androidx.compose.material.C2738f2 r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.egsharesheet.C9220a.m36241f(b12.a, androidx.compose.material.f2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m36242g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m36243h(InterfaceC84103o0 interfaceC84103o0, C86435a c86435a, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new c(c86435a, c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m36244i(C5856a c5856a, C2738f2 c2738f2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36241f(c5856a, c2738f2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m36245j(ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final EnumC2743g2 m36246k(InterfaceC53449i1<EnumC2743g2> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: l */
    public static final void m36247l(InterfaceC53449i1<EnumC2743g2> interfaceC53449i1, EnumC2743g2 enumC2743g2) {
        interfaceC53449i1.setValue(enumC2743g2);
    }

    /* renamed from: m */
    public static final Unit m36248m(C86435a c86435a, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        c86435a.m271217c();
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, null), 3, null);
        return Unit.f159932a;
    }
}
