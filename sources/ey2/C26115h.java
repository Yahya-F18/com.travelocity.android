package ey2;

import android.app.Activity;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.virtualAgent.C9484R;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.launch.models.TravelChatIntentData;
import cy2.C20970a;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import p708wl.ChatbotConfigQuery;
import sb3.AbstractC68185j;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: LegacyVacContainer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aF\u0010\u000b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/launch/models/TravelChatIntentData;", "travelChatData", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "openLegacyVac", "Lcy2/a;", "viewModel", PhoneLaunchActivity.TAG, "(Lcom/eg/shareduicomponents/virtualAgent/chatbot/launch/models/TravelChatIntentData;Lkotlin/jvm/functions/Function1;Lcy2/a;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "isErrorOccured", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ey2.h */
/* loaded from: classes2.dex */
public final class C26115h {

    /* compiled from: LegacyVacContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ey2.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f94620d;

        public a(String str) {
            this.f94620d = str;
        }

        /* renamed from: a */
        public final void m77428a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1231985450, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.launch.views.legacy.LegacyLoadingView.<anonymous> (LegacyVacContainer.kt:121)");
            }
            Modifier modifierM7572g = C2043r1.m7572g(Modifier.INSTANCE, 0.7f);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7572g, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 1, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48128C5(interfaceC3048a, i15));
            String str = this.f94620d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18422e0.m45866b(AbstractC68185j.c.f272777i, null, null, interfaceC3048a, AbstractC68185j.c.f272778j, 6);
            C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 60);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m77428a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LegacyVacContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.launch.views.legacy.LegacyVacContainerKt$LegacyVacContainer$1$1", m123675f = "LegacyVacContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ey2.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f94621d;

        /* renamed from: e */
        public final /* synthetic */ C20970a f94622e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f94623f;

        /* renamed from: g */
        public final /* synthetic */ TravelChatIntentData f94624g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C20970a c20970a, ContextInput contextInput, TravelChatIntentData travelChatIntentData, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f94622e = c20970a;
            this.f94623f = contextInput;
            this.f94624g = travelChatIntentData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f94622e, this.f94623f, this.f94624g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f94621d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C20970a c20970a = this.f94622e;
            ContextInput contextInput = this.f94623f;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            TravelChatIntentData travelChatIntentData = this.f94624g;
            c20970a.m61425q3(contextInput, companion.m146519c(travelChatIntentData != null ? travelChatIntentData.m37113a() : null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LegacyVacContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.launch.views.legacy.LegacyVacContainerKt$LegacyVacContainer$2$1", m123675f = "LegacyVacContainer.kt", m123676l = {72}, m123677m = "invokeSuspend")
    /* renamed from: ey2.h$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f94625d;

        /* renamed from: e */
        public final /* synthetic */ C20970a f94626e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f94627f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f94628g;

        /* compiled from: LegacyVacContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ey2.h$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<String, Unit> f94629d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f94630e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f94629d = function1;
                this.f94630e = interfaceC53449i1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ChatbotConfigQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                ChatbotConfigQuery.Version version;
                ChatbotConfigQuery.WrapperUrl wrapperUrl;
                String value;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    ChatbotConfigQuery.ChatbotConfig chatbotConfig = ((ChatbotConfigQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getChatbotConfig();
                    if (chatbotConfig != null && (version = chatbotConfig.getVersion()) != null && (wrapperUrl = version.getWrapperUrl()) != null && (value = wrapperUrl.getValue()) != null) {
                        this.f94629d.invoke(value);
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    C26115h.m77424h(this.f94630e, true);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C20970a c20970a, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f94626e = c20970a;
            this.f94627f = function1;
            this.f94628g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f94626e, this.f94627f, this.f94628g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f94625d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC76863d<ChatbotConfigQuery.Data>> interfaceC5625s0M61426r3 = this.f94626e.m61426r3();
                a aVar = new a(this.f94627f, this.f94628g);
                this.f94625d = 1;
                if (interfaceC5625s0M61426r3.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m77420d(@NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1919647386);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1919647386, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.launch.views.legacy.LegacyLoadingView (LegacyVacContainer.kt:111)");
            }
            String strM223057b = C71330i.m223057b(C9484R.string.loading_dialog_message_one_moment, interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2774l3.m10993a(modifier, C2329e.m8720d(c18518c.m48407m(interfaceC3048aMo12172C, i16)), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, c18518c.m48517z5(interfaceC3048aMo12172C, i16), C76975c.m241308e(-1231985450, true, new a(strM223057b), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 1572864, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ey2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26115h.m77421e(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m77421e(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m77420d(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m77422f(final com.p063eg.shareduicomponents.virtualAgent.chatbot.launch.models.TravelChatIntentData r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r24, cy2.C20970a r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ey2.C26115h.m77422f(com.eg.shareduicomponents.virtualAgent.chatbot.launch.models.TravelChatIntentData, kotlin.jvm.functions.Function1, cy2.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final boolean m77423g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final void m77424h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public static final Unit m77425i(Activity activity) {
        activity.finish();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m77426j(TravelChatIntentData travelChatIntentData, Function1 function1, C20970a c20970a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m77422f(travelChatIntentData, function1, c20970a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
