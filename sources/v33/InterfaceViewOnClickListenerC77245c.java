package v33;

import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.StarRatingBarData;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import x23.BadgeInfo;
import x23.C81487d;

/* compiled from: EGLodgingCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u0019\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000b0\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0004R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0016\u0010)\u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0013R\u0016\u0010+\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\tR\u0016\u0010-\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\tR\u001c\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0018R\u0016\u00101\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\tR\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u00107\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\tR\u0016\u00109\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\tR\u001c\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0018R\u0016\u0010=\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\tR\"\u0010B\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020?\u0018\u00010>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006C"}, m122960d2 = {"Lv33/c;", "Landroid/view/View$OnClickListener;", "", "e0", "()Ljava/lang/String;", "getId", "id", "", "n0", "()Ljava/lang/CharSequence;", "pinnedText", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/DrawableResource;", "Landroid/graphics/ColorMatrixColorFilter;", "S", "()Lkotlin/Pair;", "imageInfo", "Lx23/a;", "f0", "()Lx23/a;", "primaryBadge", "", "", "T", "()Ljava/util/List;", "enrichedMessages", "getName", "name", "Lcom/expedia/bookings/data/StarRatingBarData;", "h0", "()Lcom/expedia/bookings/data/StarRatingBarData;", "starRatingBarData", "O", PlaceTypes.NEIGHBORHOOD, "", "c0", "()Z", "isFavorite", "Q", "shouldShowFavoriteIcon", "k0", "secondaryBadge", "a0", "guestRating", "C", "guestRatingSupportMessage", "Y", "featuredMessages", "R", "loyaltyMessage", "Lx23/d;", "k", "()Lx23/d;", "priceInfo", "X", "dates", "j0", "legalDisclaimerText", "x", "urgentMessages", "b0", "soldOutLabel", "Lvt3/e;", "", "z", "()Lvt3/e;", "favoritesStateSubject", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v33.c */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC77245c extends View.OnClickListener {
    /* renamed from: C */
    CharSequence m242473C();

    @NotNull
    /* renamed from: O */
    String m242474O();

    /* renamed from: Q */
    boolean m242475Q();

    /* renamed from: R */
    CharSequence m242476R();

    @NotNull
    /* renamed from: S */
    Pair<DrawableResource, ColorMatrixColorFilter> m242477S();

    @NotNull
    /* renamed from: T */
    List<Pair<String, Integer>> m242478T();

    /* renamed from: X */
    CharSequence m242479X();

    /* renamed from: Y */
    List<CharSequence> m242480Y();

    /* renamed from: a0 */
    CharSequence m242481a0();

    /* renamed from: b0 */
    CharSequence m242482b0();

    /* renamed from: c0 */
    boolean m242483c0();

    @NotNull
    /* renamed from: e0 */
    String m242484e0();

    /* renamed from: f0 */
    BadgeInfo m242485f0();

    @NotNull
    String getId();

    @NotNull
    String getName();

    @NotNull
    /* renamed from: h0 */
    StarRatingBarData m242486h0();

    /* renamed from: j0 */
    CharSequence m242487j0();

    @NotNull
    /* renamed from: k */
    C81487d m242488k();

    /* renamed from: k0 */
    BadgeInfo m242489k0();

    /* renamed from: n0 */
    CharSequence m242490n0();

    /* renamed from: x */
    List<CharSequence> m242491x();

    /* renamed from: z */
    AbstractC78335e<Set<String>> m242492z();
}
