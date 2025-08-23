package vj1;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2730e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import defpackage.C35843j;
import du3.C23268a;
import fk1.C27414r;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import gk1.C30308a;
import gk1.C30309b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C20502s;
import kotlin.C36831k4;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.AffiliatesCollectionItemRequestInput;
import md0.AffiliatesCreateCollectionRequestInput;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import ok1.C57833a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p378kc.AffiliateButton;
import p378kc.AffiliateSaveAction;
import p378kc.AffiliateTexAreaField;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCollectionTextInputField;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesSpannableText;
import p378kc.CreateCollectionForm;
import p378kc.EgdsAffiliateTextInputFieldCollection;
import p378kc.EgdsAffiliatesRegexInputValidation;
import p378kc.EgdsAffiliatesTextAreaInputField;
import p396l2.C42760i;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sb3.EnumC68191p;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import vj1.C77854s;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: CreateCollection.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\u000b\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001as\u0010\u0016\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aY\u0010\u001d\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a=\u0010 \u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\"\u0010#\u001aE\u0010'\u001a\u00020\t2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b'\u0010(\u001aC\u0010)\u001a\u00020\t2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b)\u0010*\u001a3\u00101\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010-\u001a\u00020,2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lkc/ox;", "mutableState", "Lkc/bd;", "affiliatesFormError", "", "isMutationLoading", "Lkotlin/Function2;", "Lkc/d3;", "Lmd0/g9;", "", "action", "H", "(Lkc/ox;Lkc/bd;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "", "collectionNameValue", "Ltz2/v;", "localTracker", "Lvj1/w;", "selectedConnection", "enabled", "descriptionContent", "A", "(Lkc/ox;Ln0/i1;Ltz2/v;Ln0/i1;Ln0/i1;Lkotlin/jvm/functions/Function2;Ln0/i1;Landroidx/compose/runtime/a;I)V", "descriptionValue", "Lgk1/b;", "validationHandler", "collectionNameErrorMessage", "collectionDescriptionErrorMessage", "w", "(Lkc/ox;Ln0/i1;Ln0/i1;Lgk1/b;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "descriptionErrorMessage", "K", "(Lkc/ox;Ln0/i1;Ln0/i1;Lgk1/b;Landroidx/compose/runtime/a;I)V", "s", "(Lkc/ox;Landroidx/compose/runtime/a;I)V", "", OTUXParamsKeys.OT_UX_WIDTH, "showDropDown", "D", "(Ln0/i1;Ln0/i1;Ln0/i1;Lkc/ox;Landroidx/compose/runtime/a;II)V", "N", "(Ln0/i1;Ln0/i1;Ln0/i1;Lkc/ox;Landroidx/compose/runtime/a;I)V", "id", "Lgk1/a;", "filedFieldErrorsParser", "", "Lkc/bd$b;", "fieldErrors", "T", "(Ljava/lang/String;Lgk1/a;Ljava/util/List;)Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vj1.s */
/* loaded from: classes18.dex */
public final class C77854s {

    /* compiled from: CreateCollection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.collection.createCollection.CreateCollectionKt$CreateCollection$2$1", m123675f = "CreateCollection.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vj1.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318932d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f318933e;

        /* renamed from: f */
        public final /* synthetic */ CreateCollectionForm f318934f;

        /* renamed from: g */
        public final /* synthetic */ C30308a f318935g;

        /* renamed from: h */
        public final /* synthetic */ AffiliatesFormError f318936h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<String> f318937i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<String> interfaceC53449i1, CreateCollectionForm createCollectionForm, C30308a c30308a, AffiliatesFormError affiliatesFormError, InterfaceC53449i1<String> interfaceC53449i12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f318933e = interfaceC53449i1;
            this.f318934f = createCollectionForm;
            this.f318935g = c30308a;
            this.f318936h = affiliatesFormError;
            this.f318937i = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f318933e, this.f318934f, this.f318935g, this.f318936h, this.f318937i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CreateCollectionForm.DescriptionField descriptionField;
            AffiliateTexAreaField affiliateTexAreaField;
            AffiliateTexAreaField.Input input;
            EgdsAffiliatesTextAreaInputField egdsAffiliatesTextAreaInputField;
            CreateCollectionForm.NameField nameField;
            AffiliatesCollectionTextInputField affiliatesCollectionTextInputField;
            AffiliatesCollectionTextInputField.Handle handle;
            EgdsAffiliateTextInputFieldCollection egdsAffiliateTextInputFieldCollection;
            C23268a.m68194g();
            if (this.f318932d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC53449i1<String> interfaceC53449i1 = this.f318933e;
            CreateCollectionForm createCollectionForm = this.f318934f;
            String egdsElementId = (createCollectionForm == null || (nameField = createCollectionForm.getNameField()) == null || (affiliatesCollectionTextInputField = nameField.getAffiliatesCollectionTextInputField()) == null || (handle = affiliatesCollectionTextInputField.getHandle()) == null || (egdsAffiliateTextInputFieldCollection = handle.getEgdsAffiliateTextInputFieldCollection()) == null) ? null : egdsAffiliateTextInputFieldCollection.getEgdsElementId();
            C30308a c30308a = this.f318935g;
            AffiliatesFormError affiliatesFormError = this.f318936h;
            interfaceC53449i1.setValue(C77854s.m244759T(egdsElementId, c30308a, affiliatesFormError != null ? affiliatesFormError.m117069b() : null));
            InterfaceC53449i1<String> interfaceC53449i12 = this.f318937i;
            CreateCollectionForm createCollectionForm2 = this.f318934f;
            String egdsElementId2 = (createCollectionForm2 == null || (descriptionField = createCollectionForm2.getDescriptionField()) == null || (affiliateTexAreaField = descriptionField.getAffiliateTexAreaField()) == null || (input = affiliateTexAreaField.getInput()) == null || (egdsAffiliatesTextAreaInputField = input.getEgdsAffiliatesTextAreaInputField()) == null) ? null : egdsAffiliatesTextAreaInputField.getEgdsElementId();
            C30308a c30308a2 = this.f318935g;
            AffiliatesFormError affiliatesFormError2 = this.f318936h;
            interfaceC53449i12.setValue(C77854s.m244759T(egdsElementId2, c30308a2, affiliatesFormError2 != null ? affiliatesFormError2.m117069b() : null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreateCollection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.collection.createCollection.CreateCollectionKt$CreateCollection$3$1", m123675f = "CreateCollection.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vj1.s$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318938d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f318939e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f318940f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f318941g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f318942h;

        /* renamed from: i */
        public final /* synthetic */ boolean f318943i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12, InterfaceC53449i1<String> interfaceC53449i13, InterfaceC53449i1<String> interfaceC53449i14, boolean z14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f318939e = interfaceC53449i1;
            this.f318940f = interfaceC53449i12;
            this.f318941g = interfaceC53449i13;
            this.f318942h = interfaceC53449i14;
            this.f318943i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f318939e, this.f318940f, this.f318941g, this.f318942h, this.f318943i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f318938d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f318939e.setValue(Boxing.m123669a(this.f318940f.getValue().length() == 0 && this.f318941g.getValue().length() == 0 && !StringsKt.m130339n0(this.f318942h.getValue()) && !this.f318943i));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreateCollection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vj1.s$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f318944d;

        /* renamed from: e */
        public final /* synthetic */ CreateCollectionForm f318945e;

        /* renamed from: f */
        public final /* synthetic */ Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> f318946f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f318947g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f318948h;

        /* renamed from: i */
        public final /* synthetic */ C30309b f318949i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<String> f318950j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<String> f318951k;

        /* renamed from: l */
        public final /* synthetic */ AffiliatesFormError f318952l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC74590v f318953m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<SelectedVisibilityOption> f318954n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f318955o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53434f1 f318956p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f318957q;

        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z14, CreateCollectionForm createCollectionForm, Function2<? super AffiliatesButtonAction, ? super AffiliatesCreateCollectionRequestInput, Unit> function2, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12, C30309b c30309b, InterfaceC53449i1<String> interfaceC53449i13, InterfaceC53449i1<String> interfaceC53449i14, AffiliatesFormError affiliatesFormError, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<SelectedVisibilityOption> interfaceC53449i15, InterfaceC53449i1<Boolean> interfaceC53449i16, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1<Boolean> interfaceC53449i17) {
            this.f318944d = z14;
            this.f318945e = createCollectionForm;
            this.f318946f = function2;
            this.f318947g = interfaceC53449i1;
            this.f318948h = interfaceC53449i12;
            this.f318949i = c30309b;
            this.f318950j = interfaceC53449i13;
            this.f318951k = interfaceC53449i14;
            this.f318952l = affiliatesFormError;
            this.f318953m = interfaceC74590v;
            this.f318954n = interfaceC53449i15;
            this.f318955o = interfaceC53449i16;
            this.f318956p = interfaceC53434f1;
            this.f318957q = interfaceC53449i17;
        }

        /* renamed from: h */
        public static final Unit m244787h(Function2 function2, AffiliatesButtonAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            function2.invoke(action, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m244788g(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException, Resources.NotFoundException {
            InterfaceC53449i1<String> interfaceC53449i1;
            InterfaceC53449i1<String> interfaceC53449i12;
            C30309b c30309b;
            InterfaceC53449i1<Boolean> interfaceC53449i13;
            AffiliatesFormError affiliatesFormError;
            InterfaceC53449i1<String> interfaceC53449i14;
            AffiliatesFormError.ErrorMessage errorMessage;
            CreateCollectionForm.DismissButton dismissButton;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2099364823, i14, -1, "com.eg.shareduicomponents.affiliate.collection.createCollection.CreateCollection.<anonymous> (CreateCollection.kt:139)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM12816a = C3073a.m12816a(ScrollKt.m6667f(C2043r1.m7571f(companion, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a2, 0, 1), false, null, false, 14, null), !this.f318944d ? 1.0f : 0.5f);
            CreateCollectionForm createCollectionForm = this.f318945e;
            final Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> function2 = this.f318946f;
            InterfaceC53449i1<String> interfaceC53449i15 = this.f318947g;
            InterfaceC53449i1<String> interfaceC53449i16 = this.f318948h;
            C30309b c30309b2 = this.f318949i;
            InterfaceC53449i1<String> interfaceC53449i17 = this.f318950j;
            InterfaceC53449i1<String> interfaceC53449i18 = this.f318951k;
            AffiliatesFormError affiliatesFormError2 = this.f318952l;
            InterfaceC74590v interfaceC74590v = this.f318953m;
            InterfaceC53449i1<SelectedVisibilityOption> interfaceC53449i19 = this.f318954n;
            InterfaceC53449i1<Boolean> interfaceC53449i110 = this.f318955o;
            InterfaceC53434f1 interfaceC53434f1 = this.f318956p;
            InterfaceC53449i1<Boolean> interfaceC53449i111 = this.f318957q;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM12816a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AffiliateButton affiliateButton = (createCollectionForm == null || (dismissButton = createCollectionForm.getDismissButton()) == null) ? null : dismissButton.getAffiliateButton();
            interfaceC3048a2.mo12271u(-1131613209);
            if (affiliateButton == null) {
                interfaceC53449i13 = interfaceC53449i111;
                interfaceC53449i12 = interfaceC53449i16;
                c30309b = c30309b2;
                interfaceC53449i14 = interfaceC53449i17;
                interfaceC53449i1 = interfaceC53449i18;
                affiliatesFormError = affiliatesFormError2;
            } else {
                EnumC82438h enumC82438h = EnumC82438h.f340257k;
                interfaceC3048a2.mo12271u(1243926762);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function2);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vj1.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77854s.c.m244787h(function2, (AffiliatesButtonAction) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048a2.mo12262r();
                interfaceC53449i1 = interfaceC53449i18;
                interfaceC53449i12 = interfaceC53449i16;
                c30309b = c30309b2;
                interfaceC53449i13 = interfaceC53449i111;
                affiliatesFormError = affiliatesFormError2;
                interfaceC53449i14 = interfaceC53449i17;
                C35843j.m107161e(null, affiliateButton, enumC82438h, false, null, function1, interfaceC3048a, 384, 25);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(companion, c18518c.m48128C5(interfaceC3048a2, i15), c18518c.m48128C5(interfaceC3048a2, i15)), C36831k4.f141533a.m110316a());
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C77854s.m244778s(createCollectionForm, interfaceC3048a2, 0);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
            C77854s.m244782w(createCollectionForm, interfaceC53449i15, interfaceC53449i12, c30309b, interfaceC53449i14, interfaceC53449i1, interfaceC3048a3, 221616);
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48136D5(interfaceC3048a3, i15), 0.0f, 0.0f, 13, null), interfaceC3048a3, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a3, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a3, companion);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            C77854s.m244743D(interfaceC53434f1, interfaceC53449i13, interfaceC53449i19, createCollectionForm, interfaceC3048a3, 438, 0);
            C77854s.m244753N(interfaceC53434f1, interfaceC53449i13, interfaceC53449i19, createCollectionForm, interfaceC3048a, 438);
            interfaceC3048a.mo12244l();
            AffiliatesSpannableText affiliatesSpannableText = (affiliatesFormError == null || (errorMessage = affiliatesFormError.getErrorMessage()) == null) ? null : errorMessage.getAffiliatesSpannableText();
            interfaceC3048a.mo12271u(-277310225);
            if (affiliatesSpannableText != null) {
                C27414r.m81641b(affiliatesSpannableText, C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), interfaceC3048a, 0, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            C77854s.m244740A(createCollectionForm, interfaceC53449i12, interfaceC74590v, interfaceC53449i19, interfaceC53449i110, function2, interfaceC53449i15, interfaceC3048a, 1600560);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException, Resources.NotFoundException {
            m244788g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CreateCollection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vj1.s$d */
    public static final class d implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<CreateCollectionForm.InputOption> f318958d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<SelectedVisibilityOption> f318959e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f318960f;

        /* renamed from: g */
        public final /* synthetic */ long f318961g;

        /* compiled from: CreateCollection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vj1.s$d$a */
        public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CreateCollectionForm.InputOption f318962d;

            public a(CreateCollectionForm.InputOption inputOption) {
                this.f318962d = inputOption;
            }

            /* renamed from: h */
            public static final Unit m244793h(CreateCollectionForm.InputOption inputOption, InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241632d0(semantics, inputOption.getContent().getEgdsBasicOption().getLabel());
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m244794g(InterfaceC2035o1 DropdownMenuItem, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(DropdownMenuItem, "$this$DropdownMenuItem");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1319195024, i14, -1, "com.eg.shareduicomponents.affiliate.collection.createCollection.DropDownBox.<anonymous>.<anonymous>.<anonymous> (CreateCollection.kt:428)");
                }
                String label = this.f318962d.getContent().getEgdsBasicOption().getLabel();
                AbstractC52073a.d dVar = new AbstractC52073a.d(null, EnumC52075c.f208134e, C33519j.INSTANCE.m99525a(), null, 9, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-1080891317);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f318962d);
                final CreateCollectionForm.InputOption inputOption = this.f318962d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vj1.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77854s.d.a.m244793h(inputOption, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(label, dVar, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
                m244794g(interfaceC2035o1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public d(List<CreateCollectionForm.InputOption> list, InterfaceC53449i1<SelectedVisibilityOption> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, long j14) {
            this.f318958d = list;
            this.f318959e = interfaceC53449i1;
            this.f318960f = interfaceC53449i12;
            this.f318961g = j14;
        }

        /* renamed from: h */
        public static final Unit m244790h(InterfaceC53449i1 interfaceC53449i1, CreateCollectionForm.InputOption inputOption, InterfaceC53449i1 interfaceC53449i12) {
            interfaceC53449i1.setValue(new SelectedVisibilityOption(inputOption));
            interfaceC53449i12.setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m244791g(InterfaceC2039q DropdownMenu, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-734417109, i14, -1, "com.eg.shareduicomponents.affiliate.collection.createCollection.DropDownBox.<anonymous> (CreateCollection.kt:423)");
            }
            List<CreateCollectionForm.InputOption> list = this.f318958d;
            final InterfaceC53449i1<SelectedVisibilityOption> interfaceC53449i1 = this.f318959e;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f318960f;
            long j14 = this.f318961g;
            for (final CreateCollectionForm.InputOption inputOption : list) {
                interfaceC3048a2.mo12271u(-2076468395);
                boolean zMo12268t = interfaceC3048a2.mo12268t(interfaceC53449i1) | interfaceC3048a2.mo12203Q(inputOption) | interfaceC3048a2.mo12268t(interfaceC53449i12);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: vj1.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C77854s.d.m244790h(interfaceC53449i1, inputOption, interfaceC53449i12);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C2730e.m10765b((Function0) objMo12199O, C1882e.m6778d(Modifier.INSTANCE, j14, null, 2, null), false, null, null, C76975c.m241308e(-1319195024, true, new a(inputOption), interfaceC3048a2, 54), interfaceC3048a2, 196608, 28);
                interfaceC3048a2 = interfaceC3048a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m244791g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m244740A(final CreateCollectionForm createCollectionForm, @NotNull final InterfaceC53449i1<String> collectionNameValue, @NotNull final InterfaceC74590v localTracker, @NotNull final InterfaceC53449i1<SelectedVisibilityOption> selectedConnection, @NotNull final InterfaceC53449i1<Boolean> enabled, @NotNull final Function2<? super AffiliatesButtonAction, ? super AffiliatesCreateCollectionRequestInput, Unit> action, @NotNull final InterfaceC53449i1<String> descriptionContent, InterfaceC3048a interfaceC3048a, final int i14) throws NoSuchFieldException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        CreateCollectionForm.SaveButton saveButton;
        Intrinsics.checkNotNullParameter(collectionNameValue, "collectionNameValue");
        Intrinsics.checkNotNullParameter(localTracker, "localTracker");
        Intrinsics.checkNotNullParameter(selectedConnection, "selectedConnection");
        Intrinsics.checkNotNullParameter(enabled, "enabled");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(descriptionContent, "descriptionContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(685641639);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(createCollectionForm) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(collectionNameValue) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(localTracker) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedConnection) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enabled) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(descriptionContent) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(685641639, i15, -1, "com.eg.shareduicomponents.affiliate.collection.createCollection.CollectionSaveButton (CreateCollection.kt:201)");
            }
            AffiliateButton affiliateButton = (createCollectionForm == null || (saveButton = createCollectionForm.getSaveButton()) == null) ? null : saveButton.getAffiliateButton();
            if (affiliateButton == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), C36831k4.f141533a.m110321f());
                boolean zBooleanValue = enabled.getValue().booleanValue();
                interfaceC3048aMo12172C.mo12271u(-1063812631);
                boolean zMo12203Q = ((i15 & 112) == 32) | ((3670016 & i15) == 1048576) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(affiliateButton) | ((i15 & 458752) == 131072) | interfaceC3048aMo12172C.mo12203Q(localTracker);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final AffiliateButton affiliateButton2 = affiliateButton;
                    Function1 function1 = new Function1() { // from class: vj1.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77854s.m244741B(collectionNameValue, descriptionContent, selectedConnection, affiliateButton2, action, localTracker, (AffiliatesButtonAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function1);
                    objMo12199O = function1;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C35843j.m107161e(modifierM15206a, affiliateButton, null, zBooleanValue, null, (Function1) objMo12199O, interfaceC3048a2, 6, 20);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vj1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77854s.m244742C(createCollectionForm, collectionNameValue, localTracker, selectedConnection, enabled, action, descriptionContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m244741B(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, AffiliateButton affiliateButton, Function2 function2, InterfaceC74590v interfaceC74590v, AffiliatesButtonAction action) {
        String value;
        CreateCollectionForm.Content content;
        EgdsBasicOption egdsBasicOption;
        Intrinsics.checkNotNullParameter(action, "action");
        String str = (String) interfaceC53449i1.getValue();
        AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(interfaceC53449i12.getValue());
        AbstractC46506w0<AffiliatesCollectionItemRequestInput> abstractC46506w0M180934k = C57833a.m180934k(action);
        CreateCollectionForm.InputOption selectedOption = ((SelectedVisibilityOption) interfaceC53449i13.getValue()).getSelectedOption();
        if (selectedOption == null || (content = selectedOption.getContent()) == null || (egdsBasicOption = content.getEgdsBasicOption()) == null || (value = egdsBasicOption.getValue()) == null) {
            value = "";
        }
        AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput = new AffiliatesCreateCollectionRequestInput(presentM146518b, abstractC46506w0M180934k, str, value);
        AffiliateButton.Action action2 = affiliateButton.getAction();
        function2.invoke(action2.getAffiliatesButtonAction(), affiliatesCreateCollectionRequestInput);
        AffiliateSaveAction affiliateSaveAction = action2.getAffiliatesButtonAction().getAffiliateSaveAction();
        if (affiliateSaveAction != null) {
            C75879b.m237703B1(interfaceC74590v, affiliateSaveAction, null, 2, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m244742C(CreateCollectionForm createCollectionForm, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, Function2 function2, InterfaceC53449i1 interfaceC53449i14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws NoSuchFieldException {
        m244740A(createCollectionForm, interfaceC53449i1, interfaceC74590v, interfaceC53449i12, interfaceC53449i13, function2, interfaceC53449i14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244743D(kotlin.InterfaceC53449i1<java.lang.Integer> r34, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r35, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<vj1.SelectedVisibilityOption> r36, final p378kc.CreateCollectionForm r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vj1.C77854s.m244743D(n0.i1, n0.i1, n0.i1, kc.ox, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m244744E(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        interfaceC53449i1.setValue(Integer.valueOf(C42769r.m134846g(coordinates.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m244745F(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m244746G(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, CreateCollectionForm createCollectionForm, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m244743D(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, createCollectionForm, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0171  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244747H(final p378kc.CreateCollectionForm r28, p378kc.AffiliatesFormError r29, boolean r30, kotlin.jvm.functions.Function2<? super p378kc.AffiliatesButtonAction, ? super md0.AffiliatesCreateCollectionRequestInput, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vj1.C77854s.m244747H(kc.ox, kc.bd, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m244748I(AffiliatesButtonAction affiliatesButtonAction, AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput) {
        Intrinsics.checkNotNullParameter(affiliatesButtonAction, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m244749J(CreateCollectionForm createCollectionForm, AffiliatesFormError affiliatesFormError, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m244747H(createCollectionForm, affiliatesFormError, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x012d  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244750K(final p378kc.CreateCollectionForm r29, final kotlin.InterfaceC53449i1<java.lang.String> r30, final kotlin.InterfaceC53449i1<java.lang.String> r31, final gk1.C30309b r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vj1.C77854s.m244750K(kc.ox, n0.i1, n0.i1, gk1.b, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: L */
    public static final Unit m244751L(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C30309b c30309b, List list, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        interfaceC53449i12.setValue(c30309b.m90564a((String) interfaceC53449i1.getValue(), list));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m244752M(CreateCollectionForm createCollectionForm, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C30309b c30309b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244750K(createCollectionForm, interfaceC53449i1, interfaceC53449i12, c30309b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m244753N(final InterfaceC53449i1<Integer> interfaceC53449i1, final InterfaceC53449i1<Boolean> interfaceC53449i12, final InterfaceC53449i1<SelectedVisibilityOption> interfaceC53449i13, final CreateCollectionForm createCollectionForm, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1<SelectedVisibilityOption> interfaceC53449i14;
        List<CreateCollectionForm.InputOption> listM123527n;
        long jM47406Zl;
        InterfaceC3048a interfaceC3048a2;
        CreateCollectionForm.VisibilityField visibilityField;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-162263112);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            interfaceC53449i14 = interfaceC53449i13;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i14) ? 256 : 128;
        } else {
            interfaceC53449i14 = interfaceC53449i13;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(createCollectionForm) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-162263112, i15, -1, "com.eg.shareduicomponents.affiliate.collection.createCollection.DropDownBox (CreateCollection.kt:404)");
            }
            if (createCollectionForm == null || (visibilityField = createCollectionForm.getVisibilityField()) == null || (listM123527n = visibilityField.m118859b()) == null) {
                listM123527n = C41063f.m123527n();
            }
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-1022074815);
                jM47406Zl = C18516a.f60310a.m47406Zl(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1022075743);
                jM47406Zl = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j14 = jM47406Zl;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7557A(Modifier.INSTANCE, C20502s.m59796c(interfaceC53449i1.getValue().intValue(), null, interfaceC3048aMo12172C, 0, 1)), j14, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1022069479);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(createCollectionForm);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vj1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77854s.m244754O(createCollectionForm, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6778d, false, (Function1) objMo12199O, 1, null);
            boolean zBooleanValue = interfaceC53449i12.getValue().booleanValue();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            long jM134773a = C42760i.m134773a(c18518c.m48143E4(interfaceC3048aMo12172C, i16), c18518c.m48143E4(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(-1022062189);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: vj1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77854s.m244755P(interfaceC53449i12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2730e.m10764a(zBooleanValue, (Function0) objMo12199O2, modifierM241498f, jM134773a, null, null, C76975c.m241308e(-734417109, true, new d(listM123527n, interfaceC53449i14, interfaceC53449i12, j14), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572864, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vj1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77854s.m244756Q(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, createCollectionForm, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m244754O(CreateCollectionForm createCollectionForm, InterfaceC77038w semantics) {
        CreateCollectionForm.VisibilityField visibilityField;
        CreateCollectionForm.Input input;
        EgdsBasicSelect egdsBasicSelect;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String label = (createCollectionForm == null || (visibilityField = createCollectionForm.getVisibilityField()) == null || (input = visibilityField.getInput()) == null || (egdsBasicSelect = input.getEgdsBasicSelect()) == null) ? null : egdsBasicSelect.getLabel();
        if (label == null) {
            label = "";
        }
        C77035t.m241632d0(semantics, label);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241447c());
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m244755P(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m244756Q(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, CreateCollectionForm createCollectionForm, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244753N(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, createCollectionForm, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final String m244759T(String str, C30308a c30308a, List<AffiliatesFormError.FieldError> list) {
        if (list == null) {
            return "";
        }
        for (AffiliatesFormError.FieldError fieldError : list) {
            if (Intrinsics.m123810e(fieldError.getAffiliatesFieldError().getIdentifier(), str)) {
                return c30308a.m90563a(fieldError.getAffiliatesFieldError().getErrorMessage().getAffiliatesSpannableText().m119443b());
            }
        }
        return "";
    }

    /* renamed from: s */
    public static final void m244778s(final CreateCollectionForm createCollectionForm, InterfaceC3048a interfaceC3048a, final int i14) {
        CreateCollectionForm.FormDescription formDescription;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1337866816);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(createCollectionForm) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1337866816, i15, -1, "com.eg.shareduicomponents.affiliate.collection.createCollection.CollectionHeaderLabel (CreateCollection.kt:314)");
            }
            final String formTitle = createCollectionForm != null ? createCollectionForm.getFormTitle() : null;
            interfaceC3048aMo12172C.mo12271u(-1327834289);
            if (formTitle != null) {
                AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, C36831k4.f141533a.m110322g());
                interfaceC3048aMo12172C.mo12271u(808645338);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(formTitle);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vj1.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77854s.m244779t(formTitle, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(formTitle, eVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<CreateCollectionForm.InlineContent> listM118843a = (createCollectionForm == null || (formDescription = createCollectionForm.getFormDescription()) == null) ? null : formDescription.m118843a();
            if (listM118843a != null) {
                C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1327820251);
                for (final CreateCollectionForm.InlineContent inlineContent : listM118843a) {
                    String text = inlineContent.getText();
                    AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(1894652774);
                    boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(inlineContent);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: vj1.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C77854s.m244780u(inlineContent, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(text, cVar, C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vj1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77854s.m244781v(createCollectionForm, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m244779t(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m244780u(CreateCollectionForm.InlineContent inlineContent, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, inlineContent.getText());
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m244781v(CreateCollectionForm createCollectionForm, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244778s(createCollectionForm, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m244782w(final CreateCollectionForm createCollectionForm, @NotNull final InterfaceC53449i1<String> descriptionValue, @NotNull final InterfaceC53449i1<String> collectionNameValue, @NotNull final C30309b validationHandler, @NotNull final InterfaceC53449i1<String> collectionNameErrorMessage, @NotNull final InterfaceC53449i1<String> collectionDescriptionErrorMessage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final ArrayList arrayList;
        EgdsAffiliatesRegexInputValidation egdsAffiliatesRegexInputValidation;
        int i16;
        Object next;
        InterfaceC3048a interfaceC3048a2;
        EgdsAffiliateTextInputFieldCollection egdsAffiliateTextInputFieldCollection;
        EgdsAffiliateTextInputFieldCollection egdsAffiliateTextInputFieldCollection2;
        List<EgdsAffiliateTextInputFieldCollection.Validation> listM117141k;
        CreateCollectionForm.NameField nameField;
        AffiliatesCollectionTextInputField affiliatesCollectionTextInputField;
        Intrinsics.checkNotNullParameter(descriptionValue, "descriptionValue");
        Intrinsics.checkNotNullParameter(collectionNameValue, "collectionNameValue");
        Intrinsics.checkNotNullParameter(validationHandler, "validationHandler");
        Intrinsics.checkNotNullParameter(collectionNameErrorMessage, "collectionNameErrorMessage");
        Intrinsics.checkNotNullParameter(collectionDescriptionErrorMessage, "collectionDescriptionErrorMessage");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-706475376);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(createCollectionForm) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(descriptionValue) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(collectionNameValue) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(validationHandler) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(collectionNameErrorMessage) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(collectionDescriptionErrorMessage) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-706475376, i15, -1, "com.eg.shareduicomponents.affiliate.collection.createCollection.CollectionInputContent (CreateCollection.kt:239)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            AffiliatesCollectionTextInputField.Handle handle = (createCollectionForm == null || (nameField = createCollectionForm.getNameField()) == null || (affiliatesCollectionTextInputField = nameField.getAffiliatesCollectionTextInputField()) == null) ? null : affiliatesCollectionTextInputField.getHandle();
            if (handle == null || (egdsAffiliateTextInputFieldCollection2 = handle.getEgdsAffiliateTextInputFieldCollection()) == null || (listM117141k = egdsAffiliateTextInputFieldCollection2.m117141k()) == null) {
                arrayList = null;
            } else {
                List<EgdsAffiliateTextInputFieldCollection.Validation> list = listM117141k;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((EgdsAffiliateTextInputFieldCollection.Validation) it.next()).getEgdsAffiliatesRegexInputValidation());
                }
            }
            String label = (handle == null || (egdsAffiliateTextInputFieldCollection = handle.getEgdsAffiliateTextInputFieldCollection()) == null) ? null : egdsAffiliateTextInputFieldCollection.getLabel();
            interfaceC3048aMo12172C.mo12271u(514712514);
            if (label == null) {
                i16 = i15;
            } else {
                String value = collectionNameValue.getValue();
                if (arrayList != null) {
                    Iterator it4 = arrayList.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it4.next();
                            if (Intrinsics.m123810e(((EgdsAffiliatesRegexInputValidation) next).get__typename(), C36831k4.f141533a.m110325j())) {
                                break;
                            }
                        }
                    }
                    egdsAffiliatesRegexInputValidation = (EgdsAffiliatesRegexInputValidation) next;
                } else {
                    egdsAffiliatesRegexInputValidation = null;
                }
                boolean z14 = egdsAffiliatesRegexInputValidation != null;
                String value2 = collectionNameErrorMessage.getValue();
                String placeholder = handle.getEgdsAffiliateTextInputFieldCollection().getPlaceholder();
                EnumC68191p enumC68191p = EnumC68191p.f272817e;
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(944094206);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(createCollectionForm);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vj1.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77854s.m244783x(tracking, createCollectionForm, (InterfaceC3114f0) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C3107c.m12936a(modifierM7573h, (Function1) objMo12199O), C36831k4.f141533a.m110318c());
                interfaceC3048aMo12172C.mo12271u(944084287);
                boolean zMo12203Q2 = ((i15 & 896) == 256) | ((57344 & i15) == 16384) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(arrayList);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: vj1.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77854s.m244784y(collectionNameValue, collectionNameErrorMessage, validationHandler, arrayList, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i15;
                C75356c.m236281d(label, modifierM15206a, enumC68191p, value, placeholder, value2, null, null, null, false, z14, false, 0, null, null, null, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 384, 0, 129984);
                C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m244750K(createCollectionForm, descriptionValue, collectionDescriptionErrorMessage, validationHandler, interfaceC3048aMo12172C, (i16 & 7168) | (i16 & WebSocketProtocol.PAYLOAD_SHORT) | ((i16 >> 9) & 896));
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vj1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77854s.m244785z(createCollectionForm, descriptionValue, collectionNameValue, validationHandler, collectionNameErrorMessage, collectionDescriptionErrorMessage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m244783x(InterfaceC74590v interfaceC74590v, CreateCollectionForm createCollectionForm, InterfaceC3114f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.mo12973b()) {
            C75879b.m237838p1(interfaceC74590v, createCollectionForm.getNameField().getAffiliatesCollectionTextInputField().getSelectionAction().getAffiliatesTextFieldSelectionAction(), null, 2, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m244784y(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C30309b c30309b, List list, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        interfaceC53449i12.setValue(c30309b.m90564a((String) interfaceC53449i1.getValue(), list));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m244785z(CreateCollectionForm createCollectionForm, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C30309b c30309b, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244782w(createCollectionForm, interfaceC53449i1, interfaceC53449i12, c30309b, interfaceC53449i13, interfaceC53449i14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
