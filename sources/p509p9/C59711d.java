package p509p9;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p509p9.AbstractC59710c;

/* compiled from: DisplaySizeResolver.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m122960d2 = {"Lp9/d;", "Lp9/j;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lp9/i;", "size", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Landroid/content/Context;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p9.d */
/* loaded from: classes12.dex */
public final class C59711d implements InterfaceC59717j {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C59711d(@NotNull Context context) {
        this.context = context;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C59711d) && Intrinsics.m123810e(this.context, ((C59711d) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // p509p9.InterfaceC59717j
    public Object size(@NotNull Continuation<? super Size> continuation) {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        AbstractC59710c.a aVarM186672a = C59708a.m186672a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new Size(aVarM186672a, aVarM186672a);
    }
}
