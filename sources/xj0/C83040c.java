package xj0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import com.p063eg.android.core.template.models.ErrorType;
import com.p063eg.android.core.template.models.TemplateResponse;
import com.p063eg.android.core.template.models.TemplateState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;
import zj0.InterfaceC87883b;

/* compiled from: StaticTemplateDataSource.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxj0/c;", "", "Lzj0/b;", "templateJSONParser", "Lcom/google/gson/e;", "gson", "<init>", "(Lzj0/b;Lcom/google/gson/e;)V", "", "fallbackTemplate", "Lcom/eg/android/core/template/models/TemplateState;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jsonFileName", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzj0/b;", "b", "Lcom/google/gson/e;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xj0.c */
/* loaded from: classes17.dex */
public final class C83040c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC87883b templateJSONParser;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C19427e gson;

    /* compiled from: StaticTemplateDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.android.core.template.datasources.StaticTemplateDataSource", m123675f = "StaticTemplateDataSource.kt", m123676l = {Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "fetch")
    /* renamed from: xj0.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f342687d;

        /* renamed from: f */
        public int f342689f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f342687d = obj;
            this.f342689f |= Integer.MIN_VALUE;
            return C83040c.this.m262179c(0, this);
        }
    }

    /* compiled from: StaticTemplateDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/eg/android/core/template/models/TemplateState;", "<anonymous>", "(Lxv3/o0;)Lcom/eg/android/core/template/models/TemplateState;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.template.datasources.StaticTemplateDataSource$parseBundledJSON$2", m123675f = "StaticTemplateDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xj0.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super TemplateState>, Object> {

        /* renamed from: d */
        public int f342690d;

        /* renamed from: f */
        public final /* synthetic */ int f342692f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f342692f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C83040c.this.new b(this.f342692f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f342690d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                String strMo276436a = C83040c.this.templateJSONParser.mo276436a(this.f342692f);
                if (strMo276436a == null) {
                    return new TemplateState.Error(ErrorType.FILE_NOT_FOUND, null, null, 0, null, 30, null);
                }
                TemplateResponse templateResponse = (TemplateResponse) C83040c.this.gson.m53906l(strMo276436a, TemplateResponse.class);
                return templateResponse != null ? new TemplateState.Loaded(templateResponse) : new TemplateState.Error(null, null, null, 0, null, 31, null);
            } catch (Exception e14) {
                return new TemplateState.Error(ErrorType.DECODING_ERROR, e14.getCause(), null, 0, null, 28, null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super TemplateState> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C83040c(@NotNull InterfaceC87883b templateJSONParser, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(templateJSONParser, "templateJSONParser");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.templateJSONParser = templateJSONParser;
        this.gson = gson;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m262179c(int r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.p063eg.android.core.template.models.TemplateState> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof xj0.C83040c.a
            if (r0 == 0) goto L13
            r0 = r6
            xj0.c$a r0 = (xj0.C83040c.a) r0
            int r1 = r0.f342689f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f342689f = r1
            goto L18
        L13:
            xj0.c$a r0 = new xj0.c$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f342687d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f342689f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L3d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            r0.f342689f = r3
            java.lang.Object r6 = r4.m262180d(r5, r0)
            if (r6 != r1) goto L3d
            return r1
        L3d:
            com.eg.android.core.template.models.TemplateState r6 = (com.p063eg.android.core.template.models.TemplateState) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: xj0.C83040c.m262179c(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public final Object m262180d(int i14, Continuation<? super TemplateState> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new b(i14, null), continuation);
    }
}
