package p050c1;

import android.view.DragEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;

/* compiled from: DragAndDrop.android.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0004*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lc1/b;", "Landroid/view/DragEvent;", "b", "(Lc1/b;)Landroid/view/DragEvent;", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)J", "positionInRoot", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c1.i */
/* loaded from: classes.dex */
public final class C7336i {
    /* renamed from: a */
    public static final long m30906a(@NotNull C7329b c7329b) {
        return C21062h.m61909a(c7329b.getDragEvent().getX(), c7329b.getDragEvent().getY());
    }

    @NotNull
    /* renamed from: b */
    public static final DragEvent m30907b(@NotNull C7329b c7329b) {
        return c7329b.getDragEvent();
    }
}
