package i22;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f22.InterfaceC26297a;
import g22.C28777k1;
import i22.C33536c;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mc2;
import md0.mu0;
import md0.pu0;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import vq1.C78233p;
import vq1.ComposableSize;
import y12.ClientSideAnalytics;
import y12.ExperimentalAction;
import y12.ExperimentalAnalytics;
import y12.ExperimentalModal;
import y12.FlexContainer;
import y12.ImpressionTrackerConfig;
import z12.C86512i;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003¢\u0006\u0002\b\u00042\u0019\b\u0002\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u00020\f*\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0015\u001a\u00020\u0014*\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u00020\u0017*\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a;\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#\u001a+\u0010'\u001a\u00020\u0000*\u00020\u00002\u000e\u0010&\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010+\u001a\u00020**\u00020)H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010.\u001a\u00020-*\u00020\u0001H\u0000¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "expression", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "ifTrue", "ifFalse", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "e", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Lmd0/mu0;", "Landroidx/compose/ui/c$c;", "l", "(Lmd0/mu0;)Landroidx/compose/ui/c$c;", "Ly12/v;", "Landroidx/compose/foundation/layout/g$m;", "n", "(Ly12/v;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/g$m;", "Lmd0/pu0;", "Landroidx/compose/ui/c$b;", "k", "(Lmd0/pu0;)Landroidx/compose/ui/c$b;", "Landroidx/compose/foundation/layout/g$e;", "m", "(Ly12/v;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/g$e;", "", "viewHeight", "viewWidth", "Ly12/d0;", "Lcom/eg/shareduicomponents/fastTrack/domain/ImpressionContainer;", "impression", "Lf22/a;", "viewModel", "d", "(Landroidx/compose/ui/Modifier;IILy12/d0;Lf22/a;)Landroidx/compose/ui/Modifier;", "Ly12/m;", "Lcom/eg/shareduicomponents/fastTrack/domain/ActionContainer;", "action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ly12/m;Lf22/a;)Landroidx/compose/ui/Modifier;", "Lmd0/mc2;", "Lnd3/t;", "o", "(Lmd0/mc2;)Lnd3/t;", "Landroidx/compose/material/g2;", "p", "(Z)Landroidx/compose/material/g2;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i22.c */
/* loaded from: classes19.dex */
public final class C33536c {

    /* compiled from: Extensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i22.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f126688a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f126689b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f126690c;

        static {
            int[] iArr = new int[mu0.values().length];
            try {
                iArr[mu0.f195990g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[mu0.f195991h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[mu0.f195992i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[mu0.f195993j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[mu0.f195994k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[mu0.f195995l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f126688a = iArr;
            int[] iArr2 = new int[pu0.values().length];
            try {
                iArr2[pu0.f197947g.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[pu0.f197948h.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[pu0.f197949i.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[pu0.f197950j.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            f126689b = iArr2;
            int[] iArr3 = new int[mc2.values().length];
            try {
                iArr3[mc2.f195666g.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[mc2.f195667h.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[mc2.f195668i.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[mc2.f195669j.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[mc2.f195670k.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            f126690c = iArr3;
        }
    }

    /* compiled from: Extensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i22.c$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ ExperimentalAction f126691d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26297a f126692e;

        public b(ExperimentalAction experimentalAction, InterfaceC26297a interfaceC26297a) {
            this.f126691d = experimentalAction;
            this.f126692e = interfaceC26297a;
        }

        /* renamed from: h */
        public static final Unit m99633h(ExperimentalAction experimentalAction, InterfaceC26297a interfaceC26297a, InterfaceC53449i1 interfaceC53449i1) {
            ExperimentalAnalytics analytics = experimentalAction.getAnalytics();
            if (analytics != null) {
                interfaceC26297a.mo78035q0(analytics.getClient());
            }
            interfaceC26297a.onAction(new AbstractC5880b.OnElementClick(experimentalAction));
            ExperimentalModal modal = experimentalAction.getData().getAction().getModal();
            if (modal != null) {
                interfaceC53449i1.setValue(modal.getId());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m99634g(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1647658658);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1647658658, i14, -1, "com.eg.shareduicomponents.fastTrack.utils.addClickableAction.<anonymous> (Extensions.kt:137)");
            }
            if (this.f126691d == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return composed;
            }
            interfaceC3048a.mo12271u(-2002415428);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            C28777k1.m85733B(interfaceC53449i1, composed, this.f126692e, interfaceC3048a, ((i14 << 3) & 112) | 6, 0);
            Boolean disabled = this.f126691d.getData().getDisabled();
            boolean z14 = true;
            if (disabled != null && disabled.booleanValue()) {
                z14 = false;
            }
            String text = this.f126691d.getData().getText();
            interfaceC3048a.mo12271u(-2002407249);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f126691d) | interfaceC3048a.mo12203Q(this.f126692e);
            final ExperimentalAction experimentalAction = this.f126691d;
            final InterfaceC26297a interfaceC26297a = this.f126692e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: i22.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33536c.b.m99633h(experimentalAction, interfaceC26297a, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(composed, z14, text, null, (Function0) objMo12199O2, 4, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM8471d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m99634g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: Extensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i22.c$c */
    public static final class c implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ ImpressionTrackerConfig f126693d;

        /* renamed from: e */
        public final /* synthetic */ int f126694e;

        /* renamed from: f */
        public final /* synthetic */ int f126695f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC26297a f126696g;

        public c(ImpressionTrackerConfig impressionTrackerConfig, int i14, int i15, InterfaceC26297a interfaceC26297a) {
            this.f126693d = impressionTrackerConfig;
            this.f126694e = i14;
            this.f126695f = i15;
            this.f126696g = interfaceC26297a;
        }

        /* renamed from: h */
        public static final Unit m99636h(InterfaceC26297a interfaceC26297a, ClientSideAnalytics clientSideAnalytics) {
            interfaceC26297a.mo78035q0(clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m99637g(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            final ClientSideAnalytics impressionAnalytics;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1884078052);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1884078052, i14, -1, "com.eg.shareduicomponents.fastTrack.utils.addImpressionAnalytics.<anonymous> (Extensions.kt:115)");
            }
            ImpressionTrackerConfig impressionTrackerConfig = this.f126693d;
            if (impressionTrackerConfig == null || (impressionAnalytics = impressionTrackerConfig.getImpressionAnalytics()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return composed;
            }
            ComposableSize composableSize = new ComposableSize(this.f126694e, this.f126695f);
            String linkName = impressionAnalytics.getLinkName();
            boolean trackOnce = this.f126693d.getTrackOnce();
            interfaceC3048a.mo12271u(1055633775);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f126696g) | interfaceC3048a.mo12203Q(impressionAnalytics);
            final InterfaceC26297a interfaceC26297a = this.f126696g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i22.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33536c.c.m99636h(interfaceC26297a, impressionAnalytics);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(composed, linkName, composableSize, trackOnce, false, false, null, (Function0) objMo12199O, 48, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM245735z;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m99637g(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m99618c(@NotNull Modifier modifier, ExperimentalAction experimentalAction, @NotNull InterfaceC26297a viewModel) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return C3093f.m12880c(modifier, null, new b(experimentalAction, viewModel), 1, null);
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m99619d(@NotNull Modifier modifier, int i14, int i15, ImpressionTrackerConfig impressionTrackerConfig, @NotNull InterfaceC26297a viewModel) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return C3093f.m12880c(modifier, null, new c(impressionTrackerConfig, i14, i15, viewModel), 1, null);
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m99620e(@NotNull Modifier modifier, boolean z14, @NotNull Modifier ifTrue, @NotNull Modifier ifFalse) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(ifTrue, "ifTrue");
        Intrinsics.checkNotNullParameter(ifFalse, "ifFalse");
        if (z14) {
            return modifier.then(ifTrue);
        }
        if (z14) {
            throw new NoWhenBranchMatchedException();
        }
        return modifier.then(ifFalse);
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m99621f(@NotNull Modifier modifier, boolean z14, @NotNull Function1<? super Modifier, ? extends Modifier> ifTrue, @NotNull Function1<? super Modifier, ? extends Modifier> ifFalse) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(ifTrue, "ifTrue");
        Intrinsics.checkNotNullParameter(ifFalse, "ifFalse");
        if (z14) {
            return modifier.then(ifTrue.invoke(Modifier.INSTANCE));
        }
        if (z14) {
            throw new NoWhenBranchMatchedException();
        }
        return modifier.then(ifFalse.invoke(Modifier.INSTANCE));
    }

    /* renamed from: g */
    public static /* synthetic */ Modifier m99622g(Modifier modifier, boolean z14, Modifier modifier2, Modifier modifier3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            modifier2 = modifier;
        }
        if ((i14 & 4) != 0) {
            modifier3 = modifier;
        }
        return m99620e(modifier, z14, modifier2, modifier3);
    }

    /* renamed from: h */
    public static /* synthetic */ Modifier m99623h(Modifier modifier, boolean z14, Function1 function1, Function1 function12, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = new Function1() { // from class: i22.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C33536c.m99624i((Modifier) obj2);
                }
            };
        }
        if ((i14 & 4) != 0) {
            function12 = new Function1() { // from class: i22.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C33536c.m99625j((Modifier) obj2);
                }
            };
        }
        return m99621f(modifier, z14, function1, function12);
    }

    /* renamed from: i */
    public static final Modifier m99624i(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return modifier;
    }

    /* renamed from: j */
    public static final Modifier m99625j(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return modifier;
    }

    @NotNull
    /* renamed from: k */
    public static final InterfaceC3070c.b m99626k(pu0 pu0Var) {
        int i14 = pu0Var == null ? -1 : a.f126689b[pu0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? InterfaceC3070c.INSTANCE.m12808k() : InterfaceC3070c.INSTANCE.m12808k() : InterfaceC3070c.INSTANCE.m12808k() : InterfaceC3070c.INSTANCE.m12807j() : InterfaceC3070c.INSTANCE.m12804g();
    }

    @NotNull
    /* renamed from: l */
    public static final InterfaceC3070c.c m99627l(mu0 mu0Var) {
        switch (mu0Var == null ? -1 : a.f126688a[mu0Var.ordinal()]) {
            case -1:
                return InterfaceC3070c.INSTANCE.m12809l();
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return InterfaceC3070c.INSTANCE.m12798a();
            case 2:
                return InterfaceC3070c.INSTANCE.m12806i();
            case 3:
                return InterfaceC3070c.INSTANCE.m12798a();
            case 4:
                return InterfaceC3070c.INSTANCE.m12809l();
            case 5:
                return InterfaceC3070c.INSTANCE.m12809l();
            case 6:
                return InterfaceC3070c.INSTANCE.m12809l();
        }
    }

    @NotNull
    /* renamed from: m */
    public static final C2008g.e m99628m(FlexContainer flexContainer, InterfaceC3048a interfaceC3048a, int i14) {
        C2008g.e eVarM7426g;
        interfaceC3048a.mo12271u(481278639);
        if (C3049b.m12463J()) {
            C3049b.m12472S(481278639, i14, -1, "com.eg.shareduicomponents.fastTrack.utils.toComposeArrangementHorizontal (Extensions.kt:92)");
        }
        if (flexContainer == null) {
            C2008g.e eVarM7426g2 = C2008g.f10113a.m7426g();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return eVarM7426g2;
        }
        interfaceC3048a.mo12271u(1386858614);
        if (!Intrinsics.m123810e(flexContainer.getSpaceBetween(), "UNSET")) {
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C86512i.m271482a(flexContainer.getSpaceBetween(), interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fVarM7434o;
        }
        pu0 horizontal = flexContainer.getHorizontal();
        int i15 = horizontal == null ? -1 : a.f126689b[horizontal.ordinal()];
        if (i15 == -1) {
            eVarM7426g = C2008g.f10113a.m7426g();
        } else if (i15 == 1) {
            eVarM7426g = C2008g.f10113a.m7421b();
        } else if (i15 == 2) {
            eVarM7426g = C2008g.f10113a.m7422c();
        } else {
            if (i15 != 3 && i15 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            eVarM7426g = C2008g.f10113a.m7426g();
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eVarM7426g;
    }

    @NotNull
    /* renamed from: n */
    public static final C2008g.m m99629n(FlexContainer flexContainer, InterfaceC3048a interfaceC3048a, int i14) {
        C2008g.m mVarM7427h;
        interfaceC3048a.mo12271u(538580555);
        if (C3049b.m12463J()) {
            C3049b.m12472S(538580555, i14, -1, "com.eg.shareduicomponents.fastTrack.utils.toComposeArrangementVertical (Extensions.kt:61)");
        }
        if (flexContainer == null) {
            C2008g.m mVarM7427h2 = C2008g.f10113a.m7427h();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return mVarM7427h2;
        }
        interfaceC3048a.mo12271u(-242012981);
        if (!Intrinsics.m123810e(flexContainer.getSpaceBetween(), "UNSET")) {
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C86512i.m271482a(flexContainer.getSpaceBetween(), interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fVarM7434o;
        }
        mu0 vertical = flexContainer.getVertical();
        switch (vertical != null ? a.f126688a[vertical.ordinal()] : -1) {
            case -1:
                mVarM7427h = C2008g.f10113a.m7427h();
                break;
            case 0:
            default:
                mVarM7427h = C2008g.f10113a.m7427h();
                break;
            case 1:
                mVarM7427h = C2008g.f10113a.m7420a();
                break;
            case 2:
                mVarM7427h = C2008g.f10113a.m7421b();
                break;
            case 3:
                mVarM7427h = C2008g.f10113a.m7420a();
                break;
            case 4:
                mVarM7427h = C2008g.f10113a.m7427h();
                break;
            case 5:
                mVarM7427h = C2008g.f10113a.m7425f();
                break;
            case 6:
                mVarM7427h = C2008g.f10113a.m7427h();
                break;
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return mVarM7427h;
    }

    @NotNull
    /* renamed from: o */
    public static final EnumC54971t m99630o(@NotNull mc2 mc2Var) {
        Intrinsics.checkNotNullParameter(mc2Var, "<this>");
        int i14 = a.f126690c[mc2Var.ordinal()];
        if (i14 == 1) {
            return EnumC54971t.f217475e;
        }
        if (i14 == 2) {
            return EnumC54971t.f217476f;
        }
        if (i14 == 3) {
            return EnumC54971t.f217478h;
        }
        if (i14 == 4) {
            return EnumC54971t.f217477g;
        }
        if (i14 == 5) {
            return EnumC54971t.f217476f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: p */
    public static final EnumC2743g2 m99631p(boolean z14) {
        return z14 ? EnumC2743g2.Expanded : EnumC2743g2.Hidden;
    }
}
