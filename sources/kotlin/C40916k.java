package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bh.LegalDisclaimerMessageQuery;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import du3.C23268a;
import ge.EgdsInlineLink;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import jm1.C37256n;
import jm1.C37276t1;
import jm1.EnumC37216d;
import jn1.C37328a;
import ke.UiLinkAction;
import kotlin.C40916k;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.xx1;
import mn1.EnumC52636a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p180dh.LegalDialogLink;
import p180dh.LegalSection;
import p180dh.Section;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: Disclaimer.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a]\u0010\u000e\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001am\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001ag\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u001f0\u001c2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u0002¢\u0006\u0004\b \u0010!¨\u0006$²\u0006\u0010\u0010\"\u001a\u0004\u0018\u00010\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020#8\n@\nX\u008a\u008e\u0002²\u0006\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lbh/a$b;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Lma/w0;", "", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "messageId", "Liz2/c;", "refreshDataAction", "", "i", "(Luz2/d;Landroidx/compose/ui/Modifier;Lma/w0;Lmd0/xx1;Lma/w0;Liz2/c;Landroidx/compose/runtime/a;II)V", "data", "Lkotlin/Function1;", "trackLinkClick", "showWebView", "Lkotlin/Function0;", "showRnRDialog", "onModuleRefreshSignalReceived", "x", "(Landroidx/compose/ui/Modifier;Lbh/a$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Ldh/x$a;", "legalElements", "Lkotlin/Pair;", "", "Ltc3/a;", "Ljava/util/StringJoiner;", "H", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lkotlin/Pair;", "webViewUrl", "", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kn1.k */
/* loaded from: classes18.dex */
public final class C40916k {

    /* compiled from: Disclaimer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kn1.k$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC46506w0<String> f159314d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<String> f159315e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f159316f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f159317g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC46506w0<String> abstractC46506w0, AbstractC46506w0<String> abstractC46506w02, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            super(1, Intrinsics.Kotlin.class, "trackLinkClick", "Disclaimer$trackLinkClick(Lcom/apollographql/apollo/api/Optional;Lcom/apollographql/apollo/api/Optional;Lcom/bex/graphqlmodels/type/LineOfBusinessDomain;Lcom/eg/shareduicore/providers/Tracking;Ljava/lang/String;)V", 0);
            this.f159314d = abstractC46506w0;
            this.f159315e = abstractC46506w02;
            this.f159316f = xx1Var;
            this.f159317g = interfaceC74590v;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C40916k.m122697w(this.f159314d, this.f159315e, this.f159316f, this.f159317g, p04);
        }
    }

    /* compiled from: Disclaimer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kn1.k$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f159318d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "Disclaimer$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f159318d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C40916k.m122696v(this.f159318d, p04);
        }
    }

    /* compiled from: Disclaimer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kn1.k$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f159319d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "openRnRDialog", "Disclaimer$openRnRDialog(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f159319d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C40916k.m122695u(this.f159319d);
        }
    }

    /* compiled from: Disclaimer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kn1.k$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f159320d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "Disclaimer$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f159320d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C40916k.m122685k(this.f159320d);
        }
    }

    /* compiled from: Disclaimer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kn1.k$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f159321d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "Disclaimer$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f159321d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C40916k.m122696v(this.f159321d, p04);
        }
    }

    /* compiled from: Disclaimer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kn1.k$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f159322d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeRnRDialog", "Disclaimer$closeRnRDialog(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f159322d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C40916k.m122684j(this.f159322d);
        }
    }

    /* compiled from: Disclaimer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.DisclaimerKt$DisclaimerMessage$1$1", m123675f = "Disclaimer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kn1.k$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f159323d;

        /* renamed from: e */
        public /* synthetic */ Object f159324e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f159325f;

        /* renamed from: g */
        public final /* synthetic */ String f159326g;

        /* renamed from: h */
        public final /* synthetic */ LegalDisclaimerMessageQuery.Data f159327h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f159328i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<List<LegalSection.Element>> f159329j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC77835d interfaceC77835d, String str, LegalDisclaimerMessageQuery.Data data, Function0<Unit> function0, InterfaceC53449i1<List<LegalSection.Element>> interfaceC53449i1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f159325f = interfaceC77835d;
            this.f159326g = str;
            this.f159327h = data;
            this.f159328i = function0;
            this.f159329j = interfaceC53449i1;
        }

        /* renamed from: n */
        public static final Unit m122702n(String str, LegalDisclaimerMessageQuery.Data data, Function0 function0, InterfaceC53449i1 interfaceC53449i1, C37276t1 c37276t1) {
            LegalDisclaimerMessageQuery.DisclaimerMessage disclaimerMessage;
            Section section;
            LegalSection legalSection;
            LegalDisclaimerMessageQuery.DisclaimerMessagesWithInsurance disclaimerMessagesWithInsurance;
            Section section2;
            LegalSection legalSection2;
            List<LegalSection.Element> listM64037a = null;
            if (c37276t1.getPayload().getSignal() == EnumC37216d.f143023i && Intrinsics.m123810e(str, EnumC52636a.f210680e.getMessageId())) {
                List<LegalDisclaimerMessageQuery.DisclaimerMessagesWithInsurance> listM28388b = data.getLegal().m28388b();
                if (listM28388b != null && (disclaimerMessagesWithInsurance = (LegalDisclaimerMessageQuery.DisclaimerMessagesWithInsurance) CollectionsKt.firstOrNull(listM28388b)) != null && (section2 = disclaimerMessagesWithInsurance.getSection()) != null && (legalSection2 = section2.getLegalSection()) != null) {
                    listM64037a = legalSection2.m64037a();
                }
                C40916k.m122700z(interfaceC53449i1, listM64037a);
            } else if (c37276t1.getPayload().getSignal() == EnumC37216d.f143025k && Intrinsics.m123810e(str, EnumC52636a.f210680e.getMessageId())) {
                List<LegalDisclaimerMessageQuery.DisclaimerMessage> listM28387a = data.getLegal().m28387a();
                if (listM28387a != null && (disclaimerMessage = (LegalDisclaimerMessageQuery.DisclaimerMessage) CollectionsKt.firstOrNull(listM28387a)) != null && (section = disclaimerMessage.getSection()) != null && (legalSection = section.getLegalSection()) != null) {
                    listM64037a = legalSection.m64037a();
                }
                C40916k.m122700z(interfaceC53449i1, listM64037a);
            } else if (c37276t1.getPayload().getSignal() == EnumC37216d.f143024j) {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f159325f, this.f159326g, this.f159327h, this.f159328i, this.f159329j, continuation);
            gVar.f159324e = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f159323d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f159324e;
            InterfaceC77835d interfaceC77835d = this.f159325f;
            final String str = this.f159326g;
            final LegalDisclaimerMessageQuery.Data data = this.f159327h;
            final Function0<Unit> function0 = this.f159328i;
            final InterfaceC53449i1<List<LegalSection.Element>> interfaceC53449i1 = this.f159329j;
            Function1 function1 = new Function1() { // from class: kn1.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C40916k.g.m122702n(str, data, function0, interfaceC53449i1, (C37276t1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m122665A(Modifier modifier, LegalDisclaimerMessageQuery.Data data, Function1 function1, Function1 function12, Function0 function0, String str, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122698x(modifier, data, function1, function12, function0, str, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Pair<List<EGDSInlineLinkModel>, StringJoiner> m122672H(List<LegalSection.Element> list, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, final Function0<Unit> function0) {
        StringJoiner stringJoiner = new StringJoiner(" ");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (LegalSection.Element element : list) {
                if (element.getLegalElement().getEgdsPlainText() != null) {
                    stringJoiner.add(element.getLegalElement().getEgdsPlainText().getText());
                } else if (element.getLegalElement().getEgdsInlineLink() != null) {
                    EgdsInlineLink egdsInlineLink = element.getLegalElement().getEgdsInlineLink();
                    String text = egdsInlineLink.getText();
                    final UiLinkAction uiLinkAction = egdsInlineLink.getLinkAction().getUiLinkAction();
                    final String value = uiLinkAction.getResource().getUri().getValue();
                    stringJoiner.add("%@");
                    arrayList.add(new EGDSInlineLinkModel(text, new Function0() { // from class: kn1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40916k.m122673I(function1, uiLinkAction, function12, value);
                        }
                    }));
                } else if (element.getLegalElement().getLegalDialogLink() != null) {
                    LegalDialogLink legalDialogLink = element.getLegalElement().getLegalDialogLink();
                    String text2 = legalDialogLink.getText();
                    final UiLinkAction.Analytics analytics = legalDialogLink.getAction().getUiLinkAction().getAnalytics();
                    stringJoiner.add("%@");
                    arrayList.add(new EGDSInlineLinkModel(text2, new Function0() { // from class: kn1.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40916k.m122674J(function1, analytics, function0);
                        }
                    }));
                }
            }
        }
        return new Pair<>(arrayList, stringJoiner);
    }

    /* renamed from: I */
    public static final Unit m122673I(Function1 function1, UiLinkAction uiLinkAction, Function1 function12, String str) {
        function1.invoke(uiLinkAction.getAnalytics().getClientSideAnalytics().getLinkName());
        function12.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m122674J(Function1 function1, UiLinkAction.Analytics analytics, Function0 function0) {
        function1.invoke(analytics.getClientSideAnalytics().getLinkName());
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122683i(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<bh.LegalDisclaimerMessageQuery.Data> r37, androidx.compose.p019ui.Modifier r38, ma.AbstractC46506w0<java.lang.String> r39, @org.jetbrains.annotations.NotNull final md0.xx1 r40, ma.AbstractC46506w0<java.lang.String> r41, iz2.InterfaceC35841c r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C40916k.m122683i(uz2.d, androidx.compose.ui.Modifier, ma.w0, md0.xx1, ma.w0, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final void m122684j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        m122693s(interfaceC53449i1, false);
    }

    /* renamed from: k */
    public static final void m122685k(InterfaceC53449i1<String> interfaceC53449i1) {
        m122690p(interfaceC53449i1, null);
    }

    /* renamed from: l */
    public static final String m122686l(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final Unit m122687m(xx1 xx1Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, InterfaceC74590v interfaceC74590v, AbstractC76863d.Error errorResponse) {
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C37328a.f143360a.m111568c((String) abstractC46506w0.m146515a(), (String) abstractC46506w02.m146515a(), errorResponse.m240754c(), xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m122688n(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m122689o(xx1 xx1Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        InterfaceC74590v.a.m234671e(interfaceC74590v, C37328a.f143360a.m111569d((String) abstractC46506w0.m146515a(), (String) abstractC46506w02.m146515a(), xx1Var), xx1Var.name(), null, 4, null);
        C37256n c37256n = C37256n.f143137a;
        String str = (String) abstractC46506w0.m146515a();
        String str2 = str == null ? "" : str;
        String str3 = (String) abstractC46506w02.m146515a();
        c37256n.m111428d(interfaceC74589u, new ModulePresentedEvent(ProductDetailsComponentIdKt.LEGAL_DISCLAIMER_TEMPLATE_ID, str2, null, str3 == null ? "" : str3, null, xx1Var, 20, null));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m122690p(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: q */
    public static final Unit m122691q(AbstractC76863d abstractC76863d, Modifier modifier, AbstractC46506w0 abstractC46506w0, xx1 xx1Var, AbstractC46506w0 abstractC46506w02, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122683i(abstractC76863d, modifier, abstractC46506w0, xx1Var, abstractC46506w02, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final boolean m122692r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m122693s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final Unit m122694t(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m122695u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        m122693s(interfaceC53449i1, true);
    }

    /* renamed from: v */
    public static final void m122696v(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m122690p(interfaceC53449i1, str);
    }

    /* renamed from: w */
    public static final void m122697w(AbstractC46506w0<String> abstractC46506w0, AbstractC46506w0<String> abstractC46506w02, xx1 xx1Var, InterfaceC74590v interfaceC74590v, String str) {
        InterfaceC74590v.a.m234671e(interfaceC74590v, C37328a.f143360a.m111570e(abstractC46506w0.m146515a(), abstractC46506w02.m146515a(), str, xx1Var), xx1Var.name(), null, 4, null);
    }

    /* renamed from: x */
    public static final void m122698x(final Modifier modifier, final LegalDisclaimerMessageQuery.Data data, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, final Function0<Unit> function0, final String str, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function03;
        Object gVar;
        InterfaceC53449i1 interfaceC53449i1;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        LegalDisclaimerMessageQuery.DisclaimerMessage disclaimerMessage;
        Section section;
        LegalSection legalSection;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-512189315);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            function03 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function03 = function02;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-512189315, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.DisclaimerMessage (Disclaimer.kt:199)");
            }
            interfaceC3048aMo12172C.mo12271u(1108494914);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                List<LegalDisclaimerMessageQuery.DisclaimerMessage> listM28387a = data.getLegal().m28387a();
                objMo12199O = C53513x2.m167685f((listM28387a == null || (disclaimerMessage = (LegalDisclaimerMessageQuery.DisclaimerMessage) CollectionsKt.firstOrNull(listM28387a)) == null || (section = disclaimerMessage.getSection()) == null || (legalSection = section.getLegalSection()) == null) ? null : legalSection.m64037a(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1108503354);
            int i17 = i15 & 458752;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | (i17 == 131072) | interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 3670016) == 1048576);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Function0<Unit> function04 = function03;
                interfaceC53449i1 = interfaceC53449i12;
                i16 = i17;
                gVar = new g(interfaceC77835d, str, data, function04, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(gVar);
            } else {
                interfaceC53449i1 = interfaceC53449i12;
                gVar = objMo12199O2;
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) gVar, interfaceC3048aMo12172C, 6);
            List<LegalSection.Element> listM122699y = m122699y(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(1108541091);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM122699y);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = m122672H(m122699y(interfaceC53449i1), function1, function12, function0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Pair pair = (Pair) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            List list = (List) pair.m122967a();
            StringJoiner stringJoiner = (StringJoiner) pair.m122968b();
            interfaceC3048aMo12172C.mo12271u(1108545639);
            boolean z14 = i16 == 131072;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = Intrinsics.m123810e(str, EnumC52636a.f210680e.getMessageId()) ? EnumC72105i.f289076g : EnumC72105i.f289075f;
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            EnumC72105i enumC72105i = (EnumC72105i) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "LegalDisclaimer");
            String string = stringJoiner.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18409b0.m45711a(new AbstractC72106j.a(new EGDSInlineLinks(string, "%@", list), 0, enumC72105i, false, (CharSequence) null, 26, (DefaultConstructorMarker) null), modifierM15206a, null, false, interfaceC3048a2, AbstractC72106j.a.f289092m, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40916k.m122665A(modifier, data, function1, function12, function0, str, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final List<LegalSection.Element> m122699y(InterfaceC53449i1<List<LegalSection.Element>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: z */
    public static final void m122700z(InterfaceC53449i1<List<LegalSection.Element>> interfaceC53449i1, List<LegalSection.Element> list) {
        interfaceC53449i1.setValue(list);
    }
}
