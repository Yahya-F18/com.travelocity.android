package p340j9;

import android.graphics.drawable.Drawable;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p283h9.EnumC31553d;

/* compiled from: FetchResult.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0011\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lj9/f;", "Lj9/g;", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "", "isSampled", "Lh9/d;", "dataSource", "<init>", "(Landroid/graphics/drawable/Drawable;ZLh9/d;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/graphics/drawable/Drawable;", "b", "()Landroid/graphics/drawable/Drawable;", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Lh9/d;", "()Lh9/d;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j9.f */
/* loaded from: classes12.dex */
public final class C36275f extends AbstractC36276g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Drawable drawable;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isSampled;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC31553d dataSource;

    public C36275f(@NotNull Drawable drawable, boolean z14, @NotNull EnumC31553d enumC31553d) {
        super(null);
        this.drawable = drawable;
        this.isSampled = z14;
        this.dataSource = enumC31553d;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC31553d getDataSource() {
        return this.dataSource;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Drawable getDrawable() {
        return this.drawable;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsSampled() {
        return this.isSampled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C36275f)) {
            return false;
        }
        C36275f c36275f = (C36275f) other;
        return Intrinsics.m123810e(this.drawable, c36275f.drawable) && this.isSampled == c36275f.isSampled && this.dataSource == c36275f.dataSource;
    }

    public int hashCode() {
        return (((this.drawable.hashCode() * 31) + Boolean.hashCode(this.isSampled)) * 31) + this.dataSource.hashCode();
    }
}
