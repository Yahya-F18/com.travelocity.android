package p265g9;

import android.graphics.Bitmap;
import coil.request.SuccessResult;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29137c;
import p283h9.C31554e;
import p283h9.InterfaceC31556g;
import p340j9.AbstractC36276g;
import p340j9.InterfaceC36277h;
import p469o9.C57175f;
import p469o9.C57178i;
import p469o9.C57182m;
import p509p9.Size;
import p600s9.InterfaceC68085c;

/* compiled from: EventListener.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 52\u00020\u0001:\u000220J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0012\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\"\u0010#J1\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010$H\u0017¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020'H\u0017¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020'H\u0017¢\u0006\u0004\b*\u0010)J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0017¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0017¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b0\u0010\u0006J\u001f\u00102\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000201H\u0017¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000204H\u0017¢\u0006\u0004\b5\u00106ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00067À\u0006\u0003"}, m122960d2 = {"Lg9/c;", "Lo9/i$b;", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "", "d", "(Lo9/i;)V", "j", "Lp9/i;", "size", "k", "(Lo9/i;Lp9/i;)V", "", "input", PhoneLaunchActivity.TAG, "(Lo9/i;Ljava/lang/Object;)V", "output", "n", "g", "", "p", "(Lo9/i;Ljava/lang/String;)V", "Lj9/h;", "fetcher", "Lo9/m;", UrlParamsAndKeys.optionsParam, "h", "(Lo9/i;Lj9/h;Lo9/m;)V", "Lj9/g;", "result", "l", "(Lo9/i;Lj9/h;Lo9/m;Lj9/g;)V", "Lh9/g;", "decoder", "e", "(Lo9/i;Lh9/g;Lo9/m;)V", "Lh9/e;", "m", "(Lo9/i;Lh9/g;Lo9/m;Lh9/e;)V", "Landroid/graphics/Bitmap;", "i", "(Lo9/i;Landroid/graphics/Bitmap;)V", "q", "Ls9/c;", "transition", "r", "(Lo9/i;Ls9/c;)V", "o", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lo9/f;", "b", "(Lo9/i;Lo9/f;)V", "Lcoil/request/SuccessResult;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo9/i;Lcoil/request/SuccessResult;)V", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: g9.c */
/* loaded from: classes12.dex */
public interface InterfaceC29137c extends C57178i.b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f108161a;

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final InterfaceC29137c f108160b = new a();

    /* compiled from: EventListener.kt */
    @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"g9/c$a", "Lg9/c;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: g9.c$a */
    public static final class a implements InterfaceC29137c {
    }

    /* compiled from: EventListener.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, m122960d2 = {"Lg9/c$b;", "", "<init>", "()V", "Lg9/c;", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "Lg9/c;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: g9.c$b, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f108161a = new Companion();
    }

    /* compiled from: EventListener.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m122960d2 = {"Lg9/c$c;", "", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "Lg9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo9/i;)Lg9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: g9.c$c */
    public interface c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.f108164a;

        /* renamed from: b */
        @JvmField
        @NotNull
        public static final c f108163b = new c() { // from class: g9.d
            @Override // p265g9.InterfaceC29137c.c
            /* renamed from: c */
            public final InterfaceC29137c mo86753c(C57178i c57178i) {
                return InterfaceC29137c.c.m86752b(c57178i);
            }
        };

        /* compiled from: EventListener.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, m122960d2 = {"Lg9/c$c$a;", "", "<init>", "()V", "Lg9/c$c;", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "Lg9/c$c;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: g9.c$c$a, reason: from kotlin metadata */
        public static final class Companion {

            /* renamed from: a */
            public static final /* synthetic */ Companion f108164a = new Companion();
        }

        /* renamed from: b */
        static InterfaceC29137c m86752b(C57178i c57178i) {
            return InterfaceC29137c.f108160b;
        }

        @NotNull
        /* renamed from: c */
        InterfaceC29137c mo86753c(@NotNull C57178i request);
    }

    @Override // p469o9.C57178i.b
    /* renamed from: c */
    default void mo86735c(@NotNull C57178i request) {
    }

    @Override // p469o9.C57178i.b
    /* renamed from: d */
    default void mo86736d(@NotNull C57178i request) {
    }

    /* renamed from: j */
    default void m86742j(@NotNull C57178i request) {
    }

    @Override // p469o9.C57178i.b
    /* renamed from: a */
    default void mo86733a(@NotNull C57178i request, @NotNull SuccessResult result) {
    }

    @Override // p469o9.C57178i.b
    /* renamed from: b */
    default void mo86734b(@NotNull C57178i request, @NotNull C57175f result) {
    }

    /* renamed from: f */
    default void m86738f(@NotNull C57178i request, @NotNull Object input) {
    }

    /* renamed from: g */
    default void m86739g(@NotNull C57178i request, @NotNull Object input) {
    }

    /* renamed from: i */
    default void m86741i(@NotNull C57178i request, @NotNull Bitmap input) {
    }

    /* renamed from: k */
    default void m86743k(@NotNull C57178i request, @NotNull Size size) {
    }

    /* renamed from: n */
    default void m86746n(@NotNull C57178i request, @NotNull Object output) {
    }

    /* renamed from: o */
    default void m86747o(@NotNull C57178i request, @NotNull InterfaceC68085c transition) {
    }

    /* renamed from: p */
    default void m86748p(@NotNull C57178i request, String output) {
    }

    /* renamed from: q */
    default void m86749q(@NotNull C57178i request, @NotNull Bitmap output) {
    }

    /* renamed from: r */
    default void m86750r(@NotNull C57178i request, @NotNull InterfaceC68085c transition) {
    }

    /* renamed from: e */
    default void m86737e(@NotNull C57178i request, @NotNull InterfaceC31556g decoder, @NotNull C57182m options) {
    }

    /* renamed from: h */
    default void m86740h(@NotNull C57178i request, @NotNull InterfaceC36277h fetcher, @NotNull C57182m options) {
    }

    /* renamed from: l */
    default void m86744l(@NotNull C57178i request, @NotNull InterfaceC36277h fetcher, @NotNull C57182m options, AbstractC36276g result) {
    }

    /* renamed from: m */
    default void m86745m(@NotNull C57178i request, @NotNull InterfaceC31556g decoder, @NotNull C57182m options, C31554e result) {
    }
}
