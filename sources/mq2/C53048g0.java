package mq2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import e20.PackagesSearchFormFragment;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kq2.C41554d;
import lq2.C45083p;
import lq2.EnumC45072e;
import lq2.InterfaceC45078k;
import lq2.InterfaceC45079l;
import lq2.PackageSearchFormPaddings;
import lq2.PackagesSearchFormParams;
import lq2.PackagesSearchFormUIState;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.ak2;
import md0.zl2;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p659v1.C77028m;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import uo2.C76120c;
import xp2.C83583c;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesSearchForm.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u008b\u0001\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001ak\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00130\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a5\u0010\u001d\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00130\u0011H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/ty2;", "packageShoppingCriteria", "Lmd0/ak2;", "packageType", "", "includePackageType", "includePlayback", "", "title", "fullScreenMode", "useSearchLocationBFF", "Lmd0/zl2;", "pageLocation", "Llq2/f;", "formPaddings", "Lkotlin/Function1;", "Llq2/k;", "", "action", "i", "(Landroidx/compose/ui/Modifier;Lmd0/ty2;Lmd0/ak2;ZZLjava/lang/String;ZZLmd0/zl2;Llq2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Llq2/n;", "state", "Llq2/l;", "internalAction", "j", "(Landroidx/compose/ui/Modifier;Lmd0/ty2;Lmd0/ak2;ZZLlq2/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "r", "(Landroidx/compose/ui/Modifier;Llq2/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mq2.g0 */
/* loaded from: classes2.dex */
public final class C53048g0 {

    /* compiled from: PackagesSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchFormKt$PackagesSearchForm$1$1", m123675f = "PackagesSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mq2.g0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212780d;

        /* renamed from: e */
        public final /* synthetic */ C45083p f212781e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC45078k, Unit> f212782f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C45083p c45083p, Function1<? super InterfaceC45078k, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f212781e = c45083p;
            this.f212782f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f212781e, this.f212782f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f212780d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f212781e.m142308i4(this.f212782f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchFormKt$PackagesSearchForm$2$1", m123675f = "PackagesSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mq2.g0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212783d;

        /* renamed from: e */
        public final /* synthetic */ C45083p f212784e;

        /* renamed from: f */
        public final /* synthetic */ String f212785f;

        /* renamed from: g */
        public final /* synthetic */ boolean f212786g;

        /* renamed from: h */
        public final /* synthetic */ ak2 f212787h;

        /* renamed from: i */
        public final /* synthetic */ boolean f212788i;

        /* renamed from: j */
        public final /* synthetic */ zl2 f212789j;

        /* renamed from: k */
        public final /* synthetic */ PackageSearchFormPaddings f212790k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C45083p c45083p, String str, boolean z14, ak2 ak2Var, boolean z15, zl2 zl2Var, PackageSearchFormPaddings packageSearchFormPaddings, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f212784e = c45083p;
            this.f212785f = str;
            this.f212786g = z14;
            this.f212787h = ak2Var;
            this.f212788i = z15;
            this.f212789j = zl2Var;
            this.f212790k = packageSearchFormPaddings;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f212784e, this.f212785f, this.f212786g, this.f212787h, this.f212788i, this.f212789j, this.f212790k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f212783d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f212784e.m142307h4(new PackagesSearchFormParams(this.f212785f, this.f212786g, this.f212787h, this.f212788i, this.f212789j, this.f212790k));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchFormKt$PackagesSearchForm$3$1", m123675f = "PackagesSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mq2.g0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f212791d;

        /* renamed from: e */
        public final /* synthetic */ C45083p f212792e;

        /* renamed from: f */
        public final /* synthetic */ ProductShoppingCriteriaInput f212793f;

        /* renamed from: g */
        public final /* synthetic */ String f212794g;

        /* renamed from: h */
        public final /* synthetic */ boolean f212795h;

        /* renamed from: i */
        public final /* synthetic */ ak2 f212796i;

        /* renamed from: j */
        public final /* synthetic */ boolean f212797j;

        /* renamed from: k */
        public final /* synthetic */ zl2 f212798k;

        /* renamed from: l */
        public final /* synthetic */ PackageSearchFormPaddings f212799l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C45083p c45083p, ProductShoppingCriteriaInput productShoppingCriteriaInput, String str, boolean z14, ak2 ak2Var, boolean z15, zl2 zl2Var, PackageSearchFormPaddings packageSearchFormPaddings, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f212792e = c45083p;
            this.f212793f = productShoppingCriteriaInput;
            this.f212794g = str;
            this.f212795h = z14;
            this.f212796i = ak2Var;
            this.f212797j = z15;
            this.f212798k = zl2Var;
            this.f212799l = packageSearchFormPaddings;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f212792e, this.f212793f, this.f212794g, this.f212795h, this.f212796i, this.f212797j, this.f212798k, this.f212799l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f212791d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f212792e.m142303b4(this.f212793f)) {
                this.f212792e.m142296U3(new PackagesSearchFormParams(this.f212794g, this.f212795h, this.f212796i, this.f212797j, this.f212798k, this.f212799l));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq2.g0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<InterfaceC45079l, Unit> {
        public d(Object obj) {
            super(1, obj, C45083p.class, "internalAction", "internalAction(Lcom/eg/shareduicomponents/searchtools/forms/packages/state/PackagesSearchFormInternalAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC45079l interfaceC45079l) {
            m166602r(interfaceC45079l);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m166602r(InterfaceC45079l p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C45083p) this.receiver).m142312s3(p04);
        }
    }

    /* compiled from: PackagesSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq2.g0$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f212800a;

        static {
            int[] iArr = new int[EnumC53046f1.values().length];
            try {
                iArr[EnumC53046f1.f212769d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC53046f1.f212770e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC53046f1.f212771f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC53046f1.f212772g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC53046f1.f212773h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC53046f1.f212774i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f212800a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m166591i(androidx.compose.p019ui.Modifier r31, md0.ProductShoppingCriteriaInput r32, md0.ak2 r33, boolean r34, boolean r35, java.lang.String r36, boolean r37, boolean r38, md0.zl2 r39, lq2.PackageSearchFormPaddings r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super lq2.InterfaceC45078k, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mq2.C53048g0.m166591i(androidx.compose.ui.Modifier, md0.ty2, md0.ak2, boolean, boolean, java.lang.String, boolean, boolean, md0.zl2, lq2.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j */
    public static final void m166592j(final Modifier modifier, final ProductShoppingCriteriaInput productShoppingCriteriaInput, final ak2 ak2Var, final boolean z14, final boolean z15, final PackagesSearchFormUIState c45081n, final Function1<? super InterfaceC45079l, Unit> function1, final Function1<? super InterfaceC45078k, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        boolean z16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-98576214);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productShoppingCriteriaInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(ak2Var) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c45081n) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-98576214, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchForm (PackagesSearchForm.kt:126)");
            }
            interfaceC3048aMo12172C.mo12271u(-918539445);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: mq2.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53048g0.m166594l((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            int i17 = i15;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1761315122);
            if (c45081n.getFullScreenMode()) {
                String strM142264p = c45081n.getTitle();
                interfaceC3048aMo12172C.mo12271u(1761317313);
                boolean z17 = (i17 & 29360128) == 8388608;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: mq2.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53048g0.m166595m(function12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = 0;
                C83583c.m263444c(strM142264p, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0);
            } else {
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(1270606968);
            if (c45081n.getPackageTypesSection().getLoaded()) {
                z16 = false;
                C53056k0.m166606d(C76120c.m238302c(C1998d1.m7347j(companion4, c45081n.getFormPaddings().getPackageTypes())), c45081n.getPackageTypesSection(), function1, c45081n.getFormPaddings().getPackageTypesEdgePadding(), interfaceC3048aMo12172C, (i17 >> 12) & 896, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                z16 = false;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (c45081n.getShouldLoadForm()) {
                interfaceC3048aMo12172C.mo12271u(734616762);
                AbstractC46506w0.Companion companion5 = AbstractC46506w0.INSTANCE;
                AbstractC46506w0 abstractC46506w0M146519c = companion5.m146519c(productShoppingCriteriaInput);
                AbstractC46506w0 abstractC46506w0M146519c2 = companion5.m146519c(ak2Var);
                AbstractC46506w0.Present presentM146518b = companion5.m146518b(Boolean.valueOf(z14));
                AbstractC46506w0.Present presentM146518b2 = companion5.m146518b(Boolean.valueOf(z15));
                Modifier modifierM7347j = C1998d1.m7347j(companion4, c45081n.getFormPaddings().getLoader());
                interfaceC3048aMo12172C.mo12271u(1270638839);
                boolean z18 = (i17 & 3670016) == 1048576 ? true : z16;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z18 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: mq2.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C53048g0.m166596n(function1, (PackagesSearchFormFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C53043e1.m166579b(null, abstractC46506w0M146519c, abstractC46506w0M146519c2, presentM146518b, presentM146518b2, null, null, null, false, null, null, null, modifierM7347j, (Function1) objMo12199O3, function12, interfaceC3048a2, 0, (i17 >> 9) & 57344, 4065);
                interfaceC3048aMo12172C = interfaceC3048a2;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(735363676);
                m166600r(null, c45081n, function1, interfaceC3048aMo12172C, (i17 >> 12) & 1008, 1);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53048g0.m166597o(modifier, productShoppingCriteriaInput, ak2Var, z14, z15, c45081n, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final C45083p m166593k(ProductShoppingCriteriaInput productShoppingCriteriaInput, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, PackagesSearchFormParams packagesSearchFormParams, AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C45083p(productShoppingCriteriaInput, interfaceC74590v, abstractC74583o, null, null, null, null, packagesSearchFormParams, Constants.SWIPE_MIN_DISTANCE, null);
    }

    /* renamed from: l */
    public static final Unit m166594l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m166595m(Function1 function1) {
        function1.invoke(InterfaceC45078k.b.f181071a);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m166596n(Function1 function1, PackagesSearchFormFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new InterfaceC45079l.l(it));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m166597o(Modifier modifier, ProductShoppingCriteriaInput productShoppingCriteriaInput, ak2 ak2Var, boolean z14, boolean z15, PackagesSearchFormUIState c45081n, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166592j(modifier, productShoppingCriteriaInput, ak2Var, z14, z15, c45081n, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m166598p(Function1 function1, InterfaceC45078k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m166599q(Modifier modifier, ProductShoppingCriteriaInput productShoppingCriteriaInput, ak2 ak2Var, boolean z14, boolean z15, String str, boolean z16, boolean z17, zl2 zl2Var, PackageSearchFormPaddings packageSearchFormPaddings, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m166591i(modifier, productShoppingCriteriaInput, ak2Var, z14, z15, str, z16, z17, zl2Var, packageSearchFormPaddings, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m166600r(Modifier modifier, final PackagesSearchFormUIState c45081n, final Function1<? super InterfaceC45079l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1940826692);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c45081n) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1940826692, i16, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchFormInternal (PackagesSearchForm.kt:172)");
            }
            C53081x.m166639H(modifier3, c45081n, function1, interfaceC3048aMo12172C, i16 & 1022);
            switch (e.f212800a[c45081n.getScreenMode().ordinal()]) {
                case 1:
                    interfaceC3048aMo12172C.mo12271u(2066731757);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 2:
                    int i18 = i16;
                    interfaceC3048aMo12172C.mo12271u(2066733876);
                    C53031a1.m166562d(c45081n, EnumC45072e.f181036d, C41554d.m130954e(c45081n.getPackageTypesSection().m142212d()), function1, c45081n.getUseSearchLocationBFF(), c45081n.getPageLocation(), interfaceC3048aMo12172C, ((i18 >> 3) & 14) | 48 | ((i18 << 3) & 7168), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 3:
                    interfaceC3048aMo12172C.mo12271u(2066747321);
                    int i19 = i16;
                    C53031a1.m166562d(c45081n, EnumC45072e.f181037e, C41554d.m130954e(c45081n.getPackageTypesSection().m142212d()), function1, c45081n.getUseSearchLocationBFF(), c45081n.getPageLocation(), interfaceC3048aMo12172C, ((i19 << 3) & 7168) | ((i19 >> 3) & 14) | 48, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 4:
                    interfaceC3048aMo12172C.mo12271u(2066760001);
                    C53041e.m166574d(c45081n.getDatePicker(), function1, interfaceC3048aMo12172C, (i16 >> 3) & 112);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 5:
                    interfaceC3048aMo12172C.mo12271u(2066763500);
                    C53080w0.m166624h(c45081n.getTravelerSelector(), function1, interfaceC3048aMo12172C, (i16 >> 3) & 112);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                case 6:
                    interfaceC3048aMo12172C.mo12271u(2066767629);
                    C53064o0.m166613d(c45081n.getPartialStay(), function1, interfaceC3048aMo12172C, (i16 >> 3) & 112);
                    interfaceC3048aMo12172C.mo12262r();
                    break;
                default:
                    interfaceC3048aMo12172C.mo12271u(2066731303);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53048g0.m166601s(modifier2, c45081n, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m166601s(Modifier modifier, PackagesSearchFormUIState c45081n, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166600r(modifier, c45081n, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
