package p469o9;

import android.graphics.drawable.Drawable;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageResult.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lo9/f;", "Lo9/j;", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "Lo9/i;", ReqResponseLog.KEY_REQUEST, "", "throwable", "<init>", "(Landroid/graphics/drawable/Drawable;Lo9/i;Ljava/lang/Throwable;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "b", "Lo9/i;", "()Lo9/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o9.f */
/* loaded from: classes12.dex */
public final class C57175f extends AbstractC57179j {

    /* renamed from: a, reason: from kotlin metadata */
    public final Drawable drawable;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57178i request;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Throwable throwable;

    public C57175f(Drawable drawable, @NotNull C57178i c57178i, @NotNull Throwable th4) {
        super(null);
        this.drawable = drawable;
        this.request = c57178i;
        this.throwable = th4;
    }

    @Override // p469o9.AbstractC57179j
    /* renamed from: a, reason: from getter */
    public Drawable getDrawable() {
        return this.drawable;
    }

    @Override // p469o9.AbstractC57179j
    @NotNull
    /* renamed from: b, reason: from getter */
    public C57178i getRequest() {
        return this.request;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C57175f)) {
            return false;
        }
        C57175f c57175f = (C57175f) other;
        return Intrinsics.m123810e(getDrawable(), c57175f.getDrawable()) && Intrinsics.m123810e(getRequest(), c57175f.getRequest()) && Intrinsics.m123810e(this.throwable, c57175f.throwable);
    }

    public int hashCode() {
        Drawable drawable = getDrawable();
        return ((((drawable != null ? drawable.hashCode() : 0) * 31) + getRequest().hashCode()) * 31) + this.throwable.hashCode();
    }
}
