package com.expedia.bookings.universallogin;

import android.content.Context;
import com.expedia.risk.trustwidget.model.client.ClientCallback;
import com.expedia.risk.trustwidget.model.client.ClientConfig;
import d23.InterfaceC21205g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginTrustWidgetProvider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R2\u0010\u000b\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginTrustWidgetProvider;", "Ld23/g;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "cachedPayloadResolver", "Lkotlin/Function3;", "Lcom/expedia/risk/trustwidget/model/client/ClientConfig;", "Lcom/expedia/risk/trustwidget/model/client/ClientCallback;", "", "asyncPayloadResolver", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/Function1;", "success", "getPayloadAsynchronously", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function3;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginTrustWidgetProvider implements InterfaceC21205g {
    public static final int $stable = 8;

    @NotNull
    private final Function3<ClientConfig, Context, ClientCallback<String>, Unit> asyncPayloadResolver;

    @NotNull
    private final Function0<String> cachedPayloadResolver;

    @NotNull
    private final Context context;

    /* JADX WARN: Multi-variable type inference failed */
    public UniversalLoginTrustWidgetProvider(@NotNull Context context, @NotNull Function0<String> cachedPayloadResolver, @NotNull Function3<? super ClientConfig, ? super Context, ? super ClientCallback<String>, Unit> asyncPayloadResolver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cachedPayloadResolver, "cachedPayloadResolver");
        Intrinsics.checkNotNullParameter(asyncPayloadResolver, "asyncPayloadResolver");
        this.context = context;
        this.cachedPayloadResolver = cachedPayloadResolver;
        this.asyncPayloadResolver = asyncPayloadResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPayloadAsynchronously$lambda$2$lambda$1(Function1 function1, String str) {
        Intrinsics.m123812g(str);
        function1.invoke(str);
    }

    @Override // d23.InterfaceC21205g
    public void getPayloadAsynchronously(@NotNull final Function1<? super String, Unit> success) {
        Intrinsics.checkNotNullParameter(success, "success");
        String strInvoke = this.cachedPayloadResolver.invoke();
        if (strInvoke != null) {
            success.invoke(strInvoke);
        } else {
            this.asyncPayloadResolver.invoke(new ClientConfig("Mobile,Android,AtoShield", "LOGIN", null), this.context, new ClientCallback() { // from class: com.expedia.bookings.universallogin.d
                @Override // com.expedia.risk.trustwidget.model.client.ClientCallback
                public final void call(Object obj) {
                    UniversalLoginTrustWidgetProvider.getPayloadAsynchronously$lambda$2$lambda$1(success, (String) obj);
                }
            });
        }
    }
}
