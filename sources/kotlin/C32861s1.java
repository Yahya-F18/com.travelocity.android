package kotlin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.C5118a;
import ar2.InterfaceC5119b;
import ar2.TextInputSelection;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import br2.InterfaceC6925j;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.psr.common.MapConstants;
import com.expediagroup.egds.components.core.views.EGDSLoadingSpinner;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import cu3.C20691b;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.C32861s1;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import or2.AbstractC58284j;
import or2.C58282h;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p813zj.ShoppingSortAndFilterQuickFilter;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingTextInputField;
import p813zj.UiToolbar;
import pz2.InterfaceC61717d;
import sb3.AbstractC68185j;
import tz2.InterfaceC74589u;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import zq2.AbstractC88319h;
import zq2.C88367q2;
import zz2.C89027h;

/* compiled from: ShoppingQuickAccessBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a¿\u0001\u0010\u001c\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052)\u0010\r\u001a%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112-\b\u0002\u0010\u0017\u001a'\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\f0\u0013j\u0002`\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u008e\u0001\u0010'\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052+\u0010\u0017\u001a'\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\f0\u0013j\u0002`\u00162\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b'\u0010(\u001a\u0085\u0001\u0010-\u001a\u00020\f2\b\b\u0002\u0010*\u001a\u00020)2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052-\b\u0002\u0010\u0017\u001a'\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\f0\u0013j\u0002`\u00162!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\f0\u0007H\u0003¢\u0006\u0004\b-\u0010.\u001aP\u0010/\u001a\u00020\f2\b\b\u0002\u0010*\u001a\u00020)2\u0006\u0010#\u001a\u00020\"2-\b\u0002\u0010\u0017\u001a'\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\f0\u0013j\u0002`\u0016H\u0003¢\u0006\u0004\b/\u00100\u001a\u001f\u00104\u001a\b\u0012\u0004\u0012\u00020301*\b\u0012\u0004\u0012\u00020201H\u0000¢\u0006\u0004\b4\u00105\u001a\u001b\u00107\u001a\u0004\u0018\u00010\u00032\b\u00106\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b7\u00108\u001a\u001d\u00109\u001a\u00020\u0011*\u0004\u0018\u00010\u00032\b\u00106\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b9\u0010:\u001a\u0011\u0010;\u001a\u00020)*\u00020)¢\u0006\u0004\b;\u0010<¨\u0006?²\u0006\u000e\u0010=\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010>\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/i1;", "Lhr2/x0$c;", "filterContent", "Lmd0/ge3;", "searchCriteria", "Lbr2/j;", "footerProvider", "Lkotlin/Function1;", "Lma/w0;", "Lkotlin/ParameterName;", "name", "newSearchCriteria", "", "onBottomSheetEvent", "Law3/s0;", "Lzj/wb;", "textInput", "", "isFromMap", "Lkotlin/Function2;", "Lzq2/h;", "inputType", "Lcom/eg/shareduicomponents/sortandfilter/OnTextInputFieldClicked;", "onTextInputFieldClicked", "Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/ty2;", "productShoppingCriteriaInput", "N", "(Ln0/i1;Lmd0/ge3;Lbr2/j;Lkotlin/jvm/functions/Function1;Law3/s0;ZLkotlin/jvm/functions/Function2;Lmd0/w23;Lmd0/ty2;Landroidx/compose/runtime/a;II)V", "Lxv3/o0;", "bottomSheetScope", "Landroidx/compose/material/f2;", "modalBottomSheetState", "Lor2/h;", "bottomSheetViewModel", "Ltz2/u;", "telemetryProvider", "onDismiss", "D", "(Lxv3/o0;Landroidx/compose/material/f2;Lor2/h;Lmd0/ge3;Lbr2/j;Lkotlin/jvm/functions/Function2;Ltz2/u;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "filtersApplied", "onSheetClose", "H", "(Landroidx/compose/ui/Modifier;Lor2/h;Lmd0/ge3;Lbr2/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "u", "(Landroidx/compose/ui/Modifier;Lor2/h;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "Lzj/la$a;", "Lzj/pa;", "a0", "(Ljava/util/List;)Ljava/util/List;", "criteria", "Z", "(Lmd0/ge3;)Lmd0/ge3;", "W", "(Lmd0/ge3;Lmd0/ge3;)Z", "Y", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "closedByButton", "opened", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.s1 */
/* loaded from: classes2.dex */
public final class C32861s1 {

    /* compiled from: ShoppingQuickAccessBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.s1$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C58282h f123824d;

        /* renamed from: e */
        public final /* synthetic */ Function2<ShoppingTextInputField, AbstractC88319h, Unit> f123825e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C58282h c58282h, Function2<? super ShoppingTextInputField, ? super AbstractC88319h, Unit> function2) {
            this.f123824d = c58282h;
            this.f123825e = function2;
        }

        /* renamed from: a */
        public final void m97568a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(788277466, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.LoadingOverlayFilterContent.<anonymous>.<anonymous>.<anonymous> (ShoppingQuickAccessBottomSheet.kt:381)");
            }
            C88367q2.m277974B(this.f123824d.m182375e4().getValue().m182315d(), this.f123824d.m182365U3(), this.f123825e, true, this.f123824d, interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m97568a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessBottomSheetKt$QuickAccessBottomSheet$2$1$1", m123675f = "ShoppingQuickAccessBottomSheet.kt", m123676l = {247}, m123677m = "invokeSuspend")
    /* renamed from: hr2.s1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123826d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f123827e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f123827e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f123827e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f123826d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f123827e;
                this.f123826d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingQuickAccessBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.s1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f123828d;

        /* renamed from: e */
        public final /* synthetic */ C58282h f123829e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingSearchCriteriaInput f123830f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC6925j f123831g;

        /* renamed from: h */
        public final /* synthetic */ Function2<ShoppingTextInputField, AbstractC88319h, Unit> f123832h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f123833i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f123834j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC61717d f123835k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC74589u f123836l;

        /* renamed from: m */
        public final /* synthetic */ String f123837m;

        /* compiled from: ShoppingQuickAccessBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hr2.s1$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C58282h f123838d;

            /* renamed from: e */
            public final /* synthetic */ ShoppingSearchCriteriaInput f123839e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC6925j f123840f;

            /* renamed from: g */
            public final /* synthetic */ Function2<ShoppingTextInputField, AbstractC88319h, Unit> f123841g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC84103o0 f123842h;

            /* renamed from: i */
            public final /* synthetic */ C2738f2 f123843i;

            /* renamed from: j */
            public final /* synthetic */ Function1<Boolean, Unit> f123844j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC61717d f123845k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC74589u f123846l;

            /* renamed from: m */
            public final /* synthetic */ String f123847m;

            /* compiled from: ShoppingQuickAccessBottomSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessBottomSheetKt$QuickAccessBottomSheet$3$1$1$1$1", m123675f = "ShoppingQuickAccessBottomSheet.kt", m123676l = {262}, m123677m = "invokeSuspend")
            /* renamed from: hr2.s1$c$a$a, reason: collision with other inner class name */
            public static final class C89766a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f123848d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f123849e;

                /* renamed from: f */
                public final /* synthetic */ Function1<Boolean, Unit> f123850f;

                /* renamed from: g */
                public final /* synthetic */ boolean f123851g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC61717d f123852h;

                /* renamed from: i */
                public final /* synthetic */ InterfaceC74589u f123853i;

                /* renamed from: j */
                public final /* synthetic */ String f123854j;

                /* renamed from: k */
                public final /* synthetic */ C58282h f123855k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89766a(C2738f2 c2738f2, Function1<? super Boolean, Unit> function1, boolean z14, InterfaceC61717d interfaceC61717d, InterfaceC74589u interfaceC74589u, String str, C58282h c58282h, Continuation<? super C89766a> continuation) {
                    super(2, continuation);
                    this.f123849e = c2738f2;
                    this.f123850f = function1;
                    this.f123851g = z14;
                    this.f123852h = interfaceC61717d;
                    this.f123853i = interfaceC74589u;
                    this.f123854j = str;
                    this.f123855k = c58282h;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89766a(this.f123849e, this.f123850f, this.f123851g, this.f123852h, this.f123853i, this.f123854j, this.f123855k, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f123848d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f123849e;
                        this.f123848d = 1;
                        if (c2738f2.m10810j(this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    this.f123850f.invoke(Boxing.m123669a(true));
                    if (this.f123851g) {
                        if (this.f123852h.isVariant1()) {
                            C89027h.m279701h(this.f123853i, "QuickAccessFilterSplunkEvent", "QuickAccessFilterSearch", C41076s.m123584f(TuplesKt.m122991a("QuickAccessFilterSearch", this.f123854j)));
                        }
                        C58282h.m182332L4(this.f123855k, false, false, 3, null);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89766a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(C58282h c58282h, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC6925j interfaceC6925j, Function2<? super ShoppingTextInputField, ? super AbstractC88319h, Unit> function2, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1<? super Boolean, Unit> function1, InterfaceC61717d interfaceC61717d, InterfaceC74589u interfaceC74589u, String str) {
                this.f123838d = c58282h;
                this.f123839e = shoppingSearchCriteriaInput;
                this.f123840f = interfaceC6925j;
                this.f123841g = function2;
                this.f123842h = interfaceC84103o0;
                this.f123843i = c2738f2;
                this.f123844j = function1;
                this.f123845k = interfaceC61717d;
                this.f123846l = interfaceC74589u;
                this.f123847m = str;
            }

            /* renamed from: h */
            public static final Unit m97571h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1 function1, InterfaceC61717d interfaceC61717d, InterfaceC74589u interfaceC74589u, String str, C58282h c58282h, boolean z14) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C89766a(c2738f2, function1, z14, interfaceC61717d, interfaceC74589u, str, c58282h, null), 3, null);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m97572g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1208923552, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickAccessBottomSheet.<anonymous>.<anonymous> (ShoppingQuickAccessBottomSheet.kt:254)");
                }
                C58282h c58282h = this.f123838d;
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.f123839e;
                InterfaceC6925j interfaceC6925j = this.f123840f;
                Function2<ShoppingTextInputField, AbstractC88319h, Unit> function2 = this.f123841g;
                interfaceC3048a.mo12271u(-1330444545);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f123842h) | interfaceC3048a.mo12203Q(this.f123843i) | interfaceC3048a.mo12268t(this.f123844j) | interfaceC3048a.mo12203Q(this.f123845k) | interfaceC3048a.mo12203Q(this.f123846l) | interfaceC3048a.mo12268t(this.f123847m) | interfaceC3048a.mo12203Q(this.f123838d);
                final InterfaceC84103o0 interfaceC84103o0 = this.f123842h;
                final C2738f2 c2738f2 = this.f123843i;
                final Function1<Boolean, Unit> function1 = this.f123844j;
                final InterfaceC61717d interfaceC61717d = this.f123845k;
                final InterfaceC74589u interfaceC74589u = this.f123846l;
                final String str = this.f123847m;
                final C58282h c58282h2 = this.f123838d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function1 function12 = new Function1() { // from class: hr2.t1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32861s1.c.a.m97571h(interfaceC84103o0, c2738f2, function1, interfaceC61717d, interfaceC74589u, str, c58282h2, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(function12);
                    objMo12199O = function12;
                }
                interfaceC3048a.mo12262r();
                C32861s1.m97522H(null, c58282h, shoppingSearchCriteriaInput, interfaceC6925j, function2, (Function1) objMo12199O, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m97572g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(C2738f2 c2738f2, C58282h c58282h, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC6925j interfaceC6925j, Function2<? super ShoppingTextInputField, ? super AbstractC88319h, Unit> function2, InterfaceC84103o0 interfaceC84103o0, Function1<? super Boolean, Unit> function1, InterfaceC61717d interfaceC61717d, InterfaceC74589u interfaceC74589u, String str) {
            this.f123828d = c2738f2;
            this.f123829e = c58282h;
            this.f123830f = shoppingSearchCriteriaInput;
            this.f123831g = interfaceC6925j;
            this.f123832h = function2;
            this.f123833i = interfaceC84103o0;
            this.f123834j = function1;
            this.f123835k = interfaceC61717d;
            this.f123836l = interfaceC74589u;
            this.f123837m = str;
        }

        /* renamed from: a */
        public final void m97569a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(748398251, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickAccessBottomSheet.<anonymous> (ShoppingQuickAccessBottomSheet.kt:250)");
            }
            C87004d.m273023d(new AbstractC7990d.c(false, C76975c.m241308e(1208923552, true, new a(this.f123829e, this.f123830f, this.f123831g, this.f123832h, this.f123833i, this.f123828d, this.f123834j, this.f123835k, this.f123836l, this.f123837m), interfaceC3048a, 54)), C32861s1.m97539Y(Modifier.INSTANCE), this.f123828d, false, null, interfaceC3048a, AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97569a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessBottomSheetKt$ShoppingQuickAccessBottomSheet$2$1", m123675f = "ShoppingQuickAccessBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hr2.s1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123856d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5625s0<ShoppingTextInputField> f123857e;

        /* renamed from: f */
        public final /* synthetic */ C58282h f123858f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC5625s0<ShoppingTextInputField> interfaceC5625s0, C58282h c58282h, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f123857e = interfaceC5625s0;
            this.f123858f = c58282h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f123857e, this.f123858f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ShoppingTextInputField value;
            C23268a.m68194g();
            if (this.f123856d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5625s0<ShoppingTextInputField> interfaceC5625s0 = this.f123857e;
            if (interfaceC5625s0 != null && (value = interfaceC5625s0.getValue()) != null) {
                this.f123858f.m182365U3().invoke(InterfaceC5119b.INSTANCE.m24122a(new TextInputSelection(value, null, 2, null)));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingQuickAccessBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessBottomSheetKt$ShoppingQuickAccessBottomSheet$3$1", m123675f = "ShoppingQuickAccessBottomSheet.kt", m123676l = {MapConstants.MAP_PADDING}, m123677m = "invokeSuspend")
    /* renamed from: hr2.s1$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123859d;

        /* renamed from: e */
        public final /* synthetic */ C58282h f123860e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingSearchCriteriaInput f123861f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC46506w0<ShoppingSearchCriteriaInput>, Unit> f123862g;

        /* compiled from: ShoppingQuickAccessBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hr2.s1$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ ShoppingSearchCriteriaInput f123863d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC46506w0<ShoppingSearchCriteriaInput>, Unit> f123864e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, Function1<? super AbstractC46506w0<ShoppingSearchCriteriaInput>, Unit> function1) {
                this.f123863d = shoppingSearchCriteriaInput;
                this.f123864e = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0, Continuation<? super Unit> continuation) {
                if (!C32861s1.m97537W(abstractC46506w0.m146515a(), this.f123863d)) {
                    this.f123864e.invoke(abstractC46506w0);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C58282h c58282h, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, Function1<? super AbstractC46506w0<ShoppingSearchCriteriaInput>, Unit> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f123860e = c58282h;
            this.f123861f = shoppingSearchCriteriaInput;
            this.f123862g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f123860e, this.f123861f, this.f123862g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f123859d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<AbstractC46506w0<ShoppingSearchCriteriaInput>> interfaceC5605i0M182371a4 = this.f123860e.m182371a4();
                a aVar = new a(this.f123861f, this.f123862g);
                this.f123859d = 1;
                if (interfaceC5605i0M182371a4.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingQuickAccessBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessBottomSheetKt$ShoppingQuickAccessBottomSheet$5$1", m123675f = "ShoppingQuickAccessBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hr2.s1$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123865d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f123866e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f123867f;

        /* compiled from: ShoppingQuickAccessBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessBottomSheetKt$ShoppingQuickAccessBottomSheet$5$1$1", m123675f = "ShoppingQuickAccessBottomSheet.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
        /* renamed from: hr2.s1$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f123868d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f123869e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f123869e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f123869e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f123868d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f123869e;
                    this.f123868d = 1;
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
        public f(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f123866e = interfaceC84103o0;
            this.f123867f = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f123866e, this.f123867f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f123865d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f123866e, null, null, new a(this.f123867f, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"hr2/s1$g", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.s1$g */
    public static final class g implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Function1 f123870a;

        public g(Function1 function1) {
            this.f123870a = function1;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f123870a.invoke(null);
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.s1$h */
    public static final class h<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(((SelectedValueInput) t15).getId(), ((SelectedValueInput) t14).getId());
        }
    }

    /* renamed from: A */
    public static final Unit m97515A(AbstractC58284j abstractC58284j, InterfaceC77038w semantics) {
        String primary;
        UiToolbar toolbar;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        AbstractC58284j.Default r14 = abstractC58284j instanceof AbstractC58284j.Default ? (AbstractC58284j.Default) abstractC58284j : null;
        if (r14 == null || (toolbar = r14.getToolbar()) == null || (primary = toolbar.getPrimary()) == null) {
            primary = "";
        }
        C77035t.m241632d0(semantics, primary);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m97516B(C58282h c58282h, Function2 function2, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(788277466, true, new a(c58282h, function2)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m97517C(Modifier modifier, C58282h c58282h, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97562u(modifier, c58282h, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97518D(@org.jetbrains.annotations.NotNull final xv3.InterfaceC84103o0 r17, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2738f2 r18, @org.jetbrains.annotations.NotNull final or2.C58282h r19, @org.jetbrains.annotations.NotNull final md0.ShoppingSearchCriteriaInput r20, final br2.InterfaceC6925j r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74589u r23, boolean r24, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32861s1.m97518D(xv3.o0, androidx.compose.material.f2, or2.h, md0.ge3, br2.j, kotlin.jvm.functions.Function2, tz2.u, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m97519E(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m97520F(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m97521G(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, C58282h c58282h, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC6925j interfaceC6925j, Function2 function2, InterfaceC74589u interfaceC74589u, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97518D(interfaceC84103o0, c2738f2, c58282h, shoppingSearchCriteriaInput, interfaceC6925j, function2, interfaceC74589u, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ab  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97522H(androidx.compose.p019ui.Modifier r18, final or2.C58282h r19, final md0.ShoppingSearchCriteriaInput r20, final br2.InterfaceC6925j r21, kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r22, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32861s1.m97522H(androidx.compose.ui.Modifier, or2.h, md0.ge3, br2.j, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m97523I(ShoppingTextInputField shoppingTextInputField, AbstractC88319h abstractC88319h) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<unused var>");
        Intrinsics.checkNotNullParameter(abstractC88319h, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m97524J(C58282h c58282h) {
        c58282h.m182365U3().invoke(InterfaceC5119b.INSTANCE.m24122a(C5118a.f27780a));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m97525K(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m97526L(Function1 function1) {
        function1.invoke(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m97527M(Modifier modifier, C58282h c58282h, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC6925j interfaceC6925j, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97522H(modifier, c58282h, shoppingSearchCriteriaInput, interfaceC6925j, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97528N(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<kotlin.AbstractC32881x0.c> r35, @org.jetbrains.annotations.NotNull final md0.ShoppingSearchCriteriaInput r36, final br2.InterfaceC6925j r37, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super ma.AbstractC46506w0<md0.ShoppingSearchCriteriaInput>, kotlin.Unit> r38, aw3.InterfaceC5625s0<p813zj.ShoppingTextInputField> r39, boolean r40, kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r41, md0.PropertySearchCriteriaInput r42, md0.ProductShoppingCriteriaInput r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 1237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32861s1.m97528N(n0.i1, md0.ge3, br2.j, kotlin.jvm.functions.Function1, aw3.s0, boolean, kotlin.jvm.functions.Function2, md0.w23, md0.ty2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m97529O(ShoppingTextInputField shoppingTextInputField, AbstractC88319h abstractC88319h) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<unused var>");
        Intrinsics.checkNotNullParameter(abstractC88319h, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m97530P(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m97534T(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final InterfaceC53418c0 m97531Q(Function1 function1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new g(function1);
    }

    /* renamed from: R */
    public static final Unit m97532R(InterfaceC53449i1 interfaceC53449i1, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC6925j interfaceC6925j, Function1 function1, InterfaceC5625s0 interfaceC5625s0, boolean z14, Function2 function2, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97528N(interfaceC53449i1, shoppingSearchCriteriaInput, interfaceC6925j, function1, interfaceC5625s0, z14, function2, propertySearchCriteriaInput, productShoppingCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final boolean m97533S(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: T */
    public static final void m97534T(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: U */
    public static final boolean m97535U(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: V */
    public static final void m97536V(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: W */
    public static final boolean m97537W(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2) {
        List<SelectedValueInput> listM123527n;
        List<SelectedValueInput> listM123527n2;
        List<RangeValueInput> listM123527n3;
        List<RangeValueInput> listM123527n4;
        List<BooleanValueInput> listM123527n5;
        List<BooleanValueInput> listM123527n6;
        List<DateValueInput> listM123527n7;
        List<DateValueInput> listM123527n8;
        List<NumberValueInput> listM123527n9;
        List<NumberValueInput> listM123527n10;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d2;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e2;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c2;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M150481f;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M150481f2;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g2;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM97540Z = m97540Z(shoppingSearchCriteriaInput);
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM97540Z2 = m97540Z(shoppingSearchCriteriaInput2);
        if (shoppingSearchCriteriaInputM97540Z == null || (abstractC46506w0M150482g2 = shoppingSearchCriteriaInputM97540Z.m150482g()) == null || (listM123527n = abstractC46506w0M150482g2.m146515a()) == null) {
            listM123527n = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z2 == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM97540Z2.m150482g()) == null || (listM123527n2 = abstractC46506w0M150482g.m146515a()) == null) {
            listM123527n2 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z == null || (abstractC46506w0M150481f2 = shoppingSearchCriteriaInputM97540Z.m150481f()) == null || (listM123527n3 = abstractC46506w0M150481f2.m146515a()) == null) {
            listM123527n3 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z2 == null || (abstractC46506w0M150481f = shoppingSearchCriteriaInputM97540Z2.m150481f()) == null || (listM123527n4 = abstractC46506w0M150481f.m146515a()) == null) {
            listM123527n4 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z == null || (abstractC46506w0M150478c2 = shoppingSearchCriteriaInputM97540Z.m150478c()) == null || (listM123527n5 = abstractC46506w0M150478c2.m146515a()) == null) {
            listM123527n5 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z2 == null || (abstractC46506w0M150478c = shoppingSearchCriteriaInputM97540Z2.m150478c()) == null || (listM123527n6 = abstractC46506w0M150478c.m146515a()) == null) {
            listM123527n6 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z == null || (abstractC46506w0M150480e2 = shoppingSearchCriteriaInputM97540Z.m150480e()) == null || (listM123527n7 = abstractC46506w0M150480e2.m146515a()) == null) {
            listM123527n7 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z2 == null || (abstractC46506w0M150480e = shoppingSearchCriteriaInputM97540Z2.m150480e()) == null || (listM123527n8 = abstractC46506w0M150480e.m146515a()) == null) {
            listM123527n8 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z == null || (abstractC46506w0M150479d2 = shoppingSearchCriteriaInputM97540Z.m150479d()) == null || (listM123527n9 = abstractC46506w0M150479d2.m146515a()) == null) {
            listM123527n9 = C41063f.m123527n();
        }
        if (shoppingSearchCriteriaInputM97540Z2 == null || (abstractC46506w0M150479d = shoppingSearchCriteriaInputM97540Z2.m150479d()) == null || (listM123527n10 = abstractC46506w0M150479d.m146515a()) == null) {
            listM123527n10 = C41063f.m123527n();
        }
        return Intrinsics.m123810e(listM123527n, listM123527n2) && Intrinsics.m123810e(listM123527n3, listM123527n4) && Intrinsics.m123810e(listM123527n5, listM123527n6) && Intrinsics.m123810e(listM123527n7, listM123527n8) && Intrinsics.m123810e(listM123527n9, listM123527n10);
    }

    @NotNull
    /* renamed from: Y */
    public static final Modifier m97539Y(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return Build.VERSION.SDK_INT >= 32 ? C1995c2.m7303a(modifier) : modifier;
    }

    /* renamed from: Z */
    public static final ShoppingSearchCriteriaInput m97540Z(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        if (shoppingSearchCriteriaInput == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<SelectedValueInput> listM146515a = shoppingSearchCriteriaInput.m150482g().m146515a();
        return ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, null, companion.m146519c(listM146515a != null ? CollectionsKt.m123330f1(listM146515a, new h()) : null), 15, null);
    }

    @NotNull
    /* renamed from: a0 */
    public static final List<ShoppingSortAndFilterSection> m97542a0(@NotNull List<ShoppingSortAndFilterQuickFilter.Field> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ShoppingSortAndFilterQuickFilter.Field> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ShoppingSortAndFilterQuickFilter.Field field : list2) {
            arrayList.add(new ShoppingSortAndFilterSection.Field("", field.getShoppingSortAndFilterField(), field.getShoppingMutexField()));
        }
        return C41062e.m123518e(new ShoppingSortAndFilterSection(null, arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97562u(androidx.compose.p019ui.Modifier r14, final or2.C58282h r15, kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32861s1.m97562u(androidx.compose.ui.Modifier, or2.h, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m97563v(ShoppingTextInputField shoppingTextInputField, AbstractC88319h abstractC88319h) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<unused var>");
        Intrinsics.checkNotNullParameter(abstractC88319h, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m97564w(InterfaceC5119b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m97565x(ShoppingTextInputField shoppingTextInputField, AbstractC88319h abstractC88319h) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<unused var>");
        Intrinsics.checkNotNullParameter(abstractC88319h, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final EGDSLoadingSpinner m97566y(Context it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        EGDSLoadingSpinner eGDSLoadingSpinner = new EGDSLoadingSpinner(it, null, 2, null);
        eGDSLoadingSpinner.setSpinnerType(AbstractC68185j.c.f272777i);
        return eGDSLoadingSpinner;
    }

    /* renamed from: z */
    public static final Unit m97567z(Modifier modifier, C58282h c58282h, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97562u(modifier, c58282h, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
