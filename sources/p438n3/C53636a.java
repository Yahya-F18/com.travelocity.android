package p438n3;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: AccessibilityClickableSpanCompat.java */
/* renamed from: n3.a */
/* loaded from: classes.dex */
public final class C53636a extends ClickableSpan {

    /* renamed from: d */
    public final int f214852d;

    /* renamed from: e */
    public final C53645j f214853e;

    /* renamed from: f */
    public final int f214854f;

    public C53636a(int i14, @NonNull C53645j c53645j, int i15) {
        this.f214852d = i14;
        this.f214853e = c53645j;
        this.f214854f = i15;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f214852d);
        this.f214853e.m168170X(this.f214854f, bundle);
    }
}
