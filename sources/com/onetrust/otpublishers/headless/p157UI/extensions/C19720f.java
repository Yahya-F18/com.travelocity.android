package com.onetrust.otpublishers.headless.p157UI.extensions;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46013a;
import p438n3.C53645j;

@Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"com/onetrust/otpublishers/headless/UI/extensions/TextViewKt$setCustomActionDescriptionForLink$1", "Lm3/a;", "Landroid/view/View;", "host", "Ln3/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ln3/j;)V", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.extensions.f */
/* loaded from: classes11.dex */
public final class C19720f extends C46013a {

    /* renamed from: a */
    public final /* synthetic */ String f65777a;

    public C19720f(String str) {
        this.f65777a = str;
    }

    @Override // p423m3.C46013a
    public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull C53645j info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.m168175b(new C53645j.a(16, this.f65777a));
    }
}
