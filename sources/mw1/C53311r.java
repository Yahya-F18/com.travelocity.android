package mw1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.profile.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.TelURI;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88668j0;
import kotlin.C88673l;
import kotlin.C88693r1;
import kotlin.C90423g0;
import kotlin.C90465s0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC88686p0;
import kotlin.InterfaceC88689q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md3.AbstractC52073a;
import mw1.C53311r;
import nd3.EnumC54971t;
import nw1.C56325e;
import nw1.C56329i;
import nw1.CardData;
import org.jetbrains.annotations.NotNull;
import p492ot.GetHelpNFeedbackQuery;
import p551qt.UniversalProfileCallLinksSheetFragment;
import p551qt.UniversalProfileCallPhoneNumberActionFragment;
import p551qt.UniversalProfileHelpAndFeedbackFragment;
import p551qt.UniversalProfileHelpAndFeedbackMessagingCardFragment;
import p551qt.UniversalProfilePhoneLinkRowFragment;
import p551qt.UniversalProfileShowSheetActionFragment;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import tm.ProfileStandardMessagingCard;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileButton;
import tm.UniversalProfileHeading;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfileRedirectAction;
import tm.UniversalProfileSpannableText;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: HelpFeedback.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aC\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0017\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010,\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b,\u0010-¨\u00060²\u0006\u000e\u0010/\u001a\u00020.8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "Lzv1/q0;", "actionHandler", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "h", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;Lzv1/q0;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lot/b$b;", "state", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "retry", "i", "(Ln0/d3;Lzv1/q0;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lqt/j;", "fragment", "j", "(Lqt/j;Lzv1/q0;Landroidx/compose/runtime/a;I)V", "Lmw1/y;", "sheetData", "Lcq1/j;", "dialogHelper", "w", "(Lmw1/y;Lcq1/j;Lzv1/q0;)V", "Lmw1/w;", "u", "(Lqt/j;)Lmw1/w;", "", "Lnw1/a;", "t", "(Lqt/j;)Ljava/util/List;", "Lqt/t$c;", "sheet", Defaults.ABLY_VERSION_PARAM, "(Lqt/t$c;)Lmw1/y;", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mw1.r */
/* loaded from: classes18.dex */
public final class C53311r {

    /* compiled from: HelpFeedback.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpFeedbackKt$HelpFeedback$1$1", m123675f = "HelpFeedback.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mw1.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213694d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<GetHelpNFeedbackQuery.Data> f213695e;

        /* renamed from: f */
        public final /* synthetic */ GetHelpNFeedbackQuery f213696f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f213697g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f213698h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<GetHelpNFeedbackQuery.Data> interfaceC0087n, GetHelpNFeedbackQuery c58330b, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f213695e = interfaceC0087n;
            this.f213696f = c58330b;
            this.f213697g = enumC81214a;
            this.f213698h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f213695e, this.f213696f, this.f213697g, this.f213698h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f213694d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f213695e.mo241L2(this.f213696f, this.f213697g, this.f213698h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HelpFeedback.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpFeedbackKt$HelpFeedback$4$1", m123675f = "HelpFeedback.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mw1.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213699d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileHelpAndFeedbackFragment f213700e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f213701f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(UniversalProfileHelpAndFeedbackFragment universalProfileHelpAndFeedbackFragment, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f213700e = universalProfileHelpAndFeedbackFragment;
            this.f213701f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f213700e, this.f213701f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f213699d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            UniversalProfileHelpAndFeedbackFragment.Analytic analytic = (UniversalProfileHelpAndFeedbackFragment.Analytic) CollectionsKt.firstOrNull(this.f213700e.m196218a());
            C88643b.m278528d(analytic != null ? analytic.getUniversalProfileImpressionAnalyticEvent() : null, this.f213701f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HelpFeedback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mw1.r$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C53316w f213702d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC88689q0 f213703e;

        public c(C53316w c53316w, InterfaceC88689q0 interfaceC88689q0) {
            this.f213702d = c53316w;
            this.f213703e = interfaceC88689q0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m167119h(InterfaceC88689q0 interfaceC88689q0) {
            interfaceC88689q0.handle(InterfaceC88686p0.a.f366859a);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m167120g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1478036048, i14, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpFeedback.<anonymous> (HelpFeedback.kt:182)");
            }
            String toolbarTitle = this.f213702d.getToolbarTitle();
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            String strM223057b = C71330i.m223057b(C9139R.string.back_button, interfaceC3048a, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TOOLBAR");
            interfaceC3048a.mo12271u(-1959524183);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f213703e);
            final InterfaceC88689q0 interfaceC88689q0 = this.f213703e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mw1.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53311r.c.m167119h(interfaceC88689q0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C88668j0.m278594b(enumC54971t, strM223057b, (Function0) objMo12199O, toolbarTitle, modifierM15206a, interfaceC3048a, 24582, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m167120g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HelpFeedback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mw1.r$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C53316w f213704d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f213705e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC88689q0 f213706f;

        /* compiled from: HelpFeedback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mw1.r$d$a */
        public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C53316w f213707d;

            public a(C53316w c53316w) {
                this.f213707d = c53316w;
            }

            /* renamed from: a */
            public final void m167124a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1947277603, i14, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpFeedback.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HelpFeedback.kt:206)");
                }
                C18465v0.m46468a(this.f213707d.getHeadingDescription(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null), "HELP_N_FEEDBACK_HEADING_DESCRIPTION"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                m167124a(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: HelpFeedback.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mw1.r$d$b */
        public static final class b implements Function2<String, String, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CardData f213708d;

            /* renamed from: e */
            public final /* synthetic */ C20475j f213709e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC88689q0 f213710f;

            public b(CardData cardData, C20475j c20475j, InterfaceC88689q0 interfaceC88689q0) {
                this.f213708d = cardData;
                this.f213709e = c20475j;
                this.f213710f = interfaceC88689q0;
            }

            /* renamed from: a */
            public final void m167125a(String route, String input) {
                Intrinsics.checkNotNullParameter(route, "route");
                Intrinsics.checkNotNullParameter(input, "input");
                if (this.f213708d.getSheetData() != null) {
                    C53311r.m167116w(this.f213708d.getSheetData(), this.f213709e, this.f213710f);
                } else {
                    this.f213710f.handle(new InterfaceC88686p0.Redirect(route, input));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                m167125a(str, str2);
                return Unit.f159932a;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: mw1.r$d$c */
        public static final class c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ List f213711d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list) {
                super(1);
                this.f213711d = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                this.f213711d.get(i14);
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: mw1.r$d$d, reason: collision with other inner class name */
        public static final class C89985d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f213712d;

            /* renamed from: e */
            public final /* synthetic */ C20475j f213713e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC88689q0 f213714f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89985d(List list, C20475j c20475j, InterfaceC88689q0 interfaceC88689q0) {
                super(4);
                this.f213712d = list;
                this.f213713e = c20475j;
                this.f213714f = interfaceC88689q0;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                CardData cardData = (CardData) this.f213712d.get(i14);
                interfaceC3048a.mo12271u(-1471703171);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "HELP_N_FEEDBACK_CARD_" + i14);
                interfaceC3048a.mo12271u(2030741713);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(cardData) | interfaceC3048a.mo12203Q(this.f213713e) | interfaceC3048a.mo12203Q(this.f213714f);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(cardData, this.f213713e, this.f213714f);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C56329i.m175514c(cardData, modifierM15206a, (Function2) objMo12199O, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public d(C53316w c53316w, C20475j c20475j, InterfaceC88689q0 interfaceC88689q0) {
            this.f213704d = c53316w;
            this.f213705e = c20475j;
            this.f213706f = interfaceC88689q0;
        }

        /* renamed from: h */
        public static final Unit m167122h(C53316w c53316w, C20475j c20475j, InterfaceC88689q0 interfaceC88689q0, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1947277603, true, new a(c53316w)), 3, null);
            List<CardData> listM167131a = c53316w.m167131a();
            LazyColumn.mo7967j(listM167131a.size(), null, new c(listM167131a), C76975c.m241306c(-1091073711, true, new C89985d(listM167131a, c20475j, interfaceC88689q0)));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m167123g(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(padding) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(193349193, i15, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpFeedback.<anonymous> (HelpFeedback.kt:193)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i16));
            InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(c18518c.m48144E5(interfaceC3048a, i16), c18518c.m48144E5(interfaceC3048a, i16), c18518c.m48144E5(interfaceC3048a, i16), c18518c.m48144E5(interfaceC3048a, i16));
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, padding), "LAZY_COLUMN");
            interfaceC3048a.mo12271u(-1959501220);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f213704d) | interfaceC3048a.mo12203Q(this.f213705e) | interfaceC3048a.mo12203Q(this.f213706f);
            final C53316w c53316w = this.f213704d;
            final C20475j c20475j = this.f213705e;
            final InterfaceC88689q0 interfaceC88689q0 = this.f213706f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: mw1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53311r.d.m167122h(c53316w, c20475j, interfaceC88689q0, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(modifierM15206a, null, interfaceC2006f1M7341d, false, fVarM7434o, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, 234);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m167123g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HelpFeedback.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mw1.r$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SheetData f213715d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f213716e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC88689q0 f213717f;

        public e(SheetData sheetData, C20475j c20475j, InterfaceC88689q0 interfaceC88689q0) {
            this.f213715d = sheetData;
            this.f213716e = c20475j;
            this.f213717f = interfaceC88689q0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m167128i(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m167129k(C20475j c20475j, InterfaceC88689q0 interfaceC88689q0, String phone) {
            Intrinsics.checkNotNullParameter(phone, "phone");
            c20475j.m59708g();
            interfaceC88689q0.handle(new InterfaceC88686p0.Redirect(Constants.BRAND_CALL, phone));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m167130h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-348717367, i14, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.showContactListBottomSheet.<anonymous> (HelpFeedback.kt:239)");
            }
            SheetData sheetData = this.f213715d;
            interfaceC3048a.mo12271u(315429786);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f213716e);
            final C20475j c20475j = this.f213716e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mw1.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53311r.e.m167128i(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(315433406);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f213716e) | interfaceC3048a.mo12203Q(this.f213717f);
            final C20475j c20475j2 = this.f213716e;
            final InterfaceC88689q0 interfaceC88689q0 = this.f213717f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: mw1.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53311r.e.m167129k(c20475j2, interfaceC88689q0, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C56325e.m175503c(sheetData, function0, (Function1) objMo12199O2, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m167130h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0168  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167101h(@org.jetbrains.annotations.NotNull final md0.ContextInput r25, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r26, @org.jetbrains.annotations.NotNull final md0.UniversalProfileClientInfoInput r27, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC88689q0 r28, wz2.EnumC81214a r29, uz2.EnumC76865f r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mw1.C53311r.m167101h(md0.u40, md0.qu4, md0.nt4, zv1.q0, wz2.a, uz2.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final void m167102i(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<GetHelpNFeedbackQuery.Data>> state, @NotNull final InterfaceC88689q0 actionHandler, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1512093040);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1512093040, i15, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpFeedback (HelpFeedback.kt:111)");
            }
            AbstractC76863d<GetHelpNFeedbackQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-361405107);
                UniversalProfileHelpAndFeedbackFragment universalProfileHelpAndFeedbackFragmentM182561a = ((GetHelpNFeedbackQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getUniversalProfile().getTravelerInformation().getUniversalProfileHelpAndFeedbackFragment();
                if (universalProfileHelpAndFeedbackFragmentM182561a != null) {
                    interfaceC3048aMo12172C.mo12271u(-361224687);
                    interfaceC3048aMo12172C.mo12271u(-1812766296);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(universalProfileHelpAndFeedbackFragmentM182561a) | interfaceC3048aMo12172C.mo12203Q(tracking);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new b(universalProfileHelpAndFeedbackFragmentM182561a, tracking, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(universalProfileHelpAndFeedbackFragmentM182561a, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                    m167103j(universalProfileHelpAndFeedbackFragmentM182561a, actionHandler, interfaceC3048aMo12172C, i15 & 112);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-360725463);
                    int i16 = i15 >> 3;
                    C88693r1.m278635g("User Account Help and Feedback", tracking, retry, interfaceC3048aMo12172C, (i16 & 896) | (i16 & 112) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-360469930);
                C88673l.m278597b(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-1812774702);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-360384959);
                interfaceC3048aMo12172C.mo12271u(-1812740362);
                if (((AbstractC76863d.Error) value).getThrowable() instanceof ApolloNetworkException) {
                    interfaceC3048aMo12172C.mo12271u(-1812737972);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                    interfaceC3048aMo12172C.mo12262r();
                    if (m167110q(interfaceC53449i1)) {
                        interfaceC3048aMo12172C.mo12271u(-1812728543);
                        boolean z14 = (i15 & 7168) == 2048;
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O3 == companion.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: mw1.m
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C53311r.m167104k(retry, interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        Function0 function0 = (Function0) objMo12199O3;
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(-1812732451);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O4 == companion.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: mw1.n
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C53311r.m167105l(interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90465s0.m278640b(function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, 48);
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                int i17 = i15 >> 3;
                C88693r1.m278635g("User Account Help and Feedback", tracking, retry, interfaceC3048aMo12172C, (i17 & 896) | (i17 & 112) | 6);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mw1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53311r.m167106m(state, actionHandler, tracking, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final void m167103j(@NotNull final UniversalProfileHelpAndFeedbackFragment fragment, @NotNull final InterfaceC88689q0 actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2029099637);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(fragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2029099637, i15, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpFeedback (HelpFeedback.kt:175)");
            }
            interfaceC3048aMo12172C.mo12271u(-1812707715);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            C53316w c53316wM167114u = m167114u(fragment);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(null, null, C76975c.m241308e(1478036048, true, new c(c53316wM167114u, actionHandler), interfaceC3048aMo12172C, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(193349193, true, new d(c53316wM167114u, c20475j, actionHandler), interfaceC3048aMo12172C, 54), interfaceC3048a2, 384, 12582912, 131067);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mw1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53311r.m167107n(fragment, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m167104k(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m167111r(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m167105l(InterfaceC53449i1 interfaceC53449i1) {
        m167111r(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m167106m(InterfaceC53426d3 interfaceC53426d3, InterfaceC88689q0 interfaceC88689q0, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167102i(interfaceC53426d3, interfaceC88689q0, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m167107n(UniversalProfileHelpAndFeedbackFragment universalProfileHelpAndFeedbackFragment, InterfaceC88689q0 interfaceC88689q0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167103j(universalProfileHelpAndFeedbackFragment, interfaceC88689q0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m167108o(InterfaceC0087n interfaceC0087n, GetHelpNFeedbackQuery c58330b, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        interfaceC0087n.mo241L2(c58330b, enumC81214a, enumC76865f, true);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m167109p(ContextInput contextInput, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, InterfaceC88689q0 interfaceC88689q0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167101h(contextInput, universalProfileContextInput, universalProfileClientInfoInput, interfaceC88689q0, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final boolean m167110q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m167111r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    @NotNull
    /* renamed from: t */
    public static final List<CardData> m167113t(@NotNull UniversalProfileHelpAndFeedbackFragment fragment) {
        String string;
        CardData cardData;
        UniversalProfileCallPhoneNumberActionFragment.Phone phone;
        TelURI telURI;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        List<UniversalProfileHelpAndFeedbackFragment.Option> listM196220c = fragment.m196220c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM196220c, 10));
        Iterator<T> it = listM196220c.iterator();
        while (it.hasNext()) {
            UniversalProfileHelpAndFeedbackMessagingCardFragment universalProfileHelpAndFeedbackMessagingCardFragment = ((UniversalProfileHelpAndFeedbackFragment.Option) it.next()).getUniversalProfileHelpAndFeedbackMessagingCardFragment();
            UniversalProfileRedirectAction universalProfileRedirectAction = universalProfileHelpAndFeedbackMessagingCardFragment.getAction().getUniversalProfileRedirectAction();
            if (universalProfileRedirectAction == null || (string = universalProfileRedirectAction.getLink()) == null) {
                string = universalProfileHelpAndFeedbackMessagingCardFragment.getType().toString();
            }
            String str = string;
            UniversalProfileRedirectAction universalProfileRedirectAction2 = universalProfileHelpAndFeedbackMessagingCardFragment.getAction().getUniversalProfileRedirectAction();
            UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragment = universalProfileHelpAndFeedbackMessagingCardFragment.getAction().getUniversalProfileShowSheetActionFragment();
            String rawValue = universalProfileHelpAndFeedbackMessagingCardFragment.getType().getRawValue();
            UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment = universalProfileHelpAndFeedbackMessagingCardFragment.getAction().getUniversalProfileCallPhoneNumberActionFragment();
            if (Intrinsics.m123810e(str, Constants.CHAT_NOW)) {
                ProfileStandardMessagingCard profileStandardMessagingCard = universalProfileHelpAndFeedbackMessagingCardFragment.getCard().getProfileStandardMessagingCard();
                String heading = universalProfileHelpAndFeedbackMessagingCardFragment.getCard().getProfileStandardMessagingCard().getHeading();
                cardData = new CardData(str, profileStandardMessagingCard, universalProfileRedirectAction2, universalProfileShowSheetActionFragment, universalProfileCallPhoneNumberActionFragment, rawValue, false, heading == null ? "" : heading, null, 320, null);
            } else if (Intrinsics.m123810e(str, Constants.BRAND_CALL)) {
                ProfileStandardMessagingCard profileStandardMessagingCard2 = universalProfileHelpAndFeedbackMessagingCardFragment.getCard().getProfileStandardMessagingCard();
                UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment2 = universalProfileHelpAndFeedbackMessagingCardFragment.getAction().getUniversalProfileCallPhoneNumberActionFragment();
                String phoneNumber = (universalProfileCallPhoneNumberActionFragment2 == null || (phone = universalProfileCallPhoneNumberActionFragment2.getPhone()) == null || (telURI = phone.getTelURI()) == null) ? null : telURI.getPhoneNumber();
                cardData = new CardData(str, profileStandardMessagingCard2, universalProfileRedirectAction2, universalProfileShowSheetActionFragment, universalProfileCallPhoneNumberActionFragment, rawValue, false, phoneNumber == null ? "" : phoneNumber, universalProfileHelpAndFeedbackMessagingCardFragment.getSheet() != null ? m167115v(universalProfileHelpAndFeedbackMessagingCardFragment.getSheet()) : null, 64, null);
            } else {
                cardData = new CardData(str, universalProfileHelpAndFeedbackMessagingCardFragment.getCard().getProfileStandardMessagingCard(), universalProfileRedirectAction2, universalProfileShowSheetActionFragment, universalProfileCallPhoneNumberActionFragment, rawValue, false, null, null, 448, null);
            }
            arrayList.add(cardData);
        }
        return arrayList;
    }

    /* renamed from: u */
    public static final C53316w m167114u(UniversalProfileHelpAndFeedbackFragment universalProfileHelpAndFeedbackFragment) {
        UniversalProfileHeading universalProfileHeading = universalProfileHelpAndFeedbackFragment.getHeading().getUniversalProfileHeading();
        String title = universalProfileHeading.getTitle();
        if (title == null) {
            title = "";
        }
        String description = universalProfileHeading.getDescription();
        return new C53316w(title, description != null ? description : "", m167113t(universalProfileHelpAndFeedbackFragment));
    }

    @NotNull
    /* renamed from: v */
    public static final SheetData m167115v(UniversalProfileHelpAndFeedbackMessagingCardFragment.Sheet sheet) {
        UniversalProfileCallLinksSheetFragment universalProfileCallLinksSheetFragment;
        UniversalProfileCallLinksSheetFragment universalProfileCallLinksSheetFragment2;
        List<UniversalProfileCallLinksSheetFragment.Row> listM196160c;
        UniversalProfilePhoneLinkRowFragment.Action action;
        UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment;
        List<UniversalProfileCallPhoneNumberActionFragment.Analytic> listM196195a;
        UniversalProfileCallPhoneNumberActionFragment.Analytic analytic;
        UniversalProfilePhoneLinkRowFragment.Heading heading;
        UniversalProfileSpannableText universalProfileSpannableText;
        UniversalProfilePhoneLinkRowFragment.LeadingIcon leadingIcon;
        UniversalProfilePhoneLinkRowFragment.Action action2;
        UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment2;
        UniversalProfileCallPhoneNumberActionFragment.Phone phone;
        TelURI telURI;
        UniversalProfileCallLinksSheetFragment universalProfileCallLinksSheetFragment3;
        UniversalProfileCallLinksSheetFragment.CancelButton cancelButton;
        UniversalProfileButton universalProfileButton;
        UniversalProfileButton.Action action3;
        List<UniversalProfileButton.Analytic> listM231203a;
        UniversalProfileButton.Analytic analytic2;
        ArrayList arrayList = new ArrayList();
        String title = null;
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = (sheet == null || (universalProfileCallLinksSheetFragment3 = sheet.getUniversalProfileCallLinksSheetFragment()) == null || (cancelButton = universalProfileCallLinksSheetFragment3.getCancelButton()) == null || (universalProfileButton = cancelButton.getUniversalProfileButton()) == null || (action3 = universalProfileButton.getAction()) == null || (listM231203a = action3.m231203a()) == null || (analytic2 = (UniversalProfileButton.Analytic) CollectionsKt.firstOrNull(listM231203a)) == null) ? null : analytic2.getUniversalProfileAnalyticEvent();
        if (sheet != null && (universalProfileCallLinksSheetFragment2 = sheet.getUniversalProfileCallLinksSheetFragment()) != null && (listM196160c = universalProfileCallLinksSheetFragment2.m196160c()) != null) {
            for (UniversalProfileCallLinksSheetFragment.Row row : listM196160c) {
                UniversalProfilePhoneLinkRowFragment universalProfilePhoneLinkRowFragment = row.getUniversalProfilePhoneLinkRowFragment();
                String phoneNumber = (universalProfilePhoneLinkRowFragment == null || (action2 = universalProfilePhoneLinkRowFragment.getAction()) == null || (universalProfileCallPhoneNumberActionFragment2 = action2.getUniversalProfileCallPhoneNumberActionFragment()) == null || (phone = universalProfileCallPhoneNumberActionFragment2.getPhone()) == null || (telURI = phone.getTelURI()) == null) ? null : telURI.getPhoneNumber();
                UniversalProfilePhoneLinkRowFragment universalProfilePhoneLinkRowFragment2 = row.getUniversalProfilePhoneLinkRowFragment();
                Icon icon = (universalProfilePhoneLinkRowFragment2 == null || (leadingIcon = universalProfilePhoneLinkRowFragment2.getLeadingIcon()) == null) ? null : leadingIcon.getIcon();
                UniversalProfilePhoneLinkRowFragment universalProfilePhoneLinkRowFragment3 = row.getUniversalProfilePhoneLinkRowFragment();
                String text = (universalProfilePhoneLinkRowFragment3 == null || (heading = universalProfilePhoneLinkRowFragment3.getHeading()) == null || (universalProfileSpannableText = heading.getUniversalProfileSpannableText()) == null) ? null : universalProfileSpannableText.getText();
                UniversalProfilePhoneLinkRowFragment universalProfilePhoneLinkRowFragment4 = row.getUniversalProfilePhoneLinkRowFragment();
                UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = (universalProfilePhoneLinkRowFragment4 == null || (action = universalProfilePhoneLinkRowFragment4.getAction()) == null || (universalProfileCallPhoneNumberActionFragment = action.getUniversalProfileCallPhoneNumberActionFragment()) == null || (listM196195a = universalProfileCallPhoneNumberActionFragment.m196195a()) == null || (analytic = (UniversalProfileCallPhoneNumberActionFragment.Analytic) CollectionsKt.firstOrNull(listM196195a)) == null) ? null : analytic.getUniversalProfileInteractionAnalyticEvent();
                if (icon != null) {
                    if (text == null) {
                        text = "";
                    }
                    if (phoneNumber == null) {
                        phoneNumber = "";
                    }
                    arrayList.add(new LinkData(text, phoneNumber, icon, universalProfileInteractionAnalyticEvent));
                }
            }
        }
        if (sheet != null && (universalProfileCallLinksSheetFragment = sheet.getUniversalProfileCallLinksSheetFragment()) != null) {
            title = universalProfileCallLinksSheetFragment.getTitle();
        }
        return new SheetData(title != null ? title : "", universalProfileAnalyticEvent, arrayList);
    }

    /* renamed from: w */
    public static final void m167116w(SheetData sheetData, final C20475j c20475j, InterfaceC88689q0 interfaceC88689q0) {
        C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: mw1.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C53311r.m167117x(c20475j);
            }
        }, C76975c.m241306c(-348717367, true, new e(sheetData, c20475j, interfaceC88689q0)), 0, 4, null), false, false, 6, null);
    }

    /* renamed from: x */
    public static final Unit m167117x(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }
}
