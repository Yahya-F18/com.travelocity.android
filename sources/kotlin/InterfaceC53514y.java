package kotlin;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composition.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\fH&¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\u00032\u001a\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u0018H'¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0003H&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0003H&¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0003H&¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u0003H&¢\u0006\u0004\b&\u0010#J\u000f\u0010'\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010#J5\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010(2\b\u0010)\u001a\u0004\u0018\u00010\u00002\u0006\u0010+\u001a\u00020*2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H&¢\u0006\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0017\u0082\u0001\u00010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00061À\u0006\u0001"}, m122960d2 = {"Ln0/y;", "Ln0/l;", "Lkotlin/Function0;", "", "content", "h", "(Lkotlin/jvm/functions/Function2;)V", "", "", "values", "o", "(Ljava/util/Set;)V", "", "d", "(Ljava/util/Set;)Z", "block", "n", "(Lkotlin/jvm/functions/Function0;)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "r", "l", "()Z", "", "Lkotlin/Pair;", "Ln0/c1;", "references", "k", "(Ljava/util/List;)V", "Ln0/b1;", "state", "j", "(Ln0/b1;)V", "p", "()V", "i", PhoneLaunchActivity.TAG, "t", "u", "R", UrlParamsAndKeys.destinationKey, "", "groupIndex", "g", "(Ln0/y;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "q", "isComposing", "Landroidx/compose/runtime/CompositionImpl;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.y */
/* loaded from: classes.dex */
public interface InterfaceC53514y extends InterfaceC53462l {
    /* renamed from: a */
    void mo12330a(@NotNull Object value);

    /* renamed from: d */
    boolean mo12333d(@NotNull Set<? extends Object> values);

    /* renamed from: f */
    void mo12335f();

    /* renamed from: g */
    <R> R mo12336g(InterfaceC53514y to4, int groupIndex, @NotNull Function0<? extends R> block);

    /* renamed from: h */
    void mo12337h(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content);

    /* renamed from: i */
    void mo12338i();

    /* renamed from: j */
    void mo12339j(@NotNull C53414b1 state);

    /* renamed from: k */
    void mo12340k(@NotNull List<Pair<C53419c1, C53419c1>> references);

    /* renamed from: l */
    boolean mo12341l();

    /* renamed from: n */
    void mo12343n(@NotNull Function0<Unit> block);

    /* renamed from: o */
    void mo12344o(@NotNull Set<? extends Object> values);

    /* renamed from: p */
    void mo12345p();

    /* renamed from: q */
    boolean mo12346q();

    /* renamed from: r */
    void mo12347r(@NotNull Object value);

    /* renamed from: t */
    void mo12349t();

    /* renamed from: u */
    void mo12350u();
}
