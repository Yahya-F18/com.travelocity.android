package p227f2;

import android.graphics.Typeface;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidParagraphIntrinsics.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lf2/v;", "", "Ln0/d3;", "resolveResult", "next", "<init>", "(Ln0/d3;Lf2/v;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/d3;", "b", "Lf2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "getInitial", "()Ljava/lang/Object;", "initial", "Landroid/graphics/Typeface;", "()Landroid/graphics/Typeface;", "typeface", "", "()Z", "isStaleResolvedFont", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f2.v */
/* loaded from: classes.dex */
public final class C26284v {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Object> resolveResult;

    /* renamed from: b, reason: from kotlin metadata */
    public final C26284v next;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object initial;

    public C26284v(@NotNull InterfaceC53426d3<? extends Object> interfaceC53426d3, C26284v c26284v) {
        this.resolveResult = interfaceC53426d3;
        this.next = c26284v;
        this.initial = interfaceC53426d3.getValue();
    }

    @NotNull
    /* renamed from: a */
    public final Typeface m78023a() {
        Object obj = this.initial;
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }

    /* renamed from: b */
    public final boolean m78024b() {
        if (this.resolveResult.getValue() != this.initial) {
            return true;
        }
        C26284v c26284v = this.next;
        return c26284v != null && c26284v.m78024b();
    }
}
