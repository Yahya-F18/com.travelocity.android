package com.onetrust.otpublishers.headless.p157UI.extensions;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"com/onetrust/otpublishers/headless/UI/extensions/StringKt$convertLinkToClickable$clickable$1", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "view", "", "onClick", "(Landroid/view/View;)V", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.extensions.e */
/* loaded from: classes11.dex */
public final class C19719e extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ Context f65775d;

    /* renamed from: e */
    public final /* synthetic */ URLSpan f65776e;

    public C19719e(Context context, URLSpan uRLSpan) {
        this.f65775d = context;
        this.f65776e = uRLSpan;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C19598b.m55451q(this.f65775d, this.f65776e.getURL());
    }
}
