package com.expedia.communications.util;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import as1.AbstractC5359b;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import cs1.EnumC20611u;
import db3.C21574e;
import gs1.ConversationTopBarDto;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qs1.InterfaceC63011t;
import sb3.AbstractC68185j;
import tp3.C73923a;

/* compiled from: GenericUtil.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a2\u0010\r\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\"\u0010\u0017\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e²\u0006'\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lgs1/a;", "", "toJSON", "(Lgs1/a;)Ljava/lang/String;", "toConversationTopBarDto", "(Ljava/lang/String;)Lgs1/a;", "Lkotlin/Function1;", "Landroidx/lifecycle/q$a;", "Lkotlin/ParameterName;", "name", "event", "", "onEvent", "OnLifecycleEvent", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "GenericLoadingState", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;", "Lcs1/u;", "toInboxTabType", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;)Lcs1/u;", "Lcom/google/gson/e;", "kotlin.jvm.PlatformType", "defaultGson", "Lcom/google/gson/e;", "getDefaultGson", "()Lcom/google/gson/e;", "eventHandler", "Landroidx/lifecycle/x;", "lifecycleOwner", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class GenericUtilKt {
    private static final C19427e defaultGson = new C19428f().m53937e(AbstractC5359b.class, new AnalyticsTypeJsonAdapter()).m53937e(InterfaceC63011t.class, new GroupChatActionTypeModelJsonAdapter()).m53935c();

    /* compiled from: GenericUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CommunicationCenterDeepLink.Tab.values().length];
            try {
                iArr[CommunicationCenterDeepLink.Tab.Notifications.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CommunicationCenterDeepLink.Tab.Messages.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void GenericLoadingState(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-728993921);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-728993921, i14, -1, "com.expedia.communications.util.GenericLoadingState (GenericUtil.kt:163)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C21574e.f74567a.m63399a(interfaceC3048aMo12172C, C21574e.f74568b).m11277c(), null, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18422e0.m45866b(AbstractC68185j.c.f272777i, null, null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.communications.util.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GenericUtilKt.GenericLoadingState$lambda$8(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenericLoadingState$lambda$8(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        GenericLoadingState(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void OnLifecycleEvent(@NotNull final Function1<? super AbstractC4126q.a, Unit> onEvent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1272920987);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onEvent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1272920987, i15, -1, "com.expedia.communications.util.OnLifecycleEvent (GenericUtil.kt:145)");
            }
            final InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(onEvent, interfaceC3048aMo12172C, i15 & 14);
            final InterfaceC53426d3 interfaceC53426d3M167631r2 = C53493s2.m167631r(interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()), interfaceC3048aMo12172C, 0);
            InterfaceC4149x interfaceC4149xOnLifecycleEvent$lambda$1 = OnLifecycleEvent$lambda$1(interfaceC53426d3M167631r2);
            interfaceC3048aMo12172C.mo12271u(-567369787);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r2) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.communications.util.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GenericUtilKt.OnLifecycleEvent$lambda$5$lambda$4(interfaceC53426d3M167631r2, interfaceC53426d3M167631r, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(interfaceC4149xOnLifecycleEvent$lambda$1, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.communications.util.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GenericUtilKt.OnLifecycleEvent$lambda$6(onEvent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Function1<AbstractC4126q.a, Unit> OnLifecycleEvent$lambda$0(InterfaceC53426d3<? extends Function1<? super AbstractC4126q.a, Unit>> interfaceC53426d3) {
        return (Function1) interfaceC53426d3.getValue();
    }

    private static final InterfaceC4149x OnLifecycleEvent$lambda$1(InterfaceC53426d3<? extends InterfaceC4149x> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 OnLifecycleEvent$lambda$5$lambda$4(InterfaceC53426d3 interfaceC53426d3, final InterfaceC53426d3 interfaceC53426d32, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final AbstractC4126q lifecycle = OnLifecycleEvent$lambda$1(interfaceC53426d3).getLifecycle();
        final InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: com.expedia.communications.util.b
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                GenericUtilKt.OnLifecycleEvent$lambda$5$lambda$4$lambda$2(interfaceC53426d32, interfaceC4149x, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new InterfaceC53418c0() { // from class: com.expedia.communications.util.GenericUtilKt$OnLifecycleEvent$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                lifecycle.mo18746d(interfaceC4139u);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OnLifecycleEvent$lambda$5$lambda$4$lambda$2(InterfaceC53426d3 interfaceC53426d3, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        OnLifecycleEvent$lambda$0(interfaceC53426d3).invoke(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnLifecycleEvent$lambda$6(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        OnLifecycleEvent(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final C19427e getDefaultGson() {
        return defaultGson;
    }

    public static final ConversationTopBarDto toConversationTopBarDto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return (ConversationTopBarDto) defaultGson.m53907m(str, new C73923a<ConversationTopBarDto>() { // from class: com.expedia.communications.util.GenericUtilKt$toConversationTopBarDto$type$1
            }.getType());
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public static final EnumC20611u toInboxTabType(@NotNull CommunicationCenterDeepLink.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[tab.ordinal()];
        if (i14 == 1) {
            return EnumC20611u.f71112d;
        }
        if (i14 == 2) {
            return EnumC20611u.f71113e;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final String toJSON(@NotNull ConversationTopBarDto conversationTopBarDto) {
        Intrinsics.checkNotNullParameter(conversationTopBarDto, "<this>");
        String strM53917x = defaultGson.m53917x(conversationTopBarDto);
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        return strM53917x;
    }
}
