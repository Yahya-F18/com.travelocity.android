package p421m1;

import android.view.MotionEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;

/* compiled from: MotionEventAdapter.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Lm1/i;", "", "<init>", "()V", "Landroid/view/MotionEvent;", "motionEvent", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/MotionEvent;I)J", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.i */
/* loaded from: classes.dex */
public final class C45860i {

    /* renamed from: a */
    @NotNull
    public static final C45860i f184186a = new C45860i();

    /* renamed from: a */
    public final long m144440a(@NotNull MotionEvent motionEvent, int index) {
        return C21062h.m61909a(motionEvent.getRawX(index), motionEvent.getRawY(index));
    }
}
