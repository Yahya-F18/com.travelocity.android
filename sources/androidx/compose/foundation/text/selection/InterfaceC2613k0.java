package androidx.compose.foundation.text.selection;

import androidx.collection.AbstractC1781u;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectionRegistrar.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018JB\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b \u0010\u000eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006&À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/k0;", "", "Landroidx/compose/foundation/text/selection/o;", "selectable", "h", "(Landroidx/compose/foundation/text/selection/o;)Landroidx/compose/foundation/text/selection/o;", "", "b", "(Landroidx/compose/foundation/text/selection/o;)V", "", "e", "()J", "selectableId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "Ld1/g;", "startPosition", "Landroidx/compose/foundation/text/selection/w;", "adjustment", "", "isInTouchMode", "i", "(Landroidx/compose/ui/layout/w;JLandroidx/compose/foundation/text/selection/w;Z)V", "newPosition", "previousPosition", "isStartHandle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/w;JJZLandroidx/compose/foundation/text/selection/w;Z)Z", "d", "()V", "g", "Landroidx/collection/u;", "Landroidx/compose/foundation/text/selection/q;", PhoneLaunchActivity.TAG, "()Landroidx/collection/u;", "subselections", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.k0 */
/* loaded from: classes.dex */
public interface InterfaceC2613k0 {
    /* renamed from: a */
    void mo10157a(long selectableId);

    /* renamed from: b */
    void mo10158b(@NotNull InterfaceC2620o selectable);

    /* renamed from: c */
    boolean mo10159c(@NotNull InterfaceC3348w layoutCoordinates, long newPosition, long previousPosition, boolean isStartHandle, @NotNull InterfaceC2636w adjustment, boolean isInTouchMode);

    /* renamed from: d */
    void mo10160d();

    /* renamed from: e */
    long mo10161e();

    @NotNull
    /* renamed from: f */
    AbstractC1781u<Selection> mo10162f();

    /* renamed from: g */
    void mo10163g(long selectableId);

    @NotNull
    /* renamed from: h */
    InterfaceC2620o mo10164h(@NotNull InterfaceC2620o selectable);

    /* renamed from: i */
    void mo10165i(@NotNull InterfaceC3348w layoutCoordinates, long startPosition, @NotNull InterfaceC2636w adjustment, boolean isInTouchMode);
}
