package dj2;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import cd2.Resource;
import cj2.C8290c;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import dj2.C22176o;
import du3.C23268a;
import jj2.C37004c;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DestinationInput;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import oe2.C57401h;
import org.jetbrains.annotations.NotNull;
import p447nh.PhotosSocialInteractionElement;
import p447nh.SocialInteractionElementAnalyticEvent;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68036l;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;

/* compiled from: PhotosSocialInteraction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\u000b\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lnh/g;", "photosSocialInteractionElement", "", "n", "(Lnh/g;Landroidx/compose/runtime/a;I)V", "Ln0/d3;", "Luz2/d;", "Llh/c$b;", "state", "Lkotlin/Function0;", "onClose", "h", "(Ln0/d3;Lnh/g;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "loadingStartMillis", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.o */
/* loaded from: classes2.dex */
public final class C22176o {

    /* compiled from: PhotosSocialInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.PhotosSocialInteractionKt$PhotosQuickPreview$1$1", m123675f = "PhotosSocialInteraction.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76621d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Long> f76622e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Long> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f76622e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f76622e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76621d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C22176o.m64902k(this.f76622e, Boxing.m123673e(System.currentTimeMillis()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhotosSocialInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.PhotosSocialInteractionKt$PhotosQuickPreview$3$1", m123675f = "PhotosSocialInteraction.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76623d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCardData f76624e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC74583o f76625f;

        /* renamed from: g */
        public final /* synthetic */ C57401h f76626g;

        /* renamed from: h */
        public final /* synthetic */ ContextInput f76627h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LodgingCardData lodgingCardData, AbstractC74583o abstractC74583o, C57401h c57401h, ContextInput contextInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f76624e = lodgingCardData;
            this.f76625f = abstractC74583o;
            this.f76626g = c57401h;
            this.f76627h = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f76624e, this.f76625f, this.f76626g, this.f76627h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76623d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LodgingCardData lodgingCardData = this.f76624e;
            if (lodgingCardData != null) {
                AbstractC74583o abstractC74583o = this.f76625f;
                C57401h c57401h = this.f76626g;
                ContextInput contextInput = this.f76627h;
                abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322594y0.getId());
                C57401h.m179248J3(c57401h, lodgingCardData, contextInput, null, 4, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhotosSocialInteraction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dj2.o$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PhotosSocialInteractionElement f76628d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f76629e;

        public c(PhotosSocialInteractionElement photosSocialInteractionElement, C20475j c20475j) {
            this.f76628d = photosSocialInteractionElement;
            this.f76629e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m64912h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m64913g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1023329792, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.PhotosSocialInteraction.<anonymous>.<anonymous>.<anonymous> (PhotosSocialInteraction.kt:83)");
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            String propertyId = this.f76628d.getPropertyId();
            Intrinsics.m123812g(propertyId);
            DestinationInput destinationInput = new DestinationInput(null, null, null, null, companion.m146518b(C41062e.m123518e(propertyId)), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null);
            PhotosSocialInteractionElement photosSocialInteractionElement = this.f76628d;
            interfaceC3048a.mo12271u(338309662);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f76629e);
            final C20475j c20475j = this.f76629e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dj2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22176o.c.m64912h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C22153i0.m64865b(null, null, null, null, destinationInput, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, photosSocialInteractionElement, (Function0) objMo12199O, interfaceC3048a, 0, 0, 0, 1048559);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64913g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x021a  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64899h(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p408lh.PropertyLodgingCardQuery.Data>> r25, @org.jetbrains.annotations.NotNull final p447nh.PhotosSocialInteractionElement r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29) {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj2.C22176o.m64899h(n0.d3, nh.g, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: i */
    public static final InterfaceC53449i1 m64900i() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: j */
    public static final Long m64901j(InterfaceC53449i1<Long> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: k */
    public static final void m64902k(InterfaceC53449i1<Long> interfaceC53449i1, Long l14) {
        interfaceC53449i1.setValue(l14);
    }

    /* renamed from: l */
    public static final Unit m64903l(LodgingCardData lodgingCardData, Context context, Function0 function0, AbstractC7918j1 it) {
        CardLinkData cardLink;
        Resource resource;
        Intrinsics.checkNotNullParameter(it, "it");
        C8290c.m33987b(C8290c.f42521a, context, String.valueOf((lodgingCardData == null || (cardLink = lodgingCardData.getCardLink()) == null || (resource = cardLink.getResource()) == null) ? null : resource.getValue()), false, false, false, false, false, 124, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m64904m(InterfaceC53426d3 interfaceC53426d3, PhotosSocialInteractionElement photosSocialInteractionElement, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64899h(interfaceC53426d3, photosSocialInteractionElement, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m64905n(@NotNull final PhotosSocialInteractionElement photosSocialInteractionElement, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(photosSocialInteractionElement, "photosSocialInteractionElement");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1573705329);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(photosSocialInteractionElement) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1573705329, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.PhotosSocialInteraction (PhotosSocialInteraction.kt:70)");
            }
            final C37004c c37004c = new C37004c(C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())));
            PhotosSocialInteractionElement.Analytics analytics = photosSocialInteractionElement.getAnalytics();
            final SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent = analytics != null ? analytics.getSocialInteractionElementAnalyticEvent() : null;
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-1948137995);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1948132386);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(photosSocialInteractionElement) | interfaceC3048aMo12172C.mo12268t(socialInteractionElementAnalyticEvent) | interfaceC3048aMo12172C.mo12203Q(c37004c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dj2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22176o.m64906o(c20475j, socialInteractionElementAnalyticEvent, photosSocialInteractionElement, c37004c);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            interfaceC3048aMo12172C.mo12271u(-1948097113);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(photosSocialInteractionElement);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: dj2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22176o.m64907p(photosSocialInteractionElement, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM8471d, true, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18470y.m46503d(C68036l.m213517a(context, photosSocialInteractionElement.getPrimaryIcon().getToken()), EnumC59867a.f237977h, FocusableKt.m6657c(C3519q2.m15206a(companion, "photosIconTestTag"), false, null, 2, null), null, C18516a.f60310a.m48087zg(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 432, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "photoLabelTestTag");
            interfaceC3048aMo12172C.mo12271u(1722120453);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: dj2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22176o.m64908q((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(photosSocialInteractionElement.getPrimaryText(), new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O3), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22176o.m64909r(photosSocialInteractionElement, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m64906o(C20475j c20475j, SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent, PhotosSocialInteractionElement photosSocialInteractionElement, C37004c c37004c) {
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(-1023329792, true, new c(photosSocialInteractionElement, c20475j)), 0, 5, null), false, false, 2, null);
        if (socialInteractionElementAnalyticEvent != null) {
            c37004c.m110558j("Travel Video", socialInteractionElementAnalyticEvent.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m64907p(PhotosSocialInteractionElement photosSocialInteractionElement, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(semantics, photosSocialInteractionElement.getAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m64908q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m64909r(PhotosSocialInteractionElement photosSocialInteractionElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64905n(photosSocialInteractionElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
