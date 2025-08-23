package androidx.compose.foundation.text.selection;

import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p724x1.C81400d;

/* compiled from: Selectable.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001f\u0010\u001dJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0016H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H&¢\u0006\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006)À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/o;", "", "Landroidx/compose/foundation/text/selection/e0;", "builder", "", "k", "(Landroidx/compose/foundation/text/selection/e0;)V", "Landroidx/compose/foundation/text/selection/q;", "j", "()Landroidx/compose/foundation/text/selection/q;", "selection", "", "isStartHandle", "Ld1/g;", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/text/selection/q;Z)J", "Landroidx/compose/ui/layout/w;", "r", "()Landroidx/compose/ui/layout/w;", "Lx1/d;", "getText", "()Lx1/d;", "", "offset", "Ld1/i;", "e", "(I)Ld1/i;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Lx1/t0;", "l", "(I)J", "g", "()I", "", "i", "()J", "selectableId", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.o */
/* loaded from: classes.dex */
public interface InterfaceC2620o {
    /* renamed from: a */
    float mo10166a(int offset);

    /* renamed from: c */
    float mo10168c(int offset);

    @NotNull
    /* renamed from: e */
    C21063i mo10169e(int offset);

    /* renamed from: f */
    long mo10170f(@NotNull Selection selection, boolean isStartHandle);

    /* renamed from: g */
    int mo10171g();

    @NotNull
    C81400d getText();

    /* renamed from: h */
    float mo10172h(int offset);

    /* renamed from: i */
    long mo10173i();

    /* renamed from: j */
    Selection mo10174j();

    /* renamed from: k */
    void mo10175k(@NotNull C2601e0 builder);

    /* renamed from: l */
    long mo10176l(int offset);

    /* renamed from: r */
    InterfaceC3348w mo10177r();
}
