package kp1;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5625s0;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import hp1.EnumC32697b;
import hp1.EnumC32703h;
import hp1.FormAttributes;
import hp1.SmartFormTrackingData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp1.C41416a0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormPrefillData;
import p268gk.SmartFormPrefillOption;
import p268gk.SmartFormPrefillSelection;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import sb3.IconData;
import sb3.Option;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: SmartFormPrefillSelectionElement.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0001\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u001e\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00050\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0004\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001c\u001a\u00020\b2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010 \u001a\u00020\b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0003¢\u0006\u0004\b \u0010!J!\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J!\u0010*\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(H\u0003¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0007H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00105R2\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00106R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R,\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00106R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00108R/\u0010D\u001a\u0004\u0018\u00010\u001e2\b\u0010=\u001a\u0004\u0018\u00010\u001e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, m122960d2 = {"Lkp1/a0;", "Lkp1/c0;", "Lgk/x0;", "data", "Lkotlin/Function1;", "", "", "", "", "onMultipleValuesChange", "Lkotlin/Function0;", "resetErrorMessage", "Law3/s0;", "inputValueFlow", "Lhp1/g;", "trackFormEvent", "publishPrefillSignal", "<init>", "(Lgk/x0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Law3/s0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lhp1/h;", "event", "Lhp1/a;", "formAttributes", "Lhp1/b;", "componentElementText", "I", "(Lhp1/h;Lhp1/a;Lhp1/b;)V", "state", "K", "(Ljava/util/Map;)V", "Lgk/t0;", "onListItemClick", "r", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "option", "", "updateInputValueMap", "G", "(Lgk/t0;Z)V", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "p", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ljm1/b2;", "validate", "()Ljava/util/List;", "b", "()V", "Lgk/x0;", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "d", "Law3/s0;", "e", PhoneLaunchActivity.TAG, "<set-?>", "g", "Ln0/i1;", "E", "()Lgk/t0;", "F", "(Lgk/t0;)V", "selectedOption", "h", "Ljava/util/List;", "listenerInputIdList", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp1.a0 */
/* loaded from: classes18.dex */
public final class C41416a0 implements InterfaceC41421c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SmartFormPrefillSelection data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<Map<String, ? extends List<String>>, Unit> onMultipleValuesChange;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> resetErrorMessage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, List<String>>> inputValueFlow;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<SmartFormTrackingData, Unit> trackFormEvent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> publishPrefillSignal;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectedOption;

    /* renamed from: h, reason: from kotlin metadata */
    public List<String> listenerInputIdList;

    /* compiled from: SmartFormPrefillSelectionElement.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormPrefillSelectionElement$Content$1$1", m123675f = "SmartFormPrefillSelectionElement.kt", m123676l = {72}, m123677m = "invokeSuspend")
    /* renamed from: kp1.a0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f164594d;

        /* compiled from: SmartFormPrefillSelectionElement.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003H\n"}, m122960d2 = {"<anonymous>", "", "state", "", "", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormPrefillSelectionElement$Content$1$1$1", m123675f = "SmartFormPrefillSelectionElement.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: kp1.a0$a$a, reason: collision with other inner class name */
        public static final class C89888a extends SuspendLambda implements Function2<Map<String, ? extends List<? extends String>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f164596d;

            /* renamed from: e */
            public /* synthetic */ Object f164597e;

            /* renamed from: f */
            public final /* synthetic */ C41416a0 f164598f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89888a(C41416a0 c41416a0, Continuation<? super C89888a> continuation) {
                super(2, continuation);
                this.f164598f = c41416a0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89888a c89888a = new C89888a(this.f164598f, continuation);
                c89888a.f164597e = obj;
                return c89888a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends List<? extends String>> map, Continuation<? super Unit> continuation) {
                return invoke2((Map<String, ? extends List<String>>) map, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f164596d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f164598f.m130560K((Map) this.f164597e);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Map<String, ? extends List<String>> map, Continuation<? super Unit> continuation) {
                return ((C89888a) create(map, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C41416a0.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f164594d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 interfaceC5625s0 = C41416a0.this.inputValueFlow;
                C89888a c89888a = new C89888a(C41416a0.this, null);
                this.f164594d = 1;
                if (C5608k.m25696k(interfaceC5625s0, c89888a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormPrefillSelectionElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kp1.a0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f164600e;

        public b(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f164600e = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m130586h(C41416a0 c41416a0, InterfaceC53449i1 interfaceC53449i1, SmartFormPrefillOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C41416a0.m130557H(c41416a0, it, false, 2, null);
            C41416a0.m130570l(interfaceC53449i1);
            EnumC32703h enumC32703h = EnumC32703h.f122980k;
            SmartFormPrefillSelection.AnalyticsData analyticsData = c41416a0.data.getAnalyticsData();
            C41416a0.m130559J(c41416a0, enumC32703h, new FormAttributes(null, null, analyticsData != null ? analyticsData.getFieldName() : null, Boolean.valueOf(c41416a0.data.getRequired()), null, 19, null), null, 4, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m130587g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(395748792, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormPrefillSelectionElement.Content.<anonymous> (SmartFormPrefillSelectionElement.kt:86)");
            }
            C41416a0 c41416a0 = C41416a0.this;
            interfaceC3048a.mo12271u(-1306070402);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(C41416a0.this);
            final C41416a0 c41416a02 = C41416a0.this;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f164600e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kp1.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41416a0.b.m130586h(c41416a02, interfaceC53449i1, (SmartFormPrefillOption) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            c41416a0.m130584r((Function1) objMo12199O, C41416a0.this.resetErrorMessage, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130587g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SmartFormPrefillSelectionElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp1.a0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ SmartFormPrefillSelection.Option f164602e;

        public c(SmartFormPrefillSelection.Option option) {
            this.f164602e = option;
        }

        /* renamed from: a */
        public final void m130588a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2065170430, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormPrefillSelectionElement.SmartFormSavedTravellerSheetContent.<anonymous>.<anonymous>.<anonymous> (SmartFormPrefillSelectionElement.kt:209)");
            }
            C41416a0 c41416a0 = C41416a0.this;
            String label = this.f164602e.getSmartFormPrefillOption().getLabel();
            SmartFormPrefillOption.LeftIcon leftIcon = this.f164602e.getSmartFormPrefillOption().getLeftIcon();
            c41416a0.m130574p(label, leftIcon != null ? leftIcon.getIcon() : null, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130588a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SmartFormPrefillSelectionElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp1.a0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ SmartFormPrefillSelection.NoPrefillOption f164604e;

        public d(SmartFormPrefillSelection.NoPrefillOption noPrefillOption) {
            this.f164604e = noPrefillOption;
        }

        /* renamed from: a */
        public final void m130589a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1660760967, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormPrefillSelectionElement.SmartFormSavedTravellerSheetContent.<anonymous>.<anonymous>.<anonymous> (SmartFormPrefillSelectionElement.kt:230)");
            }
            C41416a0 c41416a0 = C41416a0.this;
            String label = this.f164604e.getSmartFormPrefillOption().getLabel();
            SmartFormPrefillOption.LeftIcon leftIcon = this.f164604e.getSmartFormPrefillOption().getLeftIcon();
            c41416a0.m130574p(label, leftIcon != null ? leftIcon.getIcon() : null, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130589a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C41416a0(@NotNull SmartFormPrefillSelection data, @NotNull Function1<? super Map<String, ? extends List<String>>, Unit> onMultipleValuesChange, @NotNull Function0<Unit> resetErrorMessage, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull Function0<Unit> publishPrefillSignal) {
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onMultipleValuesChange, "onMultipleValuesChange");
        Intrinsics.checkNotNullParameter(resetErrorMessage, "resetErrorMessage");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(publishPrefillSignal, "publishPrefillSignal");
        this.data = data;
        this.onMultipleValuesChange = onMultipleValuesChange;
        this.resetErrorMessage = resetErrorMessage;
        this.inputValueFlow = inputValueFlow;
        this.trackFormEvent = trackFormEvent;
        this.publishPrefillSignal = publishPrefillSignal;
        this.selectedOption = C53513x2.m167685f(null, null, 2, null);
        Iterator<T> it = data.m90529f().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((SmartFormPrefillSelection.Option) next).getSmartFormPrefillOption().getSelected(), Boolean.TRUE)) {
                    break;
                }
            }
        }
        SmartFormPrefillSelection.Option option = (SmartFormPrefillSelection.Option) next;
        if (option != null) {
            m130557H(this, option.getSmartFormPrefillOption(), false, 2, null);
        }
        this.listenerInputIdList = this.data.m90527d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    private final SmartFormPrefillOption m130554E() {
        return (SmartFormPrefillOption) this.selectedOption.getValue();
    }

    /* renamed from: F */
    private final void m130555F(SmartFormPrefillOption smartFormPrefillOption) {
        this.selectedOption.setValue(smartFormPrefillOption);
    }

    /* renamed from: G */
    private final void m130556G(SmartFormPrefillOption option, boolean updateInputValueMap) {
        m130555F(option);
        if (updateInputValueMap) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = option.m90471c().iterator();
            while (it.hasNext()) {
                SmartFormPrefillData smartFormPrefillData = ((SmartFormPrefillOption.PrefillDataList) it.next()).getSmartFormPrefillData();
                linkedHashMap.put(smartFormPrefillData.getInputId(), C41062e.m123518e(smartFormPrefillData.getValue()));
            }
            this.onMultipleValuesChange.invoke(linkedHashMap);
            this.publishPrefillSignal.invoke();
        }
    }

    /* renamed from: H */
    public static /* synthetic */ void m130557H(C41416a0 c41416a0, SmartFormPrefillOption smartFormPrefillOption, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        c41416a0.m130556G(smartFormPrefillOption, z14);
    }

    /* renamed from: I */
    private final void m130558I(EnumC32703h event, FormAttributes formAttributes, EnumC32697b componentElementText) {
        this.trackFormEvent.invoke(new SmartFormTrackingData(event, null, componentElementText, formAttributes, this.data.getLabel(), null, null, null, null, null, 994, null));
    }

    /* renamed from: J */
    public static /* synthetic */ void m130559J(C41416a0 c41416a0, EnumC32703h enumC32703h, FormAttributes formAttributes, EnumC32697b enumC32697b, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            formAttributes = null;
        }
        if ((i14 & 4) != 0) {
            enumC32697b = null;
        }
        c41416a0.m130558I(enumC32703h, formAttributes, enumC32697b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dd  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m130560K(java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r17) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kp1.C41416a0.m130560K(java.util.Map):void");
    }

    /* renamed from: l */
    public static final void m130570l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
    }

    /* renamed from: m */
    public static final Unit m130571m(Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m130572n(C41416a0 c41416a0, InterfaceC53449i1 interfaceC53449i1) {
        m130570l(interfaceC53449i1);
        m130559J(c41416a0, EnumC32703h.f122977h, null, EnumC32697b.f122940e, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m130573o(C41416a0 c41416a0, InterfaceC53449i1 interfaceC53449i1) {
        m130570l(interfaceC53449i1);
        m130559J(c41416a0, EnumC32703h.f122977h, null, EnumC32697b.f122942g, 2, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public final void m130574p(final String str, final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1317396585);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1317396585, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormPrefillSelectionElement.SmartFormSavedTravellerListItem (SmartFormPrefillSelectionElement.kt:263)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SmartFormPrefillSelectionSheetListItem - " + str);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String id4 = icon != null ? icon.getId() : null;
            interfaceC3048aMo12172C.mo12271u(1285811750);
            Integer numM195972m = id4 != null ? C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1285812810);
            if (numM195972m == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), EnumC59867a.f237977h, null, icon.getDescription(), null, interfaceC3048a2, 48, 20);
            }
            interfaceC3048a2.mo12262r();
            C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41416a0.m130575q(this.f164825d, str, icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m130575q(C41416a0 c41416a0, String str, Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c41416a0.m130574p(str, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m130576s(Function1 function1, SmartFormPrefillSelection.Option option, Function0 function0) {
        function1.invoke(option.getSmartFormPrefillOption());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m130577t(Function1 function1, SmartFormPrefillSelection.NoPrefillOption noPrefillOption) {
        function1.invoke(noPrefillOption.getSmartFormPrefillOption());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m130578u(C41416a0 c41416a0, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c41416a0.m130584r(function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m130579v() {
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m130580w() {
        return Unit.f159932a;
    }

    @Override // kp1.InterfaceC41421c0, ip1.InterfaceC35293a
    /* renamed from: a */
    public void mo105511a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Icon icon;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(27697975);
        if (C3049b.m12463J()) {
            C3049b.m12472S(27697975, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormPrefillSelectionElement.Content (SmartFormPrefillSelectionElement.kt:66)");
        }
        interfaceC3048a.mo12271u(-271255981);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        Unit unit = Unit.f159932a;
        interfaceC3048a.mo12271u(-271250836);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new a(null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048a, 6);
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC3048a.mo12271u(181339315);
            String label = this.data.getLabel();
            interfaceC3048a.mo12271u(-271237956);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: kp1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41416a0.m130572n(this.f164750d, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            AbstractC7990d.e eVar = new AbstractC7990d.e(label, (Function0) objMo12199O3, "SmartFormTravelerSelectionDropdownCloseIcon", null, null, null, false, C76975c.m241308e(395748792, true, new b(interfaceC53449i1), interfaceC3048a, 54), Constants.SWIPE_MIN_DISTANCE, null);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "SmartFormPrefillSelectionSheet");
            interfaceC3048a.mo12271u(-271199835);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: kp1.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41416a0.m130573o(this.f164768d, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C87006f.m273043a(modifierM15206a, null, (Function0) objMo12199O4, eVar, false, interfaceC3048a, (AbstractC7990d.e.f41035o << 9) | 24576, 2);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(183054142);
            List listM123527n = C41063f.m123527n();
            SmartFormPrefillOption smartFormPrefillOptionM130554E = m130554E();
            Option option = smartFormPrefillOptionM130554E != null ? new Option(smartFormPrefillOptionM130554E.getLabel(), smartFormPrefillOptionM130554E.getLabel()) : null;
            boolean required = this.data.getRequired();
            String label2 = this.data.getLabel();
            SmartFormPrefillSelection.LeftIcon leftIcon = this.data.getLeftIcon();
            String id4 = (leftIcon == null || (icon = leftIcon.getIcon()) == null) ? null : icon.getId();
            interfaceC3048a.mo12271u(-271178262);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            IconData iconData = numM195972m != null ? new IconData(numM195972m.intValue(), this.data.getLeftIcon().getIcon().getDescription(), null, 4, null) : null;
            Modifier modifierM15206a2 = C3519q2.m15206a(modifier, "SmartFormPrefillSelectionDropdown");
            interfaceC3048a.mo12271u(-271183853);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: kp1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41416a0.m130571m((Option) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C75354a.m236218b(listM123527n, option, (Function1) objMo12199O5, interfaceC53449i1, modifierM15206a2, null, label2, null, iconData, required, null, false, false, null, interfaceC3048a, (IconData.f272847d << 24) | 3462, 0, 15520);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: r */
    public final void m130584r(final Function1<? super SmartFormPrefillOption, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1545211197);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14 : i14;
        int i16 = 32;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1545211197, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormPrefillSelectionElement.SmartFormSavedTravellerSheetContent (SmartFormPrefillSelectionElement.kt:196)");
            }
            boolean z14 = true;
            Modifier modifierM6667f = ScrollKt.m6667f(C3519q2.m15206a(Modifier.INSTANCE, "SmartFormPrefillSelectionSheetContent"), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            interfaceC3048aMo12172C.mo12271u(345911944);
            for (final SmartFormPrefillSelection.Option option : this.data.m90529f()) {
                SmartFormPrefillOption smartFormPrefillOptionM130554E = m130554E();
                Boolean boolValueOf = Boolean.valueOf(Intrinsics.m123810e(smartFormPrefillOptionM130554E != null ? smartFormPrefillOptionM130554E.getLabel() : null, option.getSmartFormPrefillOption().getLabel()));
                interfaceC3048aMo12172C.mo12271u(1050822267);
                boolean zMo12203Q = ((i15 & 14) == 4 ? z14 : false) | interfaceC3048aMo12172C.mo12203Q(option) | ((i15 & 112) == i16 ? z14 : false);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kp1.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C41416a0.m130576s(function1, option, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18429g.m45916c(null, boolValueOf, false, false, false, (Function0) objMo12199O, C76975c.m241308e(2065170430, z14, new c(option), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 29);
                i16 = i16;
                i15 = i15;
                z14 = true;
            }
            int i17 = i15;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            C18452r.m46347a(C3519q2.m15206a(C2043r1.m7574i(companion2, c18518c.m48388j4(interfaceC3048aMo12172C, i18)), "SmartFormPrefillSelectionSheetDivider"), interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            final SmartFormPrefillSelection.NoPrefillOption noPrefillOption = this.data.getNoPrefillOption();
            interfaceC3048aMo12172C.mo12271u(345942847);
            if (noPrefillOption != null) {
                interfaceC3048aMo12172C.mo12271u(1050850287);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(noPrefillOption) | ((i17 & 14) == 4);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: kp1.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C41416a0.m130577t(function1, noPrefillOption);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18429g.m45916c(null, null, false, false, false, (Function0) objMo12199O2, C76975c.m241308e(1660760967, true, new d(noPrefillOption), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 31);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41416a0.m130578u(this.f164779d, function1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // kp1.InterfaceC41421c0
    @NotNull
    public List<ValidationError> validate() {
        return C41063f.m123527n();
    }

    public /* synthetic */ C41416a0(SmartFormPrefillSelection smartFormPrefillSelection, Function1 function1, Function0 function0, InterfaceC5625s0 interfaceC5625s0, Function1 function12, Function0 function02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(smartFormPrefillSelection, function1, (i14 & 4) != 0 ? new Function0() { // from class: kp1.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C41416a0.m130579v();
            }
        } : function0, interfaceC5625s0, function12, (i14 & 32) != 0 ? new Function0() { // from class: kp1.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C41416a0.m130580w();
            }
        } : function02);
    }

    @Override // kp1.InterfaceC41421c0
    /* renamed from: b */
    public void mo105515b() {
    }
}
