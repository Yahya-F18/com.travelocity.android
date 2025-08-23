package androidx.compose.foundation.text.selection;

import androidx.collection.AbstractC1781u;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectionLayout.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\b`\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u0014\u0010(\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010+\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006,À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/d0;", "", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/selection/p;", "", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "other", "", "e", "(Landroidx/compose/foundation/text/selection/d0;)Z", "Landroidx/compose/foundation/text/selection/q;", "selection", "Landroidx/collection/u;", "l", "(Landroidx/compose/foundation/text/selection/q;)Landroidx/collection/u;", "", "getSize", "()I", "size", "h", "startSlot", "j", "endSlot", "Landroidx/compose/foundation/text/selection/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/foundation/text/selection/e;", "crossStatus", "g", "()Landroidx/compose/foundation/text/selection/p;", "startInfo", PhoneLaunchActivity.TAG, "endInfo", "b", "currentInfo", "i", "firstInfo", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "isStartHandle", "d", "()Landroidx/compose/foundation/text/selection/q;", "previousSelection", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.d0 */
/* loaded from: classes.dex */
public interface InterfaceC2599d0 {
    /* renamed from: a */
    boolean mo9991a();

    @NotNull
    /* renamed from: b */
    C2622p mo9992b();

    @NotNull
    /* renamed from: c */
    EnumC2600e mo9993c();

    /* renamed from: d */
    Selection mo9994d();

    /* renamed from: e */
    boolean mo9995e(InterfaceC2599d0 other);

    @NotNull
    /* renamed from: f */
    C2622p mo9996f();

    @NotNull
    /* renamed from: g */
    C2622p mo9997g();

    int getSize();

    /* renamed from: h */
    int mo9998h();

    @NotNull
    /* renamed from: i */
    C2622p mo9999i();

    /* renamed from: j */
    int mo10000j();

    /* renamed from: k */
    void mo10001k(@NotNull Function1<? super C2622p, Unit> block);

    @NotNull
    /* renamed from: l */
    AbstractC1781u<Selection> mo10002l(@NotNull Selection selection);
}
