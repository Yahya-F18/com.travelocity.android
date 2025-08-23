package yi2;

import aj2.InterfaceC1111s1;
import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.inquiry.C9322R;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import jr3.C37921a;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kl0;
import mr1.AbstractC53096e;
import mr1.TravelerSelectorSignal;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import q10.EgdsSearchFormTravelersField;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import sb3.EnumC68191p;
import sb3.IconData;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ui2.AbstractC75743k0;
import vj0.InterfaceC77835d;
import xi2.AbstractC83026e;
import xi2.C83032k;
import xi2.TravelerSelectorData;
import xv3.InterfaceC84103o0;

/* compiled from: InquiryTravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u001a\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001f\u001a\u00020\u001e*\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010#\u001a\u00020\"*\u00020!H\u0001¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010(\u001a\u00020'*\u00020\u0012H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010*\u001a\u00020\f*\u00020\u0012H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010,\u001a\u00020'*\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010)\u001a\u001b\u0010.\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010-*\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010/¨\u00061²\u0006\u000e\u00100\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lq10/k1;", "searchFormTravelersField", "Laj2/s1;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lui2/k0;", "", "onAction", "j", "(Lq10/k1;Laj2/s1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "enabled", "Lkotlin/Function0;", "onClick", "g", "(Lq10/k1;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lq10/i;", "Lxi2/l;", "w", "(Lq10/i;)Lxi2/l;", "Lxi2/k;", "Landroid/content/Context;", "context", "fragment", "z", "(Lxi2/k;Landroid/content/Context;Lq10/i;)Lxi2/k;", "u", "(Lq10/k1;Landroid/content/Context;Lq10/i;)Lq10/k1;", "", "x", "(Lq10/i;Landroid/content/Context;)Ljava/lang/String;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lsb3/s;", Defaults.ABLY_VERSION_PARAM, "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)Lsb3/s;", "r", "(Lq10/k1;)Lq10/i;", "", "q", "(Lq10/i;)I", "y", "(Lq10/i;)Z", "t", "", "s", "(Lq10/i;)Ljava/util/List;", "state", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yi2.k0 */
/* loaded from: classes2.dex */
public final class C85541k0 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: yi2.k0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f352990d;

        /* renamed from: e */
        public /* synthetic */ Object f352991e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f352992f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f352993g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f352994h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f352995i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f352992f = interfaceC77835d;
            this.f352993g = coroutineContext;
            this.f352994h = function1;
            this.f352995i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f352992f, this.f352993g, this.f352994h, this.f352995i, continuation);
            aVar.f352991e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f352990d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f352991e;
            this.f352992f.subscribe(Reflection.m123839c(TravelerSelectorSignal.class), interfaceC84103o0, this.f352993g, this.f352994h, this.f352995i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m268794g(final EgdsSearchFormTravelersField egdsSearchFormTravelersField, final boolean z14, final Modifier modifier, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        EgdsSearchFormTravelersField egdsSearchFormTravelersField2;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        EGDSOpenTravelerSelectorActionFragment.Analytics analytics;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-613335119);
        if ((i14 & 6) == 0) {
            egdsSearchFormTravelersField2 = egdsSearchFormTravelersField;
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsSearchFormTravelersField2) ? 4 : 2) | i14;
        } else {
            egdsSearchFormTravelersField2 = egdsSearchFormTravelersField;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-613335119, i15, -1, "com.eg.shareduicomponents.offersinquiry.components.InquiryTravelerPicker (InquiryTravelerSelector.kt:113)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            EgdsSearchFormTravelersField.Action action = egdsSearchFormTravelersField2.getAction();
            EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment = action != null ? action.getEGDSOpenTravelerSelectorActionFragment() : null;
            final ClientSideAnalytics clientSideAnalytics = (eGDSOpenTravelerSelectorActionFragment == null || (analytics = eGDSOpenTravelerSelectorActionFragment.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "TravelSelector");
            String travelSelectorLabel = egdsSearchFormTravelersField2.getTravelSelectorLabel();
            if (travelSelectorLabel == null) {
                travelSelectorLabel = "";
            }
            String value = egdsSearchFormTravelersField2.getValue();
            EnumC68191p enumC68191p = EnumC68191p.f272825m;
            EgdsSearchFormTravelersField.LeftIcon leftIcon = egdsSearchFormTravelersField2.getLeftIcon();
            Icon icon = leftIcon != null ? leftIcon.getIcon() : null;
            interfaceC3048aMo12172C.mo12271u(2052255502);
            IconData iconDataM268809v = icon == null ? null : m268809v(icon, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2052258313);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yi2.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85541k0.m268795h(interfaceC74590vM234673a, clientSideAnalytics, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75356c.m236281d(travelSelectorLabel, modifierM15206a, enumC68191p, value, null, "", null, iconDataM268809v, null, z14, false, false, 0, null, null, null, (Function0) objMo12199O, null, interfaceC3048a2, (IconData.f272847d << 21) | 196992 | ((i15 << 24) & 1879048192), 0, 195920);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yi2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85541k0.m268796i(egdsSearchFormTravelersField, z14, modifier, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m268795h(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m268796i(EgdsSearchFormTravelersField egdsSearchFormTravelersField, boolean z14, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m268794g(egdsSearchFormTravelersField, z14, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0107  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268797j(@org.jetbrains.annotations.NotNull final q10.EgdsSearchFormTravelersField r23, @org.jetbrains.annotations.NotNull final aj2.InterfaceC1111s1 r24, androidx.compose.p019ui.Modifier r25, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yi2.C85541k0.m268797j(q10.k1, aj2.s1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m268798k(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m268799l(InterfaceC77835d interfaceC77835d, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        interfaceC77835d.publish(new TravelerSelectorSignal(AbstractC53096e.h.c.f212935a, eGDSBasicTravelerSelectorFragment));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m268800m(InterfaceC1111s1 interfaceC1111s1, Context context, Function1 function1, InterfaceC53449i1 interfaceC53449i1, TravelerSelectorSignal signal) {
        EGDSBasicTravelerSelectorFragment payload;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if ((signal.getTopic() instanceof AbstractC53096e.h.b) && (payload = signal.getPayload()) != null) {
            AbstractC83026e abstractC83026eMo3571t1 = interfaceC1111s1.mo3571t1("travelSelectorData");
            C83032k c83032k = abstractC83026eMo3571t1 instanceof C83032k ? (C83032k) abstractC83026eMo3571t1 : null;
            interfaceC1111s1.mo3569l1("travelSelectorData", c83032k != null ? m268813z(c83032k, context, payload) : null);
            m268803p(interfaceC53449i1, m268808u(m268802o(interfaceC53449i1), context, payload));
            function1.invoke(new AbstractC75743k0.TravelersChanged(m268804q(payload), m268806s(payload), m268812y(payload)));
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m268801n(EgdsSearchFormTravelersField egdsSearchFormTravelersField, InterfaceC1111s1 interfaceC1111s1, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268797j(egdsSearchFormTravelersField, interfaceC1111s1, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final EgdsSearchFormTravelersField m268802o(InterfaceC53449i1<EgdsSearchFormTravelersField> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: p */
    public static final void m268803p(InterfaceC53449i1<EgdsSearchFormTravelersField> interfaceC53449i1, EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        interfaceC53449i1.setValue(egdsSearchFormTravelersField);
    }

    /* renamed from: q */
    public static final int m268804q(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.Adults adults;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (adults = eGDSTravelersFragment.getAdults()) == null || (eGDSTravelerStepInputFragment = adults.getEGDSTravelerStepInputFragment()) == null) {
            return 0;
        }
        return eGDSTravelerStepInputFragment.getValue();
    }

    /* renamed from: r */
    public static final EGDSBasicTravelerSelectorFragment m268805r(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null) {
            return null;
        }
        return travelerSelector.getEGDSBasicTravelerSelectorFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.Integer> m268806s(q10.EGDSBasicTravelerSelectorFragment r4) {
        /*
            q10.i$c r4 = r4.getTravelers()
            r0 = 0
            if (r4 == 0) goto L8b
            q10.c1 r4 = r4.getEGDSTravelersFragment()
            if (r4 == 0) goto L8b
            q10.c1$b r4 = r4.getChildren()
            if (r4 == 0) goto L8b
            q10.d0 r4 = r4.getEGDSTravelerChildrenFragment()
            if (r4 == 0) goto L8b
            q10.d0$c r1 = r4.getCount()
            q10.w0 r1 = r1.getEGDSTravelerStepInputFragment()
            if (r1 == 0) goto L28
            int r1 = r1.getValue()
            goto L30
        L28:
            java.util.List r1 = r4.m192645d()
            int r1 = r1.size()
        L30:
            java.util.List r4 = r4.m192645d()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.m123336i1(r4, r1)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r4.iterator()
        L45:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L8a
            java.lang.Object r2 = r4.next()
            q10.d0$a r2 = (q10.EGDSTravelerChildrenFragment.Age) r2
            q10.z r2 = r2.getEGDSTravelerChildAgeSelectFragment()
            if (r2 == 0) goto L6a
            java.util.List r2 = r2.m192924e()
            if (r2 == 0) goto L6a
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r2)
            q10.z$b r2 = (q10.EGDSTravelerChildAgeSelectFragment.Option) r2
            if (r2 == 0) goto L6a
            q10.f r2 = r2.getEGDSBasicOptionFragment()
            goto L6b
        L6a:
            r2 = r0
        L6b:
            if (r2 == 0) goto L83
            java.lang.String r2 = r2.getValue()     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L83
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Exception -> L7c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L7c
            goto L84
        L7c:
            java.lang.String r2 = "Value not parsable"
            java.io.PrintStream r3 = java.lang.System.out
            r3.println(r2)
        L83:
            r2 = r0
        L84:
            if (r2 == 0) goto L45
            r1.add(r2)
            goto L45
        L8a:
            return r1
        L8b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yi2.C85541k0.m268806s(q10.i):java.util.List");
    }

    /* renamed from: t */
    public static final int m268807t(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        List<Integer> listM268806s = m268806s(eGDSBasicTravelerSelectorFragment);
        if (listM268806s != null) {
            return listM268806s.size();
        }
        return 0;
    }

    /* renamed from: u */
    public static final EgdsSearchFormTravelersField m268808u(EgdsSearchFormTravelersField egdsSearchFormTravelersField, Context context, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragmentM192805b;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment2;
        EgdsSearchFormTravelersField.Action action = egdsSearchFormTravelersField.getAction();
        EgdsSearchFormTravelersField.Action actionM192744b = null;
        if (action != null) {
            EgdsSearchFormTravelersField.Action action2 = egdsSearchFormTravelersField.getAction();
            if (action2 == null || (eGDSOpenTravelerSelectorActionFragment = action2.getEGDSOpenTravelerSelectorActionFragment()) == null) {
                eGDSOpenTravelerSelectorActionFragmentM192805b = null;
            } else {
                EgdsSearchFormTravelersField.Action action3 = egdsSearchFormTravelersField.getAction();
                EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector = (action3 == null || (eGDSOpenTravelerSelectorActionFragment2 = action3.getEGDSOpenTravelerSelectorActionFragment()) == null) ? null : eGDSOpenTravelerSelectorActionFragment2.getTravelerSelector();
                Intrinsics.m123812g(travelerSelector);
                eGDSOpenTravelerSelectorActionFragmentM192805b = EGDSOpenTravelerSelectorActionFragment.m192805b(eGDSOpenTravelerSelectorActionFragment, null, EGDSOpenTravelerSelectorActionFragment.TravelerSelector.m192811b(travelerSelector, null, null, eGDSBasicTravelerSelectorFragment, 3, null), 1, null);
            }
            actionM192744b = EgdsSearchFormTravelersField.Action.m192744b(action, null, eGDSOpenTravelerSelectorActionFragmentM192805b, 1, null);
        }
        return EgdsSearchFormTravelersField.m192729b(egdsSearchFormTravelersField, actionM192744b, null, null, null, null, null, null, null, null, false, null, null, m268811x(eGDSBasicTravelerSelectorFragment, context), 4094, null);
    }

    @NotNull
    /* renamed from: v */
    public static final IconData m268809v(@NotNull Icon icon, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        interfaceC3048a.mo12271u(-1081791801);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1081791801, i14, -1, "com.eg.shareduicomponents.offersinquiry.components.toIconData (InquiryTravelerSelector.kt:203)");
        }
        Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048a, 0, 1);
        IconData iconData = new IconData(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__person, icon.getDescription(), null, 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }

    /* renamed from: w */
    public static final TravelerSelectorData m268810w(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        return new TravelerSelectorData(m268804q(eGDSBasicTravelerSelectorFragment), m268806s(eGDSBasicTravelerSelectorFragment), m268812y(eGDSBasicTravelerSelectorFragment));
    }

    /* renamed from: x */
    public static final String m268811x(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, Context context) {
        return C37921a.m113653e(context.getResources().getQuantityString(m268812y(eGDSBasicTravelerSelectorFragment) ? C9322R.plurals.inquiry_traveler_selector_with_pets : C9322R.plurals.inquiry_traveler_selector_no_pets, m268804q(eGDSBasicTravelerSelectorFragment) + m268807t(eGDSBasicTravelerSelectorFragment))).m113661k("num_travelers", m268804q(eGDSBasicTravelerSelectorFragment) + m268807t(eGDSBasicTravelerSelectorFragment)).m113657b().toString();
    }

    /* renamed from: y */
    public static final boolean m268812y(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.Pets pets;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        return ((travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (pets = eGDSTravelersFragment.getPets()) == null || (eGDSBasicCheckBoxFragment = pets.getEGDSBasicCheckBoxFragment()) == null) ? null : eGDSBasicCheckBoxFragment.getState()) == kl0.f194392g;
    }

    /* renamed from: z */
    public static final C83032k m268813z(C83032k c83032k, Context context, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        c83032k.m262157o(m268811x(eGDSBasicTravelerSelectorFragment, context));
        c83032k.m262156n(m268810w(eGDSBasicTravelerSelectorFragment));
        return c83032k;
    }
}
