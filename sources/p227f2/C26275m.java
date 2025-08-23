package p227f2;

import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p724x1.AbstractC81410i;
import p724x1.InterfaceC81412j;

/* compiled from: URLSpanCache.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lf2/m;", "Landroid/text/style/ClickableSpan;", "Lx1/i;", "link", "<init>", "(Lx1/i;)V", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "d", "Lx1/i;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f2.m */
/* loaded from: classes.dex */
public final class C26275m extends ClickableSpan {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC81410i link;

    public C26275m(@NotNull AbstractC81410i abstractC81410i) {
        this.link = abstractC81410i;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        InterfaceC81412j linkInteractionListener = this.link.getLinkInteractionListener();
        if (linkInteractionListener != null) {
            linkInteractionListener.mo245856a(this.link);
        }
    }
}
