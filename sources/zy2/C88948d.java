package zy2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import du3.C23268a;
import ge.EgdsSpannableText;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ky2.C42429i1;
import ma.AbstractC46506w0;
import md0.GraphQLPairInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlMessageLoaderFragment;
import sb3.AbstractC68185j;
import xv3.InterfaceC84103o0;

/* compiled from: ShowMessageLoader.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aW\u0010\f\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022 \u0010\n\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006\u0012\u0004\u0012\u00020\t0\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0012\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002 \u0010\n\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006\u0012\u0004\u0012\u00020\t0\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lte/y8;", "messageLoader", "Ln0/i1;", "", "showHistoryRetryIcon", "Lkotlin/Function1;", "Lma/w0;", "", "Lmd0/df1;", "", "getPaginatedChatHistory", "shouldFetchPaginatedHistory", PhoneLaunchActivity.TAG, "(Lte/y8;Ln0/i1;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "", "loadingText", "d", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "j", "(Lte/y8;Lkotlin/jvm/functions/Function1;)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zy2.d */
/* loaded from: classes2.dex */
public final class C88948d {

    /* compiled from: ShowMessageLoader.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.loadmore.ShowMessageLoaderKt$ShowMessageLoader$1$1$1", m123675f = "ShowMessageLoader.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zy2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f367836d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f367837e;

        /* renamed from: f */
        public final /* synthetic */ VirtualAgentControlMessageLoaderFragment f367838f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC46506w0<? extends List<GraphQLPairInput>>, Unit> f367839g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, VirtualAgentControlMessageLoaderFragment virtualAgentControlMessageLoaderFragment, Function1<? super AbstractC46506w0<? extends List<GraphQLPairInput>>, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f367837e = interfaceC53449i1;
            this.f367838f = virtualAgentControlMessageLoaderFragment;
            this.f367839g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f367837e, this.f367838f, this.f367839g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f367836d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f367837e.getValue().booleanValue()) {
                C88948d.m279479j(this.f367838f, this.f367839g);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m279473d(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2031822316);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2031822316, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.loadmore.LoaderView (ShowMessageLoader.kt:61)");
            }
            C42429i1.m133644g("Messages Loading", false, interfaceC3048aMo12172C, 6, 2);
            C18422e0.m45866b(AbstractC68185j.e.f272781i, null, null, interfaceC3048aMo12172C, AbstractC68185j.e.f272782j, 6);
            if (str == null) {
                str2 = str;
            } else {
                str2 = str;
                C18465v0.m46468a(str2, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zy2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88948d.m279474e(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m279474e(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279473d(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m279475f(final VirtualAgentControlMessageLoaderFragment virtualAgentControlMessageLoaderFragment, @NotNull final InterfaceC53449i1<Boolean> showHistoryRetryIcon, @NotNull final Function1<? super AbstractC46506w0<? extends List<GraphQLPairInput>>, Unit> getPaginatedChatHistory, @NotNull final InterfaceC53449i1<Boolean> shouldFetchPaginatedHistory, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        VirtualAgentControlMessageLoaderFragment.RetryText retryText;
        VirtualAgentControlMessageLoaderFragment.OnVirtualAgentControlSpannableText onVirtualAgentControlSpannableText;
        String str;
        Intrinsics.checkNotNullParameter(showHistoryRetryIcon, "showHistoryRetryIcon");
        Intrinsics.checkNotNullParameter(getPaginatedChatHistory, "getPaginatedChatHistory");
        Intrinsics.checkNotNullParameter(shouldFetchPaginatedHistory, "shouldFetchPaginatedHistory");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(873197748);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(virtualAgentControlMessageLoaderFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showHistoryRetryIcon) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getPaginatedChatHistory) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(shouldFetchPaginatedHistory) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(873197748, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.loadmore.ShowMessageLoader (ShowMessageLoader.kt:29)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            C2008g c2008g = C2008g.f10113a;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048aMo12172C, i16);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7435p(fM48120B5, companion.m12804g()), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (showHistoryRetryIcon.getValue().booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(-908966132);
                VirtualAgentControlMessageLoaderFragment.Text text = (virtualAgentControlMessageLoaderFragment == null || (retryText = virtualAgentControlMessageLoaderFragment.getRetryText()) == null || (onVirtualAgentControlSpannableText = retryText.getOnVirtualAgentControlSpannableText()) == null) ? null : onVirtualAgentControlSpannableText.getText();
                if (text != null) {
                    EgdsSpannableText egdsSpannableText = text.getEgdsSpannableText();
                    C2008g.f fVarM7421b = c2008g.m7421b();
                    interfaceC3048aMo12172C.mo12271u(559790560);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(virtualAgentControlMessageLoaderFragment) | ((i15 & 896) == 256);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: zy2.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C88948d.m279476g(virtualAgentControlMessageLoaderFragment, getPaginatedChatHistory, (AbstractC9070a) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C9098x.m35887w(egdsSpannableText, null, fVarM7421b, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 384, 58);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-909273466);
                Boolean value = shouldFetchPaginatedHistory.getValue();
                interfaceC3048aMo12172C.mo12271u(-1968992128);
                boolean zMo12203Q2 = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(virtualAgentControlMessageLoaderFragment) | ((i15 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    str = null;
                    objMo12199O2 = new a(shouldFetchPaginatedHistory, virtualAgentControlMessageLoaderFragment, getPaginatedChatHistory, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                } else {
                    str = null;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                m279473d(virtualAgentControlMessageLoaderFragment != null ? virtualAgentControlMessageLoaderFragment.getLoaderText() : str, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zy2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88948d.m279477h(virtualAgentControlMessageLoaderFragment, showHistoryRetryIcon, getPaginatedChatHistory, shouldFetchPaginatedHistory, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m279476g(VirtualAgentControlMessageLoaderFragment virtualAgentControlMessageLoaderFragment, Function1 function1, AbstractC9070a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m279479j(virtualAgentControlMessageLoaderFragment, function1);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m279477h(VirtualAgentControlMessageLoaderFragment virtualAgentControlMessageLoaderFragment, InterfaceC53449i1 interfaceC53449i1, Function1 function1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279475f(virtualAgentControlMessageLoaderFragment, interfaceC53449i1, function1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m279479j(VirtualAgentControlMessageLoaderFragment virtualAgentControlMessageLoaderFragment, Function1<? super AbstractC46506w0<? extends List<GraphQLPairInput>>, Unit> function1) {
        ArrayList arrayList;
        List<VirtualAgentControlMessageLoaderFragment.ConversationHistoryAttribute> listM226458a;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (virtualAgentControlMessageLoaderFragment == null || (listM226458a = virtualAgentControlMessageLoaderFragment.m226458a()) == null) {
            arrayList = null;
        } else {
            List<VirtualAgentControlMessageLoaderFragment.ConversationHistoryAttribute> list = listM226458a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (VirtualAgentControlMessageLoaderFragment.ConversationHistoryAttribute conversationHistoryAttribute : list) {
                arrayList.add(new GraphQLPairInput(conversationHistoryAttribute.getOnGraphQLPair().getKey(), conversationHistoryAttribute.getOnGraphQLPair().getValue()));
            }
        }
        function1.invoke(companion.m146519c(arrayList));
    }
}
