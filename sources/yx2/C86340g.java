package yx2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.common.C9064R;
import kotlin.C20482l0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p708wl.ChatbotConfigQuery;
import uz2.AbstractC76863d;
import xx2.C84340b;
import xx2.ChatBotLaunchData;

/* compiled from: ChatBotMessaging.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwl/a$d;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onLoadingDismiss", "k", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lwl/a$b;", "chatBotInfo", "m", "(Lwl/a$b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lxx2/a;", "g", "(Lxx2/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yx2.g */
/* loaded from: classes2.dex */
public final class C86340g {
    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: g */
    public static final void m270990g(@NotNull final ChatBotLaunchData chatBotInfo, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(chatBotInfo, "chatBotInfo");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1961338459);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(chatBotInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1961338459, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.initial.launch.ChatBotLaunchContainer (ChatBotMessaging.kt:71)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), "chatBotMessaging");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7571f(modifier, 0.0f, 1, null), "chatBotMessagingWebView");
            interfaceC3048aMo12172C.mo12271u(2141056713);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: yx2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86340g.m270992i(chatBotInfo, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2141071825);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: yx2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86340g.m270991h(chatBotInfo, (WebView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, modifierM15206a2, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yx2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86340g.m270993j(chatBotInfo, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m270991h(ChatBotLaunchData chatBotLaunchData, WebView update) {
        Intrinsics.checkNotNullParameter(update, "update");
        String url = chatBotLaunchData.getUrl();
        if (url != null) {
            update.loadUrl(url);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final WebView m270992i(ChatBotLaunchData chatBotLaunchData, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WebView webView = new WebView(context);
        webView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        String url = chatBotLaunchData.getUrl();
        if (url != null) {
            webView.loadUrl(url);
        }
        return webView;
    }

    /* renamed from: j */
    public static final Unit m270993j(ChatBotLaunchData chatBotLaunchData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270990g(chatBotLaunchData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m270994k(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ChatbotConfigQuery.Data>> state, Modifier modifier, @NotNull final Function0<Unit> onLoadingDismiss, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onLoadingDismiss, "onLoadingDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2045796682);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLoadingDismiss) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2045796682, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.initial.launch.ChatBotMessaging (ChatBotMessaging.kt:34)");
            }
            AbstractC76863d<ChatbotConfigQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1844195932);
                ChatbotConfigQuery.Data dataMo240752a = state.getValue().mo240752a();
                Unit unit = null;
                ChatbotConfigQuery.ChatbotConfig chatbotConfig = dataMo240752a != null ? dataMo240752a.getChatbotConfig() : null;
                if (chatbotConfig != null) {
                    m270996m(chatbotConfig, modifier3, onLoadingDismiss, interfaceC3048aMo12172C, i16 & 1008);
                    unit = Unit.f159932a;
                }
                if (unit == null) {
                    onLoadingDismiss.invoke();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(-1844001779);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Loading)) {
                    interfaceC3048aMo12172C.mo12271u(1464529140);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1843961293);
                C20482l0.m59713d(C71330i.m223057b(C9064R.string.one_moment_please, interfaceC3048aMo12172C, 0), onLoadingDismiss, new C3632f(false, false, false, 7, (DefaultConstructorMarker) null), interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 384, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yx2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86340g.m270995l(state, modifier2, onLoadingDismiss, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m270995l(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270994k(interfaceC53426d3, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m270996m(@NotNull final ChatbotConfigQuery.ChatbotConfig chatBotInfo, @NotNull final Modifier modifier, @NotNull final Function0<Unit> onLoadingDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(chatBotInfo, "chatBotInfo");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onLoadingDismiss, "onLoadingDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1348848007);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(chatBotInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLoadingDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1348848007, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.initial.launch.ChatBotMessagingInternal (ChatBotMessaging.kt:57)");
            }
            ChatBotLaunchData chatBotLaunchDataM265404b = C84340b.m265404b(chatBotInfo);
            if (!C84340b.m265403a(chatBotLaunchDataM265404b)) {
                onLoadingDismiss.invoke();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yx2.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C86340g.m270997n(chatBotInfo, modifier, onLoadingDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m270990g(chatBotLaunchDataM265404b, modifier, interfaceC3048aMo12172C, i15 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: yx2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86340g.m270998o(chatBotInfo, modifier, onLoadingDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m270997n(ChatbotConfigQuery.ChatbotConfig chatbotConfig, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270996m(chatbotConfig, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m270998o(ChatbotConfigQuery.ChatbotConfig chatbotConfig, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270996m(chatbotConfig, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
