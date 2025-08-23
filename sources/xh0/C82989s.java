package xh0;

import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewTarget.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxh0/s;", "", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "viewRef", "Lxh0/p;", "node", "<init>", "(Ljava/lang/ref/WeakReference;Lxh0/p;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/ref/WeakReference;", "b", "()Ljava/lang/ref/WeakReference;", "Lxh0/p;", "()Lxh0/p;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xh0.s */
/* loaded from: classes17.dex */
public final class C82989s {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<View> viewRef;

    /* JADX WARN: Multi-variable type inference failed */
    public C82989s() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final C82986p m261966a() {
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final WeakReference<View> m261967b() {
        return this.viewRef;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C82989s)) {
            return false;
        }
        C82989s c82989s = (C82989s) other;
        if (!Intrinsics.m123810e(this.viewRef.get(), c82989s.viewRef.get())) {
            return false;
        }
        c82989s.getClass();
        return Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        View view = this.viewRef.get();
        return (view != null ? view.hashCode() : 0) * 31;
    }

    public C82989s(@NotNull WeakReference<View> viewRef, C82986p c82986p) {
        Intrinsics.checkNotNullParameter(viewRef, "viewRef");
        this.viewRef = viewRef;
    }

    public /* synthetic */ C82989s(WeakReference weakReference, C82986p c82986p, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new WeakReference(null) : weakReference, (i14 & 2) != 0 ? null : c82986p);
    }
}
