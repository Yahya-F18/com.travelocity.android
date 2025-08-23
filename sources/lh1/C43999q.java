package lh1;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2724d;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsActionDialog;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ih1.C34618b;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import jh1.DetailClickAction;
import jh1.DetailLinkData;
import jh1.LXBadgeRating;
import jh1.LXCarouselCardData;
import jh1.LXRating;
import jh1.LXTimeDetail;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ActivityDateRangeInput;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityGraphicDialogTrigger;
import pc3.EnumC59867a;
import ph1.AbstractC60047a;
import qq1.C62934o;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import w12.EnumC78671a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: ContentView.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0010\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010!\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001aA\u0010%\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020#2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0007¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010*\u001a\u00020\u00022\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'H\u0007¢\u0006\u0004\b*\u0010+\u001a+\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0007¢\u0006\u0004\b.\u0010/¨\u00061²\u0006\u000e\u00100\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "activityTitle", "", "q", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Ljh1/m;", "ratingData", "Lkotlin/Function1;", "Lph1/a;", "interactions", "I", "(Ljh1/m;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "ratingLine", "totalRating", "Landroidx/compose/ui/Modifier;", "modifier", "E", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ljh1/n;", "timeData", "O", "(Ljh1/n;Landroidx/compose/runtime/a;I)V", "Ljh1/e;", "carouselData", "", "isUdpCarousel", Defaults.ABLY_VERSION_PARAM, "(Ljh1/e;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lwk/v0;", "disclaimerObj", "interaction", "Lkotlin/Function0;", "onDismiss", "C", "(Lwk/v0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "s", "(Lwk/v0;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lge/l4;", "iconList", "A", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Ljh1/b;", "link", "x", "(Ljh1/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "showRatingDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lh1.q */
/* loaded from: classes18.dex */
public final class C43999q {

    /* compiled from: ContentView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.ContentViewKt$InfoDialog$1$1$1", m123675f = "ContentView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lh1.q$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f176532d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f176533e;

        /* renamed from: f */
        public final /* synthetic */ ActivityDisclaimerDialogObject f176534f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ActivityDisclaimerDialogObject activityDisclaimerDialogObject, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f176533e = interfaceC74590v;
            this.f176534f = activityDisclaimerDialogObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f176533e, this.f176534f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActivityGraphicDialogTrigger.Analytics analytics;
            C23268a.m68194g();
            if (this.f176532d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f176533e;
            ActivityGraphicDialogTrigger activityGraphicDialogTrigger = this.f176534f.getTrigger().getActivityGraphicDialogTrigger();
            C68042r.m213549l(interfaceC74590v, (activityGraphicDialogTrigger == null || (analytics = activityGraphicDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ContentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lh1.q$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ActivityDisclaimerDialogObject f176535d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f176536e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC60047a, Unit> f176537f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f176538g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ActivityDisclaimerDialogObject activityDisclaimerDialogObject, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC60047a, Unit> function1, Function0<Unit> function0) {
            this.f176535d = activityDisclaimerDialogObject;
            this.f176536e = interfaceC74590v;
            this.f176537f = function1;
            this.f176538g = function0;
        }

        /* renamed from: a */
        public final void m138374a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-78511159, i14, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.InfoDialog.<anonymous>.<anonymous> (ContentView.kt:254)");
            }
            C43999q.m138366s(this.f176535d, this.f176536e, this.f176537f, this.f176538g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m138374a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ContentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lh1.q$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ActivityDisclaimerDialogObject f176539d;

        public c(ActivityDisclaimerDialogObject activityDisclaimerDialogObject) {
            this.f176539d = activityDisclaimerDialogObject;
        }

        /* renamed from: a */
        public final void m138375a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            String text;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1377808075, i14, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.InfoDialog.<anonymous>.<anonymous> (ContentView.kt:232)");
            }
            Iterator<T> it = this.f176539d.m252052a().iterator();
            while (it.hasNext()) {
                EgdsHeading egdsHeading = ((ActivityDisclaimerDialogObject.Content) it.next()).getEgdsHeading();
                String str = (egdsHeading == null || (text = egdsHeading.getText()) == null || text.length() <= 0) ? null : text;
                interfaceC3048a.mo12271u(-221985282);
                if (str == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C18465v0.m46468a(str, new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.e.f208129f << 3, 60);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m138375a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ContentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lh1.q$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ActivityDisclaimerDialogObject f176540d;

        public d(ActivityDisclaimerDialogObject activityDisclaimerDialogObject) {
            this.f176540d = activityDisclaimerDialogObject;
        }

        /* renamed from: a */
        public final void m138376a(InterfaceC3048a interfaceC3048a, int i14) {
            String text;
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-41515956, i14, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.InfoDialog.<anonymous>.<anonymous> (ContentView.kt:242)");
            }
            for (ActivityDisclaimerDialogObject.Content content : this.f176540d.m252052a()) {
                EgdsPlainText egdsPlainText = content.getEgdsPlainText();
                if (egdsPlainText == null || (text = egdsPlainText.getText()) == null) {
                    EgdsParagraph egdsParagraph = content.getEgdsParagraph();
                    text = egdsParagraph != null ? egdsParagraph.getText() : null;
                }
                String str = text;
                interfaceC3048a.mo12271u(-221968329);
                if (str == null || str.length() == 0) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C18465v0.m46468a(str, new AbstractC52073a.d(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.d.f208128f << 3, 60);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m138376a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m138331A(@NotNull final List<EgdsIconText> iconList, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(iconList, "iconList");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1187674805);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(iconList) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1187674805, i15, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.DurationView (ContentView.kt:315)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7573h(companion, 0.0f, 1, null), false, null, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i16)), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1562476002);
            for (EgdsIconText egdsIconText : iconList) {
                interfaceC3048aMo12172C.mo12271u(-1562474528);
                if (egdsIconText != null) {
                    C62934o.m195910c(null, egdsIconText, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), null, interfaceC3048aMo12172C, 0, 9);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43999q.m138332B(iconList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m138332B(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138331A(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m138333C(final ActivityDisclaimerDialogObject activityDisclaimerDialogObject, @NotNull final Function1<? super AbstractC60047a, Unit> interaction, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1226051706);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(activityDisclaimerDialogObject) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1226051706, i15, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.InfoDialog (ContentView.kt:217)");
            }
            if (activityDisclaimerDialogObject != null) {
                InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                interfaceC3048aMo12172C.mo12271u(380476183);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(activityDisclaimerDialogObject);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(tracking, activityDisclaimerDialogObject, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(activityDisclaimerDialogObject, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12271u(561136661);
                if (!activityDisclaimerDialogObject.m252052a().isEmpty()) {
                    C2724d.m10749a(onDismiss, C76975c.m241308e(-78511159, true, new b(activityDisclaimerDialogObject, tracking, interaction, onDismiss), interfaceC3048aMo12172C, 54), null, C76975c.m241308e(1377808075, true, new c(activityDisclaimerDialogObject), interfaceC3048aMo12172C, 54), C76975c.m241308e(-41515956, true, new d(activityDisclaimerDialogObject), interfaceC3048aMo12172C, 54), null, C71323b.m223039a(C18515R.color.view__primary__background_color, interfaceC3048aMo12172C, 0), 0L, null, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 27696, 420);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43999q.m138334D(activityDisclaimerDialogObject, interaction, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m138334D(ActivityDisclaimerDialogObject activityDisclaimerDialogObject, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138333C(activityDisclaimerDialogObject, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138335E(@org.jetbrains.annotations.NotNull final java.lang.String r28, final java.lang.String r29, androidx.compose.p019ui.Modifier r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lh1.C43999q.m138335E(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m138336F(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m138337G(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m138338H(String str, String str2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138335E(str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m138339I(@NotNull final LXRating ratingData, @NotNull final Function1<? super AbstractC60047a, Unit> interactions, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(ratingData, "ratingData");
        Intrinsics.checkNotNullParameter(interactions, "interactions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1725991430);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ratingData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interactions) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1725991430, i15, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.RatingView (ContentView.kt:79)");
            }
            interfaceC3048aMo12172C.mo12271u(1202484004);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1202485433);
            if (m138340J(interfaceC53449i1)) {
                ActivityDisclaimerDialogObject disclaimer = ratingData.getDisclaimer();
                interfaceC3048aMo12172C.mo12271u(1202489850);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: lh1.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C43999q.m138342L(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m138333C(disclaimer, interactions, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 & 112) | 384);
            }
            interfaceC3048aMo12172C.mo12262r();
            String primary = ratingData.getPrimary();
            if (primary == null) {
                primary = "";
            }
            String secondaries = ratingData.getSecondaries();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m138335E(primary, secondaries, null, interfaceC3048aMo12172C, 0, 4);
            Icon iconM103136b = C34618b.m103136b(ratingData);
            interfaceC3048aMo12172C.mo12271u(216635094);
            if (iconM103136b != null) {
                int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconM103136b.getToken());
                EnumC59867a enumC59867a = EnumC59867a.f237975f;
                int color = EnumC52075c.f208134e.getColor();
                Modifier modifierM15206a = C3519q2.m15206a(companion2, "ReviewIcon");
                interfaceC3048aMo12172C.mo12271u(216647880);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: lh1.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C43999q.m138343M(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18470y.m46500a(iM213517a, enumC59867a, C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O3, 7, null), iconM103136b.getDescription(), Integer.valueOf(color), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43999q.m138344N(ratingData, interactions, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final boolean m138340J(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: K */
    public static final void m138341K(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: L */
    public static final Unit m138342L(InterfaceC53449i1 interfaceC53449i1) {
        m138341K(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m138343M(InterfaceC53449i1 interfaceC53449i1) {
        m138341K(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m138344N(LXRating lXRating, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138339I(lXRating, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m138345O(@NotNull final LXTimeDetail timeData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(timeData, "timeData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1563057374);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(timeData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1563057374, i15, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.TimeView (ContentView.kt:151)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(companion, false, null, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
            Icon icon = timeData.getIcon();
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-139746273);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-139745598);
            if (numM195972m != null) {
                C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237975f, null, null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048aMo12172C, 48, 12);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            String time = timeData.getTime();
            interfaceC3048aMo12172C.mo12271u(-139737016);
            if (time != null) {
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                interfaceC3048aMo12172C.mo12271u(-421467183);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(timeData);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: lh1.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C43999q.m138346P(timeData, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(time, bVar, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43999q.m138347Q(timeData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m138346P(LXTimeDetail lXTimeDetail, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        Icon icon = lXTimeDetail.getIcon();
        String description = icon != null ? icon.getDescription() : null;
        if (description == null) {
            description = "";
        }
        C77035t.m241632d0(semantics, description);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m138347Q(LXTimeDetail lXTimeDetail, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138345O(lXTimeDetail, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m138364q(@NotNull String activityTitle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(activityTitle, "activityTitle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1871529989);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityTitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = activityTitle;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1871529989, i15, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.ActivityTitleView (ContentView.kt:64)");
            }
            if (activityTitle.length() > 0) {
                EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(activityTitle, null, true, null, null, 0, 58, null);
                str = activityTitle;
                AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), eGDSTypographyAttributes, hVar, interfaceC3048a2, (AbstractC52077e.h.f208232k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            } else {
                str = activityTitle;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43999q.m138365r(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m138365r(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138364q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [kotlin.jvm.internal.DefaultConstructorMarker, xb3.c] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* renamed from: s */
    public static final void m138366s(@NotNull final ActivityDisclaimerDialogObject disclaimerObj, @NotNull final InterfaceC74590v interfaceC74590v, @NotNull final Function1<? super AbstractC60047a, Unit> function1, @NotNull final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        final EgdsActionDialog.CloseAnalytics closeAnalytics;
        String str;
        int i15;
        Object obj;
        InterfaceC74590v tracking = interfaceC74590v;
        Function1<? super AbstractC60047a, Unit> interaction = function1;
        final Function0<Unit> onDismiss = function0;
        Intrinsics.checkNotNullParameter(disclaimerObj, "disclaimerObj");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1024225250);
        int i16 = 2;
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(disclaimerObj) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        int i18 = i17;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1024225250, i18, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.AlertButtons (ContentView.kt:267)");
            }
            EgdsActionDialog.CloseAnalytics closeAnalytics2 = disclaimerObj.getDialog().getEgdsActionDialog().getCloseAnalytics();
            Object obj2 = 0;
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7423d(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            final String strM103143i = C34618b.m103143i(disclaimerObj);
            List<EgdsActionDialog.Button> listM87943a = disclaimerObj.getDialog().getEgdsActionDialog().getFooter().m87943a();
            interfaceC3048aMo12172C.mo12271u(756614414);
            int i19 = 0;
            for (Object obj3 : listM87943a) {
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                String primary = ((EgdsActionDialog.Button) obj3).getEgdsButton().getPrimary();
                interfaceC3048aMo12172C.mo12271u(756617566);
                if (primary == null || primary.length() == 0) {
                    closeAnalytics = closeAnalytics2;
                    str = strM103143i;
                    i15 = i18;
                    obj = obj2;
                } else {
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, obj2, i16, obj2), null, primary, false, false, false, null, 122, null);
                    interfaceC3048aMo12172C.mo12271u(-602433478);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(closeAnalytics2) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i18 & 7168) == 2048) | interfaceC3048aMo12172C.mo12283y(i19) | ((i18 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(strM103143i);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        final int i25 = i19;
                        final Function1<? super AbstractC60047a, Unit> function12 = interaction;
                        closeAnalytics = closeAnalytics2;
                        Function0 function02 = new Function0() { // from class: lh1.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C43999q.m138367t(closeAnalytics, onDismiss, i25, function12, strM103143i, interfaceC74590v);
                            }
                        };
                        str = strM103143i;
                        interfaceC3048aMo12172C.mo12187I(function02);
                        objMo12199O = function02;
                    } else {
                        closeAnalytics = closeAnalytics2;
                        str = strM103143i;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    obj = obj2;
                    i15 = i18;
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 12);
                }
                interfaceC3048aMo12172C.mo12262r();
                i18 = i15;
                strM103143i = str;
                obj2 = obj;
                i19 = i24;
                i16 = 2;
                tracking = interfaceC74590v;
                onDismiss = function0;
                closeAnalytics2 = closeAnalytics;
                interaction = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return C43999q.m138368u(disclaimerObj, interfaceC74590v, function1, function0, i14, (InterfaceC3048a) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m138367t(EgdsActionDialog.CloseAnalytics closeAnalytics, Function0 function0, int i14, Function1 function1, String str, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics;
        if (closeAnalytics != null && (clientSideAnalytics = closeAnalytics.getClientSideAnalytics()) != null) {
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, linkName, clientSideAnalytics.getLinkName(), eventType != null ? eventType.name() : null, null, 8, null);
        }
        function0.invoke();
        if (i14 == 0) {
            function1.invoke(new AbstractC60047a.e(str));
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m138368u(ActivityDisclaimerDialogObject activityDisclaimerDialogObject, InterfaceC74590v interfaceC74590v, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138366s(activityDisclaimerDialogObject, interfaceC74590v, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m138369v(@NotNull final LXCarouselCardData carouselData, boolean z14, @NotNull final Function1<? super AbstractC60047a, Unit> interactions, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(carouselData, "carouselData");
        Intrinsics.checkNotNullParameter(interactions, "interactions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(546590035);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(carouselData) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interactions) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(546590035, i16, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.ContentView (ContentView.kt:182)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322506d4.getId()).isVariant1();
            String activityTitleText = carouselData.getActivityTitleText();
            interfaceC3048aMo12172C.mo12271u(1159293388);
            if (activityTitleText != null) {
                m138364q(activityTitleText, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            LXTimeDetail timeData = carouselData.getTimeData();
            interfaceC3048aMo12172C.mo12271u(1159296902);
            if (timeData != null) {
                interfaceC3048aMo12172C.mo12271u(1159297086);
                if (timeData.getTime() != null) {
                    m138345O(timeData, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z14 || zIsVariant1) {
                interfaceC3048aMo12172C.mo12271u(1578566687);
                LXBadgeRating lxBadgeRating = carouselData.getLxBadgeRating();
                if (lxBadgeRating != null) {
                    C44007y.m138384h(lxBadgeRating, false, null, interfaceC3048aMo12172C, 0, 6);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1578673296);
                LXRating ratingData = carouselData.getRatingData();
                if (ratingData != null) {
                    m138339I(ratingData, interactions, interfaceC3048aMo12172C, (i16 >> 3) & 112);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            List<EgdsIconText> listM109500h = carouselData.m109500h();
            interfaceC3048aMo12172C.mo12271u(1159307509);
            if (listM109500h != null) {
                m138331A(listM109500h, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            DetailLinkData detailsLink = carouselData.getDetailsLink();
            interfaceC3048aMo12172C.mo12271u(1159309480);
            if (detailsLink != null) {
                m138371x(detailsLink, interactions, interfaceC3048aMo12172C, (i16 >> 3) & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43999q.m138370w(carouselData, z15, interactions, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m138370w(LXCarouselCardData lXCarouselCardData, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138369v(lXCarouselCardData, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m138371x(@NotNull final DetailLinkData link, @NotNull final Function1<? super AbstractC60047a, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1903845245);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(link) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1903845245, i15, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.content.DetailsLinkView (ContentView.kt:339)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String text = link.getText();
            if (text == null) {
                text = "";
            }
            String str = text;
            EnumC72105i enumC72105i = EnumC72105i.f289076g;
            Icon icon = link.getIcon();
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-2004042162);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.d dVar = new AbstractC72106j.d(str, enumC72105i, false, false, numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__chevron_right, link.getAccessibility(), 12, null);
            interfaceC3048aMo12172C.mo12271u(-2004036561);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(link) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lh1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43999q.m138372y(tracking, link, interaction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, null, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 10);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43999q.m138373z(link, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m138372y(InterfaceC74590v interfaceC74590v, DetailLinkData detailLinkData, Function1 function1) {
        DetailClickAction clickAction = detailLinkData.getClickAction();
        C68042r.m213549l(interfaceC74590v, clickAction != null ? clickAction.getAnalytics() : null);
        DetailClickAction clickAction2 = detailLinkData.getClickAction();
        String activityId = clickAction2 != null ? clickAction2.getActivityId() : null;
        DetailClickAction clickAction3 = detailLinkData.getClickAction();
        ActivityDateRangeInput dateRange = clickAction3 != null ? clickAction3.getDateRange() : null;
        DetailClickAction clickAction4 = detailLinkData.getClickAction();
        function1.invoke(new AbstractC60047a.b(activityId, dateRange, clickAction4 != null ? clickAction4.getDialogData() : null));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m138373z(DetailLinkData detailLinkData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138371x(detailLinkData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
