package ah2;

import ah2.C0961q1;
import android.content.res.Resources;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.C5886h;
import ch2.C8199a;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expediagroup.egds.tokens.C18518c;
import d00.ProductRatingSummaryQuery;
import d22.C21198b;
import du3.C23268a;
import eg2.C24727c;
import gh2.C30108w3;
import iz2.InterfaceC35841c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import ma.InterfaceC46510y0;
import ma3.EnumC46542e;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import mo.RandomAccessOneQuery;
import mr1.C53095d;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;
import p188dt.ProductHeadlineQuery;
import p449nk.ProductLocationQuery;
import p556qy.PropertySummaryQuery;
import p659v1.C77028m;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p686vz.RelevantContentQuery;
import pm2.C60573d0;
import pz2.EnumC61722i;
import rf2.AbstractC65356c0;
import sy.PropertyDetailsReviewSummary;
import sy.PropertySummaryHeader;
import sy.PropertySummarySpaceOverview;
import tt.ProductHighlightsQuery;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import xv3.InterfaceC84103o0;
import ym2.C85725c0;
import yn2.C85782f;
import yn2.C85785i;
import zm2.C88010e;

/* compiled from: LodgingPropertySummary.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aÐ\u0001\u0010\u001e\u001a\u00020\u00172\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\b28\b\u0002\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u00112#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00170\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aO\u0010$\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0001\u0018\u00010\u00002\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%\u001a\u0080\u0003\u00103\u001a\u00020\u00172\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b28\b\u0002\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u00112#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00170\u00192\u0016\b\u0002\u0010'\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u0001\u0018\u00010\u00002\u0016\b\u0002\u0010)\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0001\u0018\u00010\u00002\u0016\b\u0002\u0010+\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u0001\u0018\u00010\u00002\u0016\b\u0002\u0010-\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u0001\u0018\u00010\u00002\u0016\b\u0002\u0010.\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0001\u0018\u00010\u00002\u0016\b\u0002\u00100\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u0001\u0018\u00010\u00002\u0016\b\u0002\u00101\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0001\u0018\u00010\u00002\u0016\b\u0002\u00102\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0001\u0018\u00010\u0000H\u0007¢\u0006\u0004\b3\u00104\u001a´\u0002\u00105\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00170\u00192\u0014\u0010'\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u0001\u0018\u00010\u00002\u0014\u0010)\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0001\u0018\u00010\u00002\u0014\u0010+\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u0001\u0018\u00010\u00002\u0014\u0010-\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u0001\u0018\u00010\u00002\u0014\u0010.\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0001\u0018\u00010\u00002\u0014\u00100\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u0001\u0018\u00010\u00002\u0014\u00101\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0001\u0018\u00010\u00002\u0014\u00102\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0001\u0018\u00010\u0000H\u0001¢\u0006\u0004\b5\u00106\u001a?\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u00107\"\u0004\b\u0001\u00108*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019H\u0000¢\u0006\u0004\b:\u0010;¨\u0006?²\u0006\u000e\u0010<\u001a\u00020!8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010>\u001a\u00020=8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lqy/s$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lah2/r0;", "propertySummaryConfigData", "", "propertyId", "Lmd0/w23;", "searchCriteria", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "responsePropertyId", "Lqy/s$c;", "propertyInfo", "", "onSuccess", "Lkotlin/Function1;", "Lrf2/c0;", "propertyInteraction", "Liz2/c;", "forceRefresh", "r", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lmd0/u40;Lma/w0;Lah2/r0;Ljava/lang/String;Lma/w0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "featureId", "", "isEnabled", "Lmo/a$b;", "O", "(Lma/w0;Ljava/lang/String;Ljava/lang/String;ZZLandroidx/compose/runtime/a;II)Ln0/d3;", "Lvz/a$c;", "relevantContentStateFlow", "Ld00/c$d;", "productRatingSummaryState", "Ltt/a$b;", "productHighlightsState", "Ldt/a$c;", "productHeadlineState", "checkInCheckOutLayerState", "Lnk/b$b;", "productLocationState", "topPdpHeadLineVisionState", "guestChoiceBannerState", "s", "(Ln0/d3;Lmd0/u40;Lma/w0;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/w23;Lah2/r0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Landroidx/compose/runtime/a;III)V", "E", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lmd0/u40;Lma/w0;Ljava/lang/String;Lmd0/w23;Lah2/r0;Lkotlin/jvm/functions/Function1;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Landroidx/compose/runtime/a;III)V", "T", "R", "mapFn", "P", "(Luz2/d;Lkotlin/jvm/functions/Function1;)Luz2/d;", "shouldForceRefresh", "Lma3/e;", "windowSizeClass", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.q1 */
/* loaded from: classes19.dex */
public final class C0961q1 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ah2.q1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f4727d;

        /* renamed from: e */
        public /* synthetic */ Object f4728e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f4729f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f4730g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f4731h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f4732i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f4729f = interfaceC77835d;
            this.f4730g = coroutineContext;
            this.f4731h = function1;
            this.f4732i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f4729f, this.f4730g, this.f4731h, this.f4732i, continuation);
            aVar.f4728e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f4727d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f4728e;
            this.f4729f.subscribe(Reflection.m123839c(C53095d.class), interfaceC84103o0, this.f4730g, this.f4731h, this.f4732i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertySummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.q1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f4733d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertySummaryQuery.Data>> f4734e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f4735f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<ShoppingContextInput> f4736g;

        /* renamed from: h */
        public final /* synthetic */ String f4737h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f4738i;

        /* renamed from: j */
        public final /* synthetic */ LodgingPropertySummaryConfigData f4739j;

        /* renamed from: k */
        public final /* synthetic */ Function2<String, PropertySummaryQuery.PropertyInfo, Unit> f4740k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AbstractC65356c0, Unit> f4741l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RelevantContentQuery.Data>> f4742m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductRatingSummaryQuery.Data>> f4743n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductHighlightsQuery.Data>> f4744o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductHeadlineQuery.Data>> f4745p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> f4746q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductLocationQuery.Data>> f4747r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> f4748s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> f4749t;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, InterfaceC53426d3<? extends AbstractC76863d<PropertySummaryQuery.Data>> interfaceC53426d3, ContextInput contextInput, AbstractC46506w0<ShoppingContextInput> abstractC46506w02, String str, Modifier modifier, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, Function2<? super String, ? super PropertySummaryQuery.PropertyInfo, Unit> function2, Function1<? super AbstractC65356c0, Unit> function1, InterfaceC53426d3<? extends AbstractC76863d<RelevantContentQuery.Data>> interfaceC53426d32, InterfaceC53426d3<? extends AbstractC76863d<ProductRatingSummaryQuery.Data>> interfaceC53426d33, InterfaceC53426d3<? extends AbstractC76863d<ProductHighlightsQuery.Data>> interfaceC53426d34, InterfaceC53426d3<? extends AbstractC76863d<ProductHeadlineQuery.Data>> interfaceC53426d35, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d36, InterfaceC53426d3<? extends AbstractC76863d<ProductLocationQuery.Data>> interfaceC53426d37, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d38, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d39) {
            this.f4733d = abstractC46506w0;
            this.f4734e = interfaceC53426d3;
            this.f4735f = contextInput;
            this.f4736g = abstractC46506w02;
            this.f4737h = str;
            this.f4738i = modifier;
            this.f4739j = lodgingPropertySummaryConfigData;
            this.f4740k = function2;
            this.f4741l = function1;
            this.f4742m = interfaceC53426d32;
            this.f4743n = interfaceC53426d33;
            this.f4744o = interfaceC53426d34;
            this.f4745p = interfaceC53426d35;
            this.f4746q = interfaceC53426d36;
            this.f4747r = interfaceC53426d37;
            this.f4748s = interfaceC53426d38;
            this.f4749t = interfaceC53426d39;
        }

        /* renamed from: a */
        public final void m2978a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-946820945, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummary.<anonymous> (LodgingPropertySummary.kt:192)");
            }
            C0961q1.m2970s(this.f4734e, this.f4735f, this.f4736g, this.f4737h, this.f4738i, this.f4733d.m146515a(), this.f4739j, this.f4740k, this.f4741l, this.f4742m, this.f4743n, this.f4744o, this.f4745p, this.f4746q, this.f4747r, this.f4748s, this.f4749t, interfaceC3048a, 0, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2978a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertySummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.q1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f4750d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f4750d = function2;
        }

        /* renamed from: a */
        public final void m2979a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-519927526, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummaryViewContainer.<anonymous>.<anonymous>.<anonymous> (LodgingPropertySummary.kt:445)");
            }
            this.f4750d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2979a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertySummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ah2.q1$d */
    public static final class d implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f4751d;

        /* renamed from: e */
        public final /* synthetic */ LodgingPropertySummaryConfigData f4752e;

        /* renamed from: f */
        public final /* synthetic */ boolean f4753f;

        /* renamed from: g */
        public final /* synthetic */ boolean f4754g;

        /* renamed from: h */
        public final /* synthetic */ PropertySearchCriteriaInput f4755h;

        /* renamed from: i */
        public final /* synthetic */ String f4756i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> f4757j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductRatingSummaryQuery.Data>> f4758k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f4759l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertySummaryQuery.Data>> f4760m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> f4761n;

        /* renamed from: o */
        public final /* synthetic */ boolean f4762o;

        /* renamed from: p */
        public final /* synthetic */ String f4763p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductLocationQuery.Data>> f4764q;

        /* renamed from: r */
        public final /* synthetic */ AbstractC46506w0<ShoppingContextInput> f4765r;

        /* renamed from: s */
        public final /* synthetic */ Function1<AbstractC65356c0, Unit> f4766s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductHighlightsQuery.Data>> f4767t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> f4768u;

        /* renamed from: v */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RelevantContentQuery.Data>> f4769v;

        /* renamed from: w */
        public final /* synthetic */ boolean f4770w;

        /* renamed from: x */
        public final /* synthetic */ Modifier f4771x;

        /* compiled from: LodgingPropertySummary.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.LodgingPropertySummaryKt$PropertySummaryViewContainer$2$3$5$1$1$8$1", m123675f = "LodgingPropertySummary.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ah2.q1$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f4772d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC65356c0, Unit> f4773e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super AbstractC65356c0, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f4773e = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f4773e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f4772d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f4773e.invoke(AbstractC65356c0.f.f261887a);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z14, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, boolean z15, boolean z16, PropertySearchCriteriaInput propertySearchCriteriaInput, String str, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3, InterfaceC53426d3<? extends AbstractC76863d<ProductRatingSummaryQuery.Data>> interfaceC53426d32, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC53426d3<? extends AbstractC76863d<PropertySummaryQuery.Data>> interfaceC53426d33, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d34, boolean z17, String str2, InterfaceC53426d3<? extends AbstractC76863d<ProductLocationQuery.Data>> interfaceC53426d35, AbstractC46506w0<ShoppingContextInput> abstractC46506w0, Function1<? super AbstractC65356c0, Unit> function1, InterfaceC53426d3<? extends AbstractC76863d<ProductHighlightsQuery.Data>> interfaceC53426d36, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d37, InterfaceC53426d3<? extends AbstractC76863d<RelevantContentQuery.Data>> interfaceC53426d38, boolean z18, Modifier modifier) {
            this.f4751d = z14;
            this.f4752e = lodgingPropertySummaryConfigData;
            this.f4753f = z15;
            this.f4754g = z16;
            this.f4755h = propertySearchCriteriaInput;
            this.f4756i = str;
            this.f4757j = interfaceC53426d3;
            this.f4758k = interfaceC53426d32;
            this.f4759l = function2;
            this.f4760m = interfaceC53426d33;
            this.f4761n = interfaceC53426d34;
            this.f4762o = z17;
            this.f4763p = str2;
            this.f4764q = interfaceC53426d35;
            this.f4765r = abstractC46506w0;
            this.f4766s = function1;
            this.f4767t = interfaceC53426d36;
            this.f4768u = interfaceC53426d37;
            this.f4769v = interfaceC53426d38;
            this.f4770w = z18;
            this.f4771x = modifier;
        }

        /* renamed from: n */
        public static final PropertyDetailsReviewSummary m2985n(PropertySummaryQuery.Data it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getPropertyInfo().getPropertyDetailsReviewSummary();
        }

        /* renamed from: r */
        public static final Unit m2986r(Function1 function1) {
            function1.invoke(AbstractC65356c0.g.f261888a);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m2987v() {
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m2988w(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77036u.m241678a(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final PropertySummarySpaceOverview.Summary m2989x(PropertySummaryQuery.Data it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getPropertyInfo().getPropertySummarySpaceOverview().getSummary();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m2990m(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m2990m(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3;
            InterfaceC53426d3<AbstractC76863d<RelevantContentQuery.Data>> interfaceC53426d32;
            PropertySearchCriteriaInput propertySearchCriteriaInput;
            InterfaceC53426d3<AbstractC76863d<PropertySummaryQuery.Data>> interfaceC53426d33;
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d34;
            boolean z14;
            String str;
            InterfaceC53426d3<AbstractC76863d<ProductLocationQuery.Data>> interfaceC53426d35;
            AbstractC46506w0<ShoppingContextInput> abstractC46506w0;
            Function1<AbstractC65356c0, Unit> function1;
            InterfaceC53426d3<AbstractC76863d<ProductHighlightsQuery.Data>> interfaceC53426d36;
            Modifier modifier;
            boolean z15;
            String str2;
            LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData;
            Modifier.Companion companion;
            Modifier modifier2;
            PropertySearchCriteriaInput propertySearchCriteriaInput2;
            int i15;
            int i16;
            Modifier modifier3;
            C18518c c18518c;
            int i17;
            final Function1<AbstractC65356c0, Unit> function12;
            Modifier.Companion companion2;
            String str3;
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d37;
            InterfaceC53426d3<AbstractC76863d<ProductRatingSummaryQuery.Data>> interfaceC53426d38;
            Function2<InterfaceC3048a, Integer, Unit> function2;
            float fM48128C5;
            float fM48461s5;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-452052807, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummaryViewContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertySummary.kt:480)");
            }
            boolean z16 = this.f4751d;
            LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData2 = this.f4752e;
            boolean z17 = this.f4753f;
            boolean z18 = this.f4754g;
            PropertySearchCriteriaInput propertySearchCriteriaInput3 = this.f4755h;
            String str4 = this.f4756i;
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d39 = this.f4757j;
            InterfaceC53426d3<AbstractC76863d<ProductRatingSummaryQuery.Data>> interfaceC53426d310 = this.f4758k;
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f4759l;
            InterfaceC53426d3<AbstractC76863d<PropertySummaryQuery.Data>> interfaceC53426d311 = this.f4760m;
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d312 = this.f4761n;
            boolean z19 = this.f4762o;
            String str5 = this.f4763p;
            InterfaceC53426d3<AbstractC76863d<ProductLocationQuery.Data>> interfaceC53426d313 = this.f4764q;
            AbstractC46506w0<ShoppingContextInput> abstractC46506w02 = this.f4765r;
            Function1<AbstractC65356c0, Unit> function13 = this.f4766s;
            InterfaceC53426d3<AbstractC76863d<ProductHighlightsQuery.Data>> interfaceC53426d314 = this.f4767t;
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d315 = this.f4768u;
            InterfaceC53426d3<AbstractC76863d<RelevantContentQuery.Data>> interfaceC53426d316 = this.f4769v;
            boolean z24 = this.f4770w;
            Modifier modifier4 = this.f4771x;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion3);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(-2076860883);
            if (z16) {
                interfaceC3048a2.mo12271u(-2076859786);
                if (!lodgingPropertySummaryConfigData2.getShowHighlightedBenefits() || z17) {
                    interfaceC53426d3 = interfaceC53426d315;
                    interfaceC53426d32 = interfaceC53426d316;
                    propertySearchCriteriaInput = propertySearchCriteriaInput3;
                    interfaceC53426d37 = interfaceC53426d39;
                    interfaceC53426d38 = interfaceC53426d310;
                    function2 = function22;
                    interfaceC53426d33 = interfaceC53426d311;
                    interfaceC53426d34 = interfaceC53426d312;
                    z14 = z19;
                    str = str5;
                    interfaceC53426d35 = interfaceC53426d313;
                    abstractC46506w0 = abstractC46506w02;
                    function1 = function13;
                    interfaceC53426d36 = interfaceC53426d314;
                    modifier = modifier4;
                    z15 = z24;
                    str2 = str4;
                    lodgingPropertySummaryConfigData = lodgingPropertySummaryConfigData2;
                    companion = companion3;
                } else {
                    if (z18) {
                        interfaceC3048a2.mo12271u(41990864);
                        fM48128C5 = C18518c.f60317a.m48461s5(interfaceC3048a2, C18518c.f60318b);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(42088080);
                        fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b);
                        interfaceC3048a2.mo12262r();
                    }
                    Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion3, 0.0f, 1, null), 0.0f, fM48128C5, 1, null);
                    if (z18) {
                        interfaceC3048a2.mo12271u(-2076833057);
                        fM48461s5 = C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(-2076830817);
                        fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a2, C18518c.f60318b);
                        interfaceC3048a2.mo12262r();
                    }
                    Modifier modifierM7352o = C1998d1.m7352o(modifierM7350m, 0.0f, 0.0f, 0.0f, fM48461s5, 7, null);
                    interfaceC53426d37 = interfaceC53426d39;
                    interfaceC53426d38 = interfaceC53426d310;
                    function2 = function22;
                    interfaceC53426d33 = interfaceC53426d311;
                    interfaceC53426d34 = interfaceC53426d312;
                    z14 = z19;
                    str = str5;
                    abstractC46506w0 = abstractC46506w02;
                    interfaceC53426d3 = interfaceC53426d315;
                    interfaceC53426d32 = interfaceC53426d316;
                    function1 = function13;
                    modifier = modifier4;
                    z15 = z24;
                    interfaceC53426d36 = interfaceC53426d314;
                    companion = companion3;
                    propertySearchCriteriaInput = propertySearchCriteriaInput3;
                    interfaceC53426d35 = interfaceC53426d313;
                    lodgingPropertySummaryConfigData = lodgingPropertySummaryConfigData2;
                    C0928j3.m2881b(null, str4, AbstractC46506w0.INSTANCE.m146519c(propertySearchCriteriaInput3), null, null, null, null, null, null, null, false, null, null, null, null, modifierM7352o, interfaceC3048a, 0, 0, 32761);
                    str2 = str4;
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12262r();
                if (interfaceC53426d37 == null) {
                    C85725c0.m269199E(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48168H5(interfaceC3048a2, C18518c.f60318b), 7, null), interfaceC53426d38 != null ? interfaceC53426d38.getValue() : null, function2, interfaceC3048a2, AbstractC76863d.f311893d << 3, 0);
                }
            } else {
                interfaceC53426d3 = interfaceC53426d315;
                interfaceC53426d32 = interfaceC53426d316;
                propertySearchCriteriaInput = propertySearchCriteriaInput3;
                interfaceC53426d33 = interfaceC53426d311;
                interfaceC53426d34 = interfaceC53426d312;
                z14 = z19;
                str = str5;
                interfaceC53426d35 = interfaceC53426d313;
                abstractC46506w0 = abstractC46506w02;
                function1 = function13;
                interfaceC53426d36 = interfaceC53426d314;
                modifier = modifier4;
                z15 = z24;
                str2 = str4;
                lodgingPropertySummaryConfigData = lodgingPropertySummaryConfigData2;
                companion = companion3;
            }
            interfaceC3048a2.mo12262r();
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c2.m48168H5(interfaceC3048a2, i18), 7, null);
            AbstractC76863d<PropertySummaryQuery.Data> value = interfaceC53426d33.getValue();
            interfaceC3048a2.mo12271u(-2076800702);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion5 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion5.m12453a()) {
                objMo12199O = new Function1() { // from class: ah2.r1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0961q1.d.m2985n((PropertySummaryQuery.Data) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            AbstractC76863d abstractC76863dM2951P = C0961q1.m2951P(value, (Function1) objMo12199O);
            int i19 = AbstractC76863d.f311893d;
            C0982u2.m3048i(modifierM7352o2, abstractC76863dM2951P, interfaceC3048a2, i19 << 3, 0);
            interfaceC3048a2.mo12271u(-2076794635);
            if (interfaceC53426d34 == null) {
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                C5886h.m26539c(C3519q2.m15206a(modifier2, "GuestChoicePdpBanner"), null, interfaceC53426d34, null, interfaceC3048a, 0, 10);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-2076784155);
            if (z14) {
                PropertySearchCriteriaInput propertySearchCriteriaInput4 = propertySearchCriteriaInput;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                propertySearchCriteriaInput2 = propertySearchCriteriaInput4;
                String str6 = str2;
                C0925j0.m2873u(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c2.m48168H5(interfaceC3048a2, i18), 7, null), str6, str == null ? "" : str, AbstractC46506w0.INSTANCE.m146519c(propertySearchCriteriaInput4), lodgingPropertySummaryConfigData, interfaceC53426d35, abstractC46506w0, function1, interfaceC3048a3, 0, 0);
                interfaceC3048a2 = interfaceC3048a3;
                str2 = str6;
            } else {
                propertySearchCriteriaInput2 = propertySearchCriteriaInput;
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            C60573d0.m189163d(interfaceC53426d36 != null ? interfaceC53426d36.getValue() : null, C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c2.m48168H5(interfaceC3048a2, i18), 7, null), lodgingPropertySummaryConfigData.getIsTabletMode(), C85785i.m269364b(null, interfaceC3048a4, 0, 1), interfaceC3048a4, (C85782f.f353801k << 9) | i19, 0);
            InterfaceC3048a interfaceC3048a5 = interfaceC3048a4;
            interfaceC3048a5.mo12271u(-2076746810);
            if (lodgingPropertySummaryConfigData.getIsVrOnBexPrimingMessageEnabled()) {
                Modifier modifierM7352o3 = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c2.m48168H5(interfaceC3048a5, i18), 7, null);
                String str7 = str2;
                i15 = i18;
                c18518c = c18518c2;
                i16 = i19;
                modifier3 = modifier2;
                i17 = 1;
                C24727c.m73392b(null, str7, null, null, null, false, null, null, null, null, modifierM7352o3, interfaceC3048a, 0, 0, 1021);
                str2 = str7;
                interfaceC3048a5 = interfaceC3048a;
            } else {
                i15 = i18;
                i16 = i19;
                modifier3 = modifier2;
                c18518c = c18518c2;
                i17 = 1;
            }
            interfaceC3048a5.mo12262r();
            interfaceC3048a5.mo12271u(-2076730132);
            Object objMo12199O2 = interfaceC3048a5.mo12199O();
            if (objMo12199O2 == companion5.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ah2.s1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C0961q1.d.m2987v();
                    }
                };
                interfaceC3048a5.mo12187I(objMo12199O2);
            }
            interfaceC3048a5.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(companion, "PropertySummarySpaceOverview", false, false, (Function0) objMo12199O2, 6, null);
            Modifier.Companion companion6 = companion;
            interfaceC3048a5.mo12271u(-2076726027);
            Object objMo12199O3 = interfaceC3048a5.mo12199O();
            if (objMo12199O3 == companion5.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ah2.t1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0961q1.d.m2988w((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a5.mo12187I(objMo12199O3);
            }
            interfaceC3048a5.mo12262r();
            C18518c c18518c3 = c18518c;
            int i24 = i15;
            Modifier modifierM7352o4 = C1998d1.m7352o(C77028m.m241498f(modifierM245677h, false, (Function1) objMo12199O3, i17, null), 0.0f, 0.0f, 0.0f, c18518c3.m48168H5(interfaceC3048a5, i24), 7, null);
            AbstractC76863d<PropertySummaryQuery.Data> value2 = interfaceC53426d33.getValue();
            interfaceC3048a5.mo12271u(-2076720406);
            Object objMo12199O4 = interfaceC3048a5.mo12199O();
            if (objMo12199O4 == companion5.m12453a()) {
                objMo12199O4 = new Function1() { // from class: ah2.u1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0961q1.d.m2989x((PropertySummaryQuery.Data) obj);
                    }
                };
                interfaceC3048a5.mo12187I(objMo12199O4);
            }
            interfaceC3048a5.mo12262r();
            int i25 = i16;
            C0897d2.m2797i(C0961q1.m2951P(value2, (Function1) objMo12199O4), modifierM7352o4, interfaceC3048a5, i25, 0);
            PropertySearchCriteriaInput propertySearchCriteriaInput5 = propertySearchCriteriaInput2;
            ProductIdentifierInput productIdentifierInputM33559a = propertySearchCriteriaInput5 != null ? C8199a.m33559a(propertySearchCriteriaInput5, str2) : null;
            interfaceC3048a5.mo12271u(-2076712936);
            if (productIdentifierInputM33559a == null) {
                function12 = function1;
            } else {
                function12 = function1;
                C0899e.m2816e(C1998d1.m7352o(C2043r1.m7573h(companion6, 0.0f, i17, null), 0.0f, 0.0f, 0.0f, c18518c3.m48168H5(interfaceC3048a5, i24), 7, null), productIdentifierInputM33559a, function12, interfaceC3048a5, 0, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a5.mo12262r();
            interfaceC3048a5.mo12271u(-2076693954);
            if (interfaceC53426d3 != null) {
                Modifier modifierM7352o5 = C1998d1.m7352o(C3519q2.m15206a(modifier3, ProductDetailsIdentifiers.TEST_TAG_CHECK_IN_CHECK_OUT), 0.0f, 0.0f, 0.0f, c18518c3.m48168H5(interfaceC3048a5, i24), 7, null);
                AbstractC76863d<RandomAccessOneQuery.Data> value3 = interfaceC53426d3.getValue();
                interfaceC3048a5.mo12271u(2132347733);
                boolean zMo12268t = interfaceC3048a5.mo12268t(function12);
                Object objMo12199O5 = interfaceC3048a5.mo12199O();
                if (zMo12268t || objMo12199O5 == companion5.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: ah2.v1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C0961q1.d.m2986r(function12);
                        }
                    };
                    interfaceC3048a5.mo12187I(objMo12199O5);
                }
                interfaceC3048a5.mo12262r();
                C21198b.m62286b(modifierM7352o5, value3, (Function0) objMo12199O5, interfaceC3048a5, i25 << 3);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a5.mo12262r();
            Unit unit4 = Unit.f159932a;
            interfaceC3048a5.mo12271u(-2076675142);
            boolean zMo12268t2 = interfaceC3048a5.mo12268t(function12);
            Object objMo12199O6 = interfaceC3048a5.mo12199O();
            if (zMo12268t2 || objMo12199O6 == companion5.m12453a()) {
                objMo12199O6 = new a(function12, null);
                interfaceC3048a5.mo12187I(objMo12199O6);
            }
            interfaceC3048a5.mo12262r();
            C90423g0.m167427g(unit4, (Function2) objMo12199O6, interfaceC3048a5, 6);
            interfaceC3048a5.mo12271u(-2076667897);
            if (lodgingPropertySummaryConfigData.getRelevantContentBucketValue() != EnumC61722i.f245439f.value()) {
                companion2 = companion6;
                C88010e.m276773d(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c3.m48168H5(interfaceC3048a5, i24), 7, null), interfaceC53426d32, interfaceC3048a5, 0, 0);
            } else {
                companion2 = companion6;
            }
            interfaceC3048a5.mo12262r();
            interfaceC3048a5.mo12271u(-2076654901);
            if (z14) {
                str3 = str2;
            } else {
                Modifier modifierM7352o6 = C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c3.m48168H5(interfaceC3048a5, i24), 7, null);
                InterfaceC3048a interfaceC3048a6 = interfaceC3048a5;
                str3 = str2;
                C0925j0.m2873u(modifierM7352o6, str3, str == null ? "" : str, AbstractC46506w0.INSTANCE.m146519c(propertySearchCriteriaInput5), lodgingPropertySummaryConfigData, interfaceC53426d35, abstractC46506w0, function12, interfaceC3048a6, 0, 0);
                interfaceC3048a5 = interfaceC3048a6;
            }
            interfaceC3048a5.mo12262r();
            interfaceC3048a5.mo12271u(-2076630387);
            if (z15) {
                C0968r3.m3010h(null, propertySearchCriteriaInput5, str3, null, null, interfaceC3048a, 0, 25);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LodgingPropertySummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ah2.q1$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertySearchCriteriaInput f4774d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f4775e;

        /* renamed from: f */
        public final /* synthetic */ String f4776f;

        /* renamed from: g */
        public final /* synthetic */ float f4777g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC65356c0, Unit> f4778h;

        /* JADX WARN: Multi-variable type inference failed */
        public e(PropertySearchCriteriaInput propertySearchCriteriaInput, ContextInput contextInput, String str, float f14, Function1<? super AbstractC65356c0, Unit> function1) {
            this.f4774d = propertySearchCriteriaInput;
            this.f4775e = contextInput;
            this.f4776f = str;
            this.f4777g = f14;
            this.f4778h = function1;
        }

        /* renamed from: i */
        public static final Unit m2993i() {
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m2994k(Function1 function1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new AbstractC65356c0.PropertySummaryExternalLaunchUrlEvent(it));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m2995h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-255076688, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummaryViewContainer.<anonymous>.<anonymous> (LodgingPropertySummary.kt:327)");
            }
            PropertySearchCriteriaInput propertySearchCriteriaInput = this.f4774d;
            if (propertySearchCriteriaInput != null) {
                ContextInput contextInput = this.f4775e;
                String str = this.f4776f;
                float f14 = this.f4777g;
                final Function1<AbstractC65356c0, Unit> function1 = this.f4778h;
                Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, f14, 0.0f, 2, null);
                interfaceC3048a.mo12271u(1072455878);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new Function0() { // from class: ah2.w1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C0961q1.e.m2993i();
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM245677h = C78226i.m245677h(modifierM7350m, "PropertySummaryReviewsDialog", false, false, (Function0) objMo12199O, 6, null);
                interfaceC3048a.mo12271u(1072459719);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ah2.x1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C0961q1.e.m2994k(function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C30108w3.m89780g0(contextInput, str, propertySearchCriteriaInput, modifierM245677h, (Function1) objMo12199O2, null, null, null, interfaceC3048a, 0, 224);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2995h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m2936A(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final boolean m2937B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final void m2938C(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    public static final Unit m2939D(InterfaceC35841c interfaceC35841c, InterfaceC53449i1 interfaceC53449i1, C53095d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        m2938C(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x08d9  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0906  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x09d4  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:398:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0139  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2940E(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r59, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p556qy.PropertySummaryQuery.Data>> r60, @org.jetbrains.annotations.NotNull final md0.ContextInput r61, ma.AbstractC46506w0<md0.ShoppingContextInput> r62, @org.jetbrains.annotations.NotNull final java.lang.String r63, final md0.PropertySearchCriteriaInput r64, @org.jetbrains.annotations.NotNull final ah2.LodgingPropertySummaryConfigData r65, kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r66, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p686vz.RelevantContentQuery.Data>> r67, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<d00.ProductRatingSummaryQuery.Data>> r68, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<tt.ProductHighlightsQuery.Data>> r69, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p188dt.ProductHeadlineQuery.Data>> r70, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r71, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p449nk.ProductLocationQuery.Data>> r72, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r73, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r74, androidx.compose.runtime.InterfaceC3048a r75, final int r76, final int r77, final int r78) {
        /*
            Method dump skipped, instructions count: 2577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0961q1.m2940E(androidx.compose.ui.Modifier, n0.d3, md0.u40, ma.w0, java.lang.String, md0.w23, ah2.r0, kotlin.jvm.functions.Function1, n0.d3, n0.d3, n0.d3, n0.d3, n0.d3, n0.d3, n0.d3, n0.d3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m2941F(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final PropertySummaryHeader m2942G(PropertySummaryQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPropertyInfo().getPropertySummaryHeader();
    }

    /* renamed from: H */
    public static final EnumC46542e m2943H(InterfaceC53426d3<? extends EnumC46542e> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: I */
    public static final Unit m2944I(InterfaceC53449i1 interfaceC53449i1, Boolean bool) {
        interfaceC53449i1.setValue(bool);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m2945J(InterfaceC53449i1 interfaceC53449i1, Boolean bool) {
        interfaceC53449i1.setValue(bool);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m2946K() {
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m2947L(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC65356c0.PropertySummaryExternalLaunchUrlEvent(it));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m2948M(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC65356c0.LinkClicked(it));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m2949N(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, Function1 function1, InterfaceC53426d3 interfaceC53426d32, InterfaceC53426d3 interfaceC53426d33, InterfaceC53426d3 interfaceC53426d34, InterfaceC53426d3 interfaceC53426d35, InterfaceC53426d3 interfaceC53426d36, InterfaceC53426d3 interfaceC53426d37, InterfaceC53426d3 interfaceC53426d38, InterfaceC53426d3 interfaceC53426d39, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m2940E(modifier, interfaceC53426d3, contextInput, abstractC46506w0, str, propertySearchCriteriaInput, lodgingPropertySummaryConfigData, function1, interfaceC53426d32, interfaceC53426d33, interfaceC53426d34, interfaceC53426d35, interfaceC53426d36, interfaceC53426d37, interfaceC53426d38, interfaceC53426d39, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> m2950O(@NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull String propertyId, @NotNull String featureId, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a;
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        interfaceC3048a.mo12271u(1046836923);
        boolean z16 = (i15 & 8) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1046836923, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.getFastTrackData (LodgingPropertySummary.kt:232)");
        }
        InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3M26544h = null;
        if (z15 && (propertySearchCriteriaInputM146515a = searchCriteria.m146515a()) != null) {
            interfaceC53426d3M26544h = C5886h.m26544h(featureId, null, C8199a.m33559a(propertySearchCriteriaInputM146515a, propertyId), null, z16, null, null, interfaceC3048a, ((i14 >> 6) & 14) | ((i14 << 3) & 57344), 106);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M26544h;
    }

    @NotNull
    /* renamed from: P */
    public static final <T, R> AbstractC76863d<R> m2951P(@NotNull AbstractC76863d<? extends T> abstractC76863d, @NotNull Function1<? super T, ? extends R> mapFn) {
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        Intrinsics.checkNotNullParameter(mapFn, "mapFn");
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
            return new AbstractC76863d.Success(mapFn.invoke((Object) success.mo240752a()), success.getCached(), success.m240760e(), null, 8, null);
        }
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
            InterfaceC0005a.c cVar = (Object) error.mo240752a();
            return new AbstractC76863d.Error(cVar != null ? mapFn.invoke(cVar) : null, error.getThrowable(), error.m240754c(), null, 8, null);
        }
        if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC0005a.c cVar2 = (Object) ((AbstractC76863d.Loading) abstractC76863d).mo240752a();
        return new AbstractC76863d.Loading(cVar2 != null ? mapFn.invoke(cVar2) : null, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0122  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2969r(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p556qy.PropertySummaryQuery.Data>> r27, androidx.compose.p019ui.Modifier r28, md0.ContextInput r29, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.ShoppingContextInput> r30, @org.jetbrains.annotations.NotNull final ah2.LodgingPropertySummaryConfigData r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r33, kotlin.jvm.functions.Function2<? super java.lang.String, ? super p556qy.PropertySummaryQuery.PropertyInfo, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r35, iz2.InterfaceC35841c r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 1122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0961q1.m2969r(n0.d3, androidx.compose.ui.Modifier, md0.u40, ma.w0, ah2.r0, java.lang.String, ma.w0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013b  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2970s(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p556qy.PropertySummaryQuery.Data>> r37, @org.jetbrains.annotations.NotNull final md0.ContextInput r38, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.ShoppingContextInput> r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, androidx.compose.p019ui.Modifier r41, md0.PropertySearchCriteriaInput r42, @org.jetbrains.annotations.NotNull final ah2.LodgingPropertySummaryConfigData r43, kotlin.jvm.functions.Function2<? super java.lang.String, ? super p556qy.PropertySummaryQuery.PropertyInfo, kotlin.Unit> r44, kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r45, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p686vz.RelevantContentQuery.Data>> r46, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<d00.ProductRatingSummaryQuery.Data>> r47, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<tt.ProductHighlightsQuery.Data>> r48, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p188dt.ProductHeadlineQuery.Data>> r49, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r50, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p449nk.ProductLocationQuery.Data>> r51, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r52, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0961q1.m2970s(n0.d3, md0.u40, ma.w0, java.lang.String, androidx.compose.ui.Modifier, md0.w23, ah2.r0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, n0.d3, n0.d3, n0.d3, n0.d3, n0.d3, n0.d3, n0.d3, n0.d3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m2971t(String str, PropertySummaryQuery.PropertyInfo propertyInfo) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(propertyInfo, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m2972u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final InterfaceC46510y0 m2973v(ProductIdentifierInput productIdentifierInput, ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new ProductLocationQuery(contextInput, productIdentifierInput);
    }

    /* renamed from: w */
    public static final Unit m2974w(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, String str, AbstractC46506w0 abstractC46506w02, Function2 function2, Function1 function1, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2969r(interfaceC53426d3, modifier, contextInput, abstractC46506w0, lodgingPropertySummaryConfigData, str, abstractC46506w02, function2, function1, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m2975x(String str, PropertySummaryQuery.PropertyInfo propertyInfo) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(propertyInfo, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m2976y(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m2977z(InterfaceC53426d3 interfaceC53426d3, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, String str, Modifier modifier, PropertySearchCriteriaInput propertySearchCriteriaInput, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, Function2 function2, Function1 function1, InterfaceC53426d3 interfaceC53426d32, InterfaceC53426d3 interfaceC53426d33, InterfaceC53426d3 interfaceC53426d34, InterfaceC53426d3 interfaceC53426d35, InterfaceC53426d3 interfaceC53426d36, InterfaceC53426d3 interfaceC53426d37, InterfaceC53426d3 interfaceC53426d38, InterfaceC53426d3 interfaceC53426d39, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m2970s(interfaceC53426d3, contextInput, abstractC46506w0, str, modifier, propertySearchCriteriaInput, lodgingPropertySummaryConfigData, function2, function1, interfaceC53426d32, interfaceC53426d33, interfaceC53426d34, interfaceC53426d35, interfaceC53426d36, interfaceC53426d37, interfaceC53426d38, interfaceC53426d39, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
