package p227f2;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p724x1.AbstractC81410i;
import p724x1.C81400d;
import p724x1.UrlAnnotation;

/* compiled from: URLSpanCache.android.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R&\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R&\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u0004\u0012\u00020\u00170\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0019"}, m122960d2 = {"Lf2/w;", "", "<init>", "()V", "Lx1/y0;", "urlAnnotation", "Landroid/text/style/URLSpan;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/y0;)Landroid/text/style/URLSpan;", "Lx1/d$c;", "Lx1/i$b;", "urlRange", "b", "(Lx1/d$c;)Landroid/text/style/URLSpan;", "Lx1/i;", "linkRange", "Landroid/text/style/ClickableSpan;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d$c;)Landroid/text/style/ClickableSpan;", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "spansByAnnotation", "urlSpansByAnnotation", "Lf2/m;", "linkSpansWithListenerByAnnotation", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f2.w */
/* loaded from: classes.dex */
public final class C26285w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WeakHashMap<UrlAnnotation, URLSpan> spansByAnnotation = new WeakHashMap<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final WeakHashMap<C81400d.Range<AbstractC81410i.b>, URLSpan> urlSpansByAnnotation = new WeakHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final WeakHashMap<C81400d.Range<AbstractC81410i>, C26275m> linkSpansWithListenerByAnnotation = new WeakHashMap<>();

    /* renamed from: a */
    public final ClickableSpan m78025a(@NotNull C81400d.Range<AbstractC81410i> linkRange) {
        WeakHashMap<C81400d.Range<AbstractC81410i>, C26275m> weakHashMap = this.linkSpansWithListenerByAnnotation;
        C26275m c26275m = weakHashMap.get(linkRange);
        if (c26275m == null) {
            c26275m = new C26275m(linkRange.m257467g());
            weakHashMap.put(linkRange, c26275m);
        }
        return c26275m;
    }

    @NotNull
    /* renamed from: b */
    public final URLSpan m78026b(@NotNull C81400d.Range<AbstractC81410i.b> urlRange) {
        WeakHashMap<C81400d.Range<AbstractC81410i.b>, URLSpan> weakHashMap = this.urlSpansByAnnotation;
        URLSpan uRLSpan = weakHashMap.get(urlRange);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(urlRange.m257467g().getUrl());
            weakHashMap.put(urlRange, uRLSpan);
        }
        return uRLSpan;
    }

    @NotNull
    /* renamed from: c */
    public final URLSpan m78027c(@NotNull UrlAnnotation urlAnnotation) {
        WeakHashMap<UrlAnnotation, URLSpan> weakHashMap = this.spansByAnnotation;
        URLSpan uRLSpan = weakHashMap.get(urlAnnotation);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(urlAnnotation.getUrl());
            weakHashMap.put(urlAnnotation, uRLSpan);
        }
        return uRLSpan;
    }
}
