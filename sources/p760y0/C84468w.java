package p760y0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotStateList.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\u0002\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"", PhoneLaunchActivity.TAG, "()Ljava/lang/Void;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "size", "", "g", "(II)V", "e", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "sync", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.w */
/* loaded from: classes.dex */
public final class C84468w {

    /* renamed from: a */
    @NotNull
    public static final Object f348086a = new Object();

    /* renamed from: e */
    public static final Void m265910e() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    /* renamed from: f */
    public static final Void m265911f() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    /* renamed from: g */
    public static final void m265912g(int i14, int i15) {
        if (i14 < 0 || i14 >= i15) {
            throw new IndexOutOfBoundsException("index (" + i14 + ") is out of bound of [0, " + i15 + ')');
        }
    }
}
