package cd2;

import ae2.C0709j1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import br2.InterfaceC6925j;
import cd2.AbstractC7918j1;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuActionsData;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuActionsSignal;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItemType;
import du3.C23268a;
import java.util.Set;
import kb2.TripsViewData;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.EnumC49272mm;
import md0.IdentityInput;
import md0.MultiItemContextInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.ak2;
import p396l2.C42759h;
import p396l2.C42769r;
import rf2.AbstractC65356c0;
import s30.TripsChangeSaveItemState;
import s72.UISPrimePageIdentity;
import td2.C72193c;
import td2.LodgingPropertiesInputState;
import tv2.C74237f0;
import tv2.C74258q;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingPropertyListing.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¢\u0002\u0010)\u001a\u00020\u001a2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00042\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132#\b\u0002\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u00152\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u00152\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u001f2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00152\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0007¢\u0006\u0004\b)\u0010*\u001a!\u0010-\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010.¨\u00066²\u0006\u000e\u0010/\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u0002038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "Ln0/d3;", "Ltd2/b;", "inputParamsState", "Lmd0/ge3;", "searchCriteriaInput", "Ls30/o4;", "tripState", "", "", "cachedShortlist", "loadingScreenContentDescription", "", "isRegionBlocked", "Ltp1/w0;", "oneKeyInput", "Lcd2/q;", "config", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "Lbr2/j;", "sortAndFilterFooterProvider", "", "lastVisibleValue", "Lkotlin/Function0;", "finishPackageFirstLoad", "Lae2/j1;", "propertyQuickFilterBar", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "Lmd0/ak2;", "packageType", "Ltd2/c;", "splitViewSlimBanner", "y", "(Landroidx/compose/ui/Modifier;Lmd0/u40;Ln0/d3;Lmd0/ge3;Ln0/d3;Ljava/util/Set;Ljava/lang/String;ZLtp1/w0;Lcd2/q;Lkotlin/jvm/functions/Function1;Lbr2/j;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ls72/s;Lmd0/ak2;Ltd2/c;Landroidx/compose/runtime/a;III)V", "", "caused", "k0", "(Ljava/lang/Throwable;Lmd0/u40;)Lcd2/j1;", "showDialog", "showMap", "showSocialShareSheet", "saveModifier", "Ll2/h;", "sheetHeight", "refresh", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.t0 */
/* loaded from: classes19.dex */
public final class C7960t0 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cd2.t0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40821d;

        /* renamed from: e */
        public /* synthetic */ Object f40822e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f40823f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f40824g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f40825h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f40826i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f40823f = interfaceC77835d;
            this.f40824g = coroutineContext;
            this.f40825h = function1;
            this.f40826i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f40823f, this.f40824g, this.f40825h, this.f40826i, continuation);
            aVar.f40822e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40821d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f40822e;
            this.f40823f.subscribe(Reflection.m123839c(ThreeDotsMenuActionsSignal.class), interfaceC84103o0, this.f40824g, this.f40825h, this.f40826i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cd2.t0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40827d;

        /* renamed from: e */
        public /* synthetic */ Object f40828e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f40829f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f40830g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f40831h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f40832i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f40829f = interfaceC77835d;
            this.f40830g = coroutineContext;
            this.f40831h = function1;
            this.f40832i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f40829f, this.f40830g, this.f40831h, this.f40832i, continuation);
            bVar.f40828e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40827d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f40828e;
            this.f40829f.subscribe(Reflection.m123839c(C7957s1.class), interfaceC84103o0, this.f40830g, this.f40831h, this.f40832i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cd2.t0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40833d;

        /* renamed from: e */
        public /* synthetic */ Object f40834e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f40835f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f40836g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f40837h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f40838i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f40835f = interfaceC77835d;
            this.f40836g = coroutineContext;
            this.f40837h = function1;
            this.f40838i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f40835f, this.f40836g, this.f40837h, this.f40838i, continuation);
            cVar.f40834e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40833d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f40834e;
            this.f40835f.subscribe(Reflection.m123839c(C74237f0.class), interfaceC84103o0, this.f40836g, this.f40837h, this.f40838i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cd2.t0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40839d;

        /* renamed from: e */
        public /* synthetic */ Object f40840e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f40841f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f40842g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f40843h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f40844i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f40841f = interfaceC77835d;
            this.f40842g = coroutineContext;
            this.f40843h = function1;
            this.f40844i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f40841f, this.f40842g, this.f40843h, this.f40844i, continuation);
            dVar.f40840e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40839d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f40840e;
            this.f40841f.subscribe(Reflection.m123839c(C74258q.class), interfaceC84103o0, this.f40842g, this.f40843h, this.f40844i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.t0$e */
    public static final class e implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f40845d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f40846e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f40847f;

        /* JADX WARN: Multi-variable type inference failed */
        public e(boolean z14, ContextInput contextInput, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f40845d = z14;
            this.f40846e = contextInput;
            this.f40847f = function1;
        }

        /* renamed from: a */
        public final void m32755a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1195419898, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.LodgingPropertyListing.<anonymous>.<anonymous> (LodgingPropertyListing.kt:248)");
            }
            if (this.f40845d) {
                this.f40847f.invoke(C7960t0.m32739k0(it, this.f40846e));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m32755a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.LodgingPropertyListingKt$LodgingPropertyListing$4$1", m123675f = "LodgingPropertyListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cd2.t0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40848d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<LodgingPropertiesInputState> f40849e;

        /* renamed from: f */
        public final /* synthetic */ C7976x0 f40850f;

        /* renamed from: g */
        public final /* synthetic */ ShoppingSearchCriteriaInput f40851g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC7947q f40852h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d3, C7976x0 c7976x0, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC7947q interfaceC7947q, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f40849e = interfaceC53426d3;
            this.f40850f = c7976x0;
            this.f40851g = shoppingSearchCriteriaInput;
            this.f40852h = interfaceC7947q;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f40849e, this.f40850f, this.f40851g, this.f40852h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LodgingPropertiesInputState value;
            ShoppingContextInput shoppingContext;
            AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
            MultiItemContextInput multiItemContextInputM146515a;
            LodgingPropertiesInputState value2;
            PropertySearchCriteriaInput propertySearchCriteria;
            AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
            LodgingPropertiesInputState value3;
            LodgingPropertiesInputState value4;
            LodgingPropertiesInputState value5;
            LodgingPropertiesInputState value6;
            PropertySearchCriteriaInput propertySearchCriteria2;
            C23268a.m68194g();
            if (this.f40848d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d3 = this.f40849e;
            String id4 = null;
            this.f40850f.m32821H4((interfaceC53426d3 == null || (value6 = interfaceC53426d3.getValue()) == null || (propertySearchCriteria2 = value6.getPropertySearchCriteria()) == null) ? null : propertySearchCriteria2.getPrimary());
            C7976x0 c7976x0 = this.f40850f;
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.f40851g;
            InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d32 = this.f40849e;
            c7976x0.m32887p5(shoppingSearchCriteriaInput, (interfaceC53426d32 == null || (value5 = interfaceC53426d32.getValue()) == null) ? null : value5.getProductShoppingCriteriaInput());
            InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d33 = this.f40849e;
            this.f40850f.m32823I4((interfaceC53426d33 == null || (value4 = interfaceC53426d33.getValue()) == null) ? null : value4.getProductShoppingCriteriaInput());
            InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d34 = this.f40849e;
            this.f40850f.mo32444m3().m260955s((interfaceC53426d34 == null || (value3 = interfaceC53426d34.getValue()) == null) ? null : value3.getShoppingContext(), this.f40852h);
            if (this.f40850f.getSecondaryShoppingSearchCriteria() == null) {
                InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d35 = this.f40849e;
                this.f40850f.m32837P4((interfaceC53426d35 == null || (value2 = interfaceC53426d35.getValue()) == null || (propertySearchCriteria = value2.getPropertySearchCriteria()) == null || (abstractC46506w0M161537d = propertySearchCriteria.m161537d()) == null) ? null : abstractC46506w0M161537d.m146515a());
            }
            InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d36 = this.f40849e;
            if (interfaceC53426d36 != null && (value = interfaceC53426d36.getValue()) != null && (shoppingContext = value.getShoppingContext()) != null && (abstractC46506w0M148775a = shoppingContext.m148775a()) != null && (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) != null) {
                id4 = multiItemContextInputM146515a.getId();
            }
            this.f40850f.m32839Q4(id4);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.LodgingPropertyListingKt$LodgingPropertyListing$5$1", m123675f = "LodgingPropertyListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cd2.t0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40853d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f40854e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<TripsChangeSaveItemState> f40855f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C7976x0 c7976x0, InterfaceC53426d3<TripsChangeSaveItemState> interfaceC53426d3, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f40854e = c7976x0;
            this.f40855f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f40854e, this.f40855f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40853d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C7976x0 c7976x0 = this.f40854e;
            InterfaceC53426d3<TripsChangeSaveItemState> interfaceC53426d3 = this.f40855f;
            c7976x0.m32888q3(interfaceC53426d3 != null ? interfaceC53426d3.getValue() : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.LodgingPropertyListingKt$LodgingPropertyListing$6$1", m123675f = "LodgingPropertyListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cd2.t0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40856d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f40857e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f40858f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(C7976x0 c7976x0, Function1<? super AbstractC7918j1, Unit> function1, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f40857e = c7976x0;
            this.f40858f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f40857e, this.f40858f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40856d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f40857e.m32808B3() != null) {
                Function1<AbstractC7918j1, Unit> function1 = this.f40858f;
                AbstractC7918j1.l lVarM32808B3 = this.f40857e.m32808B3();
                Intrinsics.m123812g(lVarM32808B3);
                function1.invoke(lVarM32808B3);
            }
            this.f40857e.m32807A4(null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.LodgingPropertyListingKt$LodgingPropertyListing$7$1", m123675f = "LodgingPropertyListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cd2.t0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40859d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f40860e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f40861f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C7976x0 c7976x0, ContextInput contextInput, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f40860e = c7976x0;
            this.f40861f = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f40860e, this.f40861f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbstractC46506w0<EnumC49272mm> abstractC46506w0M148362a;
            C23268a.m68194g();
            if (this.f40859d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC53449i1<EnumC49272mm> interfaceC53449i1M32906x3 = this.f40860e.m32906x3();
            IdentityInput identityInputM146515a = this.f40861f.m158964h().m146515a();
            interfaceC53449i1M32906x3.setValue((identityInputM146515a == null || (abstractC46506w0M148362a = identityInputM146515a.m148362a()) == null) ? null : abstractC46506w0M148362a.m146515a());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.LodgingPropertyListingKt$LodgingPropertyListing$8$1", m123675f = "LodgingPropertyListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cd2.t0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40862d;

        /* renamed from: e */
        public final /* synthetic */ C7976x0 f40863e;

        /* renamed from: f */
        public final /* synthetic */ boolean f40864f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C7976x0 c7976x0, boolean z14, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f40863e = c7976x0;
            this.f40864f = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f40863e, this.f40864f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f40862d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f40863e.m32881m5(this.f40864f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.t0$k */
    public /* synthetic */ class k {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40865a;

        static {
            int[] iArr = new int[ThreeDotsMenuItemType.values().length];
            try {
                iArr[ThreeDotsMenuItemType.COMPARE_SELECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThreeDotsMenuItemType.COMPARE_UNSELECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ThreeDotsMenuItemType.COMPARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ThreeDotsMenuItemType.MAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ThreeDotsMenuItemType.SHARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f40865a = iArr;
        }
    }

    /* renamed from: A */
    public static final boolean m32692A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final void m32693B(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: C */
    public static final boolean m32694C(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: D */
    public static final void m32695D(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: E */
    public static final boolean m32696E(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: F */
    public static final void m32697F(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: G */
    public static final Modifier m32698G(InterfaceC53449i1<Modifier> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: H */
    public static final void m32699H(InterfaceC53449i1<Modifier> interfaceC53449i1, Modifier modifier) {
        interfaceC53449i1.setValue(modifier);
    }

    /* renamed from: I */
    public static final float m32700I(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: J */
    public static final void m32701J(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: K */
    public static final Unit m32702K(C7976x0 c7976x0, ThreeDotsMenuActionsSignal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c7976x0.m32899t5(it.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m32703L(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m32704M(C7976x0 c7976x0, C7957s1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object payload = it.getPayload();
        ShoppingJoinListActionsData shoppingJoinListActionsData = payload instanceof ShoppingJoinListActionsData ? (ShoppingJoinListActionsData) payload : null;
        if (shoppingJoinListActionsData != null) {
            c7976x0.m32890q5(shoppingJoinListActionsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m32705N(C7976x0 c7976x0, InterfaceC53449i1 interfaceC53449i1, C74237f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.m123810e(it.getPayload().getSubscriberId(), Constants.PDP_SUBSCRIBER_ID) && !Intrinsics.m123810e(it.getPayload().getSubscriberId(), Constants.PRODUCT_DETAILS_SUBSCRIBER_ID)) {
            c7976x0.m32831M4(it.getPayload());
            m32693B(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final boolean m32706O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P */
    public static final void m32707P(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q */
    public static final Unit m32708Q(Function1 function1, InterfaceC53449i1 interfaceC53449i1, C74258q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC7918j1.x0(it.getPayload()));
        m32707P(interfaceC53449i1, !m32706O(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m32709R(Modifier modifier, ContextInput contextInput, InterfaceC53426d3 interfaceC53426d3, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC53426d3 interfaceC53426d32, Set set, String str, boolean z14, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC7947q interfaceC7947q, Function1 function1, InterfaceC6925j interfaceC6925j, Function1 function12, Function0 function0, Function3 function3, UISPrimePageIdentity uISPrimePageIdentity, ak2 ak2Var, C72193c c72193c, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m32753y(modifier, contextInput, interfaceC53426d3, shoppingSearchCriteriaInput, interfaceC53426d32, set, str, z14, oneKeyLoyaltyBannerInput, interfaceC7947q, function1, interfaceC6925j, function12, function0, function3, uISPrimePageIdentity, ak2Var, c72193c, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m32710S(C7976x0 c7976x0) {
        c7976x0.m32893r5(false);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m32711T(C7976x0 c7976x0, ThreeDotsMenuActionsData threeDotsMenuActionsData, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, ThreeDotsMenuItemType itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        int i14 = k.f40865a[itemType.ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3) {
            c7976x0.m32909z3().m88661T3(threeDotsMenuActionsData.getIndex(), threeDotsMenuActionsData.getCard());
        } else if (i14 == 4) {
            m32695D(interfaceC53449i1, true);
        } else {
            if (i14 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            m32697F(interfaceC53449i12, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m32712U(C7976x0 c7976x0) {
        c7976x0.m32896s5(false);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m32713V() {
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m32714W(InterfaceC53449i1 interfaceC53449i1) {
        m32695D(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m32715X(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m32716Y(C7976x0 c7976x0, InterfaceC53449i1 interfaceC53449i1) {
        Function0<Unit> onCardContentClick;
        ThreeDotsMenuActionsData threeDotsMenuActionsDataM32858a4 = c7976x0.m32858a4();
        if (threeDotsMenuActionsDataM32858a4 != null && (onCardContentClick = threeDotsMenuActionsDataM32858a4.getOnCardContentClick()) != null) {
            onCardContentClick.invoke();
        }
        m32695D(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m32717Z(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m32701J(interfaceC53449i1, C42759h.m134762p(C42769r.m134845f(it.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m32719a0(InterfaceC53449i1 interfaceC53449i1) {
        m32693B(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m32721b0(Function1 function1, TripsViewData tripsViewData) {
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        function1.invoke(new AbstractC7918j1.k0(false));
        function1.invoke(new AbstractC7918j1.l0(tripsViewData));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m32723c0(Function1 function1) {
        function1.invoke(new AbstractC7918j1.k0(true));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m32725d0(float f14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m32699H(interfaceC53449i12, C2043r1.m7574i(C2066z0.m7644e(Modifier.INSTANCE, 0.0f, m32700I(interfaceC53449i1), 1, null), f14));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m32727e0(Modifier modifier, InterfaceC53449i1 interfaceC53449i1) {
        m32699H(interfaceC53449i1, modifier);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m32729f0() {
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m32731g0(C0709j1 c0709j1, Function1 function1, AbstractC7918j1 wrappedInteraction) {
        Intrinsics.checkNotNullParameter(wrappedInteraction, "wrappedInteraction");
        if (wrappedInteraction instanceof AbstractC7918j1.m0) {
            c0709j1.m2274f5(((AbstractC7918j1.m0) wrappedInteraction).getLodgingCardData());
        }
        function1.invoke(wrappedInteraction);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m32733h0(InterfaceC53449i1 interfaceC53449i1) {
        m32697F(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m32735i0(Modifier modifier, ContextInput contextInput, InterfaceC53426d3 interfaceC53426d3, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC53426d3 interfaceC53426d32, Set set, String str, boolean z14, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, InterfaceC7947q interfaceC7947q, Function1 function1, InterfaceC6925j interfaceC6925j, Function1 function12, Function0 function0, Function3 function3, UISPrimePageIdentity uISPrimePageIdentity, ak2 ak2Var, C72193c c72193c, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m32753y(modifier, contextInput, interfaceC53426d3, shoppingSearchCriteriaInput, interfaceC53426d32, set, str, z14, oneKeyLoyaltyBannerInput, interfaceC7947q, function1, interfaceC6925j, function12, function0, function3, uISPrimePageIdentity, ak2Var, c72193c, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final AbstractC7918j1 m32739k0(Throwable th4, ContextInput contextInput) {
        AbstractC46506w0<String> abstractC46506w0M163145b;
        ClientInfoInput clientInfoInputM146515a = contextInput.m158959c().m146515a();
        String name = clientInfoInputM146515a != null ? clientInfoInputM146515a.getName() : null;
        ClientInfoInput clientInfoInputM146515a2 = contextInput.m158959c().m146515a();
        String strM146515a = (clientInfoInputM146515a2 == null || (abstractC46506w0M163145b = clientInfoInputM146515a2.m163145b()) == null) ? null : abstractC46506w0M163145b.m146515a();
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        return new AbstractC7918j1.PrefetchIncompleteError(name, strM146515a, identityInputM146515a != null ? identityInputM146515a.getDuaid() : null, contextInput.toString(), th4);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125 A[PHI: r30
  0x0125: PHI (r30v24 int) = (r30v4 int), (r30v10 int), (r30v11 int) binds: [B:99:0x0123, B:109:0x0140, B:108:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0201 A[PHI: r22
  0x0201: PHI (r22v60 int) = (r22v0 int), (r22v6 int), (r22v7 int) binds: [B:167:0x01ff, B:177:0x021c, B:176:0x0219] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0243 A[PHI: r27
  0x0243: PHI (r27v20 int) = (r27v4 int), (r27v7 int), (r27v8 int) binds: [B:189:0x0241, B:197:0x0257, B:196:0x0254] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x09a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0fe8  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x1004  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x100d  */
    /* JADX WARN: Removed duplicated region for block: B:634:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:635:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32753y(androidx.compose.p019ui.Modifier r62, md0.ContextInput r63, final kotlin.InterfaceC53426d3<td2.LodgingPropertiesInputState> r64, md0.ShoppingSearchCriteriaInput r65, kotlin.InterfaceC53426d3<s30.TripsChangeSaveItemState> r66, java.util.Set<java.lang.String> r67, java.lang.String r68, boolean r69, kotlin.OneKeyLoyaltyBannerInput r70, cd2.InterfaceC7947q r71, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r72, br2.InterfaceC6925j r73, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r74, kotlin.jvm.functions.Function0<kotlin.Unit> r75, kotlin.jvm.functions.Function3<? super ae2.C0709j1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r76, s72.UISPrimePageIdentity r77, md0.ak2 r78, td2.C72193c r79, androidx.compose.runtime.InterfaceC3048a r80, final int r81, final int r82, final int r83) {
        /*
            Method dump skipped, instructions count: 4165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd2.C7960t0.m32753y(androidx.compose.ui.Modifier, md0.u40, n0.d3, md0.ge3, n0.d3, java.util.Set, java.lang.String, boolean, tp1.w0, cd2.q, kotlin.jvm.functions.Function1, br2.j, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, s72.s, md0.ak2, td2.c, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m32754z(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
