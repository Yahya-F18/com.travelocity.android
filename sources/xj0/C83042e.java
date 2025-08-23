package xj0;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.PinConfig;
import com.p063eg.android.core.template.datasources.TemplateResponseErrorException;
import com.p063eg.android.core.template.models.ErrorType;
import com.p063eg.android.core.template.models.TemplateRequestInput;
import com.p063eg.android.core.template.models.TemplateState;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateRepository.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0018\u001a\u00020\u0017*\b\u0012\u0004\u0012\u00020\u00100\u00132\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lxj0/e;", "Lxj0/d;", "Lxj0/c;", "staticTemplateDataSource", "Lxj0/b;", "remoteTemplateDataSource", "<init>", "(Lxj0/c;Lxj0/b;)V", "Lxj0/a;", "cachePolicy", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "templateRequestInput", "", "", "additionalHeaders", "Law3/i;", "Lcom/eg/android/core/template/models/TemplateState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxj0/a;Lcom/eg/android/core/template/models/TemplateRequestInput;Ljava/util/Map;)Law3/i;", "Law3/j;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ex", "", "e", "(Law3/j;Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxj0/c;", "b", "Lxj0/b;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xj0.e */
/* loaded from: classes17.dex */
public final class C83042e implements InterfaceC83041d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C83040c staticTemplateDataSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C83039b remoteTemplateDataSource;

    /* compiled from: TemplateRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lcom/eg/android/core/template/models/TemplateState;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.template.datasources.TemplateRepository$fetch$1", m123675f = "TemplateRepository.kt", m123676l = {Constants.MAX_NUMBER_OF_DAYS_SELECTED, 30, PinConfig.BITMAP_LENGTH_DP, 48, 48, 51}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: xj0.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super TemplateState>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f342695d;

        /* renamed from: e */
        public int f342696e;

        /* renamed from: f */
        public /* synthetic */ Object f342697f;

        /* renamed from: h */
        public final /* synthetic */ EnumC83038a f342699h;

        /* renamed from: i */
        public final /* synthetic */ TemplateRequestInput f342700i;

        /* renamed from: j */
        public final /* synthetic */ Map<String, String> f342701j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EnumC83038a enumC83038a, TemplateRequestInput templateRequestInput, Map<String, String> map, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f342699h = enumC83038a;
            this.f342700i = templateRequestInput;
            this.f342701j = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C83042e.this.new a(this.f342699h, this.f342700i, this.f342701j, continuation);
            aVar.f342697f = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super TemplateState> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:61:0x010f, code lost:
        
            if (r0.emit(r13, r11) != r1) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x011f, code lost:
        
            if (r12.m262186e(r0, r13, r11) == r1) goto L65;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0085 A[Catch: Exception -> 0x00ae, PHI: r5 r11 r13
  0x0085: PHI (r5v5 aw3.j) = (r5v3 aw3.j), (r5v7 aw3.j) binds: [B:25:0x0081, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r11v6 xj0.e$a) = (r11v5 xj0.e$a), (r11v7 xj0.e$a) binds: [B:25:0x0081, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r13v15 java.lang.Object) = (r13v14 java.lang.Object), (r13v0 java.lang.Object) binds: [B:25:0x0081, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x00ae, blocks: (B:27:0x0085, B:32:0x0092, B:34:0x009a, B:39:0x00b1, B:40:0x00b8, B:41:0x00b9, B:43:0x00c1, B:47:0x00ca, B:48:0x00d1, B:24:0x007d), top: B:68:0x007d }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0092 A[Catch: Exception -> 0x00ae, TryCatch #0 {Exception -> 0x00ae, blocks: (B:27:0x0085, B:32:0x0092, B:34:0x009a, B:39:0x00b1, B:40:0x00b8, B:41:0x00b9, B:43:0x00c1, B:47:0x00ca, B:48:0x00d1, B:24:0x007d), top: B:68:0x007d }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00b9 A[Catch: Exception -> 0x00ae, TryCatch #0 {Exception -> 0x00ae, blocks: (B:27:0x0085, B:32:0x0092, B:34:0x009a, B:39:0x00b1, B:40:0x00b8, B:41:0x00b9, B:43:0x00c1, B:47:0x00ca, B:48:0x00d1, B:24:0x007d), top: B:68:0x007d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws com.p063eg.android.core.template.datasources.InvalidTemplateDataException, com.p063eg.android.core.template.datasources.TemplateResponseErrorException {
            /*
                Method dump skipped, instructions count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: xj0.C83042e.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C83042e(@NotNull C83040c staticTemplateDataSource, @NotNull C83039b remoteTemplateDataSource) {
        Intrinsics.checkNotNullParameter(staticTemplateDataSource, "staticTemplateDataSource");
        Intrinsics.checkNotNullParameter(remoteTemplateDataSource, "remoteTemplateDataSource");
        this.staticTemplateDataSource = staticTemplateDataSource;
        this.remoteTemplateDataSource = remoteTemplateDataSource;
    }

    @Override // xj0.InterfaceC83041d
    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<TemplateState> mo262181a(@NotNull EnumC83038a cachePolicy, @NotNull TemplateRequestInput templateRequestInput, Map<String, String> additionalHeaders) {
        Intrinsics.checkNotNullParameter(cachePolicy, "cachePolicy");
        Intrinsics.checkNotNullParameter(templateRequestInput, "templateRequestInput");
        return C5608k.m25659J(new a(cachePolicy, templateRequestInput, additionalHeaders, null));
    }

    /* renamed from: e */
    public final Object m262186e(InterfaceC5606j<? super TemplateState> interfaceC5606j, Exception exc, Continuation<? super Unit> continuation) {
        if (!(exc instanceof TemplateResponseErrorException)) {
            Object objEmit = interfaceC5606j.emit(new TemplateState.Error(ErrorType.GENERIC, exc, null, 0, null, 28, null), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        ErrorType errorType = ErrorType.NETWORK;
        TemplateResponseErrorException templateResponseErrorException = (TemplateResponseErrorException) exc;
        String errorBody = templateResponseErrorException.getErrorBody();
        int i14 = templateResponseErrorException.getCom.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE java.lang.String();
        String message = exc.getMessage();
        if (message == null) {
            message = "";
        }
        Object objEmit2 = interfaceC5606j.emit(new TemplateState.Error(errorType, templateResponseErrorException, errorBody, i14, message), continuation);
        return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
    }
}
