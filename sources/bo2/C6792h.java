package bo2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2844z0;
import androidx.compose.material.EnumC2708a1;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bo2.C6792h;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import defpackage.C31124h0;
import f00.ReviewCollectionCard;
import f00.ReviewCollectionSheet;
import ge.EgdsStandardLink;
import hq1.C32718a;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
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
import md0.um0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62201c;
import qq1.C62919e0;
import qq1.C62931l;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: RecentTripReviewSheet.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lf00/v0;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material/z0;", "state", "Lkotlin/Function1;", "", "", "onLinkClicked", "Lkotlin/Function0;", "onDismissRequest", "j", "(Lf00/v0;Landroidx/compose/ui/Modifier;Landroidx/compose/material/z0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "k", "(Lf00/v0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lf00/k0;", "h", "(Lf00/k0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcd3/d;", "style", "p", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/z0;Lcd3/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "reviews_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bo2.h */
/* loaded from: classes2.dex */
public final class C6792h {

    /* compiled from: RecentTripReviewSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bo2.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ReviewCollectionCard f35536d;

        public a(ReviewCollectionCard reviewCollectionCard) {
            this.f35536d = reviewCollectionCard;
        }

        /* renamed from: a */
        public final void m29320a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-898619935, i14, -1, "com.eg.shareduicomponents.reviews.collection.RecentTripReviewContent.<anonymous>.<anonymous> (RecentTripReviewSheet.kt:173)");
            }
            C62931l.m195906b(null, this.f35536d.getSubHeading().getEgdsHeading(), null, um0.f202306m, 0, interfaceC3048a, 3072, 21);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29320a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RecentTripReviewSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bo2.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ReviewCollectionCard f35537d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f35538e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f35539f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ReviewCollectionCard reviewCollectionCard, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1) {
            this.f35537d = reviewCollectionCard;
            this.f35538e = interfaceC74590v;
            this.f35539f = function1;
        }

        /* renamed from: i */
        public static final Unit m29323i(ReviewCollectionCard.RatingLink ratingLink, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = ratingLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m29324k(InterfaceC74590v interfaceC74590v, ReviewCollectionCard reviewCollectionCard, Function1 function1, ReviewCollectionCard.RatingLink ratingLink) {
            interfaceC74590v.track(C31124h0.m92807e(reviewCollectionCard.getOrderNumber()), reviewCollectionCard.getOpenedAnalytics());
            function1.invoke(ratingLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getValue());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m29325h(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1054400756, i14, -1, "com.eg.shareduicomponents.reviews.collection.RecentTripReviewContent.<anonymous>.<anonymous> (RecentTripReviewSheet.kt:182)");
            }
            C2008g.f fVarM7425f = C2008g.f10113a.m7425f();
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            final ReviewCollectionCard reviewCollectionCard = this.f35537d;
            final InterfaceC74590v interfaceC74590v = this.f35538e;
            final Function1<String, Unit> function1 = this.f35539f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7425f, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            List<ReviewCollectionCard.RatingLink> listM77648g = reviewCollectionCard.m77648g();
            interfaceC3048a2.mo12271u(-575336755);
            if (listM77648g != null) {
                interfaceC3048a2.mo12271u(-575334770);
                int i15 = 0;
                for (Object obj : listM77648g) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        C41063f.m123537x();
                    }
                    final ReviewCollectionCard.RatingLink ratingLink = (ReviewCollectionCard.RatingLink) obj;
                    EgdsStandardLink.LinkIcon linkIcon = ratingLink.getEgdsStandardLink().getLinkIcon();
                    Icon icon = linkIcon != null ? linkIcon.getIcon() : null;
                    interfaceC3048a2.mo12271u(-575331146);
                    if (icon != null) {
                        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ReviewStarIcon-" + i15);
                        interfaceC3048a2.mo12271u(-214168907);
                        boolean zMo12203Q = interfaceC3048a2.mo12203Q(ratingLink);
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: bo2.i
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return C6792h.b.m29323i(ratingLink, (InterfaceC77038w) obj2);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        interfaceC3048a2.mo12262r();
                        Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                        boolean z14 = !ratingLink.getEgdsStandardLink().getDisabled();
                        interfaceC3048a2.mo12271u(-214110555);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                        if (objMo12199O2 == companion2.m12453a()) {
                            objMo12199O2 = C0015k.m16a();
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O2;
                        interfaceC3048a2.mo12262r();
                        interfaceC3048a2.mo12271u(-214147009);
                        boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12203Q(reviewCollectionCard) | interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12203Q(ratingLink);
                        Object objMo12199O3 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == companion2.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: bo2.j
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C6792h.b.m29324k(interfaceC74590v, reviewCollectionCard, function1, ratingLink);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O3);
                        }
                        interfaceC3048a2.mo12262r();
                        C62963h.m195963d(C2258n.m8469b(modifierM241498f, interfaceC0016l, null, z14, null, null, (Function0) objMo12199O3, 8, null), C62963h.m195969j(icon, null, null, 3, null), null, null, null, null, interfaceC3048a2, C62959d.f251130g << 3, 60);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                    i15 = i16;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29325h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RecentTripReviewSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bo2.h$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ReviewCollectionSheet f35540d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f35541e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f35542f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(ReviewCollectionSheet reviewCollectionSheet, Modifier modifier, Function1<? super String, Unit> function1) {
            this.f35540d = reviewCollectionSheet;
            this.f35541e = modifier;
            this.f35542f = function1;
        }

        /* renamed from: a */
        public final void m29326a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-405978602, i14, -1, "com.eg.shareduicomponents.reviews.collection.RecentTripReviewSheet.<anonymous> (RecentTripReviewSheet.kt:84)");
            }
            C6792h.m29312k(this.f35540d, this.f35541e, this.f35542f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29326a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RecentTripReviewSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bo2.h$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2844z0 f35543d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7990d f35544e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f35545f;

        /* compiled from: RecentTripReviewSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.reviews.collection.RecentTripReviewSheetKt$SheetAdapter$2$1$1", m123675f = "RecentTripReviewSheet.kt", m123676l = {279, 283}, m123677m = "invokeSuspend")
        /* renamed from: bo2.h$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f35546d;

            /* renamed from: e */
            public final /* synthetic */ C2844z0 f35547e;

            /* renamed from: f */
            public final /* synthetic */ C2738f2 f35548f;

            /* compiled from: RecentTripReviewSheet.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: bo2.h$d$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89329a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f35549a;

                static {
                    int[] iArr = new int[EnumC2708a1.values().length];
                    try {
                        iArr[EnumC2708a1.Open.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC2708a1.Closed.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f35549a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2844z0 c2844z0, C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f35547e = c2844z0;
                this.f35548f = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f35547e, this.f35548f, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r5.m10810j(r4) == r0) goto L19;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
            
                if (r5.m10814n(r4) == r0) goto L19;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
            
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
                    int r1 = r4.f35546d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1a
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L12
                Le:
                    kotlin.ResultKt.m122984b(r5)
                    goto L4b
                L12:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1a:
                    kotlin.ResultKt.m122984b(r5)
                    androidx.compose.material.z0 r5 = r4.f35547e
                    androidx.compose.material.a1 r5 = r5.m11374e()
                    int[] r1 = bo2.C6792h.d.a.C89329a.f35549a
                    int r5 = r5.ordinal()
                    r5 = r1[r5]
                    if (r5 == r3) goto L40
                    if (r5 != r2) goto L3a
                    androidx.compose.material.f2 r5 = r4.f35548f
                    r4.f35546d = r2
                    java.lang.Object r4 = r5.m10810j(r4)
                    if (r4 != r0) goto L4b
                    goto L4a
                L3a:
                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                    r4.<init>()
                    throw r4
                L40:
                    androidx.compose.material.f2 r5 = r4.f35548f
                    r4.f35546d = r3
                    java.lang.Object r4 = r5.m10814n(r4)
                    if (r4 != r0) goto L4b
                L4a:
                    return r0
                L4b:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: bo2.C6792h.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: RecentTripReviewSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.reviews.collection.RecentTripReviewSheetKt$SheetAdapter$2$2$1", m123675f = "RecentTripReviewSheet.kt", m123676l = {291, 295, 299}, m123677m = "invokeSuspend")
        /* renamed from: bo2.h$d$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f35550d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f35551e;

            /* renamed from: f */
            public final /* synthetic */ C2844z0 f35552f;

            /* compiled from: RecentTripReviewSheet.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: bo2.h$d$b$a */
            public /* synthetic */ class a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f35553a;

                static {
                    int[] iArr = new int[EnumC2743g2.values().length];
                    try {
                        iArr[EnumC2743g2.Expanded.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC2743g2.HalfExpanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC2743g2.Hidden.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f35553a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2738f2 c2738f2, C2844z0 c2844z0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f35551e = c2738f2;
                this.f35552f = c2844z0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f35551e, this.f35552f, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
            
                if (r6.m11371b(r5) == r0) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
            
                if (r6.m11376g(r5) == r0) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
            
                if (r6.m11376g(r5) == r0) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r5.f35550d
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L1d
                    if (r1 == r4) goto L11
                    if (r1 == r3) goto L11
                    if (r1 != r2) goto L15
                L11:
                    kotlin.ResultKt.m122984b(r6)
                    goto L5b
                L15:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L1d:
                    kotlin.ResultKt.m122984b(r6)
                    androidx.compose.material.f2 r6 = r5.f35551e
                    androidx.compose.material.g2 r6 = r6.m10805e()
                    int[] r1 = bo2.C6792h.d.b.a.f35553a
                    int r6 = r6.ordinal()
                    r6 = r1[r6]
                    if (r6 == r4) goto L50
                    if (r6 == r3) goto L45
                    if (r6 != r2) goto L3f
                    androidx.compose.material.z0 r6 = r5.f35552f
                    r5.f35550d = r2
                    java.lang.Object r5 = r6.m11371b(r5)
                    if (r5 != r0) goto L5b
                    goto L5a
                L3f:
                    kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                    r5.<init>()
                    throw r5
                L45:
                    androidx.compose.material.z0 r6 = r5.f35552f
                    r5.f35550d = r3
                    java.lang.Object r5 = r6.m11376g(r5)
                    if (r5 != r0) goto L5b
                    goto L5a
                L50:
                    androidx.compose.material.z0 r6 = r5.f35552f
                    r5.f35550d = r4
                    java.lang.Object r5 = r6.m11376g(r5)
                    if (r5 != r0) goto L5b
                L5a:
                    return r0
                L5b:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: bo2.C6792h.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public d(C2844z0 c2844z0, AbstractC7990d abstractC7990d, Modifier modifier) {
            this.f35543d = c2844z0;
            this.f35544e = abstractC7990d;
            this.f35545f = modifier;
        }

        /* renamed from: a */
        public final void m29327a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1071152342, i14, -1, "com.eg.shareduicomponents.reviews.collection.SheetAdapter.<anonymous> (RecentTripReviewSheet.kt:258)");
            }
            C2738f2 c2738f2M10779j = C2733e2.m10779j(this.f35543d.m11373d() == EnumC2708a1.Open ? EnumC2743g2.Expanded : EnumC2743g2.Hidden, null, null, true, interfaceC3048a, 3072, 6);
            EnumC2708a1 enumC2708a1M11374e = this.f35543d.m11374e();
            interfaceC3048a.mo12271u(-1248699557);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f35543d) | interfaceC3048a.mo12203Q(c2738f2M10779j);
            C2844z0 c2844z0 = this.f35543d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c2844z0, c2738f2M10779j, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(enumC2708a1M11374e, (Function2) objMo12199O, interfaceC3048a, 0);
            EnumC2743g2 enumC2743g2M10805e = c2738f2M10779j.m10805e();
            interfaceC3048a.mo12271u(-1248687806);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c2738f2M10779j) | interfaceC3048a.mo12268t(this.f35543d);
            C2844z0 c2844z02 = this.f35543d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(c2738f2M10779j, c2844z02, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(enumC2743g2M10805e, (Function2) objMo12199O2, interfaceC3048a, 0);
            C87004d.m273024e(this.f35544e, this.f35545f, c2738f2M10779j, false, false, false, null, interfaceC3048a, 221184 | AbstractC7990d.f41022c | (C2738f2.f14586e << 6), 72);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29327a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m29309h(@NotNull ReviewCollectionCard data, @NotNull final Modifier modifier, @NotNull Function1<? super String, Unit> onLinkClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final ReviewCollectionCard reviewCollectionCard;
        final Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1878520709);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = onLinkClicked;
            reviewCollectionCard = data;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1878520709, i15, -1, "com.eg.shareduicomponents.reviews.collection.RecentTripReviewContent (RecentTripReviewSheet.kt:124)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "RecentTripReviewContent");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7566a(modifierM15206a, c18518c.m48263T4(interfaceC3048aMo12172C, i16), c18518c.m48175I4(interfaceC3048aMo12172C, i16)), 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48163H0(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7555a = C2042r0.m7555a(companion3, EnumC2048t0.Min);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18399a0.m45666b(new AbstractC62206h.Remote(data.getImage().getImage().m120543g(), true, null, false, 12, null), C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion3, 1.0f, false, 2, null), "RecentTripReviewImage"), data.getImage().getImage().m120541e(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), C32718a.m96931e(data.getImage().getImage().m120540d(), null, 1, null), new EGDSImageRoundCorner(null, null, 3, null), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1769472, 0, 8064);
            Modifier modifierM7573h2 = C2043r1.m7573h(C3519q2.m15206a(c2038p1.mo7513c(C1998d1.m7348k(InterfaceC2035o1.m7538e(c2038p1, companion3, 2.0f, false, 2, null), c18518c.m48183J4(interfaceC3048aMo12172C, i16)), companion.m12809l()), "RecentTripReviewDetails"), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h2);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            C62919e0.m195855b(null, data.getHeading().getEgdsStylizedText(), 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48215N4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C62919e0.m195855b(null, data.getDescription().getEgdsStylizedText(), 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48163H0(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            reviewCollectionCard = data;
            function1 = onLinkClicked;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241308e(-898619935, true, new a(reviewCollectionCard), interfaceC3048aMo12172C, 54)), null, new EGDSCardContent(true, null, C76975c.m241308e(-1054400756, true, new b(reviewCollectionCard, interfaceC74590vM234673a, function1), interfaceC3048aMo12172C, 54), 2, null), null, EnumC68178c.f272728e, false, false, 106, null), C2043r1.m7573h(companion3, 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bo2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6792h.m29310i(reviewCollectionCard, modifier, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m29310i(ReviewCollectionCard reviewCollectionCard, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29309h(reviewCollectionCard, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m29311j(@NotNull final ReviewCollectionSheet data, @NotNull final Modifier modifier, @NotNull final C2844z0 state, @NotNull final Function1<? super String, Unit> onLinkClicked, @NotNull Function0<Unit> onDismissRequest, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1492483836);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(state) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissRequest) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismissRequest;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1492483836, i15, -1, "com.eg.shareduicomponents.reviews.collection.RecentTripReviewSheet (RecentTripReviewSheet.kt:63)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "RecentTripReviewSheet");
            interfaceC3048a2 = interfaceC3048aMo12172C;
            boolean z14 = true;
            int i16 = i15;
            AbstractC7990d.e eVar = new AbstractC7990d.e("", onDismissRequest, C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048aMo12172C, 0), null, null, null, true, C76975c.m241308e(-405978602, true, new c(data, modifier, onLinkClicked), interfaceC3048aMo12172C, 54), 56, null);
            function0 = onDismissRequest;
            interfaceC3048a2.mo12271u(-6285372);
            if ((i16 & 57344) != 16384) {
                z14 = false;
            }
            boolean zMo12203Q = z14 | interfaceC3048a2.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a2.mo12203Q(data);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: bo2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6792h.m29313l(function0, interfaceC74590vM234673a, data);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            m29317p(modifierM15206a, state, eVar, (Function0) objMo12199O, interfaceC3048a2, ((i16 >> 3) & 112) | 6 | (AbstractC7990d.e.f41035o << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function02 = function0;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bo2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6792h.m29314m(data, modifier, state, onLinkClicked, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final void m29312k(@NotNull final ReviewCollectionSheet data, @NotNull final Modifier modifier, @NotNull final Function1<? super String, Unit> onLinkClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(485602076);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(485602076, i16, -1, "com.eg.shareduicomponents.reviews.collection.RecentTripReviewSheet (RecentTripReviewSheet.kt:98)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-6254054);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: bo2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6792h.m29315n(interfaceC74590vM234673a, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(companion, "RecentTripsReviewSheet", false, false, (Function0) objMo12199O, 4, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245677h);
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
            C62931l.m195906b(null, data.getHeading().getEgdsHeading(), null, um0.f202304k, 0, interfaceC3048aMo12172C, 3072, 21);
            m29309h(data.getCard().getReviewCollectionCard(), modifier, onLinkClicked, interfaceC3048aMo12172C, i16 & 1008);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bo2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6792h.m29316o(data, modifier, onLinkClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m29313l(Function0 function0, InterfaceC74590v interfaceC74590v, ReviewCollectionSheet reviewCollectionSheet) {
        function0.invoke();
        interfaceC74590v.track(C31124h0.m92806d(reviewCollectionSheet.getCard().getReviewCollectionCard().getOrderNumber()), reviewCollectionSheet.getClosedAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m29314m(ReviewCollectionSheet reviewCollectionSheet, Modifier modifier, C2844z0 c2844z0, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29311j(reviewCollectionSheet, modifier, c2844z0, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m29315n(InterfaceC74590v interfaceC74590v, ReviewCollectionSheet reviewCollectionSheet) {
        interfaceC74590v.track(C31124h0.m92808f(reviewCollectionSheet.getCard().getReviewCollectionCard().getOrderNumber()), reviewCollectionSheet.getPresentedAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m29316o(ReviewCollectionSheet reviewCollectionSheet, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29312k(reviewCollectionSheet, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29317p(androidx.compose.p019ui.Modifier r13, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2844z0 r14, @org.jetbrains.annotations.NotNull final cd3.AbstractC7990d r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bo2.C6792h.m29317p(androidx.compose.ui.Modifier, androidx.compose.material.z0, cd3.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m29318q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m29319r(Modifier modifier, C2844z0 c2844z0, AbstractC7990d abstractC7990d, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m29317p(modifier, c2844z0, abstractC7990d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
