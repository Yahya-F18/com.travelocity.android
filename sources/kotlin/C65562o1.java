package kotlin;

import android.content.res.Configuration;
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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import kotlin.C36723b4;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliatesVideoUploadFormQuery;
import p378kc.AffiliatesErrorView;
import p378kc.AffiliatesNavigationBarFragment;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p378kc.AffiliatesVideoResponse;
import p378kc.AffiliatesVideoUploadFailureResponseFragment;
import p396l2.C42759h;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: AffiliateUploadVideoHome.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a9\u0010\t\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u000b\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lic/k$c;", "state", "Ljj1/b4;", "affiliateViewModel", "Lkotlin/Function0;", "", "onDismiss", "d", "(Ln0/d3;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "g", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.o1 */
/* loaded from: classes18.dex */
public final class C65562o1 {

    /* compiled from: AffiliateUploadVideoHome.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoHomeKt$AffiliateUploadVideoHome$1$1", m123675f = "AffiliateUploadVideoHome.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rj1.o1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f262678d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f262679e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f262680f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f262679e = c2738f2;
            this.f262680f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f262679e, this.f262680f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f262678d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f262679e.m10805e() == EnumC2743g2.Hidden) {
                this.f262680f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliateUploadVideoHome.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj1.o1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AffiliatesVideoUploadFormQuery.Data>> f262681d;

        /* renamed from: e */
        public final /* synthetic */ C36723b4 f262682e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f262683f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<AffiliatesVideoUploadFormQuery.Data>> interfaceC53426d3, C36723b4 c36723b4, Function0<Unit> function0) {
            this.f262681d = interfaceC53426d3;
            this.f262682e = c36723b4;
            this.f262683f = function0;
        }

        /* renamed from: a */
        public final void m205082a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1712623555, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoHome.<anonymous> (AffiliateUploadVideoHome.kt:51)");
            }
            C65562o1.m205080g(this.f262681d, this.f262682e, this.f262683f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m205082a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m205077d(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesVideoUploadFormQuery.Data>> state, @NotNull final C36723b4 affiliateViewModel, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(79800835);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(79800835, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoHome (AffiliateUploadVideoHome.kt:30)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(521286449);
            int i16 = i15 & 896;
            boolean z14 = i16 == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: rj1.m1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C65562o1.m205078e(onDismiss, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, true, interfaceC3048aMo12172C, 3078, 2);
            EnumC2743g2 enumC2743g2M10805e = c2738f2M10779j.m10805e();
            interfaceC3048aMo12172C.mo12271u(521292990);
            boolean zMo12203Q = (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c2738f2M10779j, onDismiss, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(enumC2743g2M10805e, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-1712623555, true, new b(state, affiliateViewModel, onDismiss), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoBottomSheet"), c2738f2M10779j, false, false, false, C65525g3.f262559a.m205008a(), interfaceC3048aMo12172C, 1600560 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 32);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65562o1.m205079f(state, affiliateViewModel, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final boolean m205078e(Function0 function0, EnumC2743g2 newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState != EnumC2743g2.Hidden) {
            return true;
        }
        function0.invoke();
        return true;
    }

    /* renamed from: f */
    public static final Unit m205079f(InterfaceC53426d3 interfaceC53426d3, C36723b4 c36723b4, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205077d(interfaceC53426d3, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m205080g(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesVideoUploadFormQuery.Data>> state, @NotNull C36723b4 affiliateViewModel, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C36723b4 c36723b4;
        final Function0<Unit> function0;
        AffiliatesVideoUploadFailureResponseFragment.NavigationBar navigationBar;
        AffiliatesVideoUploadFailureResponseFragment.ErrorView errorView;
        AffiliatesErrorView affiliatesErrorView;
        List<AffiliatesErrorView.Message> listM117831c;
        AffiliatesErrorView.Message message;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        AffiliatesVideoUploadFormQuery.AffiliatesVideo affiliatesVideo;
        AffiliatesVideoResponse affiliatesVideoResponse;
        AffiliatesVideoResponse.AffiliatesVideoUploadForm affiliatesVideoUploadForm;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(357836804);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c36723b4 = affiliateViewModel;
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(357836804, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.SubmitTravelVideo (AffiliateUploadVideoHome.kt:72)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp) - C18518c.f60317a.m48509y5(interfaceC3048aMo12172C, C18518c.f60318b))), "uploadVideoBottomSheetContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC76863d<AffiliatesVideoUploadFormQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1666087471);
                C65534i2.m205060b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                c36723b4 = affiliateViewModel;
                function0 = onDismiss;
            } else {
                AffiliatesNavigationBarFragment affiliatesNavigationBarFragment = null;
                affiliatesNavigationBarFragment = null;
                if (value instanceof AbstractC76863d.Success) {
                    interfaceC3048aMo12172C.mo12271u(1666195041);
                    AffiliatesVideoUploadFormQuery.Data dataMo240752a = state.getValue().mo240752a();
                    c36723b4 = affiliateViewModel;
                    C65543k1.m205065c(dataMo240752a != null ? dataMo240752a.getAffiliatesVideo() : null, c36723b4, onDismiss, interfaceC3048aMo12172C, i15 & 1008, 0);
                    function0 = onDismiss;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    c36723b4 = affiliateViewModel;
                    function0 = onDismiss;
                    interfaceC3048aMo12172C.mo12271u(1666473948);
                    AffiliatesVideoUploadFormQuery.Data dataMo240752a2 = state.getValue().mo240752a();
                    AffiliatesVideoUploadFailureResponseFragment affiliatesVideoUploadFailureResponseFragment = (dataMo240752a2 == null || (affiliatesVideo = dataMo240752a2.getAffiliatesVideo()) == null || (affiliatesVideoResponse = affiliatesVideo.getAffiliatesVideoResponse()) == null || (affiliatesVideoUploadForm = affiliatesVideoResponse.getAffiliatesVideoUploadForm()) == null) ? null : affiliatesVideoUploadForm.getAffiliatesVideoUploadFailureResponseFragment();
                    String text = (affiliatesVideoUploadFailureResponseFragment == null || (errorView = affiliatesVideoUploadFailureResponseFragment.getErrorView()) == null || (affiliatesErrorView = errorView.getAffiliatesErrorView()) == null || (listM117831c = affiliatesErrorView.m117831c()) == null || (message = listM117831c.get(0)) == null || (affiliatesSpannableText = message.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(listM119443b, 0)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
                    if (affiliatesVideoUploadFailureResponseFragment != null && (navigationBar = affiliatesVideoUploadFailureResponseFragment.getNavigationBar()) != null) {
                        affiliatesNavigationBarFragment = navigationBar.getAffiliatesNavigationBarFragment();
                    }
                    C65509d2.m204966g(affiliatesNavigationBarFragment, text, function0, interfaceC3048aMo12172C, i15 & 896);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65562o1.m205081h(state, c36723b4, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m205081h(InterfaceC53426d3 interfaceC53426d3, C36723b4 c36723b4, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205080g(interfaceC53426d3, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
