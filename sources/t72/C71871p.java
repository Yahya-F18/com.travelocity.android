package t72;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.risk.trustwidget.model.client.ClientCallback;
import com.expedia.risk.trustwidget.model.client.ClientConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: TrustWidgetProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R2\u0010\u000b\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt72/p;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "cachedPayloadResolver", "Lkotlin/Function3;", "Lcom/expedia/risk/trustwidget/model/client/ClientConfig;", "Lcom/expedia/risk/trustwidget/model/client/ClientCallback;", "", "asyncPayloadResolver", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "b", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function3;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t72.p */
/* loaded from: classes19.dex */
public final class C71871p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> cachedPayloadResolver;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function3<ClientConfig, Context, ClientCallback<String>, Unit> asyncPayloadResolver;

    /* compiled from: TrustWidgetProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.p$a */
    public static final class a<T> implements ClientCallback {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<String> f288144a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC84098n<? super String> interfaceC84098n) {
            this.f288144a = interfaceC84098n;
        }

        @Override // com.expedia.risk.trustwidget.model.client.ClientCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void call(String str) {
            this.f288144a.resumeWith(Result.m122974b(str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C71871p(@NotNull Context context, @NotNull Function0<String> cachedPayloadResolver, @NotNull Function3<? super ClientConfig, ? super Context, ? super ClientCallback<String>, Unit> asyncPayloadResolver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cachedPayloadResolver, "cachedPayloadResolver");
        Intrinsics.checkNotNullParameter(asyncPayloadResolver, "asyncPayloadResolver");
        this.context = context;
        this.cachedPayloadResolver = cachedPayloadResolver;
        this.asyncPayloadResolver = asyncPayloadResolver;
    }

    /* renamed from: d */
    public final Object m224294d(@NotNull Continuation<? super String> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        String str = (String) this.cachedPayloadResolver.invoke();
        if (str != null) {
            c84106p.resumeWith(Result.m122974b(str));
        } else {
            this.asyncPayloadResolver.invoke(new ClientConfig("Mobile,Android,AtoShield", "LOGIN", null), this.context, new a(c84106p));
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }
}
