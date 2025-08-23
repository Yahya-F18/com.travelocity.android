package nj1;

import android.content.res.Resources;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import gk1.C30308a;
import gk1.C30309b;
import java.util.List;
import ke.Image;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p378kc.AffiliateButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCollectionItemForm;
import p378kc.AffiliatesFormError;
import p378kc.EgdsAffiliatesRegexInputValidation;
import p378kc.EgdsAffiliatesTextAreaInputField;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.InterfaceC84103o0;

/* compiled from: CollectionItemForm.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\u000b\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u0014\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/a6;", "collectionItemForm", "", "isMutationLoading", "Lkc/bd;", "affiliatesFormError", "Lkotlin/Function2;", "Lkc/d3;", "", "", "action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkc/a6;ZLkc/bd;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "id", "Lgk1/a;", "filedFieldErrorsParser", "", "Lkc/bd$b;", "fieldErrors", "g", "(Ljava/lang/String;Lgk1/a;Ljava/util/List;)Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nj1.c */
/* loaded from: classes18.dex */
public final class C55254c {

    /* compiled from: CollectionItemForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.addRemoveItemfromCollection.ui.ui.collectionItemForm.CollectionItemFormKt$CollectionItemForm$1$1", m123675f = "CollectionItemForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nj1.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f218688d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f218689e;

        /* renamed from: f */
        public final /* synthetic */ EgdsAffiliatesTextAreaInputField f218690f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesFormError f218691g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<String> interfaceC53449i1, EgdsAffiliatesTextAreaInputField egdsAffiliatesTextAreaInputField, AffiliatesFormError affiliatesFormError, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f218689e = interfaceC53449i1;
            this.f218690f = egdsAffiliatesTextAreaInputField;
            this.f218691g = affiliatesFormError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f218689e, this.f218690f, this.f218691g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f218688d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC53449i1<String> interfaceC53449i1 = this.f218689e;
            EgdsAffiliatesTextAreaInputField egdsAffiliatesTextAreaInputField = this.f218690f;
            String egdsElementId = egdsAffiliatesTextAreaInputField != null ? egdsAffiliatesTextAreaInputField.getEgdsElementId() : null;
            C30308a c30308a = new C30308a();
            AffiliatesFormError affiliatesFormError = this.f218691g;
            interfaceC53449i1.setValue(C55254c.m171954g(egdsElementId, c30308a, affiliatesFormError != null ? affiliatesFormError.m117069b() : null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CollectionItemForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj1.c$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Image f218692d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesCollectionItemForm f218693e;

        /* renamed from: f */
        public final /* synthetic */ Function2<AffiliatesButtonAction, Object, Unit> f218694f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesFormError f218695g;

        /* renamed from: h */
        public final /* synthetic */ EgdsAffiliatesTextAreaInputField f218696h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<String> f218697i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<String> f218698j;

        /* renamed from: k */
        public final /* synthetic */ List<EgdsAffiliatesRegexInputValidation> f218699k;

        /* renamed from: l */
        public final /* synthetic */ boolean f218700l;

        /* renamed from: m */
        public final /* synthetic */ C30309b f218701m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f218702n;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Image image, AffiliatesCollectionItemForm affiliatesCollectionItemForm, Function2<? super AffiliatesButtonAction, Object, Unit> function2, AffiliatesFormError affiliatesFormError, EgdsAffiliatesTextAreaInputField egdsAffiliatesTextAreaInputField, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12, List<EgdsAffiliatesRegexInputValidation> list, boolean z14, C30309b c30309b, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            this.f218692d = image;
            this.f218693e = affiliatesCollectionItemForm;
            this.f218694f = function2;
            this.f218695g = affiliatesFormError;
            this.f218696h = egdsAffiliatesTextAreaInputField;
            this.f218697i = interfaceC53449i1;
            this.f218698j = interfaceC53449i12;
            this.f218699k = list;
            this.f218700l = z14;
            this.f218701m = c30309b;
            this.f218702n = interfaceC53426d3;
        }

        /* renamed from: C */
        public static final Unit m171955C(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m171962r(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C30309b c30309b, List list, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC53449i1.setValue(it);
            interfaceC53449i12.setValue(c30309b.m90564a((String) interfaceC53449i1.getValue(), list));
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m171963v(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m171964w(AffiliateButton affiliateButton, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, String.valueOf(affiliateButton.getButton().getEgdsButton().getAccessibility()));
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m171965x(Function2 function2, AffiliatesCollectionItemForm affiliatesCollectionItemForm, InterfaceC53449i1 interfaceC53449i1, AffiliatesButtonAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function2.invoke(it, new Pair(affiliatesCollectionItemForm.getName(), interfaceC53449i1.getValue()));
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m171966y(Function2 function2, AffiliatesButtonAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function2.invoke(it, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException, Resources.NotFoundException {
            m171967n(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:121:0x0408  */
        /* JADX WARN: Type inference failed for: r2v28 */
        /* JADX WARN: Type inference failed for: r2v29, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r2v35 */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m171967n(androidx.compose.runtime.InterfaceC3048a r57, int r58) throws java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 1408
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nj1.C55254c.b.m171967n(androidx.compose.runtime.a, int):void");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0137  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171950c(final p378kc.AffiliatesCollectionItemForm r17, boolean r18, p378kc.AffiliatesFormError r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super p378kc.AffiliatesButtonAction, java.lang.Object, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj1.C55254c.m171950c(kc.a6, boolean, kc.bd, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final boolean m171951d(boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z15) {
        return ((CharSequence) interfaceC53449i12.getValue()).length() == 0 && !z15 && (!z14 || !StringsKt.m130339n0((CharSequence) interfaceC53449i1.getValue()));
    }

    /* renamed from: e */
    public static final Unit m171952e(AffiliatesCollectionItemForm affiliatesCollectionItemForm, boolean z14, AffiliatesFormError affiliatesFormError, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171950c(affiliatesCollectionItemForm, z14, affiliatesFormError, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final String m171954g(String str, C30308a c30308a, List<AffiliatesFormError.FieldError> list) {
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
}
