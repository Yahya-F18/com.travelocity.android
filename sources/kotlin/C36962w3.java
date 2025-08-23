package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18448p;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import kotlin.C20475j;
import kotlin.C36962w3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C77911e;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p317ic.CreateAffiliateCustomLinkMutation;
import p378kc.AffiliatesCancelAction;
import p378kc.AffiliatesCheckbox;
import p378kc.AffiliatesCopyLinkAction;
import p378kc.AffiliatesCreateCustomLinkFailureResponse;
import p378kc.AffiliatesCreateCustomLinkSuccessResponse;
import p378kc.AffiliatesCreateCustomLinkWithDatesAction;
import p378kc.AffiliatesCreateCustomLinkWithoutDatesAction;
import p378kc.AffiliatesCreateTagForm;
import p378kc.AffiliatesCustomLinkForm;
import p378kc.AffiliatesFieldError;
import p378kc.AffiliatesShowVanityLinkFormAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesSwitch;
import p378kc.AffiliatesText;
import p378kc.AffiliatesVanityLinkSaveAction;
import p378kc.LinkSheetFailureContentFragment;
import p689w1.C78665b;
import p689w1.EnumC78664a;
import qr1.C62963h;
import rz2.C66903q;
import sk1.LodgingLinkSheetSuccessModel;
import sk1.VanityLinkMutationCurrentStateModel;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateVanityLinkComponents.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001ae\u0010\u0015\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a9\u0010\u001d\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a;\u0010\u001f\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b#\u0010$\u001a+\u0010)\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0\u0013H\u0001¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Ljj1/b4;", "viewModel", "Ln0/i1;", "", "pageLoadingState", "Lsk1/d;", "vanityLinkMutationCurrentState", "spinnerState", "", "s", "(Ljj1/b4;Ln0/i1;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lsk1/c;", "data", "switchState", "x", "(Lsk1/c;Ln0/i1;Ljj1/b4;Landroidx/compose/runtime/a;I)V", "Lcq1/j;", "bottomSheetDialogHelper", "isCopied", "Lkotlin/Function1;", "onUpdateSpinnerState", "o", "(Ln0/i1;Ln0/i1;Lsk1/c;Ljj1/b4;Lcq1/j;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Luz2/d$c;", "Lic/m$c;", "mutationResult", "loadState", "Ltz2/v;", "tracking", "A", "(Luz2/d$c;Lkotlin/jvm/functions/Function1;Ltz2/v;)Lsk1/d;", "k", "(Ln0/i1;Lsk1/d;Lsk1/c;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lkc/tz;", "linkSheetFailureContentFragment", "m", "(Lkc/tz;Landroidx/compose/runtime/a;I)V", "Lkc/v3;", "checkbox", "Lw1/a;", "onCheckChanged", "u", "(Lkc/v3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.w3 */
/* loaded from: classes18.dex */
public final class C36962w3 {

    /* compiled from: AffiliateVanityLinkComponents.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliateVanityLinkComponentsKt$HandleLodgingFailureResponse$1$1", m123675f = "AffiliateVanityLinkComponents.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jj1.w3$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141879d;

        /* renamed from: e */
        public final /* synthetic */ LinkSheetFailureContentFragment f141880e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f141881f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LinkSheetFailureContentFragment linkSheetFailureContentFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f141880e = linkSheetFailureContentFragment;
            this.f141881f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f141880e, this.f141881f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141879d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<LinkSheetFailureContentFragment.ImpressionAnalytic> listM119488c = this.f141880e.m119488c();
            InterfaceC74590v interfaceC74590v = this.f141881f;
            Iterator<T> it = listM119488c.iterator();
            while (it.hasNext()) {
                C75879b.m237823l2(interfaceC74590v, ((LinkSheetFailureContentFragment.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Create Link Panel");
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliateVanityLinkComponents.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliateVanityLinkComponentsKt$HandleVanityMutationResult$1$1", m123675f = "AffiliateVanityLinkComponents.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: jj1.w3$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141882d;

        /* renamed from: e */
        public final /* synthetic */ C36723b4 f141883e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f141884f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<VanityLinkMutationCurrentStateModel> f141885g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f141886h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f141887i;

        /* compiled from: AffiliateVanityLinkComponents.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jj1.w3$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C36723b4 f141888d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f141889e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<VanityLinkMutationCurrentStateModel> f141890f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74590v f141891g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f141892h;

            public a(C36723b4 c36723b4, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<VanityLinkMutationCurrentStateModel> interfaceC53449i12, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i13) {
                this.f141888d = c36723b4;
                this.f141889e = interfaceC53449i1;
                this.f141890f = interfaceC53449i12;
                this.f141891g = interfaceC74590v;
                this.f141892h = interfaceC53449i13;
            }

            /* renamed from: c */
            public static final Unit m110447c(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
                interfaceC53449i1.setValue(Boolean.valueOf(z14));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<CreateAffiliateCustomLinkMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f141888d.m109797o4(false);
                    this.f141889e.setValue(Boxing.m123669a(false));
                    InterfaceC53449i1<VanityLinkMutationCurrentStateModel> interfaceC53449i1 = this.f141890f;
                    final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f141892h;
                    interfaceC53449i1.setValue(C36962w3.m110419A((AbstractC76863d.Success) abstractC76863d, new Function1() { // from class: jj1.x3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36962w3.b.a.m110447c(interfaceC53449i12, ((Boolean) obj).booleanValue());
                        }
                    }, this.f141891g));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C36723b4 c36723b4, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<VanityLinkMutationCurrentStateModel> interfaceC53449i12, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i13, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f141883e = c36723b4;
            this.f141884f = interfaceC53449i1;
            this.f141885g = interfaceC53449i12;
            this.f141886h = interfaceC74590v;
            this.f141887i = interfaceC53449i13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f141883e, this.f141884f, this.f141885g, this.f141886h, this.f141887i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f141882d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC76863d<CreateAffiliateCustomLinkMutation.Data>> interfaceC5625s0M109751A3 = this.f141883e.m109751A3();
                a aVar = new a(this.f141883e, this.f141884f, this.f141885g, this.f141886h, this.f141887i);
                this.f141882d = 1;
                if (interfaceC5625s0M109751A3.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: A */
    public static final VanityLinkMutationCurrentStateModel m110419A(@NotNull AbstractC76863d.Success<CreateAffiliateCustomLinkMutation.Data> mutationResult, @NotNull Function1<? super Boolean, Unit> loadState, @NotNull InterfaceC74590v tracking) {
        List<AffiliatesCreateCustomLinkFailureResponse.FieldError> listM118442a;
        AffiliatesCreateCustomLinkFailureResponse.FieldError fieldError;
        AffiliatesFieldError affiliatesFieldError;
        AffiliatesFieldError.ErrorMessage errorMessage;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        List<AffiliatesCreateCustomLinkFailureResponse.ImpressionAnalytic> listM118443b;
        Intrinsics.checkNotNullParameter(mutationResult, "mutationResult");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        CreateAffiliateCustomLinkMutation.Data dataMo240752a = mutationResult.mo240752a();
        if (dataMo240752a.getCreateAffiliateCustomLink().getAffiliatesCreateCustomLinkSuccessResponse() != null) {
            Iterator<T> it = dataMo240752a.getCreateAffiliateCustomLink().getAffiliatesCreateCustomLinkSuccessResponse().m119110b().iterator();
            while (it.hasNext()) {
                C75879b.m237856u1(tracking, ((AffiliatesCreateCustomLinkSuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Create Link Panel");
            }
            loadState.invoke(Boolean.TRUE);
            return new VanityLinkMutationCurrentStateModel("", dataMo240752a.getCreateAffiliateCustomLink().getAffiliatesCreateCustomLinkSuccessResponse(), null, 4, null);
        }
        AffiliatesCreateCustomLinkFailureResponse affiliatesCreateCustomLinkFailureResponse = dataMo240752a.getCreateAffiliateCustomLink().getAffiliatesCreateCustomLinkFailureResponse();
        if (affiliatesCreateCustomLinkFailureResponse != null && (listM118443b = affiliatesCreateCustomLinkFailureResponse.m118443b()) != null) {
            Iterator<T> it4 = listM118443b.iterator();
            while (it4.hasNext()) {
                C75879b.m237850s1(tracking, ((AffiliatesCreateCustomLinkFailureResponse.ImpressionAnalytic) it4.next()).getAffiliatesImpressionAnalyticEvent(), "Create Link Panel");
            }
        }
        loadState.invoke(Boolean.FALSE);
        AffiliatesCreateCustomLinkFailureResponse affiliatesCreateCustomLinkFailureResponse2 = dataMo240752a.getCreateAffiliateCustomLink().getAffiliatesCreateCustomLinkFailureResponse();
        String text = (affiliatesCreateCustomLinkFailureResponse2 == null || (listM118442a = affiliatesCreateCustomLinkFailureResponse2.m118442a()) == null || (fieldError = listM118442a.get(0)) == null || (affiliatesFieldError = fieldError.getAffiliatesFieldError()) == null || (errorMessage = affiliatesFieldError.getErrorMessage()) == null || (affiliatesSpannableText = errorMessage.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = listM119443b.get(0)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
        if (text == null) {
            text = "";
        }
        return new VanityLinkMutationCurrentStateModel(text, null, null, 4, null);
    }

    /* renamed from: k */
    public static final void m110430k(@NotNull final InterfaceC53449i1<Boolean> loadState, @NotNull final VanityLinkMutationCurrentStateModel vanityLinkMutationCurrentState, @NotNull final LodgingLinkSheetSuccessModel data, @NotNull final InterfaceC53449i1<Boolean> isCopied, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        Intrinsics.checkNotNullParameter(vanityLinkMutationCurrentState, "vanityLinkMutationCurrentState");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(isCopied, "isCopied");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1523024662);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(loadState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(vanityLinkMutationCurrentState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(isCopied) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1523024662, i15, -1, "com.eg.shareduicomponents.affiliate.HandleLoadState (AffiliateVanityLinkComponents.kt:220)");
            }
            if (loadState.getValue().booleanValue() && vanityLinkMutationCurrentState.getCustomLinkData() == null) {
                interfaceC3048aMo12172C.mo12271u(-1042076829);
                AffiliatesCopyLinkAction onloadAction = data.getOnloadAction();
                if (onloadAction != null) {
                    isCopied.setValue(Boolean.TRUE);
                    C36741ca.m110029M(onloadAction, loadState, interfaceC3048aMo12172C, (i15 << 3) & 112);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (!loadState.getValue().booleanValue() || vanityLinkMutationCurrentState.getCustomLinkData() == null) {
                interfaceC3048aMo12172C.mo12271u(2055944896);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1042066875);
                AffiliatesCopyLinkAction affiliatesCopyLinkAction = vanityLinkMutationCurrentState.getCustomLinkData().getOnloadAction().getAffiliatesCopyLinkAction();
                if (affiliatesCopyLinkAction != null) {
                    isCopied.setValue(Boolean.TRUE);
                    C36741ca.m110029M(affiliatesCopyLinkAction, loadState, interfaceC3048aMo12172C, (i15 << 3) & 112);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.q3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36962w3.m110431l(loadState, vanityLinkMutationCurrentState, data, isCopied, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m110431l(InterfaceC53449i1 interfaceC53449i1, VanityLinkMutationCurrentStateModel vanityLinkMutationCurrentStateModel, LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110430k(interfaceC53449i1, vanityLinkMutationCurrentStateModel, lodgingLinkSheetSuccessModel, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m110432m(@NotNull final LinkSheetFailureContentFragment linkSheetFailureContentFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Intrinsics.checkNotNullParameter(linkSheetFailureContentFragment, "linkSheetFailureContentFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2024329190);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(linkSheetFailureContentFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2024329190, i15, -1, "com.eg.shareduicomponents.affiliate.HandleLodgingFailureResponse (AffiliateVanityLinkComponents.kt:240)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            UiBanner uiBanner = linkSheetFailureContentFragment.getBanner().getUiBanner();
            UiBanner.Icon icon2 = uiBanner.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            String heading = uiBanner.getHeading();
            String message = uiBanner.getMessage();
            interfaceC3048aMo12172C.mo12271u(-498015695);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            C77911e.m244901e(heading, message, numM195972m, interfaceC3048aMo12172C, 0, 0);
            List<LinkSheetFailureContentFragment.ImpressionAnalytic> listM119488c = linkSheetFailureContentFragment.m119488c();
            interfaceC3048aMo12172C.mo12271u(-498011850);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(linkSheetFailureContentFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(linkSheetFailureContentFragment, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(listM119488c, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.m3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36962w3.m110433n(linkSheetFailureContentFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m110433n(LinkSheetFailureContentFragment linkSheetFailureContentFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110432m(linkSheetFailureContentFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m110434o(@NotNull final InterfaceC53449i1<Boolean> switchState, @NotNull final InterfaceC53449i1<VanityLinkMutationCurrentStateModel> vanityLinkMutationCurrentState, @NotNull final LodgingLinkSheetSuccessModel data, @NotNull final C36723b4 viewModel, @NotNull final C20475j bottomSheetDialogHelper, @NotNull final InterfaceC53449i1<Boolean> isCopied, @NotNull final Function1<? super Boolean, Unit> onUpdateSpinnerState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final AffiliatesCustomLinkForm customLinkForm;
        AffiliatesSwitch.OnAction onAction;
        AffiliatesSwitch.OnAction onAction2;
        Intrinsics.checkNotNullParameter(switchState, "switchState");
        Intrinsics.checkNotNullParameter(vanityLinkMutationCurrentState, "vanityLinkMutationCurrentState");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(isCopied, "isCopied");
        Intrinsics.checkNotNullParameter(onUpdateSpinnerState, "onUpdateSpinnerState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1481168936);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(switchState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(vanityLinkMutationCurrentState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(isCopied) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUpdateSpinnerState) ? 1048576 : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1481168936, i15, -1, "com.eg.shareduicomponents.affiliate.HandleSwitchState (AffiliateVanityLinkComponents.kt:109)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (!switchState.getValue().booleanValue()) {
                vanityLinkMutationCurrentState.setValue(new VanityLinkMutationCurrentStateModel("", null, null, 4, null));
            }
            if (switchState.getValue().booleanValue() && vanityLinkMutationCurrentState.getValue().getCustomLinkData() == null) {
                interfaceC3048aMo12172C.mo12271u(-2072581812);
                AffiliatesSwitch affiliatesSwitch = data.getSwitch();
                AffiliatesShowVanityLinkFormAction affiliatesShowVanityLinkFormAction = null;
                if (((affiliatesSwitch == null || (onAction2 = affiliatesSwitch.getOnAction()) == null) ? null : onAction2.getAffiliatesShowCreateTagFormAction()) == null) {
                    AffiliatesSwitch affiliatesSwitch2 = data.getSwitch();
                    if (affiliatesSwitch2 != null && (onAction = affiliatesSwitch2.getOnAction()) != null) {
                        affiliatesShowVanityLinkFormAction = onAction.getAffiliatesShowVanityLinkFormAction();
                    }
                    if (affiliatesShowVanityLinkFormAction != null && (customLinkForm = data.getCustomLinkForm()) != null) {
                        interfaceC3048aMo12172C.mo12271u(178985708);
                        boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(customLinkForm) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: jj1.n3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C36962w3.m110435p(switchState, customLinkForm, interfaceC74590vM234673a);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        Function0 function0 = (Function0) objMo12199O;
                        interfaceC3048aMo12172C.mo12262r();
                        String errorMessage = vanityLinkMutationCurrentState.getValue().getErrorMessage();
                        interfaceC3048aMo12172C.mo12271u(179007604);
                        boolean zMo12203Q2 = ((3670016 & i15) == 1048576) | interfaceC3048aMo12172C.mo12203Q(customLinkForm) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: jj1.o3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C36962w3.m110436q(onUpdateSpinnerState, customLinkForm, interfaceC74590vM234673a);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                        C36741ca.m110033Q(customLinkForm, function0, errorMessage, viewModel, (Function0) objMo12199O2, interfaceC3048a2, i15 & 7168);
                    }
                    interfaceC3048a2.mo12262r();
                } else if (viewModel.getCreateLinkQueryParametersModel().getClientContext() != null && viewModel.getCreateLinkQueryParametersModel().getRequest() != null && viewModel.getCreateLinkQueryParametersModel().getContext() != null) {
                    AffiliatesCreateTagForm createTagForm = data.getCreateTagForm();
                    AffiliatesClientContextInput clientContext = viewModel.getCreateLinkQueryParametersModel().getClientContext();
                    Intrinsics.m123812g(clientContext);
                    AffiliatesCreateLinkRequestInput request = viewModel.getCreateLinkQueryParametersModel().getRequest();
                    Intrinsics.m123812g(request);
                    ContextInput context = viewModel.getCreateLinkQueryParametersModel().getContext();
                    Intrinsics.m123812g(context);
                    C36841l3.m110327a(bottomSheetDialogHelper, createTagForm, clientContext, viewModel, request, context);
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(-2070353718);
                C36800h9.m110270v(data, vanityLinkMutationCurrentState.getValue().getCustomLinkData(), switchState, viewModel, isCopied, interfaceC3048a2, ((i15 >> 3) & 57344) | ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i15 & 7168));
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.p3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36962w3.m110437r(switchState, vanityLinkMutationCurrentState, data, viewModel, bottomSheetDialogHelper, isCopied, onUpdateSpinnerState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m110435p(InterfaceC53449i1 interfaceC53449i1, AffiliatesCustomLinkForm affiliatesCustomLinkForm, InterfaceC74590v interfaceC74590v) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        AffiliatesCancelAction affiliatesCancelAction = affiliatesCustomLinkForm.getCancelButton().getAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesCancelAction();
        if (affiliatesCancelAction != null) {
            C75879b.m237842q1(interfaceC74590v, affiliatesCancelAction, "Create Link Panel");
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m110436q(Function1 function1, AffiliatesCustomLinkForm affiliatesCustomLinkForm, InterfaceC74590v interfaceC74590v) {
        function1.invoke(Boolean.TRUE);
        AffiliatesVanityLinkSaveAction affiliatesVanityLinkSaveAction = affiliatesCustomLinkForm.getSaveButton().getAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesVanityLinkSaveAction();
        if (affiliatesVanityLinkSaveAction != null) {
            C75879b.m237853t1(interfaceC74590v, affiliatesVanityLinkSaveAction, "Create Link Panel");
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m110437r(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, C36723b4 c36723b4, C20475j c20475j, InterfaceC53449i1 interfaceC53449i13, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110434o(interfaceC53449i1, interfaceC53449i12, lodgingLinkSheetSuccessModel, c36723b4, c20475j, interfaceC53449i13, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m110438s(@NotNull final C36723b4 viewModel, @NotNull final InterfaceC53449i1<Boolean> pageLoadingState, @NotNull final InterfaceC53449i1<VanityLinkMutationCurrentStateModel> vanityLinkMutationCurrentState, @NotNull final InterfaceC53449i1<Boolean> spinnerState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(pageLoadingState, "pageLoadingState");
        Intrinsics.checkNotNullParameter(vanityLinkMutationCurrentState, "vanityLinkMutationCurrentState");
        Intrinsics.checkNotNullParameter(spinnerState, "spinnerState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1217821732);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pageLoadingState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(vanityLinkMutationCurrentState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(spinnerState) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1217821732, i15, -1, "com.eg.shareduicomponents.affiliate.HandleVanityMutationResult (AffiliateVanityLinkComponents.kt:39)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-497672494);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | ((i15 & 7168) == 2048) | ((i15 & 896) == 256) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                b bVar = new b(viewModel, spinnerState, vanityLinkMutationCurrentState, interfaceC74590vM234673a, pageLoadingState, null);
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O = bVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.r3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36962w3.m110439t(viewModel, pageLoadingState, vanityLinkMutationCurrentState, spinnerState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m110439t(C36723b4 c36723b4, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110438s(c36723b4, interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m110440u(@NotNull final AffiliatesCheckbox checkbox, @NotNull final Function1<? super EnumC78664a, Unit> onCheckChanged, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(checkbox, "checkbox");
        Intrinsics.checkNotNullParameter(onCheckChanged, "onCheckChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(631344786);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(checkbox) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCheckChanged) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(631344786, i15, -1, "com.eg.shareduicomponents.affiliate.IncludeDateComponent (AffiliateVanityLinkComponents.kt:268)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-1831757957);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C78665b.m247018a(false), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EnumC78664a enumC78664a = (EnumC78664a) interfaceC53449i1.getValue();
            interfaceC3048aMo12172C.mo12271u(-1831755411);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(enumC78664a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(interfaceC53449i1.getValue() == EnumC78664a.On ? checkbox.getCheckbox().getEgdsCheckBox().getDescription() : "", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            String text = checkbox.getCheckbox().getEgdsCheckBox().getLabel().getText();
            String str = (String) ((InterfaceC53449i1) objMo12199O2).getValue();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "vanityLinkIncludeDate");
            interfaceC3048aMo12172C.mo12271u(-1831741682);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(checkbox) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: jj1.s3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36962w3.m110441v(interfaceC53449i1, onCheckChanged, checkbox, interfaceC74590vM234673a, (EnumC78664a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18448p.m46205g(text, modifierM15206a, interfaceC53449i1, false, false, null, str, null, (Function1) objMo12199O3, null, interfaceC3048aMo12172C, 432, 696);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.t3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36962w3.m110442w(checkbox, onCheckChanged, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m110441v(InterfaceC53449i1 interfaceC53449i1, Function1 function1, AffiliatesCheckbox affiliatesCheckbox, InterfaceC74590v interfaceC74590v, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        function1.invoke(it);
        if (it == EnumC78664a.On) {
            AffiliatesCreateCustomLinkWithDatesAction affiliatesCreateCustomLinkWithDatesAction = affiliatesCheckbox.getOnAction().getAffiliatesCheckboxAction().getAffiliatesCreateCustomLinkWithDatesAction();
            if (affiliatesCreateCustomLinkWithDatesAction != null) {
                Iterator<T> it4 = affiliatesCreateCustomLinkWithDatesAction.m120132a().iterator();
                while (it4.hasNext()) {
                    C75879b.m237846r1(interfaceC74590v, ((AffiliatesCreateCustomLinkWithDatesAction.Analytic) it4.next()).getAffiliatesAnalyticEvent(), "Create Link Panel");
                }
            }
        } else {
            AffiliatesCreateCustomLinkWithoutDatesAction affiliatesCreateCustomLinkWithoutDatesAction = affiliatesCheckbox.getOffAction().getAffiliatesCheckboxAction().getAffiliatesCreateCustomLinkWithoutDatesAction();
            if (affiliatesCreateCustomLinkWithoutDatesAction != null) {
                Iterator<T> it5 = affiliatesCreateCustomLinkWithoutDatesAction.m117054a().iterator();
                while (it5.hasNext()) {
                    C75879b.m237846r1(interfaceC74590v, ((AffiliatesCreateCustomLinkWithoutDatesAction.Analytic) it5.next()).getAffiliatesAnalyticEvent(), "Create Link Panel");
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m110442w(AffiliatesCheckbox affiliatesCheckbox, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110440u(affiliatesCheckbox, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m110443x(@NotNull final LodgingLinkSheetSuccessModel data, @NotNull final InterfaceC53449i1<Boolean> switchState, @NotNull final C36723b4 viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(switchState, "switchState");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-198607649);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(switchState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-198607649, i15, -1, "com.eg.shareduicomponents.affiliate.SwitchUIComponent (AffiliateVanityLinkComponents.kt:68)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (C36721b2.m109736b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                AffiliatesSwitch affiliatesSwitch = data.getSwitch();
                AffiliatesSwitch.Switch r24 = affiliatesSwitch != null ? affiliatesSwitch.getSwitch() : null;
                if (r24 != null) {
                    interfaceC3048aMo12172C.mo12271u(925578940);
                    boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: jj1.u3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C36962w3.m110444y(switchState, data, viewModel, interfaceC74590vM234673a, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C36741ca.m110024H(r24, (Function1) objMo12199O, switchState, interfaceC3048aMo12172C, (i15 << 3) & 896);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.v3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36962w3.m110445z(data, switchState, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m110444y(InterfaceC53449i1 interfaceC53449i1, LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, C36723b4 c36723b4, InterfaceC74590v interfaceC74590v, boolean z14) {
        AffiliatesSwitch.OffAction offAction;
        AffiliatesSwitch.OnAction onAction;
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        if (z14) {
            AffiliatesSwitch affiliatesSwitch = lodgingLinkSheetSuccessModel.getSwitch();
            if (affiliatesSwitch != null && (onAction = affiliatesSwitch.getOnAction()) != null) {
                c36723b4.m109758D4(onAction, "Create Link Panel", interfaceC74590v);
            }
        } else {
            AffiliatesSwitch affiliatesSwitch2 = lodgingLinkSheetSuccessModel.getSwitch();
            if (affiliatesSwitch2 != null && (offAction = affiliatesSwitch2.getOffAction()) != null) {
                c36723b4.m109756C4(offAction, "Create Link Panel", interfaceC74590v);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m110445z(LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, InterfaceC53449i1 interfaceC53449i1, C36723b4 c36723b4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110443x(lodgingLinkSheetSuccessModel, interfaceC53449i1, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
