package ml2;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3747q;
import androidx.view.result.ActivityResult;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.PriceInsightsSearchContextInput;
import md0.cu2;
import nl2.AbstractC55411d;
import nl2.C55409b;
import nl2.EnumC55408a;
import nl2.EnumC55412e;
import nl2.ToggleRetryDialogOption;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import ol2.C57925l;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p163d.C21024h;
import p392kx.AndroidPriceInsightsTrackingViewQuery;
import p587rx.APICreatePriceInsightsTrackingAction;
import p587rx.APIPriceInsightsDialogFooter;
import p587rx.APIPriceInsightsExistingDialogButtonAction;
import p587rx.APIPriceInsightsTrackingToggle;
import p587rx.APIValidateTravelerLoggedInAction;
import p587rx.PriceInsightsDialog;
import p587rx.PriceInsightsUIPrimaryButton;
import rz2.C66903q;
import s72.C68042r;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vz2.AbstractC78634e;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightsTimeSeriesToggle.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ac\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aQ\u0010\"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010 \u001a\u00020\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\"\u0010#\u001aG\u0010)\u001a\u0004\u0018\u00010\u00192\u000e\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0$2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b)\u0010*\u001a)\u0010-\u001a\u0004\u0018\u00010\u00192\u0006\u0010,\u001a\u00020+2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010.¨\u00060²\u0006\u000e\u0010/\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/eu2;", "searchContext", "Lmd0/u40;", "contextInput", "Lol2/l;", "viewModel", "Lvz2/e;", "batching", "", "allowPartialSuccess", "shouldShow", "Lkotlin/Function0;", "", "signInLaunch", "onContentShown", "p", "(Lmd0/eu2;Lmd0/u40;Lol2/l;Lvz2/e;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lrx/sa;", "dialogContent", "onConfirmClicked", "onDismiss", "G", "(Lrx/sa;Lol2/l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lrx/r5$c;", "toggleOnAction", "Lnl2/e;", "dialogOption", "Ld/h;", "Landroid/content/Intent;", "Landroidx/activity/result/ActivityResult;", "launcher", "Landroid/content/Context;", "context", "onCloseDialog", "A", "(Lrx/r5$c;Lnl2/e;Lol2/l;Ld/h;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lnl2/d;", "", "action", "Ltz2/v;", "tracking", "J", "(Lnl2/d;Landroid/content/Context;Lol2/l;Ltz2/v;Lkotlin/jvm/functions/Function0;)Lnl2/e;", "Lrx/q;", "data", "K", "(Lrx/q;Landroid/content/Context;Lol2/l;)Lnl2/e;", "autoSubscribeInProgress", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml2.x */
/* loaded from: classes2.dex */
public final class C52570x {

    /* compiled from: PriceInsightsTimeSeriesToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsTimeSeriesToggleKt$PriceInsightsTimeSeriesToggle$1$1", m123675f = "PriceInsightsTimeSeriesToggle.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ml2.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210475d;

        /* renamed from: e */
        public final /* synthetic */ C57925l f210476e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC59117a f210477f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f210478g;

        /* renamed from: h */
        public final /* synthetic */ PriceInsightsSearchContextInput f210479h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f210480i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC74583o f210481j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC78634e f210482k;

        /* renamed from: l */
        public final /* synthetic */ boolean f210483l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C57925l c57925l, InterfaceC59117a interfaceC59117a, ContextInput contextInput, PriceInsightsSearchContextInput priceInsightsSearchContextInput, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, AbstractC78634e abstractC78634e, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f210476e = c57925l;
            this.f210477f = interfaceC59117a;
            this.f210478g = contextInput;
            this.f210479h = priceInsightsSearchContextInput;
            this.f210480i = interfaceC74590v;
            this.f210481j = abstractC74583o;
            this.f210482k = abstractC78634e;
            this.f210483l = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f210476e, this.f210477f, this.f210478g, this.f210479h, this.f210480i, this.f210481j, this.f210482k, this.f210483l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f210475d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f210476e.init(this.f210477f.mo184982c(), this.f210478g, this.f210479h, this.f210480i, this.f210481j);
            C57925l.getTrackingViewQueryResponse$default(this.f210476e, this.f210482k, this.f210483l, false, 4, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightsTimeSeriesToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsTimeSeriesToggleKt$PriceInsightsTimeSeriesToggle$2$4$1$1", m123675f = "PriceInsightsTimeSeriesToggle.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ml2.x$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210484d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f210485e;

        /* renamed from: f */
        public final /* synthetic */ APIPriceInsightsTrackingToggle f210486f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f210485e = interfaceC74590v;
            this.f210486f = aPIPriceInsightsTrackingToggle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f210485e, this.f210486f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f210484d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f210485e, C55409b.m172543J(this.f210486f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightsTimeSeriesToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ml2.x$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f210487a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f210488b;

        static {
            int[] iArr = new int[EnumC55408a.values().length];
            try {
                iArr[EnumC55408a.f219433d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC55408a.f219434e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC55408a.f219435f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f210487a = iArr;
            int[] iArr2 = new int[EnumC55412e.values().length];
            try {
                iArr2[EnumC55412e.f219445d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC55412e.f219446e.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f210488b = iArr2;
        }
    }

    /* renamed from: A */
    public static final void m165124A(@NotNull final APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnAction, @NotNull final EnumC55412e dialogOption, @NotNull final C57925l viewModel, @NotNull final C21024h<Intent, ActivityResult> launcher, @NotNull final Context context, @NotNull final Function0<Unit> onCloseDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(toggleOnAction, "toggleOnAction");
        Intrinsics.checkNotNullParameter(dialogOption, "dialogOption");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCloseDialog, "onCloseDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1921024315);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(toggleOnAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogOption) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(launcher) : interfaceC3048aMo12172C.mo12203Q(launcher) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseDialog) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1921024315, i15, -1, "com.eg.shareduicomponents.priceinsights.toggle.ShowDialog (PriceInsightsTimeSeriesToggle.kt:279)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction = toggleOnAction.getAPICreatePriceInsightsTrackingAction();
            if (aPICreatePriceInsightsTrackingAction != null) {
                int i16 = c.f210488b[dialogOption.ordinal()];
                if (i16 == 1) {
                    interfaceC3048aMo12172C.mo12271u(193499093);
                    APICreatePriceInsightsTrackingAction.ExistingTrackingDialog existingTrackingDialog = aPICreatePriceInsightsTrackingAction.getExistingTrackingDialog();
                    C68042r.m213549l(tracking, existingTrackingDialog != null ? C55409b.m172550b(existingTrackingDialog) : null);
                    APICreatePriceInsightsTrackingAction.ExistingTrackingDialog existingTrackingDialog2 = aPICreatePriceInsightsTrackingAction.getExistingTrackingDialog();
                    interfaceC3048aMo12172C.mo12271u(-1240676945);
                    int i17 = i15 & 458752;
                    boolean zMo12203Q = (i17 == 131072) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(viewModel);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ml2.v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C52570x.m165125B(onCloseDialog, tracking, viewModel, (APIPriceInsightsDialogFooter.Action) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1240666166);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | (i17 == 131072) | interfaceC3048aMo12172C.mo12203Q(viewModel);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: ml2.w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C52570x.m165126C(onCloseDialog, viewModel, tracking, (APIPriceInsightsDialogFooter.Action) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C52554h.m165120d(existingTrackingDialog2, function1, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (i16 != 2) {
                        interfaceC3048aMo12172C.mo12271u(-1240685448);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(194475128);
                    C68042r.m213549l(tracking, C55409b.m172551c(aPICreatePriceInsightsTrackingAction.getSystemNotificationPermissionsDisabledAction()));
                    APICreatePriceInsightsTrackingAction.SystemNotificationPermissionsDisabledAction systemNotificationPermissionsDisabledAction = aPICreatePriceInsightsTrackingAction.getSystemNotificationPermissionsDisabledAction();
                    interfaceC3048aMo12172C.mo12271u(-1240642881);
                    int i18 = i15 & 458752;
                    boolean zMo12203Q3 = ((i15 & 7168) == 2048 || ((i15 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(launcher))) | (i18 == 131072) | interfaceC3048aMo12172C.mo12203Q(context);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: ml2.j
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C52570x.m165127D(onCloseDialog, launcher, context);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function0 function0 = (Function0) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1240632790);
                    boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(viewModel) | (i18 == 131072);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: ml2.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C52570x.m165128E(onCloseDialog, viewModel);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C52572z.m165162b(systemNotificationPermissionsDisabledAction, function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52570x.m165129F(toggleOnAction, dialogOption, viewModel, launcher, context, onCloseDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m165125B(Function0 function0, InterfaceC74590v interfaceC74590v, C57925l c57925l, APIPriceInsightsDialogFooter.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function0.invoke();
        APIPriceInsightsExistingDialogButtonAction aPIPriceInsightsExistingDialogButtonAction = action.getAPIPriceInsightsExistingDialogButtonAction();
        if (aPIPriceInsightsExistingDialogButtonAction != null) {
            C68042r.m213549l(interfaceC74590v, C55409b.m172549a(aPIPriceInsightsExistingDialogButtonAction));
            c57925l.updateSubscription(aPIPriceInsightsExistingDialogButtonAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m165126C(Function0 function0, C57925l c57925l, InterfaceC74590v interfaceC74590v, APIPriceInsightsDialogFooter.Action action) {
        APIPriceInsightsExistingDialogButtonAction aPIPriceInsightsExistingDialogButtonAction;
        if (action != null && (aPIPriceInsightsExistingDialogButtonAction = action.getAPIPriceInsightsExistingDialogButtonAction()) != null) {
            C68042r.m213549l(interfaceC74590v, C55409b.m172549a(aPIPriceInsightsExistingDialogButtonAction));
        }
        function0.invoke();
        c57925l.enableToggleUI(true);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m165127D(Function0 function0, C21024h c21024h, Context context) {
        function0.invoke();
        c21024h.m77483a(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName()));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m165128E(Function0 function0, C57925l c57925l) {
        function0.invoke();
        c57925l.enableToggleUI(true);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m165129F(APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnAction, EnumC55412e enumC55412e, C57925l c57925l, C21024h c21024h, Context context, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m165124A(toggleOnAction, enumC55412e, c57925l, c21024h, context, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m165130G(@NotNull final PriceInsightsDialog dialogContent, @NotNull final C57925l viewModel, @NotNull final Function0<Unit> onConfirmClicked, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onConfirmClicked, "onConfirmClicked");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1034617290);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onConfirmClicked) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1034617290, i15, -1, "com.eg.shareduicomponents.priceinsights.toggle.ShowEmailOptOutDialog (PriceInsightsTimeSeriesToggle.kt:254)");
            }
            interfaceC3048aMo12172C.mo12271u(860116390);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(dialogContent) | interfaceC3048aMo12172C.mo12203Q(viewModel) | ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ml2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C52570x.m165131H(dialogContent, viewModel, onConfirmClicked, onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C52547d.m165103d(dialogContent, (Function0) objMo12199O, onDismiss, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52570x.m165132I(dialogContent, viewModel, onConfirmClicked, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m165131H(PriceInsightsDialog priceInsightsDialog, C57925l c57925l, Function0 function0, Function0 function02) {
        PriceInsightsUIPrimaryButton.Action actionM172540G = C55409b.m172540G(priceInsightsDialog);
        if (actionM172540G != null) {
            if (Intrinsics.m123810e(actionM172540G.get__typename(), cu2.INSTANCE.m148517a().getName())) {
                c57925l.deleteEmailSubscription(actionM172540G);
                function0.invoke();
            } else {
                function02.invoke();
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m165132I(PriceInsightsDialog priceInsightsDialog, C57925l c57925l, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m165130G(priceInsightsDialog, c57925l, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final EnumC55412e m165133J(AbstractC55411d<? extends Object> abstractC55411d, Context context, C57925l c57925l, InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
        int i14 = c.f210487a[abstractC55411d.getType().ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                return null;
            }
            Object objM172587b = abstractC55411d.m172587b();
            Intrinsics.m123813h(objM172587b, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.pricing.fragment.APIPriceInsightsTrackingToggle.ToggleOffAction");
            c57925l.deleteSubscription(((APIPriceInsightsTrackingToggle.ToggleOffAction) objM172587b).getAPIPriceInsightsToggleOffAction());
            return null;
        }
        Object objM172587b2 = abstractC55411d.m172587b();
        Intrinsics.m123813h(objM172587b2, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.pricing.fragment.APIPriceInsightsTrackingToggle.ToggleOnAction");
        APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnAction = (APIPriceInsightsTrackingToggle.ToggleOnAction) objM172587b2;
        APIValidateTravelerLoggedInAction aPIValidateTravelerLoggedInAction = toggleOnAction.getAPIValidateTravelerLoggedInAction();
        if (aPIValidateTravelerLoggedInAction != null) {
            C68042r.m213549l(interfaceC74590v, C55409b.m172555g(aPIValidateTravelerLoggedInAction));
            function0.invoke();
            return null;
        }
        APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction = toggleOnAction.getAPICreatePriceInsightsTrackingAction();
        if (aPICreatePriceInsightsTrackingAction != null) {
            return m165134K(aPICreatePriceInsightsTrackingAction, context, c57925l);
        }
        return null;
    }

    /* renamed from: K */
    public static final EnumC55412e m165134K(APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction, Context context, C57925l c57925l) {
        if (!C3747q.m16418c(context).m16421a()) {
            return EnumC55412e.f219446e;
        }
        if (aPICreatePriceInsightsTrackingAction.getExistingTrackingDialog() != null) {
            return EnumC55412e.f219445d;
        }
        c57925l.createSubscription(aPICreatePriceInsightsTrackingAction);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0113  */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m165150p(@org.jetbrains.annotations.NotNull final md0.PriceInsightsSearchContextInput r31, md0.ContextInput r32, ol2.C57925l r33, vz2.AbstractC78634e r34, boolean r35, final boolean r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml2.C52570x.m165150p(md0.eu2, md0.u40, ol2.l, vz2.e, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final boolean m165151q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m165152r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m165153s(APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle, InterfaceC53426d3 interfaceC53426d3, C57925l c57925l, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, Context context, Function0 function0, boolean z14) {
        AbstractC55411d toggleOffAction;
        if (z14) {
            APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnAction = aPIPriceInsightsTrackingToggle.getToggleOnAction();
            APIPriceInsightsTrackingToggle.CheckedAnalytics checkedAnalytics = aPIPriceInsightsTrackingToggle.getCheckedAnalytics();
            toggleOffAction = new AbstractC55411d.ToggleOnAction(toggleOnAction, checkedAnalytics != null ? C55409b.m172552d(checkedAnalytics) : null);
        } else {
            APIPriceInsightsTrackingToggle.ToggleOffAction toggleOffAction2 = aPIPriceInsightsTrackingToggle.getToggleOffAction();
            APIPriceInsightsTrackingToggle.UncheckedAnalytics uncheckedAnalytics = aPIPriceInsightsTrackingToggle.getUncheckedAnalytics();
            toggleOffAction = new AbstractC55411d.ToggleOffAction(toggleOffAction2, uncheckedAnalytics != null ? C55409b.m172553e(uncheckedAnalytics) : null);
        }
        if (((Boolean) interfaceC53426d3.getValue()).booleanValue()) {
            c57925l.resetExternalOptIn();
            C68042r.m213549l(interfaceC74590v, toggleOffAction.getAnalytics());
            interfaceC53449i1.setValue(m165133J(toggleOffAction, context, c57925l, interfaceC74590v, function0));
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m165154t(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m165155u(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m165156v(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m165157w(C57925l c57925l, ToggleRetryDialogOption toggleRetryDialogOption, AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, Context context, Function0 function0) {
        c57925l.onRetryDialogDismissed();
        int i14 = c.f210487a[toggleRetryDialogOption.getToggleActionType().ordinal()];
        if (i14 == 1) {
            APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnActionM172573y = C55409b.m172573y(priceInsightsTrackingView);
            if (toggleOnActionM172573y != null) {
                C68042r.m213549l(interfaceC74590v, C55409b.m172574z(toggleOnActionM172573y));
                interfaceC53449i1.setValue(m165133J(new AbstractC55411d.ToggleOnAction(toggleOnActionM172573y, null, 2, null), context, c57925l, interfaceC74590v, function0));
            }
        } else if (i14 == 2) {
            APIPriceInsightsTrackingToggle.ToggleOffAction toggleOffActionM172571w = C55409b.m172571w(priceInsightsTrackingView);
            if (toggleOffActionM172571w != null) {
                C68042r.m213549l(interfaceC74590v, C55409b.m172572x(toggleOffActionM172571w));
                interfaceC53449i1.setValue(m165133J(new AbstractC55411d.ToggleOffAction(toggleOffActionM172571w, null, 2, null), context, c57925l, interfaceC74590v, function0));
            }
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            PriceInsightsUIPrimaryButton.Action actionM172534A = C55409b.m172534A(priceInsightsTrackingView);
            if (actionM172534A != null) {
                c57925l.deleteEmailSubscription(actionM172534A);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m165158x(C57925l c57925l) {
        c57925l.onRetryDialogDismissed();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m165159y(AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, Context context, C57925l c57925l, Function0 function0, ActivityResult it) {
        APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnAction;
        Intrinsics.checkNotNullParameter(it, "it");
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggleM172542I = C55409b.m172542I(priceInsightsTrackingView);
        if (aPIPriceInsightsTrackingToggleM172542I != null && (toggleOnAction = aPIPriceInsightsTrackingToggleM172542I.getToggleOnAction()) != null) {
            AbstractC55411d.ToggleOnAction toggleOnAction2 = new AbstractC55411d.ToggleOnAction(toggleOnAction, null, 2, null);
            C68042r.m213549l(interfaceC74590v, C55409b.m172574z(toggleOnAction));
            interfaceC53449i1.setValue(m165133J(toggleOnAction2, context, c57925l, interfaceC74590v, function0));
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m165160z(PriceInsightsSearchContextInput priceInsightsSearchContextInput, ContextInput contextInput, C57925l c57925l, AbstractC78634e abstractC78634e, boolean z14, boolean z15, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165150p(priceInsightsSearchContextInput, contextInput, c57925l, abstractC78634e, z14, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
