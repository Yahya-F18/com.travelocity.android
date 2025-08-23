package kp2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expediagroup.egds.components.core.composables.C18424f;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import gb3.C29275d;
import gb3.C29279h;
import hq2.SoftPackagesState;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C73823s;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
import kp2.C41527t1;
import lp2.InterfaceC44539a;
import lp2.InterfaceC44540b;
import mp2.AddButtonState;
import mp2.RoomState;
import mp2.RoomTravelerSelectorState;
import mp2.ToolbarState;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import np2.C55847m;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import q10.EGDSRoomsTravelerSelectorFragment;
import sb3.EGDSErrorSummaryAttributes;
import uo2.C76118a;
import uo2.C76120c;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: TravelerSelection.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¡\u0001\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u000226\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013H\u0003¢\u0006\u0004\b\u0018\u0010\u0017\u001a5\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010 \u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u001d2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a\u001f\u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001eH\u0003¢\u0006\u0004\b%\u0010&\u001a+\u0010(\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020'2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013H\u0003¢\u0006\u0004\b(\u0010)\u001a\u000f\u0010*\u001a\u00020\bH\u0003¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lq10/s;", "travelerSelector", "Lhq2/v;", "softPackagesState", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "data", "", "exitAnimationInProgress", "", "onDoneClick", "onCloseClick", "Lkotlin/Function0;", "onPostExitAnimation", "I", "(Lq10/s;Lhq2/v;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lmp2/c;", "state", "Lkotlin/Function1;", "Llp2/a;", "action", "s", "(Lmp2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "x", "Landroidx/compose/ui/Modifier;", "modifier", "C", "(Landroidx/compose/ui/Modifier;Lmp2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmp2/a;", "Landroidx/compose/ui/focus/y;", "focusRequester", "u", "(Lmp2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)V", "", "heading", "accessibilityFocusRequester", "A", "(Ljava/lang/String;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)V", "Lmp2/d;", "F", "(Lmp2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "U", "(Landroidx/compose/runtime/a;I)Z", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp2.t1 */
/* loaded from: classes2.dex */
public final class C41527t1 {

    /* compiled from: TravelerSelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp2.t1$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RoomTravelerSelectorState f165022d;

        public a(RoomTravelerSelectorState roomTravelerSelectorState) {
            this.f165022d = roomTravelerSelectorState;
        }

        /* renamed from: a */
        public final void m130886a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1524823811, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.RoomTravelerSelectionSections.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerSelection.kt:239)");
            }
            String errorMessage = this.f165022d.getValidationErrorSummary().getErrorMessage();
            if (this.f165022d.getValidationErrorSummary().getShowValidationError() && errorMessage != null) {
                C41527t1.m130839A(errorMessage, this.f165022d.getErrorSummaryFocusRequester(), interfaceC3048a, 0);
                if (C76118a.m238294g(interfaceC3048a, 0)) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m130886a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerSelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp2.t1$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RoomTravelerSelectorState f165023d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC44539a, Unit> f165024e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(RoomTravelerSelectorState roomTravelerSelectorState, Function1<? super InterfaceC44539a, Unit> function1) {
            this.f165023d = roomTravelerSelectorState;
            this.f165024e = function1;
        }

        /* renamed from: a */
        public final void m130887a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1799384838, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.RoomTravelerSelectionSections.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerSelection.kt:259)");
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C41527t1.m130880u(this.f165023d.getAddButtonState(), this.f165024e, this.f165023d.getAddButtonFocusRequester(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m130887a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: kp2.t1$c */
    public static final class c extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f165025d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list) {
            super(1);
            this.f165025d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f165025d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: kp2.t1$d */
    public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f165026d;

        /* renamed from: e */
        public final /* synthetic */ RoomTravelerSelectorState f165027e;

        /* renamed from: f */
        public final /* synthetic */ Function1 f165028f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list, RoomTravelerSelectorState roomTravelerSelectorState, Function1 function1) {
            super(4);
            this.f165026d = list;
            this.f165027e = roomTravelerSelectorState;
            this.f165028f = function1;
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
            Object obj = this.f165026d.get(i14);
            int i17 = i16 & WebSocketProtocol.PAYLOAD_SHORT;
            interfaceC3048a.mo12271u(-1970671586);
            C41470a1.m130788k(i14, this.f165027e.getShowRemoveRoom(), (RoomState) obj, this.f165028f, interfaceC3048a, (i17 >> 3) & 14, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TravelerSelection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.TravelerSelectionKt$TravelerSelection$2$1", m123675f = "TravelerSelection.kt", m123676l = {91}, m123677m = "invokeSuspend")
    /* renamed from: kp2.t1$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f165029d;

        /* renamed from: e */
        public final /* synthetic */ C55847m f165030e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3127m f165031f;

        /* renamed from: g */
        public final /* synthetic */ RoomTravelerSelectorState f165032g;

        /* renamed from: h */
        public final /* synthetic */ Function2<EGDSRoomsTravelerSelectorFragment, Boolean, Unit> f165033h;

        /* renamed from: i */
        public final /* synthetic */ boolean f165034i;

        /* renamed from: j */
        public final /* synthetic */ Function2<EGDSRoomsTravelerSelectorFragment, Boolean, Unit> f165035j;

        /* compiled from: TravelerSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: kp2.t1$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3127m f165036d;

            /* renamed from: e */
            public final /* synthetic */ RoomTravelerSelectorState f165037e;

            /* renamed from: f */
            public final /* synthetic */ Function2<EGDSRoomsTravelerSelectorFragment, Boolean, Unit> f165038f;

            /* renamed from: g */
            public final /* synthetic */ boolean f165039g;

            /* renamed from: h */
            public final /* synthetic */ Function2<EGDSRoomsTravelerSelectorFragment, Boolean, Unit> f165040h;

            /* compiled from: TravelerSelection.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.TravelerSelectionKt$TravelerSelection$2$1$1", m123675f = "TravelerSelection.kt", m123676l = {TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE, 101}, m123677m = "emit")
            /* renamed from: kp2.t1$e$a$a, reason: collision with other inner class name */
            public static final class C89890a extends ContinuationImpl {

                /* renamed from: d */
                public Object f165041d;

                /* renamed from: e */
                public /* synthetic */ Object f165042e;

                /* renamed from: f */
                public final /* synthetic */ a<T> f165043f;

                /* renamed from: g */
                public int f165044g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89890a(a<? super T> aVar, Continuation<? super C89890a> continuation) {
                    super(continuation);
                    this.f165043f = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f165042e = obj;
                    this.f165044g |= Integer.MIN_VALUE;
                    return this.f165043f.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC3127m interfaceC3127m, RoomTravelerSelectorState roomTravelerSelectorState, Function2<? super EGDSRoomsTravelerSelectorFragment, ? super Boolean, Unit> function2, boolean z14, Function2<? super EGDSRoomsTravelerSelectorFragment, ? super Boolean, Unit> function22) {
                this.f165036d = interfaceC3127m;
                this.f165037e = roomTravelerSelectorState;
                this.f165038f = function2;
                this.f165039g = z14;
                this.f165040h = function22;
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
            
                if (xv3.C84143y0.m264760b(10, r0) == r1) goto L26;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
            
                if (xv3.C84143y0.m264760b(10, r0) == r1) goto L26;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(lp2.InterfaceC44540b r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
                /*
                    r8 = this;
                    boolean r0 = r10 instanceof kp2.C41527t1.e.a.C89890a
                    if (r0 == 0) goto L13
                    r0 = r10
                    kp2.t1$e$a$a r0 = (kp2.C41527t1.e.a.C89890a) r0
                    int r1 = r0.f165044g
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f165044g = r1
                    goto L18
                L13:
                    kp2.t1$e$a$a r0 = new kp2.t1$e$a$a
                    r0.<init>(r8, r10)
                L18:
                    java.lang.Object r10 = r0.f165042e
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f165044g
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L38
                    if (r2 != r3) goto L30
                    java.lang.Object r8 = r0.f165041d
                    kp2.t1$e$a r8 = (kp2.C41527t1.e.a) r8
                    kotlin.ResultKt.m122984b(r10)
                    goto L81
                L30:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L38:
                    java.lang.Object r8 = r0.f165041d
                    kp2.t1$e$a r8 = (kp2.C41527t1.e.a) r8
                    kotlin.ResultKt.m122984b(r10)
                    goto L5f
                L40:
                    kotlin.ResultKt.m122984b(r10)
                    lp2.b$c r10 = lp2.InterfaceC44540b.c.f178883a
                    boolean r10 = kotlin.jvm.internal.Intrinsics.m123810e(r9, r10)
                    r5 = 10
                    r2 = 0
                    r7 = 0
                    if (r10 == 0) goto L69
                    androidx.compose.ui.focus.m r9 = r8.f165036d
                    androidx.compose.p019ui.focus.InterfaceC3127m.m13023e(r9, r7, r4, r2)
                    r0.f165041d = r8
                    r0.f165044g = r4
                    java.lang.Object r9 = xv3.C84143y0.m264760b(r5, r0)
                    if (r9 != r1) goto L5f
                    goto L80
                L5f:
                    mp2.c r8 = r8.f165037e
                    androidx.compose.ui.focus.y r8 = r8.getAddButtonFocusRequester()
                    kotlin.C73824t.m232878j(r8)
                    goto Ld0
                L69:
                    lp2.b$d r10 = lp2.InterfaceC44540b.d.f178884a
                    boolean r10 = kotlin.jvm.internal.Intrinsics.m123810e(r9, r10)
                    if (r10 == 0) goto L8b
                    androidx.compose.ui.focus.m r9 = r8.f165036d
                    androidx.compose.p019ui.focus.InterfaceC3127m.m13023e(r9, r7, r4, r2)
                    r0.f165041d = r8
                    r0.f165044g = r3
                    java.lang.Object r9 = xv3.C84143y0.m264760b(r5, r0)
                    if (r9 != r1) goto L81
                L80:
                    return r1
                L81:
                    mp2.c r8 = r8.f165037e
                    androidx.compose.ui.focus.y r8 = r8.getErrorSummaryFocusRequester()
                    kotlin.C73824t.m232878j(r8)
                    goto Ld0
                L8b:
                    boolean r10 = r9 instanceof lp2.InterfaceC44540b.Close
                    if (r10 == 0) goto Lae
                    kotlin.jvm.functions.Function2<q10.s, java.lang.Boolean, kotlin.Unit> r10 = r8.f165038f
                    lp2.b$a r9 = (lp2.InterfaceC44540b.Close) r9
                    q10.s r9 = r9.getSelector()
                    boolean r0 = r8.f165039g
                    java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r0)
                    r10.invoke(r9, r0)
                    boolean r9 = r8.f165039g
                    if (r9 == 0) goto Ld0
                    mp2.c r8 = r8.f165037e
                    cf3.a r8 = r8.getBottomSheetState()
                    r8.m33440f()
                    goto Ld0
                Lae:
                    boolean r10 = r9 instanceof lp2.InterfaceC44540b.Done
                    if (r10 == 0) goto Ld3
                    kotlin.jvm.functions.Function2<q10.s, java.lang.Boolean, kotlin.Unit> r10 = r8.f165040h
                    lp2.b$b r9 = (lp2.InterfaceC44540b.Done) r9
                    q10.s r9 = r9.getSelector()
                    boolean r0 = r8.f165039g
                    java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r0)
                    r10.invoke(r9, r0)
                    boolean r9 = r8.f165039g
                    if (r9 == 0) goto Ld0
                    mp2.c r8 = r8.f165037e
                    cf3.a r8 = r8.getBottomSheetState()
                    r8.m33440f()
                Ld0:
                    kotlin.Unit r8 = kotlin.Unit.f159932a
                    return r8
                Ld3:
                    kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
                    r8.<init>()
                    throw r8
                */
                throw new UnsupportedOperationException("Method not decompiled: kp2.C41527t1.e.a.emit(lp2.b, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C55847m c55847m, InterfaceC3127m interfaceC3127m, RoomTravelerSelectorState roomTravelerSelectorState, Function2<? super EGDSRoomsTravelerSelectorFragment, ? super Boolean, Unit> function2, boolean z14, Function2<? super EGDSRoomsTravelerSelectorFragment, ? super Boolean, Unit> function22, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f165030e = c55847m;
            this.f165031f = interfaceC3127m;
            this.f165032g = roomTravelerSelectorState;
            this.f165033h = function2;
            this.f165034i = z14;
            this.f165035j = function22;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f165030e, this.f165031f, this.f165032g, this.f165033h, this.f165034i, this.f165035j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f165029d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InterfaceC44540b> interfaceC5604iM174257s = this.f165030e.m174257s();
                a aVar = new a(this.f165031f, this.f165032g, this.f165033h, this.f165034i, this.f165035j);
                this.f165029d = 1;
                if (interfaceC5604iM174257s.collect(aVar, this) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelerSelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kp2.t1$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RoomTravelerSelectorState f165045d;

        /* renamed from: e */
        public final /* synthetic */ C55847m f165046e;

        public f(RoomTravelerSelectorState roomTravelerSelectorState, C55847m c55847m) {
            this.f165045d = roomTravelerSelectorState;
            this.f165046e = c55847m;
        }

        /* renamed from: h */
        public static final Unit m130890h(C55847m c55847m, InterfaceC44539a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c55847m.m174242e(it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m130891g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1014142140, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.TravelerSelection.<anonymous> (TravelerSelection.kt:121)");
            }
            RoomTravelerSelectorState roomTravelerSelectorState = this.f165045d;
            interfaceC3048a.mo12271u(-62281636);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f165046e);
            final C55847m c55847m = this.f165046e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kp2.u1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41527t1.f.m130890h(c55847m, (InterfaceC44539a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C41527t1.m130878s(roomTravelerSelectorState, (Function1) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m130891g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerSelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp2.t1$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f165047d;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f165047d = function2;
        }

        /* renamed from: a */
        public final void m130892a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(559757254, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.TravelerSelection.<anonymous> (TravelerSelection.kt:126)");
            }
            this.f165047d.invoke(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130892a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m130839A(final String str, final C3143y c3143y, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(899661042);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3143y) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(899661042, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.PopulateErrorSummary (TravelerSelection.kt:301)");
            }
            C18424f.m45871b(new EGDSErrorSummaryAttributes(str, null, 2, null), FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, c3143y), false, null, 3, null), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41527t1.m130840B(str, c3143y, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m130840B(String str, C3143y c3143y, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m130839A(str, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m130841C(Modifier modifier, final RoomTravelerSelectorState roomTravelerSelectorState, final Function1<? super InterfaceC44539a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-416365447);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(roomTravelerSelectorState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-416365447, i16, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.RoomTravelerSelectionSections (TravelerSelection.kt:235)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            Modifier modifierM7561E = C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null);
            LazyListState listState = roomTravelerSelectorState.getListState();
            interfaceC3048aMo12172C.mo12271u(-1824473527);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(roomTravelerSelectorState) | ((i16 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kp2.i1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41527t1.m130842D(roomTravelerSelectorState, function1, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM7561E, listState, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 6, 252);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41527t1.m130843E(modifier3, roomTravelerSelectorState, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m130842D(RoomTravelerSelectorState roomTravelerSelectorState, Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1524823811, true, new a(roomTravelerSelectorState)), 3, null);
        List<RoomState> listM166388i = roomTravelerSelectorState.m166388i();
        LazyColumn.mo7967j(listM166388i.size(), null, new c(listM166388i), C76975c.m241306c(-1091073711, true, new d(listM166388i, roomTravelerSelectorState, function1)));
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1799384838, true, new b(roomTravelerSelectorState, function1)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m130843E(Modifier modifier, RoomTravelerSelectorState roomTravelerSelectorState, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130841C(modifier, roomTravelerSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m130844F(final ToolbarState toolbarState, final Function1<? super InterfaceC44539a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(900802560);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(toolbarState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(900802560, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.RoomTravelerSelectorToolBar (TravelerSelection.kt:316)");
            }
            interfaceC3048aMo12172C.mo12271u(-290424549);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kp2.e1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41527t1.m130845G(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            if (C76118a.m238294g(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-413047090);
                C29279h.m87161b(new AbstractC54976y.a(C76118a.m238292e(interfaceC3048aMo12172C, 0)), enumC54971t, function0, C3519q2.m15206a(Modifier.INSTANCE, "TravelerSelectorRoomEGDSTeamToolbar"), toolbarState.getTitle(), null, null, true, toolbarState.getNavigationIconContentDescription(), null, null, null, null, interfaceC3048aMo12172C, AbstractC54976y.a.f217507d | 12586032, 0, 7776);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-412567706);
                C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217496e, new EGDSToolBarNavigationItem(enumC54971t, null, false, toolbarState.getNavigationIconContentDescription(), function0, 6, null), new EGDSToolBarTitleItem(toolbarState.getTitle(), null, null, 6, null), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "TravelerSelectorRoomToolbar"), null, interfaceC3048aMo12172C, 48, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41527t1.m130846H(toolbarState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m130845G(Function1 function1) {
        function1.invoke(InterfaceC44539a.c.f178869a);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m130846H(ToolbarState toolbarState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m130844F(toolbarState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0145  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m130847I(@org.jetbrains.annotations.NotNull final q10.EGDSRoomsTravelerSelectorFragment r25, hq2.SoftPackagesState r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super q10.EGDSRoomsTravelerSelectorFragment, ? super java.lang.Boolean, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super q10.EGDSRoomsTravelerSelectorFragment, ? super java.lang.Boolean, kotlin.Unit> r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kp2.C41527t1.m130847I(q10.s, hq2.v, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m130848J() {
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m130849K(C55847m c55847m) {
        c55847m.m174242e(new InterfaceC44539a.OnDismissed(false));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m130850L(C55847m c55847m) {
        c55847m.m174242e(new InterfaceC44539a.OnDismissed(false));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m130851M(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, SoftPackagesState softPackagesState, Function2 function2, Function2 function22, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130847I(eGDSRoomsTravelerSelectorFragment, softPackagesState, function2, function22, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m130852N(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, SoftPackagesState softPackagesState, Function2 function2, Function2 function22, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130847I(eGDSRoomsTravelerSelectorFragment, softPackagesState, function2, function22, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m130853O(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m130854P(RoomTravelerSelectorState roomTravelerSelectorState, Function0 function0, C55847m c55847m) {
        if (!roomTravelerSelectorState.getBottomSheetState().m33438d()) {
            function0.invoke();
            c55847m.m174242e(new InterfaceC44539a.OnDismissed(true));
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m130855Q(C55847m c55847m) {
        c55847m.m174242e(InterfaceC44539a.b.f178868a);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final boolean m130859U(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(906681380);
        if (C3049b.m12463J()) {
            C3049b.m12472S(906681380, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.shouldBeModalScreen (TravelerSelection.kt:348)");
        }
        boolean z14 = false;
        if (C76118a.m238297j(interfaceC3048a, 0) && C76118a.m238293f(interfaceC3048a, 0)) {
            z14 = true;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: s */
    public static final void m130878s(final RoomTravelerSelectorState roomTravelerSelectorState, final Function1<? super InterfaceC44539a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        float fM48128C5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1642881471);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(roomTravelerSelectorState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1642881471, i16, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.Content (TravelerSelection.kt:170)");
            }
            C73823s c73823s = C73823s.f298277a;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(c73823s.m232864d(C1882e.m6778d(companion, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null)), "TravelerSelector");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            boolean zM238294g = C76118a.m238294g(interfaceC3048aMo12172C, 0);
            m130844F(roomTravelerSelectorState.getToolbarState(), function1, interfaceC3048aMo12172C, i16 & 112);
            if (zM238294g) {
                interfaceC3048aMo12172C.mo12271u(613273562);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(613358874);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (zM238294g) {
                interfaceC3048aMo12172C.mo12271u(2098003375);
                fM48128C5 = C76118a.m238288a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(2098004641);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            m130841C(C3519q2.m15206a(C76120c.m238302c(InterfaceC2039q.m7546b(c2044s, C1998d1.m7350m(companion, fM48128C5, 0.0f, 2, null), 1.0f, false, 2, null)), "TravelerSelectorRoomMainContainer"), roomTravelerSelectorState, function1, interfaceC3048aMo12172C, (i16 << 3) & 1008, 0);
            m130883x(roomTravelerSelectorState, function1, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41527t1.m130879t(roomTravelerSelectorState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m130879t(RoomTravelerSelectorState roomTravelerSelectorState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m130878s(roomTravelerSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m130880u(final AddButtonState addButtonState, final Function1<? super InterfaceC44539a, Unit> function1, final C3143y c3143y, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1285359625);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(addButtonState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3143y) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1285359625, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.PopulateAddMoreRoomButton (TravelerSelection.kt:275)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            Modifier modifierM7574i = C2043r1.m7574i(modifierM7573h, C71327f.m223050a(enumC82438h.getDimens().getHeight(), interfaceC3048aMo12172C, 0));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), null, addButtonState.getTitle(), false, addButtonState.getEnabled(), false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(298027978);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kp2.k1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41527t1.m130881v(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, FocusableKt.m6657c(C3144z.m13102a(C3519q2.m15206a(c2024l.mo7508d(companion, companion2.m12811n()), "TravelerSelectorRoomAddMoreButton"), c3143y), false, null, 3, null), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41527t1.m130882w(addButtonState, function1, c3143y, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m130881v(Function1 function1) {
        function1.invoke(InterfaceC44539a.a.f178867a);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m130882w(AddButtonState addButtonState, Function1 function1, C3143y c3143y, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m130880u(addButtonState, function1, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m130883x(final RoomTravelerSelectorState roomTravelerSelectorState, final Function1<? super InterfaceC44539a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        float fM48112A5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1609327522);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(roomTravelerSelectorState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1609327522, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.PopulateDoneButton (TravelerSelection.kt:203)");
            }
            if (C76118a.m238294g(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1868393621);
                fM48112A5 = C76118a.m238288a(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1868395143);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            int i16 = i15;
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            String doneButtonTitle = roomTravelerSelectorState.getDoneButtonTitle();
            Modifier modifierM15206a = C3519q2.m15206a(C76120c.m238302c(C2043r1.m7573h(c2024l.mo7508d(C1998d1.m7349l(companion, fM48112A5, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), companion2.m12799b()), 0.0f, 1, null)), "TravelerSelectorRoomDoneButton");
            interfaceC3048aMo12172C.mo12271u(1160537837);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kp2.g1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41527t1.m130884y(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45619h(primary, (Function0) objMo12199O, modifierM15206a, null, doneButtonTitle, null, false, false, false, null, null, interfaceC3048aMo12172C, 6, 6, 1000);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41527t1.m130885z(roomTravelerSelectorState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m130884y(Function1 function1) {
        function1.invoke(InterfaceC44539a.e.f178871a);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m130885z(RoomTravelerSelectorState roomTravelerSelectorState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m130883x(roomTravelerSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
