package com.expedia.account.extensions;

import android.view.View;
import com.expedia.account.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: ViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroid/view/View;", "Lws3/x;", "", "observer", "subscribeOnClick", "(Landroid/view/View;Lws3/x;)V", "AccountLib_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ViewExtensionsKt {
    public static final void subscribeOnClick(@NotNull View view, @NotNull final InterfaceC80856x<Unit> observer) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        view.setOnClickListener(new View.OnClickListener() { // from class: f53.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewExtensionsKt.subscribeOnClick$lambda$0(observer, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeOnClick$lambda$0(InterfaceC80856x interfaceC80856x, View view) {
        interfaceC80856x.onNext(Unit.f159932a);
    }
}
