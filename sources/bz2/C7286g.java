package bz2;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import du3.C23268a;
import ge.EgdsToast;
import ix2.InterfaceC35731n;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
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
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p618te.VacMenuItemAction;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.VacAnalyticsFragment;
import vx2.C78531p;
import vx2.MenuData;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: SettingsMenuBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ab\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aJ\u0010\u0012\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aN\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"", "showMenu", "", "Lvx2/a0;", "menuDataList", "Lvx2/p;", "chatWindowStates", "Lkotlin/Function1;", "Lte/x3;", "Lkotlin/ParameterName;", "name", "action", "", "menuItemClicked", "Lkotlin/Function0;", "onSheetDismiss", "m", "(ZLjava/util/List;Lvx2/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "g", "(Ljava/util/List;Lvx2/p;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "item", "Landroidx/compose/ui/Modifier;", "modifier", "i", "(Lvx2/a0;Landroidx/compose/ui/Modifier;Lvx2/p;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bz2.g */
/* loaded from: classes2.dex */
public final class C7286g {

    /* compiled from: SettingsMenuBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.settingsmenu.SettingsMenuBottomSheetKt$SettingMenusBottomSheetView$1$1", m123675f = "SettingsMenuBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bz2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37845d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f37846e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f37847f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37846e = c2738f2;
            this.f37847f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f37846e, this.f37847f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f37845d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.f37846e.m10812l()) {
                this.f37847f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsMenuBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.settingsmenu.SettingsMenuBottomSheetKt$SettingMenusBottomSheetView$2$1", m123675f = "SettingsMenuBottomSheet.kt", m123676l = {56, 58}, m123677m = "invokeSuspend")
    /* renamed from: bz2.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37848d;

        /* renamed from: e */
        public final /* synthetic */ boolean f37849e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f37850f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f37849e = z14;
            this.f37850f = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f37849e, this.f37850f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        
            if (r5.m10814n(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        
            if (r5.m10810j(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f37848d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L38
            L1b:
                kotlin.ResultKt.m122984b(r5)
                boolean r5 = r4.f37849e
                if (r5 == 0) goto L2d
                androidx.compose.material.f2 r5 = r4.f37850f
                r4.f37848d = r3
                java.lang.Object r4 = r5.m10814n(r4)
                if (r4 != r0) goto L38
                goto L37
            L2d:
                androidx.compose.material.f2 r5 = r4.f37850f
                r4.f37848d = r2
                java.lang.Object r4 = r5.m10810j(r4)
                if (r4 != r0) goto L38
            L37:
                return r0
            L38:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: bz2.C7286g.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsMenuBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bz2.g$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<MenuData> f37851d;

        /* renamed from: e */
        public final /* synthetic */ C78531p f37852e;

        /* renamed from: f */
        public final /* synthetic */ Function1<VacMenuItemAction, Unit> f37853f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<MenuData> list, C78531p c78531p, Function1<? super VacMenuItemAction, Unit> function1) {
            this.f37851d = list;
            this.f37852e = c78531p;
            this.f37853f = function1;
        }

        /* renamed from: a */
        public final void m30702a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(990641988, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.settingsmenu.SettingMenusBottomSheetView.<anonymous> (SettingsMenuBottomSheet.kt:79)");
            }
            C7286g.m30693g(this.f37851d, this.f37852e, this.f37853f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m30702a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m30693g(@NotNull final List<MenuData> menuDataList, @NotNull C78531p chatWindowStates, @NotNull Function1<? super VacMenuItemAction, Unit> menuItemClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C78531p c78531p;
        final Function1<? super VacMenuItemAction, Unit> function1;
        Intrinsics.checkNotNullParameter(menuDataList, "menuDataList");
        Intrinsics.checkNotNullParameter(chatWindowStates, "chatWindowStates");
        Intrinsics.checkNotNullParameter(menuItemClicked, "menuItemClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1116819228);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(menuDataList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(chatWindowStates) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(menuItemClicked) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c78531p = chatWindowStates;
            function1 = menuItemClicked;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1116819228, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.settingsmenu.MenuContent (SettingsMenuBottomSheet.kt:90)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(516494552);
            Iterator<T> it = menuDataList.iterator();
            while (it.hasNext()) {
                m30695i((MenuData) it.next(), null, chatWindowStates, menuItemClicked, interfaceC3048aMo12172C, (i15 << 3) & 8064, 2);
            }
            c78531p = chatWindowStates;
            function1 = menuItemClicked;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bz2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7286g.m30694h(menuDataList, c78531p, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m30694h(List list, C78531p c78531p, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m30693g(list, c78531p, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30695i(@org.jetbrains.annotations.NotNull final vx2.MenuData r30, androidx.compose.p019ui.Modifier r31, @org.jetbrains.annotations.NotNull final vx2.C78531p r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p618te.VacMenuItemAction, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bz2.C7286g.m30695i(vx2.a0, androidx.compose.ui.Modifier, vx2.p, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m30696j(MenuData menuData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = menuData.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = menuData.getLabel();
        }
        C77035t.m241632d0(semantics, accessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m30697k(MenuData menuData, Modifier modifier, C78531p c78531p, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30695i(menuData, modifier, c78531p, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m30698l(C78531p c78531p, MenuData menuData, Function1 function1, InterfaceC35731n interfaceC35731n) {
        String toastText = menuData.getToastText();
        if (toastText == null) {
            toastText = "";
        }
        c78531p.m246540M(new EgdsToast(toastText));
        List<VacAnalyticsFragment> listM246440c = menuData.m246440c();
        if (listM246440c != null) {
            Iterator<T> it = listM246440c.iterator();
            while (it.hasNext()) {
                InterfaceC35731n.a.m106908c(interfaceC35731n, (VacAnalyticsFragment) it.next(), null, null, null, null, 30, null);
            }
        }
        function1.invoke(menuData.getAction());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m30699m(final boolean z14, final List<MenuData> list, @NotNull final C78531p chatWindowStates, @NotNull final Function1<? super VacMenuItemAction, Unit> menuItemClicked, @NotNull final Function0<Unit> onSheetDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C78531p c78531p;
        Function1<? super VacMenuItemAction, Unit> function1;
        Intrinsics.checkNotNullParameter(chatWindowStates, "chatWindowStates");
        Intrinsics.checkNotNullParameter(menuItemClicked, "menuItemClicked");
        Intrinsics.checkNotNullParameter(onSheetDismiss, "onSheetDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1686421121);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(chatWindowStates) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(menuItemClicked) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSheetDismiss) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c78531p = chatWindowStates;
            function1 = menuItemClicked;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1686421121, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.settingsmenu.SettingMenusBottomSheetView (SettingsMenuBottomSheet.kt:44)");
            }
            int i16 = i15;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, false, interfaceC3048aMo12172C, 6, 14);
            Boolean boolValueOf = Boolean.valueOf(c2738f2M10779j.m10812l());
            interfaceC3048aMo12172C.mo12271u(48305923);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j) | ((57344 & i16) == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c2738f2M10779j, onSheetDismiss, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            Boolean boolValueOf2 = Boolean.valueOf(z14);
            interfaceC3048aMo12172C.mo12271u(48309574);
            int i17 = i16 & 14;
            boolean zMo12203Q2 = (i17 == 4) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(z14, c2738f2M10779j, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf2, (Function2) objMo12199O2, interfaceC3048aMo12172C, i17);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(48321614);
                if (list == null) {
                    Toast.makeText((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), "Error while displaying the menu please try later", 0).show();
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bz2.a
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C7286g.m30700n(z14, list, chatWindowStates, menuItemClicked, onSheetDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                c78531p = chatWindowStates;
                function1 = menuItemClicked;
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(990641988, true, new c(list, c78531p, function1), interfaceC3048aMo12172C, 54)), null, c2738f2M10779j, false, false, false, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 24576 | (C2738f2.f14586e << 6), 106);
            } else {
                c78531p = chatWindowStates;
                function1 = menuItemClicked;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final C78531p c78531p2 = c78531p;
            final Function1<? super VacMenuItemAction, Unit> function12 = function1;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: bz2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7286g.m30701o(z14, list, c78531p2, function12, onSheetDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m30700n(boolean z14, List list, C78531p c78531p, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m30699m(z14, list, c78531p, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m30701o(boolean z14, List list, C78531p c78531p, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m30699m(z14, list, c78531p, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
