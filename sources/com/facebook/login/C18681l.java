package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import com.expedia.cars.utils.ReqResponseLog;
import com.facebook.login.LoginClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oi3.AbstractServiceConnectionC57557e0;
import org.jetbrains.annotations.NotNull;

/* compiled from: GetTokenClient.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/facebook/login/l;", "Loi3/e0;", "Landroid/content/Context;", "context", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "<init>", "(Landroid/content/Context;Lcom/facebook/login/LoginClient$Request;)V", "Landroid/os/Bundle;", "data", "", "e", "(Landroid/os/Bundle;)V", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.login.l */
/* loaded from: classes9.dex */
public final class C18681l extends AbstractServiceConnectionC57557e0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18681l(@NotNull Context context, @NotNull LoginClient.Request request) {
        super(context, 65536, 65537, 20121101, request.getApplicationId(), request.getNonce());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // oi3.AbstractServiceConnectionC57557e0
    /* renamed from: e */
    public void mo49221e(@NotNull Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
