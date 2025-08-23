package kp1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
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
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.checkout.common.composable.C9033a;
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
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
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
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kp1.C41442n;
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
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0001\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u001e\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00050\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\"\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010%\u001a\u00020\b2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005H\u0002¢\u0006\u0004\b%\u0010&J1\u0010)\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0\u0004H\u0003¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020\b2\u0006\u0010+\u001a\u00020'2\b\b\u0002\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000101H\u0003¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00105R2\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00106R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R,\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00106R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00106R/\u0010D\u001a\u0004\u0018\u00010'2\b\u0010=\u001a\u0004\u0018\u00010'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, m122960d2 = {"Lkp1/n;", "Lkp1/c0;", "Lgk/x0;", "data", "Lkotlin/Function1;", "", "", "", "", "onMultipleValuesChange", "Lkotlin/Function0;", "resetErrorMessage", "Law3/s0;", "inputValueFlow", "Lhp1/g;", "trackFormEvent", "getOnlyCountryCodeValue", "<init>", "(Lgk/x0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Law3/s0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ljm1/b2;", "validate", "()Ljava/util/List;", "b", "()V", "Lhp1/h;", "event", "Lhp1/a;", "formAttributes", "Lhp1/b;", "componentElementText", "A", "(Lhp1/h;Lhp1/a;Lhp1/b;)V", "state", "C", "(Ljava/util/Map;)V", "Lgk/t0;", "onListItemClick", "m", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "option", "", "updateInputValueMap", "y", "(Lgk/t0;Z)V", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "k", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "Lgk/x0;", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "d", "Law3/s0;", "e", PhoneLaunchActivity.TAG, "<set-?>", "g", "Ln0/i1;", "w", "()Lgk/t0;", "x", "(Lgk/t0;)V", "selectedOption", "h", "Ljava/util/List;", "listenerInputIdList", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp1.n */
/* loaded from: classes18.dex */
public final class C41442n implements InterfaceC41421c0 {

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
    public final Function1<String, String> getOnlyCountryCodeValue;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectedOption;

    /* renamed from: h, reason: from kotlin metadata */
    public List<String> listenerInputIdList;

    /* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement$Content$2$1", m123675f = "SmartFormCollapsibleModulePrefillSectionElement.kt", m123676l = {88}, m123677m = "invokeSuspend")
    /* renamed from: kp1.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f164711d;

        /* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003H\n"}, m122960d2 = {"<anonymous>", "", "state", "", "", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement$Content$2$1$1", m123675f = "SmartFormCollapsibleModulePrefillSectionElement.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: kp1.n$a$a, reason: collision with other inner class name */
        public static final class C89889a extends SuspendLambda implements Function2<Map<String, ? extends List<? extends String>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f164713d;

            /* renamed from: e */
            public /* synthetic */ Object f164714e;

            /* renamed from: f */
            public final /* synthetic */ C41442n f164715f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89889a(C41442n c41442n, Continuation<? super C89889a> continuation) {
                super(2, continuation);
                this.f164715f = c41442n;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89889a c89889a = new C89889a(this.f164715f, continuation);
                c89889a.f164714e = obj;
                return c89889a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends List<? extends String>> map, Continuation<? super Unit> continuation) {
                return invoke2((Map<String, ? extends List<String>>) map, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f164713d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f164715f.m130634C((Map) this.f164714e);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Map<String, ? extends List<String>> map, Continuation<? super Unit> continuation) {
                return ((C89889a) create(map, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C41442n.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f164711d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 interfaceC5625s0 = C41442n.this.inputValueFlow;
                C89889a c89889a = new C89889a(C41442n.this, null);
                this.f164711d = 1;
                if (C5608k.m25696k(interfaceC5625s0, c89889a, this) == objM68194g) {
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

    /* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement$Content$3$1", m123675f = "SmartFormCollapsibleModulePrefillSectionElement.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: kp1.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f164716d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f164717e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f164718f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f164719g;

        /* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement$Content$3$1$1", m123675f = "SmartFormCollapsibleModulePrefillSectionElement.kt", m123676l = {98}, m123677m = "invokeSuspend")
        /* renamed from: kp1.n$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f164720d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f164721e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f164721e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f164721e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f164720d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f164721e;
                    this.f164720d = 1;
                    if (c2738f2.m10814n(this) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f164717e = interfaceC53449i1;
            this.f164718f = interfaceC84103o0;
            this.f164719g = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f164717e, this.f164718f, this.f164719g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f164716d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f164717e.getValue().booleanValue()) {
                C84086k.m264625d(this.f164718f, null, null, new a(this.f164719g, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp1.n$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f164722d;

        /* renamed from: e */
        public final /* synthetic */ C41442n f164723e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f164724f;

        /* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: kp1.n$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C41442n f164725d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f164726e;

            /* renamed from: f */
            public final /* synthetic */ C2738f2 f164727f;

            public a(C41442n c41442n, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                this.f164725d = c41442n;
                this.f164726e = interfaceC84103o0;
                this.f164727f = c2738f2;
            }

            /* renamed from: h */
            public static final Unit m130642h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, C41442n c41442n, SmartFormPrefillOption option) {
                Intrinsics.checkNotNullParameter(option, "option");
                C9033a.m35720a(interfaceC84103o0, c2738f2);
                C41442n.m130632z(c41442n, option, false, 2, null);
                C41442n.m130613B(c41442n, EnumC32703h.f122980k, new FormAttributes(null, null, c41442n.data.getLabel(), Boolean.valueOf(c41442n.data.getRequired()), null, 19, null), null, 4, null);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m130643g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1575640954, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement.Content.<anonymous>.<anonymous> (SmartFormCollapsibleModulePrefillSectionElement.kt:133)");
                }
                C41442n c41442n = this.f164725d;
                Function0 function0 = c41442n.resetErrorMessage;
                interfaceC3048a.mo12271u(1163928670);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f164726e) | interfaceC3048a.mo12203Q(this.f164727f) | interfaceC3048a.mo12203Q(this.f164725d);
                final InterfaceC84103o0 interfaceC84103o0 = this.f164726e;
                final C2738f2 c2738f2 = this.f164727f;
                final C41442n c41442n2 = this.f164725d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: kp1.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41442n.c.a.m130642h(interfaceC84103o0, c2738f2, c41442n2, (SmartFormPrefillOption) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                c41442n.m130636m(function0, (Function1) objMo12199O, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m130643g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public c(C2738f2 c2738f2, C41442n c41442n, InterfaceC84103o0 interfaceC84103o0) {
            this.f164722d = c2738f2;
            this.f164723e = c41442n;
            this.f164724f = interfaceC84103o0;
        }

        /* renamed from: a */
        public final void m130640a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(662201359, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement.Content.<anonymous> (SmartFormCollapsibleModulePrefillSectionElement.kt:128)");
            }
            C87004d.m273024e(new AbstractC7990d.d(false, C76975c.m241308e(1575640954, true, new a(this.f164723e, this.f164724f, this.f164722d), interfaceC3048a, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "SmartFormPrefillSelectionBottomSheet"), this.f164722d, false, false, false, null, interfaceC3048a, 196656 | AbstractC7990d.d.f41034d | (C2738f2.f14586e << 6), 88);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130640a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp1.n$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ SmartFormPrefillSelection.Option f164729e;

        public d(SmartFormPrefillSelection.Option option) {
            this.f164729e = option;
        }

        /* renamed from: a */
        public final void m130644a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1950836298, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement.SmartFormSavedTravellerSheetContent.<anonymous>.<anonymous>.<anonymous> (SmartFormCollapsibleModulePrefillSectionElement.kt:233)");
            }
            C41442n c41442n = C41442n.this;
            String label = this.f164729e.getSmartFormPrefillOption().getLabel();
            SmartFormPrefillOption.LeftIcon leftIcon = this.f164729e.getSmartFormPrefillOption().getLeftIcon();
            c41442n.m130635k(label, leftIcon != null ? leftIcon.getIcon() : null, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130644a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SmartFormCollapsibleModulePrefillSectionElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp1.n$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ SmartFormPrefillSelection.NoPrefillOption f164731e;

        public e(SmartFormPrefillSelection.NoPrefillOption noPrefillOption) {
            this.f164731e = noPrefillOption;
        }

        /* renamed from: a */
        public final void m130645a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-447367297, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement.SmartFormSavedTravellerSheetContent.<anonymous>.<anonymous>.<anonymous> (SmartFormCollapsibleModulePrefillSectionElement.kt:254)");
            }
            C41442n c41442n = C41442n.this;
            String label = this.f164731e.getSmartFormPrefillOption().getLabel();
            SmartFormPrefillOption.LeftIcon leftIcon = this.f164731e.getSmartFormPrefillOption().getLeftIcon();
            c41442n.m130635k(label, leftIcon != null ? leftIcon.getIcon() : null, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130645a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C41442n(@NotNull SmartFormPrefillSelection data, @NotNull Function1<? super Map<String, ? extends List<String>>, Unit> onMultipleValuesChange, @NotNull Function0<Unit> resetErrorMessage, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull Function1<? super String, String> getOnlyCountryCodeValue) {
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onMultipleValuesChange, "onMultipleValuesChange");
        Intrinsics.checkNotNullParameter(resetErrorMessage, "resetErrorMessage");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(getOnlyCountryCodeValue, "getOnlyCountryCodeValue");
        this.data = data;
        this.onMultipleValuesChange = onMultipleValuesChange;
        this.resetErrorMessage = resetErrorMessage;
        this.inputValueFlow = inputValueFlow;
        this.trackFormEvent = trackFormEvent;
        this.getOnlyCountryCodeValue = getOnlyCountryCodeValue;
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
            m130632z(this, option.getSmartFormPrefillOption(), false, 2, null);
        }
        this.listenerInputIdList = this.data.m90527d();
    }

    /* renamed from: B */
    public static /* synthetic */ void m130613B(C41442n c41442n, EnumC32703h enumC32703h, FormAttributes formAttributes, EnumC32697b enumC32697b, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            formAttributes = null;
        }
        if ((i14 & 4) != 0) {
            enumC32697b = null;
        }
        c41442n.m130633A(enumC32703h, formAttributes, enumC32697b);
    }

    /* renamed from: i */
    public static final Unit m130620i(Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m130621j(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m130622l(C41442n c41442n, String str, Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c41442n.m130635k(str, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m130623n(Function1 function1, SmartFormPrefillSelection.Option option, Function0 function0) {
        function1.invoke(option.getSmartFormPrefillOption());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m130624o(Function1 function1, SmartFormPrefillSelection.NoPrefillOption noPrefillOption) {
        function1.invoke(noPrefillOption.getSmartFormPrefillOption());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m130625p(C41442n c41442n, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c41442n.m130636m(function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static /* synthetic */ void m130632z(C41442n c41442n, SmartFormPrefillOption smartFormPrefillOption, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        c41442n.m130639y(smartFormPrefillOption, z14);
    }

    /* renamed from: A */
    public final void m130633A(EnumC32703h event, FormAttributes formAttributes, EnumC32697b componentElementText) {
        this.trackFormEvent.invoke(new SmartFormTrackingData(event, null, componentElementText, formAttributes, this.data.getLabel(), null, null, null, null, null, 994, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00dd  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m130634C(java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r17) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kp1.C41442n.m130634C(java.util.Map):void");
    }

    @Override // kp1.InterfaceC41421c0, ip1.InterfaceC35293a
    /* renamed from: a */
    public void mo105511a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Icon icon;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(656140399);
        if (C3049b.m12463J()) {
            C3049b.m12472S(656140399, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement.Content (SmartFormCollapsibleModulePrefillSectionElement.kt:75)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, false, interfaceC3048a, 6, 14);
        interfaceC3048a.mo12271u(-1309414972);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1309412632);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new C20475j();
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        C20475j c20475j = (C20475j) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1309410380);
        c20475j.m59707d(interfaceC3048a, C20475j.f70343e);
        interfaceC3048a.mo12262r();
        Unit unit = Unit.f159932a;
        interfaceC3048a.mo12271u(-1309407349);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new a(null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048a, 6);
        Object value = interfaceC53449i1.getValue();
        interfaceC3048a.mo12271u(-1309398977);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(c2738f2M10779j);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new b(interfaceC53449i1, coroutineScope, c2738f2M10779j, null);
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(value, (Function2) objMo12199O5, interfaceC3048a, 0);
        List listM123527n = C41063f.m123527n();
        SmartFormPrefillOption smartFormPrefillOptionM130637w = m130637w();
        Option option = smartFormPrefillOptionM130637w != null ? new Option(smartFormPrefillOptionM130637w.getLabel(), smartFormPrefillOptionM130637w.getLabel()) : null;
        boolean required = this.data.getRequired();
        String label = this.data.getLabel();
        SmartFormPrefillSelection.LeftIcon leftIcon = this.data.getLeftIcon();
        String id4 = (leftIcon == null || (icon = leftIcon.getIcon()) == null) ? null : icon.getId();
        interfaceC3048a.mo12271u(-1309380165);
        Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048a, 48, 0);
        interfaceC3048a.mo12262r();
        IconData iconData = numM195972m != null ? new IconData(numM195972m.intValue(), this.data.getLeftIcon().getIcon().getDescription(), null, 4, null) : null;
        Modifier modifierM15206a = C3519q2.m15206a(modifier, "SmartFormPrefillSelectionDropdown");
        interfaceC3048a.mo12271u(-1309385404);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (objMo12199O6 == companion.m12453a()) {
            objMo12199O6 = new Function1() { // from class: kp1.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C41442n.m130620i((Option) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O6);
        }
        interfaceC3048a.mo12262r();
        C75354a.m236218b(listM123527n, option, (Function1) objMo12199O6, interfaceC53449i1, modifierM15206a, null, label, null, iconData, required, null, false, false, null, interfaceC3048a, (IconData.f272847d << 24) | 3462, 0, 15520);
        if (c2738f2M10779j.m10812l()) {
            interfaceC3048a.mo12271u(-1309366906);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(c2738f2M10779j);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function0() { // from class: kp1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41442n.m130621j(coroutineScope, c2738f2M10779j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12262r();
            C20475j.m59705i(c20475j, new BottomSheetDialogData((Function0) objMo12199O7, C76975c.m241308e(662201359, true, new c(c2738f2M10779j, this, coroutineScope), interfaceC3048a, 54), 0, 4, null), false, false, 6, null);
        } else {
            c20475j.m59708g();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: k */
    public final void m130635k(final String str, final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1006206159);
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
                C3049b.m12472S(1006206159, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement.SmartFormSavedTravellerListItem (SmartFormCollapsibleModulePrefillSectionElement.kt:291)");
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
            interfaceC3048aMo12172C.mo12271u(-1675072713);
            Integer numM195972m = id4 != null ? C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1675071653);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41442n.m130622l(this.f164696d, str, icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public final void m130636m(final Function0<Unit> function0, final Function1<? super SmartFormPrefillOption, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(883895989);
        int i15 = 4;
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14 : i14;
        int i17 = 32;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(883895989, i16, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormCollapsibleModulePrefillSectionElement.SmartFormSavedTravellerSheetContent (SmartFormCollapsibleModulePrefillSectionElement.kt:221)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SmartFormPrefillSelectionSheetContent");
            int i18 = 0;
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
            interfaceC3048aMo12172C.mo12271u(-884330663);
            for (final SmartFormPrefillSelection.Option option : this.data.m90529f()) {
                SmartFormPrefillOption smartFormPrefillOptionM130637w = m130637w();
                Boolean boolValueOf = Boolean.valueOf(Intrinsics.m123810e(smartFormPrefillOptionM130637w != null ? smartFormPrefillOptionM130637w.getLabel() : null, option.getSmartFormPrefillOption().getLabel()));
                interfaceC3048aMo12172C.mo12271u(-1289838132);
                int i19 = ((i16 & 112) == i17 ? 1 : i18) | (interfaceC3048aMo12172C.mo12203Q(option) ? 1 : 0) | ((i16 & 14) == i15 ? 1 : i18);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (i19 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kp1.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C41442n.m130623n(function1, option, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18429g.m45916c(null, boolValueOf, false, false, false, (Function0) objMo12199O, C76975c.m241308e(-1950836298, true, new d(option), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 29);
                i18 = i18;
                i16 = i16;
                i17 = 32;
                i15 = 4;
            }
            int i24 = i16;
            int i25 = i18;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i26 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i26)), interfaceC3048aMo12172C, i25);
            C18452r.m46347a(C3519q2.m15206a(C2043r1.m7574i(companion2, c18518c.m48388j4(interfaceC3048aMo12172C, i26)), "SmartFormPrefillSelectionSheetDivider"), interfaceC3048aMo12172C, i25);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i26)), interfaceC3048aMo12172C, i25);
            final SmartFormPrefillSelection.NoPrefillOption noPrefillOption = this.data.getNoPrefillOption();
            interfaceC3048aMo12172C.mo12271u(-884299760);
            if (noPrefillOption != null) {
                interfaceC3048aMo12172C.mo12271u(-1289810112);
                int i27 = (interfaceC3048aMo12172C.mo12203Q(noPrefillOption) ? 1 : 0) | ((i24 & 112) == 32 ? 1 : i25);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (i27 != 0 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: kp1.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C41442n.m130624o(function1, noPrefillOption);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18429g.m45916c(null, null, false, false, false, (Function0) objMo12199O2, C76975c.m241308e(-447367297, true, new e(noPrefillOption), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 31);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41442n.m130625p(this.f164688d, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // kp1.InterfaceC41421c0
    @NotNull
    public List<ValidationError> validate() {
        return C41063f.m123527n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public final SmartFormPrefillOption m130637w() {
        return (SmartFormPrefillOption) this.selectedOption.getValue();
    }

    /* renamed from: x */
    public final void m130638x(SmartFormPrefillOption smartFormPrefillOption) {
        this.selectedOption.setValue(smartFormPrefillOption);
    }

    /* renamed from: y */
    public final void m130639y(SmartFormPrefillOption option, boolean updateInputValueMap) {
        m130638x(option);
        if (updateInputValueMap) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = option.m90471c().iterator();
            while (it.hasNext()) {
                SmartFormPrefillData smartFormPrefillData = ((SmartFormPrefillOption.PrefillDataList) it.next()).getSmartFormPrefillData();
                if (StringsKt.m130301U(smartFormPrefillData.getInputId(), "contact:phone:country_code", false, 2, null)) {
                    linkedHashMap.put(smartFormPrefillData.getInputId(), C41062e.m123518e(this.getOnlyCountryCodeValue.invoke(smartFormPrefillData.getValue())));
                } else {
                    linkedHashMap.put(smartFormPrefillData.getInputId(), C41062e.m123518e(smartFormPrefillData.getValue()));
                }
            }
            this.onMultipleValuesChange.invoke(linkedHashMap);
        }
    }

    @Override // kp1.InterfaceC41421c0
    /* renamed from: b */
    public void mo105515b() {
    }
}
