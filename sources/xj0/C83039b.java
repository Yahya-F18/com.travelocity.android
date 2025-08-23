package xj0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.PinConfig;
import com.p063eg.android.core.template.models.TemplateResponse;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import wj0.InterfaceC79566a;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: RemoteTemplateDataSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JN\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxj0/b;", "", "Lwj0/a;", "templateApi", "<init>", "(Lwj0/a;)V", "Lxj0/a;", "cachePolicy", "", "templateId", "egPlatformUrl", "", "additionalHeaders", "Lretrofit2/Response;", "Lcom/eg/android/core/template/models/TemplateResponse;", "b", "(Lxj0/a;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwj0/a;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xj0.b */
/* loaded from: classes17.dex */
public final class C83039b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79566a templateApi;

    /* compiled from: RemoteTemplateDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lretrofit2/Response;", "Lcom/eg/android/core/template/models/TemplateResponse;", "<anonymous>", "(Lxv3/o0;)Lretrofit2/Response;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.template.datasources.RemoteTemplateDataSource$fetch$2", m123675f = "RemoteTemplateDataSource.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: xj0.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Response<TemplateResponse>>, Object> {

        /* renamed from: d */
        public int f342679d;

        /* renamed from: f */
        public final /* synthetic */ String f342681f;

        /* renamed from: g */
        public final /* synthetic */ String f342682g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, String> f342683h;

        /* renamed from: i */
        public final /* synthetic */ EnumC83038a f342684i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Map<String, String> map, EnumC83038a enumC83038a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f342681f = str;
            this.f342682g = str2;
            this.f342683h = map;
            this.f342684i = enumC83038a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C83039b.this.new a(this.f342681f, this.f342682g, this.f342683h, this.f342684i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f342679d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            InterfaceC79566a interfaceC79566a = C83039b.this.templateApi;
            String str = this.f342681f;
            String str2 = this.f342682g;
            String str3 = this.f342684i == EnumC83038a.f342674d ? null : "no-cache";
            Map<String, String> map = this.f342683h;
            this.f342679d = 1;
            Object objM250742a = interfaceC79566a.m250742a(str, str2, str3, map, this);
            return objM250742a == objM68194g ? objM68194g : objM250742a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Response<TemplateResponse>> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C83039b(@NotNull InterfaceC79566a templateApi) {
        Intrinsics.checkNotNullParameter(templateApi, "templateApi");
        this.templateApi = templateApi;
    }

    /* renamed from: b */
    public final Object m262176b(@NotNull EnumC83038a enumC83038a, String str, String str2, Map<String, String> map, @NotNull Continuation<? super Response<TemplateResponse>> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new a(str, str2, map, enumC83038a, null), continuation);
    }
}
