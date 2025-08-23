package com.onetrust.otpublishers.headless.p157UI.Helper;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;

/* renamed from: com.onetrust.otpublishers.headless.UI.Helper.i */
/* loaded from: classes11.dex */
public class C19637i extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ Context f65230d;

    /* renamed from: e */
    public final /* synthetic */ URLSpan f65231e;

    public C19637i(C19638j c19638j, Context context, URLSpan uRLSpan) {
        this.f65230d = context;
        this.f65231e = uRLSpan;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        C19598b.m55451q(this.f65230d, this.f65231e.getURL());
    }
}
