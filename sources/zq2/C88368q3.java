package zq2;

import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.TextInputSelection;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadAction;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadData;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jr2.C37919a;
import jr2.C37920b;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kr2.C41583c;
import ma.AbstractC46506w0;
import md0.IdentityInput;
import md0.xk3;
import n10.TypeaheadInfoFragment;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p813zj.ShoppingTextInputField;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import sb3.IconData;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import w12.EnumC78671a;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zq2.C88368q3;

/* compiled from: ShoppingTextInputField.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ad\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022+\u0010\f\u001a'\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u0006j\u0002`\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0094\u0001\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022+\u0010\f\u001a'\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u0006j\u0002`\u000b2\u0006\u0010\u0011\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a?\u0010\u001d\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a)\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0003¢\u0006\u0004\b(\u0010)\u001a!\u0010,\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010\r2\u0006\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-\u001aI\u00104\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00002\b\b\u0002\u00100\u001a\u00020/2\u0016\b\u0002\u00102\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0001¢\u0006\u0004\b4\u00105\u001a«\u0001\u0010E\u001a\u00020D2\b\b\u0002\u00106\u001a\u00020\r2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\r2\b\b\u0002\u00108\u001a\u00020\u00142\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\b\b\u0002\u0010;\u001a\u00020\u00142\n\b\u0002\u0010<\u001a\u0004\u0018\u0001092\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010B\u001a\u00020\u00142\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u0014H\u0001¢\u0006\u0004\bE\u0010F*N\b\u0000\u0010G\"#\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u00062#\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u0006¨\u0006I²\u0006\f\u0010H\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, m122960d2 = {"Lzj/wb;", "textInputField", "Lkotlin/Function1;", "Lar2/b;", "", "filterAction", "Lkotlin/Function2;", "Lzq2/h;", "Lkotlin/ParameterName;", "name", "inputType", "Lcom/eg/shareduicomponents/sortandfilter/OnTextInputFieldClicked;", "onInputClicked", "", "sectionTitle", "r", "(Lzj/wb;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "Ln0/i1;", TextNodeElement.JSON_PROPERTY_TEXT, "", "shouldOpenModal", "showTypeahead", "A", "(Lzj/wb;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ln0/i1;Ljava/lang/String;ZLn0/i1;Landroidx/compose/runtime/a;II)V", "p", "(Lzj/wb;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "selected", "hotelId", "M", "(Lkotlin/jvm/functions/Function1;Lzj/wb;Ljava/lang/String;Ljava/lang/String;)V", "L", "(Lkotlin/jvm/functions/Function1;Lzj/wb;)V", "Ltz2/v;", "tracking", "P", "(Lzj/wb;Ltz2/v;)V", "Lkotlin/Function0;", "onClick", "Lsb3/s;", "K", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lsb3/s;", "title", "hint", "J", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "textField", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "onSelectionClicked", "onCloseClick", Defaults.ABLY_VERSION_PARAM, "(Lzj/wb;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "placeholder", "client", "isDestination", "", "maxResults", "personalize", "regionType", "regionId", "typeAheadFeatures", "emptyResultsPlaceholder", CarConstants.KEY_LINE_OF_BUSINESS, "packageType", "showSearchInputTextItem", "multiSelect", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "O", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLandroidx/compose/runtime/a;III)Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "OnTextInputFieldClicked", "useSUITypeahead", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.q3 */
/* loaded from: classes2.dex */
public final class C88368q3 {

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingTextInputFieldKt$SetupSignals$1$1", m123675f = "ShoppingTextInputField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zq2.q3$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365709d;

        /* renamed from: e */
        public /* synthetic */ Object f365710e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingTextInputField f365711f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f365712g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f365713h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ShoppingTextInputField shoppingTextInputField, InterfaceC77835d interfaceC77835d, Function1<? super InterfaceC5119b, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f365711f = shoppingTextInputField;
            this.f365712g = interfaceC77835d;
            this.f365713h = function1;
        }

        /* renamed from: n */
        public static final Unit m278074n(List list, ShoppingTextInputField shoppingTextInputField, Function1 function1, C41583c c41583c) {
            if (list.contains(c41583c.getTopic())) {
                C37920b.m113645e(shoppingTextInputField, c41583c, function1);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f365711f, this.f365712g, this.f365713h, continuation);
            aVar.f365710e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f365709d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f365710e;
            List<ShoppingTextInputField.TextInputReceiver> listM276291p = this.f365711f.m276291p();
            if (listM276291p != null) {
                List<ShoppingTextInputField.TextInputReceiver> list = listM276291p;
                final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ShoppingTextInputField.TextInputReceiver) it.next()).getSortAndFilterSignalReceiver().getSignalId());
                }
                InterfaceC77835d interfaceC77835d = this.f365712g;
                final ShoppingTextInputField shoppingTextInputField = this.f365711f;
                final Function1<InterfaceC5119b, Unit> function1 = this.f365713h;
                C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: zq2.p3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C88368q3.a.m278074n(arrayList, shoppingTextInputField, function1, (C41583c) obj2);
                    }
                });
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingTextInputFieldKt$SetupSignals$2$1", m123675f = "ShoppingTextInputField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zq2.q3$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365714d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingTextInputField f365715e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f365716f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ShoppingTextInputField shoppingTextInputField, InterfaceC77835d interfaceC77835d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f365715e = shoppingTextInputField;
            this.f365716f = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f365715e, this.f365716f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List listM123527n;
            C23268a.m68194g();
            if (this.f365714d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            String selected = this.f365715e.getSelected();
            xk3 xk3Var = (selected == null || !StringsKt.m130339n0(selected)) ? xk3.f206183j : xk3.f206184k;
            InterfaceC77835d interfaceC77835d = this.f365716f;
            List<ShoppingTextInputField.TextInputEmitter> listM276290o = this.f365715e.m276290o();
            if (listM276290o != null) {
                List<ShoppingTextInputField.TextInputEmitter> list = listM276290o;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    listM123527n.add(((ShoppingTextInputField.TextInputEmitter) it.next()).getSortAndFilterSignalEmitter());
                }
            } else {
                listM123527n = null;
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            String selected2 = this.f365715e.getSelected();
            if (selected2 == null) {
                selected2 = "";
            }
            C37919a.m113638d(interfaceC77835d, listM123527n, xk3Var, 0, null, selected2, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingTextInputFieldKt$ShoppingTextInputField$2$1", m123675f = "ShoppingTextInputField.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: zq2.q3$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365717d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f365718e;

        /* renamed from: f */
        public final /* synthetic */ boolean f365719f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f365720g;

        /* renamed from: h */
        public final /* synthetic */ ShoppingTextInputField f365721h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53449i1<String> interfaceC53449i1, boolean z14, Function1<? super InterfaceC5119b, Unit> function1, ShoppingTextInputField shoppingTextInputField, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f365718e = interfaceC53449i1;
            this.f365719f = z14;
            this.f365720g = function1;
            this.f365721h = shoppingTextInputField;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f365718e, this.f365719f, this.f365720g, this.f365721h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f365717d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f365717d = 1;
                if (C84143y0.m264760b(200L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            if ((this.f365718e.getValue().length() == 0 || !StringsKt.m130339n0(this.f365718e.getValue())) && !this.f365719f) {
                C88368q3.m278044N(this.f365720g, this.f365721h, this.f365718e.getValue(), null, 8, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0101  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278031A(final p813zj.ShoppingTextInputField r34, final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r35, final kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r36, final java.lang.String r37, final kotlin.InterfaceC53449i1<java.lang.String> r38, java.lang.String r39, boolean r40, kotlin.InterfaceC53449i1<java.lang.Boolean> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88368q3.m278031A(zj.wb, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, java.lang.String, n0.i1, java.lang.String, boolean, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m278032B(Function1 function1, ShoppingTextInputField shoppingTextInputField) {
        m278042L(function1, shoppingTextInputField);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final boolean m278033C(AbstractC74583o abstractC74583o) {
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322394G2.getId()).isVariant1();
    }

    /* renamed from: D */
    public static final boolean m278034D(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final Unit m278035E(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m278036F(ShoppingTextInputField shoppingTextInputField, InterfaceC74590v interfaceC74590v, InterfaceC3127m interfaceC3127m, InterfaceC2642u KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        m278046P(shoppingTextInputField, interfaceC74590v);
        InterfaceC3127m.m13023e(interfaceC3127m, false, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m278037G(boolean z14, ShoppingTextInputField shoppingTextInputField, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, Function2 function2, Lazy lazy) {
        if (z14) {
            m278046P(shoppingTextInputField, interfaceC74590v);
            if (m278034D(lazy)) {
                interfaceC53449i1.setValue(Boolean.TRUE);
            } else {
                function2.invoke(shoppingTextInputField, C88329j.f365537a);
            }
        } else {
            function2.invoke(shoppingTextInputField, C88324i.f365512a);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m278038H(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m278039I(ShoppingTextInputField shoppingTextInputField, Function1 function1, Function2 function2, String str, InterfaceC53449i1 interfaceC53449i1, String str2, boolean z14, InterfaceC53449i1 interfaceC53449i12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278031A(shoppingTextInputField, function1, function2, str, interfaceC53449i1, str2, z14, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final String m278040J(String str, String str2) {
        if (str == null || str.length() == 0) {
            return str2;
        }
        return str + ", " + str2;
    }

    /* renamed from: K */
    public static final IconData m278041K(String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1176322261);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1176322261, i14, -1, "com.eg.shareduicomponents.sortandfilter.getTrailingIcon (ShoppingTextInputField.kt:263)");
        }
        IconData iconData = (str == null || str.length() == 0) ? null : new IconData(C18515R.drawable.icon__close, null, function0, 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }

    /* renamed from: L */
    public static final void m278042L(Function1<? super InterfaceC5119b, Unit> function1, ShoppingTextInputField shoppingTextInputField) {
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new TextInputSelection(shoppingTextInputField.m276277a((65407 & 1) != 0 ? shoppingTextInputField.__typename : null, (65407 & 2) != 0 ? shoppingTextInputField.action : null, (65407 & 4) != 0 ? shoppingTextInputField.id : null, (65407 & 8) != 0 ? shoppingTextInputField.label : null, (65407 & 16) != 0 ? shoppingTextInputField.placeholder : null, (65407 & 32) != 0 ? shoppingTextInputField.primary : null, (65407 & 64) != 0 ? shoppingTextInputField.secondary : null, (65407 & 128) != 0 ? shoppingTextInputField.selected : "", (65407 & 256) != 0 ? shoppingTextInputField.typeaheadInfo : null, (65407 & 512) != 0 ? shoppingTextInputField.icon : null, (65407 & 1024) != 0 ? shoppingTextInputField.analytics : null, (65407 & 2048) != 0 ? shoppingTextInputField.multiSelections : null, (65407 & 4096) != 0 ? shoppingTextInputField.autoSuggest : null, (65407 & Segment.SIZE) != 0 ? shoppingTextInputField.textInputReceivers : null, (65407 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? shoppingTextInputField.textInputEmitters : null, (65407 & 32768) != 0 ? shoppingTextInputField.shoppingSortAndFilterCommonFields : null), null)));
    }

    /* renamed from: M */
    public static final void m278043M(Function1<? super InterfaceC5119b, Unit> function1, ShoppingTextInputField shoppingTextInputField, String str, String str2) {
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new TextInputSelection(shoppingTextInputField.m276277a((65407 & 1) != 0 ? shoppingTextInputField.__typename : null, (65407 & 2) != 0 ? shoppingTextInputField.action : null, (65407 & 4) != 0 ? shoppingTextInputField.id : null, (65407 & 8) != 0 ? shoppingTextInputField.label : null, (65407 & 16) != 0 ? shoppingTextInputField.placeholder : null, (65407 & 32) != 0 ? shoppingTextInputField.primary : null, (65407 & 64) != 0 ? shoppingTextInputField.secondary : null, (65407 & 128) != 0 ? shoppingTextInputField.selected : str, (65407 & 256) != 0 ? shoppingTextInputField.typeaheadInfo : null, (65407 & 512) != 0 ? shoppingTextInputField.icon : null, (65407 & 1024) != 0 ? shoppingTextInputField.analytics : null, (65407 & 2048) != 0 ? shoppingTextInputField.multiSelections : null, (65407 & 4096) != 0 ? shoppingTextInputField.autoSuggest : null, (65407 & Segment.SIZE) != 0 ? shoppingTextInputField.textInputReceivers : null, (65407 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? shoppingTextInputField.textInputEmitters : null, (65407 & 32768) != 0 ? shoppingTextInputField.shoppingSortAndFilterCommonFields : null), str2)));
    }

    /* renamed from: N */
    public static /* synthetic */ void m278044N(Function1 function1, ShoppingTextInputField shoppingTextInputField, String str, String str2, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            str2 = null;
        }
        m278043M(function1, shoppingTextInputField, str, str2);
    }

    @NotNull
    /* renamed from: O */
    public static final TypeaheadData m278045O(String str, String str2, boolean z14, Integer num, boolean z15, Integer num2, String str3, String str4, String str5, String str6, String str7, boolean z16, String str8, boolean z17, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        String str9;
        String str10;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        interfaceC3048a.mo12271u(2145077650);
        String str11 = (i16 & 1) != 0 ? "" : str;
        String str12 = (i16 & 2) != 0 ? null : str2;
        boolean z18 = (i16 & 4) != 0 ? true : z14;
        Integer num3 = (i16 & 8) != 0 ? null : num;
        boolean z19 = (i16 & 16) != 0 ? false : z15;
        Integer num4 = (i16 & 32) != 0 ? null : num2;
        String str13 = (i16 & 64) != 0 ? null : str3;
        String str14 = (i16 & 128) != 0 ? null : str4;
        String str15 = (i16 & 256) != 0 ? null : str5;
        String str16 = (i16 & 512) != 0 ? null : str6;
        String str17 = (i16 & 1024) != 0 ? null : str7;
        boolean z24 = (i16 & 2048) != 0 ? true : z16;
        String str18 = (i16 & 4096) != 0 ? "" : str8;
        boolean z25 = (i16 & Segment.SIZE) != 0 ? false : z17;
        if (C3049b.m12463J()) {
            str9 = str12;
            str10 = "";
            C3049b.m12472S(2145077650, i14, i15, "com.eg.shareduicomponents.sortandfilter.shoppingTextInputTypeAheadProperties (ShoppingTextInputField.kt:342)");
        } else {
            str9 = str12;
            str10 = "";
        }
        IdentityInput identityInputM146515a = C66892f0.m209675E(interfaceC3048a, 0).m158964h().m146515a();
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        if (strM146515a == null) {
            strM146515a = str10;
        }
        IdentityInput identityInputM146515a2 = C66892f0.m209675E(interfaceC3048a, 0).m158964h().m146515a();
        String duaid = identityInputM146515a2 != null ? identityInputM146515a2.getDuaid() : null;
        TypeaheadData typeaheadData = new TypeaheadData(strM146515a, duaid == null ? str10 : duaid, C66892f0.m209675E(interfaceC3048a, 0).getSiteId(), C66892f0.m209675E(interfaceC3048a, 0).getLocale(), str11, str18, null, null, new TypeaheadInfoFragment(str9, z18, str16, num3, str17, z19, num4, str13, str14, str15), 0L, z25, null, false, null, null, null, null, null, null, false, z24, false, null, null, false, false, false, false, false, false, false, false, false, -540022080, 1, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return typeaheadData;
    }

    /* renamed from: P */
    public static final void m278046P(ShoppingTextInputField shoppingTextInputField, InterfaceC74590v interfaceC74590v) {
        C68042r.m213549l(interfaceC74590v, shoppingTextInputField.getAnalytics().getClientSideAnalytics());
    }

    /* renamed from: p */
    public static final void m278062p(final ShoppingTextInputField shoppingTextInputField, final boolean z14, final Function1<? super InterfaceC5119b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(729385724);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingTextInputField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(729385724, i15, -1, "com.eg.shareduicomponents.sortandfilter.SetupSignals (ShoppingTextInputField.kt:192)");
            }
            if (z14) {
                Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
                if (objMo12231e == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                InterfaceC77835d interfaceC77835d = (InterfaceC77835d) objMo12231e;
                String selected = shoppingTextInputField.getSelected();
                interfaceC3048aMo12172C.mo12271u(728243645);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(shoppingTextInputField) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(shoppingTextInputField, interfaceC77835d, function1, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(selected, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                String selected2 = shoppingTextInputField.getSelected();
                interfaceC3048aMo12172C.mo12271u(728261134);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(shoppingTextInputField) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(shoppingTextInputField, interfaceC77835d, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(selected2, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.b3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88368q3.m278063q(shoppingTextInputField, z14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m278063q(ShoppingTextInputField shoppingTextInputField, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278062p(shoppingTextInputField, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019e  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278064r(@org.jetbrains.annotations.NotNull final p813zj.ShoppingTextInputField r17, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r19, java.lang.String r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88368q3.m278064r(zj.wb, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m278065s(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m278066t(InterfaceC53449i1 interfaceC53449i1, Function1 function1, ShoppingTextInputField shoppingTextInputField, Function0 function0, SuggestionV4 suggestionV4) {
        String shortestRegionName;
        RegionNames regionNames;
        if (suggestionV4 == null || (regionNames = suggestionV4.getRegionNames()) == null || (shortestRegionName = regionNames.getShortestRegionName(true)) == null) {
            shortestRegionName = "";
        }
        interfaceC53449i1.setValue(shortestRegionName);
        m278043M(function1, shoppingTextInputField, shortestRegionName, suggestionV4 != null ? suggestionV4.getHotelId() : null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m278067u(ShoppingTextInputField shoppingTextInputField, Function1 function1, Function2 function2, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278064r(shoppingTextInputField, function1, function2, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013e  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278068v(@org.jetbrains.annotations.NotNull final p813zj.ShoppingTextInputField r28, androidx.compose.p019ui.Modifier r29, kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4, kotlin.Unit> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88368q3.m278068v(zj.wb, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m278069w(SuggestionV4 suggestionV4) {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m278070x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m278071y(Function1 function1, Function0 function0, TypeaheadAction event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof TypeaheadAction.ItemClicked) {
            function1.invoke(((TypeaheadAction.ItemClicked) event).getSelectedSuggestions());
        } else if (event instanceof TypeaheadAction.RequestDismiss) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m278072z(ShoppingTextInputField shoppingTextInputField, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278068v(shoppingTextInputField, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
